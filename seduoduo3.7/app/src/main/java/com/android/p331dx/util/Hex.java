package com.android.p331dx.util;

/* renamed from: com.android.dx.util.Hex */
/* loaded from: classes.dex */
public final class Hex {
    /* renamed from: a */
    public static String m33314a(long j) {
        char[] cArr = new char[17];
        if (j < 0) {
            cArr[0] = '-';
            j = -j;
        } else {
            cArr[0] = '+';
        }
        for (int i = 0; i < 16; i++) {
            cArr[16 - i] = Character.forDigit(((int) j) & 15, 16);
            j >>= 4;
        }
        return new String(cArr);
    }

    /* renamed from: b */
    public static String m33311b(long j) {
        char[] cArr = new char[16];
        for (int i = 0; i < 16; i++) {
            cArr[15 - i] = Character.forDigit(((int) j) & 15, 16);
            j >>= 4;
        }
        return new String(cArr);
    }

    /* renamed from: c */
    public static String m33310c(int i) {
        char[] cArr = new char[9];
        if (i < 0) {
            cArr[0] = '-';
            i = -i;
        } else {
            cArr[0] = '+';
        }
        for (int i2 = 0; i2 < 8; i2++) {
            cArr[8 - i2] = Character.forDigit(i & 15, 16);
            i >>= 4;
        }
        return new String(cArr);
    }

    /* renamed from: d */
    public static String m33309d(int i) {
        char[] cArr = new char[2];
        for (int i2 = 0; i2 < 2; i2++) {
            cArr[1 - i2] = Character.forDigit(i & 15, 16);
            i >>= 4;
        }
        return new String(cArr);
    }

    /* renamed from: e */
    public static String m33308e(int i) {
        char[] cArr = new char[4];
        for (int i2 = 0; i2 < 4; i2++) {
            cArr[3 - i2] = Character.forDigit(i & 15, 16);
            i >>= 4;
        }
        return new String(cArr);
    }

    /* renamed from: f */
    public static String m33307f(int i) {
        if (i == ((char) i)) {
            return m33308e(i);
        }
        return m33305h(i);
    }

    /* renamed from: g */
    public static String m33306g(int i) {
        char[] cArr = new char[6];
        for (int i2 = 0; i2 < 6; i2++) {
            cArr[5 - i2] = Character.forDigit(i & 15, 16);
            i >>= 4;
        }
        return new String(cArr);
    }

    /* renamed from: h */
    public static String m33305h(int i) {
        char[] cArr = new char[8];
        for (int i2 = 0; i2 < 8; i2++) {
            cArr[7 - i2] = Character.forDigit(i & 15, 16);
            i >>= 4;
        }
        return new String(cArr);
    }

    /* renamed from: i */
    public static String m33304i(int i) {
        return new String(new char[]{Character.forDigit(i & 15, 16)});
    }

    /* renamed from: a */
    public static String m33315a(int i) {
        char[] cArr = new char[3];
        if (i < 0) {
            cArr[0] = '-';
            i = -i;
        } else {
            cArr[0] = '+';
        }
        for (int i2 = 0; i2 < 2; i2++) {
            cArr[2 - i2] = Character.forDigit(i & 15, 16);
            i >>= 4;
        }
        return new String(cArr);
    }

    /* renamed from: b */
    public static String m33312b(int i) {
        char[] cArr = new char[5];
        if (i < 0) {
            cArr[0] = '-';
            i = -i;
        } else {
            cArr[0] = '+';
        }
        for (int i2 = 0; i2 < 4; i2++) {
            cArr[4 - i2] = Character.forDigit(i & 15, 16);
            i >>= 4;
        }
        return new String(cArr);
    }

    /* renamed from: a */
    public static String m33313a(byte[] bArr, int i, int i2, int i3, int i4, int i5) {
        String str;
        int i6 = i + i2;
        if ((i | i2 | i6) < 0 || i6 > bArr.length) {
            throw new IndexOutOfBoundsException("arr.length " + bArr.length + "; " + i + "..!" + i6);
        } else if (i3 < 0) {
            throw new IllegalArgumentException("outOffset < 0");
        } else if (i2 == 0) {
            return "";
        } else {
            StringBuilder sb = new StringBuilder((i2 * 4) + 6);
            int i7 = i;
            int i8 = 0;
            while (i2 > 0) {
                if (i8 == 0) {
                    if (i5 == 2) {
                        str = m33309d(i3);
                    } else if (i5 == 4) {
                        str = m33308e(i3);
                    } else if (i5 != 6) {
                        str = m33305h(i3);
                    } else {
                        str = m33306g(i3);
                    }
                    sb.append(str);
                    sb.append(": ");
                } else if ((i8 & 1) == 0) {
                    sb.append(' ');
                }
                sb.append(m33309d(bArr[i7]));
                i3++;
                i7++;
                i8++;
                if (i8 == i4) {
                    sb.append('\n');
                    i8 = 0;
                }
                i2--;
            }
            if (i8 != 0) {
                sb.append('\n');
            }
            return sb.toString();
        }
    }
}
