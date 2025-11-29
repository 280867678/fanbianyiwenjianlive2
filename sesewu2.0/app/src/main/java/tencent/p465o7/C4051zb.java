package tencent.p465o7;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.o7.zb */
/* loaded from: classes.dex */
public final class C4051zb implements AbstractC4037yb {

    /* renamed from: a */
    public static final AbstractC3688b6 f16183a;

    static {
        C4045z5 z5Var = new C4045z5(null, C3957t5.m5687a("com.google.android.gms.measurement"), false, true);
        z5Var.m5482c("measurement.sdk.collection.enable_extend_user_property_size", true);
        z5Var.m5482c("measurement.sdk.collection.last_deep_link_referrer2", true);
        f16183a = z5Var.m5482c("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        z5Var.m5483b("measurement.id.sdk.collection.last_deep_link_referrer2", 0L);
    }

    @Override // tencent.p465o7.AbstractC4037yb
    /* renamed from: c */
    public final boolean mo5446c() {
        return ((Boolean) f16183a.m6361b()).booleanValue();
    }
}
