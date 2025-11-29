package com.google.android.gms.internal;

import java.io.IOException;

public final class zzbi {

    public static final class zza extends zzfjm<zza> {
        public static final zzfjn<zzbs, zza> zzxv = zzfjn.zza(11, zza.class, 810);
        private static final zza[] zzxw = new zza[0];
        public int[] zzxx = zzfjv.zzpnp;
        public int[] zzxy = zzfjv.zzpnp;
        public int[] zzxz = zzfjv.zzpnp;
        private int zzya = 0;
        public int[] zzyb = zzfjv.zzpnp;
        public int zzyc = 0;
        private int zzyd = 0;

        public zza() {
            this.zzpnc = null;
            this.zzpfd = -1;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof zza)) {
                return false;
            }
            zza zza = (zza) obj;
            if (zzfjq.equals(this.zzxx, zza.zzxx) && zzfjq.equals(this.zzxy, zza.zzxy) && zzfjq.equals(this.zzxz, zza.zzxz) && this.zzya == zza.zzya && zzfjq.equals(this.zzyb, zza.zzyb) && this.zzyc == zza.zzyc && this.zzyd == zza.zzyd) {
                return (this.zzpnc == null || this.zzpnc.isEmpty()) ? zza.zzpnc == null || zza.zzpnc.isEmpty() : this.zzpnc.equals(zza.zzpnc);
            }
            return false;
        }

        public final int hashCode() {
            return ((((((((((((((((getClass().getName().hashCode() + 527) * 31) + zzfjq.hashCode(this.zzxx)) * 31) + zzfjq.hashCode(this.zzxy)) * 31) + zzfjq.hashCode(this.zzxz)) * 31) + this.zzya) * 31) + zzfjq.hashCode(this.zzyb)) * 31) + this.zzyc) * 31) + this.zzyd) * 31) + ((this.zzpnc == null || this.zzpnc.isEmpty()) ? 0 : this.zzpnc.hashCode());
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
                        int[] iArr = this.zzxx;
                        int length = iArr == null ? 0 : iArr.length;
                        int[] iArr2 = new int[(zzb + length)];
                        if (length != 0) {
                            System.arraycopy(this.zzxx, 0, iArr2, 0, length);
                        }
                        while (length < iArr2.length - 1) {
                            iArr2[length] = zzfjj.zzcwi();
                            zzfjj.zzcvt();
                            length++;
                        }
                        iArr2[length] = zzfjj.zzcwi();
                        this.zzxx = iArr2;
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
                        int[] iArr3 = this.zzxx;
                        int length2 = iArr3 == null ? 0 : iArr3.length;
                        int[] iArr4 = new int[(i2 + length2)];
                        if (length2 != 0) {
                            System.arraycopy(this.zzxx, 0, iArr4, 0, length2);
                        }
                        while (length2 < iArr4.length) {
                            iArr4[length2] = zzfjj.zzcwi();
                            length2++;
                        }
                        this.zzxx = iArr4;
                        break;
                    case 16:
                        int zzb2 = zzfjv.zzb(zzfjj, 16);
                        int[] iArr5 = this.zzxy;
                        int length3 = iArr5 == null ? 0 : iArr5.length;
                        int[] iArr6 = new int[(zzb2 + length3)];
                        if (length3 != 0) {
                            System.arraycopy(this.zzxy, 0, iArr6, 0, length3);
                        }
                        while (length3 < iArr6.length - 1) {
                            iArr6[length3] = zzfjj.zzcwi();
                            zzfjj.zzcvt();
                            length3++;
                        }
                        iArr6[length3] = zzfjj.zzcwi();
                        this.zzxy = iArr6;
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
                        int[] iArr7 = this.zzxy;
                        int length4 = iArr7 == null ? 0 : iArr7.length;
                        int[] iArr8 = new int[(i3 + length4)];
                        if (length4 != 0) {
                            System.arraycopy(this.zzxy, 0, iArr8, 0, length4);
                        }
                        while (length4 < iArr8.length) {
                            iArr8[length4] = zzfjj.zzcwi();
                            length4++;
                        }
                        this.zzxy = iArr8;
                        break;
                    case 24:
                        int zzb3 = zzfjv.zzb(zzfjj, 24);
                        int[] iArr9 = this.zzxz;
                        int length5 = iArr9 == null ? 0 : iArr9.length;
                        int[] iArr10 = new int[(zzb3 + length5)];
                        if (length5 != 0) {
                            System.arraycopy(this.zzxz, 0, iArr10, 0, length5);
                        }
                        while (length5 < iArr10.length - 1) {
                            iArr10[length5] = zzfjj.zzcwi();
                            zzfjj.zzcvt();
                            length5++;
                        }
                        iArr10[length5] = zzfjj.zzcwi();
                        this.zzxz = iArr10;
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
                        int[] iArr11 = this.zzxz;
                        int length6 = iArr11 == null ? 0 : iArr11.length;
                        int[] iArr12 = new int[(i4 + length6)];
                        if (length6 != 0) {
                            System.arraycopy(this.zzxz, 0, iArr12, 0, length6);
                        }
                        while (length6 < iArr12.length) {
                            iArr12[length6] = zzfjj.zzcwi();
                            length6++;
                        }
                        this.zzxz = iArr12;
                        break;
                    case 32:
                        this.zzya = zzfjj.zzcwi();
                        continue;
                    case 40:
                        int zzb4 = zzfjv.zzb(zzfjj, 40);
                        int[] iArr13 = this.zzyb;
                        int length7 = iArr13 == null ? 0 : iArr13.length;
                        int[] iArr14 = new int[(zzb4 + length7)];
                        if (length7 != 0) {
                            System.arraycopy(this.zzyb, 0, iArr14, 0, length7);
                        }
                        while (length7 < iArr14.length - 1) {
                            iArr14[length7] = zzfjj.zzcwi();
                            zzfjj.zzcvt();
                            length7++;
                        }
                        iArr14[length7] = zzfjj.zzcwi();
                        this.zzyb = iArr14;
                        continue;
                    case 42:
                        i = zzfjj.zzks(zzfjj.zzcwi());
                        int position4 = zzfjj.getPosition();
                        int i5 = 0;
                        while (zzfjj.zzcwk() > 0) {
                            zzfjj.zzcwi();
                            i5++;
                        }
                        zzfjj.zzmg(position4);
                        int[] iArr15 = this.zzyb;
                        int length8 = iArr15 == null ? 0 : iArr15.length;
                        int[] iArr16 = new int[(i5 + length8)];
                        if (length8 != 0) {
                            System.arraycopy(this.zzyb, 0, iArr16, 0, length8);
                        }
                        while (length8 < iArr16.length) {
                            iArr16[length8] = zzfjj.zzcwi();
                            length8++;
                        }
                        this.zzyb = iArr16;
                        break;
                    case 48:
                        this.zzyc = zzfjj.zzcwi();
                        continue;
                    case 56:
                        this.zzyd = zzfjj.zzcwi();
                        continue;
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
            int[] iArr = this.zzxx;
            int i = 0;
            if (iArr != null && iArr.length > 0) {
                int i2 = 0;
                while (true) {
                    int[] iArr2 = this.zzxx;
                    if (i2 >= iArr2.length) {
                        break;
                    }
                    zzfjk.zzaa(1, iArr2[i2]);
                    i2++;
                }
            }
            int[] iArr3 = this.zzxy;
            if (iArr3 != null && iArr3.length > 0) {
                int i3 = 0;
                while (true) {
                    int[] iArr4 = this.zzxy;
                    if (i3 >= iArr4.length) {
                        break;
                    }
                    zzfjk.zzaa(2, iArr4[i3]);
                    i3++;
                }
            }
            int[] iArr5 = this.zzxz;
            if (iArr5 != null && iArr5.length > 0) {
                int i4 = 0;
                while (true) {
                    int[] iArr6 = this.zzxz;
                    if (i4 >= iArr6.length) {
                        break;
                    }
                    zzfjk.zzaa(3, iArr6[i4]);
                    i4++;
                }
            }
            int i5 = this.zzya;
            if (i5 != 0) {
                zzfjk.zzaa(4, i5);
            }
            int[] iArr7 = this.zzyb;
            if (iArr7 != null && iArr7.length > 0) {
                while (true) {
                    int[] iArr8 = this.zzyb;
                    if (i >= iArr8.length) {
                        break;
                    }
                    zzfjk.zzaa(5, iArr8[i]);
                    i++;
                }
            }
            int i6 = this.zzyc;
            if (i6 != 0) {
                zzfjk.zzaa(6, i6);
            }
            int i7 = this.zzyd;
            if (i7 != 0) {
                zzfjk.zzaa(7, i7);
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
            int zzq = super.zzq();
            int[] iArr5 = this.zzxx;
            int i = 0;
            if (iArr5 != null && iArr5.length > 0) {
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    iArr4 = this.zzxx;
                    if (i2 >= iArr4.length) {
                        break;
                    }
                    i3 += zzfjk.zzlh(iArr4[i2]);
                    i2++;
                }
                zzq = zzq + i3 + (iArr4.length * 1);
            }
            int[] iArr6 = this.zzxy;
            if (iArr6 != null && iArr6.length > 0) {
                int i4 = 0;
                int i5 = 0;
                while (true) {
                    iArr3 = this.zzxy;
                    if (i4 >= iArr3.length) {
                        break;
                    }
                    i5 += zzfjk.zzlh(iArr3[i4]);
                    i4++;
                }
                zzq = zzq + i5 + (iArr3.length * 1);
            }
            int[] iArr7 = this.zzxz;
            if (iArr7 != null && iArr7.length > 0) {
                int i6 = 0;
                int i7 = 0;
                while (true) {
                    iArr2 = this.zzxz;
                    if (i6 >= iArr2.length) {
                        break;
                    }
                    i7 += zzfjk.zzlh(iArr2[i6]);
                    i6++;
                }
                zzq = zzq + i7 + (iArr2.length * 1);
            }
            int i8 = this.zzya;
            if (i8 != 0) {
                zzq += zzfjk.zzad(4, i8);
            }
            int[] iArr8 = this.zzyb;
            if (iArr8 != null && iArr8.length > 0) {
                int i9 = 0;
                while (true) {
                    iArr = this.zzyb;
                    if (i >= iArr.length) {
                        break;
                    }
                    i9 += zzfjk.zzlh(iArr[i]);
                    i++;
                }
                zzq = zzq + i9 + (iArr.length * 1);
            }
            int i10 = this.zzyc;
            if (i10 != 0) {
                zzq += zzfjk.zzad(6, i10);
            }
            int i11 = this.zzyd;
            return i11 != 0 ? zzq + zzfjk.zzad(7, i11) : zzq;
        }
    }
}
