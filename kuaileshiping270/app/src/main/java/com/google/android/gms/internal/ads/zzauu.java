package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzauu {
    public int zzi;
    public int zzj;
    public int zzk;
    public int zzl;
    public zzapg zzq;
    public int zza = 1000;
    public int[] zzb = new int[1000];
    public long[] zzc = new long[1000];
    public long[] zzf = new long[1000];
    public int[] zze = new int[1000];
    public int[] zzd = new int[1000];
    public zzarr[] zzg = new zzarr[1000];
    public zzapg[] zzh = new zzapg[1000];
    public long zzm = Long.MIN_VALUE;
    public long zzn = Long.MIN_VALUE;
    public boolean zzp = true;
    public boolean zzo = true;

    public final int zza() {
        return this.zzj + this.zzi;
    }

    public final synchronized int zzb(zzaph zzaphVar, zzarb zzarbVar, boolean z, boolean z2, zzapg zzapgVar, zzaut zzautVar) {
        if (zzl()) {
            if (!z) {
                zzapg[] zzapgVarArr = this.zzh;
                int i = this.zzk;
                if (zzapgVarArr[i] == zzapgVar) {
                    if (zzarbVar.zzb == null) {
                        return -3;
                    }
                    zzarbVar.zzc = this.zzf[i];
                    zzarbVar.zzc(this.zze[i]);
                    int[] iArr = this.zzd;
                    int i2 = this.zzk;
                    zzautVar.zza = iArr[i2];
                    zzautVar.zzb = this.zzc[i2];
                    zzautVar.zzd = this.zzg[i2];
                    this.zzm = Math.max(this.zzm, zzarbVar.zzc);
                    int i3 = this.zzi - 1;
                    this.zzi = i3;
                    int i4 = this.zzk + 1;
                    this.zzk = i4;
                    this.zzj++;
                    if (i4 == this.zza) {
                        this.zzk = 0;
                        i4 = 0;
                    }
                    zzautVar.zzc = i3 > 0 ? this.zzc[i4] : zzautVar.zzb + zzautVar.zza;
                    return -4;
                }
            }
            zzaphVar.zza = this.zzh[this.zzk];
            return -5;
        } else if (z2) {
            zzarbVar.zzc(4);
            return -4;
        } else {
            zzapg zzapgVar2 = this.zzq;
            if (zzapgVar2 == null || (!z && zzapgVar2 == zzapgVar)) {
                return -3;
            }
            zzaphVar.zza = zzapgVar2;
            return -5;
        }
    }

    public final synchronized long zzc() {
        return Math.max(this.zzm, this.zzn);
    }

    public final synchronized long zzd() {
        if (!zzl()) {
            return -1L;
        }
        int i = this.zzk;
        int i2 = this.zzi;
        int i3 = i + i2;
        int i4 = this.zza;
        int i5 = (i3 - 1) % i4;
        this.zzk = i3 % i4;
        this.zzj += i2;
        this.zzi = 0;
        return this.zzc[i5] + this.zzd[i5];
    }

    public final synchronized long zze(long j, boolean z) {
        if (zzl()) {
            long[] jArr = this.zzf;
            int i = this.zzk;
            if (j >= jArr[i]) {
                int i2 = 0;
                if (j > this.zzn && !z) {
                    return -1L;
                }
                int i3 = -1;
                while (i != this.zzl && this.zzf[i] <= j) {
                    if (1 == (this.zze[i] & 1)) {
                        i3 = i2;
                    }
                    i = (i + 1) % this.zza;
                    i2++;
                }
                if (i3 == -1) {
                    return -1L;
                }
                int i4 = (this.zzk + i3) % this.zza;
                this.zzk = i4;
                this.zzj += i3;
                this.zzi -= i3;
                return this.zzc[i4];
            }
        }
        return -1L;
    }

    public final synchronized zzapg zzf() {
        if (this.zzp) {
            return null;
        }
        return this.zzq;
    }

    public final void zzg() {
        this.zzj = 0;
        this.zzk = 0;
        this.zzl = 0;
        this.zzi = 0;
        this.zzo = true;
    }

    public final synchronized void zzh(long j, int i, long j2, int i2, zzarr zzarrVar) {
        if (this.zzo) {
            if ((i & 1) != 0) {
                this.zzo = false;
            } else {
                return;
            }
        }
        zzawm.zze(!this.zzp);
        zzi(j);
        long[] jArr = this.zzf;
        int i3 = this.zzl;
        jArr[i3] = j;
        long[] jArr2 = this.zzc;
        jArr2[i3] = j2;
        this.zzd[i3] = i2;
        this.zze[i3] = i;
        this.zzg[i3] = zzarrVar;
        this.zzh[i3] = this.zzq;
        this.zzb[i3] = 0;
        int i4 = this.zzi + 1;
        this.zzi = i4;
        int i5 = this.zza;
        if (i4 == i5) {
            int i6 = i5 + 1000;
            int[] iArr = new int[i6];
            long[] jArr3 = new long[i6];
            long[] jArr4 = new long[i6];
            int[] iArr2 = new int[i6];
            int[] iArr3 = new int[i6];
            zzarr[] zzarrVarArr = new zzarr[i6];
            zzapg[] zzapgVarArr = new zzapg[i6];
            int i7 = this.zzk;
            int i8 = i5 - i7;
            System.arraycopy(jArr2, i7, jArr3, 0, i8);
            System.arraycopy(this.zzf, this.zzk, jArr4, 0, i8);
            System.arraycopy(this.zze, this.zzk, iArr2, 0, i8);
            System.arraycopy(this.zzd, this.zzk, iArr3, 0, i8);
            System.arraycopy(this.zzg, this.zzk, zzarrVarArr, 0, i8);
            System.arraycopy(this.zzh, this.zzk, zzapgVarArr, 0, i8);
            System.arraycopy(this.zzb, this.zzk, iArr, 0, i8);
            int i9 = this.zzk;
            System.arraycopy(this.zzc, 0, jArr3, i8, i9);
            System.arraycopy(this.zzf, 0, jArr4, i8, i9);
            System.arraycopy(this.zze, 0, iArr2, i8, i9);
            System.arraycopy(this.zzd, 0, iArr3, i8, i9);
            System.arraycopy(this.zzg, 0, zzarrVarArr, i8, i9);
            System.arraycopy(this.zzh, 0, zzapgVarArr, i8, i9);
            System.arraycopy(this.zzb, 0, iArr, i8, i9);
            this.zzc = jArr3;
            this.zzf = jArr4;
            this.zze = iArr2;
            this.zzd = iArr3;
            this.zzg = zzarrVarArr;
            this.zzh = zzapgVarArr;
            this.zzb = iArr;
            this.zzk = 0;
            int i10 = this.zza;
            this.zzl = i10;
            this.zzi = i10;
            this.zza = i6;
            return;
        }
        int i11 = i3 + 1;
        this.zzl = i11;
        if (i11 == i5) {
            this.zzl = 0;
        }
    }

    public final synchronized void zzi(long j) {
        this.zzn = Math.max(this.zzn, j);
    }

    public final void zzj() {
        this.zzm = Long.MIN_VALUE;
        this.zzn = Long.MIN_VALUE;
    }

    public final synchronized boolean zzk(zzapg zzapgVar) {
        if (zzapgVar == null) {
            this.zzp = true;
            return false;
        }
        this.zzp = false;
        if (zzaxb.zzo(zzapgVar, this.zzq)) {
            return false;
        }
        this.zzq = zzapgVar;
        return true;
    }

    public final synchronized boolean zzl() {
        return this.zzi != 0;
    }
}
