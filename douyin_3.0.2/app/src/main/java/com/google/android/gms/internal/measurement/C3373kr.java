package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.kr */
/* loaded from: classes.dex */
public final class C3373kr implements AbstractC3370ko {

    /* renamed from: a */
    private static final AbstractC3113bm<Boolean> f20407a;

    /* renamed from: b */
    private static final AbstractC3113bm<Double> f20408b;

    /* renamed from: c */
    private static final AbstractC3113bm<Long> f20409c;

    /* renamed from: d */
    private static final AbstractC3113bm<Long> f20410d;

    /* renamed from: e */
    private static final AbstractC3113bm<String> f20411e;

    @Override // com.google.android.gms.internal.measurement.AbstractC3370ko
    /* renamed from: a */
    public final boolean mo17364a() {
        return f20407a.m18141c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3370ko
    /* renamed from: b */
    public final double mo17363b() {
        return f20408b.m18141c().doubleValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3370ko
    /* renamed from: c */
    public final long mo17362c() {
        return f20409c.m18141c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3370ko
    /* renamed from: d */
    public final long mo17361d() {
        return f20410d.m18141c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3370ko
    /* renamed from: e */
    public final String mo17360e() {
        return f20411e.m18141c();
    }

    static {
        C3119bs bsVar = new C3119bs(C3114bn.m18139a("com.google.android.gms.measurement"));
        f20407a = bsVar.m18133a("measurement.test.boolean_flag", false);
        f20408b = bsVar.m18136a("measurement.test.double_flag", -3.0d);
        f20409c = bsVar.m18135a("measurement.test.int_flag", -2L);
        f20410d = bsVar.m18135a("measurement.test.long_flag", -1L);
        f20411e = bsVar.m18134a("measurement.test.string_flag", "---");
    }
}
