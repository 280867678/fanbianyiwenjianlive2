package p063c.p118i.p195d.p207x;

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
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: c.i.d.x.d */
/* loaded from: classes.dex */
public final class C2998d extends AbstractC3005k {

    /* renamed from: a */
    private static final char[] f12620a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".toCharArray();

    /* renamed from: b */
    static final int[] f12621b;

    /* renamed from: c */
    private static final int f12622c;

    /* renamed from: d */
    private final StringBuilder f12623d = new StringBuilder(20);

    /* renamed from: e */
    private final int[] f12624e = new int[6];

    static {
        int[] iArr = {276, 328, 324, 322, 296, 292, 290, 336, 274, 266, 424, 420, 418, 404, 402, 394, 360, 356, 354, 308, 282, 344, 332, 326, IjkMediaCodecInfo.RANK_SECURE, 278, 436, 434, 428, 422, 406, 410, 364, 358, 310, 314, 302, 468, 466, 458, 366, 374, 430, 294, 474, 470, 306, 350};
        f12621b = iArr;
        f12622c = iArr[47];
    }

    /* renamed from: g */
    private static void m15514g(CharSequence charSequence) {
        int length = charSequence.length();
        m15513h(charSequence, length - 2, 20);
        m15513h(charSequence, length - 1, 15);
    }

    /* renamed from: h */
    private static void m15513h(CharSequence charSequence, int i, int i2) {
        int i3 = 0;
        int i4 = 1;
        for (int i5 = i - 1; i5 >= 0; i5--) {
            i3 += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(charSequence.charAt(i5)) * i4;
            i4++;
            if (i4 > i2) {
                i4 = 1;
            }
        }
        if (charSequence.charAt(i) == f12620a[i3 % 47]) {
            return;
        }
        throw C2934d.m15759a();
    }

    /* renamed from: i */
    private static String m15512i(CharSequence charSequence) {
        int i;
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        int i2 = 0;
        while (i2 < length) {
            char charAt = charSequence.charAt(i2);
            if (charAt >= 'a' && charAt <= 'd') {
                if (i2 >= length - 1) {
                    throw C2937g.m15758a();
                }
                i2++;
                char charAt2 = charSequence.charAt(i2);
                switch (charAt) {
                    case 'a':
                        if (charAt2 >= 'A' && charAt2 <= 'Z') {
                            i = charAt2 - '@';
                            charAt = (char) i;
                            break;
                        } else {
                            throw C2937g.m15758a();
                        }
                        break;
                    case 'b':
                        if (charAt2 >= 'A' && charAt2 <= 'E') {
                            i = charAt2 - '&';
                        } else if (charAt2 >= 'F' && charAt2 <= 'J') {
                            i = charAt2 - 11;
                        } else if (charAt2 >= 'K' && charAt2 <= 'O') {
                            i = charAt2 + 16;
                        } else if (charAt2 >= 'P' && charAt2 <= 'S') {
                            i = charAt2 + '+';
                        } else if (charAt2 >= 'T' && charAt2 <= 'Z') {
                            charAt = 127;
                            break;
                        } else {
                            throw C2937g.m15758a();
                        }
                        charAt = (char) i;
                        break;
                    case 'c':
                        if (charAt2 >= 'A' && charAt2 <= 'O') {
                            i = charAt2 - ' ';
                            charAt = (char) i;
                            break;
                        } else if (charAt2 != 'Z') {
                            throw C2937g.m15758a();
                        } else {
                            charAt = ':';
                            break;
                        }
                    case 'd':
                        if (charAt2 >= 'A' && charAt2 <= 'Z') {
                            i = charAt2 + ' ';
                            charAt = (char) i;
                            break;
                        } else {
                            throw C2937g.m15758a();
                        }
                    default:
                        charAt = 0;
                        break;
                }
            }
            sb.append(charAt);
            i2++;
        }
        return sb.toString();
    }

    /* renamed from: j */
    private int[] m15511j(C2957a c2957a) {
        int m15687k = c2957a.m15687k();
        int m15689i = c2957a.m15689i(0);
        Arrays.fill(this.f12624e, 0);
        int[] iArr = this.f12624e;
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
                } else if (m15509l(iArr) == f12622c) {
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

    /* renamed from: k */
    private static char m15510k(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = f12621b;
            if (i2 < iArr.length) {
                if (iArr[i2] == i) {
                    return f12620a[i2];
                }
                i2++;
            } else {
                throw C2940j.m15749a();
            }
        }
    }

    /* renamed from: l */
    private static int m15509l(int[] iArr) {
        int i = 0;
        for (int i2 : iArr) {
            i += i2;
        }
        int length = iArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            int round = Math.round((iArr[i4] * 9.0f) / i);
            if (round <= 0 || round > 4) {
                return -1;
            }
            if ((i4 & 1) == 0) {
                for (int i5 = 0; i5 < round; i5++) {
                    i3 = (i3 << 1) | 1;
                }
            } else {
                i3 <<= round;
            }
        }
        return i3;
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC3005k
    /* renamed from: b */
    public C2945o mo15424b(int i, C2957a c2957a, Map<EnumC2935e, ?> map) {
        int[] m15511j;
        int m15689i = c2957a.m15689i(m15511j(c2957a)[1]);
        int m15687k = c2957a.m15687k();
        int[] iArr = this.f12624e;
        Arrays.fill(iArr, 0);
        StringBuilder sb = this.f12623d;
        sb.setLength(0);
        while (true) {
            AbstractC3005k.m15495e(c2957a, m15689i, iArr);
            int m15509l = m15509l(iArr);
            if (m15509l >= 0) {
                char m15510k = m15510k(m15509l);
                sb.append(m15510k);
                int i2 = m15689i;
                for (int i3 : iArr) {
                    i2 += i3;
                }
                int m15689i2 = c2957a.m15689i(i2);
                if (m15510k == '*') {
                    sb.deleteCharAt(sb.length() - 1);
                    int i4 = 0;
                    for (int i5 : iArr) {
                        i4 += i5;
                    }
                    if (m15689i2 == m15687k || !c2957a.m15691g(m15689i2)) {
                        throw C2940j.m15749a();
                    }
                    if (sb.length() < 2) {
                        throw C2940j.m15749a();
                    }
                    m15514g(sb);
                    sb.setLength(sb.length() - 2);
                    float f = i;
                    return new C2945o(m15512i(sb), null, new C2947q[]{new C2947q((m15511j[1] + m15511j[0]) / 2.0f, f), new C2947q(m15689i + (i4 / 2.0f), f)}, EnumC2931a.CODE_93);
                }
                m15689i = m15689i2;
            } else {
                throw C2940j.m15749a();
            }
        }
    }
}
