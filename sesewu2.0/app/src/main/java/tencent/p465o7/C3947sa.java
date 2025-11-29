package tencent.p465o7;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.o7.sa */
/* loaded from: classes.dex */
public final class C3947sa implements AbstractC3932ra {

    /* renamed from: a */
    public static final AbstractC3688b6 f16067a;

    static {
        C4045z5 z5Var = new C4045z5(null, C3957t5.m5687a("com.google.android.gms.measurement"), false, true);
        f16067a = z5Var.m5482c("measurement.androidId.delete_feature", true);
        z5Var.m5482c("measurement.log_androidId_enabled", false);
    }

    @Override // tencent.p465o7.AbstractC3932ra
    /* renamed from: c */
    public final boolean mo5726c() {
        return ((Boolean) f16067a.m6361b()).booleanValue();
    }
}
