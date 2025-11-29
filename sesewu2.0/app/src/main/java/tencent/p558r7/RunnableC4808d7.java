package tencent.p558r7;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.d7 */
/* loaded from: classes.dex */
public final class RunnableC4808d7 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f18788a;

    /* renamed from: b */
    public final /* synthetic */ C4904l7 f18789b;

    public RunnableC4808d7(C4904l7 l7Var, AtomicReference atomicReference) {
        this.f18789b = l7Var;
        this.f18788a = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f18788a) {
            AtomicReference atomicReference = this.f18788a;
            C4866i5 i5Var = this.f18789b.f18755a;
            atomicReference.set(Integer.valueOf(i5Var.f18955g.m4248o(i5Var.m4161q().m3949m(), C4924n3.f19145N)));
            this.f18788a.notify();
        }
    }
}
