package tencent.p467o9;

import java.util.concurrent.Executor;
import tencent.p374l9.Logger;
import tencent.p620t7.AbstractC5414g;
import tencent.p620t7.AbstractC5415h;
import tencent.p681v6.C5817h0;
import tencent.p715w9.AppSettingsData;

/* compiled from: CrashlyticsController.java */
/* renamed from: tencent.o9.t */
/* loaded from: classes.dex */
public class C4080t implements AbstractC5414g<AppSettingsData, Void> {

    /* renamed from: a */
    public final /* synthetic */ Executor f16313a;
    public final /* synthetic */ CallableC4081u this$2;

    public C4080t(CallableC4081u uVar, Executor executor) {
        this.this$2 = uVar;
        this.f16313a = executor;
    }

    @Override // tencent.p620t7.AbstractC5414g
    /* renamed from: a */
    public AbstractC5415h<Void> mo2287a(AppSettingsData aVar) {
        if (aVar == null) {
            Logger.f13258a.m7183f("Received null app settings at app startup. Cannot send cached reports");
            return C5817h0.m2513H(null);
        }
        C4082v.m5382b(C4082v.this);
        C4082v.this.f16326k.m5386f(this.f16313a);
        C4082v.this.f16330o.m3367b(null);
        return C5817h0.m2513H(null);
    }
}
