package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class ra implements oa {

    /* renamed from: a  reason: collision with root package name */
    private static final m1<Boolean> f6305a;

    /* renamed from: b  reason: collision with root package name */
    private static final m1<Double> f6306b;

    /* renamed from: c  reason: collision with root package name */
    private static final m1<Long> f6307c;

    /* renamed from: d  reason: collision with root package name */
    private static final m1<Long> f6308d;
    private static final m1<String> e;

    static {
        s1 s1Var = new s1(n1.a("com.google.android.gms.measurement"));
        f6305a = s1Var.a("measurement.test.boolean_flag", false);
        f6306b = s1Var.a("measurement.test.double_flag", -3.0d);
        f6307c = s1Var.a("measurement.test.int_flag", -2L);
        f6308d = s1Var.a("measurement.test.long_flag", -1L);
        e = s1Var.a("measurement.test.string_flag", "---");
    }

    @Override // com.google.android.gms.internal.measurement.oa
    public final long c() {
        return f6307c.b().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.oa
    public final long d() {
        return f6308d.b().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.oa
    public final String e() {
        return e.b();
    }

    @Override // com.google.android.gms.internal.measurement.oa
    public final boolean zza() {
        return f6305a.b().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.oa
    public final double zzb() {
        return f6306b.b().doubleValue();
    }
}
