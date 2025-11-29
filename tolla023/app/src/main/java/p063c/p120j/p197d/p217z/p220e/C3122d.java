package p063c.p120j.p197d.p217z.p220e;

/* renamed from: c.j.d.z.e.d */
/* loaded from: classes.dex */
final class C3122d {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m16106a(C3119b c3119b) {
        return m16105b(c3119b, true) + m16105b(c3119b, false);
    }

    /* renamed from: b */
    private static int m16105b(C3119b c3119b, boolean z) {
        int m16132d = z ? c3119b.m16132d() : c3119b.m16131e();
        int m16131e = z ? c3119b.m16131e() : c3119b.m16132d();
        byte[][] m16133c = c3119b.m16133c();
        int i = 0;
        for (int i2 = 0; i2 < m16132d; i2++) {
            byte b = -1;
            int i3 = 0;
            for (int i4 = 0; i4 < m16131e; i4++) {
                byte b2 = z ? m16133c[i2][i4] : m16133c[i4][i2];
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
    public static int m16104c(C3119b c3119b) {
        byte[][] m16133c = c3119b.m16133c();
        int m16131e = c3119b.m16131e();
        int m16132d = c3119b.m16132d();
        int i = 0;
        for (int i2 = 0; i2 < m16132d - 1; i2++) {
            byte[] bArr = m16133c[i2];
            int i3 = 0;
            while (i3 < m16131e - 1) {
                byte b = bArr[i3];
                int i4 = i3 + 1;
                if (b == bArr[i4]) {
                    int i5 = i2 + 1;
                    if (b == m16133c[i5][i3] && b == m16133c[i5][i4]) {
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
    public static int m16103d(C3119b c3119b) {
        byte[][] m16133c = c3119b.m16133c();
        int m16131e = c3119b.m16131e();
        int m16132d = c3119b.m16132d();
        int i = 0;
        for (int i2 = 0; i2 < m16132d; i2++) {
            for (int i3 = 0; i3 < m16131e; i3++) {
                byte[] bArr = m16133c[i2];
                int i4 = i3 + 6;
                if (i4 < m16131e && bArr[i3] == 1 && bArr[i3 + 1] == 0 && bArr[i3 + 2] == 1 && bArr[i3 + 3] == 1 && bArr[i3 + 4] == 1 && bArr[i3 + 5] == 0 && bArr[i4] == 1 && (m16100g(bArr, i3 - 4, i3) || m16100g(bArr, i3 + 7, i3 + 11))) {
                    i++;
                }
                int i5 = i2 + 6;
                if (i5 < m16132d && m16133c[i2][i3] == 1 && m16133c[i2 + 1][i3] == 0 && m16133c[i2 + 2][i3] == 1 && m16133c[i2 + 3][i3] == 1 && m16133c[i2 + 4][i3] == 1 && m16133c[i2 + 5][i3] == 0 && m16133c[i5][i3] == 1 && (m16099h(m16133c, i3, i2 - 4, i2) || m16099h(m16133c, i3, i2 + 7, i2 + 11))) {
                    i++;
                }
            }
        }
        return i * 40;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static int m16102e(C3119b c3119b) {
        byte[][] m16133c = c3119b.m16133c();
        int m16131e = c3119b.m16131e();
        int m16132d = c3119b.m16132d();
        int i = 0;
        for (int i2 = 0; i2 < m16132d; i2++) {
            byte[] bArr = m16133c[i2];
            for (int i3 = 0; i3 < m16131e; i3++) {
                if (bArr[i3] == 1) {
                    i++;
                }
            }
        }
        int m16132d2 = c3119b.m16132d() * c3119b.m16131e();
        return ((Math.abs((i << 1) - m16132d2) * 10) / m16132d2) * 10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: f */
    public static boolean m16101f(int i, int i2, int i3) {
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
    private static boolean m16100g(byte[] bArr, int i, int i2) {
        int min = Math.min(i2, bArr.length);
        for (int max = Math.max(i, 0); max < min; max++) {
            if (bArr[max] == 1) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    private static boolean m16099h(byte[][] bArr, int i, int i2, int i3) {
        int min = Math.min(i3, bArr.length);
        for (int max = Math.max(i2, 0); max < min; max++) {
            if (bArr[max][i] == 1) {
                return false;
            }
        }
        return true;
    }
}
