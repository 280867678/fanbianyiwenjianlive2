package tencent.p740x3;

import android.net.ConnectivityManager;
import android.net.NetworkRequest;

/* renamed from: tencent.x3.a0 */
/* loaded from: classes.dex */
public final class C6334a0 extends AbstractRunnableC6484l2 {

    /* renamed from: a */
    public final /* synthetic */ C6629w f24111a;

    public C6334a0(C6629w wVar) {
        this.f24111a = wVar;
    }

    @Override // tencent.p740x3.AbstractRunnableC6484l2
    /* renamed from: a */
    public final void mo1479a() {
        ConnectivityManager n = C6629w.m1502n();
        NetworkRequest build = new NetworkRequest.Builder().build();
        C6629w wVar = this.f24111a;
        if (wVar.f24780w == null) {
            wVar.f24780w = new C6643x(wVar);
        }
        n.registerNetworkCallback(build, wVar.f24780w);
    }
}
