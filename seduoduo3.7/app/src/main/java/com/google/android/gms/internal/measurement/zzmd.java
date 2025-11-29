package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzmd implements zzme {

    /* renamed from: a */
    public static final zzdc<Boolean> f20911a;

    /* renamed from: b */
    public static final zzdc<Boolean> f20912b;

    /* renamed from: c */
    public static final zzdc<Long> f20913c;

    static {
        zzdl zzdlVar = new zzdl(zzdd.m23917a("com.google.android.gms.measurement"));
        f20911a = zzdlVar.m23908a("measurement.client.consent_state_v1", false);
        f20912b = zzdlVar.m23908a("measurement.service.consent_state_v1_W33", false);
        f20913c = zzdlVar.m23910a("measurement.service.storage_consent_support_version", 203290L);
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    /* renamed from: b */
    public final boolean mo23003b() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    /* renamed from: l */
    public final boolean mo23002l() {
        return f20911a.m23919c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    /* renamed from: m */
    public final boolean mo23001m() {
        return f20912b.m23919c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    /* renamed from: n */
    public final long mo23000n() {
        return f20913c.m23919c().longValue();
    }
}
