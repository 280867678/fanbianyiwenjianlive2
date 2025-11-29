package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzoe implements zzob {

    /* renamed from: a */
    public static final zzdc<Long> f20989a;

    /* renamed from: b */
    public static final zzdc<Boolean> f20990b;

    /* renamed from: c */
    public static final zzdc<Boolean> f20991c;

    /* renamed from: d */
    public static final zzdc<Boolean> f20992d;

    /* renamed from: e */
    public static final zzdc<Long> f20993e;

    static {
        zzdl zzdlVar = new zzdl(zzdd.m23917a("com.google.android.gms.measurement"));
        f20989a = zzdlVar.m23910a("measurement.id.lifecycle.app_in_background_parameter", 0L);
        f20990b = zzdlVar.m23908a("measurement.lifecycle.app_backgrounded_engagement", false);
        f20991c = zzdlVar.m23908a("measurement.lifecycle.app_backgrounded_tracking", true);
        f20992d = zzdlVar.m23908a("measurement.lifecycle.app_in_background_parameter", false);
        f20993e = zzdlVar.m23910a("measurement.id.lifecycle.app_backgrounded_tracking", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.zzob
    /* renamed from: b */
    public final boolean mo22913b() {
        return f20990b.m23919c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzob
    /* renamed from: l */
    public final boolean mo22912l() {
        return f20991c.m23919c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzob
    /* renamed from: m */
    public final boolean mo22911m() {
        return f20992d.m23919c().booleanValue();
    }
}
