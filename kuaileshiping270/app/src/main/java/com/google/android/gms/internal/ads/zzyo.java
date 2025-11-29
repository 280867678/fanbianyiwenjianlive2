package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class zzyo implements zzwp {
    public zzws zzb;
    public int zzc;
    public int zzd;
    public int zze;
    @Nullable
    public zzaak zzg;
    public zzwq zzh;
    public zzyr zzi;
    @Nullable
    public zzacf zzj;
    public final zzfd zza = new zzfd(6);
    public long zzf = -1;

    private final int zze(zzwq zzwqVar) throws IOException {
        this.zza.zzC(2);
        ((zzwk) zzwqVar).zzm(this.zza.zzH(), 0, 2, false);
        return this.zza.zzo();
    }

    private final void zzf() {
        zzg(new zzdc[0]);
        zzws zzwsVar = this.zzb;
        if (zzwsVar != null) {
            zzwsVar.zzB();
            this.zzb.zzL(new zzxo(C1080C.TIME_UNSET, 0L));
            this.zzc = 6;
            return;
        }
        throw null;
    }

    private final void zzg(zzdc... zzdcVarArr) {
        zzws zzwsVar = this.zzb;
        if (zzwsVar != null) {
            zzxt zzv = zzwsVar.zzv(1024, 4);
            zzz zzzVar = new zzz();
            zzzVar.zzz("image/jpeg");
            zzzVar.zzM(new zzdd(zzdcVarArr));
            zzv.zzk(zzzVar.zzY());
            return;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzwp
    public final int zza(zzwq zzwqVar, zzxm zzxmVar) throws IOException {
        String zzv;
        zzyq zza;
        long j;
        int i = this.zzc;
        if (i == 0) {
            this.zza.zzC(2);
            ((zzwk) zzwqVar).zzn(this.zza.zzH(), 0, 2, false);
            int zzo = this.zza.zzo();
            this.zzd = zzo;
            if (zzo == 65498) {
                if (this.zzf != -1) {
                    this.zzc = 4;
                } else {
                    zzf();
                }
            } else if ((zzo < 65488 || zzo > 65497) && zzo != 65281) {
                this.zzc = 1;
            }
            return 0;
        } else if (i != 1) {
            zzaak zzaakVar = null;
            if (i == 2) {
                if (this.zzd == 65505) {
                    zzfd zzfdVar = new zzfd(this.zze);
                    ((zzwk) zzwqVar).zzn(zzfdVar.zzH(), 0, this.zze, false);
                    if (this.zzg == null && "http://ns.adobe.com/xap/1.0/".equals(zzfdVar.zzv((char) 0)) && (zzv = zzfdVar.zzv((char) 0)) != null) {
                        long zzc = zzwqVar.zzc();
                        if (!(zzc == -1 || (zza = zzyu.zza(zzv)) == null || zza.zzb.size() < 2)) {
                            long j2 = -1;
                            long j3 = -1;
                            long j4 = -1;
                            long j5 = -1;
                            boolean z = false;
                            for (int size = zza.zzb.size() - 1; size >= 0; size--) {
                                zzyp zzypVar = zza.zzb.get(size);
                                z |= MimeTypes.VIDEO_MP4.equals(zzypVar.zza);
                                if (size == 0) {
                                    zzc -= zzypVar.zzd;
                                    j = 0;
                                } else {
                                    j = zzc - zzypVar.zzc;
                                }
                                long j6 = zzc;
                                zzc = j;
                                if (z && zzc != j6) {
                                    j5 = j6 - zzc;
                                    j4 = zzc;
                                    z = false;
                                }
                                if (size == 0) {
                                    j3 = j6;
                                }
                                if (size == 0) {
                                    j2 = zzc;
                                }
                            }
                            zzaakVar = (j4 == -1 || j5 == -1 || j2 == -1 || j3 == -1) ? null : new zzaak(j2, j3, zza.zza, j4, j5);
                        }
                        this.zzg = zzaakVar;
                        if (zzaakVar != null) {
                            this.zzf = zzaakVar.zzd;
                        }
                    }
                } else {
                    ((zzwk) zzwqVar).zzo(this.zze, false);
                }
                this.zzc = 0;
                return 0;
            } else if (i == 4) {
                long zze = zzwqVar.zze();
                long j7 = this.zzf;
                if (zze == j7) {
                    if (!zzwqVar.zzm(this.zza.zzH(), 0, 1, true)) {
                        zzf();
                    } else {
                        zzwqVar.zzj();
                        if (this.zzj == null) {
                            this.zzj = new zzacf(0);
                        }
                        zzyr zzyrVar = new zzyr(zzwqVar, this.zzf);
                        this.zzi = zzyrVar;
                        if (this.zzj.zzd(zzyrVar)) {
                            zzacf zzacfVar = this.zzj;
                            long j8 = this.zzf;
                            zzws zzwsVar = this.zzb;
                            if (zzwsVar != null) {
                                zzacfVar.zzb(new zzyt(j8, zzwsVar));
                                zzdc[] zzdcVarArr = new zzdc[1];
                                zzaak zzaakVar2 = this.zzg;
                                if (zzaakVar2 != null) {
                                    zzdcVarArr[0] = zzaakVar2;
                                    zzg(zzdcVarArr);
                                    this.zzc = 5;
                                } else {
                                    throw null;
                                }
                            } else {
                                throw null;
                            }
                        } else {
                            zzf();
                        }
                    }
                    return 0;
                }
                zzxmVar.zza = j7;
                return 1;
            } else if (i == 5) {
                if (this.zzi == null || zzwqVar != this.zzh) {
                    this.zzh = zzwqVar;
                    this.zzi = new zzyr(zzwqVar, this.zzf);
                }
                zzacf zzacfVar2 = this.zzj;
                if (zzacfVar2 != null) {
                    int zza2 = zzacfVar2.zza(this.zzi, zzxmVar);
                    if (zza2 == 1) {
                        zzxmVar.zza += this.zzf;
                    }
                    return zza2;
                }
                throw null;
            } else if (i == 6) {
                return -1;
            } else {
                throw new IllegalStateException();
            }
        } else {
            this.zza.zzC(2);
            ((zzwk) zzwqVar).zzn(this.zza.zzH(), 0, 2, false);
            this.zze = this.zza.zzo() - 2;
            this.zzc = 2;
            return 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwp
    public final void zzb(zzws zzwsVar) {
        this.zzb = zzwsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzwp
    public final void zzc(long j, long j2) {
        if (j == 0) {
            this.zzc = 0;
            this.zzj = null;
        } else if (this.zzc == 5) {
            zzacf zzacfVar = this.zzj;
            if (zzacfVar != null) {
                zzacfVar.zzc(j, j2);
                return;
            }
            throw null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwp
    public final boolean zzd(zzwq zzwqVar) throws IOException {
        if (zze(zzwqVar) != 65496) {
            return false;
        }
        int zze = zze(zzwqVar);
        this.zzd = zze;
        if (zze == 65504) {
            this.zza.zzC(2);
            zzwk zzwkVar = (zzwk) zzwqVar;
            zzwkVar.zzm(this.zza.zzH(), 0, 2, false);
            zzwkVar.zzl(this.zza.zzo() - 2, false);
            zze = zze(zzwqVar);
            this.zzd = zze;
        }
        if (zze == 65505) {
            zzwk zzwkVar2 = (zzwk) zzwqVar;
            zzwkVar2.zzl(2, false);
            this.zza.zzC(6);
            zzwkVar2.zzm(this.zza.zzH(), 0, 6, false);
            if (this.zza.zzs() == 1165519206 && this.zza.zzo() == 0) {
                return true;
            }
        }
        return false;
    }
}
