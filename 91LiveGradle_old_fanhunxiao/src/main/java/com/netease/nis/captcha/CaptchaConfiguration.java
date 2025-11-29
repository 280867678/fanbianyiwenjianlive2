package com.netease.nis.captcha;

import android.content.Context;
import android.text.TextUtils;

public class CaptchaConfiguration {

    /* renamed from: a */
    final Context f1620a;

    /* renamed from: b */
    final String f1621b;

    /* renamed from: c */
    final String f1622c;

    /* renamed from: d */
    final ModeType f1623d;

    /* renamed from: e */
    final LangType f1624e;

    /* renamed from: f */
    final float f1625f;

    /* renamed from: g */
    final String f1626g;

    /* renamed from: h */
    final String f1627h;

    /* renamed from: i */
    final String f1628i;

    /* renamed from: j */
    final int f1629j;

    /* renamed from: k */
    final int f1630k;

    /* renamed from: l */
    final int f1631l;

    /* renamed from: m */
    final CaptchaListener f1632m;

    /* renamed from: n */
    final long f1633n;

    /* renamed from: o */
    final boolean f1634o;

    /* renamed from: p */
    final boolean f1635p;

    /* renamed from: q */
    final boolean f1636q;

    /* renamed from: r */
    final int f1637r;

    /* renamed from: s */
    final String f1638s;

    /* renamed from: t */
    final String f1639t;

    /* renamed from: u */
    final String f1640u;

    /* renamed from: v */
    final String f1641v;

    /* renamed from: w */
    final int f1642w;

    /* renamed from: x */
    final int f1643x;

    public static class Builder {
        private String apiServer;
        private float backgroundDimAmount = 0.5f;
        private String captchaId;
        private boolean debug;
        private String errorIconUrl;
        private int failedMaxRetryCount = 3;
        private int height = 0;
        private boolean isHideCloseButton = false;
        private boolean isTouchOutsideDisappear = true;
        private boolean isUsedDefaultFallback = true;
        private LangType langType = LangType.LANG_ZH_CN;
        private CaptchaListener listener;
        private int loadingAnimResId;
        private String loadingText;
        private int loadingTextId;
        private ModeType mode = ModeType.MODE_CAPTCHA;
        private String movingIconUrl;
        private String protocol;
        private String startIconUrl;
        private String staticServer;
        private long timeout = 10000;
        private String url = "https://cstaticdun.126.net/api/v2/mobile.v2.10.1.html";
        private int width = 0;
        private int xCoordinate = -1;
        private int yCoordinate = -1;

        public Builder apiServer(String str) {
            this.apiServer = str;
            return this;
        }

        public Builder backgroundDimAmount(float f) {
            this.backgroundDimAmount = f;
            return this;
        }

        public CaptchaConfiguration build(Context context) {
            return new CaptchaConfiguration(context, this);
        }

        public Builder captchaId(String str) {
            this.captchaId = str;
            return this;
        }

        public Builder controlBarImageUrl(String str, String str2, String str3) {
            this.startIconUrl = str;
            this.movingIconUrl = str2;
            this.errorIconUrl = str3;
            return this;
        }

        public Builder debug(boolean z) {
            this.debug = z;
            return this;
        }

        public Builder failedMaxRetryCount(int i) {
            this.failedMaxRetryCount = i;
            return this;
        }

        public Builder hideCloseButton(boolean z) {
            this.isHideCloseButton = z;
            return this;
        }

        public Builder languageType(LangType langType2) {
            this.langType = langType2;
            return this;
        }

        public Builder listener(CaptchaListener captchaListener) {
            this.listener = captchaListener;
            return this;
        }

        public Builder loadingAnimResId(int i) {
            this.loadingAnimResId = i;
            return this;
        }

        public Builder loadingText(String str) {
            this.loadingText = str;
            return this;
        }

        public Builder loadingTextId(int i) {
            this.loadingTextId = i;
            return this;
        }

        public Builder mode(ModeType modeType) {
            this.mode = modeType;
            return this;
        }

        public Builder position(int i, int i2) {
            this.xCoordinate = i;
            this.yCoordinate = i2;
            return this;
        }

        @Deprecated
        public Builder position(int i, int i2, int i3, int i4) {
            this.xCoordinate = i;
            this.yCoordinate = i2;
            this.width = i3;
            this.height = i4;
            return this;
        }

        public Builder protocol(String str) {
            if (!str.equals("http") && !str.equals("https")) {
                str = "https";
            }
            this.protocol = str;
            return this;
        }

        public Builder staticServer(String str) {
            this.staticServer = str;
            return this;
        }

        public Builder timeout(long j) {
            this.timeout = j;
            return this;
        }

        public Builder touchOutsideDisappear(boolean z) {
            this.isTouchOutsideDisappear = z;
            return this;
        }

        public Builder url(String str) {
            if (!TextUtils.isEmpty(str)) {
                this.url = str;
            }
            return this;
        }

        public Builder useDefaultFallback(boolean z) {
            this.isUsedDefaultFallback = z;
            return this;
        }
    }

    public enum LangType {
        LANG_ZH_CN,
        LANG_ZH_TW,
        LANG_EN,
        LANG_JA,
        LANG_KO,
        LANG_TH,
        LANG_VI,
        LANG_FR,
        LANG_AR,
        LANG_RU,
        LANG_DE,
        LANG_IT,
        LANG_HE,
        LANG_HI,
        LANG_ID,
        LANG_MY,
        LANG_LO,
        LANG_MS,
        LANG_PL,
        LANG_PT,
        LANG_ES,
        LANG_TR
    }

    public enum ModeType {
        MODE_CAPTCHA,
        MODE_INTELLIGENT_NO_SENSE
    }

    public CaptchaConfiguration(Context context, Builder builder) {
        this.f1620a = context;
        this.f1621b = builder.captchaId;
        this.f1622c = builder.url;
        this.f1623d = builder.mode;
        this.f1624e = builder.langType;
        this.f1625f = builder.backgroundDimAmount;
        this.f1626g = builder.startIconUrl;
        this.f1627h = builder.movingIconUrl;
        this.f1628i = builder.errorIconUrl;
        this.f1629j = builder.xCoordinate;
        this.f1630k = builder.yCoordinate;
        this.f1631l = builder.width;
        this.f1632m = builder.listener;
        this.f1633n = builder.timeout;
        this.f1634o = builder.isHideCloseButton;
        this.f1635p = builder.isTouchOutsideDisappear;
        this.f1636q = builder.isUsedDefaultFallback;
        this.f1637r = builder.failedMaxRetryCount;
        this.f1640u = builder.protocol;
        this.f1638s = builder.apiServer;
        this.f1639t = builder.staticServer;
        this.f1641v = builder.loadingText;
        this.f1642w = builder.loadingTextId;
        this.f1643x = builder.loadingAnimResId;
        C2342d.m2042a(builder.debug);
    }
}
