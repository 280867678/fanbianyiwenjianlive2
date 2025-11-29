package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzoq implements zzon {

    /* renamed from: a */
    public static final zzdc<Boolean> f21007a;

    /* renamed from: b */
    public static final zzdc<Double> f21008b;

    /* renamed from: c */
    public static final zzdc<Long> f21009c;

    /* renamed from: d */
    public static final zzdc<Long> f21010d;

    /* renamed from: e */
    public static final zzdc<String> f21011e;

    static {
        zzdl zzdlVar = new zzdl(zzdd.m23917a("com.google.android.gms.measurement"));
        f21007a = zzdlVar.m23908a("measurement.test.boolean_flag", false);
        f21008b = zzdlVar.m23911a("measurement.test.double_flag", -3.0d);
        f21009c = zzdlVar.m23910a("measurement.test.int_flag", -2L);
        f21010d = zzdlVar.m23910a("measurement.test.long_flag", -1L);
        f21011e = zzdlVar.m23909a("measurement.test.string_flag", "---");
    }

    @Override // com.google.android.gms.internal.measurement.zzon
    /* renamed from: b */
    public final boolean mo22897b() {
        return f21007a.m23919c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzon
    /* renamed from: l */
    public final double mo22896l() {
        return f21008b.m23919c().doubleValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzon
    /* renamed from: m */
    public final long mo22895m() {
        return f21009c.m23919c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzon
    /* renamed from: n */
    public final long mo22894n() {
        return f21010d.m23919c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzon
    /* renamed from: o */
    public final String mo22893o() {
        return f21011e.m23919c();
    }
}
