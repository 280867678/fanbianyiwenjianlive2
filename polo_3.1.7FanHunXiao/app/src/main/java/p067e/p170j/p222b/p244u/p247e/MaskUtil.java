package p067e.p170j.p222b.p244u.p247e;

/* renamed from: e.j.b.u.e.d */
/* loaded from: classes.dex */
public final class MaskUtil {
    /* renamed from: a */
    public static int m5171a(ByteMatrix bVar) {
        return m5170a(bVar, true) + m5170a(bVar, false);
    }

    /* renamed from: b */
    public static int m5167b(ByteMatrix bVar) {
        byte[][] a = bVar.m5201a();
        int c = bVar.m5195c();
        int b = bVar.m5196b();
        int i = 0;
        int i2 = 0;
        while (i < b - 1) {
            byte[] bArr = a[i];
            int i3 = i2;
            int i4 = 0;
            while (i4 < c - 1) {
                byte b2 = bArr[i4];
                int i5 = i4 + 1;
                if (b2 == bArr[i5]) {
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
    public static int m5166c(ByteMatrix bVar) {
        byte[][] a = bVar.m5201a();
        int c = bVar.m5195c();
        int b = bVar.m5196b();
        int i = 0;
        int i2 = 0;
        while (i < b) {
            int i3 = i2;
            for (int i4 = 0; i4 < c; i4++) {
                byte[] bArr = a[i];
                int i5 = i4 + 6;
                if (i5 < c && bArr[i4] == 1 && bArr[i4 + 1] == 0 && bArr[i4 + 2] == 1 && bArr[i4 + 3] == 1 && bArr[i4 + 4] == 1 && bArr[i4 + 5] == 0 && bArr[i5] == 1 && (m5169a(bArr, i4 - 4, i4) || m5169a(bArr, i4 + 7, i4 + 11))) {
                    i3++;
                }
                int i6 = i + 6;
                if (i6 < b && a[i][i4] == 1 && a[i + 1][i4] == 0 && a[i + 2][i4] == 1 && a[i + 3][i4] == 1 && a[i + 4][i4] == 1 && a[i + 5][i4] == 0 && a[i6][i4] == 1 && (m5168a(a, i4, i - 4, i) || m5168a(a, i4, i + 7, i + 11))) {
                    i3++;
                }
            }
            i++;
            i2 = i3;
        }
        return i2 * 40;
    }

    /* renamed from: d */
    public static int m5165d(ByteMatrix bVar) {
        byte[][] a = bVar.m5201a();
        int c = bVar.m5195c();
        int b = bVar.m5196b();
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
        int b2 = bVar.m5196b() * bVar.m5195c();
        return ((Math.abs((i2 << 1) - b2) * 10) / b2) * 10;
    }

    /* renamed from: a */
    public static boolean m5169a(byte[] bArr, int i, int i2) {
        int min = Math.min(i2, bArr.length);
        for (int max = Math.max(i, 0); max < min; max++) {
            if (bArr[max] == 1) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m5168a(byte[][] bArr, int i, int i2, int i3) {
        int min = Math.min(i3, bArr.length);
        for (int max = Math.max(i2, 0); max < min; max++) {
            if (bArr[max][i] == 1) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static boolean m5172a(int i, int i2, int i3) {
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
                throw new IllegalArgumentException("Invalid mask pattern: ".concat(String.valueOf(i)));
        }
        return i4 == 0;
    }

    /* renamed from: a */
    public static int m5170a(ByteMatrix bVar, boolean z) {
        int b = z ? bVar.m5196b() : bVar.m5195c();
        int c = z ? bVar.m5195c() : bVar.m5196b();
        byte[][] a = bVar.m5201a();
        int i = 0;
        for (int i2 = 0; i2 < b; i2++) {
            i = i;
            int i3 = 0;
            byte b2 = -1;
            for (int i4 = 0; i4 < c; i4++) {
                byte b3 = z ? a[i2][i4] : a[i4][i2];
                if (b3 == b2) {
                    i3++;
                } else {
                    if (i3 >= 5) {
                        i += (i3 - 5) + 3;
                    }
                    i3 = 1;
                    b2 = b3;
                }
            }
            if (i3 >= 5) {
                i += (i3 - 5) + 3;
            }
        }
        return i;
    }
}
