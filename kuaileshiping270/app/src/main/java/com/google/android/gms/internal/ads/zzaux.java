package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.audio.DtsUtil;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes6.dex */
public final class zzaux implements zzars {
    public zzauv zze;
    public zzauv zzf;
    public zzapg zzg;
    public zzapg zzh;
    public long zzi;
    public zzauw zzk;
    public final zzavz zzl;
    public final zzauu zza = new zzauu();
    public final zzaut zzb = new zzaut();
    public final zzawu zzc = new zzawu(32);
    public final AtomicInteger zzd = new AtomicInteger();
    public int zzj = 65536;

    public zzaux(zzavz zzavzVar, byte[] bArr) {
        this.zzl = zzavzVar;
        zzauv zzauvVar = new zzauv(0L, 65536);
        this.zze = zzauvVar;
        this.zzf = zzauvVar;
    }

    private final int zzo(int i) {
        if (this.zzj == 65536) {
            this.zzj = 0;
            zzauv zzauvVar = this.zzf;
            if (zzauvVar.zzc) {
                this.zzf = zzauvVar.zze;
            }
            zzauv zzauvVar2 = this.zzf;
            zzavt zzb = this.zzl.zzb();
            zzauv zzauvVar3 = new zzauv(this.zzf.zzb, 65536);
            zzauvVar2.zzd = zzb;
            zzauvVar2.zze = zzauvVar3;
            zzauvVar2.zzc = true;
        }
        return Math.min(i, 65536 - this.zzj);
    }

    private final void zzp() {
        this.zza.zzg();
        zzauv zzauvVar = this.zze;
        if (zzauvVar.zzc) {
            zzauv zzauvVar2 = this.zzf;
            int i = (zzauvVar2.zzc ? 1 : 0) + (((int) (zzauvVar2.zza - zzauvVar.zza)) / 65536);
            zzavt[] zzavtVarArr = new zzavt[i];
            for (int i2 = 0; i2 < i; i2++) {
                zzavtVarArr[i2] = zzauvVar.zzd;
                zzauvVar.zzd = null;
                zzauvVar = zzauvVar.zze;
            }
            this.zzl.zzd(zzavtVarArr);
        }
        zzauv zzauvVar3 = new zzauv(0L, 65536);
        this.zze = zzauvVar3;
        this.zzf = zzauvVar3;
        this.zzi = 0L;
        this.zzj = 65536;
        this.zzl.zzg();
    }

    private final void zzq(long j) {
        while (true) {
            zzauv zzauvVar = this.zze;
            if (j >= zzauvVar.zzb) {
                this.zzl.zzc(zzauvVar.zzd);
                zzauv zzauvVar2 = this.zze;
                zzauvVar2.zzd = null;
                this.zze = zzauvVar2.zze;
            } else {
                return;
            }
        }
    }

    private final void zzr() {
        if (!this.zzd.compareAndSet(1, 0)) {
            zzp();
        }
    }

    private final void zzs(long j, byte[] bArr, int i) {
        zzq(j);
        int i2 = 0;
        while (i2 < i) {
            int i3 = (int) (j - this.zze.zza);
            int min = Math.min(i - i2, 65536 - i3);
            zzavt zzavtVar = this.zze.zzd;
            System.arraycopy(zzavtVar.zza, i3, bArr, i2, min);
            j += min;
            i2 += min;
            if (j == this.zze.zzb) {
                this.zzl.zzc(zzavtVar);
                zzauv zzauvVar = this.zze;
                zzauvVar.zzd = null;
                this.zze = zzauvVar.zze;
            }
        }
    }

    private final boolean zzt() {
        return this.zzd.compareAndSet(0, 1);
    }

    @Override // com.google.android.gms.internal.ads.zzars
    public final void zza(zzapg zzapgVar) {
        zzapg zzapgVar2 = zzapgVar == null ? null : zzapgVar;
        boolean zzk = this.zza.zzk(zzapgVar2);
        this.zzh = zzapgVar;
        zzauw zzauwVar = this.zzk;
        if (zzauwVar != null && zzk) {
            zzauwVar.zzv(zzapgVar2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzars
    public final void zzb(zzawu zzawuVar, int i) {
        if (zzt()) {
            while (i > 0) {
                int zzo = zzo(i);
                zzawuVar.zzq(this.zzf.zzd.zza, this.zzj, zzo);
                this.zzj += zzo;
                this.zzi += zzo;
                i -= zzo;
            }
            zzr();
            return;
        }
        zzawuVar.zzw(i);
    }

    @Override // com.google.android.gms.internal.ads.zzars
    public final void zzc(long j, int i, int i2, int i3, zzarr zzarrVar) {
        if (zzt()) {
            try {
                this.zza.zzh(j, i, this.zzi - i2, i2, zzarrVar);
            } finally {
                zzr();
            }
        } else {
            this.zza.zzi(j);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzars
    public final int zzd(zzari zzariVar, int i, boolean z) throws IOException, InterruptedException {
        if (!zzt()) {
            int zzb = zzariVar.zzb(i);
            if (zzb != -1) {
                return zzb;
            }
            throw new EOFException();
        }
        try {
            int zza = zzariVar.zza(this.zzf.zzd.zza, this.zzj, zzo(i));
            if (zza != -1) {
                this.zzj += zza;
                this.zzi += zza;
                return zza;
            }
            throw new EOFException();
        } finally {
            zzr();
        }
    }

    public final int zze() {
        return this.zza.zza();
    }

    public final int zzf(zzaph zzaphVar, zzarb zzarbVar, boolean z, boolean z2, long j) {
        int i;
        int zzb = this.zza.zzb(zzaphVar, zzarbVar, z, z2, this.zzg, this.zzb);
        if (zzb == -5) {
            this.zzg = zzaphVar.zza;
            return -5;
        } else if (zzb != -4) {
            return -3;
        } else {
            if (!zzarbVar.zzf()) {
                if (zzarbVar.zzc < j) {
                    zzarbVar.zza(Integer.MIN_VALUE);
                }
                if (zzarbVar.zzi()) {
                    zzaut zzautVar = this.zzb;
                    long j2 = zzautVar.zzb;
                    this.zzc.zzs(1);
                    zzs(j2, this.zzc.zza, 1);
                    long j3 = j2 + 1;
                    byte b = this.zzc.zza[0];
                    int i2 = b & 128;
                    int i3 = b & DtsUtil.FIRST_BYTE_BE;
                    zzaqz zzaqzVar = zzarbVar.zza;
                    if (zzaqzVar.zza == null) {
                        zzaqzVar.zza = new byte[16];
                    }
                    zzs(j3, zzaqzVar.zza, i3);
                    long j4 = j3 + i3;
                    if (i2 != 0) {
                        this.zzc.zzs(2);
                        zzs(j4, this.zzc.zza, 2);
                        j4 += 2;
                        i = this.zzc.zzj();
                    } else {
                        i = 1;
                    }
                    zzaqz zzaqzVar2 = zzarbVar.zza;
                    int[] iArr = zzaqzVar2.zzd;
                    if (iArr == null || iArr.length < i) {
                        iArr = new int[i];
                    }
                    int[] iArr2 = iArr;
                    int[] iArr3 = zzaqzVar2.zze;
                    if (iArr3 == null || iArr3.length < i) {
                        iArr3 = new int[i];
                    }
                    int[] iArr4 = iArr3;
                    if (i2 != 0) {
                        int i4 = i * 6;
                        this.zzc.zzs(i4);
                        zzs(j4, this.zzc.zza, i4);
                        j4 += i4;
                        this.zzc.zzv(0);
                        for (int i5 = 0; i5 < i; i5++) {
                            iArr2[i5] = this.zzc.zzj();
                            iArr4[i5] = this.zzc.zzi();
                        }
                    } else {
                        iArr2[0] = 0;
                        iArr4[0] = zzautVar.zza - ((int) (j4 - zzautVar.zzb));
                    }
                    zzarr zzarrVar = zzautVar.zzd;
                    zzaqz zzaqzVar3 = zzarbVar.zza;
                    byte[] bArr = zzarrVar.zzb;
                    byte[] bArr2 = zzaqzVar3.zza;
                    int i6 = zzarrVar.zza;
                    zzaqzVar3.zzb(i, iArr2, iArr4, bArr, bArr2, 1);
                    long j5 = zzautVar.zzb;
                    int i7 = (int) (j4 - j5);
                    zzautVar.zzb = j5 + i7;
                    zzautVar.zza -= i7;
                }
                zzarbVar.zzh(this.zzb.zza);
                zzaut zzautVar2 = this.zzb;
                long j6 = zzautVar2.zzb;
                ByteBuffer byteBuffer = zzarbVar.zzb;
                int i8 = zzautVar2.zza;
                zzq(j6);
                while (i8 > 0) {
                    int i9 = (int) (j6 - this.zze.zza);
                    int min = Math.min(i8, 65536 - i9);
                    zzavt zzavtVar = this.zze.zzd;
                    byteBuffer.put(zzavtVar.zza, i9, min);
                    j6 += min;
                    i8 -= min;
                    if (j6 == this.zze.zzb) {
                        this.zzl.zzc(zzavtVar);
                        zzauv zzauvVar = this.zze;
                        zzauvVar.zzd = null;
                        this.zze = zzauvVar.zze;
                    }
                }
                zzq(this.zzb.zzc);
            }
            return -4;
        }
    }

    public final long zzg() {
        return this.zza.zzc();
    }

    public final zzapg zzh() {
        return this.zza.zzf();
    }

    public final void zzi() {
        if (this.zzd.getAndSet(2) == 0) {
            zzp();
        }
    }

    public final void zzj(boolean z) {
        int andSet = this.zzd.getAndSet(true != z ? 2 : 0);
        zzp();
        this.zza.zzj();
        if (andSet == 2) {
            this.zzg = null;
        }
    }

    public final void zzk(zzauw zzauwVar) {
        this.zzk = zzauwVar;
    }

    public final void zzl() {
        long zzd = this.zza.zzd();
        if (zzd != -1) {
            zzq(zzd);
        }
    }

    public final boolean zzm() {
        return this.zza.zzl();
    }

    public final boolean zzn(long j, boolean z) {
        long zze = this.zza.zze(j, z);
        if (zze == -1) {
            return false;
        }
        zzq(zze);
        return true;
    }
}
