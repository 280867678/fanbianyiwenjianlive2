package e.j.b.u.e;

/* compiled from: MaskUtil.java */
/* loaded from: classes.dex */
public final class d {
    public static int a(b bVar) {
        return a(bVar, true) + a(bVar, false);
    }

    public static int b(b bVar) {
        byte[][] a2 = bVar.a();
        int c2 = bVar.c();
        int b2 = bVar.b();
        int i2 = 0;
        int i3 = 0;
        while (i2 < b2 - 1) {
            byte[] bArr = a2[i2];
            int i4 = i3;
            int i5 = 0;
            while (i5 < c2 - 1) {
                byte b3 = bArr[i5];
                int i6 = i5 + 1;
                if (b3 == bArr[i6]) {
                    int i7 = i2 + 1;
                    if (b3 == a2[i7][i5] && b3 == a2[i7][i6]) {
                        i4++;
                    }
                }
                i5 = i6;
            }
            i2++;
            i3 = i4;
        }
        return i3 * 3;
    }

    public static int c(b bVar) {
        byte[][] a2 = bVar.a();
        int c2 = bVar.c();
        int b2 = bVar.b();
        int i2 = 0;
        int i3 = 0;
        while (i2 < b2) {
            int i4 = i3;
            for (int i5 = 0; i5 < c2; i5++) {
                byte[] bArr = a2[i2];
                int i6 = i5 + 6;
                if (i6 < c2 && bArr[i5] == 1 && bArr[i5 + 1] == 0 && bArr[i5 + 2] == 1 && bArr[i5 + 3] == 1 && bArr[i5 + 4] == 1 && bArr[i5 + 5] == 0 && bArr[i6] == 1 && (a(bArr, i5 - 4, i5) || a(bArr, i5 + 7, i5 + 11))) {
                    i4++;
                }
                int i7 = i2 + 6;
                if (i7 < b2 && a2[i2][i5] == 1 && a2[i2 + 1][i5] == 0 && a2[i2 + 2][i5] == 1 && a2[i2 + 3][i5] == 1 && a2[i2 + 4][i5] == 1 && a2[i2 + 5][i5] == 0 && a2[i7][i5] == 1 && (a(a2, i5, i2 - 4, i2) || a(a2, i5, i2 + 7, i2 + 11))) {
                    i4++;
                }
            }
            i2++;
            i3 = i4;
        }
        return i3 * 40;
    }

    public static int d(b bVar) {
        byte[][] a2 = bVar.a();
        int c2 = bVar.c();
        int b2 = bVar.b();
        int i2 = 0;
        int i3 = 0;
        while (i2 < b2) {
            byte[] bArr = a2[i2];
            int i4 = i3;
            for (int i5 = 0; i5 < c2; i5++) {
                if (bArr[i5] == 1) {
                    i4++;
                }
            }
            i2++;
            i3 = i4;
        }
        int b3 = bVar.b() * bVar.c();
        return ((Math.abs((i3 << 1) - b3) * 10) / b3) * 10;
    }

    public static boolean a(byte[] bArr, int i2, int i3) {
        int min = Math.min(i3, bArr.length);
        for (int max = Math.max(i2, 0); max < min; max++) {
            if (bArr[max] == 1) {
                return false;
            }
        }
        return true;
    }

    public static boolean a(byte[][] bArr, int i2, int i3, int i4) {
        int min = Math.min(i4, bArr.length);
        for (int max = Math.max(i3, 0); max < min; max++) {
            if (bArr[max][i2] == 1) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static boolean a(int i2, int i3, int i4) {
        int i5;
        int i6;
        switch (i2) {
            case 0:
                i4 += i3;
                i5 = i4 & 1;
                break;
            case 1:
                i5 = i4 & 1;
                break;
            case 2:
                i5 = i3 % 3;
                break;
            case 3:
                i5 = (i4 + i3) % 3;
                break;
            case 4:
                i4 /= 2;
                i3 /= 3;
                i4 += i3;
                i5 = i4 & 1;
                break;
            case 5:
                int i7 = i4 * i3;
                i5 = (i7 & 1) + (i7 % 3);
                break;
            case 6:
                int i8 = i4 * i3;
                i6 = (i8 & 1) + (i8 % 3);
                i5 = i6 & 1;
                break;
            case 7:
                i6 = ((i4 * i3) % 3) + ((i4 + i3) & 1);
                i5 = i6 & 1;
                break;
            default:
                throw new IllegalArgumentException("Invalid mask pattern: ".concat(String.valueOf(i2)));
        }
        return i5 == 0;
    }

    public static int a(b bVar, boolean z) {
        int b2 = z ? bVar.b() : bVar.c();
        int c2 = z ? bVar.c() : bVar.b();
        byte[][] a2 = bVar.a();
        int i2 = 0;
        for (int i3 = 0; i3 < b2; i3++) {
            i2 = i2;
            int i4 = 0;
            byte b3 = -1;
            for (int i5 = 0; i5 < c2; i5++) {
                byte b4 = z ? a2[i3][i5] : a2[i5][i3];
                if (b4 == b3) {
                    i4++;
                } else {
                    if (i4 >= 5) {
                        i2 += (i4 - 5) + 3;
                    }
                    i4 = 1;
                    b3 = b4;
                }
            }
            if (i4 >= 5) {
                i2 += (i4 - 5) + 3;
            }
        }
        return i2;
    }
}
