package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.media.AudioTrack;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C1080C;

/* loaded from: classes6.dex */
public final class zzmb {
    @Nullable
    public final zzma zza;
    public int zzb;
    public long zzc;
    public long zzd;
    public long zze;
    public long zzf;

    public zzmb(AudioTrack audioTrack) {
        if (zzfn.zza >= 19) {
            this.zza = new zzma(audioTrack);
            zze();
            return;
        }
        this.zza = null;
        zzh(3);
    }

    private final void zzh(int i) {
        this.zzb = i;
        long j = 10000;
        if (i == 0) {
            this.zze = 0L;
            this.zzf = -1L;
            this.zzc = System.nanoTime() / 1000;
        } else if (i != 1) {
            j = (i == 2 || i == 3) ? 10000000L : 500000L;
        } else {
            this.zzd = 10000L;
            return;
        }
        this.zzd = j;
    }

    @TargetApi(19)
    public final long zza() {
        zzma zzmaVar = this.zza;
        if (zzmaVar != null) {
            return zzmaVar.zza();
        }
        return -1L;
    }

    @TargetApi(19)
    public final long zzb() {
        zzma zzmaVar = this.zza;
        return zzmaVar != null ? zzmaVar.zzb() : C1080C.TIME_UNSET;
    }

    public final void zzc() {
        if (this.zzb == 4) {
            zze();
        }
    }

    public final void zzd() {
        zzh(4);
    }

    public final void zze() {
        if (this.zza != null) {
            zzh(0);
        }
    }

    public final boolean zzf() {
        return this.zzb == 2;
    }

    @TargetApi(19)
    public final boolean zzg(long j) {
        zzma zzmaVar = this.zza;
        if (zzmaVar != null && j - this.zze >= this.zzd) {
            this.zze = j;
            boolean zzc = zzmaVar.zzc();
            int i = this.zzb;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3 && zzc) {
                            zze();
                            return true;
                        }
                    } else if (!zzc) {
                        zze();
                        return false;
                    }
                } else if (!zzc) {
                    zze();
                } else if (this.zza.zza() > this.zzf) {
                    zzh(2);
                    return true;
                }
            } else if (zzc) {
                if (this.zza.zzb() < this.zzc) {
                    return false;
                }
                this.zzf = this.zza.zza();
                zzh(1);
                return true;
            } else if (j - this.zzc > 500000) {
                zzh(3);
            }
            return zzc;
        }
        return false;
    }
}
