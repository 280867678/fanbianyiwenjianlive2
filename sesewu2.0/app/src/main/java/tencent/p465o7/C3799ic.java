package tencent.p465o7;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.o7.ic */
/* loaded from: classes.dex */
public final class C3799ic implements AbstractC3784hc {

    /* renamed from: a */
    public static final AbstractC3688b6 f15722a;

    /* renamed from: b */
    public static final AbstractC3688b6 f15723b;

    /* renamed from: c */
    public static final AbstractC3688b6 f15724c;

    /* renamed from: d */
    public static final AbstractC3688b6 f15725d;

    /* renamed from: e */
    public static final AbstractC3688b6 f15726e;

    static {
        C4045z5 z5Var = new C4045z5(null, C3957t5.m5687a("com.google.android.gms.measurement"), false, true);
        f15722a = z5Var.m5482c("measurement.test.boolean_flag", false);
        f15723b = new C4017x5(z5Var, Double.valueOf(-3.0d));
        f15724c = z5Var.m5483b("measurement.test.int_flag", -2L);
        f15725d = z5Var.m5483b("measurement.test.long_flag", -1L);
        f15726e = new C4031y5(z5Var, "measurement.test.string_flag", "---");
    }

    @Override // tencent.p465o7.AbstractC3784hc
    /* renamed from: a */
    public final boolean mo6115a() {
        return ((Boolean) f15722a.m6361b()).booleanValue();
    }

    @Override // tencent.p465o7.AbstractC3784hc
    /* renamed from: c */
    public final double mo6114c() {
        return ((Double) f15723b.m6361b()).doubleValue();
    }

    @Override // tencent.p465o7.AbstractC3784hc
    /* renamed from: d */
    public final long mo6113d() {
        return ((Long) f15724c.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3784hc
    /* renamed from: e */
    public final long mo6112e() {
        return ((Long) f15725d.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3784hc
    /* renamed from: f */
    public final String mo6111f() {
        return (String) f15726e.m6361b();
    }
}
