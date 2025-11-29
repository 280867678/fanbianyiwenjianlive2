package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C1080C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Stack;

/* loaded from: classes6.dex */
public final class zzasw implements zzarj, zzarq {
    public static final zzarl zza = new zzasu();
    public static final int zzb = zzaxb.zzg("qt  ");
    public int zzg;
    public int zzh;
    public long zzi;
    public int zzj;
    public zzawu zzk;
    public int zzl;
    public int zzm;
    public zzark zzn;
    public zzasv[] zzo;
    public long zzp;
    public boolean zzq;
    public final zzawu zze = new zzawu(16);
    public final Stack<zzase> zzf = new Stack<>();
    public final zzawu zzc = new zzawu(zzaws.zza);
    public final zzawu zzd = new zzawu(4);

    private final void zzh() {
        this.zzg = 0;
        this.zzj = 0;
    }

    private final void zzi(long j) throws zzapj {
        zzatr zzatrVar;
        zzatr zzatrVar2;
        zzarn zzarnVar;
        zzasy zza2;
        while (!this.zzf.isEmpty() && this.zzf.peek().zza == j) {
            zzase pop = this.zzf.pop();
            if (pop.zzaR == zzasg.zzE) {
                ArrayList arrayList = new ArrayList();
                zzarn zzarnVar2 = new zzarn();
                zzasf zzb2 = pop.zzb(zzasg.zzaC);
                if (zzb2 != null) {
                    zzatrVar = zzasn.zzc(zzb2, this.zzq);
                    if (zzatrVar != null) {
                        zzarnVar2.zzb(zzatrVar);
                    }
                } else {
                    zzatrVar = null;
                }
                long j2 = C1080C.TIME_UNSET;
                long j3 = Long.MAX_VALUE;
                int i = 0;
                while (i < pop.zzc.size()) {
                    zzase zzaseVar = pop.zzc.get(i);
                    if (zzaseVar.zzaR == zzasg.zzG && (zza2 = zzasn.zza(zzaseVar, pop.zzb(zzasg.zzF), C1080C.TIME_UNSET, null, this.zzq)) != null) {
                        zzatb zzb3 = zzasn.zzb(zza2, zzaseVar.zza(zzasg.zzH).zza(zzasg.zzI).zza(zzasg.zzJ), zzarnVar2);
                        if (zzb3.zza != 0) {
                            zzasv zzasvVar = new zzasv(zza2, zzb3, this.zzn.zzbq(i, zza2.zzb));
                            zzapg zze = zza2.zzf.zze(zzb3.zzd + 30);
                            if (zza2.zzb == 1) {
                                if (zzarnVar2.zza()) {
                                    zze = zze.zzd(zzarnVar2.zzb, zzarnVar2.zzc);
                                }
                                if (zzatrVar != null) {
                                    zze = zze.zzf(zzatrVar);
                                }
                            }
                            zzasvVar.zzc.zza(zze);
                            zzarnVar = zzarnVar2;
                            zzatrVar2 = zzatrVar;
                            long max = Math.max(j2, zza2.zze);
                            arrayList.add(zzasvVar);
                            long j4 = zzb3.zzb[0];
                            if (j4 < j3) {
                                j2 = max;
                                j3 = j4;
                            } else {
                                j2 = max;
                            }
                            i++;
                            zzarnVar2 = zzarnVar;
                            zzatrVar = zzatrVar2;
                        }
                    }
                    zzarnVar = zzarnVar2;
                    zzatrVar2 = zzatrVar;
                    i++;
                    zzarnVar2 = zzarnVar;
                    zzatrVar = zzatrVar2;
                }
                this.zzp = j2;
                this.zzo = (zzasv[]) arrayList.toArray(new zzasv[arrayList.size()]);
                this.zzn.zzb();
                this.zzn.zzc(this);
                this.zzf.clear();
                this.zzg = 2;
            } else if (!this.zzf.isEmpty()) {
                this.zzf.peek().zzc(pop);
            }
        }
        if (this.zzg != 2) {
            zzh();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzarq
    public final long zza() {
        return this.zzp;
    }

    @Override // com.google.android.gms.internal.ads.zzarq
    public final long zzb(long j) {
        long j2 = Long.MAX_VALUE;
        for (zzasv zzasvVar : this.zzo) {
            zzatb zzatbVar = zzasvVar.zzb;
            int zza2 = zzatbVar.zza(j);
            if (zza2 == -1) {
                zza2 = zzatbVar.zzb(j);
            }
            long j3 = zzatbVar.zzb[zza2];
            if (j3 < j2) {
                j2 = j3;
            }
        }
        return j2;
    }

    @Override // com.google.android.gms.internal.ads.zzarq
    public final boolean zzc() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzarj
    public final void zzd(zzark zzarkVar) {
        this.zzn = zzarkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzarj
    public final void zze(long j, long j2) {
        this.zzf.clear();
        this.zzj = 0;
        this.zzl = 0;
        this.zzm = 0;
        if (j == 0) {
            zzh();
            return;
        }
        zzasv[] zzasvVarArr = this.zzo;
        if (zzasvVarArr != null) {
            for (zzasv zzasvVar : zzasvVarArr) {
                zzatb zzatbVar = zzasvVar.zzb;
                int zza2 = zzatbVar.zza(j2);
                if (zza2 == -1) {
                    zza2 = zzatbVar.zzb(j2);
                }
                zzasvVar.zzd = zza2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    @Override // com.google.android.gms.internal.ads.zzarj
    public final int zzf(zzari zzariVar, zzaro zzaroVar) throws IOException, InterruptedException {
        zzasv[] zzasvVarArr;
        boolean z;
        boolean z2;
        while (true) {
            int i = this.zzg;
            if (i == 0) {
                if (this.zzj == 0) {
                    if (!zzariVar.zzh(this.zze.zza, 0, 8, true)) {
                        return -1;
                    }
                    this.zzj = 8;
                    this.zze.zzv(0);
                    this.zzi = this.zze.zzm();
                    this.zzh = this.zze.zze();
                }
                if (this.zzi == 1) {
                    zzariVar.zzh(this.zze.zza, 8, 8, false);
                    this.zzj += 8;
                    this.zzi = this.zze.zzn();
                }
                int i2 = this.zzh;
                if (i2 == zzasg.zzE || i2 == zzasg.zzG || i2 == zzasg.zzH || i2 == zzasg.zzI || i2 == zzasg.zzJ || i2 == zzasg.zzS) {
                    long zzd = (zzariVar.zzd() + this.zzi) - this.zzj;
                    this.zzf.add(new zzase(this.zzh, zzd));
                    if (this.zzi == this.zzj) {
                        zzi(zzd);
                    } else {
                        zzh();
                    }
                } else {
                    if (i2 == zzasg.zzU || i2 == zzasg.zzF || i2 == zzasg.zzV || i2 == zzasg.zzW || i2 == zzasg.zzao || i2 == zzasg.zzap || i2 == zzasg.zzaq || i2 == zzasg.zzT || i2 == zzasg.zzar || i2 == zzasg.zzas || i2 == zzasg.zzat || i2 == zzasg.zzau || i2 == zzasg.zzav || i2 == zzasg.zzR || i2 == zzasg.zzd || i2 == zzasg.zzaC) {
                        zzawm.zze(this.zzj == 8);
                        zzawm.zze(this.zzi <= 2147483647L);
                        zzawu zzawuVar = new zzawu((int) this.zzi);
                        this.zzk = zzawuVar;
                        System.arraycopy(this.zze.zza, 0, zzawuVar.zza, 0, 8);
                    } else {
                        this.zzk = null;
                    }
                    this.zzg = 1;
                }
            } else if (i != 1) {
                long j = Long.MAX_VALUE;
                int i3 = 0;
                int i4 = -1;
                while (true) {
                    zzasvVarArr = this.zzo;
                    if (i3 >= zzasvVarArr.length) {
                        break;
                    }
                    zzasv zzasvVar = zzasvVarArr[i3];
                    int i5 = zzasvVar.zzd;
                    zzatb zzatbVar = zzasvVar.zzb;
                    if (i5 != zzatbVar.zza) {
                        long j2 = zzatbVar.zzb[i5];
                        if (j2 < j) {
                            i4 = i3;
                            j = j2;
                        }
                    }
                    i3++;
                }
                if (i4 == -1) {
                    return -1;
                }
                zzasv zzasvVar2 = zzasvVarArr[i4];
                zzars zzarsVar = zzasvVar2.zzc;
                int i6 = zzasvVar2.zzd;
                zzatb zzatbVar2 = zzasvVar2.zzb;
                long j3 = zzatbVar2.zzb[i6];
                int i7 = zzatbVar2.zzc[i6];
                if (zzasvVar2.zza.zzg == 1) {
                    j3 += 8;
                    i7 -= 8;
                }
                long zzd2 = (j3 - zzariVar.zzd()) + this.zzl;
                if (zzd2 < 0 || zzd2 >= 262144) {
                    zzaroVar.zza = j3;
                    return 1;
                }
                int i8 = (int) zzd2;
                ?? r6 = 0;
                zzariVar.zzi(i8, false);
                int i9 = zzasvVar2.zza.zzk;
                if (i9 == 0) {
                    while (true) {
                        int i10 = this.zzl;
                        if (i10 >= i7) {
                            break;
                        }
                        int zzd3 = zzarsVar.zzd(zzariVar, i7 - i10, false);
                        this.zzl += zzd3;
                        this.zzm -= zzd3;
                    }
                } else {
                    byte[] bArr = this.zzd.zza;
                    bArr[0] = 0;
                    bArr[1] = 0;
                    bArr[2] = 0;
                    int i11 = 4 - i9;
                    while (this.zzl < i7) {
                        int i12 = this.zzm;
                        if (i12 == 0) {
                            zzariVar.zzh(this.zzd.zza, i11, i9, r6);
                            zzawu zzawuVar2 = this.zzd;
                            int i13 = r6 == true ? 1 : 0;
                            int i14 = r6 == true ? 1 : 0;
                            int i15 = r6 == true ? 1 : 0;
                            int i16 = r6 == true ? 1 : 0;
                            zzawuVar2.zzv(i13);
                            this.zzm = this.zzd.zzi();
                            this.zzc.zzv(r6);
                            zzarsVar.zzb(this.zzc, 4);
                            this.zzl += 4;
                            i7 += i11;
                        } else {
                            int zzd4 = zzarsVar.zzd(zzariVar, i12, r6);
                            this.zzl += zzd4;
                            this.zzm -= zzd4;
                            r6 = 0;
                        }
                    }
                }
                int i17 = i7;
                zzatb zzatbVar3 = zzasvVar2.zzb;
                zzarsVar.zzc(zzatbVar3.zze[i6], zzatbVar3.zzf[i6], i17, 0, null);
                zzasvVar2.zzd++;
                this.zzl = 0;
                this.zzm = 0;
                return 0;
            } else {
                long j4 = this.zzi - this.zzj;
                long zzd5 = zzariVar.zzd() + j4;
                zzawu zzawuVar3 = this.zzk;
                if (zzawuVar3 != null) {
                    zzariVar.zzh(zzawuVar3.zza, this.zzj, (int) j4, false);
                    if (this.zzh == zzasg.zzd) {
                        zzawu zzawuVar4 = this.zzk;
                        zzawuVar4.zzv(8);
                        if (zzawuVar4.zze() == zzb) {
                            z2 = true;
                            break;
                        }
                        zzawuVar4.zzw(4);
                        while (zzawuVar4.zza() > 0) {
                            if (zzawuVar4.zze() == zzb) {
                                z2 = true;
                                break;
                            }
                        }
                        z2 = false;
                        this.zzq = z2;
                    } else if (!this.zzf.isEmpty()) {
                        this.zzf.peek().zzd(new zzasf(this.zzh, this.zzk));
                    }
                } else if (j4 < 262144) {
                    zzariVar.zzi((int) j4, false);
                } else {
                    zzaroVar.zza = zzariVar.zzd() + j4;
                    z = true;
                    zzi(zzd5);
                    if (z && this.zzg != 2) {
                        return 1;
                    }
                }
                z = false;
                zzi(zzd5);
                if (z) {
                    return 1;
                }
                continue;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzarj
    public final boolean zzg(zzari zzariVar) throws IOException, InterruptedException {
        return zzasx.zzb(zzariVar);
    }
}
