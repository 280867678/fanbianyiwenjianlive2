package com.google.android.gms.internal;

import java.io.IOException;

public final class zzbs extends zzfjm<zzbs> {
    private static volatile zzbs[] zzyk;
    public String string = "";
    public int type = 1;
    public zzbs[] zzyl = zzx();
    public zzbs[] zzym = zzx();
    public zzbs[] zzyn = zzx();
    public String zzyo = "";
    public String zzyp = "";
    public long zzyq = 0;
    public boolean zzyr = false;
    public zzbs[] zzys = zzx();
    public int[] zzyt = zzfjv.zzpnp;
    public boolean zzyu = false;

    public zzbs() {
        this.zzpnc = null;
        this.zzpfd = -1;
    }

    private static int zze(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                return i;
            default:
                StringBuilder sb = new StringBuilder(40);
                sb.append(i);
                sb.append(" is not a valid enum Escaping");
                throw new IllegalArgumentException(sb.toString());
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: zzf */
    public final zzbs zza(zzfjj zzfjj) throws IOException {
        while (true) {
            int zzcvt = zzfjj.zzcvt();
            switch (zzcvt) {
                case 0:
                    return this;
                case 8:
                    try {
                        int zzcwi = zzfjj.zzcwi();
                        switch (zzcwi) {
                            default:
                                StringBuilder sb = new StringBuilder(36);
                                sb.append(zzcwi);
                                sb.append(" is not a valid enum Type");
                                throw new IllegalArgumentException(sb.toString());
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                                this.type = zzcwi;
                                continue;
                        }
                    } catch (IllegalArgumentException unused) {
                        zzfjj.zzmg(zzfjj.getPosition());
                        zza(zzfjj, zzcvt);
                        break;
                    }
                case 18:
                    this.string = zzfjj.readString();
                    break;
                case 26:
                    int zzb = zzfjv.zzb(zzfjj, 26);
                    zzbs[] zzbsArr = this.zzyl;
                    int length = zzbsArr == null ? 0 : zzbsArr.length;
                    zzbs[] zzbsArr2 = new zzbs[(zzb + length)];
                    if (length != 0) {
                        System.arraycopy(this.zzyl, 0, zzbsArr2, 0, length);
                    }
                    while (length < zzbsArr2.length - 1) {
                        zzbsArr2[length] = new zzbs();
                        zzfjj.zza(zzbsArr2[length]);
                        zzfjj.zzcvt();
                        length++;
                    }
                    zzbsArr2[length] = new zzbs();
                    zzfjj.zza(zzbsArr2[length]);
                    this.zzyl = zzbsArr2;
                    break;
                case 34:
                    int zzb2 = zzfjv.zzb(zzfjj, 34);
                    zzbs[] zzbsArr3 = this.zzym;
                    int length2 = zzbsArr3 == null ? 0 : zzbsArr3.length;
                    zzbs[] zzbsArr4 = new zzbs[(zzb2 + length2)];
                    if (length2 != 0) {
                        System.arraycopy(this.zzym, 0, zzbsArr4, 0, length2);
                    }
                    while (length2 < zzbsArr4.length - 1) {
                        zzbsArr4[length2] = new zzbs();
                        zzfjj.zza(zzbsArr4[length2]);
                        zzfjj.zzcvt();
                        length2++;
                    }
                    zzbsArr4[length2] = new zzbs();
                    zzfjj.zza(zzbsArr4[length2]);
                    this.zzym = zzbsArr4;
                    break;
                case 42:
                    int zzb3 = zzfjv.zzb(zzfjj, 42);
                    zzbs[] zzbsArr5 = this.zzyn;
                    int length3 = zzbsArr5 == null ? 0 : zzbsArr5.length;
                    zzbs[] zzbsArr6 = new zzbs[(zzb3 + length3)];
                    if (length3 != 0) {
                        System.arraycopy(this.zzyn, 0, zzbsArr6, 0, length3);
                    }
                    while (length3 < zzbsArr6.length - 1) {
                        zzbsArr6[length3] = new zzbs();
                        zzfjj.zza(zzbsArr6[length3]);
                        zzfjj.zzcvt();
                        length3++;
                    }
                    zzbsArr6[length3] = new zzbs();
                    zzfjj.zza(zzbsArr6[length3]);
                    this.zzyn = zzbsArr6;
                    break;
                case 50:
                    this.zzyo = zzfjj.readString();
                    break;
                case 58:
                    this.zzyp = zzfjj.readString();
                    break;
                case 64:
                    this.zzyq = zzfjj.zzcwn();
                    break;
                case 72:
                    this.zzyu = zzfjj.zzcvz();
                    break;
                case 80:
                    int zzb4 = zzfjv.zzb(zzfjj, 80);
                    int[] iArr = new int[zzb4];
                    int i = 0;
                    for (int i2 = 0; i2 < zzb4; i2++) {
                        if (i2 != 0) {
                            zzfjj.zzcvt();
                        }
                        int position = zzfjj.getPosition();
                        try {
                            iArr[i] = zze(zzfjj.zzcwi());
                            i++;
                        } catch (IllegalArgumentException unused2) {
                            zzfjj.zzmg(position);
                            zza(zzfjj, zzcvt);
                        }
                    }
                    if (i == 0) {
                        break;
                    } else {
                        int[] iArr2 = this.zzyt;
                        int length4 = iArr2 == null ? 0 : iArr2.length;
                        if (length4 != 0 || i != iArr.length) {
                            int[] iArr3 = new int[(length4 + i)];
                            if (length4 != 0) {
                                System.arraycopy(this.zzyt, 0, iArr3, 0, length4);
                            }
                            System.arraycopy(iArr, 0, iArr3, length4, i);
                            this.zzyt = iArr3;
                            break;
                        } else {
                            this.zzyt = iArr;
                            break;
                        }
                    }
                case 82:
                    int zzks = zzfjj.zzks(zzfjj.zzcwi());
                    int position2 = zzfjj.getPosition();
                    int i3 = 0;
                    while (zzfjj.zzcwk() > 0) {
                        try {
                            zze(zzfjj.zzcwi());
                            i3++;
                        } catch (IllegalArgumentException unused3) {
                        }
                    }
                    if (i3 != 0) {
                        zzfjj.zzmg(position2);
                        int[] iArr4 = this.zzyt;
                        int length5 = iArr4 == null ? 0 : iArr4.length;
                        int[] iArr5 = new int[(i3 + length5)];
                        if (length5 != 0) {
                            System.arraycopy(this.zzyt, 0, iArr5, 0, length5);
                        }
                        while (zzfjj.zzcwk() > 0) {
                            int position3 = zzfjj.getPosition();
                            try {
                                iArr5[length5] = zze(zzfjj.zzcwi());
                                length5++;
                            } catch (IllegalArgumentException unused4) {
                                zzfjj.zzmg(position3);
                                zza(zzfjj, 80);
                            }
                        }
                        this.zzyt = iArr5;
                    }
                    zzfjj.zzkt(zzks);
                    break;
                case 90:
                    int zzb5 = zzfjv.zzb(zzfjj, 90);
                    zzbs[] zzbsArr7 = this.zzys;
                    int length6 = zzbsArr7 == null ? 0 : zzbsArr7.length;
                    zzbs[] zzbsArr8 = new zzbs[(zzb5 + length6)];
                    if (length6 != 0) {
                        System.arraycopy(this.zzys, 0, zzbsArr8, 0, length6);
                    }
                    while (length6 < zzbsArr8.length - 1) {
                        zzbsArr8[length6] = new zzbs();
                        zzfjj.zza(zzbsArr8[length6]);
                        zzfjj.zzcvt();
                        length6++;
                    }
                    zzbsArr8[length6] = new zzbs();
                    zzfjj.zza(zzbsArr8[length6]);
                    this.zzys = zzbsArr8;
                    break;
                case 96:
                    this.zzyr = zzfjj.zzcvz();
                    break;
                default:
                    if (super.zza(zzfjj, zzcvt)) {
                        break;
                    } else {
                        return this;
                    }
            }
        }
    }

    public static zzbs[] zzx() {
        if (zzyk == null) {
            synchronized (zzfjq.zzpnk) {
                if (zzyk == null) {
                    zzyk = new zzbs[0];
                }
            }
        }
        return zzyk;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzbs)) {
            return false;
        }
        zzbs zzbs = (zzbs) obj;
        if (this.type != zzbs.type) {
            return false;
        }
        String str = this.string;
        if (str == null) {
            if (zzbs.string != null) {
                return false;
            }
        } else if (!str.equals(zzbs.string)) {
            return false;
        }
        if (!zzfjq.equals(this.zzyl, zzbs.zzyl) || !zzfjq.equals(this.zzym, zzbs.zzym) || !zzfjq.equals(this.zzyn, zzbs.zzyn)) {
            return false;
        }
        String str2 = this.zzyo;
        if (str2 == null) {
            if (zzbs.zzyo != null) {
                return false;
            }
        } else if (!str2.equals(zzbs.zzyo)) {
            return false;
        }
        String str3 = this.zzyp;
        if (str3 == null) {
            if (zzbs.zzyp != null) {
                return false;
            }
        } else if (!str3.equals(zzbs.zzyp)) {
            return false;
        }
        if (this.zzyq == zzbs.zzyq && this.zzyr == zzbs.zzyr && zzfjq.equals(this.zzys, zzbs.zzys) && zzfjq.equals(this.zzyt, zzbs.zzyt) && this.zzyu == zzbs.zzyu) {
            return (this.zzpnc == null || this.zzpnc.isEmpty()) ? zzbs.zzpnc == null || zzbs.zzpnc.isEmpty() : this.zzpnc.equals(zzbs.zzpnc);
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (((getClass().getName().hashCode() + 527) * 31) + this.type) * 31;
        String str = this.string;
        int i = 0;
        int hashCode2 = (((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + zzfjq.hashCode(this.zzyl)) * 31) + zzfjq.hashCode(this.zzym)) * 31) + zzfjq.hashCode(this.zzyn)) * 31;
        String str2 = this.zzyo;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.zzyp;
        int hashCode4 = str3 == null ? 0 : str3.hashCode();
        long j = this.zzyq;
        int i2 = (((hashCode3 + hashCode4) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        int i3 = 1231;
        int hashCode5 = (((((i2 + (this.zzyr ? 1231 : 1237)) * 31) + zzfjq.hashCode(this.zzys)) * 31) + zzfjq.hashCode(this.zzyt)) * 31;
        if (!this.zzyu) {
            i3 = 1237;
        }
        int i4 = (hashCode5 + i3) * 31;
        if (this.zzpnc != null && !this.zzpnc.isEmpty()) {
            i = this.zzpnc.hashCode();
        }
        return i4 + i;
    }

    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final void zza(zzfjk zzfjk) throws IOException {
        zzfjk.zzaa(1, this.type);
        String str = this.string;
        if (str != null && !str.equals("")) {
            zzfjk.zzn(2, this.string);
        }
        zzbs[] zzbsArr = this.zzyl;
        int i = 0;
        if (zzbsArr != null && zzbsArr.length > 0) {
            int i2 = 0;
            while (true) {
                zzbs[] zzbsArr2 = this.zzyl;
                if (i2 >= zzbsArr2.length) {
                    break;
                }
                zzbs zzbs = zzbsArr2[i2];
                if (zzbs != null) {
                    zzfjk.zza(3, zzbs);
                }
                i2++;
            }
        }
        zzbs[] zzbsArr3 = this.zzym;
        if (zzbsArr3 != null && zzbsArr3.length > 0) {
            int i3 = 0;
            while (true) {
                zzbs[] zzbsArr4 = this.zzym;
                if (i3 >= zzbsArr4.length) {
                    break;
                }
                zzbs zzbs2 = zzbsArr4[i3];
                if (zzbs2 != null) {
                    zzfjk.zza(4, zzbs2);
                }
                i3++;
            }
        }
        zzbs[] zzbsArr5 = this.zzyn;
        if (zzbsArr5 != null && zzbsArr5.length > 0) {
            int i4 = 0;
            while (true) {
                zzbs[] zzbsArr6 = this.zzyn;
                if (i4 >= zzbsArr6.length) {
                    break;
                }
                zzbs zzbs3 = zzbsArr6[i4];
                if (zzbs3 != null) {
                    zzfjk.zza(5, zzbs3);
                }
                i4++;
            }
        }
        String str2 = this.zzyo;
        if (str2 != null && !str2.equals("")) {
            zzfjk.zzn(6, this.zzyo);
        }
        String str3 = this.zzyp;
        if (str3 != null && !str3.equals("")) {
            zzfjk.zzn(7, this.zzyp);
        }
        long j = this.zzyq;
        if (j != 0) {
            zzfjk.zzf(8, j);
        }
        boolean z = this.zzyu;
        if (z) {
            zzfjk.zzl(9, z);
        }
        int[] iArr = this.zzyt;
        if (iArr != null && iArr.length > 0) {
            int i5 = 0;
            while (true) {
                int[] iArr2 = this.zzyt;
                if (i5 >= iArr2.length) {
                    break;
                }
                zzfjk.zzaa(10, iArr2[i5]);
                i5++;
            }
        }
        zzbs[] zzbsArr7 = this.zzys;
        if (zzbsArr7 != null && zzbsArr7.length > 0) {
            while (true) {
                zzbs[] zzbsArr8 = this.zzys;
                if (i >= zzbsArr8.length) {
                    break;
                }
                zzbs zzbs4 = zzbsArr8[i];
                if (zzbs4 != null) {
                    zzfjk.zza(11, zzbs4);
                }
                i++;
            }
        }
        boolean z2 = this.zzyr;
        if (z2) {
            zzfjk.zzl(12, z2);
        }
        super.zza(zzfjk);
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final int zzq() {
        int[] iArr;
        int zzq = super.zzq() + zzfjk.zzad(1, this.type);
        String str = this.string;
        if (str != null && !str.equals("")) {
            zzq += zzfjk.zzo(2, this.string);
        }
        zzbs[] zzbsArr = this.zzyl;
        int i = 0;
        if (zzbsArr != null && zzbsArr.length > 0) {
            int i2 = zzq;
            int i3 = 0;
            while (true) {
                zzbs[] zzbsArr2 = this.zzyl;
                if (i3 >= zzbsArr2.length) {
                    break;
                }
                zzbs zzbs = zzbsArr2[i3];
                if (zzbs != null) {
                    i2 += zzfjk.zzb(3, zzbs);
                }
                i3++;
            }
            zzq = i2;
        }
        zzbs[] zzbsArr3 = this.zzym;
        if (zzbsArr3 != null && zzbsArr3.length > 0) {
            int i4 = zzq;
            int i5 = 0;
            while (true) {
                zzbs[] zzbsArr4 = this.zzym;
                if (i5 >= zzbsArr4.length) {
                    break;
                }
                zzbs zzbs2 = zzbsArr4[i5];
                if (zzbs2 != null) {
                    i4 += zzfjk.zzb(4, zzbs2);
                }
                i5++;
            }
            zzq = i4;
        }
        zzbs[] zzbsArr5 = this.zzyn;
        if (zzbsArr5 != null && zzbsArr5.length > 0) {
            int i6 = zzq;
            int i7 = 0;
            while (true) {
                zzbs[] zzbsArr6 = this.zzyn;
                if (i7 >= zzbsArr6.length) {
                    break;
                }
                zzbs zzbs3 = zzbsArr6[i7];
                if (zzbs3 != null) {
                    i6 += zzfjk.zzb(5, zzbs3);
                }
                i7++;
            }
            zzq = i6;
        }
        String str2 = this.zzyo;
        if (str2 != null && !str2.equals("")) {
            zzq += zzfjk.zzo(6, this.zzyo);
        }
        String str3 = this.zzyp;
        if (str3 != null && !str3.equals("")) {
            zzq += zzfjk.zzo(7, this.zzyp);
        }
        long j = this.zzyq;
        if (j != 0) {
            zzq += zzfjk.zzc(8, j);
        }
        if (this.zzyu) {
            zzq += zzfjk.zzlg(9) + 1;
        }
        int[] iArr2 = this.zzyt;
        if (iArr2 != null && iArr2.length > 0) {
            int i8 = 0;
            int i9 = 0;
            while (true) {
                iArr = this.zzyt;
                if (i8 >= iArr.length) {
                    break;
                }
                i9 += zzfjk.zzlh(iArr[i8]);
                i8++;
            }
            zzq = zzq + i9 + (iArr.length * 1);
        }
        zzbs[] zzbsArr7 = this.zzys;
        if (zzbsArr7 != null && zzbsArr7.length > 0) {
            while (true) {
                zzbs[] zzbsArr8 = this.zzys;
                if (i >= zzbsArr8.length) {
                    break;
                }
                zzbs zzbs4 = zzbsArr8[i];
                if (zzbs4 != null) {
                    zzq += zzfjk.zzb(11, zzbs4);
                }
                i++;
            }
        }
        return this.zzyr ? zzq + zzfjk.zzlg(12) + 1 : zzq;
    }
}
