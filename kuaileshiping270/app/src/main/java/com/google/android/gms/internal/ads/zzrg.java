package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.audio.DtsUtil;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes6.dex */
public final class zzrg {
    public final zzfd zza = new zzfd(32);
    public zzrf zzb;
    public zzrf zzc;
    public zzrf zzd;
    public long zze;
    public final zztk zzf;

    public zzrg(zztk zztkVar, byte[] bArr) {
        this.zzf = zztkVar;
        zzrf zzrfVar = new zzrf(0L, 65536);
        this.zzb = zzrfVar;
        this.zzc = zzrfVar;
        this.zzd = zzrfVar;
    }

    private final int zzi(int i) {
        zzrf zzrfVar = this.zzd;
        if (!zzrfVar.zzc) {
            zzsx zzb = this.zzf.zzb();
            zzrf zzrfVar2 = new zzrf(this.zzd.zzb, 65536);
            zzrfVar.zzd = zzb;
            zzrfVar.zze = zzrfVar2;
            zzrfVar.zzc = true;
        }
        return Math.min(i, (int) (this.zzd.zzb - this.zze));
    }

    public static zzrf zzj(zzrf zzrfVar, long j) {
        while (j >= zzrfVar.zzb) {
            zzrfVar = zzrfVar.zze;
        }
        return zzrfVar;
    }

    public static zzrf zzk(zzrf zzrfVar, long j, ByteBuffer byteBuffer, int i) {
        zzrf zzj = zzj(zzrfVar, j);
        while (i > 0) {
            int min = Math.min(i, (int) (zzj.zzb - j));
            byteBuffer.put(zzj.zzd.zza, zzj.zza(j), min);
            i -= min;
            j += min;
            if (j == zzj.zzb) {
                zzj = zzj.zze;
            }
        }
        return zzj;
    }

    public static zzrf zzl(zzrf zzrfVar, long j, byte[] bArr, int i) {
        zzrf zzj = zzj(zzrfVar, j);
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (zzj.zzb - j));
            System.arraycopy(zzj.zzd.zza, zzj.zza(j), bArr, i - i2, min);
            i2 -= min;
            j += min;
            if (j == zzj.zzb) {
                zzj = zzj.zze;
            }
        }
        return zzj;
    }

    public static zzrf zzm(zzrf zzrfVar, zzda zzdaVar, zzri zzriVar, zzfd zzfdVar) {
        zzrf zzrfVar2;
        int i;
        if (zzdaVar.zzk()) {
            long j = zzriVar.zzb;
            zzfdVar.zzC(1);
            zzrf zzl = zzl(zzrfVar, j, zzfdVar.zzH(), 1);
            long j2 = j + 1;
            byte b = zzfdVar.zzH()[0];
            int i2 = b & 128;
            int i3 = b & DtsUtil.FIRST_BYTE_BE;
            zzcx zzcxVar = zzdaVar.zza;
            byte[] bArr = zzcxVar.zza;
            if (bArr == null) {
                zzcxVar.zza = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            zzrfVar2 = zzl(zzl, j2, zzcxVar.zza, i3);
            long j3 = j2 + i3;
            if (i2 != 0) {
                zzfdVar.zzC(2);
                zzrfVar2 = zzl(zzrfVar2, j3, zzfdVar.zzH(), 2);
                j3 += 2;
                i = zzfdVar.zzo();
            } else {
                i = 1;
            }
            int[] iArr = zzcxVar.zzd;
            if (iArr == null || iArr.length < i) {
                iArr = new int[i];
            }
            int[] iArr2 = iArr;
            int[] iArr3 = zzcxVar.zze;
            if (iArr3 == null || iArr3.length < i) {
                iArr3 = new int[i];
            }
            int[] iArr4 = iArr3;
            if (i2 != 0) {
                int i4 = i * 6;
                zzfdVar.zzC(i4);
                zzrfVar2 = zzl(zzrfVar2, j3, zzfdVar.zzH(), i4);
                j3 += i4;
                zzfdVar.zzF(0);
                for (int i5 = 0; i5 < i; i5++) {
                    iArr2[i5] = zzfdVar.zzo();
                    iArr4[i5] = zzfdVar.zzn();
                }
            } else {
                iArr2[0] = 0;
                iArr4[0] = zzriVar.zza - ((int) (j3 - zzriVar.zzb));
            }
            zzxs zzxsVar = zzriVar.zzc;
            int i6 = zzfn.zza;
            zzcxVar.zzc(i, iArr2, iArr4, zzxsVar.zzb, zzcxVar.zza, zzxsVar.zza, zzxsVar.zzc, zzxsVar.zzd);
            long j4 = zzriVar.zzb;
            int i7 = (int) (j3 - j4);
            zzriVar.zzb = j4 + i7;
            zzriVar.zza -= i7;
        } else {
            zzrfVar2 = zzrfVar;
        }
        if (zzdaVar.zze()) {
            zzfdVar.zzC(4);
            zzrf zzl2 = zzl(zzrfVar2, zzriVar.zzb, zzfdVar.zzH(), 4);
            int zzn = zzfdVar.zzn();
            zzriVar.zzb += 4;
            zzriVar.zza -= 4;
            zzdaVar.zzi(zzn);
            zzrf zzk = zzk(zzl2, zzriVar.zzb, zzdaVar.zzb, zzn);
            zzriVar.zzb += zzn;
            int i8 = zzriVar.zza - zzn;
            zzriVar.zza = i8;
            ByteBuffer byteBuffer = zzdaVar.zze;
            if (byteBuffer == null || byteBuffer.capacity() < i8) {
                zzdaVar.zze = ByteBuffer.allocate(i8);
            } else {
                zzdaVar.zze.clear();
            }
            return zzk(zzk, zzriVar.zzb, zzdaVar.zze, zzriVar.zza);
        }
        zzdaVar.zzi(zzriVar.zza);
        return zzk(zzrfVar2, zzriVar.zzb, zzdaVar.zzb, zzriVar.zza);
    }

    private final void zzn(int i) {
        long j = this.zze + i;
        this.zze = j;
        zzrf zzrfVar = this.zzd;
        if (j == zzrfVar.zzb) {
            this.zzd = zzrfVar.zze;
        }
    }

    public final int zza(zzdg zzdgVar, int i, boolean z) throws IOException {
        int zzi = zzi(i);
        zzrf zzrfVar = this.zzd;
        int zzg = zzdgVar.zzg(zzrfVar.zzd.zza, zzrfVar.zza(this.zze), zzi);
        if (zzg != -1) {
            zzn(zzg);
            return zzg;
        } else if (z) {
            return -1;
        } else {
            throw new EOFException();
        }
    }

    public final long zzb() {
        return this.zze;
    }

    public final void zzc(long j) {
        zzrf zzrfVar;
        if (j != -1) {
            while (true) {
                zzrfVar = this.zzb;
                if (j < zzrfVar.zzb) {
                    break;
                }
                this.zzf.zzc(zzrfVar.zzd);
                this.zzb = this.zzb.zzb();
            }
            if (this.zzc.zza < zzrfVar.zza) {
                this.zzc = zzrfVar;
            }
        }
    }

    public final void zzd(zzda zzdaVar, zzri zzriVar) {
        zzm(this.zzc, zzdaVar, zzriVar, this.zza);
    }

    public final void zze(zzda zzdaVar, zzri zzriVar) {
        this.zzc = zzm(this.zzc, zzdaVar, zzriVar, this.zza);
    }

    public final void zzf() {
        zzrf zzrfVar = this.zzb;
        if (zzrfVar.zzc) {
            zzrf zzrfVar2 = this.zzd;
            int i = (zzrfVar2.zzc ? 1 : 0) + (((int) (zzrfVar2.zza - zzrfVar.zza)) / 65536);
            zzsx[] zzsxVarArr = new zzsx[i];
            for (int i2 = 0; i2 < i; i2++) {
                zzsxVarArr[i2] = zzrfVar.zzd;
                zzrfVar = zzrfVar.zzb();
            }
            this.zzf.zzd(zzsxVarArr);
        }
        zzrf zzrfVar3 = new zzrf(0L, 65536);
        this.zzb = zzrfVar3;
        this.zzc = zzrfVar3;
        this.zzd = zzrfVar3;
        this.zze = 0L;
        this.zzf.zzg();
    }

    public final void zzg() {
        this.zzc = this.zzb;
    }

    public final void zzh(zzfd zzfdVar, int i) {
        while (i > 0) {
            int zzi = zzi(i);
            zzrf zzrfVar = this.zzd;
            zzfdVar.zzB(zzrfVar.zzd.zza, zzrfVar.zza(this.zze), zzi);
            i -= zzi;
            zzn(zzi);
        }
    }
}
