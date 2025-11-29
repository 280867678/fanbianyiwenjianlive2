package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzmj implements zzmk {

    /* renamed from: a */
    public static final zzdc<Boolean> f20922a;

    /* renamed from: b */
    public static final zzdc<Boolean> f20923b;

    /* renamed from: c */
    public static final zzdc<Boolean> f20924c;

    /* renamed from: d */
    public static final zzdc<Boolean> f20925d;

    /* renamed from: e */
    public static final zzdc<Boolean> f20926e;

    /* renamed from: f */
    public static final zzdc<Boolean> f20927f;

    static {
        zzdl zzdlVar = new zzdl(zzdd.m23917a("com.google.android.gms.measurement"));
        f20922a = zzdlVar.m23908a("measurement.gold.enhanced_ecommerce.format_logs", true);
        f20923b = zzdlVar.m23908a("measurement.gold.enhanced_ecommerce.log_nested_complex_events", true);
        f20924c = zzdlVar.m23908a("measurement.gold.enhanced_ecommerce.nested_param_daily_event_count", true);
        f20925d = zzdlVar.m23908a("measurement.gold.enhanced_ecommerce.updated_schema.client", true);
        f20926e = zzdlVar.m23908a("measurement.gold.enhanced_ecommerce.updated_schema.service", true);
        f20927f = zzdlVar.m23908a("measurement.gold.enhanced_ecommerce.upload_nested_complex_events", true);
    }

    @Override // com.google.android.gms.internal.measurement.zzmk
    /* renamed from: b */
    public final boolean mo22990b() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzmk
    /* renamed from: j */
    public final boolean mo22989j() {
        return f20926e.m23919c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzmk
    /* renamed from: k */
    public final boolean mo22988k() {
        return f20927f.m23919c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzmk
    /* renamed from: l */
    public final boolean mo22987l() {
        return f20922a.m23919c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzmk
    /* renamed from: m */
    public final boolean mo22986m() {
        return f20923b.m23919c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzmk
    /* renamed from: n */
    public final boolean mo22985n() {
        return f20924c.m23919c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzmk
    /* renamed from: o */
    public final boolean mo22984o() {
        return f20925d.m23919c().booleanValue();
    }
}
