package tencent.p558r7;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.c7 */
/* loaded from: classes.dex */
public final class RunnableC4796c7 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f18756a;

    /* renamed from: b */
    public final /* synthetic */ C4904l7 f18757b;

    public RunnableC4796c7(C4904l7 l7Var, AtomicReference atomicReference) {
        this.f18757b = l7Var;
        this.f18756a = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f18756a) {
            AtomicReference atomicReference = this.f18756a;
            C4866i5 i5Var = this.f18757b.f18755a;
            atomicReference.set(Long.valueOf(i5Var.f18955g.m4245r(i5Var.m4161q().m3949m(), C4924n3.f19144M)));
            this.f18756a.notify();
        }
    }
}
