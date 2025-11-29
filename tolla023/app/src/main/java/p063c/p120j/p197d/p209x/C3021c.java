package p063c.p120j.p197d.p209x;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.taobao.sophix.PatchStatus;
import java.util.Arrays;
import java.util.Map;
import p063c.p120j.p197d.C2958d;
import p063c.p120j.p197d.C2961g;
import p063c.p120j.p197d.C2964j;
import p063c.p120j.p197d.C2969o;
import p063c.p120j.p197d.C2971q;
import p063c.p120j.p197d.EnumC2955a;
import p063c.p120j.p197d.EnumC2959e;
import p063c.p120j.p197d.p201u.C2981a;

/* renamed from: c.j.d.x.c */
/* loaded from: classes.dex */
public final class C3021c extends AbstractC3029k {

    /* renamed from: a */
    static final int[] f12643a = {52, 289, 97, 352, 49, 304, 112, 37, 292, 100, 265, 73, 328, 25, 280, 88, 13, 268, 76, 28, 259, 67, 322, 19, 274, 82, 7, 262, 70, 22, 385, 193, 448, 145, 400, 208, PatchStatus.CODE_LOAD_LIB_JSON, 388, 196, 168, 162, 138, 42};

    /* renamed from: b */
    private final boolean f12644b;

    /* renamed from: c */
    private final boolean f12645c;

    /* renamed from: d */
    private final StringBuilder f12646d;

    /* renamed from: e */
    private final int[] f12647e;

    public C3021c() {
        this(false);
    }

    public C3021c(boolean z) {
        this(z, false);
    }

    public C3021c(boolean z, boolean z2) {
        this.f12644b = z;
        this.f12645c = z2;
        this.f12646d = new StringBuilder(20);
        this.f12647e = new int[9];
    }

    /* renamed from: g */
    private static String m16525g(CharSequence charSequence) {
        int i;
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        int i2 = 0;
        while (i2 < length) {
            char charAt = charSequence.charAt(i2);
            if (charAt == '+' || charAt == '$' || charAt == '%' || charAt == '/') {
                i2++;
                char charAt2 = charSequence.charAt(i2);
                if (charAt != '$') {
                    if (charAt != '%') {
                        if (charAt != '+') {
                            if (charAt == '/') {
                                if (charAt2 >= 'A' && charAt2 <= 'O') {
                                    i = charAt2 - ' ';
                                } else if (charAt2 != 'Z') {
                                    throw C2961g.m16765a();
                                } else {
                                    charAt = ':';
                                }
                            }
                            charAt = 0;
                        } else if (charAt2 < 'A' || charAt2 > 'Z') {
                            throw C2961g.m16765a();
                        } else {
                            i = charAt2 + ' ';
                        }
                    } else if (charAt2 >= 'A' && charAt2 <= 'E') {
                        i = charAt2 - '&';
                    } else if (charAt2 >= 'F' && charAt2 <= 'J') {
                        i = charAt2 - 11;
                    } else if (charAt2 >= 'K' && charAt2 <= 'O') {
                        i = charAt2 + 16;
                    } else if (charAt2 < 'P' || charAt2 > 'T') {
                        if (charAt2 != 'U') {
                            if (charAt2 == 'V') {
                                charAt = '@';
                            } else if (charAt2 == 'W') {
                                charAt = '`';
                            } else if (charAt2 != 'X' && charAt2 != 'Y' && charAt2 != 'Z') {
                                throw C2961g.m16765a();
                            } else {
                                charAt = 127;
                            }
                        }
                        charAt = 0;
                    } else {
                        i = charAt2 + '+';
                    }
                } else if (charAt2 < 'A' || charAt2 > 'Z') {
                    throw C2961g.m16765a();
                } else {
                    i = charAt2 - '@';
                }
                charAt = (char) i;
            }
            sb.append(charAt);
            i2++;
        }
        return sb.toString();
    }

    /* renamed from: h */
    private static int[] m16524h(C2981a c2981a, int[] iArr) {
        int m16694k = c2981a.m16694k();
        int m16696i = c2981a.m16696i(0);
        int length = iArr.length;
        int i = m16696i;
        boolean z = false;
        int i2 = 0;
        while (m16696i < m16694k) {
            if (c2981a.m16698g(m16696i) != z) {
                iArr[i2] = iArr[i2] + 1;
            } else {
                if (i2 != length - 1) {
                    i2++;
                } else if (m16522j(iArr) == 148 && c2981a.m16692m(Math.max(0, i - ((m16696i - i) / 2)), i, false)) {
                    return new int[]{i, m16696i};
                } else {
                    i += iArr[0] + iArr[1];
                    int i3 = i2 - 1;
                    System.arraycopy(iArr, 2, iArr, 0, i3);
                    iArr[i3] = 0;
                    iArr[i2] = 0;
                    i2--;
                }
                iArr[i2] = 1;
                z = !z;
            }
            m16696i++;
        }
        throw C2964j.m16756a();
    }

    /* renamed from: i */
    private static char m16523i(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = f12643a;
            if (i2 >= iArr.length) {
                if (i != 148) {
                    throw C2964j.m16756a();
                }
                return '*';
            } else if (iArr[i2] == i) {
                return "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(i2);
            } else {
                i2++;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x002f, code lost:
        if (r1 >= r0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0031, code lost:
        if (r4 <= 0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0033, code lost:
        r2 = r10[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0035, code lost:
        if (r2 <= r3) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0037, code lost:
        r4 = r4 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x003b, code lost:
        if ((r2 << 1) < r6) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x003d, code lost:
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x003e, code lost:
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0041, code lost:
        return r5;
     */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int m16522j(int[] iArr) {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            for (int i4 : iArr) {
                if (i4 < i3 && i4 > i2) {
                    i3 = i4;
                }
            }
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            for (int i8 = 0; i8 < length; i8++) {
                int i9 = iArr[i8];
                if (i9 > i3) {
                    i6 |= 1 << ((length - 1) - i8);
                    i5++;
                    i7 += i9;
                }
            }
            if (i5 == 3) {
                break;
            } else if (i5 <= 3) {
                return -1;
            } else {
                i2 = i3;
            }
        }
    }

    @Override // p063c.p120j.p197d.p209x.AbstractC3029k
    /* renamed from: b */
    public C2969o mo16431b(int i, C2981a c2981a, Map<EnumC2959e, ?> map) {
        int[] m16524h;
        int[] iArr = this.f12647e;
        Arrays.fill(iArr, 0);
        StringBuilder sb = this.f12646d;
        sb.setLength(0);
        int m16696i = c2981a.m16696i(m16524h(c2981a, iArr)[1]);
        int m16694k = c2981a.m16694k();
        while (true) {
            AbstractC3029k.m16502e(c2981a, m16696i, iArr);
            int m16522j = m16522j(iArr);
            if (m16522j >= 0) {
                char m16523i = m16523i(m16522j);
                sb.append(m16523i);
                int i2 = m16696i;
                for (int i3 : iArr) {
                    i2 += i3;
                }
                int m16696i2 = c2981a.m16696i(i2);
                if (m16523i == '*') {
                    sb.setLength(sb.length() - 1);
                    int i4 = 0;
                    for (int i5 : iArr) {
                        i4 += i5;
                    }
                    int i6 = (m16696i2 - m16696i) - i4;
                    if (m16696i2 != m16694k && (i6 << 1) < i4) {
                        throw C2964j.m16756a();
                    }
                    if (this.f12644b) {
                        int length = sb.length() - 1;
                        int i7 = 0;
                        for (int i8 = 0; i8 < length; i8++) {
                            i7 += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(this.f12646d.charAt(i8));
                        }
                        if (sb.charAt(length) != "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(i7 % 43)) {
                            throw C2958d.m16766a();
                        }
                        sb.setLength(length);
                    }
                    if (sb.length() == 0) {
                        throw C2964j.m16756a();
                    }
                    float f = i;
                    return new C2969o(this.f12645c ? m16525g(sb) : sb.toString(), null, new C2971q[]{new C2971q((m16524h[1] + m16524h[0]) / 2.0f, f), new C2971q(m16696i + (i4 / 2.0f), f)}, EnumC2955a.CODE_39);
                }
                m16696i = m16696i2;
            } else {
                throw C2964j.m16756a();
            }
        }
    }
}
