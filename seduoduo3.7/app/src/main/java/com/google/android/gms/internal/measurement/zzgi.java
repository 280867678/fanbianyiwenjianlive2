package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzgi {
    /* renamed from: a */
    public static int m23800a(byte[] bArr, int i, zzgl zzglVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return m23805a(b, bArr, i2, zzglVar);
        }
        zzglVar.f20511a = b;
        return i2;
    }

    /* renamed from: b */
    public static int m23797b(byte[] bArr, int i, zzgl zzglVar) {
        byte b;
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            zzglVar.f20512b = j;
            return i2;
        }
        int i3 = i2 + 1;
        byte b2 = bArr[i2];
        long j2 = (j & 127) | ((b2 & Byte.MAX_VALUE) << 7);
        int i4 = 7;
        while (b2 < 0) {
            i3++;
            i4 += 7;
            j2 |= (b & Byte.MAX_VALUE) << i4;
            b2 = bArr[i3];
        }
        zzglVar.f20512b = j2;
        return i3;
    }

    /* renamed from: c */
    public static double m23796c(byte[] bArr, int i) {
        return Double.longBitsToDouble(m23798b(bArr, i));
    }

    /* renamed from: d */
    public static float m23794d(byte[] bArr, int i) {
        return Float.intBitsToFloat(m23801a(bArr, i));
    }

    /* renamed from: e */
    public static int m23792e(byte[] bArr, int i, zzgl zzglVar) throws zzig {
        int a = m23800a(bArr, i, zzglVar);
        int i2 = zzglVar.f20511a;
        if (i2 < 0) {
            throw zzig.m23524c();
        } else if (i2 > bArr.length - a) {
            throw zzig.m23525b();
        } else if (i2 == 0) {
            zzglVar.f20513c = zzgm.f20515a;
            return a;
        } else {
            zzglVar.f20513c = zzgm.m23782a(bArr, a, i2);
            return a + i2;
        }
    }

    /* renamed from: c */
    public static int m23795c(byte[] bArr, int i, zzgl zzglVar) throws zzig {
        int a = m23800a(bArr, i, zzglVar);
        int i2 = zzglVar.f20511a;
        if (i2 < 0) {
            throw zzig.m23524c();
        } else if (i2 == 0) {
            zzglVar.f20513c = "";
            return a;
        } else {
            zzglVar.f20513c = new String(bArr, a, i2, zzhx.f20664a);
            return a + i2;
        }
    }

    /* renamed from: d */
    public static int m23793d(byte[] bArr, int i, zzgl zzglVar) throws zzig {
        int a = m23800a(bArr, i, zzglVar);
        int i2 = zzglVar.f20511a;
        if (i2 < 0) {
            throw zzig.m23524c();
        } else if (i2 == 0) {
            zzglVar.f20513c = "";
            return a;
        } else {
            zzglVar.f20513c = zzkw.m23162b(bArr, a, i2);
            return a + i2;
        }
    }

    /* renamed from: a */
    public static int m23805a(int i, byte[] bArr, int i2, zzgl zzglVar) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            zzglVar.f20511a = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & Byte.MAX_VALUE) << 7);
        int i6 = i4 + 1;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            zzglVar.f20511a = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & Byte.MAX_VALUE) << 14);
        int i8 = i6 + 1;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            zzglVar.f20511a = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & Byte.MAX_VALUE) << 21);
        int i10 = i8 + 1;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            zzglVar.f20511a = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                zzglVar.f20511a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    /* renamed from: b */
    public static long m23798b(byte[] bArr, int i) {
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    /* renamed from: a */
    public static int m23801a(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    /* renamed from: a */
    public static int m23802a(zzjv zzjvVar, byte[] bArr, int i, int i2, zzgl zzglVar) throws IOException {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = m23805a(i4, bArr, i3, zzglVar);
            i4 = zzglVar.f20511a;
        }
        int i5 = i3;
        if (i4 < 0 || i4 > i2 - i5) {
            throw zzig.m23525b();
        }
        Object b = zzjvVar.mo23395b();
        int i6 = i4 + i5;
        zzjvVar.mo23396a(b, bArr, i5, i6, zzglVar);
        zzjvVar.mo23392c(b);
        zzglVar.f20513c = b;
        return i6;
    }

    /* renamed from: a */
    public static int m23803a(zzjv zzjvVar, byte[] bArr, int i, int i2, int i3, zzgl zzglVar) throws IOException {
        zzjk zzjkVar = (zzjk) zzjvVar;
        Object b = zzjkVar.mo23395b();
        int a = zzjkVar.m23435a((zzjk) b, bArr, i, i2, i3, zzglVar);
        zzjkVar.mo23392c((zzjk) b);
        zzglVar.f20513c = b;
        return a;
    }

    /* renamed from: a */
    public static int m23807a(int i, byte[] bArr, int i2, int i3, zzid<?> zzidVar, zzgl zzglVar) {
        zzhy zzhyVar = (zzhy) zzidVar;
        int a = m23800a(bArr, i2, zzglVar);
        zzhyVar.m23535d(zzglVar.f20511a);
        while (a < i3) {
            int a2 = m23800a(bArr, a, zzglVar);
            if (i != zzglVar.f20511a) {
                break;
            }
            a = m23800a(bArr, a2, zzglVar);
            zzhyVar.m23535d(zzglVar.f20511a);
        }
        return a;
    }

    /* renamed from: a */
    public static int m23799a(byte[] bArr, int i, zzid<?> zzidVar, zzgl zzglVar) throws IOException {
        zzhy zzhyVar = (zzhy) zzidVar;
        int a = m23800a(bArr, i, zzglVar);
        int i2 = zzglVar.f20511a + a;
        while (a < i2) {
            a = m23800a(bArr, a, zzglVar);
            zzhyVar.m23535d(zzglVar.f20511a);
        }
        if (a == i2) {
            return a;
        }
        throw zzig.m23525b();
    }

    /* renamed from: a */
    public static int m23804a(zzjv<?> zzjvVar, int i, byte[] bArr, int i2, int i3, zzid<?> zzidVar, zzgl zzglVar) throws IOException {
        int a = m23802a(zzjvVar, bArr, i2, i3, zzglVar);
        zzidVar.add(zzglVar.f20513c);
        while (a < i3) {
            int a2 = m23800a(bArr, a, zzglVar);
            if (i != zzglVar.f20511a) {
                break;
            }
            a = m23802a(zzjvVar, bArr, a2, i3, zzglVar);
            zzidVar.add(zzglVar.f20513c);
        }
        return a;
    }

    /* renamed from: a */
    public static int m23806a(int i, byte[] bArr, int i2, int i3, zzkq zzkqVar, zzgl zzglVar) throws zzig {
        if ((i >>> 3) != 0) {
            int i4 = i & 7;
            if (i4 == 0) {
                int b = m23797b(bArr, i2, zzglVar);
                zzkqVar.m23240a(i, Long.valueOf(zzglVar.f20512b));
                return b;
            } else if (i4 == 1) {
                zzkqVar.m23240a(i, Long.valueOf(m23798b(bArr, i2)));
                return i2 + 8;
            } else if (i4 == 2) {
                int a = m23800a(bArr, i2, zzglVar);
                int i5 = zzglVar.f20511a;
                if (i5 < 0) {
                    throw zzig.m23524c();
                } else if (i5 <= bArr.length - a) {
                    if (i5 == 0) {
                        zzkqVar.m23240a(i, zzgm.f20515a);
                    } else {
                        zzkqVar.m23240a(i, zzgm.m23782a(bArr, a, i5));
                    }
                    return a + i5;
                } else {
                    throw zzig.m23525b();
                }
            } else if (i4 == 3) {
                zzkq b2 = zzkq.m23235b();
                int i6 = (i & (-8)) | 4;
                int i7 = 0;
                while (true) {
                    if (i2 >= i3) {
                        break;
                    }
                    int a2 = m23800a(bArr, i2, zzglVar);
                    int i8 = zzglVar.f20511a;
                    if (i8 == i6) {
                        i7 = i8;
                        i2 = a2;
                        break;
                    }
                    i7 = i8;
                    i2 = m23806a(i8, bArr, a2, i3, b2, zzglVar);
                }
                if (i2 > i3 || i7 != i6) {
                    throw zzig.m23519h();
                }
                zzkqVar.m23240a(i, b2);
                return i2;
            } else if (i4 == 5) {
                zzkqVar.m23240a(i, Integer.valueOf(m23801a(bArr, i2)));
                return i2 + 4;
            } else {
                throw zzig.m23522e();
            }
        } else {
            throw zzig.m23522e();
        }
    }

    /* renamed from: a */
    public static int m23808a(int i, byte[] bArr, int i2, int i3, zzgl zzglVar) throws zzig {
        if ((i >>> 3) != 0) {
            int i4 = i & 7;
            if (i4 == 0) {
                return m23797b(bArr, i2, zzglVar);
            }
            if (i4 == 1) {
                return i2 + 8;
            }
            if (i4 == 2) {
                return m23800a(bArr, i2, zzglVar) + zzglVar.f20511a;
            }
            if (i4 == 3) {
                int i5 = (i & (-8)) | 4;
                int i6 = 0;
                while (i2 < i3) {
                    i2 = m23800a(bArr, i2, zzglVar);
                    i6 = zzglVar.f20511a;
                    if (i6 == i5) {
                        break;
                    }
                    i2 = m23808a(i6, bArr, i2, i3, zzglVar);
                }
                if (i2 <= i3 && i6 == i5) {
                    return i2;
                }
                throw zzig.m23519h();
            } else if (i4 == 5) {
                return i2 + 4;
            } else {
                throw zzig.m23522e();
            }
        } else {
            throw zzig.m23522e();
        }
    }
}
