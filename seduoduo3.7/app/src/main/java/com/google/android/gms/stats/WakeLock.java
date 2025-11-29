package com.google.android.gms.stats;

import android.os.PowerManager;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;

@ShowFirstParty
@KeepForSdk
/* loaded from: classes.dex */
public class WakeLock {

    /* renamed from: a */
    public static volatile zza f22043a = new com.google.android.gms.stats.zza();

    /* renamed from: b */
    public final PowerManager.WakeLock f22044b;

    /* renamed from: c */
    public final String f22045c;

    /* loaded from: classes.dex */
    public interface zza {
    }

    /* renamed from: a */
    public final void m21891a(int i) {
        if (this.f22044b.isHeld()) {
            try {
                this.f22044b.release();
            } catch (RuntimeException e) {
                if (e.getClass().equals(RuntimeException.class)) {
                    Log.e("WakeLock", String.valueOf(this.f22045c).concat(" was already released!"), e);
                } else {
                    throw e;
                }
            }
            this.f22044b.isHeld();
        }
    }
}
