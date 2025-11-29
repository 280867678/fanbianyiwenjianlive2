package tencent.p558r7;

import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import tencent.p465o7.AbstractC3698c1;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@20.1.2 */
/* renamed from: tencent.r7.z9 */
/* loaded from: classes.dex */
public final class RunnableC5074z9 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AbstractC3698c1 f19603a;

    /* renamed from: b */
    public final /* synthetic */ String f19604b;

    /* renamed from: c */
    public final /* synthetic */ String f19605c;

    /* renamed from: d */
    public final /* synthetic */ AppMeasurementDynamiteService f19606d;

    public RunnableC5074z9(AppMeasurementDynamiteService appMeasurementDynamiteService, AbstractC3698c1 c1Var, String str, String str2) {
        this.f19606d = appMeasurementDynamiteService;
        this.f19603a = c1Var;
        this.f19604b = str;
        this.f19605c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4773a9 y = this.f19606d.f1935a.m4153y();
        AbstractC3698c1 c1Var = this.f19603a;
        String str = this.f19604b;
        String str2 = this.f19605c;
        y.mo4266h();
        y.m4334i();
        y.m4345t(new RunnableC4977r8(y, str, str2, y.m4348q(false), c1Var));
    }
}
