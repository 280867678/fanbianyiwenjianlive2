package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import com.google.android.exoplayer2.C1080C;

/* loaded from: classes6.dex */
public final class zzvc implements Choreographer.FrameCallback, Handler.Callback {
    public static final zzvc zzb = new zzvc();
    public volatile long zza = C1080C.TIME_UNSET;
    public final Handler zzc;
    public final HandlerThread zzd;
    public Choreographer zze;
    public int zzf;

    public zzvc() {
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
        this.zzd = handlerThread;
        handlerThread.start();
        Handler zzy = zzfn.zzy(this.zzd.getLooper(), this);
        this.zzc = zzy;
        zzy.sendEmptyMessage(0);
    }

    public static zzvc zza() {
        return zzb;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.zza = j;
        Choreographer choreographer = this.zze;
        if (choreographer != null) {
            choreographer.postFrameCallbackDelayed(this, 500L);
            return;
        }
        throw null;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            this.zze = Choreographer.getInstance();
            return true;
        } else if (i == 1) {
            int i2 = this.zzf + 1;
            this.zzf = i2;
            if (i2 == 1) {
                Choreographer choreographer = this.zze;
                if (choreographer != null) {
                    choreographer.postFrameCallback(this);
                } else {
                    throw null;
                }
            }
            return true;
        } else if (i != 2) {
            return false;
        } else {
            int i3 = this.zzf - 1;
            this.zzf = i3;
            if (i3 == 0) {
                Choreographer choreographer2 = this.zze;
                if (choreographer2 != null) {
                    choreographer2.removeFrameCallback(this);
                    this.zza = C1080C.TIME_UNSET;
                } else {
                    throw null;
                }
            }
            return true;
        }
    }

    public final void zzb() {
        this.zzc.sendEmptyMessage(1);
    }

    public final void zzc() {
        this.zzc.sendEmptyMessage(2);
    }
}
