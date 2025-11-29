package defpackage;

/* compiled from: MaskUtil.java */
/* renamed from: mg  reason: default package */
/* loaded from: classes.dex */
final class mg {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(kg kgVar) {
        return a(kgVar, true) + a(kgVar, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(kg kgVar) {
        byte[][] a = kgVar.a();
        int c = kgVar.c();
        int b = kgVar.b();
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
                        i3 += 3;
                    }
                }
                i4 = i5;
            }
            i++;
            i2 = i3;
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int c(kg kgVar) {
        int i;
        int i2;
        int i3;
        int i4;
        byte[][] a = kgVar.a();
        int c = kgVar.c();
        int b = kgVar.b();
        int i5 = 0;
        int i6 = 0;
        while (i5 < b) {
            int i7 = i6;
            for (int i8 = 0; i8 < c; i8++) {
                int i9 = i8 + 6;
                if (i9 < c && a[i5][i8] == 1 && a[i5][i8 + 1] == 0 && a[i5][i8 + 2] == 1 && a[i5][i8 + 3] == 1 && a[i5][i8 + 4] == 1 && a[i5][i8 + 5] == 0 && a[i5][i9] == 1 && (((i3 = i8 + 10) < c && a[i5][i8 + 7] == 0 && a[i5][i8 + 8] == 0 && a[i5][i8 + 9] == 0 && a[i5][i3] == 0) || (i8 - 4 >= 0 && a[i5][i8 - 1] == 0 && a[i5][i8 - 2] == 0 && a[i5][i8 - 3] == 0 && a[i5][i4] == 0))) {
                    i7 += 40;
                }
                int i10 = i5 + 6;
                if (i10 < b && a[i5][i8] == 1 && a[i5 + 1][i8] == 0 && a[i5 + 2][i8] == 1 && a[i5 + 3][i8] == 1 && a[i5 + 4][i8] == 1 && a[i5 + 5][i8] == 0 && a[i10][i8] == 1 && (((i = i5 + 10) < b && a[i5 + 7][i8] == 0 && a[i5 + 8][i8] == 0 && a[i5 + 9][i8] == 0 && a[i][i8] == 0) || (i5 - 4 >= 0 && a[i5 - 1][i8] == 0 && a[i5 - 2][i8] == 0 && a[i5 - 3][i8] == 0 && a[i2][i8] == 0))) {
                    i7 += 40;
                }
            }
            i5++;
            i6 = i7;
        }
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int d(kg kgVar) {
        byte[][] a = kgVar.a();
        int c = kgVar.c();
        int b = kgVar.b();
        int i = 0;
        int i2 = 0;
        while (i < b) {
            int i3 = i2;
            for (int i4 = 0; i4 < c; i4++) {
                if (a[i][i4] == 1) {
                    i3++;
                }
            }
            i++;
            i2 = i3;
        }
        return (Math.abs((int) (((i2 / (kgVar.b() * kgVar.c())) * 100.0d) - 50.0d)) / 5) * 10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(int i, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        if (og.h(i)) {
            switch (i) {
                case 0:
                    i3 += i2;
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
                    i7 = i3 >>> 1;
                    i6 = i2 / 3;
                    i5 = i7 + i6;
                    i4 = i5 & 1;
                    break;
                case 5:
                    int i8 = i3 * i2;
                    i4 = (i8 & 1) + (i8 % 3);
                    break;
                case 6:
                    int i9 = i3 * i2;
                    i5 = (i9 & 1) + (i9 % 3);
                    i4 = i5 & 1;
                    break;
                case 7:
                    i7 = (i3 * i2) % 3;
                    i6 = (i3 + i2) & 1;
                    i5 = i7 + i6;
                    i4 = i5 & 1;
                    break;
                default:
                    throw new IllegalArgumentException("Invalid mask pattern: " + i);
            }
            return i4 == 0;
        }
        throw new IllegalArgumentException("Invalid mask pattern");
    }

    private static int a(kg kgVar, boolean z) {
        int b = z ? kgVar.b() : kgVar.c();
        int c = z ? kgVar.c() : kgVar.b();
        byte[][] a = kgVar.a();
        int i = 0;
        int i2 = 0;
        byte b2 = -1;
        while (i < b) {
            byte b3 = b2;
            int i3 = 0;
            int i4 = i2;
            for (int i5 = 0; i5 < c; i5++) {
                byte b4 = z ? a[i][i5] : a[i5][i];
                if (b4 == b3) {
                    i3++;
                    if (i3 == 5) {
                        i4 += 3;
                    } else if (i3 > 5) {
                        i4++;
                    }
                } else {
                    b3 = b4;
                    i3 = 1;
                }
            }
            i++;
            i2 = i4;
            b2 = b3;
        }
        return i2;
    }
}
