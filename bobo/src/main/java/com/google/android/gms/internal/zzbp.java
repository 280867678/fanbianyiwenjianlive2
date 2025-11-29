package com.google.android.gms.internal;

import java.io.IOException;

public final class zzbp extends zzfjm<zzbp> {
    private static volatile zzbp[] zzxk;
    public int[] zzxl = zzfjv.zzpnp;
    public int[] zzxm = zzfjv.zzpnp;
    public int[] zzxn = zzfjv.zzpnp;
    public int[] zzxo = zzfjv.zzpnp;
    public int[] zzxp = zzfjv.zzpnp;
    public int[] zzxq = zzfjv.zzpnp;
    public int[] zzxr = zzfjv.zzpnp;
    public int[] zzxs = zzfjv.zzpnp;
    public int[] zzxt = zzfjv.zzpnp;
    public int[] zzxu = zzfjv.zzpnp;

    public zzbp() {
        this.zzpnc = null;
        this.zzpfd = -1;
    }

    public static zzbp[] zzv() {
        if (zzxk == null) {
            synchronized (zzfjq.zzpnk) {
                if (zzxk == null) {
                    zzxk = new zzbp[0];
                }
            }
        }
        return zzxk;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzbp)) {
            return false;
        }
        zzbp zzbp = (zzbp) obj;
        if (zzfjq.equals(this.zzxl, zzbp.zzxl) && zzfjq.equals(this.zzxm, zzbp.zzxm) && zzfjq.equals(this.zzxn, zzbp.zzxn) && zzfjq.equals(this.zzxo, zzbp.zzxo) && zzfjq.equals(this.zzxp, zzbp.zzxp) && zzfjq.equals(this.zzxq, zzbp.zzxq) && zzfjq.equals(this.zzxr, zzbp.zzxr) && zzfjq.equals(this.zzxs, zzbp.zzxs) && zzfjq.equals(this.zzxt, zzbp.zzxt) && zzfjq.equals(this.zzxu, zzbp.zzxu)) {
            return (this.zzpnc == null || this.zzpnc.isEmpty()) ? zzbp.zzpnc == null || zzbp.zzpnc.isEmpty() : this.zzpnc.equals(zzbp.zzpnc);
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((((((((((((getClass().getName().hashCode() + 527) * 31) + zzfjq.hashCode(this.zzxl)) * 31) + zzfjq.hashCode(this.zzxm)) * 31) + zzfjq.hashCode(this.zzxn)) * 31) + zzfjq.hashCode(this.zzxo)) * 31) + zzfjq.hashCode(this.zzxp)) * 31) + zzfjq.hashCode(this.zzxq)) * 31) + zzfjq.hashCode(this.zzxr)) * 31) + zzfjq.hashCode(this.zzxs)) * 31) + zzfjq.hashCode(this.zzxt)) * 31) + zzfjq.hashCode(this.zzxu)) * 31) + ((this.zzpnc == null || this.zzpnc.isEmpty()) ? 0 : this.zzpnc.hashCode());
    }

    @Override // com.google.android.gms.internal.zzfjs
    public final /* synthetic */ zzfjs zza(zzfjj zzfjj) throws IOException {
        int i;
        while (true) {
            int zzcvt = zzfjj.zzcvt();
            switch (zzcvt) {
                case 0:
                    return this;
                case 8:
                    int zzb = zzfjv.zzb(zzfjj, 8);
                    int[] iArr = this.zzxl;
                    int length = iArr == null ? 0 : iArr.length;
                    int[] iArr2 = new int[(zzb + length)];
                    if (length != 0) {
                        System.arraycopy(this.zzxl, 0, iArr2, 0, length);
                    }
                    while (length < iArr2.length - 1) {
                        iArr2[length] = zzfjj.zzcwi();
                        zzfjj.zzcvt();
                        length++;
                    }
                    iArr2[length] = zzfjj.zzcwi();
                    this.zzxl = iArr2;
                    continue;
                case 10:
                    i = zzfjj.zzks(zzfjj.zzcwi());
                    int position = zzfjj.getPosition();
                    int i2 = 0;
                    while (zzfjj.zzcwk() > 0) {
                        zzfjj.zzcwi();
                        i2++;
                    }
                    zzfjj.zzmg(position);
                    int[] iArr3 = this.zzxl;
                    int length2 = iArr3 == null ? 0 : iArr3.length;
                    int[] iArr4 = new int[(i2 + length2)];
                    if (length2 != 0) {
                        System.arraycopy(this.zzxl, 0, iArr4, 0, length2);
                    }
                    while (length2 < iArr4.length) {
                        iArr4[length2] = zzfjj.zzcwi();
                        length2++;
                    }
                    this.zzxl = iArr4;
                    break;
                case 16:
                    int zzb2 = zzfjv.zzb(zzfjj, 16);
                    int[] iArr5 = this.zzxm;
                    int length3 = iArr5 == null ? 0 : iArr5.length;
                    int[] iArr6 = new int[(zzb2 + length3)];
                    if (length3 != 0) {
                        System.arraycopy(this.zzxm, 0, iArr6, 0, length3);
                    }
                    while (length3 < iArr6.length - 1) {
                        iArr6[length3] = zzfjj.zzcwi();
                        zzfjj.zzcvt();
                        length3++;
                    }
                    iArr6[length3] = zzfjj.zzcwi();
                    this.zzxm = iArr6;
                    continue;
                case 18:
                    i = zzfjj.zzks(zzfjj.zzcwi());
                    int position2 = zzfjj.getPosition();
                    int i3 = 0;
                    while (zzfjj.zzcwk() > 0) {
                        zzfjj.zzcwi();
                        i3++;
                    }
                    zzfjj.zzmg(position2);
                    int[] iArr7 = this.zzxm;
                    int length4 = iArr7 == null ? 0 : iArr7.length;
                    int[] iArr8 = new int[(i3 + length4)];
                    if (length4 != 0) {
                        System.arraycopy(this.zzxm, 0, iArr8, 0, length4);
                    }
                    while (length4 < iArr8.length) {
                        iArr8[length4] = zzfjj.zzcwi();
                        length4++;
                    }
                    this.zzxm = iArr8;
                    break;
                case 24:
                    int zzb3 = zzfjv.zzb(zzfjj, 24);
                    int[] iArr9 = this.zzxn;
                    int length5 = iArr9 == null ? 0 : iArr9.length;
                    int[] iArr10 = new int[(zzb3 + length5)];
                    if (length5 != 0) {
                        System.arraycopy(this.zzxn, 0, iArr10, 0, length5);
                    }
                    while (length5 < iArr10.length - 1) {
                        iArr10[length5] = zzfjj.zzcwi();
                        zzfjj.zzcvt();
                        length5++;
                    }
                    iArr10[length5] = zzfjj.zzcwi();
                    this.zzxn = iArr10;
                    continue;
                case 26:
                    i = zzfjj.zzks(zzfjj.zzcwi());
                    int position3 = zzfjj.getPosition();
                    int i4 = 0;
                    while (zzfjj.zzcwk() > 0) {
                        zzfjj.zzcwi();
                        i4++;
                    }
                    zzfjj.zzmg(position3);
                    int[] iArr11 = this.zzxn;
                    int length6 = iArr11 == null ? 0 : iArr11.length;
                    int[] iArr12 = new int[(i4 + length6)];
                    if (length6 != 0) {
                        System.arraycopy(this.zzxn, 0, iArr12, 0, length6);
                    }
                    while (length6 < iArr12.length) {
                        iArr12[length6] = zzfjj.zzcwi();
                        length6++;
                    }
                    this.zzxn = iArr12;
                    break;
                case 32:
                    int zzb4 = zzfjv.zzb(zzfjj, 32);
                    int[] iArr13 = this.zzxo;
                    int length7 = iArr13 == null ? 0 : iArr13.length;
                    int[] iArr14 = new int[(zzb4 + length7)];
                    if (length7 != 0) {
                        System.arraycopy(this.zzxo, 0, iArr14, 0, length7);
                    }
                    while (length7 < iArr14.length - 1) {
                        iArr14[length7] = zzfjj.zzcwi();
                        zzfjj.zzcvt();
                        length7++;
                    }
                    iArr14[length7] = zzfjj.zzcwi();
                    this.zzxo = iArr14;
                    continue;
                case 34:
                    i = zzfjj.zzks(zzfjj.zzcwi());
                    int position4 = zzfjj.getPosition();
                    int i5 = 0;
                    while (zzfjj.zzcwk() > 0) {
                        zzfjj.zzcwi();
                        i5++;
                    }
                    zzfjj.zzmg(position4);
                    int[] iArr15 = this.zzxo;
                    int length8 = iArr15 == null ? 0 : iArr15.length;
                    int[] iArr16 = new int[(i5 + length8)];
                    if (length8 != 0) {
                        System.arraycopy(this.zzxo, 0, iArr16, 0, length8);
                    }
                    while (length8 < iArr16.length) {
                        iArr16[length8] = zzfjj.zzcwi();
                        length8++;
                    }
                    this.zzxo = iArr16;
                    break;
                case 40:
                    int zzb5 = zzfjv.zzb(zzfjj, 40);
                    int[] iArr17 = this.zzxp;
                    int length9 = iArr17 == null ? 0 : iArr17.length;
                    int[] iArr18 = new int[(zzb5 + length9)];
                    if (length9 != 0) {
                        System.arraycopy(this.zzxp, 0, iArr18, 0, length9);
                    }
                    while (length9 < iArr18.length - 1) {
                        iArr18[length9] = zzfjj.zzcwi();
                        zzfjj.zzcvt();
                        length9++;
                    }
                    iArr18[length9] = zzfjj.zzcwi();
                    this.zzxp = iArr18;
                    continue;
                case 42:
                    i = zzfjj.zzks(zzfjj.zzcwi());
                    int position5 = zzfjj.getPosition();
                    int i6 = 0;
                    while (zzfjj.zzcwk() > 0) {
                        zzfjj.zzcwi();
                        i6++;
                    }
                    zzfjj.zzmg(position5);
                    int[] iArr19 = this.zzxp;
                    int length10 = iArr19 == null ? 0 : iArr19.length;
                    int[] iArr20 = new int[(i6 + length10)];
                    if (length10 != 0) {
                        System.arraycopy(this.zzxp, 0, iArr20, 0, length10);
                    }
                    while (length10 < iArr20.length) {
                        iArr20[length10] = zzfjj.zzcwi();
                        length10++;
                    }
                    this.zzxp = iArr20;
                    break;
                case 48:
                    int zzb6 = zzfjv.zzb(zzfjj, 48);
                    int[] iArr21 = this.zzxq;
                    int length11 = iArr21 == null ? 0 : iArr21.length;
                    int[] iArr22 = new int[(zzb6 + length11)];
                    if (length11 != 0) {
                        System.arraycopy(this.zzxq, 0, iArr22, 0, length11);
                    }
                    while (length11 < iArr22.length - 1) {
                        iArr22[length11] = zzfjj.zzcwi();
                        zzfjj.zzcvt();
                        length11++;
                    }
                    iArr22[length11] = zzfjj.zzcwi();
                    this.zzxq = iArr22;
                    continue;
                case 50:
                    i = zzfjj.zzks(zzfjj.zzcwi());
                    int position6 = zzfjj.getPosition();
                    int i7 = 0;
                    while (zzfjj.zzcwk() > 0) {
                        zzfjj.zzcwi();
                        i7++;
                    }
                    zzfjj.zzmg(position6);
                    int[] iArr23 = this.zzxq;
                    int length12 = iArr23 == null ? 0 : iArr23.length;
                    int[] iArr24 = new int[(i7 + length12)];
                    if (length12 != 0) {
                        System.arraycopy(this.zzxq, 0, iArr24, 0, length12);
                    }
                    while (length12 < iArr24.length) {
                        iArr24[length12] = zzfjj.zzcwi();
                        length12++;
                    }
                    this.zzxq = iArr24;
                    break;
                case 56:
                    int zzb7 = zzfjv.zzb(zzfjj, 56);
                    int[] iArr25 = this.zzxr;
                    int length13 = iArr25 == null ? 0 : iArr25.length;
                    int[] iArr26 = new int[(zzb7 + length13)];
                    if (length13 != 0) {
                        System.arraycopy(this.zzxr, 0, iArr26, 0, length13);
                    }
                    while (length13 < iArr26.length - 1) {
                        iArr26[length13] = zzfjj.zzcwi();
                        zzfjj.zzcvt();
                        length13++;
                    }
                    iArr26[length13] = zzfjj.zzcwi();
                    this.zzxr = iArr26;
                    continue;
                case 58:
                    i = zzfjj.zzks(zzfjj.zzcwi());
                    int position7 = zzfjj.getPosition();
                    int i8 = 0;
                    while (zzfjj.zzcwk() > 0) {
                        zzfjj.zzcwi();
                        i8++;
                    }
                    zzfjj.zzmg(position7);
                    int[] iArr27 = this.zzxr;
                    int length14 = iArr27 == null ? 0 : iArr27.length;
                    int[] iArr28 = new int[(i8 + length14)];
                    if (length14 != 0) {
                        System.arraycopy(this.zzxr, 0, iArr28, 0, length14);
                    }
                    while (length14 < iArr28.length) {
                        iArr28[length14] = zzfjj.zzcwi();
                        length14++;
                    }
                    this.zzxr = iArr28;
                    break;
                case 64:
                    int zzb8 = zzfjv.zzb(zzfjj, 64);
                    int[] iArr29 = this.zzxs;
                    int length15 = iArr29 == null ? 0 : iArr29.length;
                    int[] iArr30 = new int[(zzb8 + length15)];
                    if (length15 != 0) {
                        System.arraycopy(this.zzxs, 0, iArr30, 0, length15);
                    }
                    while (length15 < iArr30.length - 1) {
                        iArr30[length15] = zzfjj.zzcwi();
                        zzfjj.zzcvt();
                        length15++;
                    }
                    iArr30[length15] = zzfjj.zzcwi();
                    this.zzxs = iArr30;
                    continue;
                case 66:
                    i = zzfjj.zzks(zzfjj.zzcwi());
                    int position8 = zzfjj.getPosition();
                    int i9 = 0;
                    while (zzfjj.zzcwk() > 0) {
                        zzfjj.zzcwi();
                        i9++;
                    }
                    zzfjj.zzmg(position8);
                    int[] iArr31 = this.zzxs;
                    int length16 = iArr31 == null ? 0 : iArr31.length;
                    int[] iArr32 = new int[(i9 + length16)];
                    if (length16 != 0) {
                        System.arraycopy(this.zzxs, 0, iArr32, 0, length16);
                    }
                    while (length16 < iArr32.length) {
                        iArr32[length16] = zzfjj.zzcwi();
                        length16++;
                    }
                    this.zzxs = iArr32;
                    break;
                case 72:
                    int zzb9 = zzfjv.zzb(zzfjj, 72);
                    int[] iArr33 = this.zzxt;
                    int length17 = iArr33 == null ? 0 : iArr33.length;
                    int[] iArr34 = new int[(zzb9 + length17)];
                    if (length17 != 0) {
                        System.arraycopy(this.zzxt, 0, iArr34, 0, length17);
                    }
                    while (length17 < iArr34.length - 1) {
                        iArr34[length17] = zzfjj.zzcwi();
                        zzfjj.zzcvt();
                        length17++;
                    }
                    iArr34[length17] = zzfjj.zzcwi();
                    this.zzxt = iArr34;
                    continue;
                case 74:
                    i = zzfjj.zzks(zzfjj.zzcwi());
                    int position9 = zzfjj.getPosition();
                    int i10 = 0;
                    while (zzfjj.zzcwk() > 0) {
                        zzfjj.zzcwi();
                        i10++;
                    }
                    zzfjj.zzmg(position9);
                    int[] iArr35 = this.zzxt;
                    int length18 = iArr35 == null ? 0 : iArr35.length;
                    int[] iArr36 = new int[(i10 + length18)];
                    if (length18 != 0) {
                        System.arraycopy(this.zzxt, 0, iArr36, 0, length18);
                    }
                    while (length18 < iArr36.length) {
                        iArr36[length18] = zzfjj.zzcwi();
                        length18++;
                    }
                    this.zzxt = iArr36;
                    break;
                case 80:
                    int zzb10 = zzfjv.zzb(zzfjj, 80);
                    int[] iArr37 = this.zzxu;
                    int length19 = iArr37 == null ? 0 : iArr37.length;
                    int[] iArr38 = new int[(zzb10 + length19)];
                    if (length19 != 0) {
                        System.arraycopy(this.zzxu, 0, iArr38, 0, length19);
                    }
                    while (length19 < iArr38.length - 1) {
                        iArr38[length19] = zzfjj.zzcwi();
                        zzfjj.zzcvt();
                        length19++;
                    }
                    iArr38[length19] = zzfjj.zzcwi();
                    this.zzxu = iArr38;
                    continue;
                case 82:
                    i = zzfjj.zzks(zzfjj.zzcwi());
                    int position10 = zzfjj.getPosition();
                    int i11 = 0;
                    while (zzfjj.zzcwk() > 0) {
                        zzfjj.zzcwi();
                        i11++;
                    }
                    zzfjj.zzmg(position10);
                    int[] iArr39 = this.zzxu;
                    int length20 = iArr39 == null ? 0 : iArr39.length;
                    int[] iArr40 = new int[(i11 + length20)];
                    if (length20 != 0) {
                        System.arraycopy(this.zzxu, 0, iArr40, 0, length20);
                    }
                    while (length20 < iArr40.length) {
                        iArr40[length20] = zzfjj.zzcwi();
                        length20++;
                    }
                    this.zzxu = iArr40;
                    break;
                default:
                    if (!super.zza(zzfjj, zzcvt)) {
                        return this;
                    }
                    continue;
            }
            zzfjj.zzkt(i);
        }
    }

    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final void zza(zzfjk zzfjk) throws IOException {
        int[] iArr = this.zzxl;
        int i = 0;
        if (iArr != null && iArr.length > 0) {
            int i2 = 0;
            while (true) {
                int[] iArr2 = this.zzxl;
                if (i2 >= iArr2.length) {
                    break;
                }
                zzfjk.zzaa(1, iArr2[i2]);
                i2++;
            }
        }
        int[] iArr3 = this.zzxm;
        if (iArr3 != null && iArr3.length > 0) {
            int i3 = 0;
            while (true) {
                int[] iArr4 = this.zzxm;
                if (i3 >= iArr4.length) {
                    break;
                }
                zzfjk.zzaa(2, iArr4[i3]);
                i3++;
            }
        }
        int[] iArr5 = this.zzxn;
        if (iArr5 != null && iArr5.length > 0) {
            int i4 = 0;
            while (true) {
                int[] iArr6 = this.zzxn;
                if (i4 >= iArr6.length) {
                    break;
                }
                zzfjk.zzaa(3, iArr6[i4]);
                i4++;
            }
        }
        int[] iArr7 = this.zzxo;
        if (iArr7 != null && iArr7.length > 0) {
            int i5 = 0;
            while (true) {
                int[] iArr8 = this.zzxo;
                if (i5 >= iArr8.length) {
                    break;
                }
                zzfjk.zzaa(4, iArr8[i5]);
                i5++;
            }
        }
        int[] iArr9 = this.zzxp;
        if (iArr9 != null && iArr9.length > 0) {
            int i6 = 0;
            while (true) {
                int[] iArr10 = this.zzxp;
                if (i6 >= iArr10.length) {
                    break;
                }
                zzfjk.zzaa(5, iArr10[i6]);
                i6++;
            }
        }
        int[] iArr11 = this.zzxq;
        if (iArr11 != null && iArr11.length > 0) {
            int i7 = 0;
            while (true) {
                int[] iArr12 = this.zzxq;
                if (i7 >= iArr12.length) {
                    break;
                }
                zzfjk.zzaa(6, iArr12[i7]);
                i7++;
            }
        }
        int[] iArr13 = this.zzxr;
        if (iArr13 != null && iArr13.length > 0) {
            int i8 = 0;
            while (true) {
                int[] iArr14 = this.zzxr;
                if (i8 >= iArr14.length) {
                    break;
                }
                zzfjk.zzaa(7, iArr14[i8]);
                i8++;
            }
        }
        int[] iArr15 = this.zzxs;
        if (iArr15 != null && iArr15.length > 0) {
            int i9 = 0;
            while (true) {
                int[] iArr16 = this.zzxs;
                if (i9 >= iArr16.length) {
                    break;
                }
                zzfjk.zzaa(8, iArr16[i9]);
                i9++;
            }
        }
        int[] iArr17 = this.zzxt;
        if (iArr17 != null && iArr17.length > 0) {
            int i10 = 0;
            while (true) {
                int[] iArr18 = this.zzxt;
                if (i10 >= iArr18.length) {
                    break;
                }
                zzfjk.zzaa(9, iArr18[i10]);
                i10++;
            }
        }
        int[] iArr19 = this.zzxu;
        if (iArr19 != null && iArr19.length > 0) {
            while (true) {
                int[] iArr20 = this.zzxu;
                if (i >= iArr20.length) {
                    break;
                }
                zzfjk.zzaa(10, iArr20[i]);
                i++;
            }
        }
        super.zza(zzfjk);
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final int zzq() {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int[] iArr5;
        int[] iArr6;
        int[] iArr7;
        int[] iArr8;
        int[] iArr9;
        int zzq = super.zzq();
        int[] iArr10 = this.zzxl;
        int i = 0;
        if (iArr10 != null && iArr10.length > 0) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                iArr9 = this.zzxl;
                if (i2 >= iArr9.length) {
                    break;
                }
                i3 += zzfjk.zzlh(iArr9[i2]);
                i2++;
            }
            zzq = zzq + i3 + (iArr9.length * 1);
        }
        int[] iArr11 = this.zzxm;
        if (iArr11 != null && iArr11.length > 0) {
            int i4 = 0;
            int i5 = 0;
            while (true) {
                iArr8 = this.zzxm;
                if (i4 >= iArr8.length) {
                    break;
                }
                i5 += zzfjk.zzlh(iArr8[i4]);
                i4++;
            }
            zzq = zzq + i5 + (iArr8.length * 1);
        }
        int[] iArr12 = this.zzxn;
        if (iArr12 != null && iArr12.length > 0) {
            int i6 = 0;
            int i7 = 0;
            while (true) {
                iArr7 = this.zzxn;
                if (i6 >= iArr7.length) {
                    break;
                }
                i7 += zzfjk.zzlh(iArr7[i6]);
                i6++;
            }
            zzq = zzq + i7 + (iArr7.length * 1);
        }
        int[] iArr13 = this.zzxo;
        if (iArr13 != null && iArr13.length > 0) {
            int i8 = 0;
            int i9 = 0;
            while (true) {
                iArr6 = this.zzxo;
                if (i8 >= iArr6.length) {
                    break;
                }
                i9 += zzfjk.zzlh(iArr6[i8]);
                i8++;
            }
            zzq = zzq + i9 + (iArr6.length * 1);
        }
        int[] iArr14 = this.zzxp;
        if (iArr14 != null && iArr14.length > 0) {
            int i10 = 0;
            int i11 = 0;
            while (true) {
                iArr5 = this.zzxp;
                if (i10 >= iArr5.length) {
                    break;
                }
                i11 += zzfjk.zzlh(iArr5[i10]);
                i10++;
            }
            zzq = zzq + i11 + (iArr5.length * 1);
        }
        int[] iArr15 = this.zzxq;
        if (iArr15 != null && iArr15.length > 0) {
            int i12 = 0;
            int i13 = 0;
            while (true) {
                iArr4 = this.zzxq;
                if (i12 >= iArr4.length) {
                    break;
                }
                i13 += zzfjk.zzlh(iArr4[i12]);
                i12++;
            }
            zzq = zzq + i13 + (iArr4.length * 1);
        }
        int[] iArr16 = this.zzxr;
        if (iArr16 != null && iArr16.length > 0) {
            int i14 = 0;
            int i15 = 0;
            while (true) {
                iArr3 = this.zzxr;
                if (i14 >= iArr3.length) {
                    break;
                }
                i15 += zzfjk.zzlh(iArr3[i14]);
                i14++;
            }
            zzq = zzq + i15 + (iArr3.length * 1);
        }
        int[] iArr17 = this.zzxs;
        if (iArr17 != null && iArr17.length > 0) {
            int i16 = 0;
            int i17 = 0;
            while (true) {
                iArr2 = this.zzxs;
                if (i16 >= iArr2.length) {
                    break;
                }
                i17 += zzfjk.zzlh(iArr2[i16]);
                i16++;
            }
            zzq = zzq + i17 + (iArr2.length * 1);
        }
        int[] iArr18 = this.zzxt;
        if (iArr18 != null && iArr18.length > 0) {
            int i18 = 0;
            int i19 = 0;
            while (true) {
                iArr = this.zzxt;
                if (i18 >= iArr.length) {
                    break;
                }
                i19 += zzfjk.zzlh(iArr[i18]);
                i18++;
            }
            zzq = zzq + i19 + (iArr.length * 1);
        }
        int[] iArr19 = this.zzxu;
        if (iArr19 == null || iArr19.length <= 0) {
            return zzq;
        }
        int i20 = 0;
        while (true) {
            int[] iArr20 = this.zzxu;
            if (i >= iArr20.length) {
                return zzq + i20 + (iArr20.length * 1);
            }
            i20 += zzfjk.zzlh(iArr20[i]);
            i++;
        }
    }
}
