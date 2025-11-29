package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzdl {

    /* renamed from: a */
    public final String f20395a;

    /* renamed from: b */
    public final Uri f20396b;

    /* renamed from: c */
    public final String f20397c;

    /* renamed from: d */
    public final String f20398d;

    /* renamed from: e */
    public final boolean f20399e;

    /* renamed from: f */
    public final boolean f20400f;

    /* renamed from: g */
    public final boolean f20401g;

    /* renamed from: h */
    public final boolean f20402h;

    /* renamed from: i */
    public final zzdv<Context, Boolean> f20403i;

    public zzdl(Uri uri) {
        this(null, uri, "", "", false, false, false, false, null);
    }

    /* renamed from: a */
    public final zzdc<Long> m23910a(String str, long j) {
        zzdc<Long> b;
        b = zzdc.m23922b(this, str, j, true);
        return b;
    }

    public zzdl(String str, Uri uri, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4, zzdv<Context, Boolean> zzdvVar) {
        this.f20395a = null;
        this.f20396b = uri;
        this.f20397c = str2;
        this.f20398d = str3;
        this.f20399e = false;
        this.f20400f = false;
        this.f20401g = false;
        this.f20402h = false;
        this.f20403i = null;
    }

    /* renamed from: a */
    public final zzdc<Boolean> m23908a(String str, boolean z) {
        zzdc<Boolean> b;
        b = zzdc.m23920b(this, str, z, true);
        return b;
    }

    /* renamed from: a */
    public final zzdc<Double> m23911a(String str, double d) {
        zzdc<Double> b;
        b = zzdc.m23923b(this, str, -3.0d, true);
        return b;
    }

    /* renamed from: a */
    public final zzdc<String> m23909a(String str, String str2) {
        zzdc<String> b;
        b = zzdc.m23921b(this, str, str2, true);
        return b;
    }
}
