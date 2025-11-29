package p063c.p118i.p195d.p207x;

import java.util.Map;
import p063c.p118i.p195d.C2919g;
import p063c.p118i.p195d.C2922j;
import p063c.p118i.p195d.C2927o;
import p063c.p118i.p195d.C2929q;
import p063c.p118i.p195d.EnumC2913a;
import p063c.p118i.p195d.EnumC2917e;
import p063c.p118i.p195d.p199u.C2939a;

/* renamed from: c.i.d.x.h */
/* loaded from: classes.dex */
public final class C2984h extends AbstractC2987k {

    /* renamed from: a */
    private static final int[] f12624a = {6, 8, 10, 12, 14};

    /* renamed from: b */
    private static final int[] f12625b = {1, 1, 1, 1};

    /* renamed from: c */
    private static final int[][] f12626c = {new int[]{1, 1, 2}, new int[]{1, 1, 3}};

    /* renamed from: d */
    private static final int[][] f12627d = {new int[]{1, 1, 2, 2, 1}, new int[]{2, 1, 1, 1, 2}, new int[]{1, 2, 1, 1, 2}, new int[]{2, 2, 1, 1, 1}, new int[]{1, 1, 2, 1, 2}, new int[]{2, 1, 2, 1, 1}, new int[]{1, 2, 2, 1, 1}, new int[]{1, 1, 1, 2, 2}, new int[]{2, 1, 1, 2, 1}, new int[]{1, 2, 1, 2, 1}, new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    /* renamed from: e */
    private int f12628e = -1;

    /* renamed from: g */
    private static int m14226g(int[] iArr) {
        int length = f12627d.length;
        float f = 0.38f;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            float m14237d = AbstractC2987k.m14237d(iArr, f12627d[i2], 0.5f);
            if (m14237d < f) {
                i = i2;
                f = m14237d;
            } else if (m14237d == f) {
                i = -1;
            }
        }
        if (i >= 0) {
            return i % 10;
        }
        throw C2922j.m13963a();
    }

    /* renamed from: h */
    private int[] m14227h(C2939a c2939a) {
        int i;
        int[] m14230k;
        c2939a.mo10180p();
        try {
            try {
                m14230k = m14230k(c2939a, m14231l(c2939a), f12626c[0]);
            } catch (C2922j unused) {
                m14230k = m14230k(c2939a, i, f12626c[1]);
            }
            m14232m(c2939a, m14230k[0]);
            int i2 = m14230k[0];
            m14230k[0] = c2939a.mo10177k() - m14230k[1];
            m14230k[1] = c2939a.mo10177k() - i2;
            return m14230k;
        } finally {
            c2939a.mo10180p();
        }
    }

    /* renamed from: i */
    private static void m14228i(C2939a c2939a, int i, int i2, StringBuilder sb) {
        int[] iArr = new int[10];
        int[] iArr2 = new int[5];
        int[] iArr3 = new int[5];
        while (i < i2) {
            AbstractC2987k.m14238e(c2939a, i, iArr);
            for (int i3 = 0; i3 < 5; i3++) {
                int i4 = i3 * 2;
                iArr2[i3] = iArr[i4];
                iArr3[i3] = iArr[i4 + 1];
            }
            sb.append((char) (m14226g(iArr2) + 48));
            sb.append((char) (m14226g(iArr3) + 48));
            for (int i5 = 0; i5 < 10; i5++) {
                i += iArr[i5];
            }
        }
    }

    /* renamed from: j */
    private int[] m14229j(C2939a c2939a) {
        int[] m14230k = m14230k(c2939a, m14231l(c2939a), f12625b);
        this.f12628e = (m14230k[1] - m14230k[0]) / 4;
        m14232m(c2939a, m14230k[0]);
        return m14230k;
    }

    /* renamed from: k */
    private static int[] m14230k(C2939a c2939a, int i, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int mo10177k = c2939a.mo10177k();
        int i2 = i;
        boolean z = false;
        int i3 = 0;
        while (i < mo10177k) {
            if (c2939a.mo10172g(i) != z) {
                iArr2[i3] = iArr2[i3] + 1;
            } else {
                if (i3 != length - 1) {
                    i3++;
                } else if (AbstractC2987k.m14237d(iArr2, iArr, 0.5f) < 0.38f) {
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
        throw C2922j.m13963a();
    }

    /* renamed from: l */
    private static int m14231l(C2939a c2939a) {
        int mo10177k = c2939a.mo10177k();
        int mo10175i = c2939a.mo10175i(0);
        if (mo10175i != mo10177k) {
            return mo10175i;
        }
        throw C2922j.m13963a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001b, code lost:
        return;
     */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m14232m(C2939a c2939a, int i) {
        int i2 = this.f12628e * 10;
        if (i2 >= i) {
            i2 = i;
        }
        for (int i3 = i - 1; i2 > 0 && i3 >= 0 && !c2939a.mo10172g(i3); i3--) {
            i2--;
        }
        throw C2922j.m13963a();
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC2987k
    /* renamed from: b */
    public C2927o mo10279b(int i, C2939a c2939a, Map<EnumC2917e, ?> map) {
        boolean z;
        int[] m14229j = m14229j(c2939a);
        int[] m14227h = m14227h(c2939a);
        StringBuilder sb = new StringBuilder(20);
        m14228i(c2939a, m14229j[1], m14227h[0], sb);
        String sb2 = sb.toString();
        int[] iArr = map != null ? (int[]) map.get(EnumC2917e.ALLOWED_LENGTHS) : null;
        if (iArr == null) {
            iArr = f12624a;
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
            return new C2927o(sb2, null, new C2929q[]{new C2929q(m14229j[1], f), new C2929q(m14227h[0], f)}, EnumC2913a.ITF);
        }
        throw C2919g.m13951a();
    }
}
