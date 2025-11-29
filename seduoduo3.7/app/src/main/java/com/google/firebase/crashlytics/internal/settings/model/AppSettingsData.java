package com.google.firebase.crashlytics.internal.settings.model;

/* loaded from: classes2.dex */
public class AppSettingsData {

    /* renamed from: a */
    public final String f27440a;

    /* renamed from: b */
    public final String f27441b;

    /* renamed from: c */
    public final String f27442c;

    /* renamed from: d */
    public final String f27443d;

    /* renamed from: e */
    public final String f27444e;

    /* renamed from: f */
    public final String f27445f;

    /* renamed from: g */
    public final boolean f27446g;

    /* renamed from: h */
    public final int f27447h;

    /* renamed from: i */
    public final int f27448i;

    public AppSettingsData(String str, String str2, String str3, String str4, String str5, String str6, boolean z, int i, int i2) {
        this.f27440a = str;
        this.f27441b = str2;
        this.f27442c = str3;
        this.f27443d = str4;
        this.f27444e = str5;
        this.f27445f = str6;
        this.f27446g = z;
        this.f27447h = i;
        this.f27448i = i2;
    }

    public AppSettingsData(String str, String str2, String str3, String str4, boolean z) {
        this(str, str2, str3, str4, null, null, z, 0, 0);
    }
}
