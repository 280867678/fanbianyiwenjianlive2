package tencent.p465o7;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.o7.pa */
/* loaded from: classes.dex */
public final class C3902pa implements AbstractC3887oa {

    /* renamed from: a */
    public static final AbstractC3688b6 f16013a;

    /* renamed from: b */
    public static final AbstractC3688b6 f16014b;

    /* renamed from: c */
    public static final AbstractC3688b6 f16015c;

    /* renamed from: d */
    public static final AbstractC3688b6 f16016d;

    /* renamed from: e */
    public static final AbstractC3688b6 f16017e;

    /* renamed from: f */
    public static final AbstractC3688b6 f16018f;

    static {
        C4045z5 a = new C4045z5(null, C3957t5.m5687a("com.google.android.gms.measurement"), true, false).m5484a();
        f16013a = a.m5482c("measurement.adid_zero.app_instance_id_fix", true);
        f16014b = a.m5482c("measurement.adid_zero.service", true);
        f16015c = a.m5482c("measurement.adid_zero.adid_uid", true);
        f16016d = a.m5482c("measurement.adid_zero.remove_lair_if_adidzero_false", true);
        f16017e = a.m5482c("measurement.adid_zero.remove_lair_if_userid_cleared", true);
        f16018f = a.m5482c("measurement.adid_zero.remove_lair_on_id_value_change_only", true);
    }

    @Override // tencent.p465o7.AbstractC3887oa
    /* renamed from: a */
    public final boolean mo5806a() {
        return ((Boolean) f16016d.m6361b()).booleanValue();
    }

    @Override // tencent.p465o7.AbstractC3887oa
    /* renamed from: c */
    public final boolean mo5805c() {
        return true;
    }

    @Override // tencent.p465o7.AbstractC3887oa
    /* renamed from: d */
    public final boolean mo5804d() {
        return ((Boolean) f16013a.m6361b()).booleanValue();
    }

    @Override // tencent.p465o7.AbstractC3887oa
    /* renamed from: e */
    public final boolean mo5803e() {
        return ((Boolean) f16014b.m6361b()).booleanValue();
    }

    @Override // tencent.p465o7.AbstractC3887oa
    /* renamed from: f */
    public final boolean mo5802f() {
        return ((Boolean) f16015c.m6361b()).booleanValue();
    }

    @Override // tencent.p465o7.AbstractC3887oa
    /* renamed from: g */
    public final boolean mo5801g() {
        return ((Boolean) f16018f.m6361b()).booleanValue();
    }

    @Override // tencent.p465o7.AbstractC3887oa
    /* renamed from: k */
    public final boolean mo5800k() {
        return ((Boolean) f16017e.m6361b()).booleanValue();
    }
}
