package tencent.p558r7;

import android.content.ComponentName;
import android.content.Context;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.w8 */
/* loaded from: classes.dex */
public final class RunnableC5037w8 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ ServiceConnectionC5073z8 f19518a;

    public RunnableC5037w8(ServiceConnectionC5073z8 z8Var) {
        this.f19518a = z8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4773a9 a9Var = this.f19518a.f19602c;
        Context context = a9Var.f18755a.f18949a;
        C4776b bVar = this.f19518a.f19602c.f18755a.f18954f;
        C4773a9.m4342w(a9Var, new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementService"));
    }
}
