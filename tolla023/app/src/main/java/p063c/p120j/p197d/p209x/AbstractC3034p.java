package p063c.p120j.p197d.p209x;

import java.util.Arrays;
import java.util.Map;
import p063c.p120j.p197d.AbstractC2968n;
import p063c.p120j.p197d.AbstractC2972r;
import p063c.p120j.p197d.C2958d;
import p063c.p120j.p197d.C2961g;
import p063c.p120j.p197d.C2964j;
import p063c.p120j.p197d.C2969o;
import p063c.p120j.p197d.C2971q;
import p063c.p120j.p197d.EnumC2955a;
import p063c.p120j.p197d.EnumC2959e;
import p063c.p120j.p197d.EnumC2970p;
import p063c.p120j.p197d.p201u.C2981a;

/* renamed from: c.j.d.x.p */
/* loaded from: classes.dex */
public abstract class AbstractC3034p extends AbstractC3029k {

    /* renamed from: a */
    static final int[] f12674a = {1, 1, 1};

    /* renamed from: b */
    static final int[] f12675b = {1, 1, 1, 1, 1};

    /* renamed from: c */
    static final int[] f12676c = {1, 1, 1, 1, 1, 1};

    /* renamed from: d */
    static final int[][] f12677d;

    /* renamed from: e */
    static final int[][] f12678e;

    /* renamed from: f */
    private final StringBuilder f12679f = new StringBuilder(20);

    /* renamed from: g */
    private final C3033o f12680g = new C3033o();

    /* renamed from: h */
    private final C3025g f12681h = new C3025g();

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        f12677d = iArr;
        int[][] iArr2 = new int[20];
        f12678e = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i = 10; i < 20; i++) {
            int[] iArr3 = f12677d[i - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i2 = 0; i2 < iArr3.length; i2++) {
                iArr4[i2] = iArr3[(iArr3.length - i2) - 1];
            }
            f12678e[i] = iArr4;
        }
    }

    /* renamed from: h */
    static boolean m16489h(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i = length - 1;
        return m16483q(charSequence.subSequence(0, i)) == Character.digit(charSequence.charAt(i), 10);
    }

    /* renamed from: i */
    public static int m16488i(C2981a c2981a, int[] iArr, int i, int[][] iArr2) {
        AbstractC3029k.m16502e(c2981a, i, iArr);
        int length = iArr2.length;
        float f = 0.48f;
        int i2 = -1;
        for (int i3 = 0; i3 < length; i3++) {
            float m16503d = AbstractC3029k.m16503d(iArr, iArr2[i3], 0.7f);
            if (m16503d < f) {
                i2 = i3;
                f = m16503d;
            }
        }
        if (i2 >= 0) {
            return i2;
        }
        throw C2964j.m16756a();
    }

    /* renamed from: m */
    public static int[] m16486m(C2981a c2981a, int i, boolean z, int[] iArr) {
        return m16485n(c2981a, i, z, iArr, new int[iArr.length]);
    }

    /* renamed from: n */
    private static int[] m16485n(C2981a c2981a, int i, boolean z, int[] iArr, int[] iArr2) {
        int m16694k = c2981a.m16694k();
        int m16695j = z ? c2981a.m16695j(i) : c2981a.m16696i(i);
        int length = iArr.length;
        boolean z2 = z;
        int i2 = 0;
        int i3 = m16695j;
        while (m16695j < m16694k) {
            if (c2981a.m16698g(m16695j) != z2) {
                iArr2[i2] = iArr2[i2] + 1;
            } else {
                if (i2 != length - 1) {
                    i2++;
                } else if (AbstractC3029k.m16503d(iArr2, iArr, 0.7f) < 0.48f) {
                    return new int[]{i3, m16695j};
                } else {
                    i3 += iArr2[0] + iArr2[1];
                    int i4 = i2 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i4);
                    iArr2[i4] = 0;
                    iArr2[i2] = 0;
                    i2--;
                }
                iArr2[i2] = 1;
                z2 = !z2;
            }
            m16695j++;
        }
        throw C2964j.m16756a();
    }

    /* renamed from: o */
    public static int[] m16484o(C2981a c2981a) {
        int[] iArr = new int[f12674a.length];
        int[] iArr2 = null;
        boolean z = false;
        int i = 0;
        while (!z) {
            int[] iArr3 = f12674a;
            Arrays.fill(iArr, 0, iArr3.length, 0);
            iArr2 = m16485n(c2981a, i, false, iArr3, iArr);
            int i2 = iArr2[0];
            int i3 = iArr2[1];
            int i4 = i2 - (i3 - i2);
            if (i4 >= 0) {
                z = c2981a.m16692m(i4, i2, false);
            }
            i = i3;
        }
        return iArr2;
    }

    /* renamed from: q */
    static int m16483q(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        for (int i2 = length - 1; i2 >= 0; i2 -= 2) {
            int charAt = charSequence.charAt(i2) - '0';
            if (charAt < 0 || charAt > 9) {
                throw C2961g.m16765a();
            }
            i += charAt;
        }
        int i3 = i * 3;
        for (int i4 = length - 2; i4 >= 0; i4 -= 2) {
            int charAt2 = charSequence.charAt(i4) - '0';
            if (charAt2 < 0 || charAt2 > 9) {
                throw C2961g.m16765a();
            }
            i3 += charAt2;
        }
        return (1000 - i3) % 10;
    }

    @Override // p063c.p120j.p197d.p209x.AbstractC3029k
    /* renamed from: b */
    public C2969o mo16431b(int i, C2981a c2981a, Map<EnumC2959e, ?> map) {
        return mo16487l(i, c2981a, m16484o(c2981a), map);
    }

    /* renamed from: g */
    public boolean mo16482g(String str) {
        return m16489h(str);
    }

    /* renamed from: j */
    int[] mo16481j(C2981a c2981a, int i) {
        return m16486m(c2981a, i, false, f12674a);
    }

    /* renamed from: k */
    public abstract int mo16480k(C2981a c2981a, int[] iArr, StringBuilder sb);

    /* renamed from: l */
    public C2969o mo16487l(int i, C2981a c2981a, int[] iArr, Map<EnumC2959e, ?> map) {
        int i2;
        String m16512c;
        int[] iArr2 = null;
        AbstractC2972r abstractC2972r = map == null ? null : (AbstractC2972r) map.get(EnumC2959e.NEED_RESULT_POINT_CALLBACK);
        boolean z = true;
        if (abstractC2972r != null) {
            abstractC2972r.m16739a(new C2971q((iArr[0] + iArr[1]) / 2.0f, i));
        }
        StringBuilder sb = this.f12679f;
        sb.setLength(0);
        int mo16480k = mo16480k(c2981a, iArr, sb);
        if (abstractC2972r != null) {
            abstractC2972r.m16739a(new C2971q(mo16480k, i));
        }
        int[] mo16481j = mo16481j(c2981a, mo16480k);
        if (abstractC2972r != null) {
            abstractC2972r.m16739a(new C2971q((mo16481j[0] + mo16481j[1]) / 2.0f, i));
        }
        int i3 = mo16481j[1];
        int i4 = (i3 - mo16481j[0]) + i3;
        if (i4 >= c2981a.m16694k() || !c2981a.m16692m(i3, i4, false)) {
            throw C2964j.m16756a();
        }
        String sb2 = sb.toString();
        if (sb2.length() < 8) {
            throw C2961g.m16765a();
        }
        if (!mo16482g(sb2)) {
            throw C2958d.m16766a();
        }
        EnumC2955a mo16479p = mo16479p();
        float f = i;
        C2969o c2969o = new C2969o(sb2, null, new C2971q[]{new C2971q((iArr[1] + iArr[0]) / 2.0f, f), new C2971q((mo16481j[1] + mo16481j[0]) / 2.0f, f)}, mo16479p);
        try {
            C2969o m16490a = this.f12680g.m16490a(i, c2981a, mo16481j[1]);
            c2969o.m16745h(EnumC2970p.UPC_EAN_EXTENSION, m16490a.m16747f());
            c2969o.m16746g(m16490a.m16749d());
            c2969o.m16752a(m16490a.m16748e());
            i2 = m16490a.m16747f().length();
        } catch (AbstractC2968n unused) {
            i2 = 0;
        }
        if (map != null) {
            iArr2 = (int[]) map.get(EnumC2959e.ALLOWED_EAN_EXTENSIONS);
        }
        if (iArr2 != null) {
            int length = iArr2.length;
            int i5 = 0;
            while (true) {
                if (i5 >= length) {
                    z = false;
                    break;
                } else if (i2 == iArr2[i5]) {
                    break;
                } else {
                    i5++;
                }
            }
            if (!z) {
                throw C2964j.m16756a();
            }
        }
        if ((mo16479p == EnumC2955a.EAN_13 || mo16479p == EnumC2955a.UPC_A) && (m16512c = this.f12681h.m16512c(sb2)) != null) {
            c2969o.m16745h(EnumC2970p.POSSIBLE_COUNTRY, m16512c);
        }
        return c2969o;
    }

    /* renamed from: p */
    abstract EnumC2955a mo16479p();
}
