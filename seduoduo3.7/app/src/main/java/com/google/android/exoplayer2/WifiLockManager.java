package com.google.android.exoplayer2;

import android.content.Context;
import android.net.wifi.WifiManager;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Log;

/* loaded from: classes.dex */
public final class WifiLockManager {
    @Nullable

    /* renamed from: a */
    public final WifiManager f14363a;
    @Nullable

    /* renamed from: b */
    public WifiManager.WifiLock f14364b;

    /* renamed from: c */
    public boolean f14365c;

    /* renamed from: d */
    public boolean f14366d;

    public WifiLockManager(Context context) {
        this.f14363a = (WifiManager) context.getApplicationContext().getSystemService("wifi");
    }

    /* renamed from: a */
    public void m30052a(boolean z) {
        if (z && this.f14364b == null) {
            WifiManager wifiManager = this.f14363a;
            if (wifiManager == null) {
                Log.m25592d("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                return;
            } else {
                this.f14364b = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                this.f14364b.setReferenceCounted(false);
            }
        }
        this.f14365c = z;
        m30053a();
    }

    /* renamed from: b */
    public void m30051b(boolean z) {
        this.f14366d = z;
        m30053a();
    }

    /* renamed from: a */
    public final void m30053a() {
        WifiManager.WifiLock wifiLock = this.f14364b;
        if (wifiLock != null) {
            if (!this.f14365c || !this.f14366d) {
                this.f14364b.release();
            } else {
                wifiLock.acquire();
            }
        }
    }
}
