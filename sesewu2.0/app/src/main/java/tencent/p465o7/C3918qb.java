package tencent.p465o7;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.o7.qb */
/* loaded from: classes.dex */
public final class C3918qb implements AbstractC3903pb {

    /* renamed from: a */
    public static final AbstractC3688b6 f16035a;

    static {
        C4045z5 z5Var = new C4045z5(null, C3957t5.m5687a("com.google.android.gms.measurement"), false, true);
        z5Var.m5482c("measurement.client.consent.suppress_1p_in_ga4f_install", true);
        f16035a = z5Var.m5482c("measurement.client.consent.gmpappid_worker_thread_fix", true);
    }

    @Override // tencent.p465o7.AbstractC3903pb
    /* renamed from: c */
    public final boolean mo5782c() {
        return true;
    }

    @Override // tencent.p465o7.AbstractC3903pb
    /* renamed from: d */
    public final boolean mo5781d() {
        return ((Boolean) f16035a.m6361b()).booleanValue();
    }
}
