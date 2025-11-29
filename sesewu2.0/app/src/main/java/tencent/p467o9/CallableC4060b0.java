package tencent.p467o9;

import java.util.concurrent.Callable;
import tencent.p374l9.Logger;

/* compiled from: CrashlyticsCore.java */
/* renamed from: tencent.o9.b0 */
/* loaded from: classes.dex */
public class CallableC4060b0 implements Callable<Boolean> {
    public final /* synthetic */ CrashlyticsCore this$0;

    public CallableC4060b0(CrashlyticsCore a0Var) {
        this.this$0 = a0Var;
    }

    @Override // java.util.concurrent.Callable
    public Boolean call() {
        C4082v vVar = this.this$0.f16212f;
        boolean z = true;
        if (!vVar.f16318c.m5427b().exists()) {
            String f = vVar.m5378f();
            if (f == null || !vVar.f16324i.mo7189d(f)) {
                z = false;
            }
        } else {
            Logger.f13258a.m7184e("Found previous crash marker.");
            vVar.f16318c.m5427b().delete();
        }
        return Boolean.valueOf(z);
    }
}
