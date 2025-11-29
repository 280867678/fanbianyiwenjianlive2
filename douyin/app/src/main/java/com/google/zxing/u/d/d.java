package com.google.zxing.u.d;

/* compiled from: MaskUtil.java */
/* loaded from: classes2.dex */
final class d {

    /* renamed from: a  reason: collision with root package name */
    private static final int f7727a = 3;

    /* renamed from: b  reason: collision with root package name */
    private static final int f7728b = 3;

    /* renamed from: c  reason: collision with root package name */
    private static final int f7729c = 40;

    /* renamed from: d  reason: collision with root package name */
    private static final int f7730d = 10;

    private d() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(b bVar) {
        return a(bVar, true) + a(bVar, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(b bVar) {
        byte[][] a2 = bVar.a();
        int c2 = bVar.c();
        int b2 = bVar.b();
        int i = 0;
        int i2 = 0;
        while (i < b2 - 1) {
            byte[] bArr = a2[i];
            int i3 = i2;
            int i4 = 0;
            while (i4 < c2 - 1) {
                byte b3 = bArr[i4];
                int i5 = i4 + 1;
                if (b3 == bArr[i5]) {
                    int i6 = i + 1;
                    if (b3 == a2[i6][i4] && b3 == a2[i6][i5]) {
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

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int c(b bVar) {
        byte[][] a2 = bVar.a();
        int c2 = bVar.c();
        int b2 = bVar.b();
        int i = 0;
        int i2 = 0;
        while (i < b2) {
            int i3 = i2;
            for (int i4 = 0; i4 < c2; i4++) {
                byte[] bArr = a2[i];
                int i5 = i4 + 6;
                if (i5 < c2 && bArr[i4] == 1 && bArr[i4 + 1] == 0 && bArr[i4 + 2] == 1 && bArr[i4 + 3] == 1 && bArr[i4 + 4] == 1 && bArr[i4 + 5] == 0 && bArr[i5] == 1 && (a(bArr, i4 - 4, i4) || a(bArr, i4 + 7, i4 + 11))) {
                    i3++;
                }
                int i6 = i + 6;
                if (i6 < b2 && a2[i][i4] == 1 && a2[i + 1][i4] == 0 && a2[i + 2][i4] == 1 && a2[i + 3][i4] == 1 && a2[i + 4][i4] == 1 && a2[i + 5][i4] == 0 && a2[i6][i4] == 1 && (a(a2, i4, i - 4, i) || a(a2, i4, i + 7, i + 11))) {
                    i3++;
                }
            }
            i++;
            i2 = i3;
        }
        return i2 * 40;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int d(b bVar) {
        byte[][] a2 = bVar.a();
        int c2 = bVar.c();
        int b2 = bVar.b();
        int i = 0;
        int i2 = 0;
        while (i < b2) {
            byte[] bArr = a2[i];
            int i3 = i2;
            for (int i4 = 0; i4 < c2; i4++) {
                if (bArr[i4] == 1) {
                    i3++;
                }
            }
            i++;
            i2 = i3;
        }
        int b3 = bVar.b() * bVar.c();
        return ((Math.abs((i2 << 1) - b3) * 10) / b3) * 10;
    }

    private static boolean a(byte[] bArr, int i, int i2) {
        int min = Math.min(i2, bArr.length);
        for (int max = Math.max(i, 0); max < min; max++) {
            if (bArr[max] == 1) {
                return false;
            }
        }
        return true;
    }

    private static boolean a(byte[][] bArr, int i, int i2, int i3) {
        int min = Math.min(i3, bArr.length);
        for (int max = Math.max(i2, 0); max < min; max++) {
            if (bArr[max][i] == 1) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static boolean a(int i, int i2, int i3) {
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

    private static int a(b bVar, boolean z) {
        int b2 = z ? bVar.b() : bVar.c();
        int c2 = z ? bVar.c() : bVar.b();
        byte[][] a2 = bVar.a();
        int i = 0;
        for (int i2 = 0; i2 < b2; i2++) {
            i = i;
            int i3 = 0;
            byte b3 = -1;
            for (int i4 = 0; i4 < c2; i4++) {
                byte b4 = z ? a2[i2][i4] : a2[i4][i2];
                if (b4 == b3) {
                    i3++;
                } else {
                    if (i3 >= 5) {
                        i += (i3 - 5) + 3;
                    }
                    i3 = 1;
                    b3 = b4;
                }
            }
            if (i3 >= 5) {
                i += (i3 - 5) + 3;
            }
        }
        return i;
    }
}
