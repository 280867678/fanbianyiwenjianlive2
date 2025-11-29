package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.util.MimeTypes;

/* loaded from: classes6.dex */
public final class zzabr implements zzabp {
    public final int zza;
    public final int zzb;
    public final zzfd zzc;

    public zzabr(zzabm zzabmVar, zzab zzabVar) {
        zzfd zzfdVar = zzabmVar.zza;
        this.zzc = zzfdVar;
        zzfdVar.zzF(12);
        int zzn = this.zzc.zzn();
        if (MimeTypes.AUDIO_RAW.equals(zzabVar.zzm)) {
            int zzm = zzfn.zzm(zzabVar.zzB, zzabVar.zzz);
            if (zzn == 0 || zzn % zzm != 0) {
                StringBuilder sb = new StringBuilder(88);
                sb.append("Audio sample size mismatch. stsd sample size: ");
                sb.append(zzm);
                sb.append(", stsz sample size: ");
                sb.append(zzn);
                sb.toString();
                zzn = zzm;
            }
        }
        this.zza = zzn == 0 ? -1 : zzn;
        this.zzb = this.zzc.zzn();
    }

    @Override // com.google.android.gms.internal.ads.zzabp
    public final int zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzabp
    public final int zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzabp
    public final int zzc() {
        int i = this.zza;
        return i == -1 ? this.zzc.zzn() : i;
    }
}
