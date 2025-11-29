package tencent.p768y0;

import tencent.p334k0.CancellationSignal;
import tencent.p768y0.C6906q0;
import tencent.p768y0.FragmentManager;

/* compiled from: FragmentTransition.java */
/* renamed from: tencent.y0.m0 */
/* loaded from: classes.dex */
public class RunnableC6899m0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C6906q0.AbstractC6907a f26052a;

    /* renamed from: b */
    public final /* synthetic */ Fragment f26053b;

    /* renamed from: c */
    public final /* synthetic */ CancellationSignal f26054c;

    public RunnableC6899m0(C6906q0.AbstractC6907a aVar, Fragment mVar, CancellationSignal aVar2) {
        this.f26052a = aVar;
        this.f26053b = mVar;
        this.f26054c = aVar2;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((FragmentManager.C6855d) this.f26052a).m1026a(this.f26053b, this.f26054c);
    }
}
