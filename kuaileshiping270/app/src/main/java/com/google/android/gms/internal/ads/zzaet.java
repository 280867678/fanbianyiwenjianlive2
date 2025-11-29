package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.extractor.p029ts.TsExtractor;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class zzaet implements zzwf {
    public final zzfk zza;
    public final zzfd zzb = new zzfd();
    public final int zzc;

    public zzaet(int i, zzfk zzfkVar, int i2) {
        this.zzc = i;
        this.zza = zzfkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final zzwe zza(zzwq zzwqVar, long j) throws IOException {
        int zza;
        int zza2;
        long j2;
        long zze = zzwqVar.zze();
        int min = (int) Math.min(112800L, zzwqVar.zzc() - zze);
        this.zzb.zzC(min);
        ((zzwk) zzwqVar).zzm(this.zzb.zzH(), 0, min, false);
        zzfd zzfdVar = this.zzb;
        int zzd = zzfdVar.zzd();
        long j3 = -1;
        long j4 = -1;
        long j5 = -9223372036854775807L;
        while (zzfdVar.zza() >= 188 && (zza2 = (zza = zzaff.zza(zzfdVar.zzH(), zzfdVar.zzc(), zzd)) + TsExtractor.TS_PACKET_SIZE) <= zzd) {
            long zzb = zzaff.zzb(zzfdVar, zza, this.zzc);
            if (zzb != C1080C.TIME_UNSET) {
                long zzb2 = this.zza.zzb(zzb);
                if (zzb2 > j) {
                    if (j5 == C1080C.TIME_UNSET) {
                        return zzwe.zzd(zzb2, zze);
                    }
                    j2 = zze + j4;
                } else if (100000 + zzb2 > j) {
                    j2 = zze + zza;
                } else {
                    j4 = zza;
                    j5 = zzb2;
                }
                return zzwe.zze(j2);
            }
            zzfdVar.zzF(zza2);
            j3 = zza2;
        }
        return j5 != C1080C.TIME_UNSET ? zzwe.zzf(j5, zze + j3) : zzwe.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzb() {
        zzfd zzfdVar = this.zzb;
        byte[] bArr = zzfn.zzf;
        int length = bArr.length;
        zzfdVar.zzD(bArr, 0);
    }
}
