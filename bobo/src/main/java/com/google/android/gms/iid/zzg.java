package com.google.android.gms.iid;

import android.util.Log;

/* access modifiers changed from: package-private */
public final class zzg implements Runnable {
    private /* synthetic */ zzd zziez;
    private /* synthetic */ zzf zzifa;

    zzg(zzf zzf, zzd zzd) {
        this.zzifa = zzf;
        this.zziez = zzd;
    }

    public final void run() {
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            Log.d("EnhancedIntentService", "bg processing of the intent starting now");
        }
        this.zzifa.zziey.handleIntent(this.zziez.intent);
        this.zziez.finish();
    }
}
