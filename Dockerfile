# --- Build stage ---
FROM maven:3.9-eclipse-temurin-25 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -B dependency:go-offline
COPY src ./src
RUN mvn -B package -DskipTests

# --- Runtime stage ---
FROM eclipse-temurin:25-jre
WORKDIR /app

# yt-dlp needs python3; ffmpeg does the audio/video merge; aria2c is the external
# downloader yt-dlp hands transfers off to for multi-connection speed.
RUN apt-get update \
    && apt-get install -y --no-install-recommends python3 python3-pip ffmpeg aria2 curl ca-certificates \
    && curl -L https://github.com/yt-dlp/yt-dlp/releases/latest/download/yt-dlp -o /usr/local/bin/yt-dlp \
    && chmod a+rx /usr/local/bin/yt-dlp \
    # yt-dlp plugin that fetches PO tokens from the bgutil-provider sidecar (see docker-compose.yml)
    # so YouTube stops treating this server's requests as a bot, without needing browser cookies.
    && python3 -m pip install --no-cache-dir --break-system-packages -U bgutil-ytdlp-pot-provider \
    && apt-get purge -y curl \
    && rm -rf /var/lib/apt/lists/*

COPY --from=build /app/target/*.jar app.jar
# Baked into the image directly -- see DOWNLOADER_COOKIESFILE in docker-compose.yml. No host
# bind-mount or manual server setup needed; a new cookies.txt here just needs a rebuild+redeploy.
COPY cookies.txt cookies.txt

EXPOSE 5000
ENTRYPOINT ["java", "-jar", "app.jar"]
