package tencent.p081bu;

import tencent.p331js.RxJavaPlugins;
import tencent.p517ps.Continuation;

/* compiled from: KotlinExtensions.kt */
/* renamed from: tencent.bu.q */
/* loaded from: classes.dex */
public final class RunnableC1193q implements Runnable {
    public final /* synthetic */ Exception $this_suspendAndThrow$inlined;

    /* renamed from: a */
    public final /* synthetic */ Continuation f6294a;

    public RunnableC1193q(Continuation aVar, Exception exc) {
        this.f6294a = aVar;
        this.$this_suspendAndThrow$inlined = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RxJavaPlugins.m7684g(this.f6294a).mo3703a(RxJavaPlugins.m7688c(this.$this_suspendAndThrow$inlined));
    }
}
