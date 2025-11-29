package tencent.p467o9;

import java.io.File;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import tencent.p374l9.Logger;
import tencent.p467o9.C4082v;
import tencent.p620t7.AbstractC5415h;
import tencent.p622t9.CrashlyticsReportPersistence;
import tencent.p622t9.FileStore;
import tencent.p681v6.C5817h0;

/* compiled from: CrashlyticsController.java */
/* renamed from: tencent.o9.u */
/* loaded from: classes.dex */
public class CallableC4081u implements Callable<AbstractC5415h<Void>> {

    /* renamed from: a */
    public final /* synthetic */ Boolean f16314a;
    public final /* synthetic */ C4082v.C4083a this$1;

    public CallableC4081u(C4082v.C4083a aVar, Boolean bool) {
        this.this$1 = aVar;
        this.f16314a = bool;
    }

    @Override // java.util.concurrent.Callable
    public AbstractC5415h<Void> call() {
        if (!this.f16314a.booleanValue()) {
            Logger.f13258a.m7184e("Deleting cached crash reports...");
            FileStore fVar = C4082v.this.f16321f;
            for (File file : FileStore.m3346i(fVar.f20589a.listFiles(C4056a.f16206a))) {
                file.delete();
            }
            CrashlyticsReportPersistence eVar = C4082v.this.f16326k.f16301b;
            eVar.m3360a(eVar.f20587b.m3351d());
            eVar.m3360a(eVar.f20587b.m3352c());
            eVar.m3360a(eVar.f20587b.m3353b());
            C4082v.this.f16330o.m3367b(null);
            return C5817h0.m2513H(null);
        }
        Logger.f13258a.m7187b("Sending cached crash reports...");
        boolean booleanValue = this.f16314a.booleanValue();
        DataCollectionArbiter g0Var = C4082v.this.f16317b;
        Objects.requireNonNull(g0Var);
        if (booleanValue) {
            g0Var.f16246g.m3367b(null);
            C4082v.C4083a aVar = this.this$1;
            Executor executor = C4082v.this.f16319d.f16294a;
            return aVar.f16331a.mo3369l(executor, new C4080t(this, executor));
        }
        throw new IllegalStateException("An invalid data collection token was used.");
    }
}
