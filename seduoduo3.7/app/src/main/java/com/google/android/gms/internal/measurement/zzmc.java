package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzmc implements zzlz {

    /* renamed from: a */
    public static final zzdc<Boolean> f20908a;

    /* renamed from: b */
    public static final zzdc<Boolean> f20909b;

    /* renamed from: c */
    public static final zzdc<Long> f20910c;

    static {
        zzdl zzdlVar = new zzdl(zzdd.m23917a("com.google.android.gms.measurement"));
        f20908a = zzdlVar.m23908a("measurement.service.configurable_service_limits", true);
        f20909b = zzdlVar.m23908a("measurement.client.configurable_service_limits", true);
        f20910c = zzdlVar.m23910a("measurement.id.service.configurable_service_limits", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.zzlz
    /* renamed from: b */
    public final boolean mo23006b() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzlz
    /* renamed from: l */
    public final boolean mo23005l() {
        return f20908a.m23919c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzlz
    /* renamed from: m */
    public final boolean mo23004m() {
        return f20909b.m23919c().booleanValue();
    }
}
