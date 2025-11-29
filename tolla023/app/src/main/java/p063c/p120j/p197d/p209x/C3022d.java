package p063c.p120j.p197d.p209x;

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
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: c.j.d.x.d */
/* loaded from: classes.dex */
public final class C3022d extends AbstractC3029k {

    /* renamed from: a */
    private static final char[] f12648a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".toCharArray();

    /* renamed from: b */
    static final int[] f12649b;

    /* renamed from: c */
    private static final int f12650c;

    /* renamed from: d */
    private final StringBuilder f12651d = new StringBuilder(20);

    /* renamed from: e */
    private final int[] f12652e = new int[6];

    static {
        int[] iArr = {276, 328, 324, 322, 296, 292, 290, 336, 274, 266, 424, 420, 418, 404, 402, 394, 360, 356, 354, 308, 282, 344, 332, 326, IjkMediaCodecInfo.RANK_SECURE, 278, 436, 434, 428, 422, 406, 410, 364, 358, 310, 314, 302, 468, 466, 458, 366, 374, 430, 294, 474, 470, 306, 350};
        f12649b = iArr;
        f12650c = iArr[47];
    }

    /* renamed from: g */
    private static void m16521g(CharSequence charSequence) {
        int length = charSequence.length();
        m16520h(charSequence, length - 2, 20);
        m16520h(charSequence, length - 1, 15);
    }

    /* renamed from: h */
    private static void m16520h(CharSequence charSequence, int i, int i2) {
        int i3 = 0;
        int i4 = 1;
        for (int i5 = i - 1; i5 >= 0; i5--) {
            i3 += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(charSequence.charAt(i5)) * i4;
            i4++;
            if (i4 > i2) {
                i4 = 1;
            }
        }
        if (charSequence.charAt(i) == f12648a[i3 % 47]) {
            return;
        }
        throw C2958d.m16766a();
    }

    /* renamed from: i */
    private static String m16519i(CharSequence charSequence) {
        int i;
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        int i2 = 0;
        while (i2 < length) {
            char charAt = charSequence.charAt(i2);
            if (charAt >= 'a' && charAt <= 'd') {
                if (i2 >= length - 1) {
                    throw C2961g.m16765a();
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
                            throw C2961g.m16765a();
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
                            throw C2961g.m16765a();
                        }
                        charAt = (char) i;
                        break;
                    case 'c':
                        if (charAt2 >= 'A' && charAt2 <= 'O') {
                            i = charAt2 - ' ';
                            charAt = (char) i;
                            break;
                        } else if (charAt2 != 'Z') {
                            throw C2961g.m16765a();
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
                            throw C2961g.m16765a();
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
    private int[] m16518j(C2981a c2981a) {
        int m16694k = c2981a.m16694k();
        int m16696i = c2981a.m16696i(0);
        Arrays.fill(this.f12652e, 0);
        int[] iArr = this.f12652e;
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
                } else if (m16516l(iArr) == f12650c) {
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

    /* renamed from: k */
    private static char m16517k(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = f12649b;
            if (i2 < iArr.length) {
                if (iArr[i2] == i) {
                    return f12648a[i2];
                }
                i2++;
            } else {
                throw C2964j.m16756a();
            }
        }
    }

    /* renamed from: l */
    private static int m16516l(int[] iArr) {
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

    @Override // p063c.p120j.p197d.p209x.AbstractC3029k
    /* renamed from: b */
    public C2969o mo16431b(int i, C2981a c2981a, Map<EnumC2959e, ?> map) {
        int[] m16518j;
        int m16696i = c2981a.m16696i(m16518j(c2981a)[1]);
        int m16694k = c2981a.m16694k();
        int[] iArr = this.f12652e;
        Arrays.fill(iArr, 0);
        StringBuilder sb = this.f12651d;
        sb.setLength(0);
        while (true) {
            AbstractC3029k.m16502e(c2981a, m16696i, iArr);
            int m16516l = m16516l(iArr);
            if (m16516l >= 0) {
                char m16517k = m16517k(m16516l);
                sb.append(m16517k);
                int i2 = m16696i;
                for (int i3 : iArr) {
                    i2 += i3;
                }
                int m16696i2 = c2981a.m16696i(i2);
                if (m16517k == '*') {
                    sb.deleteCharAt(sb.length() - 1);
                    int i4 = 0;
                    for (int i5 : iArr) {
                        i4 += i5;
                    }
                    if (m16696i2 == m16694k || !c2981a.m16698g(m16696i2)) {
                        throw C2964j.m16756a();
                    }
                    if (sb.length() < 2) {
                        throw C2964j.m16756a();
                    }
                    m16521g(sb);
                    sb.setLength(sb.length() - 2);
                    float f = i;
                    return new C2969o(m16519i(sb), null, new C2971q[]{new C2971q((m16518j[1] + m16518j[0]) / 2.0f, f), new C2971q(m16696i + (i4 / 2.0f), f)}, EnumC2955a.CODE_93);
                }
                m16696i = m16696i2;
            } else {
                throw C2964j.m16756a();
            }
        }
    }
}
