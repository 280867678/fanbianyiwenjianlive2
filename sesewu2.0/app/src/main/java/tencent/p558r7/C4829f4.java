package tencent.p558r7;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.f4 */
/* loaded from: classes.dex */
public final class C4829f4 extends AbstractC5026v9 {
    public C4829f4(C4859ha haVar) {
        super(haVar);
    }

    @Override // tencent.p558r7.AbstractC5026v9
    /* renamed from: k */
    public final boolean mo3914k() {
        return false;
    }

    /* renamed from: l */
    public final boolean m4268l() {
        m3916i();
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f18755a.f18949a.getSystemService("connectivity");
        NetworkInfo networkInfo = null;
        if (connectivityManager != null) {
            try {
                networkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        return networkInfo != null && networkInfo.isConnected();
    }
}
