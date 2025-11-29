package com.google.android.exoplayer2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.PowerManager;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Log;

/* loaded from: classes6.dex */
public final class WakeLockManager {
    public static final String TAG = "WakeLockManager";
    public static final String WAKE_LOCK_TAG = "ExoPlayer:WakeLockManager";
    public boolean enabled;
    @Nullable
    public final PowerManager powerManager;
    public boolean stayAwake;
    @Nullable
    public PowerManager.WakeLock wakeLock;

    public WakeLockManager(Context context) {
        this.powerManager = (PowerManager) context.getSystemService("power");
    }

    @SuppressLint({"WakelockTimeout"})
    private void updateWakeLock() {
        PowerManager.WakeLock wakeLock = this.wakeLock;
        if (wakeLock == null) {
            return;
        }
        if (this.enabled) {
            if (this.stayAwake && !wakeLock.isHeld()) {
                this.wakeLock.acquire();
            } else if (!this.stayAwake && this.wakeLock.isHeld()) {
                this.wakeLock.release();
            }
        } else if (wakeLock.isHeld()) {
            this.wakeLock.release();
        }
    }

    public void setEnabled(boolean z) {
        if (z && this.wakeLock == null) {
            PowerManager powerManager = this.powerManager;
            if (powerManager == null) {
                Log.m968w(TAG, "PowerManager was null, therefore the WakeLock was not created.");
                return;
            }
            this.wakeLock = powerManager.newWakeLock(1, WAKE_LOCK_TAG);
        }
        this.enabled = z;
        updateWakeLock();
    }

    public void setStayAwake(boolean z) {
        this.stayAwake = z;
        updateWakeLock();
    }
}
