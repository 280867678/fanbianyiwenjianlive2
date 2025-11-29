package com.google.firebase.crashlytics.internal.settings.model;

import com.google.firebase.crashlytics.internal.common.InstallIdProvider;

/* loaded from: classes2.dex */
public class SettingsRequest {

    /* renamed from: a */
    public final String f27458a;

    /* renamed from: b */
    public final String f27459b;

    /* renamed from: c */
    public final String f27460c;

    /* renamed from: d */
    public final String f27461d;

    /* renamed from: e */
    public final InstallIdProvider f27462e;

    /* renamed from: f */
    public final String f27463f;

    /* renamed from: g */
    public final String f27464g;

    /* renamed from: h */
    public final String f27465h;

    /* renamed from: i */
    public final int f27466i;

    public SettingsRequest(String str, String str2, String str3, String str4, InstallIdProvider installIdProvider, String str5, String str6, String str7, int i) {
        this.f27458a = str;
        this.f27459b = str2;
        this.f27460c = str3;
        this.f27461d = str4;
        this.f27462e = installIdProvider;
        this.f27463f = str5;
        this.f27464g = str6;
        this.f27465h = str7;
        this.f27466i = i;
    }
}
