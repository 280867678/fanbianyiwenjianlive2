package com.google.zxing.qrcode.encoder;

/* loaded from: classes2.dex */
public final class MaskUtil {
    /* renamed from: a */
    public static int m15022a(ByteMatrix byteMatrix) {
        return m15021a(byteMatrix, true) + m15021a(byteMatrix, false);
    }

    /* renamed from: b */
    public static int m15018b(ByteMatrix byteMatrix) {
        byte[][] a = byteMatrix.m15050a();
        int c = byteMatrix.m15043c();
        int b = byteMatrix.m15044b();
        int i = 0;
        int i2 = 0;
        while (i < b - 1) {
            int i3 = i2;
            int i4 = 0;
            while (i4 < c - 1) {
                byte b2 = a[i][i4];
                int i5 = i4 + 1;
                if (b2 == a[i][i5]) {
                    int i6 = i + 1;
                    if (b2 == a[i6][i4] && b2 == a[i6][i5]) {
                        i3++;
                    }
                }
                i4 = i5;
            }
            i++;
            i2 = i3;
        }
        return i2 * 3;
    }

    /* renamed from: c */
    public static int m15017c(ByteMatrix byteMatrix) {
        byte[][] a = byteMatrix.m15050a();
        int c = byteMatrix.m15043c();
        int b = byteMatrix.m15044b();
        int i = 0;
        int i2 = 0;
        while (i < b) {
            int i3 = i2;
            for (int i4 = 0; i4 < c; i4++) {
                byte[] bArr = a[i];
                int i5 = i4 + 6;
                if (i5 < c && bArr[i4] == 1 && bArr[i4 + 1] == 0 && bArr[i4 + 2] == 1 && bArr[i4 + 3] == 1 && bArr[i4 + 4] == 1 && bArr[i4 + 5] == 0 && bArr[i5] == 1 && (m15020a(bArr, i4 - 4, i4) || m15020a(bArr, i4 + 7, i4 + 11))) {
                    i3++;
                }
                int i6 = i + 6;
                if (i6 < b && a[i][i4] == 1 && a[i + 1][i4] == 0 && a[i + 2][i4] == 1 && a[i + 3][i4] == 1 && a[i + 4][i4] == 1 && a[i + 5][i4] == 0 && a[i6][i4] == 1 && (m15019a(a, i4, i - 4, i) || m15019a(a, i4, i + 7, i + 11))) {
                    i3++;
                }
            }
            i++;
            i2 = i3;
        }
        return i2 * 40;
    }

    /* renamed from: d */
    public static int m15016d(ByteMatrix byteMatrix) {
        byte[][] a = byteMatrix.m15050a();
        int c = byteMatrix.m15043c();
        int b = byteMatrix.m15044b();
        int i = 0;
        int i2 = 0;
        while (i < b) {
            byte[] bArr = a[i];
            int i3 = i2;
            for (int i4 = 0; i4 < c; i4++) {
                if (bArr[i4] == 1) {
                    i3++;
                }
            }
            i++;
            i2 = i3;
        }
        int b2 = byteMatrix.m15044b() * byteMatrix.m15043c();
        return ((Math.abs((i2 * 2) - b2) * 10) / b2) * 10;
    }

    /* renamed from: a */
    public static boolean m15020a(byte[] bArr, int i, int i2) {
        while (i < i2) {
            if (i >= 0 && i < bArr.length && bArr[i] == 1) {
                return false;
            }
            i++;
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m15019a(byte[][] bArr, int i, int i2, int i3) {
        while (i2 < i3) {
            if (i2 >= 0 && i2 < bArr.length && bArr[i2][i] == 1) {
                return false;
            }
            i2++;
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static boolean m15023a(int i, int i2, int i3) {
        int i4;
        int i5;
        switch (i) {
            case 0:
                i3 += i2;
                i4 = i3 & 1;
                break;
            case 1:
                i4 = i3 & 1;
                break;
            case 2:
                i4 = i2 % 3;
                break;
            case 3:
                i4 = (i3 + i2) % 3;
                break;
            case 4:
                i3 /= 2;
                i2 /= 3;
                i3 += i2;
                i4 = i3 & 1;
                break;
            case 5:
                int i6 = i3 * i2;
                i4 = (i6 & 1) + (i6 % 3);
                break;
            case 6:
                int i7 = i3 * i2;
                i5 = (i7 & 1) + (i7 % 3);
                i4 = i5 & 1;
                break;
            case 7:
                i5 = ((i3 * i2) % 3) + ((i3 + i2) & 1);
                i4 = i5 & 1;
                break;
            default:
                throw new IllegalArgumentException("Invalid mask pattern: " + i);
        }
        return i4 == 0;
    }

    /* renamed from: a */
    public static int m15021a(ByteMatrix byteMatrix, boolean z) {
        int b = z ? byteMatrix.m15044b() : byteMatrix.m15043c();
        int c = z ? byteMatrix.m15043c() : byteMatrix.m15044b();
        byte[][] a = byteMatrix.m15050a();
        int i = 0;
        for (int i2 = 0; i2 < b; i2++) {
            int i3 = i;
            int i4 = 0;
            byte b2 = -1;
            for (int i5 = 0; i5 < c; i5++) {
                byte b3 = z ? a[i2][i5] : a[i5][i2];
                if (b3 == b2) {
                    i4++;
                } else {
                    if (i4 >= 5) {
                        i3 += (i4 - 5) + 3;
                    }
                    i4 = 1;
                    b2 = b3;
                }
            }
            if (i4 >= 5) {
                i3 += (i4 - 5) + 3;
            }
            i = i3;
        }
        return i;
    }
}
