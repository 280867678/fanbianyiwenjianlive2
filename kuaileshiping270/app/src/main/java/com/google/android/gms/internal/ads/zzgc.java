package com.google.android.gms.internal.ads;

import androidx.appcompat.widget.TooltipCompatHandler;
import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.DefaultRenderersFactory;

/* loaded from: classes6.dex */
public final class zzgc implements zzhs {
    public final zztk zza;
    public boolean zzh;
    public final long zzb = zzk.zzc(50000);
    public final long zzc = zzk.zzc(50000);
    public final long zzd = zzk.zzc(TooltipCompatHandler.LONG_CLICK_HIDE_TIMEOUT_MS);
    public final long zze = zzk.zzc(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    public int zzg = 13107200;
    public final long zzf = zzk.zzc(0);

    public zzgc() {
        zztk zztkVar = new zztk(true, 65536);
        zzj(2500, 0, "bufferForPlaybackMs", "0");
        zzj(5000, 0, "bufferForPlaybackAfterRebufferMs", "0");
        zzj(50000, 2500, "minBufferMs", "bufferForPlaybackMs");
        zzj(50000, 5000, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        zzj(50000, 50000, "maxBufferMs", "minBufferMs");
        zzj(0, 0, "backBufferDurationMs", "0");
        this.zza = zztkVar;
    }

    public static void zzj(int i, int i2, String str, String str2) {
        boolean z = i >= i2;
        StringBuilder sb = new StringBuilder(str.length() + 21 + str2.length());
        sb.append(str);
        sb.append(" cannot be less than ");
        sb.append(str2);
        zzdy.zze(z, sb.toString());
    }

    private final void zzk(boolean z) {
        this.zzg = 13107200;
        this.zzh = false;
        if (z) {
            this.zza.zze();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhs
    public final long zza() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzhs
    public final void zzb() {
        zzk(false);
    }

    @Override // com.google.android.gms.internal.ads.zzhs
    public final void zzc() {
        zzk(true);
    }

    @Override // com.google.android.gms.internal.ads.zzhs
    public final void zzd() {
        zzk(true);
    }

    @Override // com.google.android.gms.internal.ads.zzhs
    public final boolean zze() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzhs
    public final boolean zzf(long j, long j2, float f) {
        int zza = this.zza.zza();
        int i = this.zzg;
        long j3 = this.zzb;
        if (f > 1.0f) {
            j3 = Math.min(zzfn.zzp(j3, f), this.zzc);
        }
        boolean z = false;
        if (j2 < Math.max(j3, 500000L)) {
            if (zza < i) {
                z = true;
            }
            this.zzh = z;
            if (!z) {
                int i2 = (j2 > 500000L ? 1 : (j2 == 500000L ? 0 : -1));
            }
        } else if (j2 >= this.zzc || zza >= i) {
            this.zzh = false;
        }
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.ads.zzhs
    public final boolean zzg(long j, float f, boolean z, long j2) {
        long zzr = zzfn.zzr(j, f);
        long j3 = z ? this.zze : this.zzd;
        if (j2 != C1080C.TIME_UNSET) {
            j3 = Math.min(j2 / 2, j3);
        }
        return j3 <= 0 || zzr >= j3 || this.zza.zza() >= this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzhs
    public final zztk zzh() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzhs
    public final void zzi(zzil[] zzilVarArr, zzch zzchVar, zzsb[] zzsbVarArr) {
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = 13107200;
            if (i < 2) {
                if (zzsbVarArr[i] != null) {
                    if (zzilVarArr[i].zzb() != 1) {
                        i3 = 131072000;
                    }
                    i2 += i3;
                }
                i++;
            } else {
                int max = Math.max(13107200, i2);
                this.zzg = max;
                this.zza.zzf(max);
                return;
            }
        }
    }
}
