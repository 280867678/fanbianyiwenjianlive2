package com.aliyun.player.source;

/* loaded from: classes3.dex */
public class LiveSts extends SourceBase {
    public String mAccessKeyId;
    public String mAccessKeySecret;
    public String mApp;
    public String mDomain;
    public LiveEncryptionType mEncryptionType;
    public String mRegion;
    public String mSecurityToken;
    public String mStream;
    public String mUrl;

    /* loaded from: classes3.dex */
    public enum LiveEncryptionType {
        NoEncryption,
        AliEncryption,
        WideVine_FairPlay
    }

    public String getAccessKeyId() {
        return this.mAccessKeyId;
    }

    public String getAccessKeySecret() {
        return this.mAccessKeySecret;
    }

    public String getApp() {
        return this.mApp;
    }

    public String getDomain() {
        return this.mDomain;
    }

    public int getEncryptionTypeValue() {
        LiveEncryptionType liveEncryptionType = this.mEncryptionType;
        if (liveEncryptionType == null) {
            return LiveEncryptionType.NoEncryption.ordinal();
        }
        return liveEncryptionType.ordinal();
    }

    public String getRegion() {
        return this.mRegion;
    }

    public String getSecurityToken() {
        return this.mSecurityToken;
    }

    public String getStream() {
        return this.mStream;
    }

    public String getUrl() {
        return this.mUrl;
    }

    public void setAccessKeyId(String str) {
        this.mAccessKeyId = str;
    }

    public void setAccessKeySecret(String str) {
        this.mAccessKeySecret = str;
    }

    public void setApp(String str) {
        this.mApp = str;
    }

    public void setDomain(String str) {
        this.mDomain = str;
    }

    public void setEncryptionType(LiveEncryptionType liveEncryptionType) {
        this.mEncryptionType = liveEncryptionType;
    }

    public void setRegion(String str) {
        this.mRegion = str;
    }

    public void setSecurityToken(String str) {
        this.mSecurityToken = str;
    }

    public void setStream(String str) {
        this.mStream = str;
    }

    public void setUrl(String str) {
        this.mUrl = str;
    }
}
