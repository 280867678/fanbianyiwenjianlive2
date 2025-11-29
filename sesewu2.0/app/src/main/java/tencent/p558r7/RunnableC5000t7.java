package tencent.p558r7;

import android.os.Bundle;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.t7 */
/* loaded from: classes.dex */
public final class RunnableC5000t7 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Bundle f19439a;

    /* renamed from: b */
    public final /* synthetic */ C4988s7 f19440b;

    /* renamed from: c */
    public final /* synthetic */ C4988s7 f19441c;

    /* renamed from: d */
    public final /* synthetic */ long f19442d;

    /* renamed from: e */
    public final /* synthetic */ C4772a8 f19443e;

    public RunnableC5000t7(C4772a8 a8Var, Bundle bundle, C4988s7 s7Var, C4988s7 s7Var2, long j) {
        this.f19443e = a8Var;
        this.f19439a = bundle;
        this.f19440b = s7Var;
        this.f19441c = s7Var2;
        this.f19442d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4772a8 a8Var = this.f19443e;
        Bundle bundle = this.f19439a;
        C4988s7 s7Var = this.f19440b;
        C4988s7 s7Var2 = this.f19441c;
        long j = this.f19442d;
        bundle.remove("screen_name");
        bundle.remove("screen_class");
        a8Var.m4360m(s7Var, s7Var2, j, true, a8Var.f18755a.m4178A().m3988s0(null, "screen_view", bundle, null, false));
    }
}
