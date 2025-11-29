package p063c.p118i.p119a.p120a;

import android.content.Context;
import android.net.wifi.WifiManager;
import com.efs.sdk.base.core.util.NetworkUtil;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* renamed from: c.i.a.a.a2 */
/* loaded from: classes.dex */
final class C1593a2 {

    /* renamed from: a */
    private final WifiManager f7193a;

    /* renamed from: b */
    private WifiManager.WifiLock f7194b;

    /* renamed from: c */
    private boolean f7195c;

    /* renamed from: d */
    private boolean f7196d;

    public C1593a2(Context context) {
        this.f7193a = (WifiManager) context.getApplicationContext().getSystemService(NetworkUtil.NETWORK_TYPE_WIFI);
    }

    /* renamed from: c */
    private void m7776c() {
        WifiManager.WifiLock wifiLock = this.f7194b;
        if (wifiLock == null) {
            return;
        }
        if (!this.f7195c || !this.f7196d) {
            wifiLock.release();
        } else {
            wifiLock.acquire();
        }
    }

    /* renamed from: a */
    public void mo6983a(boolean z) {
        if (z && this.f7194b == null) {
            WifiManager wifiManager = this.f7193a;
            if (wifiManager == null) {
                C2467u.m12054h("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                return;
            }
            WifiManager.WifiLock createWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
            this.f7194b = createWifiLock;
            createWifiLock.setReferenceCounted(false);
        }
        this.f7195c = z;
        m7776c();
    }

    /* renamed from: b */
    public void mo6984b(boolean z) {
        this.f7196d = z;
        m7776c();
    }
}
