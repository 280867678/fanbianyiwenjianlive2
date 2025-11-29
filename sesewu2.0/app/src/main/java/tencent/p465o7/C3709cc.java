package tencent.p465o7;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.o7.cc */
/* loaded from: classes.dex */
public final class C3709cc implements AbstractC3694bc {

    /* renamed from: a */
    public static final AbstractC3688b6 f15588a;

    static {
        C4045z5 z5Var = new C4045z5(null, C3957t5.m5687a("com.google.android.gms.measurement"), false, true);
        z5Var.m5483b("measurement.id.lifecycle.app_in_background_parameter", 0L);
        z5Var.m5482c("measurement.lifecycle.app_backgrounded_tracking", true);
        f15588a = z5Var.m5482c("measurement.lifecycle.app_in_background_parameter", false);
        z5Var.m5483b("measurement.id.lifecycle.app_backgrounded_tracking", 0L);
    }

    @Override // tencent.p465o7.AbstractC3694bc
    /* renamed from: c */
    public final boolean mo6307c() {
        return ((Boolean) f15588a.m6361b()).booleanValue();
    }
}
