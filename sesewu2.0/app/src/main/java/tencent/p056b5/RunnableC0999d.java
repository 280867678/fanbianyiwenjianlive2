package tencent.p056b5;

import tencent.p056b5.DefaultDrmSessionManager;

/* compiled from: lambda */
/* renamed from: tencent.b5.d */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0999d implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ DefaultDrmSessionManager.C1023e f5745a;

    @Override // java.lang.Runnable
    public final void run() {
        DefaultDrmSessionManager.C1023e eVar = this.f5745a;
        if (!eVar.f5835d) {
            DrmSession vVar = eVar.f5834c;
            if (vVar != null) {
                vVar.mo9762c(eVar.f5833b);
            }
            eVar.this$0.f5822n.remove(eVar);
            eVar.f5835d = true;
        }
    }
}
