package tencent.p305j2;

import java.util.Objects;
import tencent.p305j2.ActiveResources;

/* compiled from: ActiveResources.java */
/* renamed from: tencent.j2.b */
/* loaded from: classes.dex */
public class RunnableC2536b implements Runnable {
    public final /* synthetic */ ActiveResources this$0;

    public RunnableC2536b(ActiveResources aVar) {
        this.this$0 = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ActiveResources aVar = this.this$0;
        Objects.requireNonNull(aVar);
        while (true) {
            try {
                aVar.m7950b((ActiveResources.C2535b) aVar.f11154c.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
