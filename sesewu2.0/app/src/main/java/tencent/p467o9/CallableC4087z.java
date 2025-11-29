package tencent.p467o9;

import java.util.concurrent.Callable;
import tencent.p620t7.AbstractC5415h;
import tencent.p684v9.SettingsDataProvider;

/* compiled from: CrashlyticsCore.java */
/* renamed from: tencent.o9.z */
/* loaded from: classes.dex */
public class CallableC4087z implements Callable<AbstractC5415h<Void>> {

    /* renamed from: a */
    public final /* synthetic */ SettingsDataProvider f16336a;
    public final /* synthetic */ CrashlyticsCore this$0;

    public CallableC4087z(CrashlyticsCore a0Var, SettingsDataProvider fVar) {
        this.this$0 = a0Var;
        this.f16336a = fVar;
    }

    @Override // java.util.concurrent.Callable
    public AbstractC5415h<Void> call() {
        return CrashlyticsCore.m5432a(this.this$0, this.f16336a);
    }
}
