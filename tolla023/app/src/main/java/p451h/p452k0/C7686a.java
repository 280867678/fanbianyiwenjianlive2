package p451h.p452k0;

import java.net.IDN;
import java.net.InetAddress;
import java.util.Locale;
import p426f.p429c0.C7464p;
import p426f.p429c0.C7465q;
import p426f.p440x.p442c.C7603l;
import p466i.C7949f;

/* renamed from: h.k0.a */
/* loaded from: classes2.dex */
public final class C7686a {
    /* renamed from: a */
    private static final boolean m1646a(String str) {
        int m2243P;
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (C7603l.m1978g(charAt, 31) <= 0 || C7603l.m1978g(charAt, 127) >= 0) {
                return true;
            }
            m2243P = C7465q.m2243P(" #%/:?@[\\]", charAt, 0, false, 6, null);
            if (m2243P != -1) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    private static final boolean m1645b(String str, int i, int i2, byte[] bArr, int i3) {
        int i4 = i3;
        while (i < i2) {
            if (i4 == bArr.length) {
                return false;
            }
            if (i4 != i3) {
                if (str.charAt(i) != '.') {
                    return false;
                }
                i++;
            }
            int i5 = i;
            int i6 = 0;
            while (i5 < i2) {
                char charAt = str.charAt(i5);
                if (C7603l.m1978g(charAt, 48) < 0 || C7603l.m1978g(charAt, 57) > 0) {
                    break;
                } else if ((i6 == 0 && i != i5) || (i6 = ((i6 * 10) + charAt) - 48) > 255) {
                    return false;
                } else {
                    i5++;
                }
            }
            if (i5 - i == 0) {
                return false;
            }
            bArr[i4] = (byte) i6;
            i4++;
            i = i5;
        }
        return i4 == i3 + 4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0097, code lost:
        if (r13 == 16) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0099, code lost:
        if (r14 != (-1)) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009b, code lost:
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009c, code lost:
        r0 = r13 - r14;
        java.lang.System.arraycopy(r9, r14, r9, 16 - r0, r0);
        java.util.Arrays.fill(r9, r14, (16 - r13) + r14, (byte) 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ae, code lost:
        return java.net.InetAddress.getByAddress(r9);
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006b  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final InetAddress m1644c(String str, int i, int i2) {
        boolean m2258z;
        boolean m2258z2;
        int i3;
        boolean m2258z3;
        byte[] bArr = new byte[16];
        int i4 = i;
        int i5 = 0;
        int i6 = -1;
        int i7 = -1;
        while (true) {
            if (i4 < i2) {
                if (i5 != 16) {
                    int i8 = i4 + 2;
                    if (i8 <= i2) {
                        m2258z3 = C7464p.m2258z(str, "::", i4, false, 4, null);
                        if (m2258z3) {
                            if (i6 != -1) {
                                return null;
                            }
                            i5 += 2;
                            if (i8 == i2) {
                                i6 = i5;
                                break;
                            }
                            i7 = i8;
                            i6 = i5;
                            i4 = i7;
                            int i9 = 0;
                            while (i4 < i2) {
                                int m1637E = C7687b.m1637E(str.charAt(i4));
                                if (m1637E == -1) {
                                    break;
                                }
                                i9 = (i9 << 4) + m1637E;
                                i4++;
                            }
                            i3 = i4 - i7;
                            if (i3 == 0 || i3 > 4) {
                                break;
                            }
                            int i10 = i5 + 1;
                            bArr[i5] = (byte) ((i9 >>> 8) & 255);
                            i5 = i10 + 1;
                            bArr[i10] = (byte) (i9 & 255);
                        }
                    }
                    if (i5 != 0) {
                        m2258z = C7464p.m2258z(str, ":", i4, false, 4, null);
                        if (m2258z) {
                            i4++;
                        } else {
                            m2258z2 = C7464p.m2258z(str, ".", i4, false, 4, null);
                            if (!m2258z2 || !m1645b(str, i7, i2, bArr, i5 - 2)) {
                                return null;
                            }
                            i5 += 2;
                        }
                    }
                    i7 = i4;
                    i4 = i7;
                    int i92 = 0;
                    while (i4 < i2) {
                    }
                    i3 = i4 - i7;
                    if (i3 == 0) {
                        break;
                    }
                    break;
                }
                return null;
            }
            break;
        }
        return null;
    }

    /* renamed from: d */
    private static final String m1643d(byte[] bArr) {
        int i = 0;
        int i2 = -1;
        int i3 = 0;
        int i4 = 0;
        while (i3 < bArr.length) {
            int i5 = i3;
            while (i5 < 16 && bArr[i5] == 0 && bArr[i5 + 1] == 0) {
                i5 += 2;
            }
            int i6 = i5 - i3;
            if (i6 > i4 && i6 >= 4) {
                i2 = i3;
                i4 = i6;
            }
            i3 = i5 + 2;
        }
        C7949f c7949f = new C7949f();
        while (i < bArr.length) {
            if (i == i2) {
                c7949f.writeByte(58);
                i += i4;
                if (i == 16) {
                    c7949f.writeByte(58);
                }
            } else {
                if (i > 0) {
                    c7949f.writeByte(58);
                }
                c7949f.mo564s((C7687b.m1616b(bArr[i], 255) << 8) | C7687b.m1616b(bArr[i + 1], 255));
                i += 2;
            }
        }
        return c7949f.m671a0();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0035  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String m1642e(String str) {
        boolean m2253F;
        boolean m2274A;
        InetAddress m1644c;
        boolean m2272l;
        C7603l.m1980e(str, "$this$toCanonicalHost");
        boolean z = false;
        m2253F = C7465q.m2253F(str, ":", false, 2, null);
        if (!m2253F) {
            try {
                String ascii = IDN.toASCII(str);
                C7603l.m1981d(ascii, "IDN.toASCII(host)");
                Locale locale = Locale.US;
                C7603l.m1981d(locale, "Locale.US");
                if (ascii == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                String lowerCase = ascii.toLowerCase(locale);
                C7603l.m1981d(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                if (lowerCase.length() == 0) {
                    z = true;
                }
                if (!z && !m1646a(lowerCase)) {
                    return lowerCase;
                }
                return null;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        m2274A = C7464p.m2274A(str, "[", false, 2, null);
        if (m2274A) {
            m2272l = C7464p.m2272l(str, "]", false, 2, null);
            if (m2272l) {
                m1644c = m1644c(str, 1, str.length() - 1);
                if (m1644c != null) {
                    return null;
                }
                byte[] address = m1644c.getAddress();
                if (address.length == 16) {
                    C7603l.m1981d(address, "address");
                    return m1643d(address);
                } else if (address.length == 4) {
                    return m1644c.getHostAddress();
                } else {
                    throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
                }
            }
        }
        m1644c = m1644c(str, 0, str.length());
        if (m1644c != null) {
        }
    }
}
