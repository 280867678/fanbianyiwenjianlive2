package com.google.android.exoplayer2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.PowerManager;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Log;

/* loaded from: classes.dex */
public final class WakeLockManager {
    @Nullable

    /* renamed from: a */
    public final PowerManager f14359a;
    @Nullable

    /* renamed from: b */
    public PowerManager.WakeLock f14360b;

    /* renamed from: c */
    public boolean f14361c;

    /* renamed from: d */
    public boolean f14362d;

    public WakeLockManager(Context context) {
        this.f14359a = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    /* renamed from: a */
    public void m30055a(boolean z) {
        if (z && this.f14360b == null) {
            PowerManager powerManager = this.f14359a;
            if (powerManager == null) {
                Log.m25592d("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                return;
            } else {
                this.f14360b = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                this.f14360b.setReferenceCounted(false);
            }
        }
        this.f14361c = z;
        m30056a();
    }

    /* renamed from: b */
    public void m30054b(boolean z) {
        this.f14362d = z;
        m30056a();
    }

    @SuppressLint({"WakelockTimeout"})
    /* renamed from: a */
    public final void m30056a() {
        PowerManager.WakeLock wakeLock = this.f14360b;
        if (wakeLock != null) {
            if (!this.f14361c || !this.f14362d) {
                this.f14360b.release();
            } else {
                wakeLock.acquire();
            }
        }
    }
}
