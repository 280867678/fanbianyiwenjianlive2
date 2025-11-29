package tencent.p768y0;

import tencent.p334k0.CancellationSignal;
import tencent.p768y0.C6906q0;
import tencent.p768y0.FragmentManager;

/* renamed from: tencent.y0.k0 */
/* loaded from: classes.dex */
public class FragmentTransition implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C6906q0.AbstractC6907a f25967a;

    /* renamed from: b */
    public final /* synthetic */ Fragment f25968b;

    /* renamed from: c */
    public final /* synthetic */ CancellationSignal f25969c;

    public FragmentTransition(C6906q0.AbstractC6907a aVar, Fragment mVar, CancellationSignal aVar2) {
        this.f25967a = aVar;
        this.f25968b = mVar;
        this.f25969c = aVar2;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((FragmentManager.C6855d) this.f25967a).m1026a(this.f25968b, this.f25969c);
    }
}
