package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zznm implements zznj {

    /* renamed from: a */
    public static final zzdc<Boolean> f20962a;

    /* renamed from: b */
    public static final zzdc<Boolean> f20963b;

    /* renamed from: c */
    public static final zzdc<Long> f20964c;

    static {
        zzdl zzdlVar = new zzdl(zzdd.m23917a("com.google.android.gms.measurement"));
        f20962a = zzdlVar.m23908a("measurement.collection.efficient_engagement_reporting_enabled_2", true);
        f20963b = zzdlVar.m23908a("measurement.collection.redundant_engagement_removal_enabled", false);
        f20964c = zzdlVar.m23910a("measurement.id.collection.redundant_engagement_removal_enabled", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.zznj
    /* renamed from: b */
    public final boolean mo22946b() {
        return f20962a.m23919c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznj
    /* renamed from: l */
    public final boolean mo22945l() {
        return f20963b.m23919c().booleanValue();
    }
}
