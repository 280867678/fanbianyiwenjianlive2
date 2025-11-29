package p063c.p118i.p195d.p207x;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.taobao.sophix.PatchStatus;
import java.util.Arrays;
import java.util.Map;
import p063c.p118i.p195d.C2934d;
import p063c.p118i.p195d.C2937g;
import p063c.p118i.p195d.C2940j;
import p063c.p118i.p195d.C2945o;
import p063c.p118i.p195d.C2947q;
import p063c.p118i.p195d.EnumC2931a;
import p063c.p118i.p195d.EnumC2935e;
import p063c.p118i.p195d.p199u.C2957a;

/* renamed from: c.i.d.x.c */
/* loaded from: classes.dex */
public final class C2997c extends AbstractC3005k {

    /* renamed from: a */
    static final int[] f12615a = {52, 289, 97, 352, 49, 304, 112, 37, 292, 100, 265, 73, 328, 25, 280, 88, 13, 268, 76, 28, 259, 67, 322, 19, 274, 82, 7, 262, 70, 22, 385, 193, 448, 145, 400, 208, PatchStatus.CODE_LOAD_LIB_JSON, 388, 196, 168, 162, 138, 42};

    /* renamed from: b */
    private final boolean f12616b;

    /* renamed from: c */
    private final boolean f12617c;

    /* renamed from: d */
    private final StringBuilder f12618d;

    /* renamed from: e */
    private final int[] f12619e;

    public C2997c() {
        this(false);
    }

    public C2997c(boolean z) {
        this(z, false);
    }

    public C2997c(boolean z, boolean z2) {
        this.f12616b = z;
        this.f12617c = z2;
        this.f12618d = new StringBuilder(20);
        this.f12619e = new int[9];
    }

    /* renamed from: g */
    private static String m15518g(CharSequence charSequence) {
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
                                    throw C2937g.m15758a();
                                } else {
                                    charAt = ':';
                                }
                            }
                            charAt = 0;
                        } else if (charAt2 < 'A' || charAt2 > 'Z') {
                            throw C2937g.m15758a();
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
                                throw C2937g.m15758a();
                            } else {
                                charAt = 127;
                            }
                        }
                        charAt = 0;
                    } else {
                        i = charAt2 + '+';
                    }
                } else if (charAt2 < 'A' || charAt2 > 'Z') {
                    throw C2937g.m15758a();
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
    private static int[] m15517h(C2957a c2957a, int[] iArr) {
        int m15687k = c2957a.m15687k();
        int m15689i = c2957a.m15689i(0);
        int length = iArr.length;
        int i = m15689i;
        boolean z = false;
        int i2 = 0;
        while (m15689i < m15687k) {
            if (c2957a.m15691g(m15689i) != z) {
                iArr[i2] = iArr[i2] + 1;
            } else {
                if (i2 != length - 1) {
                    i2++;
                } else if (m15515j(iArr) == 148 && c2957a.m15685n(Math.max(0, i - ((m15689i - i) / 2)), i, false)) {
                    return new int[]{i, m15689i};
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
            m15689i++;
        }
        throw C2940j.m15749a();
    }

    /* renamed from: i */
    private static char m15516i(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = f12615a;
            if (i2 >= iArr.length) {
                if (i != 148) {
                    throw C2940j.m15749a();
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
    private static int m15515j(int[] iArr) {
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

    @Override // p063c.p118i.p195d.p207x.AbstractC3005k
    /* renamed from: b */
    public C2945o mo15424b(int i, C2957a c2957a, Map<EnumC2935e, ?> map) {
        int[] m15517h;
        int[] iArr = this.f12619e;
        Arrays.fill(iArr, 0);
        StringBuilder sb = this.f12618d;
        sb.setLength(0);
        int m15689i = c2957a.m15689i(m15517h(c2957a, iArr)[1]);
        int m15687k = c2957a.m15687k();
        while (true) {
            AbstractC3005k.m15495e(c2957a, m15689i, iArr);
            int m15515j = m15515j(iArr);
            if (m15515j >= 0) {
                char m15516i = m15516i(m15515j);
                sb.append(m15516i);
                int i2 = m15689i;
                for (int i3 : iArr) {
                    i2 += i3;
                }
                int m15689i2 = c2957a.m15689i(i2);
                if (m15516i == '*') {
                    sb.setLength(sb.length() - 1);
                    int i4 = 0;
                    for (int i5 : iArr) {
                        i4 += i5;
                    }
                    int i6 = (m15689i2 - m15689i) - i4;
                    if (m15689i2 != m15687k && (i6 << 1) < i4) {
                        throw C2940j.m15749a();
                    }
                    if (this.f12616b) {
                        int length = sb.length() - 1;
                        int i7 = 0;
                        for (int i8 = 0; i8 < length; i8++) {
                            i7 += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(this.f12618d.charAt(i8));
                        }
                        if (sb.charAt(length) != "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(i7 % 43)) {
                            throw C2934d.m15759a();
                        }
                        sb.setLength(length);
                    }
                    if (sb.length() == 0) {
                        throw C2940j.m15749a();
                    }
                    float f = i;
                    return new C2945o(this.f12617c ? m15518g(sb) : sb.toString(), null, new C2947q[]{new C2947q((m15517h[1] + m15517h[0]) / 2.0f, f), new C2947q(m15689i + (i4 / 2.0f), f)}, EnumC2931a.CODE_39);
                }
                m15689i = m15689i2;
            } else {
                throw C2940j.m15749a();
            }
        }
    }
}
