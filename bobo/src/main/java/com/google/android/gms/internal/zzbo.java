package com.google.android.gms.internal;

import java.io.IOException;
import org.objectweb.asm.Opcodes;

public final class zzbo extends zzfjm<zzbo> {
    public String version = "";
    private String[] zzwu = zzfjv.EMPTY_STRING_ARRAY;
    public String[] zzwv = zzfjv.EMPTY_STRING_ARRAY;
    public zzbs[] zzww = zzbs.zzx();
    public zzbn[] zzwx = zzbn.zzu();
    public zzbk[] zzwy = zzbk.zzs();
    public zzbk[] zzwz = zzbk.zzs();
    public zzbk[] zzxa = zzbk.zzs();
    public zzbp[] zzxb = zzbp.zzv();
    private String zzxc = "";
    private String zzxd = "";
    private String zzxe = "0";
    private zzbj zzxf = null;
    private float zzxg = 0.0f;
    private boolean zzxh = false;
    private String[] zzxi = zzfjv.EMPTY_STRING_ARRAY;
    public int zzxj = 0;

    public zzbo() {
        this.zzpnc = null;
        this.zzpfd = -1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzbo)) {
            return false;
        }
        zzbo zzbo = (zzbo) obj;
        if (!zzfjq.equals(this.zzwu, zzbo.zzwu) || !zzfjq.equals(this.zzwv, zzbo.zzwv) || !zzfjq.equals(this.zzww, zzbo.zzww) || !zzfjq.equals(this.zzwx, zzbo.zzwx) || !zzfjq.equals(this.zzwy, zzbo.zzwy) || !zzfjq.equals(this.zzwz, zzbo.zzwz) || !zzfjq.equals(this.zzxa, zzbo.zzxa) || !zzfjq.equals(this.zzxb, zzbo.zzxb)) {
            return false;
        }
        String str = this.zzxc;
        if (str == null) {
            if (zzbo.zzxc != null) {
                return false;
            }
        } else if (!str.equals(zzbo.zzxc)) {
            return false;
        }
        String str2 = this.zzxd;
        if (str2 == null) {
            if (zzbo.zzxd != null) {
                return false;
            }
        } else if (!str2.equals(zzbo.zzxd)) {
            return false;
        }
        String str3 = this.zzxe;
        if (str3 == null) {
            if (zzbo.zzxe != null) {
                return false;
            }
        } else if (!str3.equals(zzbo.zzxe)) {
            return false;
        }
        String str4 = this.version;
        if (str4 == null) {
            if (zzbo.version != null) {
                return false;
            }
        } else if (!str4.equals(zzbo.version)) {
            return false;
        }
        zzbj zzbj = this.zzxf;
        if (zzbj == null) {
            if (zzbo.zzxf != null) {
                return false;
            }
        } else if (!zzbj.equals(zzbo.zzxf)) {
            return false;
        }
        if (Float.floatToIntBits(this.zzxg) == Float.floatToIntBits(zzbo.zzxg) && this.zzxh == zzbo.zzxh && zzfjq.equals(this.zzxi, zzbo.zzxi) && this.zzxj == zzbo.zzxj) {
            return (this.zzpnc == null || this.zzpnc.isEmpty()) ? zzbo.zzpnc == null || zzbo.zzpnc.isEmpty() : this.zzpnc.equals(zzbo.zzpnc);
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (((((((((((((((((getClass().getName().hashCode() + 527) * 31) + zzfjq.hashCode(this.zzwu)) * 31) + zzfjq.hashCode(this.zzwv)) * 31) + zzfjq.hashCode(this.zzww)) * 31) + zzfjq.hashCode(this.zzwx)) * 31) + zzfjq.hashCode(this.zzwy)) * 31) + zzfjq.hashCode(this.zzwz)) * 31) + zzfjq.hashCode(this.zzxa)) * 31) + zzfjq.hashCode(this.zzxb)) * 31;
        String str = this.zzxc;
        int i = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.zzxd;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.zzxe;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.version;
        int hashCode5 = hashCode4 + (str4 == null ? 0 : str4.hashCode());
        zzbj zzbj = this.zzxf;
        int hashCode6 = ((((((((((hashCode5 * 31) + (zzbj == null ? 0 : zzbj.hashCode())) * 31) + Float.floatToIntBits(this.zzxg)) * 31) + (this.zzxh ? 1231 : 1237)) * 31) + zzfjq.hashCode(this.zzxi)) * 31) + this.zzxj) * 31;
        if (this.zzpnc != null && !this.zzpnc.isEmpty()) {
            i = this.zzpnc.hashCode();
        }
        return hashCode6 + i;
    }

    @Override // com.google.android.gms.internal.zzfjs
    public final /* synthetic */ zzfjs zza(zzfjj zzfjj) throws IOException {
        while (true) {
            int zzcvt = zzfjj.zzcvt();
            switch (zzcvt) {
                case 0:
                    return this;
                case 10:
                    int zzb = zzfjv.zzb(zzfjj, 10);
                    String[] strArr = this.zzwv;
                    int length = strArr == null ? 0 : strArr.length;
                    String[] strArr2 = new String[(zzb + length)];
                    if (length != 0) {
                        System.arraycopy(this.zzwv, 0, strArr2, 0, length);
                    }
                    while (length < strArr2.length - 1) {
                        strArr2[length] = zzfjj.readString();
                        zzfjj.zzcvt();
                        length++;
                    }
                    strArr2[length] = zzfjj.readString();
                    this.zzwv = strArr2;
                    break;
                case 18:
                    int zzb2 = zzfjv.zzb(zzfjj, 18);
                    zzbs[] zzbsArr = this.zzww;
                    int length2 = zzbsArr == null ? 0 : zzbsArr.length;
                    zzbs[] zzbsArr2 = new zzbs[(zzb2 + length2)];
                    if (length2 != 0) {
                        System.arraycopy(this.zzww, 0, zzbsArr2, 0, length2);
                    }
                    while (length2 < zzbsArr2.length - 1) {
                        zzbsArr2[length2] = new zzbs();
                        zzfjj.zza(zzbsArr2[length2]);
                        zzfjj.zzcvt();
                        length2++;
                    }
                    zzbsArr2[length2] = new zzbs();
                    zzfjj.zza(zzbsArr2[length2]);
                    this.zzww = zzbsArr2;
                    break;
                case 26:
                    int zzb3 = zzfjv.zzb(zzfjj, 26);
                    zzbn[] zzbnArr = this.zzwx;
                    int length3 = zzbnArr == null ? 0 : zzbnArr.length;
                    zzbn[] zzbnArr2 = new zzbn[(zzb3 + length3)];
                    if (length3 != 0) {
                        System.arraycopy(this.zzwx, 0, zzbnArr2, 0, length3);
                    }
                    while (length3 < zzbnArr2.length - 1) {
                        zzbnArr2[length3] = new zzbn();
                        zzfjj.zza(zzbnArr2[length3]);
                        zzfjj.zzcvt();
                        length3++;
                    }
                    zzbnArr2[length3] = new zzbn();
                    zzfjj.zza(zzbnArr2[length3]);
                    this.zzwx = zzbnArr2;
                    break;
                case 34:
                    int zzb4 = zzfjv.zzb(zzfjj, 34);
                    zzbk[] zzbkArr = this.zzwy;
                    int length4 = zzbkArr == null ? 0 : zzbkArr.length;
                    zzbk[] zzbkArr2 = new zzbk[(zzb4 + length4)];
                    if (length4 != 0) {
                        System.arraycopy(this.zzwy, 0, zzbkArr2, 0, length4);
                    }
                    while (length4 < zzbkArr2.length - 1) {
                        zzbkArr2[length4] = new zzbk();
                        zzfjj.zza(zzbkArr2[length4]);
                        zzfjj.zzcvt();
                        length4++;
                    }
                    zzbkArr2[length4] = new zzbk();
                    zzfjj.zza(zzbkArr2[length4]);
                    this.zzwy = zzbkArr2;
                    break;
                case 42:
                    int zzb5 = zzfjv.zzb(zzfjj, 42);
                    zzbk[] zzbkArr3 = this.zzwz;
                    int length5 = zzbkArr3 == null ? 0 : zzbkArr3.length;
                    zzbk[] zzbkArr4 = new zzbk[(zzb5 + length5)];
                    if (length5 != 0) {
                        System.arraycopy(this.zzwz, 0, zzbkArr4, 0, length5);
                    }
                    while (length5 < zzbkArr4.length - 1) {
                        zzbkArr4[length5] = new zzbk();
                        zzfjj.zza(zzbkArr4[length5]);
                        zzfjj.zzcvt();
                        length5++;
                    }
                    zzbkArr4[length5] = new zzbk();
                    zzfjj.zza(zzbkArr4[length5]);
                    this.zzwz = zzbkArr4;
                    break;
                case 50:
                    int zzb6 = zzfjv.zzb(zzfjj, 50);
                    zzbk[] zzbkArr5 = this.zzxa;
                    int length6 = zzbkArr5 == null ? 0 : zzbkArr5.length;
                    zzbk[] zzbkArr6 = new zzbk[(zzb6 + length6)];
                    if (length6 != 0) {
                        System.arraycopy(this.zzxa, 0, zzbkArr6, 0, length6);
                    }
                    while (length6 < zzbkArr6.length - 1) {
                        zzbkArr6[length6] = new zzbk();
                        zzfjj.zza(zzbkArr6[length6]);
                        zzfjj.zzcvt();
                        length6++;
                    }
                    zzbkArr6[length6] = new zzbk();
                    zzfjj.zza(zzbkArr6[length6]);
                    this.zzxa = zzbkArr6;
                    break;
                case 58:
                    int zzb7 = zzfjv.zzb(zzfjj, 58);
                    zzbp[] zzbpArr = this.zzxb;
                    int length7 = zzbpArr == null ? 0 : zzbpArr.length;
                    zzbp[] zzbpArr2 = new zzbp[(zzb7 + length7)];
                    if (length7 != 0) {
                        System.arraycopy(this.zzxb, 0, zzbpArr2, 0, length7);
                    }
                    while (length7 < zzbpArr2.length - 1) {
                        zzbpArr2[length7] = new zzbp();
                        zzfjj.zza(zzbpArr2[length7]);
                        zzfjj.zzcvt();
                        length7++;
                    }
                    zzbpArr2[length7] = new zzbp();
                    zzfjj.zza(zzbpArr2[length7]);
                    this.zzxb = zzbpArr2;
                    break;
                case 74:
                    this.zzxc = zzfjj.readString();
                    break;
                case 82:
                    this.zzxd = zzfjj.readString();
                    break;
                case 98:
                    this.zzxe = zzfjj.readString();
                    break;
                case 106:
                    this.version = zzfjj.readString();
                    break;
                case 114:
                    if (this.zzxf == null) {
                        this.zzxf = new zzbj();
                    }
                    zzfjj.zza(this.zzxf);
                    break;
                case 125:
                    this.zzxg = Float.intBitsToFloat(zzfjj.zzcwo());
                    break;
                case 130:
                    int zzb8 = zzfjv.zzb(zzfjj, 130);
                    String[] strArr3 = this.zzxi;
                    int length8 = strArr3 == null ? 0 : strArr3.length;
                    String[] strArr4 = new String[(zzb8 + length8)];
                    if (length8 != 0) {
                        System.arraycopy(this.zzxi, 0, strArr4, 0, length8);
                    }
                    while (length8 < strArr4.length - 1) {
                        strArr4[length8] = zzfjj.readString();
                        zzfjj.zzcvt();
                        length8++;
                    }
                    strArr4[length8] = zzfjj.readString();
                    this.zzxi = strArr4;
                    break;
                case Opcodes.L2I /*{ENCODED_INT: 136}*/:
                    this.zzxj = zzfjj.zzcwi();
                    break;
                case 144:
                    this.zzxh = zzfjj.zzcvz();
                    break;
                case 154:
                    int zzb9 = zzfjv.zzb(zzfjj, 154);
                    String[] strArr5 = this.zzwu;
                    int length9 = strArr5 == null ? 0 : strArr5.length;
                    String[] strArr6 = new String[(zzb9 + length9)];
                    if (length9 != 0) {
                        System.arraycopy(this.zzwu, 0, strArr6, 0, length9);
                    }
                    while (length9 < strArr6.length - 1) {
                        strArr6[length9] = zzfjj.readString();
                        zzfjj.zzcvt();
                        length9++;
                    }
                    strArr6[length9] = zzfjj.readString();
                    this.zzwu = strArr6;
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

    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final void zza(zzfjk zzfjk) throws IOException {
        String[] strArr = this.zzwv;
        int i = 0;
        if (strArr != null && strArr.length > 0) {
            int i2 = 0;
            while (true) {
                String[] strArr2 = this.zzwv;
                if (i2 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i2];
                if (str != null) {
                    zzfjk.zzn(1, str);
                }
                i2++;
            }
        }
        zzbs[] zzbsArr = this.zzww;
        if (zzbsArr != null && zzbsArr.length > 0) {
            int i3 = 0;
            while (true) {
                zzbs[] zzbsArr2 = this.zzww;
                if (i3 >= zzbsArr2.length) {
                    break;
                }
                zzbs zzbs = zzbsArr2[i3];
                if (zzbs != null) {
                    zzfjk.zza(2, zzbs);
                }
                i3++;
            }
        }
        zzbn[] zzbnArr = this.zzwx;
        if (zzbnArr != null && zzbnArr.length > 0) {
            int i4 = 0;
            while (true) {
                zzbn[] zzbnArr2 = this.zzwx;
                if (i4 >= zzbnArr2.length) {
                    break;
                }
                zzbn zzbn = zzbnArr2[i4];
                if (zzbn != null) {
                    zzfjk.zza(3, zzbn);
                }
                i4++;
            }
        }
        zzbk[] zzbkArr = this.zzwy;
        if (zzbkArr != null && zzbkArr.length > 0) {
            int i5 = 0;
            while (true) {
                zzbk[] zzbkArr2 = this.zzwy;
                if (i5 >= zzbkArr2.length) {
                    break;
                }
                zzbk zzbk = zzbkArr2[i5];
                if (zzbk != null) {
                    zzfjk.zza(4, zzbk);
                }
                i5++;
            }
        }
        zzbk[] zzbkArr3 = this.zzwz;
        if (zzbkArr3 != null && zzbkArr3.length > 0) {
            int i6 = 0;
            while (true) {
                zzbk[] zzbkArr4 = this.zzwz;
                if (i6 >= zzbkArr4.length) {
                    break;
                }
                zzbk zzbk2 = zzbkArr4[i6];
                if (zzbk2 != null) {
                    zzfjk.zza(5, zzbk2);
                }
                i6++;
            }
        }
        zzbk[] zzbkArr5 = this.zzxa;
        if (zzbkArr5 != null && zzbkArr5.length > 0) {
            int i7 = 0;
            while (true) {
                zzbk[] zzbkArr6 = this.zzxa;
                if (i7 >= zzbkArr6.length) {
                    break;
                }
                zzbk zzbk3 = zzbkArr6[i7];
                if (zzbk3 != null) {
                    zzfjk.zza(6, zzbk3);
                }
                i7++;
            }
        }
        zzbp[] zzbpArr = this.zzxb;
        if (zzbpArr != null && zzbpArr.length > 0) {
            int i8 = 0;
            while (true) {
                zzbp[] zzbpArr2 = this.zzxb;
                if (i8 >= zzbpArr2.length) {
                    break;
                }
                zzbp zzbp = zzbpArr2[i8];
                if (zzbp != null) {
                    zzfjk.zza(7, zzbp);
                }
                i8++;
            }
        }
        String str2 = this.zzxc;
        if (str2 != null && !str2.equals("")) {
            zzfjk.zzn(9, this.zzxc);
        }
        String str3 = this.zzxd;
        if (str3 != null && !str3.equals("")) {
            zzfjk.zzn(10, this.zzxd);
        }
        String str4 = this.zzxe;
        if (str4 != null && !str4.equals("0")) {
            zzfjk.zzn(12, this.zzxe);
        }
        String str5 = this.version;
        if (str5 != null && !str5.equals("")) {
            zzfjk.zzn(13, this.version);
        }
        zzbj zzbj = this.zzxf;
        if (zzbj != null) {
            zzfjk.zza(14, zzbj);
        }
        if (Float.floatToIntBits(this.zzxg) != Float.floatToIntBits(0.0f)) {
            zzfjk.zzc(15, this.zzxg);
        }
        String[] strArr3 = this.zzxi;
        if (strArr3 != null && strArr3.length > 0) {
            int i9 = 0;
            while (true) {
                String[] strArr4 = this.zzxi;
                if (i9 >= strArr4.length) {
                    break;
                }
                String str6 = strArr4[i9];
                if (str6 != null) {
                    zzfjk.zzn(16, str6);
                }
                i9++;
            }
        }
        int i10 = this.zzxj;
        if (i10 != 0) {
            zzfjk.zzaa(17, i10);
        }
        boolean z = this.zzxh;
        if (z) {
            zzfjk.zzl(18, z);
        }
        String[] strArr5 = this.zzwu;
        if (strArr5 != null && strArr5.length > 0) {
            while (true) {
                String[] strArr6 = this.zzwu;
                if (i >= strArr6.length) {
                    break;
                }
                String str7 = strArr6[i];
                if (str7 != null) {
                    zzfjk.zzn(19, str7);
                }
                i++;
            }
        }
        super.zza(zzfjk);
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final int zzq() {
        int zzq = super.zzq();
        String[] strArr = this.zzwv;
        int i = 0;
        if (strArr != null && strArr.length > 0) {
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                String[] strArr2 = this.zzwv;
                if (i2 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i2];
                if (str != null) {
                    i4++;
                    i3 += zzfjk.zztt(str);
                }
                i2++;
            }
            zzq = zzq + i3 + (i4 * 1);
        }
        zzbs[] zzbsArr = this.zzww;
        if (zzbsArr != null && zzbsArr.length > 0) {
            int i5 = zzq;
            int i6 = 0;
            while (true) {
                zzbs[] zzbsArr2 = this.zzww;
                if (i6 >= zzbsArr2.length) {
                    break;
                }
                zzbs zzbs = zzbsArr2[i6];
                if (zzbs != null) {
                    i5 += zzfjk.zzb(2, zzbs);
                }
                i6++;
            }
            zzq = i5;
        }
        zzbn[] zzbnArr = this.zzwx;
        if (zzbnArr != null && zzbnArr.length > 0) {
            int i7 = zzq;
            int i8 = 0;
            while (true) {
                zzbn[] zzbnArr2 = this.zzwx;
                if (i8 >= zzbnArr2.length) {
                    break;
                }
                zzbn zzbn = zzbnArr2[i8];
                if (zzbn != null) {
                    i7 += zzfjk.zzb(3, zzbn);
                }
                i8++;
            }
            zzq = i7;
        }
        zzbk[] zzbkArr = this.zzwy;
        if (zzbkArr != null && zzbkArr.length > 0) {
            int i9 = zzq;
            int i10 = 0;
            while (true) {
                zzbk[] zzbkArr2 = this.zzwy;
                if (i10 >= zzbkArr2.length) {
                    break;
                }
                zzbk zzbk = zzbkArr2[i10];
                if (zzbk != null) {
                    i9 += zzfjk.zzb(4, zzbk);
                }
                i10++;
            }
            zzq = i9;
        }
        zzbk[] zzbkArr3 = this.zzwz;
        if (zzbkArr3 != null && zzbkArr3.length > 0) {
            int i11 = zzq;
            int i12 = 0;
            while (true) {
                zzbk[] zzbkArr4 = this.zzwz;
                if (i12 >= zzbkArr4.length) {
                    break;
                }
                zzbk zzbk2 = zzbkArr4[i12];
                if (zzbk2 != null) {
                    i11 += zzfjk.zzb(5, zzbk2);
                }
                i12++;
            }
            zzq = i11;
        }
        zzbk[] zzbkArr5 = this.zzxa;
        if (zzbkArr5 != null && zzbkArr5.length > 0) {
            int i13 = zzq;
            int i14 = 0;
            while (true) {
                zzbk[] zzbkArr6 = this.zzxa;
                if (i14 >= zzbkArr6.length) {
                    break;
                }
                zzbk zzbk3 = zzbkArr6[i14];
                if (zzbk3 != null) {
                    i13 += zzfjk.zzb(6, zzbk3);
                }
                i14++;
            }
            zzq = i13;
        }
        zzbp[] zzbpArr = this.zzxb;
        if (zzbpArr != null && zzbpArr.length > 0) {
            int i15 = zzq;
            int i16 = 0;
            while (true) {
                zzbp[] zzbpArr2 = this.zzxb;
                if (i16 >= zzbpArr2.length) {
                    break;
                }
                zzbp zzbp = zzbpArr2[i16];
                if (zzbp != null) {
                    i15 += zzfjk.zzb(7, zzbp);
                }
                i16++;
            }
            zzq = i15;
        }
        String str2 = this.zzxc;
        if (str2 != null && !str2.equals("")) {
            zzq += zzfjk.zzo(9, this.zzxc);
        }
        String str3 = this.zzxd;
        if (str3 != null && !str3.equals("")) {
            zzq += zzfjk.zzo(10, this.zzxd);
        }
        String str4 = this.zzxe;
        if (str4 != null && !str4.equals("0")) {
            zzq += zzfjk.zzo(12, this.zzxe);
        }
        String str5 = this.version;
        if (str5 != null && !str5.equals("")) {
            zzq += zzfjk.zzo(13, this.version);
        }
        zzbj zzbj = this.zzxf;
        if (zzbj != null) {
            zzq += zzfjk.zzb(14, zzbj);
        }
        if (Float.floatToIntBits(this.zzxg) != Float.floatToIntBits(0.0f)) {
            zzq += zzfjk.zzlg(15) + 4;
        }
        String[] strArr3 = this.zzxi;
        if (strArr3 != null && strArr3.length > 0) {
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            while (true) {
                String[] strArr4 = this.zzxi;
                if (i17 >= strArr4.length) {
                    break;
                }
                String str6 = strArr4[i17];
                if (str6 != null) {
                    i19++;
                    i18 += zzfjk.zztt(str6);
                }
                i17++;
            }
            zzq = zzq + i18 + (i19 * 2);
        }
        int i20 = this.zzxj;
        if (i20 != 0) {
            zzq += zzfjk.zzad(17, i20);
        }
        if (this.zzxh) {
            zzq += zzfjk.zzlg(18) + 1;
        }
        String[] strArr5 = this.zzwu;
        if (strArr5 == null || strArr5.length <= 0) {
            return zzq;
        }
        int i21 = 0;
        int i22 = 0;
        while (true) {
            String[] strArr6 = this.zzwu;
            if (i >= strArr6.length) {
                return zzq + i21 + (i22 * 2);
            }
            String str7 = strArr6[i];
            if (str7 != null) {
                i22++;
                i21 += zzfjk.zztt(str7);
            }
            i++;
        }
    }
}
