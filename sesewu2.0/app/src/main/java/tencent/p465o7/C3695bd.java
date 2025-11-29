package tencent.p465o7;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.o7.bd */
/* loaded from: classes.dex */
public final class C3695bd implements AbstractC3680ad {

    /* renamed from: a */
    public static final AbstractC3688b6 f15569a;

    /* renamed from: b */
    public static final AbstractC3688b6 f15570b;

    static {
        C4045z5 a = new C4045z5(null, C3957t5.m5687a("com.google.android.gms.measurement"), true, false).m5484a();
        f15569a = a.m5482c("measurement.collection.enable_session_stitching_token.client.dev", false);
        f15570b = a.m5482c("measurement.collection.enable_session_stitching_token.service", false);
    }

    @Override // tencent.p465o7.AbstractC3680ad
    /* renamed from: c */
    public final boolean mo6323c() {
        return true;
    }

    @Override // tencent.p465o7.AbstractC3680ad
    /* renamed from: d */
    public final boolean mo6322d() {
        return ((Boolean) f15569a.m6361b()).booleanValue();
    }

    @Override // tencent.p465o7.AbstractC3680ad
    /* renamed from: e */
    public final boolean mo6321e() {
        return ((Boolean) f15570b.m6361b()).booleanValue();
    }
}
