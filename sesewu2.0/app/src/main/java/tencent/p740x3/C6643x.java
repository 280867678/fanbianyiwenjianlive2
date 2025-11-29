package tencent.p740x3;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import tencent.p740x3.C6629w;

/* renamed from: tencent.x3.x */
/* loaded from: classes.dex */
public final class C6643x extends ConnectivityManager.NetworkCallback {

    /* renamed from: a */
    public final /* synthetic */ C6629w f24812a;

    public C6643x(C6629w wVar) {
        this.f24812a = wVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        r2.mo1542e(new C6629w.C6631b(null));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        r1.mo1542e(new C6629w.C6631b(null));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        r2.mo1542e(new C6629w.C6631b(null));
    }
}
