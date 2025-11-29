package tencent.p465o7;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.o7.wb */
/* loaded from: classes.dex */
public final class C4008wb implements AbstractC3993vb {

    /* renamed from: a */
    public static final AbstractC3688b6 f16127a;

    static {
        C4045z5 z5Var = new C4045z5(null, C3957t5.m5687a("com.google.android.gms.measurement"), false, true);
        f16127a = z5Var.m5482c("measurement.client.sessions.check_on_reset_and_enable2", true);
        z5Var.m5482c("measurement.client.sessions.check_on_startup", true);
        z5Var.m5482c("measurement.client.sessions.start_session_before_view_screen", true);
    }

    @Override // tencent.p465o7.AbstractC3993vb
    /* renamed from: c */
    public final boolean mo5592c() {
        return true;
    }

    @Override // tencent.p465o7.AbstractC3993vb
    /* renamed from: d */
    public final boolean mo5591d() {
        return ((Boolean) f16127a.m6361b()).booleanValue();
    }
}
