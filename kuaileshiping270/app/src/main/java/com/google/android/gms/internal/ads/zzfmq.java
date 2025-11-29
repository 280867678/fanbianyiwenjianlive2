package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.HandlerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.util.VisibleForTesting;
import com.tencent.smtt.sdk.TbsReaderView;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

@VisibleForTesting
/* loaded from: classes6.dex */
public final class zzfmq implements BaseGmsClient.BaseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener {
    @VisibleForTesting
    public final zzfno zza;
    public final String zzb;
    public final String zzc;
    public final HandlerThread zze;
    public final zzfmh zzf;
    public final int zzh;
    public final long zzg = System.currentTimeMillis();
    public final LinkedBlockingQueue<zzfoa> zzd = new LinkedBlockingQueue<>();

    public zzfmq(Context context, int i, int i2, String str, String str2, String str3, zzfmh zzfmhVar) {
        this.zzb = str;
        this.zzh = i2;
        this.zzc = str2;
        this.zzf = zzfmhVar;
        HandlerThread handlerThread = new HandlerThread("GassDGClient");
        this.zze = handlerThread;
        handlerThread.start();
        this.zza = new zzfno(context, this.zze.getLooper(), this, this, 19621000);
        this.zza.checkAvailabilityAndConnect();
    }

    @VisibleForTesting
    public static zzfoa zza() {
        return new zzfoa(null, 1);
    }

    private final void zze(int i, long j, Exception exc) {
        this.zzf.zzc(i, System.currentTimeMillis() - j, exc);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        zzfnt zzd = zzd();
        if (zzd != null) {
            try {
                zzfoa zzf = zzd.zzf(new zzfny(1, this.zzh, this.zzb, this.zzc));
                zze(TbsReaderView.ReaderCallback.INSTALL_QB, this.zzg, null);
                this.zzd.put(zzf);
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        try {
            zze(4012, this.zzg, null);
            this.zzd.put(zza());
        } catch (InterruptedException unused) {
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int i) {
        try {
            zze(4011, this.zzg, null);
            this.zzd.put(zza());
        } catch (InterruptedException unused) {
        }
    }

    public final zzfoa zzb(int i) {
        zzfoa zzfoaVar;
        try {
            zzfoaVar = this.zzd.poll(50000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            zze(2009, this.zzg, e);
            zzfoaVar = null;
        }
        zze(3004, this.zzg, null);
        if (zzfoaVar != null) {
            if (zzfoaVar.zzc == 7) {
                zzfmh.zzg(3);
            } else {
                zzfmh.zzg(2);
            }
        }
        return zzfoaVar == null ? zza() : zzfoaVar;
    }

    public final void zzc() {
        zzfno zzfnoVar = this.zza;
        if (zzfnoVar == null) {
            return;
        }
        if (zzfnoVar.isConnected() || this.zza.isConnecting()) {
            this.zza.disconnect();
        }
    }

    public final zzfnt zzd() {
        try {
            return this.zza.zzp();
        } catch (DeadObjectException | IllegalStateException unused) {
            return null;
        }
    }
}
