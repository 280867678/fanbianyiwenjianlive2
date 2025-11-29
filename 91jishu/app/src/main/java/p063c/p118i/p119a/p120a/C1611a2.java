package p063c.p118i.p119a.p120a;

import android.content.Context;
import android.net.wifi.WifiManager;
import com.efs.sdk.base.core.util.NetworkUtil;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* renamed from: c.i.a.a.a2 */
/* loaded from: classes.dex */
final class C1611a2 {

    /* renamed from: a */
    private final WifiManager f7199a;

    /* renamed from: b */
    private WifiManager.WifiLock f7200b;

    /* renamed from: c */
    private boolean f7201c;

    /* renamed from: d */
    private boolean f7202d;

    public C1611a2(Context context) {
        this.f7199a = (WifiManager) context.getApplicationContext().getSystemService(NetworkUtil.NETWORK_TYPE_WIFI);
    }

    /* renamed from: c */
    private void m20339c() {
        WifiManager.WifiLock wifiLock = this.f7200b;
        if (wifiLock == null) {
            return;
        }
        if (!this.f7201c || !this.f7202d) {
            wifiLock.release();
        } else {
            wifiLock.acquire();
        }
    }

    /* renamed from: a */
    public void m20341a(boolean z) {
        if (z && this.f7200b == null) {
            WifiManager wifiManager = this.f7199a;
            if (wifiManager == null) {
                C2485u.m17296h("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                return;
            }
            WifiManager.WifiLock createWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
            this.f7200b = createWifiLock;
            createWifiLock.setReferenceCounted(false);
        }
        this.f7201c = z;
        m20339c();
    }

    /* renamed from: b */
    public void m20340b(boolean z) {
        this.f7202d = z;
        m20339c();
    }
}
