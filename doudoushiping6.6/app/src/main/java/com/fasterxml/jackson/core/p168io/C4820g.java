package com.fasterxml.jackson.core.p168io;

import com.one.cucumber.constants.AbstractC8888a;
import com.tomatolive.library.utils.ConstantUtils;

/* renamed from: com.fasterxml.jackson.core.io.g */
/* loaded from: classes4.dex */
public final class C4820g {

    /* renamed from: c */
    private static int f14400c = 1000000;

    /* renamed from: d */
    private static int f14401d = 1000000000;

    /* renamed from: e */
    private static long f14402e = 1000000000;

    /* renamed from: f */
    private static long f14403f = -2147483648L;

    /* renamed from: g */
    private static long f14404g = 2147483647L;

    /* renamed from: i */
    private static final String[] f14406i;

    /* renamed from: j */
    private static final String[] f14407j;

    /* renamed from: a */
    static final String f14398a = String.valueOf(Integer.MIN_VALUE);

    /* renamed from: b */
    static final String f14399b = String.valueOf(Long.MIN_VALUE);

    /* renamed from: h */
    private static final int[] f14405h = new int[1000];

    static {
        int i = 0;
        int i2 = 0;
        while (i < 10) {
            int i3 = i2;
            int i4 = 0;
            while (i4 < 10) {
                int i5 = i3;
                for (int i6 = 0; i6 < 10; i6++) {
                    i5++;
                    f14405h[i5] = ((i + 48) << 16) | ((i4 + 48) << 8) | (i6 + 48);
                }
                i4++;
                i3 = i5;
            }
            i++;
            i2 = i3;
        }
        f14406i = new String[]{"0", "1", "2", "3", "4", "5", AbstractC8888a.f28876f, "7", AbstractC8888a.f28878h, AbstractC8888a.f28879i, "10"};
        f14407j = new String[]{"-1", ConstantUtils.BAN_MSG, "-3", "-4", "-5", "-6", "-7", "-8", "-9", "-10"};
    }

    /* renamed from: a */
    public static int m54064a(int i, char[] cArr, int i2) {
        int i3;
        if (i < 0) {
            if (i == Integer.MIN_VALUE) {
                return m54053b(cArr, i2);
            }
            i2++;
            cArr[i2] = '-';
            i = -i;
        }
        if (i >= f14400c) {
            int i4 = f14401d;
            if (i >= i4) {
                int i5 = i - i4;
                if (i5 >= i4) {
                    i5 -= i4;
                    i3 = i2 + 1;
                    cArr[i2] = '2';
                } else {
                    i3 = i2 + 1;
                    cArr[i2] = '1';
                }
                return m54051c(i5, cArr, i3);
            }
            int i6 = i / 1000;
            int i7 = i6 / 1000;
            return m54047e(i - (i6 * 1000), cArr, m54047e(i6 - (i7 * 1000), cArr, m54049d(i7, cArr, i2)));
        } else if (i >= 1000) {
            int i8 = i / 1000;
            return m54047e(i - (i8 * 1000), cArr, m54049d(i8, cArr, i2));
        } else if (i >= 10) {
            return m54049d(i, cArr, i2);
        } else {
            cArr[i2] = (char) (i + 48);
            return i2 + 1;
        }
    }

    /* renamed from: a */
    public static int m54065a(int i, byte[] bArr, int i2) {
        int i3;
        if (i < 0) {
            if (i == Integer.MIN_VALUE) {
                return m54054b(bArr, i2);
            }
            i2++;
            bArr[i2] = 45;
            i = -i;
        }
        if (i >= f14400c) {
            int i4 = f14401d;
            if (i >= i4) {
                int i5 = i - i4;
                if (i5 >= i4) {
                    i5 -= i4;
                    i3 = i2 + 1;
                    bArr[i2] = 50;
                } else {
                    i3 = i2 + 1;
                    bArr[i2] = 49;
                }
                return m54052c(i5, bArr, i3);
            }
            int i6 = i / 1000;
            int i7 = i6 / 1000;
            return m54048e(i - (i6 * 1000), bArr, m54048e(i6 - (i7 * 1000), bArr, m54050d(i7, bArr, i2)));
        } else if (i >= 1000) {
            int i8 = i / 1000;
            return m54048e(i - (i8 * 1000), bArr, m54050d(i8, bArr, i2));
        } else if (i >= 10) {
            return m54050d(i, bArr, i2);
        } else {
            int i9 = i2 + 1;
            bArr[i2] = (byte) (i + 48);
            return i9;
        }
    }

    /* renamed from: a */
    public static int m54061a(long j, char[] cArr, int i) {
        int i2;
        if (j < 0) {
            if (j > f14403f) {
                return m54064a((int) j, cArr, i);
            }
            if (j == Long.MIN_VALUE) {
                return m54058a(cArr, i);
            }
            i++;
            cArr[i] = '-';
            j = -j;
        } else if (j <= f14404g) {
            return m54064a((int) j, cArr, i);
        }
        long j2 = f14402e;
        long j3 = j / j2;
        long j4 = j - (j3 * j2);
        if (j3 < j2) {
            i2 = m54055b((int) j3, cArr, i);
        } else {
            long j5 = j3 / j2;
            int d = m54049d((int) j5, cArr, i);
            i2 = m54051c((int) (j3 - (j2 * j5)), cArr, d);
        }
        return m54051c((int) j4, cArr, i2);
    }

    /* renamed from: a */
    public static int m54062a(long j, byte[] bArr, int i) {
        int i2;
        if (j < 0) {
            if (j > f14403f) {
                return m54065a((int) j, bArr, i);
            }
            if (j == Long.MIN_VALUE) {
                return m54060a(bArr, i);
            }
            i++;
            bArr[i] = 45;
            j = -j;
        } else if (j <= f14404g) {
            return m54065a((int) j, bArr, i);
        }
        long j2 = f14402e;
        long j3 = j / j2;
        long j4 = j - (j3 * j2);
        if (j3 < j2) {
            i2 = m54056b((int) j3, bArr, i);
        } else {
            long j5 = j3 / j2;
            int d = m54050d((int) j5, bArr, i);
            i2 = m54052c((int) (j3 - (j2 * j5)), bArr, d);
        }
        return m54052c((int) j4, bArr, i2);
    }

    /* renamed from: a */
    public static String m54066a(int i) {
        String[] strArr = f14406i;
        if (i < strArr.length) {
            if (i >= 0) {
                return strArr[i];
            }
            int i2 = (-i) - 1;
            String[] strArr2 = f14407j;
            if (i2 < strArr2.length) {
                return strArr2[i2];
            }
        }
        return Integer.toString(i);
    }

    /* renamed from: a */
    public static String m54063a(long j) {
        if (j > 2147483647L || j < -2147483648L) {
            return Long.toString(j);
        }
        return m54066a((int) j);
    }

    /* renamed from: a */
    public static String m54068a(double d) {
        return Double.toString(d);
    }

    /* renamed from: a */
    public static String m54067a(float f) {
        return Float.toString(f);
    }

    /* renamed from: b */
    private static int m54055b(int i, char[] cArr, int i2) {
        if (i >= f14400c) {
            int i3 = i / 1000;
            int i4 = i - (i3 * 1000);
            int i5 = i3 / 1000;
            int d = m54049d(i5, cArr, i2);
            int[] iArr = f14405h;
            int i6 = iArr[i3 - (i5 * 1000)];
            int i7 = d + 1;
            cArr[d] = (char) (i6 >> 16);
            int i8 = i7 + 1;
            cArr[i7] = (char) ((i6 >> 8) & 127);
            int i9 = i8 + 1;
            cArr[i8] = (char) (i6 & 127);
            int i10 = iArr[i4];
            int i11 = i9 + 1;
            cArr[i9] = (char) (i10 >> 16);
            int i12 = i11 + 1;
            cArr[i11] = (char) ((i10 >> 8) & 127);
            int i13 = i12 + 1;
            cArr[i12] = (char) (i10 & 127);
            return i13;
        } else if (i < 1000) {
            return m54049d(i, cArr, i2);
        } else {
            int i14 = i / 1000;
            return m54057a(cArr, i2, i14, i - (i14 * 1000));
        }
    }

    /* renamed from: c */
    private static int m54051c(int i, char[] cArr, int i2) {
        int i3 = i / 1000;
        int i4 = i - (i3 * 1000);
        int i5 = i3 / 1000;
        int[] iArr = f14405h;
        int i6 = iArr[i5];
        int i7 = i2 + 1;
        cArr[i2] = (char) (i6 >> 16);
        int i8 = i7 + 1;
        cArr[i7] = (char) ((i6 >> 8) & 127);
        int i9 = i8 + 1;
        cArr[i8] = (char) (i6 & 127);
        int i10 = iArr[i3 - (i5 * 1000)];
        int i11 = i9 + 1;
        cArr[i9] = (char) (i10 >> 16);
        int i12 = i11 + 1;
        cArr[i11] = (char) ((i10 >> 8) & 127);
        int i13 = i12 + 1;
        cArr[i12] = (char) (i10 & 127);
        int i14 = iArr[i4];
        int i15 = i13 + 1;
        cArr[i13] = (char) (i14 >> 16);
        int i16 = i15 + 1;
        cArr[i15] = (char) ((i14 >> 8) & 127);
        int i17 = i16 + 1;
        cArr[i16] = (char) (i14 & 127);
        return i17;
    }

    /* renamed from: b */
    private static int m54056b(int i, byte[] bArr, int i2) {
        if (i >= f14400c) {
            int i3 = i / 1000;
            int i4 = i - (i3 * 1000);
            int i5 = i3 / 1000;
            int d = m54050d(i5, bArr, i2);
            int[] iArr = f14405h;
            int i6 = iArr[i3 - (i5 * 1000)];
            int i7 = d + 1;
            bArr[d] = (byte) (i6 >> 16);
            int i8 = i7 + 1;
            bArr[i7] = (byte) (i6 >> 8);
            int i9 = i8 + 1;
            bArr[i8] = (byte) i6;
            int i10 = iArr[i4];
            int i11 = i9 + 1;
            bArr[i9] = (byte) (i10 >> 16);
            int i12 = i11 + 1;
            bArr[i11] = (byte) (i10 >> 8);
            int i13 = i12 + 1;
            bArr[i12] = (byte) i10;
            return i13;
        } else if (i < 1000) {
            return m54050d(i, bArr, i2);
        } else {
            int i14 = i / 1000;
            return m54059a(bArr, i2, i14, i - (i14 * 1000));
        }
    }

    /* renamed from: c */
    private static int m54052c(int i, byte[] bArr, int i2) {
        int i3 = i / 1000;
        int i4 = i - (i3 * 1000);
        int i5 = i3 / 1000;
        int i6 = i3 - (i5 * 1000);
        int[] iArr = f14405h;
        int i7 = iArr[i5];
        int i8 = i2 + 1;
        bArr[i2] = (byte) (i7 >> 16);
        int i9 = i8 + 1;
        bArr[i8] = (byte) (i7 >> 8);
        int i10 = i9 + 1;
        bArr[i9] = (byte) i7;
        int i11 = iArr[i6];
        int i12 = i10 + 1;
        bArr[i10] = (byte) (i11 >> 16);
        int i13 = i12 + 1;
        bArr[i12] = (byte) (i11 >> 8);
        int i14 = i13 + 1;
        bArr[i13] = (byte) i11;
        int i15 = iArr[i4];
        int i16 = i14 + 1;
        bArr[i14] = (byte) (i15 >> 16);
        int i17 = i16 + 1;
        bArr[i16] = (byte) (i15 >> 8);
        int i18 = i17 + 1;
        bArr[i17] = (byte) i15;
        return i18;
    }

    /* renamed from: a */
    private static int m54057a(char[] cArr, int i, int i2, int i3) {
        int i4 = f14405h[i2];
        if (i2 > 9) {
            if (i2 > 99) {
                i++;
                cArr[i] = (char) (i4 >> 16);
            }
            i++;
            cArr[i] = (char) ((i4 >> 8) & 127);
        }
        int i5 = i + 1;
        cArr[i] = (char) (i4 & 127);
        int i6 = f14405h[i3];
        int i7 = i5 + 1;
        cArr[i5] = (char) (i6 >> 16);
        int i8 = i7 + 1;
        cArr[i7] = (char) ((i6 >> 8) & 127);
        int i9 = i8 + 1;
        cArr[i8] = (char) (i6 & 127);
        return i9;
    }

    /* renamed from: a */
    private static int m54059a(byte[] bArr, int i, int i2, int i3) {
        int i4 = f14405h[i2];
        if (i2 > 9) {
            if (i2 > 99) {
                i++;
                bArr[i] = (byte) (i4 >> 16);
            }
            i++;
            bArr[i] = (byte) (i4 >> 8);
        }
        int i5 = i + 1;
        bArr[i] = (byte) i4;
        int i6 = f14405h[i3];
        int i7 = i5 + 1;
        bArr[i5] = (byte) (i6 >> 16);
        int i8 = i7 + 1;
        bArr[i7] = (byte) (i6 >> 8);
        int i9 = i8 + 1;
        bArr[i8] = (byte) i6;
        return i9;
    }

    /* renamed from: d */
    private static int m54049d(int i, char[] cArr, int i2) {
        int i3;
        int i4 = f14405h[i];
        if (i > 9) {
            if (i > 99) {
                i3 = i2 + 1;
                cArr[i2] = (char) (i4 >> 16);
            } else {
                i3 = i2;
            }
            i2 = i3 + 1;
            cArr[i3] = (char) ((i4 >> 8) & 127);
        }
        int i5 = i2 + 1;
        cArr[i2] = (char) (i4 & 127);
        return i5;
    }

    /* renamed from: d */
    private static int m54050d(int i, byte[] bArr, int i2) {
        int i3;
        int i4 = f14405h[i];
        if (i > 9) {
            if (i > 99) {
                i3 = i2 + 1;
                bArr[i2] = (byte) (i4 >> 16);
            } else {
                i3 = i2;
            }
            i2 = i3 + 1;
            bArr[i3] = (byte) (i4 >> 8);
        }
        int i5 = i2 + 1;
        bArr[i2] = (byte) i4;
        return i5;
    }

    /* renamed from: e */
    private static int m54047e(int i, char[] cArr, int i2) {
        int i3 = f14405h[i];
        int i4 = i2 + 1;
        cArr[i2] = (char) (i3 >> 16);
        int i5 = i4 + 1;
        cArr[i4] = (char) ((i3 >> 8) & 127);
        int i6 = i5 + 1;
        cArr[i5] = (char) (i3 & 127);
        return i6;
    }

    /* renamed from: e */
    private static int m54048e(int i, byte[] bArr, int i2) {
        int i3 = f14405h[i];
        int i4 = i2 + 1;
        bArr[i2] = (byte) (i3 >> 16);
        int i5 = i4 + 1;
        bArr[i4] = (byte) (i3 >> 8);
        int i6 = i5 + 1;
        bArr[i5] = (byte) i3;
        return i6;
    }

    /* renamed from: a */
    private static int m54058a(char[] cArr, int i) {
        int length = f14399b.length();
        f14399b.getChars(0, length, cArr, i);
        return i + length;
    }

    /* renamed from: a */
    private static int m54060a(byte[] bArr, int i) {
        int length = f14399b.length();
        for (int i2 = 0; i2 < length; i2++) {
            i++;
            bArr[i] = (byte) f14399b.charAt(i2);
        }
        return i;
    }

    /* renamed from: b */
    private static int m54053b(char[] cArr, int i) {
        int length = f14398a.length();
        f14398a.getChars(0, length, cArr, i);
        return i + length;
    }

    /* renamed from: b */
    private static int m54054b(byte[] bArr, int i) {
        int length = f14398a.length();
        for (int i2 = 0; i2 < length; i2++) {
            i++;
            bArr[i] = (byte) f14398a.charAt(i2);
        }
        return i;
    }
}
