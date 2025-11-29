package tencent.p679v4;

import android.content.Context;
import android.net.wifi.WifiManager;

/* renamed from: tencent.v4.b2 */
/* loaded from: classes.dex */
public final class WifiLockManager {

    /* renamed from: a */
    public final WifiManager f21709a;

    /* renamed from: b */
    public WifiManager.WifiLock f21710b;

    /* renamed from: c */
    public boolean f21711c;

    /* renamed from: d */
    public boolean f21712d;

    public WifiLockManager(Context context) {
        this.f21709a = (WifiManager) context.getApplicationContext().getSystemService("wifi");
    }

    /* renamed from: a */
    public final void m2847a() {
        WifiManager.WifiLock wifiLock = this.f21710b;
        if (wifiLock != null) {
            if (!this.f21711c || !this.f21712d) {
                wifiLock.release();
            } else {
                wifiLock.acquire();
            }
        }
    }
}
