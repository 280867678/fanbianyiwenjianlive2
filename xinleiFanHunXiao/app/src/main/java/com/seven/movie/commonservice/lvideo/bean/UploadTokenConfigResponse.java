package com.seven.movie.commonservice.lvideo.bean;

/* loaded from: classes10.dex */
public class UploadTokenConfigResponse {
    private String accessKey;
    private String bucket;
    private String endpoint;
    private String secretKey;
    private String token;
    private String uploadAddrPrefix;
    private String uploadLongAddrPrefix;

    public String getUploadLongAddrPrefix() {
        return this.uploadLongAddrPrefix;
    }

    public void setUploadLongAddrPrefix(String str) {
        this.uploadLongAddrPrefix = str;
    }

    public String getAccessKey() {
        return this.accessKey;
    }

    public void setAccessKey(String str) {
        this.accessKey = str;
    }

    public String getBucket() {
        return this.bucket;
    }

    public void setBucket(String str) {
        this.bucket = str;
    }

    public String getEndpoint() {
        return this.endpoint;
    }

    public void setEndpoint(String str) {
        this.endpoint = str;
    }

    public String getSecretKey() {
        return this.secretKey;
    }

    public void setSecretKey(String str) {
        this.secretKey = str;
    }

    public String getToken() {
        return this.token;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public String getUploadAddrPrefix() {
        return this.uploadAddrPrefix;
    }

    public void setUploadAddrPrefix(String str) {
        this.uploadAddrPrefix = str;
    }

    public String getUploadVideoAddrPrefix(int i) {
        if (i == 2) {
            return this.uploadAddrPrefix;
        }
        return this.uploadLongAddrPrefix;
    }
}
