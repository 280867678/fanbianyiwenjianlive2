package com.google.android.gms.internal;

import java.io.IOException;
import java.util.Arrays;
import org.objectweb.asm.Opcodes;

public final class zzfkq extends zzfjm<zzfkq> implements Cloneable {
    private String tag = "";
    private int zzala = 0;
    private boolean zzmsn = false;
    private zzfks zzofi = null;
    public long zzpql = 0;
    public long zzpqm = 0;
    private long zzpqn = 0;
    private int zzpqo = 0;
    private zzfkr[] zzpqp = zzfkr.zzdba();
    private byte[] zzpqq = zzfjv.zzpnv;
    private zzfko zzpqr = null;
    public byte[] zzpqs = zzfjv.zzpnv;
    private String zzpqt = "";
    private String zzpqu = "";
    private zzfkn zzpqv = null;
    private String zzpqw = "";
    public long zzpqx = 180000;
    private zzfkp zzpqy = null;
    public byte[] zzpqz = zzfjv.zzpnv;
    private String zzpra = "";
    private int zzprb = 0;
    private int[] zzprc = zzfjv.zzpnp;
    private long zzprd = 0;

    public zzfkq() {
        this.zzpnc = null;
        this.zzpfd = -1;
    }

    /* access modifiers changed from: private */
    /* renamed from: zzar */
    public final zzfkq zza(zzfjj zzfjj) throws IOException {
        zzfjs zzfjs;
        while (true) {
            int zzcvt = zzfjj.zzcvt();
            switch (zzcvt) {
                case 0:
                    return this;
                case 8:
                    this.zzpql = zzfjj.zzcvv();
                    continue;
                case 18:
                    this.tag = zzfjj.readString();
                    continue;
                case 26:
                    int zzb = zzfjv.zzb(zzfjj, 26);
                    zzfkr[] zzfkrArr = this.zzpqp;
                    int length = zzfkrArr == null ? 0 : zzfkrArr.length;
                    zzfkr[] zzfkrArr2 = new zzfkr[(zzb + length)];
                    if (length != 0) {
                        System.arraycopy(this.zzpqp, 0, zzfkrArr2, 0, length);
                    }
                    while (length < zzfkrArr2.length - 1) {
                        zzfkrArr2[length] = new zzfkr();
                        zzfjj.zza(zzfkrArr2[length]);
                        zzfjj.zzcvt();
                        length++;
                    }
                    zzfkrArr2[length] = new zzfkr();
                    zzfjj.zza(zzfkrArr2[length]);
                    this.zzpqp = zzfkrArr2;
                    continue;
                case 34:
                    this.zzpqq = zzfjj.readBytes();
                    continue;
                case 50:
                    this.zzpqs = zzfjj.readBytes();
                    continue;
                case 58:
                    if (this.zzpqv == null) {
                        this.zzpqv = new zzfkn();
                    }
                    zzfjs = this.zzpqv;
                    break;
                case 66:
                    this.zzpqt = zzfjj.readString();
                    continue;
                case 74:
                    if (this.zzpqr == null) {
                        this.zzpqr = new zzfko();
                    }
                    zzfjs = this.zzpqr;
                    break;
                case 80:
                    this.zzmsn = zzfjj.zzcvz();
                    continue;
                case 88:
                    this.zzpqo = zzfjj.zzcvw();
                    continue;
                case 96:
                    this.zzala = zzfjj.zzcvw();
                    continue;
                case 106:
                    this.zzpqu = zzfjj.readString();
                    continue;
                case 114:
                    this.zzpqw = zzfjj.readString();
                    continue;
                case 120:
                    this.zzpqx = zzfjj.zzcwh();
                    continue;
                case 130:
                    if (this.zzpqy == null) {
                        this.zzpqy = new zzfkp();
                    }
                    zzfjs = this.zzpqy;
                    break;
                case Opcodes.L2I /*{ENCODED_INT: 136}*/:
                    this.zzpqm = zzfjj.zzcvv();
                    continue;
                case 146:
                    this.zzpqz = zzfjj.readBytes();
                    continue;
                case 152:
                    try {
                        int zzcvw = zzfjj.zzcvw();
                        if (!(zzcvw == 0 || zzcvw == 1)) {
                            if (zzcvw != 2) {
                                StringBuilder sb = new StringBuilder(45);
                                sb.append(zzcvw);
                                sb.append(" is not a valid enum InternalEvent");
                                throw new IllegalArgumentException(sb.toString());
                            }
                        }
                        this.zzprb = zzcvw;
                        continue;
                    } catch (IllegalArgumentException unused) {
                        zzfjj.zzmg(zzfjj.getPosition());
                        zza(zzfjj, zzcvt);
                    }
                case 160:
                    int zzb2 = zzfjv.zzb(zzfjj, 160);
                    int[] iArr = this.zzprc;
                    int length2 = iArr == null ? 0 : iArr.length;
                    int[] iArr2 = new int[(zzb2 + length2)];
                    if (length2 != 0) {
                        System.arraycopy(this.zzprc, 0, iArr2, 0, length2);
                    }
                    while (length2 < iArr2.length - 1) {
                        iArr2[length2] = zzfjj.zzcvw();
                        zzfjj.zzcvt();
                        length2++;
                    }
                    iArr2[length2] = zzfjj.zzcvw();
                    this.zzprc = iArr2;
                    continue;
                case 162:
                    int zzks = zzfjj.zzks(zzfjj.zzcwi());
                    int position = zzfjj.getPosition();
                    int i = 0;
                    while (zzfjj.zzcwk() > 0) {
                        zzfjj.zzcvw();
                        i++;
                    }
                    zzfjj.zzmg(position);
                    int[] iArr3 = this.zzprc;
                    int length3 = iArr3 == null ? 0 : iArr3.length;
                    int[] iArr4 = new int[(i + length3)];
                    if (length3 != 0) {
                        System.arraycopy(this.zzprc, 0, iArr4, 0, length3);
                    }
                    while (length3 < iArr4.length) {
                        iArr4[length3] = zzfjj.zzcvw();
                        length3++;
                    }
                    this.zzprc = iArr4;
                    zzfjj.zzkt(zzks);
                    continue;
                case 168:
                    this.zzpqn = zzfjj.zzcvv();
                    continue;
                case 176:
                    this.zzprd = zzfjj.zzcvv();
                    continue;
                case Opcodes.INVOKEDYNAMIC /*{ENCODED_INT: 186}*/:
                    if (this.zzofi == null) {
                        this.zzofi = new zzfks();
                    }
                    zzfjs = this.zzofi;
                    break;
                case Opcodes.MONITORENTER /*{ENCODED_INT: 194}*/:
                    this.zzpra = zzfjj.readString();
                    continue;
                default:
                    if (!super.zza(zzfjj, zzcvt)) {
                        return this;
                    }
                    continue;
            }
            zzfjj.zza(zzfjs);
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: zzdaz */
    public final zzfkq clone() {
        try {
            zzfkq zzfkq = (zzfkq) super.clone();
            zzfkr[] zzfkrArr = this.zzpqp;
            if (zzfkrArr != null && zzfkrArr.length > 0) {
                zzfkq.zzpqp = new zzfkr[zzfkrArr.length];
                int i = 0;
                while (true) {
                    zzfkr[] zzfkrArr2 = this.zzpqp;
                    if (i >= zzfkrArr2.length) {
                        break;
                    }
                    if (zzfkrArr2[i] != null) {
                        zzfkq.zzpqp[i] = (zzfkr) zzfkrArr2[i].clone();
                    }
                    i++;
                }
            }
            zzfko zzfko = this.zzpqr;
            if (zzfko != null) {
                zzfkq.zzpqr = (zzfko) zzfko.clone();
            }
            zzfkn zzfkn = this.zzpqv;
            if (zzfkn != null) {
                zzfkq.zzpqv = (zzfkn) zzfkn.clone();
            }
            zzfkp zzfkp = this.zzpqy;
            if (zzfkp != null) {
                zzfkq.zzpqy = (zzfkp) zzfkp.clone();
            }
            int[] iArr = this.zzprc;
            if (iArr != null && iArr.length > 0) {
                zzfkq.zzprc = (int[]) iArr.clone();
            }
            zzfks zzfks = this.zzofi;
            if (zzfks != null) {
                zzfkq.zzofi = (zzfks) zzfks.clone();
            }
            return zzfkq;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzfkq)) {
            return false;
        }
        zzfkq zzfkq = (zzfkq) obj;
        if (this.zzpql != zzfkq.zzpql || this.zzpqm != zzfkq.zzpqm || this.zzpqn != zzfkq.zzpqn) {
            return false;
        }
        String str = this.tag;
        if (str == null) {
            if (zzfkq.tag != null) {
                return false;
            }
        } else if (!str.equals(zzfkq.tag)) {
            return false;
        }
        if (this.zzpqo != zzfkq.zzpqo || this.zzala != zzfkq.zzala || this.zzmsn != zzfkq.zzmsn || !zzfjq.equals(this.zzpqp, zzfkq.zzpqp) || !Arrays.equals(this.zzpqq, zzfkq.zzpqq)) {
            return false;
        }
        zzfko zzfko = this.zzpqr;
        if (zzfko == null) {
            if (zzfkq.zzpqr != null) {
                return false;
            }
        } else if (!zzfko.equals(zzfkq.zzpqr)) {
            return false;
        }
        if (!Arrays.equals(this.zzpqs, zzfkq.zzpqs)) {
            return false;
        }
        String str2 = this.zzpqt;
        if (str2 == null) {
            if (zzfkq.zzpqt != null) {
                return false;
            }
        } else if (!str2.equals(zzfkq.zzpqt)) {
            return false;
        }
        String str3 = this.zzpqu;
        if (str3 == null) {
            if (zzfkq.zzpqu != null) {
                return false;
            }
        } else if (!str3.equals(zzfkq.zzpqu)) {
            return false;
        }
        zzfkn zzfkn = this.zzpqv;
        if (zzfkn == null) {
            if (zzfkq.zzpqv != null) {
                return false;
            }
        } else if (!zzfkn.equals(zzfkq.zzpqv)) {
            return false;
        }
        String str4 = this.zzpqw;
        if (str4 == null) {
            if (zzfkq.zzpqw != null) {
                return false;
            }
        } else if (!str4.equals(zzfkq.zzpqw)) {
            return false;
        }
        if (this.zzpqx != zzfkq.zzpqx) {
            return false;
        }
        zzfkp zzfkp = this.zzpqy;
        if (zzfkp == null) {
            if (zzfkq.zzpqy != null) {
                return false;
            }
        } else if (!zzfkp.equals(zzfkq.zzpqy)) {
            return false;
        }
        if (!Arrays.equals(this.zzpqz, zzfkq.zzpqz)) {
            return false;
        }
        String str5 = this.zzpra;
        if (str5 == null) {
            if (zzfkq.zzpra != null) {
                return false;
            }
        } else if (!str5.equals(zzfkq.zzpra)) {
            return false;
        }
        if (this.zzprb != zzfkq.zzprb || !zzfjq.equals(this.zzprc, zzfkq.zzprc) || this.zzprd != zzfkq.zzprd) {
            return false;
        }
        zzfks zzfks = this.zzofi;
        if (zzfks == null) {
            if (zzfkq.zzofi != null) {
                return false;
            }
        } else if (!zzfks.equals(zzfkq.zzofi)) {
            return false;
        }
        return (this.zzpnc == null || this.zzpnc.isEmpty()) ? zzfkq.zzpnc == null || zzfkq.zzpnc.isEmpty() : this.zzpnc.equals(zzfkq.zzpnc);
    }

    public final int hashCode() {
        long j = this.zzpql;
        long j2 = this.zzpqm;
        long j3 = this.zzpqn;
        int hashCode = (((((((getClass().getName().hashCode() + 527) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        String str = this.tag;
        int i = 0;
        int hashCode2 = ((((((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.zzpqo) * 31) + this.zzala) * 31) + (this.zzmsn ? 1231 : 1237)) * 31) + zzfjq.hashCode(this.zzpqp)) * 31) + Arrays.hashCode(this.zzpqq);
        zzfko zzfko = this.zzpqr;
        int hashCode3 = ((((hashCode2 * 31) + (zzfko == null ? 0 : zzfko.hashCode())) * 31) + Arrays.hashCode(this.zzpqs)) * 31;
        String str2 = this.zzpqt;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.zzpqu;
        int hashCode5 = hashCode4 + (str3 == null ? 0 : str3.hashCode());
        zzfkn zzfkn = this.zzpqv;
        int hashCode6 = ((hashCode5 * 31) + (zzfkn == null ? 0 : zzfkn.hashCode())) * 31;
        String str4 = this.zzpqw;
        int hashCode7 = str4 == null ? 0 : str4.hashCode();
        long j4 = this.zzpqx;
        int i2 = ((hashCode6 + hashCode7) * 31) + ((int) (j4 ^ (j4 >>> 32)));
        zzfkp zzfkp = this.zzpqy;
        int hashCode8 = ((((i2 * 31) + (zzfkp == null ? 0 : zzfkp.hashCode())) * 31) + Arrays.hashCode(this.zzpqz)) * 31;
        String str5 = this.zzpra;
        int hashCode9 = str5 == null ? 0 : str5.hashCode();
        long j5 = this.zzprd;
        int hashCode10 = ((((((hashCode8 + hashCode9) * 31) + this.zzprb) * 31) + zzfjq.hashCode(this.zzprc)) * 31) + ((int) (j5 ^ (j5 >>> 32)));
        zzfks zzfks = this.zzofi;
        int hashCode11 = ((hashCode10 * 31) + (zzfks == null ? 0 : zzfks.hashCode())) * 31;
        if (this.zzpnc != null && !this.zzpnc.isEmpty()) {
            i = this.zzpnc.hashCode();
        }
        return hashCode11 + i;
    }

    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final void zza(zzfjk zzfjk) throws IOException {
        long j = this.zzpql;
        if (j != 0) {
            zzfjk.zzf(1, j);
        }
        String str = this.tag;
        if (str != null && !str.equals("")) {
            zzfjk.zzn(2, this.tag);
        }
        zzfkr[] zzfkrArr = this.zzpqp;
        int i = 0;
        if (zzfkrArr != null && zzfkrArr.length > 0) {
            int i2 = 0;
            while (true) {
                zzfkr[] zzfkrArr2 = this.zzpqp;
                if (i2 >= zzfkrArr2.length) {
                    break;
                }
                zzfkr zzfkr = zzfkrArr2[i2];
                if (zzfkr != null) {
                    zzfjk.zza(3, zzfkr);
                }
                i2++;
            }
        }
        if (!Arrays.equals(this.zzpqq, zzfjv.zzpnv)) {
            zzfjk.zzc(4, this.zzpqq);
        }
        if (!Arrays.equals(this.zzpqs, zzfjv.zzpnv)) {
            zzfjk.zzc(6, this.zzpqs);
        }
        zzfkn zzfkn = this.zzpqv;
        if (zzfkn != null) {
            zzfjk.zza(7, zzfkn);
        }
        String str2 = this.zzpqt;
        if (str2 != null && !str2.equals("")) {
            zzfjk.zzn(8, this.zzpqt);
        }
        zzfko zzfko = this.zzpqr;
        if (zzfko != null) {
            zzfjk.zza(9, zzfko);
        }
        boolean z = this.zzmsn;
        if (z) {
            zzfjk.zzl(10, z);
        }
        int i3 = this.zzpqo;
        if (i3 != 0) {
            zzfjk.zzaa(11, i3);
        }
        int i4 = this.zzala;
        if (i4 != 0) {
            zzfjk.zzaa(12, i4);
        }
        String str3 = this.zzpqu;
        if (str3 != null && !str3.equals("")) {
            zzfjk.zzn(13, this.zzpqu);
        }
        String str4 = this.zzpqw;
        if (str4 != null && !str4.equals("")) {
            zzfjk.zzn(14, this.zzpqw);
        }
        long j2 = this.zzpqx;
        if (j2 != 180000) {
            zzfjk.zzg(15, j2);
        }
        zzfkp zzfkp = this.zzpqy;
        if (zzfkp != null) {
            zzfjk.zza(16, zzfkp);
        }
        long j3 = this.zzpqm;
        if (j3 != 0) {
            zzfjk.zzf(17, j3);
        }
        if (!Arrays.equals(this.zzpqz, zzfjv.zzpnv)) {
            zzfjk.zzc(18, this.zzpqz);
        }
        int i5 = this.zzprb;
        if (i5 != 0) {
            zzfjk.zzaa(19, i5);
        }
        int[] iArr = this.zzprc;
        if (iArr != null && iArr.length > 0) {
            while (true) {
                int[] iArr2 = this.zzprc;
                if (i >= iArr2.length) {
                    break;
                }
                zzfjk.zzaa(20, iArr2[i]);
                i++;
            }
        }
        long j4 = this.zzpqn;
        if (j4 != 0) {
            zzfjk.zzf(21, j4);
        }
        long j5 = this.zzprd;
        if (j5 != 0) {
            zzfjk.zzf(22, j5);
        }
        zzfks zzfks = this.zzofi;
        if (zzfks != null) {
            zzfjk.zza(23, zzfks);
        }
        String str5 = this.zzpra;
        if (str5 != null && !str5.equals("")) {
            zzfjk.zzn(24, this.zzpra);
        }
        super.zza(zzfjk);
    }

    /* Return type fixed from 'com.google.android.gms.internal.zzfjm' to match base method */
    @Override // com.google.android.gms.internal.zzfjm
    public final /* synthetic */ zzfkq zzdaf() throws CloneNotSupportedException {
        return (zzfkq) clone();
    }

    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final /* synthetic */ zzfjs zzdag() throws CloneNotSupportedException {
        return (zzfkq) clone();
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final int zzq() {
        int[] iArr;
        int zzq = super.zzq();
        long j = this.zzpql;
        if (j != 0) {
            zzq += zzfjk.zzc(1, j);
        }
        String str = this.tag;
        if (str != null && !str.equals("")) {
            zzq += zzfjk.zzo(2, this.tag);
        }
        zzfkr[] zzfkrArr = this.zzpqp;
        int i = 0;
        if (zzfkrArr != null && zzfkrArr.length > 0) {
            int i2 = zzq;
            int i3 = 0;
            while (true) {
                zzfkr[] zzfkrArr2 = this.zzpqp;
                if (i3 >= zzfkrArr2.length) {
                    break;
                }
                zzfkr zzfkr = zzfkrArr2[i3];
                if (zzfkr != null) {
                    i2 += zzfjk.zzb(3, zzfkr);
                }
                i3++;
            }
            zzq = i2;
        }
        if (!Arrays.equals(this.zzpqq, zzfjv.zzpnv)) {
            zzq += zzfjk.zzd(4, this.zzpqq);
        }
        if (!Arrays.equals(this.zzpqs, zzfjv.zzpnv)) {
            zzq += zzfjk.zzd(6, this.zzpqs);
        }
        zzfkn zzfkn = this.zzpqv;
        if (zzfkn != null) {
            zzq += zzfjk.zzb(7, zzfkn);
        }
        String str2 = this.zzpqt;
        if (str2 != null && !str2.equals("")) {
            zzq += zzfjk.zzo(8, this.zzpqt);
        }
        zzfko zzfko = this.zzpqr;
        if (zzfko != null) {
            zzq += zzfjk.zzb(9, zzfko);
        }
        if (this.zzmsn) {
            zzq += zzfjk.zzlg(10) + 1;
        }
        int i4 = this.zzpqo;
        if (i4 != 0) {
            zzq += zzfjk.zzad(11, i4);
        }
        int i5 = this.zzala;
        if (i5 != 0) {
            zzq += zzfjk.zzad(12, i5);
        }
        String str3 = this.zzpqu;
        if (str3 != null && !str3.equals("")) {
            zzq += zzfjk.zzo(13, this.zzpqu);
        }
        String str4 = this.zzpqw;
        if (str4 != null && !str4.equals("")) {
            zzq += zzfjk.zzo(14, this.zzpqw);
        }
        long j2 = this.zzpqx;
        if (j2 != 180000) {
            zzq += zzfjk.zzh(15, j2);
        }
        zzfkp zzfkp = this.zzpqy;
        if (zzfkp != null) {
            zzq += zzfjk.zzb(16, zzfkp);
        }
        long j3 = this.zzpqm;
        if (j3 != 0) {
            zzq += zzfjk.zzc(17, j3);
        }
        if (!Arrays.equals(this.zzpqz, zzfjv.zzpnv)) {
            zzq += zzfjk.zzd(18, this.zzpqz);
        }
        int i6 = this.zzprb;
        if (i6 != 0) {
            zzq += zzfjk.zzad(19, i6);
        }
        int[] iArr2 = this.zzprc;
        if (iArr2 != null && iArr2.length > 0) {
            int i7 = 0;
            while (true) {
                iArr = this.zzprc;
                if (i >= iArr.length) {
                    break;
                }
                i7 += zzfjk.zzlh(iArr[i]);
                i++;
            }
            zzq = zzq + i7 + (iArr.length * 2);
        }
        long j4 = this.zzpqn;
        if (j4 != 0) {
            zzq += zzfjk.zzc(21, j4);
        }
        long j5 = this.zzprd;
        if (j5 != 0) {
            zzq += zzfjk.zzc(22, j5);
        }
        zzfks zzfks = this.zzofi;
        if (zzfks != null) {
            zzq += zzfjk.zzb(23, zzfks);
        }
        String str5 = this.zzpra;
        return (str5 == null || str5.equals("")) ? zzq : zzq + zzfjk.zzo(24, this.zzpra);
    }
}
