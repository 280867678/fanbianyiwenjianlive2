package tencent.p465o7;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.o7.kb */
/* loaded from: classes.dex */
public final class C3828kb implements AbstractC3813jb {

    /* renamed from: a */
    public static final AbstractC3688b6 f15770a;

    /* renamed from: b */
    public static final AbstractC3688b6 f15771b;

    static {
        C4045z5 a = new C4045z5(null, C3957t5.m5687a("com.google.android.gms.measurement"), true, false).m5484a();
        a.m5482c("measurement.collection.event_safelist", true);
        f15770a = a.m5482c("measurement.service.store_null_safelist", true);
        f15771b = a.m5482c("measurement.service.store_safelist", true);
    }

    @Override // tencent.p465o7.AbstractC3813jb
    /* renamed from: c */
    public final boolean mo6079c() {
        return true;
    }

    @Override // tencent.p465o7.AbstractC3813jb
    /* renamed from: d */
    public final boolean mo6078d() {
        return ((Boolean) f15770a.m6361b()).booleanValue();
    }

    @Override // tencent.p465o7.AbstractC3813jb
    /* renamed from: e */
    public final boolean mo6077e() {
        return ((Boolean) f15771b.m6361b()).booleanValue();
    }
}
