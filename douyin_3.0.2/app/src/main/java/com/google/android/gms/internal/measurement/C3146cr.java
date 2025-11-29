package com.google.android.gms.internal.measurement;

import java.io.IOException;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlinx.coroutines.scheduling.C6359n;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.cr */
/* loaded from: classes.dex */
public final class C3146cr {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m18108a(byte[] bArr, int i, C3149cu cuVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return m18113a(b, bArr, i2, cuVar);
        }
        cuVar.f20041a = b;
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m18113a(int i, byte[] bArr, int i2, C3149cu cuVar) {
        int i3 = i & C6359n.f32699c;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            cuVar.f20041a = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & ByteCompanionObject.MAX_VALUE) << 7);
        int i6 = i4 + 1;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            cuVar.f20041a = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & ByteCompanionObject.MAX_VALUE) << 14);
        int i8 = i6 + 1;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            cuVar.f20041a = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & ByteCompanionObject.MAX_VALUE) << 21);
        int i10 = i8 + 1;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            cuVar.f20041a = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & ByteCompanionObject.MAX_VALUE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                cuVar.f20041a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m18105b(byte[] bArr, int i, C3149cu cuVar) {
        byte b;
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            cuVar.f20042b = j;
            return i2;
        }
        int i3 = i2 + 1;
        byte b2 = bArr[i2];
        long j2 = (j & 127) | ((b2 & ByteCompanionObject.MAX_VALUE) << 7);
        int i4 = 7;
        while (b2 < 0) {
            i3++;
            i4 += 7;
            j2 |= (b & ByteCompanionObject.MAX_VALUE) << i4;
            b2 = bArr[i3];
        }
        cuVar.f20042b = j2;
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m18109a(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static long m18106b(byte[] bArr, int i) {
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static double m18104c(byte[] bArr, int i) {
        return Double.longBitsToDouble(m18106b(bArr, i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static float m18102d(byte[] bArr, int i) {
        return Float.intBitsToFloat(m18109a(bArr, i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static int m18103c(byte[] bArr, int i, C3149cu cuVar) throws zzfo {
        int a = m18108a(bArr, i, cuVar);
        int i2 = cuVar.f20041a;
        if (i2 < 0) {
            throw zzfo.m16605b();
        } else if (i2 == 0) {
            cuVar.f20043c = "";
            return a;
        } else {
            cuVar.f20043c = new String(bArr, a, i2, C3195ef.f20126a);
            return a + i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static int m18101d(byte[] bArr, int i, C3149cu cuVar) throws zzfo {
        int a = m18108a(bArr, i, cuVar);
        int i2 = cuVar.f20041a;
        if (i2 < 0) {
            throw zzfo.m16605b();
        } else if (i2 == 0) {
            cuVar.f20043c = "";
            return a;
        } else {
            cuVar.f20043c = C3277hc.m17591b(bArr, a, i2);
            return a + i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static int m18100e(byte[] bArr, int i, C3149cu cuVar) throws zzfo {
        int a = m18108a(bArr, i, cuVar);
        int i2 = cuVar.f20041a;
        if (i2 < 0) {
            throw zzfo.m16605b();
        } else if (i2 > bArr.length - a) {
            throw zzfo.m16606a();
        } else if (i2 == 0) {
            cuVar.f20043c = zzdu.zza;
            return a;
        } else {
            cuVar.f20043c = zzdu.zza(bArr, a, i2);
            return a + i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m18110a(AbstractC3245gb gbVar, byte[] bArr, int i, int i2, C3149cu cuVar) throws IOException {
        int i3;
        int i4 = i + 1;
        int i5 = bArr[i];
        if (i5 < 0) {
            int a = m18113a(i5, bArr, i4, cuVar);
            i5 = cuVar.f20041a;
            i3 = a;
        } else {
            i3 = i4;
        }
        if (i5 < 0 || i5 > i2 - i3) {
            throw zzfo.m16606a();
        }
        Object a2 = gbVar.mo17827a();
        int i6 = i5 + i3;
        gbVar.mo17822a(a2, bArr, i3, i6, cuVar);
        gbVar.mo17819c(a2);
        cuVar.f20043c = a2;
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m18111a(AbstractC3245gb gbVar, byte[] bArr, int i, int i2, int i3, C3149cu cuVar) throws IOException {
        C3232fp fpVar = (C3232fp) gbVar;
        Object a = fpVar.mo17827a();
        int a2 = fpVar.m17867a((C3232fp) a, bArr, i, i2, i3, cuVar);
        fpVar.mo17819c((C3232fp) a);
        cuVar.f20043c = a;
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m18115a(int i, byte[] bArr, int i2, int i3, AbstractC3201el<?> elVar, C3149cu cuVar) {
        C3196eg egVar = (C3196eg) elVar;
        int a = m18108a(bArr, i2, cuVar);
        egVar.m17949d(cuVar.f20041a);
        while (a < i3) {
            int a2 = m18108a(bArr, a, cuVar);
            if (i != cuVar.f20041a) {
                break;
            }
            a = m18108a(bArr, a2, cuVar);
            egVar.m17949d(cuVar.f20041a);
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m18107a(byte[] bArr, int i, AbstractC3201el<?> elVar, C3149cu cuVar) throws IOException {
        C3196eg egVar = (C3196eg) elVar;
        int a = m18108a(bArr, i, cuVar);
        int i2 = cuVar.f20041a + a;
        while (a < i2) {
            a = m18108a(bArr, a, cuVar);
            egVar.m17949d(cuVar.f20041a);
        }
        if (a == i2) {
            return a;
        }
        throw zzfo.m16606a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m18112a(AbstractC3245gb<?> gbVar, int i, byte[] bArr, int i2, int i3, AbstractC3201el<?> elVar, C3149cu cuVar) throws IOException {
        int a = m18110a(gbVar, bArr, i2, i3, cuVar);
        elVar.add(cuVar.f20043c);
        while (a < i3) {
            int a2 = m18108a(bArr, a, cuVar);
            if (i != cuVar.f20041a) {
                break;
            }
            a = m18110a(gbVar, bArr, a2, i3, cuVar);
            elVar.add(cuVar.f20043c);
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m18114a(int i, byte[] bArr, int i2, int i3, C3265gv gvVar, C3149cu cuVar) throws zzfo {
        if ((i >>> 3) != 0) {
            int i4 = i & 7;
            if (i4 != 5) {
                switch (i4) {
                    case 0:
                        int b = m18105b(bArr, i2, cuVar);
                        gvVar.m17669a(i, Long.valueOf(cuVar.f20042b));
                        return b;
                    case 1:
                        gvVar.m17669a(i, Long.valueOf(m18106b(bArr, i2)));
                        return i2 + 8;
                    case 2:
                        int a = m18108a(bArr, i2, cuVar);
                        int i5 = cuVar.f20041a;
                        if (i5 < 0) {
                            throw zzfo.m16605b();
                        } else if (i5 <= bArr.length - a) {
                            if (i5 == 0) {
                                gvVar.m17669a(i, zzdu.zza);
                            } else {
                                gvVar.m17669a(i, zzdu.zza(bArr, a, i5));
                            }
                            return a + i5;
                        } else {
                            throw zzfo.m16606a();
                        }
                    case 3:
                        C3265gv b2 = C3265gv.m17664b();
                        int i6 = (i & (-8)) | 4;
                        int i7 = 0;
                        while (true) {
                            if (i2 < i3) {
                                int a2 = m18108a(bArr, i2, cuVar);
                                int i8 = cuVar.f20041a;
                                if (i8 != i6) {
                                    i7 = i8;
                                    i2 = m18114a(i8, bArr, a2, i3, b2, cuVar);
                                } else {
                                    i7 = i8;
                                    i2 = a2;
                                }
                            }
                        }
                        if (i2 > i3 || i7 != i6) {
                            throw zzfo.m16600g();
                        }
                        gvVar.m17669a(i, b2);
                        return i2;
                    default:
                        throw zzfo.m16603d();
                }
            } else {
                gvVar.m17669a(i, Integer.valueOf(m18109a(bArr, i2)));
                return i2 + 4;
            }
        } else {
            throw zzfo.m16603d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m18116a(int i, byte[] bArr, int i2, int i3, C3149cu cuVar) throws zzfo {
        if ((i >>> 3) != 0) {
            int i4 = i & 7;
            if (i4 == 5) {
                return i2 + 4;
            }
            switch (i4) {
                case 0:
                    return m18105b(bArr, i2, cuVar);
                case 1:
                    return i2 + 8;
                case 2:
                    return m18108a(bArr, i2, cuVar) + cuVar.f20041a;
                case 3:
                    int i5 = (i & (-8)) | 4;
                    int i6 = 0;
                    while (i2 < i3) {
                        i2 = m18108a(bArr, i2, cuVar);
                        i6 = cuVar.f20041a;
                        if (i6 != i5) {
                            i2 = m18116a(i6, bArr, i2, i3, cuVar);
                        } else if (i2 > i3 && i6 == i5) {
                            return i2;
                        } else {
                            throw zzfo.m16600g();
                        }
                    }
                    if (i2 > i3) {
                    }
                    throw zzfo.m16600g();
                default:
                    throw zzfo.m16603d();
            }
        } else {
            throw zzfo.m16603d();
        }
    }
}
