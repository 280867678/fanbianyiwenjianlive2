package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.util.MimeTypes;

/* loaded from: classes6.dex */
public final class zzaed implements zzadr {
    public zzxt zzb;
    public boolean zzc;
    public int zze;
    public int zzf;
    public final zzfd zza = new zzfd(10);
    public long zzd = C1080C.TIME_UNSET;

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zza(zzfd zzfdVar) {
        zzdy.zzb(this.zzb);
        if (this.zzc) {
            int zza = zzfdVar.zza();
            int i = this.zzf;
            if (i < 10) {
                int min = Math.min(zza, 10 - i);
                System.arraycopy(zzfdVar.zzH(), zzfdVar.zzc(), this.zza.zzH(), this.zzf, min);
                if (this.zzf + min == 10) {
                    this.zza.zzF(0);
                    if (this.zza.zzk() == 73 && this.zza.zzk() == 68 && this.zza.zzk() == 51) {
                        this.zza.zzG(3);
                        this.zze = this.zza.zzj() + 10;
                    } else {
                        this.zzc = false;
                        return;
                    }
                }
            }
            int min2 = Math.min(zza, this.zze - this.zzf);
            zzxr.zzb(this.zzb, zzfdVar, min2);
            this.zzf += min2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzb(zzws zzwsVar, zzafd zzafdVar) {
        zzafdVar.zzc();
        zzxt zzv = zzwsVar.zzv(zzafdVar.zza(), 5);
        this.zzb = zzv;
        zzz zzzVar = new zzz();
        zzzVar.zzH(zzafdVar.zzb());
        zzzVar.zzS(MimeTypes.APPLICATION_ID3);
        zzv.zzk(zzzVar.zzY());
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzc() {
        int i;
        zzdy.zzb(this.zzb);
        if (this.zzc && (i = this.zze) != 0 && this.zzf == i) {
            long j = this.zzd;
            if (j != C1080C.TIME_UNSET) {
                this.zzb.zzs(j, 1, i, 0, null);
            }
            this.zzc = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzd(long j, int i) {
        if ((i & 4) != 0) {
            this.zzc = true;
            if (j != C1080C.TIME_UNSET) {
                this.zzd = j;
            }
            this.zze = 0;
            this.zzf = 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zze() {
        this.zzc = false;
        this.zzd = C1080C.TIME_UNSET;
    }
}
