package com.eg.android.AlipayGphone.a17a0c4424e01.cacheDownload;

public class CacheDownloadChildTask {
    private boolean error;
    private boolean executed;
    private boolean finished;
    private String mimeType;
    private String saveName;
    private String savePath;
    private String uri;

    public CacheDownloadChildTask(boolean z, String str, String str2, String str3, String str4) {
        this.mimeType = str;
        this.uri = str2;
        this.saveName = str3;
        this.savePath = str4;
    }

    public String toString() {
        return "CacheDownloadChildTask{finished=" + this.finished + ", uri='" + this.uri + '\'' + ", saveName='" + this.saveName + '\'' + '}';
    }

    public boolean isFinished() {
        return this.finished;
    }

    public void setFinished(boolean z) {
        this.finished = z;
    }

    public boolean isExecuted() {
        return this.executed;
    }

    public void setExecuted(boolean z) {
        this.executed = z;
    }

    public boolean isError() {
        return this.error;
    }

    public void setError(boolean z) {
        this.error = z;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public void setMimeType(String str) {
        this.mimeType = str;
    }

    public String getUri() {
        return this.uri;
    }

    public void setUri(String str) {
        this.uri = str;
    }

    public String getSaveName() {
        return this.saveName;
    }

    public void setSaveName(String str) {
        this.saveName = str;
    }

    public String getSavePath() {
        return this.savePath;
    }

    public void setSavePath(String str) {
        this.savePath = str;
    }
}
