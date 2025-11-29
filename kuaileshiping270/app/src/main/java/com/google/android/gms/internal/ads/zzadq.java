package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Collections;
import java.util.List;

/* loaded from: classes6.dex */
public final class zzadq implements zzadr {
    public final List<zzafa> zza;
    public final zzxt[] zzb;
    public boolean zzc;
    public int zzd;
    public int zze;
    public long zzf = C1080C.TIME_UNSET;

    public zzadq(List<zzafa> list) {
        this.zza = list;
        this.zzb = new zzxt[list.size()];
    }

    private final boolean zzf(zzfd zzfdVar, int i) {
        if (zzfdVar.zza() == 0) {
            return false;
        }
        if (zzfdVar.zzk() != i) {
            this.zzc = false;
        }
        this.zzd--;
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zza(zzfd zzfdVar) {
        zzxt[] zzxtVarArr;
        if (!this.zzc) {
            return;
        }
        if (this.zzd != 2 || zzf(zzfdVar, 32)) {
            if (this.zzd != 1 || zzf(zzfdVar, 0)) {
                int zzc = zzfdVar.zzc();
                int zza = zzfdVar.zza();
                for (zzxt zzxtVar : this.zzb) {
                    zzfdVar.zzF(zzc);
                    zzxtVar.zzq(zzfdVar, zza);
                }
                this.zze += zza;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzb(zzws zzwsVar, zzafd zzafdVar) {
        for (int i = 0; i < this.zzb.length; i++) {
            zzafa zzafaVar = this.zza.get(i);
            zzafdVar.zzc();
            zzxt zzv = zzwsVar.zzv(zzafdVar.zza(), 3);
            zzz zzzVar = new zzz();
            zzzVar.zzH(zzafdVar.zzb());
            zzzVar.zzS(MimeTypes.APPLICATION_DVBSUBS);
            zzzVar.zzI(Collections.singletonList(zzafaVar.zzb));
            zzzVar.zzK(zzafaVar.zza);
            zzv.zzk(zzzVar.zzY());
            this.zzb[i] = zzv;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzc() {
        if (this.zzc) {
            if (this.zzf != C1080C.TIME_UNSET) {
                for (zzxt zzxtVar : this.zzb) {
                    zzxtVar.zzs(this.zzf, 1, this.zze, 0, null);
                }
            }
            this.zzc = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzd(long j, int i) {
        if ((i & 4) != 0) {
            this.zzc = true;
            if (j != C1080C.TIME_UNSET) {
                this.zzf = j;
            }
            this.zze = 0;
            this.zzd = 2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zze() {
        this.zzc = false;
        this.zzf = C1080C.TIME_UNSET;
    }
}
