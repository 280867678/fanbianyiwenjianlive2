package com.google.zxing.qrcode.p263b;

/* renamed from: com.google.zxing.qrcode.b.d */
/* loaded from: classes2.dex */
final class MaskUtil {

    /* renamed from: a */
    private static final int f26480a = 3;

    /* renamed from: b */
    private static final int f26481b = 3;

    /* renamed from: c */
    private static final int f26482c = 40;

    /* renamed from: d */
    private static final int f26483d = 10;

    private MaskUtil() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m14953a(ByteMatrix bVar) {
        return m14952a(bVar, true) + m14952a(bVar, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m14949b(ByteMatrix bVar) {
        byte[][] c = bVar.m14979c();
        int b = bVar.m14980b();
        int a = bVar.m14986a();
        int i = 0;
        int i2 = 0;
        while (i < a - 1) {
            byte[] bArr = c[i];
            int i3 = i2;
            int i4 = 0;
            while (i4 < b - 1) {
                byte b2 = bArr[i4];
                int i5 = i4 + 1;
                if (b2 == bArr[i5]) {
                    int i6 = i + 1;
                    if (b2 == c[i6][i4] && b2 == c[i6][i5]) {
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
    /* renamed from: c */
    public static int m14948c(ByteMatrix bVar) {
        byte[][] c = bVar.m14979c();
        int b = bVar.m14980b();
        int a = bVar.m14986a();
        int i = 0;
        int i2 = 0;
        while (i < a) {
            int i3 = i2;
            for (int i4 = 0; i4 < b; i4++) {
                byte[] bArr = c[i];
                int i5 = i4 + 6;
                if (i5 < b && bArr[i4] == 1 && bArr[i4 + 1] == 0 && bArr[i4 + 2] == 1 && bArr[i4 + 3] == 1 && bArr[i4 + 4] == 1 && bArr[i4 + 5] == 0 && bArr[i5] == 1 && (m14951a(bArr, i4 - 4, i4) || m14951a(bArr, i4 + 7, i4 + 11))) {
                    i3++;
                }
                int i6 = i + 6;
                if (i6 < a && c[i][i4] == 1 && c[i + 1][i4] == 0 && c[i + 2][i4] == 1 && c[i + 3][i4] == 1 && c[i + 4][i4] == 1 && c[i + 5][i4] == 0 && c[i6][i4] == 1 && (m14950a(c, i4, i - 4, i) || m14950a(c, i4, i + 7, i + 11))) {
                    i3++;
                }
            }
            i++;
            i2 = i3;
        }
        return i2 * 40;
    }

    /* renamed from: a */
    private static boolean m14951a(byte[] bArr, int i, int i2) {
        int min = Math.min(i2, bArr.length);
        for (int max = Math.max(i, 0); max < min; max++) {
            if (bArr[max] == 1) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private static boolean m14950a(byte[][] bArr, int i, int i2, int i3) {
        int min = Math.min(i3, bArr.length);
        for (int max = Math.max(i2, 0); max < min; max++) {
            if (bArr[max][i] == 1) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static int m14947d(ByteMatrix bVar) {
        byte[][] c = bVar.m14979c();
        int b = bVar.m14980b();
        int a = bVar.m14986a();
        int i = 0;
        int i2 = 0;
        while (i < a) {
            byte[] bArr = c[i];
            int i3 = i2;
            for (int i4 = 0; i4 < b; i4++) {
                if (bArr[i4] == 1) {
                    i3++;
                }
            }
            i++;
            i2 = i3;
        }
        int a2 = bVar.m14986a() * bVar.m14980b();
        return ((Math.abs((i2 << 1) - a2) * 10) / a2) * 10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m14954a(int i, int i2, int i3) {
        int i4;
        switch (i) {
            case 0:
                i4 = (i3 + i2) & 1;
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
                i4 = ((i3 / 2) + (i2 / 3)) & 1;
                break;
            case 5:
                int i5 = i3 * i2;
                i4 = (i5 & 1) + (i5 % 3);
                break;
            case 6:
                int i6 = i3 * i2;
                i4 = ((i6 & 1) + (i6 % 3)) & 1;
                break;
            case 7:
                i4 = (((i3 * i2) % 3) + ((i3 + i2) & 1)) & 1;
                break;
            default:
                throw new IllegalArgumentException("Invalid mask pattern: ".concat(String.valueOf(i)));
        }
        return i4 == 0;
    }

    /* renamed from: a */
    private static int m14952a(ByteMatrix bVar, boolean z) {
        int a = z ? bVar.m14986a() : bVar.m14980b();
        int b = z ? bVar.m14980b() : bVar.m14986a();
        byte[][] c = bVar.m14979c();
        int i = 0;
        for (int i2 = 0; i2 < a; i2++) {
            i = i;
            int i3 = 0;
            byte b2 = -1;
            for (int i4 = 0; i4 < b; i4++) {
                byte b3 = z ? c[i2][i4] : c[i4][i2];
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
