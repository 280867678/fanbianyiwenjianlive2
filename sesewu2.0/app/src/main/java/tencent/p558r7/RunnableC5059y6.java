package tencent.p558r7;

import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;
import tencent.p090c7.C1257d;
import tencent.p465o7.AbstractC3698c1;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@20.1.2 */
/* renamed from: tencent.r7.y6 */
/* loaded from: classes.dex */
public final class RunnableC5059y6 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AbstractC3698c1 f19552a;

    /* renamed from: b */
    public final /* synthetic */ C5016v f19553b;

    /* renamed from: c */
    public final /* synthetic */ String f19554c;

    /* renamed from: d */
    public final /* synthetic */ AppMeasurementDynamiteService f19555d;

    public RunnableC5059y6(AppMeasurementDynamiteService appMeasurementDynamiteService, AbstractC3698c1 c1Var, C5016v vVar, String str) {
        this.f19555d = appMeasurementDynamiteService;
        this.f19552a = c1Var;
        this.f19553b = vVar;
        this.f19554c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4773a9 y = this.f19555d.f1935a.m4153y();
        AbstractC3698c1 c1Var = this.f19552a;
        C5016v vVar = this.f19553b;
        String str = this.f19554c;
        y.mo4266h();
        y.m4334i();
        C4943oa A = y.f18755a.m4178A();
        Objects.requireNonNull(A);
        if (C1257d.f6603b.m9499a(A.f18755a.f18949a, 12451000) != 0) {
            y.f18755a.mo4174d().f19581i.m3909a("Not bundling data. Service unavailable or out of date");
            y.f18755a.m4178A().m4033F(c1Var, new byte[0]);
            return;
        }
        y.m4345t(new RunnableC4893k8(y, vVar, str, c1Var));
    }
}
