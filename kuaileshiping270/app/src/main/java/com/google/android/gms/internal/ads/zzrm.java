package com.google.android.gms.internal.ads;

import android.os.Looper;
import androidx.annotation.CallSuper;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class zzrm implements zzxt {
    @Nullable
    public zzab zzA;
    public boolean zzB;
    public boolean zzC;
    @Nullable
    public zznl zzD;
    public final zzrg zza;
    @Nullable
    public final zznk zzd;
    @Nullable
    public final zzne zze;
    @Nullable
    public final Looper zzf;
    @Nullable
    public zzrl zzg;
    @Nullable
    public zzab zzh;
    public int zzp;
    public int zzq;
    public int zzr;
    public int zzs;
    public boolean zzw;
    @Nullable
    public zzab zzz;
    public final zzri zzb = new zzri();
    public int zzi = 1000;
    public int[] zzj = new int[1000];
    public long[] zzk = new long[1000];
    public long[] zzn = new long[1000];
    public int[] zzm = new int[1000];
    public int[] zzl = new int[1000];
    public zzxs[] zzo = new zzxs[1000];
    public final zzrt<zzrk> zzc = new zzrt<>(zzrh.zza);
    public long zzt = Long.MIN_VALUE;
    public long zzu = Long.MIN_VALUE;
    public long zzv = Long.MIN_VALUE;
    public boolean zzy = true;
    public boolean zzx = true;

    public zzrm(zztk zztkVar, @Nullable Looper looper, @Nullable zznk zznkVar, @Nullable zzne zzneVar, byte[] bArr) {
        this.zzf = looper;
        this.zzd = zznkVar;
        this.zze = zzneVar;
        this.zza = new zzrg(zztkVar, null);
    }

    private final int zzA(int i) {
        int i2 = this.zzr + i;
        int i3 = this.zzi;
        return i2 < i3 ? i2 : i2 - i3;
    }

    private final synchronized int zzB(zzhr zzhrVar, zzda zzdaVar, boolean z, boolean z2, zzri zzriVar) {
        zzdaVar.zzc = false;
        if (!zzJ()) {
            if (!z2 && !this.zzw) {
                zzab zzabVar = this.zzA;
                if (zzabVar == null || (!z && zzabVar == this.zzh)) {
                    return -3;
                }
                zzG(zzabVar, zzhrVar);
                return -5;
            }
            zzdaVar.zzc(4);
            return -4;
        }
        zzab zzabVar2 = this.zzc.zza(this.zzq + this.zzs).zza;
        if (!z && zzabVar2 == this.zzh) {
            int zzA = zzA(this.zzs);
            if (!zzK(zzA)) {
                zzdaVar.zzc = true;
                return -3;
            }
            zzdaVar.zzc(this.zzm[zzA]);
            long j = this.zzn[zzA];
            zzdaVar.zzd = j;
            if (j < this.zzt) {
                zzdaVar.zza(Integer.MIN_VALUE);
            }
            zzriVar.zza = this.zzl[zzA];
            zzriVar.zzb = this.zzk[zzA];
            zzriVar.zzc = this.zzo[zzA];
            return -4;
        }
        zzG(zzabVar2, zzhrVar);
        return -5;
    }

    private final synchronized long zzC(long j, boolean z, boolean z2) {
        int i;
        int i2 = this.zzp;
        if (i2 != 0) {
            long[] jArr = this.zzn;
            int i3 = this.zzr;
            if (j >= jArr[i3]) {
                if (z2 && (i = this.zzs) != i2) {
                    i2 = i + 1;
                }
                int zzz = zzz(i3, i2, j, false);
                if (zzz == -1) {
                    return -1L;
                }
                return zzE(zzz);
            }
        }
        return -1L;
    }

    private final synchronized long zzD() {
        int i = this.zzp;
        if (i == 0) {
            return -1L;
        }
        return zzE(i);
    }

    @GuardedBy("this")
    private final long zzE(int i) {
        int i2;
        long j = this.zzu;
        long j2 = Long.MIN_VALUE;
        if (i != 0) {
            int zzA = zzA(i - 1);
            for (int i3 = 0; i3 < i; i3++) {
                j2 = Math.max(j2, this.zzn[zzA]);
                if ((this.zzm[zzA] & 1) != 0) {
                    break;
                }
                zzA--;
                if (zzA == -1) {
                    zzA = this.zzi - 1;
                }
            }
        }
        this.zzu = Math.max(j, j2);
        this.zzp -= i;
        int i4 = this.zzq + i;
        this.zzq = i4;
        int i5 = this.zzr + i;
        this.zzr = i5;
        int i6 = this.zzi;
        if (i5 >= i6) {
            this.zzr = i5 - i6;
        }
        int i7 = this.zzs - i;
        this.zzs = i7;
        if (i7 < 0) {
            this.zzs = 0;
        }
        this.zzc.zze(i4);
        if (this.zzp != 0) {
            return this.zzk[this.zzr];
        }
        int i8 = this.zzr;
        if (i8 == 0) {
            i8 = this.zzi;
        }
        return this.zzk[i8 - 1] + this.zzl[i2];
    }

    private final synchronized void zzF(long j, int i, long j2, int i2, @Nullable zzxs zzxsVar) {
        int i3 = this.zzp;
        if (i3 > 0) {
            int zzA = zzA(i3 - 1);
            zzdy.zzd(this.zzk[zzA] + ((long) this.zzl[zzA]) <= j2);
        }
        this.zzw = (536870912 & i) != 0;
        this.zzv = Math.max(this.zzv, j);
        int zzA2 = zzA(this.zzp);
        this.zzn[zzA2] = j;
        this.zzk[zzA2] = j2;
        this.zzl[zzA2] = i2;
        this.zzm[zzA2] = i;
        this.zzo[zzA2] = zzxsVar;
        this.zzj[zzA2] = 0;
        if (this.zzc.zzf() || !this.zzc.zzb().zza.equals(this.zzA)) {
            zznj zznjVar = zznj.zzb;
            zzrt<zzrk> zzrtVar = this.zzc;
            int i4 = this.zzq + this.zzp;
            zzab zzabVar = this.zzA;
            if (zzabVar != null) {
                zzrtVar.zzc(i4, new zzrk(zzabVar, zznjVar, null));
            } else {
                throw null;
            }
        }
        int i5 = this.zzp + 1;
        this.zzp = i5;
        int i6 = this.zzi;
        if (i5 == i6) {
            int i7 = i6 + 1000;
            int[] iArr = new int[i7];
            long[] jArr = new long[i7];
            long[] jArr2 = new long[i7];
            int[] iArr2 = new int[i7];
            int[] iArr3 = new int[i7];
            zzxs[] zzxsVarArr = new zzxs[i7];
            int i8 = this.zzr;
            int i9 = i6 - i8;
            System.arraycopy(this.zzk, i8, jArr, 0, i9);
            System.arraycopy(this.zzn, this.zzr, jArr2, 0, i9);
            System.arraycopy(this.zzm, this.zzr, iArr2, 0, i9);
            System.arraycopy(this.zzl, this.zzr, iArr3, 0, i9);
            System.arraycopy(this.zzo, this.zzr, zzxsVarArr, 0, i9);
            System.arraycopy(this.zzj, this.zzr, iArr, 0, i9);
            int i10 = this.zzr;
            System.arraycopy(this.zzk, 0, jArr, i9, i10);
            System.arraycopy(this.zzn, 0, jArr2, i9, i10);
            System.arraycopy(this.zzm, 0, iArr2, i9, i10);
            System.arraycopy(this.zzl, 0, iArr3, i9, i10);
            System.arraycopy(this.zzo, 0, zzxsVarArr, i9, i10);
            System.arraycopy(this.zzj, 0, iArr, i9, i10);
            this.zzk = jArr;
            this.zzn = jArr2;
            this.zzm = iArr2;
            this.zzl = iArr3;
            this.zzo = zzxsVarArr;
            this.zzj = iArr;
            this.zzr = 0;
            this.zzi = i7;
        }
    }

    private final void zzG(zzab zzabVar, zzhr zzhrVar) {
        zzab zzabVar2 = this.zzh;
        zznl zznlVar = null;
        zzs zzsVar = zzabVar2 == null ? null : zzabVar2.zzp;
        this.zzh = zzabVar;
        zzs zzsVar2 = zzabVar.zzp;
        zzhrVar.zza = zzabVar.zzc(this.zzd.zza(zzabVar));
        zzhrVar.zzb = this.zzD;
        if (zzabVar2 == null || !zzfn.zzP(zzsVar, zzsVar2)) {
            if (zzabVar.zzp != null) {
                zznlVar = new zznl(new zznc(new zznn(1), 6001));
            }
            this.zzD = zznlVar;
            zzhrVar.zzb = zznlVar;
        }
    }

    private final void zzH() {
        if (this.zzD != null) {
            this.zzD = null;
            this.zzh = null;
        }
    }

    private final synchronized void zzI() {
        this.zzs = 0;
        this.zza.zzg();
    }

    private final boolean zzJ() {
        return this.zzs != this.zzp;
    }

    private final boolean zzK(int i) {
        if (this.zzD != null) {
            return (this.zzm[i] & 1073741824) != 0 ? false : false;
        }
        return true;
    }

    private final synchronized boolean zzL(zzab zzabVar) {
        this.zzy = false;
        if (zzfn.zzP(zzabVar, this.zzA)) {
            return false;
        }
        if (this.zzc.zzf() || !this.zzc.zzb().zza.equals(zzabVar)) {
            this.zzA = zzabVar;
        } else {
            this.zzA = this.zzc.zzb().zza;
        }
        zzab zzabVar2 = this.zzA;
        this.zzB = zzbi.zzf(zzabVar2.zzm, zzabVar2.zzj);
        this.zzC = false;
        return true;
    }

    public static /* synthetic */ void zzl(zzrk zzrkVar) {
        zznj zznjVar = zzrkVar.zzb;
        int i = zzni.zza;
    }

    private final int zzz(int i, int i2, long j, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = (this.zzn[i] > j ? 1 : (this.zzn[i] == j ? 0 : -1));
            if (i5 > 0) {
                break;
            }
            if (!z || (this.zzm[i] & 1) != 0) {
                i3 = i4;
                if (i5 == 0) {
                    break;
                }
            }
            i++;
            if (i == this.zzi) {
                i = 0;
            }
        }
        return i3;
    }

    public final int zza() {
        return this.zzq + this.zzs;
    }

    public final synchronized int zzb(long j, boolean z) {
        int zzA = zzA(this.zzs);
        if (zzJ() && j >= this.zzn[zzA]) {
            if (j > this.zzv && z) {
                return this.zzp - this.zzs;
            }
            int zzz = zzz(zzA, this.zzp - this.zzs, j, true);
            if (zzz == -1) {
                return 0;
            }
            return zzz;
        }
        return 0;
    }

    public final int zzc() {
        return this.zzq + this.zzp;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
        if (r9 != 0) goto L18;
     */
    @androidx.annotation.CallSuper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zzd(com.google.android.gms.internal.ads.zzhr r9, com.google.android.gms.internal.ads.zzda r10, int r11, boolean r12) {
        /*
            r8 = this;
            r0 = r11 & 2
            r1 = 1
            if (r0 == 0) goto L7
            r5 = 1
            goto L9
        L7:
            r0 = 0
            r5 = 0
        L9:
            com.google.android.gms.internal.ads.zzri r7 = r8.zzb
            r2 = r8
            r3 = r9
            r4 = r10
            r6 = r12
            int r9 = r2.zzB(r3, r4, r5, r6, r7)
            r12 = -4
            if (r9 != r12) goto L3e
            boolean r9 = r10.zzg()
            if (r9 != 0) goto L3d
            r9 = r11 & 1
            r11 = r11 & 4
            if (r11 != 0) goto L34
            if (r9 == 0) goto L2c
            com.google.android.gms.internal.ads.zzrg r9 = r8.zza
            com.google.android.gms.internal.ads.zzri r11 = r8.zzb
            r9.zzd(r10, r11)
            goto L3d
        L2c:
            com.google.android.gms.internal.ads.zzrg r9 = r8.zza
            com.google.android.gms.internal.ads.zzri r11 = r8.zzb
            r9.zze(r10, r11)
            goto L37
        L34:
            if (r9 == 0) goto L37
            goto L3d
        L37:
            int r9 = r8.zzs
            int r9 = r9 + r1
            r8.zzs = r9
            return r12
        L3d:
            r9 = -4
        L3e:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzrm.zzd(com.google.android.gms.internal.ads.zzhr, com.google.android.gms.internal.ads.zzda, int, boolean):int");
    }

    @Override // com.google.android.gms.internal.ads.zzxt
    public final /* synthetic */ int zze(zzdg zzdgVar, int i, boolean z) {
        return zzxr.zza(this, zzdgVar, i, true);
    }

    @Override // com.google.android.gms.internal.ads.zzxt
    public final int zzf(zzdg zzdgVar, int i, boolean z, int i2) throws IOException {
        return this.zza.zza(zzdgVar, i, z);
    }

    public final synchronized long zzg() {
        return this.zzv;
    }

    @Nullable
    public final synchronized zzab zzh() {
        if (this.zzy) {
            return null;
        }
        return this.zzA;
    }

    public final void zzi(long j, boolean z, boolean z2) {
        this.zza.zzc(zzC(j, false, z2));
    }

    public final void zzj() {
        this.zza.zzc(zzD());
    }

    @Override // com.google.android.gms.internal.ads.zzxt
    public final void zzk(zzab zzabVar) {
        this.zzz = zzabVar;
        boolean zzL = zzL(zzabVar);
        zzrl zzrlVar = this.zzg;
        if (zzrlVar != null && zzL) {
            zzrlVar.zzJ(zzabVar);
        }
    }

    @CallSuper
    public final void zzm() throws IOException {
        zznl zznlVar = this.zzD;
        if (zznlVar != null) {
            throw zznlVar.zza();
        }
    }

    @CallSuper
    public final void zzn() {
        zzj();
        zzH();
    }

    @CallSuper
    public final void zzo() {
        zzp(true);
        zzH();
    }

    @CallSuper
    public final void zzp(boolean z) {
        this.zza.zzf();
        this.zzp = 0;
        this.zzq = 0;
        this.zzr = 0;
        this.zzs = 0;
        this.zzx = true;
        this.zzt = Long.MIN_VALUE;
        this.zzu = Long.MIN_VALUE;
        this.zzv = Long.MIN_VALUE;
        this.zzw = false;
        this.zzc.zzd();
        if (z) {
            this.zzz = null;
            this.zzA = null;
            this.zzy = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxt
    public final /* synthetic */ void zzq(zzfd zzfdVar, int i) {
        zzxr.zzb(this, zzfdVar, i);
    }

    @Override // com.google.android.gms.internal.ads.zzxt
    public final void zzr(zzfd zzfdVar, int i, int i2) {
        this.zza.zzh(zzfdVar, i);
    }

    @Override // com.google.android.gms.internal.ads.zzxt
    public final void zzs(long j, int i, int i2, int i3, @Nullable zzxs zzxsVar) {
        int i4 = i & 1;
        if (this.zzx) {
            if (i4 != 0) {
                this.zzx = false;
            } else {
                return;
            }
        }
        if (this.zzB) {
            if (j >= this.zzt) {
                if (i4 == 0) {
                    if (!this.zzC) {
                        String valueOf = String.valueOf(this.zzA);
                        String.valueOf(valueOf).length();
                        "Overriding unexpected non-sync sample for format: ".concat(String.valueOf(valueOf));
                        this.zzC = true;
                    }
                    i |= 1;
                }
            } else {
                return;
            }
        }
        zzF(j, i, (this.zza.zzb() - i2) - i3, i2, zzxsVar);
    }

    public final void zzt(long j) {
        this.zzt = j;
    }

    public final void zzu(@Nullable zzrl zzrlVar) {
        this.zzg = zzrlVar;
    }

    public final synchronized void zzv(int i) {
        boolean z = false;
        if (i >= 0) {
            try {
                if (this.zzs + i <= this.zzp) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        zzdy.zzd(z);
        this.zzs += i;
    }

    public final synchronized boolean zzw() {
        return this.zzw;
    }

    @CallSuper
    public final synchronized boolean zzx(boolean z) {
        boolean z2 = true;
        if (!zzJ()) {
            if (!z && !this.zzw) {
                zzab zzabVar = this.zzA;
                if (zzabVar == null) {
                    z2 = false;
                } else if (zzabVar == this.zzh) {
                    return false;
                }
            }
            return z2;
        } else if (this.zzc.zza(this.zzq + this.zzs).zza != this.zzh) {
            return true;
        } else {
            return zzK(zzA(this.zzs));
        }
    }

    public final synchronized boolean zzy(long j, boolean z) {
        zzI();
        int zzA = zzA(this.zzs);
        if (!zzJ() || j < this.zzn[zzA] || (j > this.zzv && !z)) {
            return false;
        }
        int zzz = zzz(zzA, this.zzp - this.zzs, j, true);
        if (zzz == -1) {
            return false;
        }
        this.zzt = j;
        this.zzs += zzz;
        return true;
    }
}
