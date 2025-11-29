package tencent.p465o7;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.o7.hb */
/* loaded from: classes.dex */
public final class C3783hb implements AbstractC3768gb {

    /* renamed from: a */
    public static final AbstractC3688b6 f15691a;

    /* renamed from: b */
    public static final AbstractC3688b6 f15692b;

    /* renamed from: c */
    public static final AbstractC3688b6 f15693c;

    /* renamed from: d */
    public static final AbstractC3688b6 f15694d;

    static {
        C4045z5 a = new C4045z5(null, C3957t5.m5687a("com.google.android.gms.measurement"), true, false).m5484a();
        f15691a = a.m5482c("measurement.enhanced_campaign.client", true);
        f15692b = a.m5482c("measurement.enhanced_campaign.service", true);
        f15693c = a.m5482c("measurement.enhanced_campaign.srsltid.client", false);
        f15694d = a.m5482c("measurement.enhanced_campaign.srsltid.service", false);
    }

    @Override // tencent.p465o7.AbstractC3768gb
    /* renamed from: a */
    public final boolean mo6176a() {
        return ((Boolean) f15694d.m6361b()).booleanValue();
    }

    @Override // tencent.p465o7.AbstractC3768gb
    /* renamed from: c */
    public final boolean mo6175c() {
        return true;
    }

    @Override // tencent.p465o7.AbstractC3768gb
    /* renamed from: d */
    public final boolean mo6174d() {
        return ((Boolean) f15691a.m6361b()).booleanValue();
    }

    @Override // tencent.p465o7.AbstractC3768gb
    /* renamed from: e */
    public final boolean mo6173e() {
        return ((Boolean) f15692b.m6361b()).booleanValue();
    }

    @Override // tencent.p465o7.AbstractC3768gb
    /* renamed from: f */
    public final boolean mo6172f() {
        return ((Boolean) f15693c.m6361b()).booleanValue();
    }
}
