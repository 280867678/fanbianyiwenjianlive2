package com.tencent.wxop.stat;

/* renamed from: com.tencent.wxop.stat.ag */
/* loaded from: classes5.dex */
/* synthetic */ class C13367ag {

    /* renamed from: a */
    static final /* synthetic */ int[] f46769a = new int[StatReportStrategy.values().length];

    static {
        try {
            f46769a[StatReportStrategy.INSTANT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f46769a[StatReportStrategy.PERIOD.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f46769a[StatReportStrategy.APP_LAUNCH.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f46769a[StatReportStrategy.DEVELOPER.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f46769a[StatReportStrategy.BATCH.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f46769a[StatReportStrategy.ONLY_WIFI.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f46769a[StatReportStrategy.ONLY_WIFI_NO_CACHE.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
    }
}
