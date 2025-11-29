package com.bytedance.sdk.openadsdk;

import com.pgl.sys.ces.out.ISdkLite;
import d.c.b.a.g.a;

/* loaded from: classes.dex */
public final class TTAdConfig {

    /* renamed from: a  reason: collision with root package name */
    private String f1525a;

    /* renamed from: b  reason: collision with root package name */
    private String f1526b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f1527c;

    /* renamed from: d  reason: collision with root package name */
    private String f1528d;

    /* renamed from: e  reason: collision with root package name */
    private String f1529e;

    /* renamed from: f  reason: collision with root package name */
    private int f1530f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f1531g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f1532h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f1533i;

    /* renamed from: j  reason: collision with root package name */
    private int[] f1534j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f1535k;
    private boolean l;
    private a m;
    private TTDownloadEventLogger n;
    private TTSecAbs o;
    private String[] p;
    private boolean q;
    private TTCustomController r;

    /* renamed from: com.bytedance.sdk.openadsdk.TTAdConfig$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        /* renamed from: ًٌٍٍََُُِِّّْٟٟٕٜٜٕٜٖٔٙٛٚٛٔ٘ٔٔٝٔٞٝٝٚٚٔٝٗ  reason: not valid java name and contains not printable characters */
        private static String m791(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 62287));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 31455));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 54354));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٍَُُُِّّْْٜٕٜٖٜٟٖ٘ٗٗٞٛٓٚٞٛٛٛٓٗٔٙٙٝٞٛٙٙ  reason: not valid java name and contains not printable characters */
        private static int m792(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-97207891);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* loaded from: classes.dex */
    public static class Builder {

        /* renamed from: a  reason: collision with root package name */
        private String f1536a;

        /* renamed from: b  reason: collision with root package name */
        private String f1537b;

        /* renamed from: d  reason: collision with root package name */
        private String f1539d;

        /* renamed from: e  reason: collision with root package name */
        private String f1540e;

        /* renamed from: j  reason: collision with root package name */
        private int[] f1545j;
        private a m;
        private TTDownloadEventLogger n;
        private TTSecAbs o;
        private String[] p;
        private TTCustomController r;

        /* renamed from: c  reason: collision with root package name */
        private boolean f1538c = false;

        /* renamed from: f  reason: collision with root package name */
        private int f1541f = 0;

        /* renamed from: g  reason: collision with root package name */
        private boolean f1542g = true;

        /* renamed from: h  reason: collision with root package name */
        private boolean f1543h = false;

        /* renamed from: i  reason: collision with root package name */
        private boolean f1544i = false;

        /* renamed from: k  reason: collision with root package name */
        private boolean f1546k = false;
        private boolean l = false;
        private boolean q = false;

        /* renamed from: ًًًٌٌٌٌٍََِِّّٜٕٜٖٕٜٖٓ٘ٛٚٛٝٛٙٔٓٚ٘ٔٗٔٝٝ٘ٔ  reason: not valid java name and contains not printable characters */
        private static String m793(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 34403));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 65088));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 9281));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٍٍَُِِّْٕٖٖٕٟٜٕٜٟٕٔٝٓٚٚٓٝٔ٘ٓٞٙ٘٘ٝٛ٘ٓٚ  reason: not valid java name and contains not printable characters */
        private static int m794(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1323043113;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public Builder allowShowNotify(boolean z) {
            this.f1542g = z;
            return this;
        }

        public Builder allowShowPageWhenScreenLock(boolean z) {
            this.f1544i = z;
            return this;
        }

        public Builder appId(String str) {
            this.f1536a = str;
            return this;
        }

        public Builder appName(String str) {
            this.f1537b = str;
            return this;
        }

        public Builder asyncInit(boolean z) {
            this.q = z;
            return this;
        }

        public TTAdConfig build() {
            TTAdConfig tTAdConfig = new TTAdConfig(null);
            tTAdConfig.setAppId(this.f1536a);
            tTAdConfig.setAppName(this.f1537b);
            tTAdConfig.setPaid(this.f1538c);
            tTAdConfig.setKeywords(this.f1539d);
            tTAdConfig.setData(this.f1540e);
            tTAdConfig.setTitleBarTheme(this.f1541f);
            tTAdConfig.setAllowShowNotify(this.f1542g);
            tTAdConfig.setDebug(this.f1543h);
            tTAdConfig.setAllowShowPageWhenScreenLock(this.f1544i);
            tTAdConfig.setDirectDownloadNetworkType(this.f1545j);
            tTAdConfig.setUseTextureView(this.f1546k);
            tTAdConfig.setSupportMultiProcess(this.l);
            tTAdConfig.setHttpStack(this.m);
            tTAdConfig.setTTDownloadEventLogger(this.n);
            tTAdConfig.setTTSecAbs(this.o);
            tTAdConfig.setNeedClearTaskReset(this.p);
            tTAdConfig.setAsyncInit(this.q);
            tTAdConfig.setCustomController(this.r);
            return tTAdConfig;
        }

        public Builder customController(TTCustomController tTCustomController) {
            this.r = tTCustomController;
            return this;
        }

        public Builder data(String str) {
            this.f1540e = str;
            return this;
        }

        public Builder debug(boolean z) {
            this.f1543h = z;
            return this;
        }

        public Builder directDownloadNetworkType(int... iArr) {
            this.f1545j = iArr;
            return this;
        }

        @Deprecated
        public Builder globalDownloadListener(TTGlobalAppDownloadListener tTGlobalAppDownloadListener) {
            return this;
        }

        public Builder httpStack(a aVar) {
            this.m = aVar;
            return this;
        }

        public Builder keywords(String str) {
            this.f1539d = str;
            return this;
        }

        public Builder needClearTaskReset(String... strArr) {
            this.p = strArr;
            return this;
        }

        public Builder paid(boolean z) {
            this.f1538c = z;
            return this;
        }

        public Builder supportMultiProcess(boolean z) {
            this.l = z;
            return this;
        }

        public Builder titleBarTheme(int i2) {
            this.f1541f = i2;
            return this;
        }

        public Builder ttDownloadEventLogger(TTDownloadEventLogger tTDownloadEventLogger) {
            this.n = tTDownloadEventLogger;
            return this;
        }

        public Builder ttSecAbs(TTSecAbs tTSecAbs) {
            this.o = tTSecAbs;
            return this;
        }

        public Builder useTextureView(boolean z) {
            this.f1546k = z;
            return this;
        }
    }

    /* synthetic */ TTAdConfig(AnonymousClass1 r1) {
        this();
    }

    /* renamed from: ًًًًًًًٌٍٍٍََُُِِِّّْْٜٜٖٟٜٛٗٞٞ٘ٚٞ٘ٛٚٔٚٙ  reason: not valid java name and contains not printable characters */
    private static String m789(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 19983));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 10454));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 5450));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٌٌٌٌٍَُُُُُُِِّّْْٟٟٟٟٛٓ٘ٝ٘ٔٔٚٞٞ٘٘ٔٓٙٙ  reason: not valid java name and contains not printable characters */
    private static int m790(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1561267500;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public String getAppId() {
        return this.f1525a;
    }

    public String getAppName() {
        return this.f1526b;
    }

    public TTCustomController getCustomController() {
        return this.r;
    }

    public String getData() {
        return this.f1529e;
    }

    public int[] getDirectDownloadNetworkType() {
        return this.f1534j;
    }

    public a getHttpStack() {
        return this.m;
    }

    public String getKeywords() {
        return this.f1528d;
    }

    public String[] getNeedClearTaskReset() {
        return this.p;
    }

    public TTDownloadEventLogger getTTDownloadEventLogger() {
        return this.n;
    }

    public TTSecAbs getTTSecAbs() {
        return this.o;
    }

    public int getTitleBarTheme() {
        return this.f1530f;
    }

    public boolean isAllowShowNotify() {
        return this.f1531g;
    }

    public boolean isAllowShowPageWhenScreenLock() {
        return this.f1533i;
    }

    public boolean isAsyncInit() {
        return this.q;
    }

    public boolean isDebug() {
        return this.f1532h;
    }

    public boolean isPaid() {
        return this.f1527c;
    }

    public boolean isSupportMultiProcess() {
        return this.l;
    }

    public boolean isUseTextureView() {
        return this.f1535k;
    }

    public void setAllowShowNotify(boolean z) {
        this.f1531g = z;
    }

    public void setAllowShowPageWhenScreenLock(boolean z) {
        this.f1533i = z;
    }

    public void setAppId(String str) {
        this.f1525a = str;
    }

    public void setAppName(String str) {
        this.f1526b = str;
    }

    public void setAsyncInit(boolean z) {
        this.q = z;
    }

    public void setCustomController(TTCustomController tTCustomController) {
        this.r = tTCustomController;
    }

    public void setData(String str) {
        this.f1529e = str;
    }

    public void setDebug(boolean z) {
        this.f1532h = z;
    }

    public void setDirectDownloadNetworkType(int... iArr) {
        this.f1534j = iArr;
    }

    public void setHttpStack(a aVar) {
        this.m = aVar;
    }

    public void setKeywords(String str) {
        this.f1528d = str;
    }

    public void setNeedClearTaskReset(String... strArr) {
        this.p = strArr;
    }

    public void setPaid(boolean z) {
        this.f1527c = z;
    }

    public void setSupportMultiProcess(boolean z) {
        this.l = z;
    }

    public void setTTDownloadEventLogger(TTDownloadEventLogger tTDownloadEventLogger) {
        this.n = tTDownloadEventLogger;
    }

    public void setTTSecAbs(TTSecAbs tTSecAbs) {
        this.o = tTSecAbs;
    }

    public void setTitleBarTheme(int i2) {
        this.f1530f = i2;
    }

    public void setUseTextureView(boolean z) {
        this.f1535k = z;
    }

    private TTAdConfig() {
        this.f1527c = false;
        this.f1530f = 0;
        this.f1531g = true;
        this.f1532h = false;
        this.f1533i = false;
        this.f1535k = false;
        this.l = false;
        this.q = false;
    }
}
