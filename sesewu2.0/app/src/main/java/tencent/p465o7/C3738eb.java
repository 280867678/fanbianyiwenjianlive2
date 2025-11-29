package tencent.p465o7;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.o7.eb */
/* loaded from: classes.dex */
public final class C3738eb implements AbstractC3723db {

    /* renamed from: a */
    public static final AbstractC3688b6 f15641a;

    static {
        C4045z5 z5Var = new C4045z5(null, C3957t5.m5687a("com.google.android.gms.measurement"), false, true);
        z5Var.m5482c("measurement.client.consent_state_v1", true);
        z5Var.m5482c("measurement.client.3p_consent_state_v1", true);
        z5Var.m5482c("measurement.service.consent_state_v1_W36", true);
        f15641a = z5Var.m5483b("measurement.service.storage_consent_support_version", 203600L);
    }

    @Override // tencent.p465o7.AbstractC3723db
    /* renamed from: c */
    public final long mo6249c() {
        return ((Long) f15641a.m6361b()).longValue();
    }
}
