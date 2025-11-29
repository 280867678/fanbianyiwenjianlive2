package com.one.cucumber.net;

/* loaded from: classes4.dex */
public class DomainDefine {
    public static final String Encoding = "utf-8";
    public static final int ReachableWWAN = 3;
    public static final int ReachableWiFi = 2;
    private static DomainDefine instance = new DomainDefine();
    public static final int netUrlDisable = 3;
    public static final int netUrlNormal = 1;
    public static final int netUrlRefreshing = 2;
    public static final int notReachable = 1;
    public static final int requestServerByImage = 1002;
    public static final int requestServerByImageUpload = 1003;
    public static final int requestServerByLiveApi = 1010;
    public static final int requestServerByLiveImgCover = 1012;
    public static final int requestServerByLiveImgUpload = 1011;
    public static final int requestServerByPatTrackUrl = 1016;
    public static final int requestServerByPatchDownload = 1014;
    public static final int requestServerByPcUpload = 1015;
    public static final int requestServerByServer = 1001;
    public static final int requestServerByShareDomain = 1007;
    public static final int requestServerByUserCoverDomain = 1009;
    public static final int requestServerByUserUploadVideo = 1008;
    public static final int requestServerByVideo = 1004;
    public static final int requestServerByVideoCover = 1005;
    public static final int requestServerByVideoUpload = 1006;
    public static final int requestServerByViewVideoWeight = 1013;
    private String wEncryptKey = "WTSecret12111111";
    private String wRsaPublicKey = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDCqtUjaJ4TfZwReoJzc5eXIsKDt+qNFaTcMg6FVPioNnNeoS9Ur2ku27HH4OJVLavhgo4Fe1m5uxqONxWIdGSmhpOEdia2NPtyGlPslmZrIwUGuoMOkeX4eSIEySW0bBQ18vK9XjMBWvHKtGURB/kdzkxpcdARBWkjNLtllj61xQIDAQAB";
    private String wRsaPrivateKey = "MIICdgIBADANBgkqhkiG9w0BAQEFAASCAmAwggJcAgEAAoGBAMKq1SNonhN9nBF6gnNzl5ciwoO36o0VpNwyDoVU+Kg2c16hL1SvaS7bscfg4lUtq+GCjgV7Wbm7Go43FYh0ZKaGk4R2JrY0+3IaU+yWZmsjBQa6gw6R5fh5IgTJJbRsFDXy8r1eMwFa8cq0ZREH+R3OTGlx0BEFaSM0u2WWPrXFAgMBAAECgYBOi3VCOzUE8jqlhsPZ53rzvU+0q+GUmXYSbpQTUiyeWpIETY72YWxUPsqltmQ8MBhY/j9lkNasLQVS+oDStPvizLLPWpTDhuKvLTH0sROqys3YDTQCHNW9H0ZravGB1I06hAME6YWQnsU8++QROZkCyGcNGrvtAQ9uHFntpZGYRQJBAOoKXfur50JDR9St1anX1XlUfsYdFH2enZeBx2VL0cC8CcApBJ2ru4Qg3CqP1rb9uTksNk+ypa7PJOZxRwOfBgsCQQDU7rmXFibiyDdI5n/qlpUisFHJtCPMCf73x+0PxUa+SjsnTQdPTVlLizNSdLl2eZpggBjIefRqH9McRDHN8qVvAkBBCJ5zB6KcXBvCsodTycDtFRihLoV6HrBF4G8q67Wea+H9vqgktArIPWVQgmW0ta5Zf7qbzNWTTMZBLqsAC5lfAkEAu/DdpIpr1h0sFs9ENlWk2pJQDj1On0hvYFp5VkMkts6kOYMWoZs+5pu9t9jI3dZlOSm3NjPWVFk0p61VXFcARwJASeYWxHwlVrgMvLbbb7WHBn6kTAvs3NeIjbMV7epkr+aGiE00tFwCrA61EjWLpUitPP460OOI176IQBY5kTwx+A==";
    private String wSecretKey = "WTSecret12233i4343?#@12w";
    private boolean isOnLine = true;
    private String wCheckUrlOnLine = "http://192.168.0.127:9000/are/you/ok";
    private String wAppName = "Cucumber";

    private DomainDefine() {
    }

    public static DomainDefine getInstance() {
        return instance;
    }

    public void initKey(boolean z, String str, String str2, String str3, String str4, String str5, String str6) {
        this.isOnLine = z;
        this.wCheckUrlOnLine = str;
        this.wAppName = str2;
        this.wEncryptKey = str3;
        this.wSecretKey = str4;
        this.wRsaPublicKey = str5;
        this.wRsaPrivateKey = str6;
    }

    public String getWritePath() {
        return this.isOnLine ? "WTSecretConfigOnline" : "WTSecretConfig";
    }

    public String getwEncryptKey() {
        return this.wEncryptKey;
    }

    public String getwRsaPublicKey() {
        return this.wRsaPublicKey;
    }

    public String getwRsaPrivateKey() {
        return this.wRsaPrivateKey;
    }

    public String getwSecretKey() {
        return this.wSecretKey;
    }

    public boolean isOnLine() {
        return this.isOnLine;
    }

    public String getwCheckUrlOnLine() {
        return this.wCheckUrlOnLine;
    }

    public String getwAppName() {
        return this.wAppName;
    }
}
