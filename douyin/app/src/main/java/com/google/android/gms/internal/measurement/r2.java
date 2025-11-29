package com.google.android.gms.internal.measurement;

import java.io.IOException;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlinx.coroutines.scheduling.m;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public final class r2 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(byte[] bArr, int i, u2 u2Var) {
        int i2 = i + 1;
        byte b2 = bArr[i];
        if (b2 < 0) {
            return a(b2, bArr, i2, u2Var);
        }
        u2Var.f6328a = b2;
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(byte[] bArr, int i, u2 u2Var) {
        byte b2;
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            u2Var.f6329b = j;
            return i2;
        }
        int i3 = i2 + 1;
        byte b3 = bArr[i2];
        long j2 = (j & 127) | ((b3 & ByteCompanionObject.MAX_VALUE) << 7);
        int i4 = 7;
        while (b3 < 0) {
            i3++;
            i4 += 7;
            j2 |= (b2 & ByteCompanionObject.MAX_VALUE) << i4;
            b3 = bArr[i3];
        }
        u2Var.f6329b = j2;
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static double c(byte[] bArr, int i) {
        return Double.longBitsToDouble(b(bArr, i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static float d(byte[] bArr, int i) {
        return Float.intBitsToFloat(a(bArr, i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int e(byte[] bArr, int i, u2 u2Var) throws zzfo {
        int a2 = a(bArr, i, u2Var);
        int i2 = u2Var.f6328a;
        if (i2 < 0) {
            throw zzfo.b();
        } else if (i2 > bArr.length - a2) {
            throw zzfo.a();
        } else if (i2 == 0) {
            u2Var.f6330c = zzdu.zza;
            return a2;
        } else {
            u2Var.f6330c = zzdu.zza(bArr, a2, i2);
            return a2 + i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int c(byte[] bArr, int i, u2 u2Var) throws zzfo {
        int a2 = a(bArr, i, u2Var);
        int i2 = u2Var.f6328a;
        if (i2 < 0) {
            throw zzfo.b();
        } else if (i2 == 0) {
            u2Var.f6330c = "";
            return a2;
        } else {
            u2Var.f6330c = new String(bArr, a2, i2, f4.f6199a);
            return a2 + i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int d(byte[] bArr, int i, u2 u2Var) throws zzfo {
        int a2 = a(bArr, i, u2Var);
        int i2 = u2Var.f6328a;
        if (i2 < 0) {
            throw zzfo.b();
        } else if (i2 == 0) {
            u2Var.f6330c = "";
            return a2;
        } else {
            u2Var.f6330c = c7.b(bArr, a2, i2);
            return a2 + i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(int i, byte[] bArr, int i2, u2 u2Var) {
        int i3 = i & m.f10251c;
        int i4 = i2 + 1;
        byte b2 = bArr[i2];
        if (b2 >= 0) {
            u2Var.f6328a = i3 | (b2 << 7);
            return i4;
        }
        int i5 = i3 | ((b2 & ByteCompanionObject.MAX_VALUE) << 7);
        int i6 = i4 + 1;
        byte b3 = bArr[i4];
        if (b3 >= 0) {
            u2Var.f6328a = i5 | (b3 << 14);
            return i6;
        }
        int i7 = i5 | ((b3 & ByteCompanionObject.MAX_VALUE) << 14);
        int i8 = i6 + 1;
        byte b4 = bArr[i6];
        if (b4 >= 0) {
            u2Var.f6328a = i7 | (b4 << 21);
            return i8;
        }
        int i9 = i7 | ((b4 & ByteCompanionObject.MAX_VALUE) << 21);
        int i10 = i8 + 1;
        byte b5 = bArr[i8];
        if (b5 >= 0) {
            u2Var.f6328a = i9 | (b5 << 28);
            return i10;
        }
        int i11 = i9 | ((b5 & ByteCompanionObject.MAX_VALUE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                u2Var.f6328a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long b(byte[] bArr, int i) {
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(b6 b6Var, byte[] bArr, int i, int i2, u2 u2Var) throws IOException {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = a(i4, bArr, i3, u2Var);
            i4 = u2Var.f6328a;
        }
        if (i4 < 0 || i4 > i2 - i3) {
            throw zzfo.a();
        }
        Object zza = b6Var.zza();
        int i5 = i4 + i3;
        b6Var.a(zza, bArr, i3, i5, u2Var);
        b6Var.c(zza);
        u2Var.f6330c = zza;
        return i5;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(b6 b6Var, byte[] bArr, int i, int i2, int i3, u2 u2Var) throws IOException {
        p5 p5Var = (p5) b6Var;
        Object zza = p5Var.zza();
        int a2 = p5Var.a((p5) zza, bArr, i, i2, i3, u2Var);
        p5Var.c((p5) zza);
        u2Var.f6330c = zza;
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(int i, byte[] bArr, int i2, int i3, l4<?> l4Var, u2 u2Var) {
        g4 g4Var = (g4) l4Var;
        int a2 = a(bArr, i2, u2Var);
        g4Var.a(u2Var.f6328a);
        while (a2 < i3) {
            int a3 = a(bArr, a2, u2Var);
            if (i != u2Var.f6328a) {
                break;
            }
            a2 = a(bArr, a3, u2Var);
            g4Var.a(u2Var.f6328a);
        }
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(byte[] bArr, int i, l4<?> l4Var, u2 u2Var) throws IOException {
        g4 g4Var = (g4) l4Var;
        int a2 = a(bArr, i, u2Var);
        int i2 = u2Var.f6328a + a2;
        while (a2 < i2) {
            a2 = a(bArr, a2, u2Var);
            g4Var.a(u2Var.f6328a);
        }
        if (a2 == i2) {
            return a2;
        }
        throw zzfo.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(b6<?> b6Var, int i, byte[] bArr, int i2, int i3, l4<?> l4Var, u2 u2Var) throws IOException {
        int a2 = a(b6Var, bArr, i2, i3, u2Var);
        l4Var.add(u2Var.f6330c);
        while (a2 < i3) {
            int a3 = a(bArr, a2, u2Var);
            if (i != u2Var.f6328a) {
                break;
            }
            a2 = a(b6Var, bArr, a3, i3, u2Var);
            l4Var.add(u2Var.f6330c);
        }
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(int i, byte[] bArr, int i2, int i3, v6 v6Var, u2 u2Var) throws zzfo {
        if ((i >>> 3) != 0) {
            int i4 = i & 7;
            if (i4 == 0) {
                int b2 = b(bArr, i2, u2Var);
                v6Var.a(i, Long.valueOf(u2Var.f6329b));
                return b2;
            } else if (i4 == 1) {
                v6Var.a(i, Long.valueOf(b(bArr, i2)));
                return i2 + 8;
            } else if (i4 == 2) {
                int a2 = a(bArr, i2, u2Var);
                int i5 = u2Var.f6328a;
                if (i5 < 0) {
                    throw zzfo.b();
                } else if (i5 <= bArr.length - a2) {
                    if (i5 == 0) {
                        v6Var.a(i, zzdu.zza);
                    } else {
                        v6Var.a(i, zzdu.zza(bArr, a2, i5));
                    }
                    return a2 + i5;
                } else {
                    throw zzfo.a();
                }
            } else if (i4 == 3) {
                v6 e = v6.e();
                int i6 = (i & (-8)) | 4;
                int i7 = 0;
                while (true) {
                    if (i2 >= i3) {
                        break;
                    }
                    int a3 = a(bArr, i2, u2Var);
                    int i8 = u2Var.f6328a;
                    i7 = i8;
                    if (i8 == i6) {
                        i2 = a3;
                        break;
                    }
                    int a4 = a(i7, bArr, a3, i3, e, u2Var);
                    i7 = i8;
                    i2 = a4;
                }
                if (i2 > i3 || i7 != i6) {
                    throw zzfo.g();
                }
                v6Var.a(i, e);
                return i2;
            } else if (i4 == 5) {
                v6Var.a(i, Integer.valueOf(a(bArr, i2)));
                return i2 + 4;
            } else {
                throw zzfo.d();
            }
        } else {
            throw zzfo.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(int i, byte[] bArr, int i2, int i3, u2 u2Var) throws zzfo {
        if ((i >>> 3) != 0) {
            int i4 = i & 7;
            if (i4 == 0) {
                return b(bArr, i2, u2Var);
            }
            if (i4 == 1) {
                return i2 + 8;
            }
            if (i4 == 2) {
                return a(bArr, i2, u2Var) + u2Var.f6328a;
            }
            if (i4 == 3) {
                int i5 = (i & (-8)) | 4;
                int i6 = 0;
                while (i2 < i3) {
                    i2 = a(bArr, i2, u2Var);
                    i6 = u2Var.f6328a;
                    if (i6 == i5) {
                        break;
                    }
                    i2 = a(i6, bArr, i2, i3, u2Var);
                }
                if (i2 <= i3 && i6 == i5) {
                    return i2;
                }
                throw zzfo.g();
            } else if (i4 == 5) {
                return i2 + 4;
            } else {
                throw zzfo.d();
            }
        } else {
            throw zzfo.d();
        }
    }
}
