package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Handler;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;

/* access modifiers changed from: package-private */
public final class zzh extends Handler {
    private /* synthetic */ zzd zzfza;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public zzh(zzd zzd, Looper looper) {
        super(looper);
        this.zzfza = zzd;
    }

    private static void zza(Message message) {
        ((zzi) message.obj).unregister();
    }

    private static boolean zzb(Message message) {
        return message.what == 2 || message.what == 1 || message.what == 7;
    }

    public final void handleMessage(Message message) {
        if (this.zzfza.zzfyx.get() != message.arg1) {
            if (zzb(message)) {
                zza(message);
            }
        } else if ((message.what == 1 || message.what == 7 || message.what == 4 || message.what == 5) && !this.zzfza.isConnecting()) {
            zza(message);
        } else {
            PendingIntent pendingIntent = null;
            if (message.what == 4) {
                this.zzfza.zzfyv = new ConnectionResult(message.arg2);
                if (!(this.zzfza.zzakq()) || (this.zzfza.zzfyw)) {
                    ConnectionResult connectionResult = this.zzfza.zzfyv != null ? this.zzfza.zzfyv : new ConnectionResult(8);
                    this.zzfza.zzfym.zzf(connectionResult);
                    this.zzfza.onConnectionFailed(connectionResult);
                    return;
                }
                this.zzfza.zza((zzd) 3, (int) ((IInterface) null));
            } else if (message.what == 5) {
                ConnectionResult connectionResult2 = this.zzfza.zzfyv != null ? this.zzfza.zzfyv : new ConnectionResult(8);
                this.zzfza.zzfym.zzf(connectionResult2);
                this.zzfza.onConnectionFailed(connectionResult2);
            } else if (message.what == 3) {
                if (message.obj instanceof PendingIntent) {
                    pendingIntent = (PendingIntent) message.obj;
                }
                ConnectionResult connectionResult3 = new ConnectionResult(message.arg2, pendingIntent);
                this.zzfza.zzfym.zzf(connectionResult3);
                this.zzfza.onConnectionFailed(connectionResult3);
            } else if (message.what == 6) {
                this.zzfza.zza((zzd) 5, (int) ((IInterface) null));
                if (this.zzfza.zzfyr != null) {
                    this.zzfza.zzfyr.onConnectionSuspended(message.arg2);
                }
                this.zzfza.onConnectionSuspended(message.arg2);
                boolean unused = this.zzfza.zza(5, 1, (IInterface) null);
            } else if (message.what == 2 && !this.zzfza.isConnected()) {
                zza(message);
            } else if (zzb(message)) {
                ((zzi) message.obj).zzaks();
            } else {
                int i = message.what;
                StringBuilder sb = new StringBuilder(45);
                sb.append("Don't know how to handle message: ");
                sb.append(i);
                Log.wtf("GmsClient", sb.toString(), new Exception());
            }
        }
    }
}
