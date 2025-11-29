package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zznt implements zznu {

    /* renamed from: a */
    public static final zzdc<Boolean> f20971a;

    /* renamed from: b */
    public static final zzdc<Boolean> f20972b;

    /* renamed from: c */
    public static final zzdc<Boolean> f20973c;

    /* renamed from: d */
    public static final zzdc<Long> f20974d;

    static {
        zzdl zzdlVar = new zzdl(zzdd.m23917a("com.google.android.gms.measurement"));
        f20971a = zzdlVar.m23908a("measurement.client.global_params", true);
        f20972b = zzdlVar.m23908a("measurement.service.global_params_in_payload", true);
        f20973c = zzdlVar.m23908a("measurement.service.global_params", true);
        f20974d = zzdlVar.m23910a("measurement.id.service.global_params", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.zznu
    /* renamed from: b */
    public final boolean mo22935b() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zznu
    /* renamed from: l */
    public final boolean mo22934l() {
        return f20971a.m23919c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznu
    /* renamed from: m */
    public final boolean mo22933m() {
        return f20972b.m23919c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznu
    /* renamed from: n */
    public final boolean mo22932n() {
        return f20973c.m23919c().booleanValue();
    }
}
