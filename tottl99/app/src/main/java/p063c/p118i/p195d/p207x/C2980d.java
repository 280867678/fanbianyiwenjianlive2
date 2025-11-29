package p063c.p118i.p195d.p207x;

import java.util.Arrays;
import java.util.Map;
import p063c.p118i.p195d.C2916d;
import p063c.p118i.p195d.C2919g;
import p063c.p118i.p195d.C2922j;
import p063c.p118i.p195d.C2927o;
import p063c.p118i.p195d.C2929q;
import p063c.p118i.p195d.EnumC2913a;
import p063c.p118i.p195d.EnumC2917e;
import p063c.p118i.p195d.p199u.C2939a;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: c.i.d.x.d */
/* loaded from: classes.dex */
public final class C2980d extends AbstractC2987k {

    /* renamed from: a */
    private static final char[] f12614a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".toCharArray();

    /* renamed from: b */
    static final int[] f12615b;

    /* renamed from: c */
    private static final int f12616c;

    /* renamed from: d */
    private final StringBuilder f12617d = new StringBuilder(20);

    /* renamed from: e */
    private final int[] f12618e = new int[6];

    static {
        int[] iArr = {276, 328, 324, 322, 296, 292, 290, 336, 274, 266, 424, 420, 418, 404, 402, 394, 360, 356, 354, 308, 282, 344, 332, 326, IjkMediaCodecInfo.RANK_SECURE, 278, 436, 434, 428, 422, 406, 410, 364, 358, 310, 314, 302, 468, 466, 458, 366, 374, 430, 294, 474, 470, 306, 350};
        f12615b = iArr;
        f12616c = iArr[47];
    }

    /* renamed from: g */
    private static void m14211g(CharSequence charSequence) {
        int length = charSequence.length();
        m14212h(charSequence, length - 2, 20);
        m14212h(charSequence, length - 1, 15);
    }

    /* renamed from: h */
    private static void m14212h(CharSequence charSequence, int i, int i2) {
        int i3 = 0;
        int i4 = 1;
        for (int i5 = i - 1; i5 >= 0; i5--) {
            i3 += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(charSequence.charAt(i5)) * i4;
            i4++;
            if (i4 > i2) {
                i4 = 1;
            }
        }
        if (charSequence.charAt(i) == f12614a[i3 % 47]) {
            return;
        }
        throw C2916d.m13950a();
    }

    /* renamed from: i */
    private static String m14213i(CharSequence charSequence) {
        int i;
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        int i2 = 0;
        while (i2 < length) {
            char charAt = charSequence.charAt(i2);
            if (charAt >= 'a' && charAt <= 'd') {
                if (i2 >= length - 1) {
                    throw C2919g.m13951a();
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
                            throw C2919g.m13951a();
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
                            throw C2919g.m13951a();
                        }
                        charAt = (char) i;
                        break;
                    case 'c':
                        if (charAt2 >= 'A' && charAt2 <= 'O') {
                            i = charAt2 - ' ';
                            charAt = (char) i;
                            break;
                        } else if (charAt2 != 'Z') {
                            throw C2919g.m13951a();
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
                            throw C2919g.m13951a();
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
    private int[] m14214j(C2939a c2939a) {
        int mo10177k = c2939a.mo10177k();
        int mo10175i = c2939a.mo10175i(0);
        Arrays.fill(this.f12618e, 0);
        int[] iArr = this.f12618e;
        int length = iArr.length;
        int i = mo10175i;
        boolean z = false;
        int i2 = 0;
        while (mo10175i < mo10177k) {
            if (c2939a.mo10172g(mo10175i) != z) {
                iArr[i2] = iArr[i2] + 1;
            } else {
                if (i2 != length - 1) {
                    i2++;
                } else if (m14216l(iArr) == f12616c) {
                    return new int[]{i, mo10175i};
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
            mo10175i++;
        }
        throw C2922j.m13963a();
    }

    /* renamed from: k */
    private static char m14215k(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = f12615b;
            if (i2 < iArr.length) {
                if (iArr[i2] == i) {
                    return f12614a[i2];
                }
                i2++;
            } else {
                throw C2922j.m13963a();
            }
        }
    }

    /* renamed from: l */
    private static int m14216l(int[] iArr) {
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

    @Override // p063c.p118i.p195d.p207x.AbstractC2987k
    /* renamed from: b */
    public C2927o mo10279b(int i, C2939a c2939a, Map<EnumC2917e, ?> map) {
        int[] m14214j;
        int mo10175i = c2939a.mo10175i(m14214j(c2939a)[1]);
        int mo10177k = c2939a.mo10177k();
        int[] iArr = this.f12618e;
        Arrays.fill(iArr, 0);
        StringBuilder sb = this.f12617d;
        sb.setLength(0);
        while (true) {
            AbstractC2987k.m14238e(c2939a, mo10175i, iArr);
            int m14216l = m14216l(iArr);
            if (m14216l >= 0) {
                char m14215k = m14215k(m14216l);
                sb.append(m14215k);
                int i2 = mo10175i;
                for (int i3 : iArr) {
                    i2 += i3;
                }
                int mo10175i2 = c2939a.mo10175i(i2);
                if (m14215k == '*') {
                    sb.deleteCharAt(sb.length() - 1);
                    int i4 = 0;
                    for (int i5 : iArr) {
                        i4 += i5;
                    }
                    if (mo10175i2 == mo10177k || !c2939a.mo10172g(mo10175i2)) {
                        throw C2922j.m13963a();
                    }
                    if (sb.length() < 2) {
                        throw C2922j.m13963a();
                    }
                    m14211g(sb);
                    sb.setLength(sb.length() - 2);
                    float f = i;
                    return new C2927o(m14213i(sb), null, new C2929q[]{new C2929q((m14214j[1] + m14214j[0]) / 2.0f, f), new C2929q(mo10175i + (i4 / 2.0f), f)}, EnumC2913a.CODE_93);
                }
                mo10175i = mo10175i2;
            } else {
                throw C2922j.m13963a();
            }
        }
    }
}
