package tencent.p558r7;

import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import tencent.p465o7.AbstractC3698c1;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@20.1.2 */
/* renamed from: tencent.r7.a6 */
/* loaded from: classes.dex */
public final class RunnableC4770a6 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AbstractC3698c1 f18655a;

    /* renamed from: b */
    public final /* synthetic */ AppMeasurementDynamiteService f18656b;

    public RunnableC4770a6(AppMeasurementDynamiteService appMeasurementDynamiteService, AbstractC3698c1 c1Var) {
        this.f18656b = appMeasurementDynamiteService;
        this.f18655a = c1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4773a9 y = this.f18656b.f1935a.m4153y();
        AbstractC3698c1 c1Var = this.f18655a;
        y.mo4266h();
        y.m4334i();
        y.m4345t(new RunnableC4833f8(y, y.m4348q(false), c1Var));
    }
}
