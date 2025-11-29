package p466i.p467e0;

import p426f.C7487r;
import p426f.p440x.p442c.C7603l;
import p466i.C7949f;
import p466i.C7955i;

/* renamed from: i.e0.b */
/* loaded from: classes2.dex */
public final class C7947b {

    /* renamed from: a */
    private static final char[] f31109a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a */
    public static final /* synthetic */ int m697a(byte[] bArr, int i) {
        return m695c(bArr, i);
    }

    /* renamed from: b */
    public static final /* synthetic */ int m696b(char c) {
        return m693e(c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:232:0x0068, code lost:
        return -1;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int m695c(byte[] bArr, int i) {
        int i2;
        int length = bArr.length;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        loop0: while (i3 < length) {
            byte b = bArr[i3];
            if (b >= 0) {
                int i6 = i5 + 1;
                if (i5 == i) {
                    return i4;
                }
                if (b != 10 && b != 13) {
                    if ((b >= 0 && 31 >= b) || (Byte.MAX_VALUE <= b && 159 >= b)) {
                        return -1;
                    }
                }
                if (b == 65533) {
                    return -1;
                }
                i4 += b < 65536 ? 1 : 2;
                i3++;
                while (true) {
                    i5 = i6;
                    if (i3 < length && bArr[i3] >= 0) {
                        int i7 = i3 + 1;
                        byte b2 = bArr[i3];
                        i6 = i5 + 1;
                        if (i5 == i) {
                            return i4;
                        }
                        if (b2 != 10 && b2 != 13) {
                            if ((b2 >= 0 && 31 >= b2) || (Byte.MAX_VALUE <= b2 && 159 >= b2)) {
                                break loop0;
                            }
                        }
                        if (b2 == 65533) {
                            break loop0;
                        }
                        i4 += b2 < 65536 ? 1 : 2;
                        i3 = i7;
                    }
                }
            } else {
                if ((b >> 5) == -2) {
                    int i8 = i3 + 1;
                    if (length <= i8) {
                        if (i5 != i) {
                            return -1;
                        }
                        return i4;
                    }
                    byte b3 = bArr[i3];
                    byte b4 = bArr[i8];
                    if (!((b4 & 192) == 128)) {
                        if (i5 != i) {
                            return -1;
                        }
                        return i4;
                    }
                    int i9 = (b4 ^ 3968) ^ (b3 << 6);
                    if (i9 < 128) {
                        if (i5 != i) {
                            return -1;
                        }
                        return i4;
                    }
                    i2 = i5 + 1;
                    if (i5 == i) {
                        return i4;
                    }
                    if (i9 != 10 && i9 != 13) {
                        if ((i9 >= 0 && 31 >= i9) || (127 <= i9 && 159 >= i9)) {
                            return -1;
                        }
                    }
                    if (i9 == 65533) {
                        return -1;
                    }
                    i4 += i9 < 65536 ? 1 : 2;
                    C7487r c7487r = C7487r.f29901a;
                    i3 += 2;
                } else if ((b >> 4) == -2) {
                    int i10 = i3 + 2;
                    if (length <= i10) {
                        if (i5 != i) {
                            return -1;
                        }
                        return i4;
                    }
                    byte b5 = bArr[i3];
                    byte b6 = bArr[i3 + 1];
                    if (!((b6 & 192) == 128)) {
                        if (i5 != i) {
                            return -1;
                        }
                        return i4;
                    }
                    byte b7 = bArr[i10];
                    if (!((b7 & 192) == 128)) {
                        if (i5 != i) {
                            return -1;
                        }
                        return i4;
                    }
                    int i11 = ((b7 ^ (-123008)) ^ (b6 << 6)) ^ (b5 << 12);
                    if (i11 < 2048) {
                        if (i5 != i) {
                            return -1;
                        }
                        return i4;
                    } else if (55296 <= i11 && 57343 >= i11) {
                        if (i5 != i) {
                            return -1;
                        }
                        return i4;
                    } else {
                        i2 = i5 + 1;
                        if (i5 == i) {
                            return i4;
                        }
                        if (i11 != 10 && i11 != 13) {
                            if ((i11 >= 0 && 31 >= i11) || (127 <= i11 && 159 >= i11)) {
                                return -1;
                            }
                        }
                        if (i11 == 65533) {
                            return -1;
                        }
                        i4 += i11 < 65536 ? 1 : 2;
                        C7487r c7487r2 = C7487r.f29901a;
                        i3 += 3;
                    }
                } else if ((b >> 3) != -2) {
                    if (i5 != i) {
                        return -1;
                    }
                    return i4;
                } else {
                    int i12 = i3 + 3;
                    if (length <= i12) {
                        if (i5 != i) {
                            return -1;
                        }
                        return i4;
                    }
                    byte b8 = bArr[i3];
                    byte b9 = bArr[i3 + 1];
                    if (!((b9 & 192) == 128)) {
                        if (i5 != i) {
                            return -1;
                        }
                        return i4;
                    }
                    byte b10 = bArr[i3 + 2];
                    if (!((b10 & 192) == 128)) {
                        if (i5 != i) {
                            return -1;
                        }
                        return i4;
                    }
                    byte b11 = bArr[i12];
                    if (!((b11 & 192) == 128)) {
                        if (i5 != i) {
                            return -1;
                        }
                        return i4;
                    }
                    int i13 = (((b11 ^ 3678080) ^ (b10 << 6)) ^ (b9 << 12)) ^ (b8 << 18);
                    if (i13 > 1114111) {
                        if (i5 != i) {
                            return -1;
                        }
                        return i4;
                    } else if (55296 <= i13 && 57343 >= i13) {
                        if (i5 != i) {
                            return -1;
                        }
                        return i4;
                    } else if (i13 < 65536) {
                        if (i5 != i) {
                            return -1;
                        }
                        return i4;
                    } else {
                        i2 = i5 + 1;
                        if (i5 == i) {
                            return i4;
                        }
                        if (i13 != 10 && i13 != 13) {
                            if ((i13 >= 0 && 31 >= i13) || (127 <= i13 && 159 >= i13)) {
                                return -1;
                            }
                        }
                        if (i13 == 65533) {
                            return -1;
                        }
                        i4 += i13 < 65536 ? 1 : 2;
                        C7487r c7487r3 = C7487r.f29901a;
                        i3 += 4;
                    }
                }
                i5 = i2;
            }
        }
        return i4;
    }

    /* renamed from: d */
    public static final void m694d(C7955i c7955i, C7949f c7949f, int i, int i2) {
        C7603l.m1980e(c7955i, "$this$commonWrite");
        C7603l.m1980e(c7949f, "buffer");
        c7949f.write(c7955i.m643e(), i, i2);
    }

    /* renamed from: e */
    public static final int m693e(char c) {
        if ('0' <= c && '9' >= c) {
            return c - '0';
        }
        char c2 = 'a';
        if ('a' > c || 'f' < c) {
            c2 = 'A';
            if ('A' > c || 'F' < c) {
                throw new IllegalArgumentException("Unexpected hex digit: " + c);
            }
        }
        return (c - c2) + 10;
    }

    /* renamed from: f */
    public static final char[] m692f() {
        return f31109a;
    }
}
