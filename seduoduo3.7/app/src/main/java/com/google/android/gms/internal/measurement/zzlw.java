package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzlw implements zzlt {

    /* renamed from: a */
    public static final zzdc<Boolean> f20866a;

    /* renamed from: b */
    public static final zzdc<Long> f20867b;

    static {
        zzdl zzdlVar = new zzdl(zzdd.m23917a("com.google.android.gms.measurement"));
        f20866a = zzdlVar.m23908a("measurement.sdk.attribution.cache", true);
        f20867b = zzdlVar.m23910a("measurement.sdk.attribution.cache.ttl", 604800000L);
    }

    @Override // com.google.android.gms.internal.measurement.zzlt
    /* renamed from: b */
    public final boolean mo23049b() {
        return f20866a.m23919c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzlt
    /* renamed from: l */
    public final long mo23048l() {
        return f20867b.m23919c().longValue();
    }
}
