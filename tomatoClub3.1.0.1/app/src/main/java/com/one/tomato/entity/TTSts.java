package com.one.tomato.entity;

/* loaded from: classes.dex */
public class TTSts {
    public static String KEY_ONLINE = "t2dTQu6P6B2jFEv8";
    public static String KEY_TEST = "935wpOsnDGrlpd6W";
    private String bucketName;
    private String secJson;

    /* loaded from: classes.dex */
    public static class TTKeys {
        private String accessKey;
        private String secretKey;
        private String token;
        private String userId;

        public String getAccessKey() {
            return this.accessKey;
        }

        public String getSecretKey() {
            return this.secretKey;
        }

        public String getToken() {
            return this.token;
        }

        public String getUserId() {
            return this.userId;
        }

        public void setAccessKey(String str) {
            this.accessKey = str;
        }

        public void setSecretKey(String str) {
            this.secretKey = str;
        }

        public void setToken(String str) {
            this.token = str;
        }

        public void setUserId(String str) {
            this.userId = str;
        }
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public String getKey() {
        return KEY_ONLINE;
    }

    public String getSecJson() {
        return this.secJson;
    }

    public void setBucketName(String str) {
        this.bucketName = str;
    }

    public void setSecJson(String str) {
        this.secJson = str;
    }
}
