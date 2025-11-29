package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.video.DummySurface;

/* loaded from: classes6.dex */
public final class zzuo extends HandlerThread implements Handler.Callback {
    public zzeg zza;
    public Handler zzb;
    @Nullable
    public Error zzc;
    @Nullable
    public RuntimeException zzd;
    @Nullable
    public zzuq zze;

    public zzuo() {
        super("ExoPlayer:DummySurface");
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i;
        zzeg zzegVar;
        zzeg zzegVar2;
        int i2 = message.what;
        try {
            if (i2 == 1) {
                try {
                    i = message.arg1;
                    zzegVar = this.zza;
                } catch (Error e) {
                    zzep.zza(DummySurface.TAG, "Failed to initialize dummy surface", e);
                    this.zzc = e;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e2) {
                    zzep.zza(DummySurface.TAG, "Failed to initialize dummy surface", e2);
                    this.zzd = e2;
                    synchronized (this) {
                        notify();
                    }
                }
                if (zzegVar != null) {
                    zzegVar.zzb(i);
                    this.zze = new zzuq(this, this.zza.zza(), i != 0, null);
                    synchronized (this) {
                        notify();
                    }
                    return true;
                }
                throw null;
            } else if (i2 != 2) {
                return true;
            } else {
                try {
                    zzegVar2 = this.zza;
                } finally {
                    try {
                        return true;
                    } finally {
                    }
                }
                if (zzegVar2 != null) {
                    zzegVar2.zzc();
                    return true;
                }
                throw null;
            }
        } catch (Throwable th) {
            synchronized (this) {
                notify();
                throw th;
            }
        }
    }

    public final zzuq zza(int i) {
        boolean z;
        start();
        this.zzb = new Handler(getLooper(), this);
        this.zza = new zzeg(this.zzb, null);
        synchronized (this) {
            z = false;
            this.zzb.obtainMessage(1, i, 0).sendToTarget();
            while (this.zze == null && this.zzd == null && this.zzc == null) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        RuntimeException runtimeException = this.zzd;
        if (runtimeException == null) {
            Error error = this.zzc;
            if (error == null) {
                zzuq zzuqVar = this.zze;
                if (zzuqVar != null) {
                    return zzuqVar;
                }
                throw null;
            }
            throw error;
        }
        throw runtimeException;
    }

    public final void zzb() {
        Handler handler = this.zzb;
        if (handler != null) {
            handler.sendEmptyMessage(2);
            return;
        }
        throw null;
    }
}
