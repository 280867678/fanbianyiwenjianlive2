package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class zzaek implements zzwf {
    public final zzfk zza;
    public final zzfd zzb = new zzfd();

    public /* synthetic */ zzaek(zzfk zzfkVar, zzaej zzaejVar) {
        this.zza = zzfkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final zzwe zza(zzwq zzwqVar, long j) throws IOException {
        int zzh;
        long j2;
        long zze = zzwqVar.zze();
        int min = (int) Math.min((long) SilenceSkippingAudioProcessor.PADDING_SILENCE_US, zzwqVar.zzc() - zze);
        this.zzb.zzC(min);
        ((zzwk) zzwqVar).zzm(this.zzb.zzH(), 0, min, false);
        zzfd zzfdVar = this.zzb;
        int i = -1;
        long j3 = -9223372036854775807L;
        int i2 = -1;
        while (zzfdVar.zza() >= 4) {
            if (zzael.zzh(zzfdVar.zzH(), zzfdVar.zzc()) != 442) {
                zzfdVar.zzG(1);
            } else {
                zzfdVar.zzG(4);
                long zzc = zzaem.zzc(zzfdVar);
                if (zzc != C1080C.TIME_UNSET) {
                    long zzb = this.zza.zzb(zzc);
                    if (zzb > j) {
                        if (j3 == C1080C.TIME_UNSET) {
                            return zzwe.zzd(zzb, zze);
                        }
                        j2 = i2;
                    } else if (100000 + zzb > j) {
                        j2 = zzfdVar.zzc();
                    } else {
                        i2 = zzfdVar.zzc();
                        j3 = zzb;
                    }
                    return zzwe.zze(zze + j2);
                }
                int zzd = zzfdVar.zzd();
                if (zzfdVar.zza() >= 10) {
                    zzfdVar.zzG(9);
                    int zzk = zzfdVar.zzk() & 7;
                    if (zzfdVar.zza() >= zzk) {
                        zzfdVar.zzG(zzk);
                        if (zzfdVar.zza() >= 4) {
                            if (zzael.zzh(zzfdVar.zzH(), zzfdVar.zzc()) == 443) {
                                zzfdVar.zzG(4);
                                int zzo = zzfdVar.zzo();
                                if (zzfdVar.zza() < zzo) {
                                    zzfdVar.zzF(zzd);
                                } else {
                                    zzfdVar.zzG(zzo);
                                }
                            }
                            while (true) {
                                if (zzfdVar.zza() < 4 || (zzh = zzael.zzh(zzfdVar.zzH(), zzfdVar.zzc())) == 442 || zzh == 441 || (zzh >>> 8) != 1) {
                                    break;
                                }
                                zzfdVar.zzG(4);
                                if (zzfdVar.zza() < 2) {
                                    zzfdVar.zzF(zzd);
                                    break;
                                }
                                zzfdVar.zzF(Math.min(zzfdVar.zzd(), zzfdVar.zzc() + zzfdVar.zzo()));
                            }
                        } else {
                            zzfdVar.zzF(zzd);
                        }
                    } else {
                        zzfdVar.zzF(zzd);
                    }
                } else {
                    zzfdVar.zzF(zzd);
                }
                i = zzfdVar.zzc();
            }
        }
        return j3 != C1080C.TIME_UNSET ? zzwe.zzf(j3, zze + i) : zzwe.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzb() {
        zzfd zzfdVar = this.zzb;
        byte[] bArr = zzfn.zzf;
        int length = bArr.length;
        zzfdVar.zzD(bArr, 0);
    }
}
