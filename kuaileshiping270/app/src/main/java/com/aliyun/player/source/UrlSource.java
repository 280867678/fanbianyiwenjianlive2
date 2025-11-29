package com.aliyun.player.source;

/* loaded from: classes3.dex */
public class UrlSource extends SourceBase {
    public String mUri = null;
    public String mCacheFilePath = null;
    public long mOriginSize = 0;

    public UrlSource() {
        this.mQuality = "AUTO";
        this.mForceQuality = true;
    }

    public String getCacheFilePath() {
        return this.mCacheFilePath;
    }

    public long getOriginSize() {
        return this.mOriginSize;
    }

    public String getUri() {
        return this.mUri;
    }

    public void setCacheFilePath(String str) {
        this.mCacheFilePath = str;
    }

    public void setOriginSize(long j) {
        this.mOriginSize = j;
    }

    public void setUri(String str) {
        this.mUri = str;
    }
}
