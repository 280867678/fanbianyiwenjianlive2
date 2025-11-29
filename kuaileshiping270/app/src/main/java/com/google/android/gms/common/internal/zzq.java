package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import androidx.work.PeriodicWorkRequest;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.internal.common.zzh;
import java.util.HashMap;
import javax.annotation.concurrent.GuardedBy;

/* loaded from: classes6.dex */
public final class zzq extends GmsClientSupervisor {
    public final Context zzb;
    public final Handler zzc;
    @GuardedBy("connectionStatus")
    public final HashMap<zzm, zzo> zza = new HashMap<>();
    public final ConnectionTracker zzd = ConnectionTracker.getInstance();
    public final long zze = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
    public final long zzf = PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS;

    public zzq(Context context) {
        this.zzb = context.getApplicationContext();
        this.zzc = new zzh(context.getMainLooper(), new zzp(this, null));
    }

    @Override // com.google.android.gms.common.internal.GmsClientSupervisor
    public final boolean zzb(zzm zzmVar, ServiceConnection serviceConnection, String str) {
        boolean zze;
        Preconditions.checkNotNull(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.zza) {
            zzo zzoVar = this.zza.get(zzmVar);
            if (zzoVar == null) {
                zzoVar = new zzo(this, zzmVar);
                zzoVar.zzc(serviceConnection, serviceConnection, str);
                zzoVar.zza(str);
                this.zza.put(zzmVar, zzoVar);
            } else {
                this.zzc.removeMessages(0, zzmVar);
                if (!zzoVar.zzg(serviceConnection)) {
                    zzoVar.zzc(serviceConnection, serviceConnection, str);
                    int zzf = zzoVar.zzf();
                    if (zzf == 1) {
                        serviceConnection.onServiceConnected(zzoVar.zzj(), zzoVar.zzi());
                    } else if (zzf == 2) {
                        zzoVar.zza(str);
                    }
                } else {
                    String valueOf = String.valueOf(zzmVar);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(valueOf);
                    throw new IllegalStateException(sb.toString());
                }
            }
            zze = zzoVar.zze();
        }
        return zze;
    }

    @Override // com.google.android.gms.common.internal.GmsClientSupervisor
    public final void zzc(zzm zzmVar, ServiceConnection serviceConnection, String str) {
        Preconditions.checkNotNull(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.zza) {
            zzo zzoVar = this.zza.get(zzmVar);
            if (zzoVar == null) {
                String valueOf = String.valueOf(zzmVar);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(valueOf);
                throw new IllegalStateException(sb.toString());
            } else if (zzoVar.zzg(serviceConnection)) {
                zzoVar.zzd(serviceConnection, str);
                if (zzoVar.zzh()) {
                    this.zzc.sendMessageDelayed(this.zzc.obtainMessage(0, zzmVar), this.zze);
                }
            } else {
                String valueOf2 = String.valueOf(zzmVar);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 76);
                sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                sb2.append(valueOf2);
                throw new IllegalStateException(sb2.toString());
            }
        }
    }
}
