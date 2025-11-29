package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzok implements zzoh {

    /* renamed from: a */
    public static final zzdc<Long> f21000a;

    /* renamed from: b */
    public static final zzdc<Long> f21001b;

    static {
        zzdl zzdlVar = new zzdl(zzdd.m23917a("com.google.android.gms.measurement"));
        f21000a = zzdlVar.m23910a("measurement.id.max_bundles_per_iteration", 0L);
        f21001b = zzdlVar.m23910a("measurement.max_bundles_per_iteration", 2L);
    }

    @Override // com.google.android.gms.internal.measurement.zzoh
    /* renamed from: b */
    public final long mo22905b() {
        return f21001b.m23919c().longValue();
    }
}
