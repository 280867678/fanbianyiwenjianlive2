package p063c.p120j.p197d.p209x;

import java.util.Map;
import p063c.p120j.p197d.C2961g;
import p063c.p120j.p197d.C2964j;
import p063c.p120j.p197d.C2969o;
import p063c.p120j.p197d.C2971q;
import p063c.p120j.p197d.EnumC2955a;
import p063c.p120j.p197d.EnumC2959e;
import p063c.p120j.p197d.p201u.C2981a;

/* renamed from: c.j.d.x.h */
/* loaded from: classes.dex */
public final class C3026h extends AbstractC3029k {

    /* renamed from: a */
    private static final int[] f12658a = {6, 8, 10, 12, 14};

    /* renamed from: b */
    private static final int[] f12659b = {1, 1, 1, 1};

    /* renamed from: c */
    private static final int[][] f12660c = {new int[]{1, 1, 2}, new int[]{1, 1, 3}};

    /* renamed from: d */
    private static final int[][] f12661d = {new int[]{1, 1, 2, 2, 1}, new int[]{2, 1, 1, 1, 2}, new int[]{1, 2, 1, 1, 2}, new int[]{2, 2, 1, 1, 1}, new int[]{1, 1, 2, 1, 2}, new int[]{2, 1, 2, 1, 1}, new int[]{1, 2, 2, 1, 1}, new int[]{1, 1, 1, 2, 2}, new int[]{2, 1, 1, 2, 1}, new int[]{1, 2, 1, 2, 1}, new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    /* renamed from: e */
    private int f12662e = -1;

    /* renamed from: g */
    private static int m16511g(int[] iArr) {
        int length = f12661d.length;
        float f = 0.38f;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            float m16503d = AbstractC3029k.m16503d(iArr, f12661d[i2], 0.5f);
            if (m16503d < f) {
                i = i2;
                f = m16503d;
            } else if (m16503d == f) {
                i = -1;
            }
        }
        if (i >= 0) {
            return i % 10;
        }
        throw C2964j.m16756a();
    }

    /* renamed from: h */
    private int[] m16510h(C2981a c2981a) {
        int i;
        int[] m16507k;
        c2981a.m16690p();
        try {
            try {
                m16507k = m16507k(c2981a, m16506l(c2981a), f12660c[0]);
            } catch (C2964j unused) {
                m16507k = m16507k(c2981a, i, f12660c[1]);
            }
            m16505m(c2981a, m16507k[0]);
            int i2 = m16507k[0];
            m16507k[0] = c2981a.m16694k() - m16507k[1];
            m16507k[1] = c2981a.m16694k() - i2;
            return m16507k;
        } finally {
            c2981a.m16690p();
        }
    }

    /* renamed from: i */
    private static void m16509i(C2981a c2981a, int i, int i2, StringBuilder sb) {
        int[] iArr = new int[10];
        int[] iArr2 = new int[5];
        int[] iArr3 = new int[5];
        while (i < i2) {
            AbstractC3029k.m16502e(c2981a, i, iArr);
            for (int i3 = 0; i3 < 5; i3++) {
                int i4 = i3 * 2;
                iArr2[i3] = iArr[i4];
                iArr3[i3] = iArr[i4 + 1];
            }
            sb.append((char) (m16511g(iArr2) + 48));
            sb.append((char) (m16511g(iArr3) + 48));
            for (int i5 = 0; i5 < 10; i5++) {
                i += iArr[i5];
            }
        }
    }

    /* renamed from: j */
    private int[] m16508j(C2981a c2981a) {
        int[] m16507k = m16507k(c2981a, m16506l(c2981a), f12659b);
        this.f12662e = (m16507k[1] - m16507k[0]) / 4;
        m16505m(c2981a, m16507k[0]);
        return m16507k;
    }

    /* renamed from: k */
    private static int[] m16507k(C2981a c2981a, int i, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int m16694k = c2981a.m16694k();
        int i2 = i;
        boolean z = false;
        int i3 = 0;
        while (i < m16694k) {
            if (c2981a.m16698g(i) != z) {
                iArr2[i3] = iArr2[i3] + 1;
            } else {
                if (i3 != length - 1) {
                    i3++;
                } else if (AbstractC3029k.m16503d(iArr2, iArr, 0.5f) < 0.38f) {
                    return new int[]{i2, i};
                } else {
                    i2 += iArr2[0] + iArr2[1];
                    int i4 = i3 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i4);
                    iArr2[i4] = 0;
                    iArr2[i3] = 0;
                    i3--;
                }
                iArr2[i3] = 1;
                z = !z;
            }
            i++;
        }
        throw C2964j.m16756a();
    }

    /* renamed from: l */
    private static int m16506l(C2981a c2981a) {
        int m16694k = c2981a.m16694k();
        int m16696i = c2981a.m16696i(0);
        if (m16696i != m16694k) {
            return m16696i;
        }
        throw C2964j.m16756a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001b, code lost:
        return;
     */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m16505m(C2981a c2981a, int i) {
        int i2 = this.f12662e * 10;
        if (i2 >= i) {
            i2 = i;
        }
        for (int i3 = i - 1; i2 > 0 && i3 >= 0 && !c2981a.m16698g(i3); i3--) {
            i2--;
        }
        throw C2964j.m16756a();
    }

    @Override // p063c.p120j.p197d.p209x.AbstractC3029k
    /* renamed from: b */
    public C2969o mo16431b(int i, C2981a c2981a, Map<EnumC2959e, ?> map) {
        boolean z;
        int[] m16508j = m16508j(c2981a);
        int[] m16510h = m16510h(c2981a);
        StringBuilder sb = new StringBuilder(20);
        m16509i(c2981a, m16508j[1], m16510h[0], sb);
        String sb2 = sb.toString();
        int[] iArr = map != null ? (int[]) map.get(EnumC2959e.ALLOWED_LENGTHS) : null;
        if (iArr == null) {
            iArr = f12658a;
        }
        int length = sb2.length();
        int length2 = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= length2) {
                z = false;
                break;
            }
            int i4 = iArr[i2];
            if (length == i4) {
                z = true;
                break;
            }
            if (i4 > i3) {
                i3 = i4;
            }
            i2++;
        }
        if (!z && length > i3) {
            z = true;
        }
        if (z) {
            float f = i;
            return new C2969o(sb2, null, new C2971q[]{new C2971q(m16508j[1], f), new C2971q(m16510h[0], f)}, EnumC2955a.ITF);
        }
        throw C2961g.m16765a();
    }
}
