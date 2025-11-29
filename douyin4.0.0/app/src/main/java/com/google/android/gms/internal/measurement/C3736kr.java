package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.kr */
/* loaded from: classes.dex */
public final class C3736kr implements AbstractC3733ko {

    /* renamed from: a */
    private static final AbstractC3476bm<Boolean> f22433a;

    /* renamed from: b */
    private static final AbstractC3476bm<Double> f22434b;

    /* renamed from: c */
    private static final AbstractC3476bm<Long> f22435c;

    /* renamed from: d */
    private static final AbstractC3476bm<Long> f22436d;

    /* renamed from: e */
    private static final AbstractC3476bm<String> f22437e;

    @Override // com.google.android.gms.internal.measurement.AbstractC3733ko
    /* renamed from: a */
    public final boolean mo19949a() {
        return f22433a.m20726c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3733ko
    /* renamed from: b */
    public final double mo19948b() {
        return f22434b.m20726c().doubleValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3733ko
    /* renamed from: c */
    public final long mo19947c() {
        return f22435c.m20726c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3733ko
    /* renamed from: d */
    public final long mo19946d() {
        return f22436d.m20726c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3733ko
    /* renamed from: e */
    public final String mo19945e() {
        return f22437e.m20726c();
    }

    static {
        C3482bs bsVar = new C3482bs(C3477bn.m20724a("com.google.android.gms.measurement"));
        f22433a = bsVar.m20718a("measurement.test.boolean_flag", false);
        f22434b = bsVar.m20721a("measurement.test.double_flag", -3.0d);
        f22435c = bsVar.m20720a("measurement.test.int_flag", -2L);
        f22436d = bsVar.m20720a("measurement.test.long_flag", -1L);
        f22437e = bsVar.m20719a("measurement.test.string_flag", "---");
    }
}
