package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* loaded from: classes6.dex */
public final class zzade extends zzadc {
    @Nullable
    public zzadd zza;
    public int zzb;
    public boolean zzc;
    @Nullable
    public zzxx zzd;
    @Nullable
    public zzxv zze;

    @Override // com.google.android.gms.internal.ads.zzadc
    public final long zza(zzfd zzfdVar) {
        int i = 0;
        if ((zzfdVar.zzH()[0] & 1) == 1) {
            return -1L;
        }
        byte b = zzfdVar.zzH()[0];
        zzadd zzaddVar = this.zza;
        zzdy.zzb(zzaddVar);
        int i2 = !zzaddVar.zzd[(b >> 1) & (255 >>> (8 - zzaddVar.zze))].zza ? zzaddVar.zza.zze : zzaddVar.zza.zzf;
        if (this.zzc) {
            i = (this.zzb + i2) / 4;
        }
        long j = i;
        if (zzfdVar.zzb() < zzfdVar.zzd() + 4) {
            byte[] copyOf = Arrays.copyOf(zzfdVar.zzH(), zzfdVar.zzd() + 4);
            zzfdVar.zzD(copyOf, copyOf.length);
        } else {
            zzfdVar.zzE(zzfdVar.zzd() + 4);
        }
        byte[] zzH = zzfdVar.zzH();
        zzH[zzfdVar.zzd() - 4] = (byte) (j & 255);
        zzH[zzfdVar.zzd() - 3] = (byte) ((j >>> 8) & 255);
        zzH[zzfdVar.zzd() - 2] = (byte) ((j >>> 16) & 255);
        zzH[zzfdVar.zzd() - 1] = (byte) ((j >>> 24) & 255);
        this.zzc = true;
        this.zzb = i2;
        return j;
    }

    @Override // com.google.android.gms.internal.ads.zzadc
    public final void zzb(boolean z) {
        super.zzb(z);
        if (z) {
            this.zza = null;
            this.zzd = null;
            this.zze = null;
        }
        this.zzb = 0;
        this.zzc = false;
    }

    @Override // com.google.android.gms.internal.ads.zzadc
    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    public final boolean zzc(zzfd zzfdVar, long j, zzacz zzaczVar) throws IOException {
        zzadd zzaddVar;
        int i;
        zzxu zzxuVar;
        int i2;
        zzxu zzxuVar2;
        zzxu zzxuVar3;
        if (this.zza == null) {
            zzxx zzxxVar = this.zzd;
            if (zzxxVar == null) {
                zzxy.zzc(1, zzfdVar, false);
                int zzh = zzfdVar.zzh();
                int zzk = zzfdVar.zzk();
                int zzh2 = zzfdVar.zzh();
                int zzg = zzfdVar.zzg();
                int i3 = zzg <= 0 ? -1 : zzg;
                int zzg2 = zzfdVar.zzg();
                int i4 = zzg2 <= 0 ? -1 : zzg2;
                int zzg3 = zzfdVar.zzg();
                int i5 = zzg3 <= 0 ? -1 : zzg3;
                int zzk2 = zzfdVar.zzk();
                this.zzd = new zzxx(zzh, zzk, zzh2, i3, i4, i5, (int) Math.pow(2.0d, zzk2 & 15), (int) Math.pow(2.0d, (zzk2 & 240) >> 4), 1 == (zzfdVar.zzk() & 1), Arrays.copyOf(zzfdVar.zzH(), zzfdVar.zzd()));
            } else {
                zzxv zzxvVar = this.zze;
                if (zzxvVar == null) {
                    this.zze = zzxy.zzb(zzfdVar, true, true);
                } else {
                    byte[] bArr = new byte[zzfdVar.zzd()];
                    System.arraycopy(zzfdVar.zzH(), 0, bArr, 0, zzfdVar.zzd());
                    int i6 = zzxxVar.zza;
                    int i7 = 5;
                    zzxy.zzc(5, zzfdVar, false);
                    int zzk3 = zzfdVar.zzk() + 1;
                    zzxu zzxuVar4 = new zzxu(zzfdVar.zzH());
                    zzxuVar4.zzc(zzfdVar.zzc() * 8);
                    int i8 = 0;
                    while (i8 < zzk3) {
                        if (zzxuVar4.zzb(24) == 5653314) {
                            int zzb = zzxuVar4.zzb(16);
                            int zzb2 = zzxuVar4.zzb(24);
                            long[] jArr = new long[zzb2];
                            long j2 = 0;
                            if (!zzxuVar4.zzd()) {
                                boolean zzd = zzxuVar4.zzd();
                                int i9 = 0;
                                while (i9 < zzb2) {
                                    if (zzd) {
                                        if (zzxuVar4.zzd()) {
                                            zzxuVar3 = zzxuVar4;
                                            jArr[i9] = zzxuVar4.zzb(i7) + 1;
                                        } else {
                                            zzxuVar3 = zzxuVar4;
                                            jArr[i9] = 0;
                                        }
                                        zzxuVar2 = zzxuVar3;
                                    } else {
                                        zzxuVar2 = zzxuVar4;
                                        jArr[i9] = zzxuVar2.zzb(5) + 1;
                                    }
                                    i9++;
                                    zzxuVar4 = zzxuVar2;
                                    i7 = 5;
                                }
                                zzxuVar = zzxuVar4;
                            } else {
                                zzxuVar = zzxuVar4;
                                int zzb3 = zzxuVar.zzb(5) + 1;
                                int i10 = 0;
                                while (i10 < zzb2) {
                                    int zzb4 = zzxuVar.zzb(zzxy.zza(zzb2 - i10));
                                    for (int i11 = 0; i11 < zzb4 && i10 < zzb2; i11++) {
                                        zzxvVar = zzxvVar;
                                        bArr = bArr;
                                        jArr[i10] = zzb3;
                                        i10++;
                                    }
                                    zzxvVar = zzxvVar;
                                    bArr = bArr;
                                    zzb3++;
                                }
                            }
                            zzxvVar = zzxvVar;
                            bArr = bArr;
                            int zzb5 = zzxuVar.zzb(4);
                            if (zzb5 <= 2) {
                                if (zzb5 != 1) {
                                    if (zzb5 == 2) {
                                        zzb5 = 2;
                                    } else {
                                        i2 = zzk3;
                                        i8++;
                                        zzxuVar4 = zzxuVar;
                                        zzk3 = i2;
                                        i7 = 5;
                                    }
                                }
                                zzxuVar.zzc(32);
                                zzxuVar.zzc(32);
                                int zzb6 = zzxuVar.zzb(4) + 1;
                                zzxuVar.zzc(1);
                                if (zzb5 != 1) {
                                    i2 = zzk3;
                                    j2 = zzb2 * zzb;
                                } else if (zzb != 0) {
                                    i2 = zzk3;
                                    j2 = (long) Math.floor(Math.pow(zzb2, 1.0d / zzb));
                                } else {
                                    i2 = zzk3;
                                }
                                zzxuVar.zzc((int) (zzb6 * j2));
                                i8++;
                                zzxuVar4 = zzxuVar;
                                zzk3 = i2;
                                i7 = 5;
                            } else {
                                StringBuilder sb = new StringBuilder(53);
                                sb.append("lookup type greater than 2 not decodable: ");
                                sb.append(zzb5);
                                throw zzbj.zza(sb.toString(), null);
                            }
                        } else {
                            int zza = zzxuVar4.zza();
                            StringBuilder sb2 = new StringBuilder(66);
                            sb2.append("expected code book to start with [0x56, 0x43, 0x42] at ");
                            sb2.append(zza);
                            throw zzbj.zza(sb2.toString(), null);
                        }
                    }
                    zzxv zzxvVar2 = zzxvVar;
                    byte[] bArr2 = bArr;
                    zzxu zzxuVar5 = zzxuVar4;
                    int i12 = 6;
                    int zzb7 = zzxuVar5.zzb(6) + 1;
                    for (int i13 = 0; i13 < zzb7; i13++) {
                        if (zzxuVar5.zzb(16) != 0) {
                            throw zzbj.zza("placeholder of time domain transforms not zeroed out", null);
                        }
                    }
                    int i14 = 1;
                    int zzb8 = zzxuVar5.zzb(6) + 1;
                    int i15 = 0;
                    while (true) {
                        int i16 = 3;
                        if (i15 < zzb8) {
                            int zzb9 = zzxuVar5.zzb(16);
                            if (zzb9 == 0) {
                                int i17 = 8;
                                zzxuVar5.zzc(8);
                                zzxuVar5.zzc(16);
                                zzxuVar5.zzc(16);
                                zzxuVar5.zzc(6);
                                zzxuVar5.zzc(8);
                                int zzb10 = zzxuVar5.zzb(4) + 1;
                                int i18 = 0;
                                while (i18 < zzb10) {
                                    zzxuVar5.zzc(i17);
                                    i18++;
                                    i17 = 8;
                                }
                            } else if (zzb9 == i14) {
                                int zzb11 = zzxuVar5.zzb(5);
                                int[] iArr = new int[zzb11];
                                int i19 = -1;
                                for (int i20 = 0; i20 < zzb11; i20++) {
                                    int zzb12 = zzxuVar5.zzb(4);
                                    iArr[i20] = zzb12;
                                    if (zzb12 > i19) {
                                        i19 = zzb12;
                                    }
                                }
                                int i21 = i19 + 1;
                                int[] iArr2 = new int[i21];
                                int i22 = 0;
                                while (i22 < i21) {
                                    iArr2[i22] = zzxuVar5.zzb(i16) + 1;
                                    int zzb13 = zzxuVar5.zzb(2);
                                    if (zzb13 > 0) {
                                        i = 8;
                                        zzxuVar5.zzc(8);
                                    } else {
                                        i = 8;
                                    }
                                    int i23 = 0;
                                    for (int i24 = 1; i23 < (i24 << zzb13); i24 = 1) {
                                        zzxuVar5.zzc(i);
                                        i23++;
                                        i = 8;
                                    }
                                    i22++;
                                    i16 = 3;
                                }
                                zzxuVar5.zzc(2);
                                int zzb14 = zzxuVar5.zzb(4);
                                int i25 = 0;
                                int i26 = 0;
                                for (int i27 = 0; i27 < zzb11; i27++) {
                                    i25 += iArr2[iArr[i27]];
                                    while (i26 < i25) {
                                        zzxuVar5.zzc(zzb14);
                                        i26++;
                                    }
                                }
                            } else {
                                StringBuilder sb3 = new StringBuilder(52);
                                sb3.append("floor type greater than 1 not decodable: ");
                                sb3.append(zzb9);
                                throw zzbj.zza(sb3.toString(), null);
                            }
                            i15++;
                            i12 = 6;
                            i14 = 1;
                        } else {
                            int i28 = 1;
                            int zzb15 = zzxuVar5.zzb(i12) + 1;
                            int i29 = 0;
                            while (i29 < zzb15) {
                                if (zzxuVar5.zzb(16) <= 2) {
                                    zzxuVar5.zzc(24);
                                    zzxuVar5.zzc(24);
                                    zzxuVar5.zzc(24);
                                    int zzb16 = zzxuVar5.zzb(i12) + i28;
                                    int i30 = 8;
                                    zzxuVar5.zzc(8);
                                    int[] iArr3 = new int[zzb16];
                                    for (int i31 = 0; i31 < zzb16; i31++) {
                                        iArr3[i31] = ((zzxuVar5.zzd() ? zzxuVar5.zzb(5) : 0) * 8) + zzxuVar5.zzb(3);
                                    }
                                    int i32 = 0;
                                    while (i32 < zzb16) {
                                        int i33 = 0;
                                        while (i33 < i30) {
                                            if ((iArr3[i32] & (1 << i33)) != 0) {
                                                zzxuVar5.zzc(i30);
                                            }
                                            i33++;
                                            i30 = 8;
                                        }
                                        i32++;
                                        i30 = 8;
                                    }
                                    i29++;
                                    i12 = 6;
                                    i28 = 1;
                                } else {
                                    throw zzbj.zza("residueType greater than 2 is not decodable", null);
                                }
                            }
                            int zzb17 = zzxuVar5.zzb(i12) + 1;
                            for (int i34 = 0; i34 < zzb17; i34++) {
                                int zzb18 = zzxuVar5.zzb(16);
                                if (zzb18 != 0) {
                                    StringBuilder sb4 = new StringBuilder(52);
                                    sb4.append("mapping type other than 0 not supported: ");
                                    sb4.append(zzb18);
                                    sb4.toString();
                                } else {
                                    int zzb19 = zzxuVar5.zzd() ? zzxuVar5.zzb(4) + 1 : 1;
                                    if (zzxuVar5.zzd()) {
                                        int zzb20 = zzxuVar5.zzb(8) + 1;
                                        for (int i35 = 0; i35 < zzb20; i35++) {
                                            int i36 = i6 - 1;
                                            zzxuVar5.zzc(zzxy.zza(i36));
                                            zzxuVar5.zzc(zzxy.zza(i36));
                                        }
                                    }
                                    if (zzxuVar5.zzb(2) == 0) {
                                        if (zzb19 > 1) {
                                            for (int i37 = 0; i37 < i6; i37++) {
                                                zzxuVar5.zzc(4);
                                            }
                                        }
                                        for (int i38 = 0; i38 < zzb19; i38++) {
                                            zzxuVar5.zzc(8);
                                            zzxuVar5.zzc(8);
                                            zzxuVar5.zzc(8);
                                        }
                                    } else {
                                        throw zzbj.zza("to reserved bits must be zero after mapping coupling steps", null);
                                    }
                                }
                            }
                            int zzb21 = zzxuVar5.zzb(6) + 1;
                            zzxw[] zzxwVarArr = new zzxw[zzb21];
                            for (int i39 = 0; i39 < zzb21; i39++) {
                                zzxwVarArr[i39] = new zzxw(zzxuVar5.zzd(), zzxuVar5.zzb(16), zzxuVar5.zzb(16), zzxuVar5.zzb(8));
                            }
                            if (zzxuVar5.zzd()) {
                                zzaddVar = new zzadd(zzxxVar, zzxvVar2, bArr2, zzxwVarArr, zzxy.zza(zzb21 - 1));
                            } else {
                                throw zzbj.zza("framing bit after modes not set as expected", null);
                            }
                        }
                    }
                }
            }
            zzaddVar = null;
            this.zza = zzaddVar;
            if (zzaddVar == null) {
                return true;
            }
            zzxx zzxxVar2 = zzaddVar.zza;
            ArrayList arrayList = new ArrayList();
            arrayList.add(zzxxVar2.zzg);
            arrayList.add(zzaddVar.zzc);
            zzz zzzVar = new zzz();
            zzzVar.zzS(MimeTypes.AUDIO_VORBIS);
            zzzVar.zzv(zzxxVar2.zzd);
            zzzVar.zzO(zzxxVar2.zzc);
            zzzVar.zzw(zzxxVar2.zza);
            zzzVar.zzT(zzxxVar2.zzb);
            zzzVar.zzI(arrayList);
            zzaczVar.zza = zzzVar.zzY();
            return true;
        } else if (zzaczVar.zza != null) {
            return false;
        } else {
            throw null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadc
    public final void zzi(long j) {
        super.zzi(j);
        int i = 0;
        this.zzc = j != 0;
        zzxx zzxxVar = this.zzd;
        if (zzxxVar != null) {
            i = zzxxVar.zze;
        }
        this.zzb = i;
    }
}
