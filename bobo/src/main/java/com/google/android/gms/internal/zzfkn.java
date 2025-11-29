package com.google.android.gms.internal;

import java.io.IOException;

public final class zzfkn extends zzfjm<zzfkn> implements Cloneable {
    private String[] zzpqb = zzfjv.EMPTY_STRING_ARRAY;
    private String[] zzpqc = zzfjv.EMPTY_STRING_ARRAY;
    private int[] zzpqd = zzfjv.zzpnp;
    private long[] zzpqe = zzfjv.zzpnq;
    private long[] zzpqf = zzfjv.zzpnq;

    public zzfkn() {
        this.zzpnc = null;
        this.zzpfd = -1;
    }

    /* access modifiers changed from: private */
    /* renamed from: zzdaw */
    public zzfkn clone() {
        try {
            zzfkn zzfkn = (zzfkn) super.clone();
            String[] strArr = this.zzpqb;
            if (strArr != null && strArr.length > 0) {
                zzfkn.zzpqb = (String[]) strArr.clone();
            }
            String[] strArr2 = this.zzpqc;
            if (strArr2 != null && strArr2.length > 0) {
                zzfkn.zzpqc = (String[]) strArr2.clone();
            }
            int[] iArr = this.zzpqd;
            if (iArr != null && iArr.length > 0) {
                zzfkn.zzpqd = (int[]) iArr.clone();
            }
            long[] jArr = this.zzpqe;
            if (jArr != null && jArr.length > 0) {
                zzfkn.zzpqe = (long[]) jArr.clone();
            }
            long[] jArr2 = this.zzpqf;
            if (jArr2 != null && jArr2.length > 0) {
                zzfkn.zzpqf = (long[]) jArr2.clone();
            }
            return zzfkn;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzfkn)) {
            return false;
        }
        zzfkn zzfkn = (zzfkn) obj;
        if (zzfjq.equals(this.zzpqb, zzfkn.zzpqb) && zzfjq.equals(this.zzpqc, zzfkn.zzpqc) && zzfjq.equals(this.zzpqd, zzfkn.zzpqd) && zzfjq.equals(this.zzpqe, zzfkn.zzpqe) && zzfjq.equals(this.zzpqf, zzfkn.zzpqf)) {
            return (this.zzpnc == null || this.zzpnc.isEmpty()) ? zzfkn.zzpnc == null || zzfkn.zzpnc.isEmpty() : this.zzpnc.equals(zzfkn.zzpnc);
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((getClass().getName().hashCode() + 527) * 31) + zzfjq.hashCode(this.zzpqb)) * 31) + zzfjq.hashCode(this.zzpqc)) * 31) + zzfjq.hashCode(this.zzpqd)) * 31) + zzfjq.hashCode(this.zzpqe)) * 31) + zzfjq.hashCode(this.zzpqf)) * 31) + ((this.zzpnc == null || this.zzpnc.isEmpty()) ? 0 : this.zzpnc.hashCode());
    }

    @Override // com.google.android.gms.internal.zzfjs
    public final /* synthetic */ zzfjs zza(zzfjj zzfjj) throws IOException {
        int i;
        while (true) {
            int zzcvt = zzfjj.zzcvt();
            if (zzcvt == 0) {
                return this;
            }
            if (zzcvt == 10) {
                int zzb = zzfjv.zzb(zzfjj, 10);
                String[] strArr = this.zzpqb;
                int length = strArr == null ? 0 : strArr.length;
                String[] strArr2 = new String[(zzb + length)];
                if (length != 0) {
                    System.arraycopy(this.zzpqb, 0, strArr2, 0, length);
                }
                while (length < strArr2.length - 1) {
                    strArr2[length] = zzfjj.readString();
                    zzfjj.zzcvt();
                    length++;
                }
                strArr2[length] = zzfjj.readString();
                this.zzpqb = strArr2;
            } else if (zzcvt == 18) {
                int zzb2 = zzfjv.zzb(zzfjj, 18);
                String[] strArr3 = this.zzpqc;
                int length2 = strArr3 == null ? 0 : strArr3.length;
                String[] strArr4 = new String[(zzb2 + length2)];
                if (length2 != 0) {
                    System.arraycopy(this.zzpqc, 0, strArr4, 0, length2);
                }
                while (length2 < strArr4.length - 1) {
                    strArr4[length2] = zzfjj.readString();
                    zzfjj.zzcvt();
                    length2++;
                }
                strArr4[length2] = zzfjj.readString();
                this.zzpqc = strArr4;
            } else if (zzcvt != 24) {
                if (zzcvt == 26) {
                    i = zzfjj.zzks(zzfjj.zzcwi());
                    int position = zzfjj.getPosition();
                    int i2 = 0;
                    while (zzfjj.zzcwk() > 0) {
                        zzfjj.zzcvw();
                        i2++;
                    }
                    zzfjj.zzmg(position);
                    int[] iArr = this.zzpqd;
                    int length3 = iArr == null ? 0 : iArr.length;
                    int[] iArr2 = new int[(i2 + length3)];
                    if (length3 != 0) {
                        System.arraycopy(this.zzpqd, 0, iArr2, 0, length3);
                    }
                    while (length3 < iArr2.length) {
                        iArr2[length3] = zzfjj.zzcvw();
                        length3++;
                    }
                    this.zzpqd = iArr2;
                } else if (zzcvt == 32) {
                    int zzb3 = zzfjv.zzb(zzfjj, 32);
                    long[] jArr = this.zzpqe;
                    int length4 = jArr == null ? 0 : jArr.length;
                    long[] jArr2 = new long[(zzb3 + length4)];
                    if (length4 != 0) {
                        System.arraycopy(this.zzpqe, 0, jArr2, 0, length4);
                    }
                    while (length4 < jArr2.length - 1) {
                        jArr2[length4] = zzfjj.zzcvv();
                        zzfjj.zzcvt();
                        length4++;
                    }
                    jArr2[length4] = zzfjj.zzcvv();
                    this.zzpqe = jArr2;
                } else if (zzcvt == 34) {
                    i = zzfjj.zzks(zzfjj.zzcwi());
                    int position2 = zzfjj.getPosition();
                    int i3 = 0;
                    while (zzfjj.zzcwk() > 0) {
                        zzfjj.zzcvv();
                        i3++;
                    }
                    zzfjj.zzmg(position2);
                    long[] jArr3 = this.zzpqe;
                    int length5 = jArr3 == null ? 0 : jArr3.length;
                    long[] jArr4 = new long[(i3 + length5)];
                    if (length5 != 0) {
                        System.arraycopy(this.zzpqe, 0, jArr4, 0, length5);
                    }
                    while (length5 < jArr4.length) {
                        jArr4[length5] = zzfjj.zzcvv();
                        length5++;
                    }
                    this.zzpqe = jArr4;
                } else if (zzcvt == 40) {
                    int zzb4 = zzfjv.zzb(zzfjj, 40);
                    long[] jArr5 = this.zzpqf;
                    int length6 = jArr5 == null ? 0 : jArr5.length;
                    long[] jArr6 = new long[(zzb4 + length6)];
                    if (length6 != 0) {
                        System.arraycopy(this.zzpqf, 0, jArr6, 0, length6);
                    }
                    while (length6 < jArr6.length - 1) {
                        jArr6[length6] = zzfjj.zzcvv();
                        zzfjj.zzcvt();
                        length6++;
                    }
                    jArr6[length6] = zzfjj.zzcvv();
                    this.zzpqf = jArr6;
                } else if (zzcvt == 42) {
                    i = zzfjj.zzks(zzfjj.zzcwi());
                    int position3 = zzfjj.getPosition();
                    int i4 = 0;
                    while (zzfjj.zzcwk() > 0) {
                        zzfjj.zzcvv();
                        i4++;
                    }
                    zzfjj.zzmg(position3);
                    long[] jArr7 = this.zzpqf;
                    int length7 = jArr7 == null ? 0 : jArr7.length;
                    long[] jArr8 = new long[(i4 + length7)];
                    if (length7 != 0) {
                        System.arraycopy(this.zzpqf, 0, jArr8, 0, length7);
                    }
                    while (length7 < jArr8.length) {
                        jArr8[length7] = zzfjj.zzcvv();
                        length7++;
                    }
                    this.zzpqf = jArr8;
                } else if (!super.zza(zzfjj, zzcvt)) {
                    return this;
                }
                zzfjj.zzkt(i);
            } else {
                int zzb5 = zzfjv.zzb(zzfjj, 24);
                int[] iArr3 = this.zzpqd;
                int length8 = iArr3 == null ? 0 : iArr3.length;
                int[] iArr4 = new int[(zzb5 + length8)];
                if (length8 != 0) {
                    System.arraycopy(this.zzpqd, 0, iArr4, 0, length8);
                }
                while (length8 < iArr4.length - 1) {
                    iArr4[length8] = zzfjj.zzcvw();
                    zzfjj.zzcvt();
                    length8++;
                }
                iArr4[length8] = zzfjj.zzcvw();
                this.zzpqd = iArr4;
            }
        }
    }

    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final void zza(zzfjk zzfjk) throws IOException {
        String[] strArr = this.zzpqb;
        int i = 0;
        if (strArr != null && strArr.length > 0) {
            int i2 = 0;
            while (true) {
                String[] strArr2 = this.zzpqb;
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
        String[] strArr3 = this.zzpqc;
        if (strArr3 != null && strArr3.length > 0) {
            int i3 = 0;
            while (true) {
                String[] strArr4 = this.zzpqc;
                if (i3 >= strArr4.length) {
                    break;
                }
                String str2 = strArr4[i3];
                if (str2 != null) {
                    zzfjk.zzn(2, str2);
                }
                i3++;
            }
        }
        int[] iArr = this.zzpqd;
        if (iArr != null && iArr.length > 0) {
            int i4 = 0;
            while (true) {
                int[] iArr2 = this.zzpqd;
                if (i4 >= iArr2.length) {
                    break;
                }
                zzfjk.zzaa(3, iArr2[i4]);
                i4++;
            }
        }
        long[] jArr = this.zzpqe;
        if (jArr != null && jArr.length > 0) {
            int i5 = 0;
            while (true) {
                long[] jArr2 = this.zzpqe;
                if (i5 >= jArr2.length) {
                    break;
                }
                zzfjk.zzf(4, jArr2[i5]);
                i5++;
            }
        }
        long[] jArr3 = this.zzpqf;
        if (jArr3 != null && jArr3.length > 0) {
            while (true) {
                long[] jArr4 = this.zzpqf;
                if (i >= jArr4.length) {
                    break;
                }
                zzfjk.zzf(5, jArr4[i]);
                i++;
            }
        }
        super.zza(zzfjk);
    }

    /* Return type fixed from 'com.google.android.gms.internal.zzfjm' to match base method */
    @Override // com.google.android.gms.internal.zzfjm
    public final /* synthetic */ zzfkn zzdaf() throws CloneNotSupportedException {
        return (zzfkn) clone();
    }

    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final /* synthetic */ zzfjs zzdag() throws CloneNotSupportedException {
        return (zzfkn) clone();
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final int zzq() {
        long[] jArr;
        int[] iArr;
        int zzq = super.zzq();
        String[] strArr = this.zzpqb;
        int i = 0;
        if (strArr != null && strArr.length > 0) {
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                String[] strArr2 = this.zzpqb;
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
        String[] strArr3 = this.zzpqc;
        if (strArr3 != null && strArr3.length > 0) {
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            while (true) {
                String[] strArr4 = this.zzpqc;
                if (i5 >= strArr4.length) {
                    break;
                }
                String str2 = strArr4[i5];
                if (str2 != null) {
                    i7++;
                    i6 += zzfjk.zztt(str2);
                }
                i5++;
            }
            zzq = zzq + i6 + (i7 * 1);
        }
        int[] iArr2 = this.zzpqd;
        if (iArr2 != null && iArr2.length > 0) {
            int i8 = 0;
            int i9 = 0;
            while (true) {
                iArr = this.zzpqd;
                if (i8 >= iArr.length) {
                    break;
                }
                i9 += zzfjk.zzlh(iArr[i8]);
                i8++;
            }
            zzq = zzq + i9 + (iArr.length * 1);
        }
        long[] jArr2 = this.zzpqe;
        if (jArr2 != null && jArr2.length > 0) {
            int i10 = 0;
            int i11 = 0;
            while (true) {
                jArr = this.zzpqe;
                if (i10 >= jArr.length) {
                    break;
                }
                i11 += zzfjk.zzdi(jArr[i10]);
                i10++;
            }
            zzq = zzq + i11 + (jArr.length * 1);
        }
        long[] jArr3 = this.zzpqf;
        if (jArr3 == null || jArr3.length <= 0) {
            return zzq;
        }
        int i12 = 0;
        while (true) {
            long[] jArr4 = this.zzpqf;
            if (i >= jArr4.length) {
                return zzq + i12 + (jArr4.length * 1);
            }
            i12 += zzfjk.zzdi(jArr4[i]);
            i++;
        }
    }
}
