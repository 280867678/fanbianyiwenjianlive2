package tencent.p558r7;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.e7 */
/* loaded from: classes.dex */
public final class RunnableC4820e7 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f18812a;

    /* renamed from: b */
    public final /* synthetic */ C4904l7 f18813b;

    public RunnableC4820e7(C4904l7 l7Var, AtomicReference atomicReference) {
        this.f18813b = l7Var;
        this.f18812a = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f18812a) {
            AtomicReference atomicReference = this.f18812a;
            C4866i5 i5Var = this.f18813b.f18755a;
            atomicReference.set(Double.valueOf(i5Var.f18955g.m4252k(i5Var.m4161q().m3949m(), C4924n3.f19146O)));
            this.f18812a.notify();
        }
    }
}
