package tencent.p343k9;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import tencent.p467o9.C4077q0;
import tencent.p467o9.CallableC4087z;
import tencent.p467o9.CrashlyticsCore;
import tencent.p467o9.RunnableC4074p0;
import tencent.p620t7.C5416i;
import tencent.p684v9.C5853e;

/* compiled from: FirebaseCrashlytics.java */
/* renamed from: tencent.k9.h */
/* loaded from: classes.dex */
public class CallableC2878h implements Callable<Void> {

    /* renamed from: a */
    public final /* synthetic */ boolean f12744a;

    /* renamed from: b */
    public final /* synthetic */ CrashlyticsCore f12745b;

    /* renamed from: c */
    public final /* synthetic */ C5853e f12746c;

    public CallableC2878h(boolean z, CrashlyticsCore a0Var, C5853e eVar) {
        this.f12744a = z;
        this.f12745b = a0Var;
        this.f12746c = eVar;
    }

    @Override // java.util.concurrent.Callable
    public Void call() {
        if (!this.f12744a) {
            return null;
        }
        CrashlyticsCore a0Var = this.f12745b;
        C5853e eVar = this.f12746c;
        ExecutorService executorService = a0Var.f16217k;
        CallableC4087z zVar = new CallableC4087z(a0Var, eVar);
        ExecutorService executorService2 = C4077q0.f16308a;
        executorService.execute(new RunnableC4074p0(zVar, new C5416i()));
        return null;
    }
}
