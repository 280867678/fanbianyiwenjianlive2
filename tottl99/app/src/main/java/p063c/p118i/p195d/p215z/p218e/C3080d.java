package p063c.p118i.p195d.p215z.p218e;

/* renamed from: c.i.d.z.e.d */
/* loaded from: classes.dex */
final class C3080d {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m14660a(C3077b c3077b) {
        return m14661b(c3077b, true) + m14661b(c3077b, false);
    }

    /* renamed from: b */
    private static int m14661b(C3077b c3077b, boolean z) {
        int mo10498d = z ? c3077b.mo10498d() : c3077b.mo10499e();
        int mo10499e = z ? c3077b.mo10499e() : c3077b.mo10498d();
        byte[][] mo10497c = c3077b.mo10497c();
        int i = 0;
        for (int i2 = 0; i2 < mo10498d; i2++) {
            byte b = -1;
            int i3 = 0;
            for (int i4 = 0; i4 < mo10499e; i4++) {
                byte b2 = z ? mo10497c[i2][i4] : mo10497c[i4][i2];
                if (b2 == b) {
                    i3++;
                } else {
                    if (i3 >= 5) {
                        i += (i3 - 5) + 3;
                    }
                    b = b2;
                    i3 = 1;
                }
            }
            if (i3 >= 5) {
                i += (i3 - 5) + 3;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static int m14662c(C3077b c3077b) {
        byte[][] mo10497c = c3077b.mo10497c();
        int mo10499e = c3077b.mo10499e();
        int mo10498d = c3077b.mo10498d();
        int i = 0;
        for (int i2 = 0; i2 < mo10498d - 1; i2++) {
            byte[] bArr = mo10497c[i2];
            int i3 = 0;
            while (i3 < mo10499e - 1) {
                byte b = bArr[i3];
                int i4 = i3 + 1;
                if (b == bArr[i4]) {
                    int i5 = i2 + 1;
                    if (b == mo10497c[i5][i3] && b == mo10497c[i5][i4]) {
                        i++;
                    }
                }
                i3 = i4;
            }
        }
        return i * 3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static int m14663d(C3077b c3077b) {
        byte[][] mo10497c = c3077b.mo10497c();
        int mo10499e = c3077b.mo10499e();
        int mo10498d = c3077b.mo10498d();
        int i = 0;
        for (int i2 = 0; i2 < mo10498d; i2++) {
            for (int i3 = 0; i3 < mo10499e; i3++) {
                byte[] bArr = mo10497c[i2];
                int i4 = i3 + 6;
                if (i4 < mo10499e && bArr[i3] == 1 && bArr[i3 + 1] == 0 && bArr[i3 + 2] == 1 && bArr[i3 + 3] == 1 && bArr[i3 + 4] == 1 && bArr[i3 + 5] == 0 && bArr[i4] == 1 && (m14666g(bArr, i3 - 4, i3) || m14666g(bArr, i3 + 7, i3 + 11))) {
                    i++;
                }
                int i5 = i2 + 6;
                if (i5 < mo10498d && mo10497c[i2][i3] == 1 && mo10497c[i2 + 1][i3] == 0 && mo10497c[i2 + 2][i3] == 1 && mo10497c[i2 + 3][i3] == 1 && mo10497c[i2 + 4][i3] == 1 && mo10497c[i2 + 5][i3] == 0 && mo10497c[i5][i3] == 1 && (m14667h(mo10497c, i3, i2 - 4, i2) || m14667h(mo10497c, i3, i2 + 7, i2 + 11))) {
                    i++;
                }
            }
        }
        return i * 40;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static int m14664e(C3077b c3077b) {
        byte[][] mo10497c = c3077b.mo10497c();
        int mo10499e = c3077b.mo10499e();
        int mo10498d = c3077b.mo10498d();
        int i = 0;
        for (int i2 = 0; i2 < mo10498d; i2++) {
            byte[] bArr = mo10497c[i2];
            for (int i3 = 0; i3 < mo10499e; i3++) {
                if (bArr[i3] == 1) {
                    i++;
                }
            }
        }
        int mo10498d2 = c3077b.mo10498d() * c3077b.mo10499e();
        return ((Math.abs((i << 1) - mo10498d2) * 10) / mo10498d2) * 10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: f */
    public static boolean m14665f(int i, int i2, int i3) {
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

    /* renamed from: g */
    private static boolean m14666g(byte[] bArr, int i, int i2) {
        int min = Math.min(i2, bArr.length);
        for (int max = Math.max(i, 0); max < min; max++) {
            if (bArr[max] == 1) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    private static boolean m14667h(byte[][] bArr, int i, int i2, int i3) {
        int min = Math.min(i3, bArr.length);
        for (int max = Math.max(i2, 0); max < min; max++) {
            if (bArr[max][i] == 1) {
                return false;
            }
        }
        return true;
    }
}
