package tencent.p558r7;

import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import tencent.p465o7.AbstractC3698c1;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@20.1.2 */
/* renamed from: tencent.r7.y7 */
/* loaded from: classes.dex */
public final class RunnableC5060y7 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AbstractC3698c1 f19556a;

    /* renamed from: b */
    public final /* synthetic */ String f19557b;

    /* renamed from: c */
    public final /* synthetic */ String f19558c;

    /* renamed from: d */
    public final /* synthetic */ boolean f19559d;

    /* renamed from: e */
    public final /* synthetic */ AppMeasurementDynamiteService f19560e;

    public RunnableC5060y7(AppMeasurementDynamiteService appMeasurementDynamiteService, AbstractC3698c1 c1Var, String str, String str2, boolean z) {
        this.f19560e = appMeasurementDynamiteService;
        this.f19556a = c1Var;
        this.f19557b = str;
        this.f19558c = str2;
        this.f19559d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4773a9 y = this.f19560e.f1935a.m4153y();
        AbstractC3698c1 c1Var = this.f19556a;
        String str = this.f19557b;
        String str2 = this.f19558c;
        boolean z = this.f19559d;
        y.mo4266h();
        y.m4334i();
        y.m4345t(new RunnableC4785b8(y, str, str2, y.m4348q(false), z, c1Var));
    }
}
