package com.victor.MovieDownloader.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "downloader")
public class DownloaderProperties {

    private String ytDlpPath = "yt-dlp";
    private String ffmpegPath = "ffmpeg";
    private String storageDir = System.getProperty("java.io.tmpdir") + "/movie-downloader";
    private long inspectTimeoutSeconds = 30;
    private long downloadTimeoutSeconds = 1800;
    private long maxFileSizeBytes = 5L * 1024 * 1024 * 1024; // 5GB
    private int maxConcurrentDownloads = 3;
    private long fileRetentionHours = 24;
    private int concurrentFragments = 8;
    private String aria2cPath = "";
    // Path to a Netscape-format cookies.txt from a real, logged-in YouTube session. Requests from
    // server/datacenter IPs increasingly get "Sign in to confirm you're not a bot" without this.
    private String cookiesFile = "";
    // Which YouTube client yt-dlp impersonates (--extractor-args youtube:player_client=...).
    // "android" usually skips the bot-check that the default "web" client triggers on server IPs,
    // without needing cookies at all. Leave blank to use yt-dlp's own default.
    private String playerClient = "android";
    // Base URL of the bgutil-ytdlp-pot-provider sidecar (see docker-compose.yml) that yt-dlp asks
    // for PO tokens -- the credential YouTube's anti-bot layer actually checks for. Leave blank
    // to disable (yt-dlp will then rely on player_client alone, which isn't always enough).
    private String potProviderBaseUrl = "";

    public String getYtDlpPath() {
        return ytDlpPath;
    }

    public void setYtDlpPath(String ytDlpPath) {
        this.ytDlpPath = ytDlpPath;
    }

    public String getFfmpegPath() {
        return ffmpegPath;
    }

    public void setFfmpegPath(String ffmpegPath) {
        this.ffmpegPath = ffmpegPath;
    }

    public String getStorageDir() {
        return storageDir;
    }

    public void setStorageDir(String storageDir) {
        this.storageDir = storageDir;
    }

    public long getInspectTimeoutSeconds() {
        return inspectTimeoutSeconds;
    }

    public void setInspectTimeoutSeconds(long inspectTimeoutSeconds) {
        this.inspectTimeoutSeconds = inspectTimeoutSeconds;
    }

    public long getDownloadTimeoutSeconds() {
        return downloadTimeoutSeconds;
    }

    public void setDownloadTimeoutSeconds(long downloadTimeoutSeconds) {
        this.downloadTimeoutSeconds = downloadTimeoutSeconds;
    }

    public long getMaxFileSizeBytes() {
        return maxFileSizeBytes;
    }

    public void setMaxFileSizeBytes(long maxFileSizeBytes) {
        this.maxFileSizeBytes = maxFileSizeBytes;
    }

    public int getMaxConcurrentDownloads() {
        return maxConcurrentDownloads;
    }

    public void setMaxConcurrentDownloads(int maxConcurrentDownloads) {
        this.maxConcurrentDownloads = maxConcurrentDownloads;
    }

    public long getFileRetentionHours() {
        return fileRetentionHours;
    }

    public void setFileRetentionHours(long fileRetentionHours) {
        this.fileRetentionHours = fileRetentionHours;
    }

    public int getConcurrentFragments() {
        return concurrentFragments;
    }

    public void setConcurrentFragments(int concurrentFragments) {
        this.concurrentFragments = concurrentFragments;
    }

    public String getAria2cPath() {
        return aria2cPath;
    }

    public void setAria2cPath(String aria2cPath) {
        this.aria2cPath = aria2cPath;
    }

    public String getCookiesFile() {
        return cookiesFile;
    }

    public void setCookiesFile(String cookiesFile) {
        this.cookiesFile = cookiesFile;
    }

    public String getPlayerClient() {
        return playerClient;
    }

    public void setPlayerClient(String playerClient) {
        this.playerClient = playerClient;
    }

    public String getPotProviderBaseUrl() {
        return potProviderBaseUrl;
    }

    public void setPotProviderBaseUrl(String potProviderBaseUrl) {
        this.potProviderBaseUrl = potProviderBaseUrl;
    }
}
