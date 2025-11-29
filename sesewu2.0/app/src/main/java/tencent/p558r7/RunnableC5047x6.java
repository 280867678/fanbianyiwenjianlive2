package tencent.p558r7;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.x6 */
/* loaded from: classes.dex */
public final class RunnableC5047x6 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f19534a;

    /* renamed from: b */
    public final /* synthetic */ C4904l7 f19535b;

    public RunnableC5047x6(C4904l7 l7Var, AtomicReference atomicReference) {
        this.f19535b = l7Var;
        this.f19534a = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f19534a) {
            AtomicReference atomicReference = this.f19534a;
            C4866i5 i5Var = this.f19535b.f18755a;
            atomicReference.set(Boolean.valueOf(i5Var.f18955g.m4241v(i5Var.m4161q().m3949m(), C4924n3.f19140K)));
            this.f19534a.notify();
        }
    }
}
