package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C1080C;

/* loaded from: classes6.dex */
public final class zzaei implements zzafe {
    public final zzadr zza;
    public final zzfc zzb = new zzfc(new byte[10], 10);
    public int zzc = 0;
    public int zzd;
    public zzfk zze;
    public boolean zzf;
    public boolean zzg;
    public boolean zzh;
    public int zzi;
    public int zzj;
    public boolean zzk;

    public zzaei(zzadr zzadrVar) {
        this.zza = zzadrVar;
    }

    private final void zzd(int i) {
        this.zzc = i;
        this.zzd = 0;
    }

    private final boolean zze(zzfd zzfdVar, @Nullable byte[] bArr, int i) {
        int min = Math.min(zzfdVar.zza(), i - this.zzd);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            zzfdVar.zzG(min);
        } else {
            zzfdVar.zzB(bArr, this.zzd, min);
        }
        int i2 = this.zzd + min;
        this.zzd = i2;
        return i2 == i;
    }

    @Override // com.google.android.gms.internal.ads.zzafe
    public final void zza(zzfd zzfdVar, int i) throws zzbj {
        int i2;
        long j;
        zzdy.zzb(this.zze);
        int i3 = -1;
        int i4 = 2;
        if ((i & 1) != 0) {
            int i5 = this.zzc;
            if (!(i5 == 0 || i5 == 1 || i5 == 2)) {
                int i6 = this.zzj;
                if (i6 != -1) {
                    StringBuilder sb = new StringBuilder(59);
                    sb.append("Unexpected start indicator: expected ");
                    sb.append(i6);
                    sb.append(" more bytes");
                    sb.toString();
                }
                this.zza.zzc();
            }
            zzd(1);
        }
        int i7 = i;
        while (zzfdVar.zza() > 0) {
            int i8 = this.zzc;
            if (i8 != 0) {
                int i9 = 0;
                if (i8 != 1) {
                    if (i8 != i4) {
                        int zza = zzfdVar.zza();
                        int i10 = this.zzj;
                        if (i10 != i3) {
                            i9 = zza - i10;
                        }
                        if (i9 > 0) {
                            zza -= i9;
                            zzfdVar.zzE(zzfdVar.zzc() + zza);
                        }
                        this.zza.zza(zzfdVar);
                        int i11 = this.zzj;
                        if (i11 != i3) {
                            int i12 = i11 - zza;
                            this.zzj = i12;
                            if (i12 == 0) {
                                this.zza.zzc();
                                zzd(1);
                            }
                        }
                    } else {
                        if (zze(zzfdVar, this.zzb.zza, Math.min(10, this.zzi)) && zze(zzfdVar, null, this.zzi)) {
                            this.zzb.zzh(0);
                            if (this.zzf) {
                                this.zzb.zzj(4);
                                int zzc = this.zzb.zzc(3);
                                this.zzb.zzj(1);
                                int zzc2 = this.zzb.zzc(15);
                                this.zzb.zzj(1);
                                long zzc3 = (zzc << 30) | (zzc2 << 15) | this.zzb.zzc(15);
                                this.zzb.zzj(1);
                                if (!this.zzh && this.zzg) {
                                    this.zzb.zzj(4);
                                    int zzc4 = this.zzb.zzc(3);
                                    this.zzb.zzj(1);
                                    int zzc5 = this.zzb.zzc(15);
                                    this.zzb.zzj(1);
                                    int zzc6 = this.zzb.zzc(15);
                                    this.zzb.zzj(1);
                                    this.zze.zzb((zzc4 << 30) | (zzc5 << 15) | zzc6);
                                    this.zzh = true;
                                }
                                j = this.zze.zzb(zzc3);
                            } else {
                                j = C1080C.TIME_UNSET;
                            }
                            if (true == this.zzk) {
                                i9 = 4;
                            }
                            i7 |= i9;
                            this.zza.zzd(j, i7);
                            zzd(3);
                            i3 = -1;
                        }
                    }
                } else if (zze(zzfdVar, this.zzb.zza, 9)) {
                    this.zzb.zzh(0);
                    int zzc7 = this.zzb.zzc(24);
                    if (zzc7 != 1) {
                        StringBuilder sb2 = new StringBuilder(41);
                        sb2.append("Unexpected start code prefix: ");
                        sb2.append(zzc7);
                        sb2.toString();
                        i3 = -1;
                        this.zzj = -1;
                        i2 = 0;
                    } else {
                        this.zzb.zzj(8);
                        int zzc8 = this.zzb.zzc(16);
                        this.zzb.zzj(5);
                        this.zzk = this.zzb.zzl();
                        this.zzb.zzj(2);
                        this.zzf = this.zzb.zzl();
                        this.zzg = this.zzb.zzl();
                        this.zzb.zzj(6);
                        int zzc9 = this.zzb.zzc(8);
                        this.zzi = zzc9;
                        if (zzc8 == 0) {
                            this.zzj = -1;
                        } else {
                            int i13 = (zzc8 - 3) - zzc9;
                            this.zzj = i13;
                            if (i13 < 0) {
                                StringBuilder sb3 = new StringBuilder(47);
                                sb3.append("Found negative packet payload size: ");
                                sb3.append(i13);
                                sb3.toString();
                                i3 = -1;
                                this.zzj = -1;
                                i2 = 2;
                            }
                        }
                        i3 = -1;
                        i2 = 2;
                    }
                    zzd(i2);
                } else {
                    i3 = -1;
                }
            } else {
                zzfdVar.zzG(zzfdVar.zza());
            }
            i4 = 2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzafe
    public final void zzb(zzfk zzfkVar, zzws zzwsVar, zzafd zzafdVar) {
        this.zze = zzfkVar;
        this.zza.zzb(zzwsVar, zzafdVar);
    }

    @Override // com.google.android.gms.internal.ads.zzafe
    public final void zzc() {
        this.zzc = 0;
        this.zzd = 0;
        this.zzh = false;
        this.zza.zze();
    }
}
