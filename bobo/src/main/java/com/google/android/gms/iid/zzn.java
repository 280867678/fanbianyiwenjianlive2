package com.google.android.gms.iid;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

/* access modifiers changed from: package-private */
public final class zzn extends BroadcastReceiver {
    private /* synthetic */ zzl zzigd;

    zzn(zzl zzl) {
        this.zzigd = zzl;
    }

    public final void onReceive(Context context, Intent intent) {
        if (Log.isLoggable("InstanceID/Rpc", 3)) {
            Log.d("InstanceID/Rpc", "Received GSF callback via dynamic receiver");
        }
        this.zzigd.zzk(intent);
    }
}
