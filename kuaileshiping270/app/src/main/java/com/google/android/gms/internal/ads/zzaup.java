package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C1080C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.IdentityHashMap;

/* loaded from: classes6.dex */
public final class zzaup implements zzaum, zzaul {
    public final zzaum[] zza;
    public final IdentityHashMap<zzauy, Integer> zzb = new IdentityHashMap<>();
    public zzaul zzc;
    public int zzd;
    public zzavd zze;
    public zzaum[] zzf;
    public zzava zzg;

    public zzaup(zzaum... zzaumVarArr) {
        this.zza = zzaumVarArr;
    }

    @Override // com.google.android.gms.internal.ads.zzaum
    public final long zzB(zzavh[] zzavhVarArr, boolean[] zArr, zzauy[] zzauyVarArr, boolean[] zArr2, long j) {
        int length;
        zzauy[] zzauyVarArr2 = zzauyVarArr;
        int length2 = zzavhVarArr.length;
        int[] iArr = new int[length2];
        int[] iArr2 = new int[length2];
        int i = 0;
        while (true) {
            length = zzavhVarArr.length;
            if (i >= length) {
                break;
            }
            zzauy zzauyVar = zzauyVarArr2[i];
            iArr[i] = zzauyVar == null ? -1 : this.zzb.get(zzauyVar).intValue();
            iArr2[i] = -1;
            zzavh zzavhVar = zzavhVarArr[i];
            if (zzavhVar != null) {
                zzavc zzd = zzavhVar.zzd();
                int i2 = 0;
                while (true) {
                    zzaum[] zzaumVarArr = this.zza;
                    if (i2 >= zzaumVarArr.length) {
                        break;
                    } else if (zzaumVarArr[i2].zzn().zza(zzd) != -1) {
                        iArr2[i] = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            i++;
        }
        this.zzb.clear();
        zzauy[] zzauyVarArr3 = new zzauy[length];
        zzauy[] zzauyVarArr4 = new zzauy[length];
        zzavh[] zzavhVarArr2 = new zzavh[length];
        ArrayList arrayList = new ArrayList(this.zza.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < this.zza.length) {
            for (int i4 = 0; i4 < zzavhVarArr.length; i4++) {
                zzavh zzavhVar2 = null;
                zzauyVarArr4[i4] = iArr[i4] == i3 ? zzauyVarArr2[i4] : null;
                if (iArr2[i4] == i3) {
                    zzavhVar2 = zzavhVarArr[i4];
                }
                zzavhVarArr2[i4] = zzavhVar2;
            }
            zzavh[] zzavhVarArr3 = zzavhVarArr2;
            int i5 = i3;
            zzavhVarArr2 = zzavhVarArr2;
            ArrayList arrayList2 = arrayList;
            long zzB = this.zza[i3].zzB(zzavhVarArr3, zArr, zzauyVarArr4, zArr2, j2);
            if (i5 == 0) {
                j2 = zzB;
            } else if (zzB != j2) {
                throw new IllegalStateException("Children enabled at different positions");
            }
            boolean z = false;
            for (int i6 = 0; i6 < zzavhVarArr.length; i6++) {
                boolean z2 = true;
                if (iArr2[i6] == i5) {
                    zzawm.zze(zzauyVarArr4[i6] != null);
                    zzauy zzauyVar2 = zzauyVarArr4[i6];
                    zzauyVarArr3[i6] = zzauyVar2;
                    this.zzb.put(zzauyVar2, Integer.valueOf(i5));
                    z = true;
                } else if (iArr[i6] == i5) {
                    if (zzauyVarArr4[i6] != null) {
                        z2 = false;
                    }
                    zzawm.zze(z2);
                }
            }
            if (z) {
                arrayList2.add(this.zza[i5]);
            }
            i3 = i5 + 1;
            arrayList = arrayList2;
            zzauyVarArr2 = zzauyVarArr;
        }
        zzauy[] zzauyVarArr5 = zzauyVarArr2;
        ArrayList arrayList3 = arrayList;
        System.arraycopy(zzauyVarArr3, 0, zzauyVarArr5, 0, length);
        zzaum[] zzaumVarArr2 = new zzaum[arrayList3.size()];
        this.zzf = zzaumVarArr2;
        arrayList3.toArray(zzaumVarArr2);
        this.zzg = new zzaua(this.zzf);
        return j2;
    }

    @Override // com.google.android.gms.internal.ads.zzaum, com.google.android.gms.internal.ads.zzava
    public final long zza() {
        return this.zzg.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzaum, com.google.android.gms.internal.ads.zzava
    public final boolean zzbr(long j) {
        return this.zzg.zzbr(j);
    }

    @Override // com.google.android.gms.internal.ads.zzauz
    public final /* bridge */ /* synthetic */ void zzc(zzaum zzaumVar) {
        if (this.zze != null) {
            this.zzc.zzc(this);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaul
    public final void zzd(zzaum zzaumVar) {
        int i = this.zzd - 1;
        this.zzd = i;
        if (i <= 0) {
            int i2 = 0;
            for (zzaum zzaumVar2 : this.zza) {
                i2 += zzaumVar2.zzn().zzb;
            }
            zzavc[] zzavcVarArr = new zzavc[i2];
            int i3 = 0;
            for (zzaum zzaumVar3 : this.zza) {
                zzavd zzn = zzaumVar3.zzn();
                int i4 = zzn.zzb;
                for (int i5 = 0; i5 < i4; i5++) {
                    i3++;
                    zzavcVarArr[i3] = zzn.zzb(i5);
                }
            }
            this.zze = new zzavd(zzavcVarArr);
            this.zzc.zzd(this);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaum
    public final long zzg() {
        long j = Long.MAX_VALUE;
        for (zzaum zzaumVar : this.zzf) {
            long zzg = zzaumVar.zzg();
            if (zzg != Long.MIN_VALUE) {
                j = Math.min(j, zzg);
            }
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // com.google.android.gms.internal.ads.zzaum
    public final long zzh() {
        zzaum[] zzaumVarArr;
        long zzh = this.zza[0].zzh();
        int i = 1;
        while (true) {
            zzaum[] zzaumVarArr2 = this.zza;
            if (i >= zzaumVarArr2.length) {
                if (zzh != C1080C.TIME_UNSET) {
                    for (zzaum zzaumVar : this.zzf) {
                        if (zzaumVar != this.zza[0] && zzaumVar.zzi(zzh) != zzh) {
                            throw new IllegalStateException("Children seeked to different positions");
                        }
                    }
                }
                return zzh;
            } else if (zzaumVarArr2[i].zzh() == C1080C.TIME_UNSET) {
                i++;
            } else {
                throw new IllegalStateException("Child reported discontinuity");
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaum
    public final long zzi(long j) {
        long zzi = this.zzf[0].zzi(j);
        int i = 1;
        while (true) {
            zzaum[] zzaumVarArr = this.zzf;
            if (i >= zzaumVarArr.length) {
                return zzi;
            }
            if (zzaumVarArr[i].zzi(zzi) == zzi) {
                i++;
            } else {
                throw new IllegalStateException("Children seeked to different positions");
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaum
    public final zzavd zzn() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzaum
    public final void zzq(long j) {
        for (zzaum zzaumVar : this.zzf) {
            zzaumVar.zzq(j);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaum
    public final void zzs() throws IOException {
        for (zzaum zzaumVar : this.zza) {
            zzaumVar.zzs();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaum
    public final void zzw(zzaul zzaulVar, long j) {
        this.zzc = zzaulVar;
        zzaum[] zzaumVarArr = this.zza;
        this.zzd = zzaumVarArr.length;
        for (zzaum zzaumVar : zzaumVarArr) {
            zzaumVar.zzw(this, j);
        }
    }
}
