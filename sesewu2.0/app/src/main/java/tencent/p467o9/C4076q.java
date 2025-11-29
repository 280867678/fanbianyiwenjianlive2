package tencent.p467o9;

import java.util.Arrays;
import java.util.concurrent.Executor;
import tencent.p374l9.Logger;
import tencent.p620t7.AbstractC5414g;
import tencent.p620t7.AbstractC5415h;
import tencent.p681v6.C5817h0;
import tencent.p715w9.AppSettingsData;

/* compiled from: CrashlyticsController.java */
/* renamed from: tencent.o9.q */
/* loaded from: classes.dex */
public class C4076q implements AbstractC5414g<AppSettingsData, Void> {

    /* renamed from: a */
    public final /* synthetic */ Executor f16307a;
    public final /* synthetic */ CallableC4078r this$1;

    public C4076q(CallableC4078r rVar, Executor executor) {
        this.this$1 = rVar;
        this.f16307a = executor;
    }

    @Override // tencent.p620t7.AbstractC5414g
    /* renamed from: a */
    public AbstractC5415h<Void> mo2287a(AppSettingsData aVar) {
        if (aVar != null) {
            return C5817h0.m2444k0(Arrays.asList(C4082v.m5382b(this.this$1.this$0), this.this$1.this$0.f16326k.m5386f(this.f16307a)));
        }
        Logger.f13258a.m7183f("Received null app settings, cannot send reports at crash time.");
        return C5817h0.m2513H(null);
    }
}
