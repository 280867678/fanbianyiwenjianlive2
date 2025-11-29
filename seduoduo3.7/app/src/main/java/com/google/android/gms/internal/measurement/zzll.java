package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzll implements zzlm {

    /* renamed from: a */
    public static final zzdc<Boolean> f20851a;

    /* renamed from: b */
    public static final zzdc<Boolean> f20852b;

    /* renamed from: c */
    public static final zzdc<Boolean> f20853c;

    /* renamed from: d */
    public static final zzdc<Long> f20854d;

    static {
        zzdl zzdlVar = new zzdl(zzdd.m23917a("com.google.android.gms.measurement"));
        f20851a = zzdlVar.m23908a("measurement.client.ad_impression.dev", false);
        f20852b = zzdlVar.m23908a("measurement.service.separate_public_internal_event_blacklisting", false);
        f20853c = zzdlVar.m23908a("measurement.service.ad_impression", false);
        f20854d = zzdlVar.m23910a("measurement.id.service.ad_impression", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.zzlm
    /* renamed from: b */
    public final boolean mo23092b() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzlm
    /* renamed from: l */
    public final boolean mo23091l() {
        return f20851a.m23919c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzlm
    /* renamed from: m */
    public final boolean mo23090m() {
        return f20852b.m23919c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzlm
    /* renamed from: n */
    public final boolean mo23089n() {
        return f20853c.m23919c().booleanValue();
    }
}
