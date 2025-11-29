package com.seven.movie.net.global.entity;

/* loaded from: classes14.dex */
public class HRequestHeader {
    public static String REP_HEADER_X_SERVER_TIMESTAMP = "X-Server-TimeStamp";
    public static String REP_X_SERVER_ENCRPT = "x-server-encrpt";
    public static String REQ_HEADER_ACL = "x-amz-acl";
    public static String REQ_HEADER_AUTHORIZATION = "Authorization";
    public static String REQ_HEADER_DATE = "Date";
    public static String REQ_HEADER_HOST = "Host";
    public static String REQ_HEADER_META_UKEY = "x-amz-meta-ukey";
    public static String REQ_HEADER_TYPE = "Content-Type";
    public static String REQ_HEADER_X_AUTH_TOKEN = "X-Auth-Token";
    public static String REQ_HEADER_X_CLIENT_IDENTITY = "X-Client-Identity";
    public static String REQ_HEADER_X_CLIENT_SIGN = "X-Client-Sign";
    public static String REQ_HEADER_X_CLIENT_TIMESTAMP = "X-Client-TimeStamp";
    private String xAuthToken;
    private String xClientIdentity;
    private String xClientKey;
    private String xClientSign;
    private String xClientTimeStamp;

    public String getxClientIdentity() {
        return this.xClientIdentity;
    }

    public void setxClientIdentity(String str) {
        this.xClientIdentity = str;
    }

    public String getxClientTimeStamp() {
        return this.xClientTimeStamp;
    }

    public void setxClientTimeStamp(String str) {
        this.xClientTimeStamp = str;
    }

    public String getxClientSign() {
        return this.xClientSign;
    }

    public void setxClientSign(String str) {
        this.xClientSign = str;
    }

    public String getxAuthToken() {
        return this.xAuthToken;
    }

    public void setxAuthToken(String str) {
        this.xAuthToken = str;
    }

    public String getxClientKey() {
        return this.xClientKey;
    }

    public void setxClientKey(String str) {
        this.xClientKey = str;
    }
}
