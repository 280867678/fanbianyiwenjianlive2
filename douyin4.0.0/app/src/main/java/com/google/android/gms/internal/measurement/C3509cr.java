package com.google.android.gms.internal.measurement;

import java.io.IOException;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlinx.coroutines.scheduling.C7427n;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.cr */
/* loaded from: classes.dex */
public final class C3509cr {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m20693a(byte[] bArr, int i, C3512cu cuVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return m20698a(b, bArr, i2, cuVar);
        }
        cuVar.f22067a = b;
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m20698a(int i, byte[] bArr, int i2, C3512cu cuVar) {
        int i3 = i & C7427n.f36217c;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            cuVar.f22067a = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & ByteCompanionObject.MAX_VALUE) << 7);
        int i6 = i4 + 1;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            cuVar.f22067a = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & ByteCompanionObject.MAX_VALUE) << 14);
        int i8 = i6 + 1;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            cuVar.f22067a = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & ByteCompanionObject.MAX_VALUE) << 21);
        int i10 = i8 + 1;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            cuVar.f22067a = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & ByteCompanionObject.MAX_VALUE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                cuVar.f22067a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m20690b(byte[] bArr, int i, C3512cu cuVar) {
        byte b;
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            cuVar.f22068b = j;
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
        cuVar.f22068b = j2;
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m20694a(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static long m20691b(byte[] bArr, int i) {
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static double m20689c(byte[] bArr, int i) {
        return Double.longBitsToDouble(m20691b(bArr, i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static float m20687d(byte[] bArr, int i) {
        return Float.intBitsToFloat(m20694a(bArr, i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static int m20688c(byte[] bArr, int i, C3512cu cuVar) throws zzfo {
        int a = m20693a(bArr, i, cuVar);
        int i2 = cuVar.f22067a;
        if (i2 < 0) {
            throw zzfo.m19190b();
        } else if (i2 == 0) {
            cuVar.f22069c = "";
            return a;
        } else {
            cuVar.f22069c = new String(bArr, a, i2, C3558ef.f22152a);
            return a + i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static int m20686d(byte[] bArr, int i, C3512cu cuVar) throws zzfo {
        int a = m20693a(bArr, i, cuVar);
        int i2 = cuVar.f22067a;
        if (i2 < 0) {
            throw zzfo.m19190b();
        } else if (i2 == 0) {
            cuVar.f22069c = "";
            return a;
        } else {
            cuVar.f22069c = C3640hc.m20176b(bArr, a, i2);
            return a + i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static int m20685e(byte[] bArr, int i, C3512cu cuVar) throws zzfo {
        int a = m20693a(bArr, i, cuVar);
        int i2 = cuVar.f22067a;
        if (i2 < 0) {
            throw zzfo.m19190b();
        } else if (i2 > bArr.length - a) {
            throw zzfo.m19191a();
        } else if (i2 == 0) {
            cuVar.f22069c = zzdu.zza;
            return a;
        } else {
            cuVar.f22069c = zzdu.zza(bArr, a, i2);
            return a + i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m20695a(AbstractC3608gb gbVar, byte[] bArr, int i, int i2, C3512cu cuVar) throws IOException {
        int i3;
        int i4 = i + 1;
        int i5 = bArr[i];
        if (i5 < 0) {
            int a = m20698a(i5, bArr, i4, cuVar);
            i5 = cuVar.f22067a;
            i3 = a;
        } else {
            i3 = i4;
        }
        if (i5 < 0 || i5 > i2 - i3) {
            throw zzfo.m19191a();
        }
        Object a2 = gbVar.mo20412a();
        int i6 = i5 + i3;
        gbVar.mo20407a(a2, bArr, i3, i6, cuVar);
        gbVar.mo20404c(a2);
        cuVar.f22069c = a2;
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m20696a(AbstractC3608gb gbVar, byte[] bArr, int i, int i2, int i3, C3512cu cuVar) throws IOException {
        C3595fp fpVar = (C3595fp) gbVar;
        Object a = fpVar.mo20412a();
        int a2 = fpVar.m20452a((C3595fp) a, bArr, i, i2, i3, cuVar);
        fpVar.mo20404c((C3595fp) a);
        cuVar.f22069c = a;
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m20700a(int i, byte[] bArr, int i2, int i3, AbstractC3564el<?> elVar, C3512cu cuVar) {
        C3559eg egVar = (C3559eg) elVar;
        int a = m20693a(bArr, i2, cuVar);
        egVar.m20534d(cuVar.f22067a);
        while (a < i3) {
            int a2 = m20693a(bArr, a, cuVar);
            if (i != cuVar.f22067a) {
                break;
            }
            a = m20693a(bArr, a2, cuVar);
            egVar.m20534d(cuVar.f22067a);
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m20692a(byte[] bArr, int i, AbstractC3564el<?> elVar, C3512cu cuVar) throws IOException {
        C3559eg egVar = (C3559eg) elVar;
        int a = m20693a(bArr, i, cuVar);
        int i2 = cuVar.f22067a + a;
        while (a < i2) {
            a = m20693a(bArr, a, cuVar);
            egVar.m20534d(cuVar.f22067a);
        }
        if (a == i2) {
            return a;
        }
        throw zzfo.m19191a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m20697a(AbstractC3608gb<?> gbVar, int i, byte[] bArr, int i2, int i3, AbstractC3564el<?> elVar, C3512cu cuVar) throws IOException {
        int a = m20695a(gbVar, bArr, i2, i3, cuVar);
        elVar.add(cuVar.f22069c);
        while (a < i3) {
            int a2 = m20693a(bArr, a, cuVar);
            if (i != cuVar.f22067a) {
                break;
            }
            a = m20695a(gbVar, bArr, a2, i3, cuVar);
            elVar.add(cuVar.f22069c);
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m20699a(int i, byte[] bArr, int i2, int i3, C3628gv gvVar, C3512cu cuVar) throws zzfo {
        if ((i >>> 3) != 0) {
            int i4 = i & 7;
            if (i4 != 5) {
                switch (i4) {
                    case 0:
                        int b = m20690b(bArr, i2, cuVar);
                        gvVar.m20254a(i, Long.valueOf(cuVar.f22068b));
                        return b;
                    case 1:
                        gvVar.m20254a(i, Long.valueOf(m20691b(bArr, i2)));
                        return i2 + 8;
                    case 2:
                        int a = m20693a(bArr, i2, cuVar);
                        int i5 = cuVar.f22067a;
                        if (i5 < 0) {
                            throw zzfo.m19190b();
                        } else if (i5 <= bArr.length - a) {
                            if (i5 == 0) {
                                gvVar.m20254a(i, zzdu.zza);
                            } else {
                                gvVar.m20254a(i, zzdu.zza(bArr, a, i5));
                            }
                            return a + i5;
                        } else {
                            throw zzfo.m19191a();
                        }
                    case 3:
                        C3628gv b2 = C3628gv.m20249b();
                        int i6 = (i & (-8)) | 4;
                        int i7 = 0;
                        while (true) {
                            if (i2 < i3) {
                                int a2 = m20693a(bArr, i2, cuVar);
                                int i8 = cuVar.f22067a;
                                if (i8 != i6) {
                                    i7 = i8;
                                    i2 = m20699a(i8, bArr, a2, i3, b2, cuVar);
                                } else {
                                    i7 = i8;
                                    i2 = a2;
                                }
                            }
                        }
                        if (i2 > i3 || i7 != i6) {
                            throw zzfo.m19185g();
                        }
                        gvVar.m20254a(i, b2);
                        return i2;
                    default:
                        throw zzfo.m19188d();
                }
            } else {
                gvVar.m20254a(i, Integer.valueOf(m20694a(bArr, i2)));
                return i2 + 4;
            }
        } else {
            throw zzfo.m19188d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m20701a(int i, byte[] bArr, int i2, int i3, C3512cu cuVar) throws zzfo {
        if ((i >>> 3) != 0) {
            int i4 = i & 7;
            if (i4 == 5) {
                return i2 + 4;
            }
            switch (i4) {
                case 0:
                    return m20690b(bArr, i2, cuVar);
                case 1:
                    return i2 + 8;
                case 2:
                    return m20693a(bArr, i2, cuVar) + cuVar.f22067a;
                case 3:
                    int i5 = (i & (-8)) | 4;
                    int i6 = 0;
                    while (i2 < i3) {
                        i2 = m20693a(bArr, i2, cuVar);
                        i6 = cuVar.f22067a;
                        if (i6 != i5) {
                            i2 = m20701a(i6, bArr, i2, i3, cuVar);
                        } else if (i2 > i3 && i6 == i5) {
                            return i2;
                        } else {
                            throw zzfo.m19185g();
                        }
                    }
                    if (i2 > i3) {
                    }
                    throw zzfo.m19185g();
                default:
                    throw zzfo.m19188d();
            }
        } else {
            throw zzfo.m19188d();
        }
    }
}
