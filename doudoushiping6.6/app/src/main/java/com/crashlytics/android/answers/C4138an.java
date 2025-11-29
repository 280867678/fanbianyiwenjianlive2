package com.crashlytics.android.answers;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.crashlytics.android.answers.an */
/* loaded from: classes2.dex */
public final class C4138an {

    /* renamed from: a */
    public final String f12071a;

    /* renamed from: b */
    public final String f12072b;

    /* renamed from: c */
    public final String f12073c;

    /* renamed from: d */
    public final Boolean f12074d;

    /* renamed from: e */
    public final String f12075e;

    /* renamed from: f */
    public final String f12076f;

    /* renamed from: g */
    public final String f12077g;

    /* renamed from: h */
    public final String f12078h;

    /* renamed from: i */
    public final String f12079i;

    /* renamed from: j */
    public final String f12080j;

    /* renamed from: k */
    private String f12081k;

    public C4138an(String str, String str2, String str3, Boolean bool, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.f12071a = str;
        this.f12072b = str2;
        this.f12073c = str3;
        this.f12074d = bool;
        this.f12075e = str4;
        this.f12076f = str5;
        this.f12077g = str6;
        this.f12078h = str7;
        this.f12079i = str8;
        this.f12080j = str9;
    }

    public String toString() {
        if (this.f12081k == null) {
            this.f12081k = "appBundleId=" + this.f12071a + ", executionId=" + this.f12072b + ", installationId=" + this.f12073c + ", limitAdTrackingEnabled=" + this.f12074d + ", betaDeviceToken=" + this.f12075e + ", buildId=" + this.f12076f + ", osVersion=" + this.f12077g + ", deviceModel=" + this.f12078h + ", appVersionCode=" + this.f12079i + ", appVersionName=" + this.f12080j;
        }
        return this.f12081k;
    }
}
