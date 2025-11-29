package p063c.p120j.p121a.p122a;

import android.content.Context;
import android.net.wifi.WifiManager;
import com.efs.sdk.base.core.util.NetworkUtil;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* renamed from: c.j.a.a.a2 */
/* loaded from: classes.dex */
final class C1635a2 {

    /* renamed from: a */
    private final WifiManager f7227a;

    /* renamed from: b */
    private WifiManager.WifiLock f7228b;

    /* renamed from: c */
    private boolean f7229c;

    /* renamed from: d */
    private boolean f7230d;

    public C1635a2(Context context) {
        this.f7227a = (WifiManager) context.getApplicationContext().getSystemService(NetworkUtil.NETWORK_TYPE_WIFI);
    }

    /* renamed from: c */
    private void m21346c() {
        WifiManager.WifiLock wifiLock = this.f7228b;
        if (wifiLock == null) {
            return;
        }
        if (!this.f7229c || !this.f7230d) {
            wifiLock.release();
        } else {
            wifiLock.acquire();
        }
    }

    /* renamed from: a */
    public void m21348a(boolean z) {
        if (z && this.f7228b == null) {
            WifiManager wifiManager = this.f7227a;
            if (wifiManager == null) {
                C2509u.m18303h("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                return;
            }
            WifiManager.WifiLock createWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
            this.f7228b = createWifiLock;
            createWifiLock.setReferenceCounted(false);
        }
        this.f7229c = z;
        m21346c();
    }

    /* renamed from: b */
    public void m21347b(boolean z) {
        this.f7230d = z;
        m21346c();
    }
}
