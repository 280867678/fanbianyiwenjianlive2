package p063c.p118i.p195d.p207x;

import java.util.Map;
import p063c.p118i.p195d.C2937g;
import p063c.p118i.p195d.C2940j;
import p063c.p118i.p195d.C2945o;
import p063c.p118i.p195d.C2947q;
import p063c.p118i.p195d.EnumC2931a;
import p063c.p118i.p195d.EnumC2935e;
import p063c.p118i.p195d.p199u.C2957a;

/* renamed from: c.i.d.x.h */
/* loaded from: classes.dex */
public final class C3002h extends AbstractC3005k {

    /* renamed from: a */
    private static final int[] f12630a = {6, 8, 10, 12, 14};

    /* renamed from: b */
    private static final int[] f12631b = {1, 1, 1, 1};

    /* renamed from: c */
    private static final int[][] f12632c = {new int[]{1, 1, 2}, new int[]{1, 1, 3}};

    /* renamed from: d */
    private static final int[][] f12633d = {new int[]{1, 1, 2, 2, 1}, new int[]{2, 1, 1, 1, 2}, new int[]{1, 2, 1, 1, 2}, new int[]{2, 2, 1, 1, 1}, new int[]{1, 1, 2, 1, 2}, new int[]{2, 1, 2, 1, 1}, new int[]{1, 2, 2, 1, 1}, new int[]{1, 1, 1, 2, 2}, new int[]{2, 1, 1, 2, 1}, new int[]{1, 2, 1, 2, 1}, new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    /* renamed from: e */
    private int f12634e = -1;

    /* renamed from: g */
    private static int m15504g(int[] iArr) {
        int length = f12633d.length;
        float f = 0.38f;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            float m15496d = AbstractC3005k.m15496d(iArr, f12633d[i2], 0.5f);
            if (m15496d < f) {
                i = i2;
                f = m15496d;
            } else if (m15496d == f) {
                i = -1;
            }
        }
        if (i >= 0) {
            return i % 10;
        }
        throw C2940j.m15749a();
    }

    /* renamed from: h */
    private int[] m15503h(C2957a c2957a) {
        int i;
        int[] m15500k;
        c2957a.m15683p();
        try {
            try {
                m15500k = m15500k(c2957a, m15499l(c2957a), f12632c[0]);
            } catch (C2940j unused) {
                m15500k = m15500k(c2957a, i, f12632c[1]);
            }
            m15498m(c2957a, m15500k[0]);
            int i2 = m15500k[0];
            m15500k[0] = c2957a.m15687k() - m15500k[1];
            m15500k[1] = c2957a.m15687k() - i2;
            return m15500k;
        } finally {
            c2957a.m15683p();
        }
    }

    /* renamed from: i */
    private static void m15502i(C2957a c2957a, int i, int i2, StringBuilder sb) {
        int[] iArr = new int[10];
        int[] iArr2 = new int[5];
        int[] iArr3 = new int[5];
        while (i < i2) {
            AbstractC3005k.m15495e(c2957a, i, iArr);
            for (int i3 = 0; i3 < 5; i3++) {
                int i4 = i3 * 2;
                iArr2[i3] = iArr[i4];
                iArr3[i3] = iArr[i4 + 1];
            }
            sb.append((char) (m15504g(iArr2) + 48));
            sb.append((char) (m15504g(iArr3) + 48));
            for (int i5 = 0; i5 < 10; i5++) {
                i += iArr[i5];
            }
        }
    }

    /* renamed from: j */
    private int[] m15501j(C2957a c2957a) {
        int[] m15500k = m15500k(c2957a, m15499l(c2957a), f12631b);
        this.f12634e = (m15500k[1] - m15500k[0]) / 4;
        m15498m(c2957a, m15500k[0]);
        return m15500k;
    }

    /* renamed from: k */
    private static int[] m15500k(C2957a c2957a, int i, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int m15687k = c2957a.m15687k();
        int i2 = i;
        boolean z = false;
        int i3 = 0;
        while (i < m15687k) {
            if (c2957a.m15691g(i) != z) {
                iArr2[i3] = iArr2[i3] + 1;
            } else {
                if (i3 != length - 1) {
                    i3++;
                } else if (AbstractC3005k.m15496d(iArr2, iArr, 0.5f) < 0.38f) {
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
        throw C2940j.m15749a();
    }

    /* renamed from: l */
    private static int m15499l(C2957a c2957a) {
        int m15687k = c2957a.m15687k();
        int m15689i = c2957a.m15689i(0);
        if (m15689i != m15687k) {
            return m15689i;
        }
        throw C2940j.m15749a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001b, code lost:
        return;
     */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m15498m(C2957a c2957a, int i) {
        int i2 = this.f12634e * 10;
        if (i2 >= i) {
            i2 = i;
        }
        for (int i3 = i - 1; i2 > 0 && i3 >= 0 && !c2957a.m15691g(i3); i3--) {
            i2--;
        }
        throw C2940j.m15749a();
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC3005k
    /* renamed from: b */
    public C2945o mo15424b(int i, C2957a c2957a, Map<EnumC2935e, ?> map) {
        boolean z;
        int[] m15501j = m15501j(c2957a);
        int[] m15503h = m15503h(c2957a);
        StringBuilder sb = new StringBuilder(20);
        m15502i(c2957a, m15501j[1], m15503h[0], sb);
        String sb2 = sb.toString();
        int[] iArr = map != null ? (int[]) map.get(EnumC2935e.ALLOWED_LENGTHS) : null;
        if (iArr == null) {
            iArr = f12630a;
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
            return new C2945o(sb2, null, new C2947q[]{new C2947q(m15501j[1], f), new C2947q(m15503h[0], f)}, EnumC2931a.ITF);
        }
        throw C2937g.m15758a();
    }
}
