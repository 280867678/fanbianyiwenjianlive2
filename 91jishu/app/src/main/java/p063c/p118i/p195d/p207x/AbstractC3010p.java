package p063c.p118i.p195d.p207x;

import java.util.Arrays;
import java.util.Map;
import p063c.p118i.p195d.AbstractC2944n;
import p063c.p118i.p195d.AbstractC2948r;
import p063c.p118i.p195d.C2934d;
import p063c.p118i.p195d.C2937g;
import p063c.p118i.p195d.C2940j;
import p063c.p118i.p195d.C2945o;
import p063c.p118i.p195d.C2947q;
import p063c.p118i.p195d.EnumC2931a;
import p063c.p118i.p195d.EnumC2935e;
import p063c.p118i.p195d.EnumC2946p;
import p063c.p118i.p195d.p199u.C2957a;

/* renamed from: c.i.d.x.p */
/* loaded from: classes.dex */
public abstract class AbstractC3010p extends AbstractC3005k {

    /* renamed from: a */
    static final int[] f12646a = {1, 1, 1};

    /* renamed from: b */
    static final int[] f12647b = {1, 1, 1, 1, 1};

    /* renamed from: c */
    static final int[] f12648c = {1, 1, 1, 1, 1, 1};

    /* renamed from: d */
    static final int[][] f12649d;

    /* renamed from: e */
    static final int[][] f12650e;

    /* renamed from: f */
    private final StringBuilder f12651f = new StringBuilder(20);

    /* renamed from: g */
    private final C3009o f12652g = new C3009o();

    /* renamed from: h */
    private final C3001g f12653h = new C3001g();

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        f12649d = iArr;
        int[][] iArr2 = new int[20];
        f12650e = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i = 10; i < 20; i++) {
            int[] iArr3 = f12649d[i - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i2 = 0; i2 < iArr3.length; i2++) {
                iArr4[i2] = iArr3[(iArr3.length - i2) - 1];
            }
            f12650e[i] = iArr4;
        }
    }

    /* renamed from: h */
    static boolean m15482h(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i = length - 1;
        return m15476q(charSequence.subSequence(0, i)) == Character.digit(charSequence.charAt(i), 10);
    }

    /* renamed from: i */
    public static int m15481i(C2957a c2957a, int[] iArr, int i, int[][] iArr2) {
        AbstractC3005k.m15495e(c2957a, i, iArr);
        int length = iArr2.length;
        float f = 0.48f;
        int i2 = -1;
        for (int i3 = 0; i3 < length; i3++) {
            float m15496d = AbstractC3005k.m15496d(iArr, iArr2[i3], 0.7f);
            if (m15496d < f) {
                i2 = i3;
                f = m15496d;
            }
        }
        if (i2 >= 0) {
            return i2;
        }
        throw C2940j.m15749a();
    }

    /* renamed from: m */
    public static int[] m15479m(C2957a c2957a, int i, boolean z, int[] iArr) {
        return m15478n(c2957a, i, z, iArr, new int[iArr.length]);
    }

    /* renamed from: n */
    private static int[] m15478n(C2957a c2957a, int i, boolean z, int[] iArr, int[] iArr2) {
        int m15687k = c2957a.m15687k();
        int m15688j = z ? c2957a.m15688j(i) : c2957a.m15689i(i);
        int length = iArr.length;
        boolean z2 = z;
        int i2 = 0;
        int i3 = m15688j;
        while (m15688j < m15687k) {
            if (c2957a.m15691g(m15688j) != z2) {
                iArr2[i2] = iArr2[i2] + 1;
            } else {
                if (i2 != length - 1) {
                    i2++;
                } else if (AbstractC3005k.m15496d(iArr2, iArr, 0.7f) < 0.48f) {
                    return new int[]{i3, m15688j};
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
            m15688j++;
        }
        throw C2940j.m15749a();
    }

    /* renamed from: o */
    public static int[] m15477o(C2957a c2957a) {
        int[] iArr = new int[f12646a.length];
        int[] iArr2 = null;
        boolean z = false;
        int i = 0;
        while (!z) {
            int[] iArr3 = f12646a;
            Arrays.fill(iArr, 0, iArr3.length, 0);
            iArr2 = m15478n(c2957a, i, false, iArr3, iArr);
            int i2 = iArr2[0];
            int i3 = iArr2[1];
            int i4 = i2 - (i3 - i2);
            if (i4 >= 0) {
                z = c2957a.m15685n(i4, i2, false);
            }
            i = i3;
        }
        return iArr2;
    }

    /* renamed from: q */
    static int m15476q(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        for (int i2 = length - 1; i2 >= 0; i2 -= 2) {
            int charAt = charSequence.charAt(i2) - '0';
            if (charAt < 0 || charAt > 9) {
                throw C2937g.m15758a();
            }
            i += charAt;
        }
        int i3 = i * 3;
        for (int i4 = length - 2; i4 >= 0; i4 -= 2) {
            int charAt2 = charSequence.charAt(i4) - '0';
            if (charAt2 < 0 || charAt2 > 9) {
                throw C2937g.m15758a();
            }
            i3 += charAt2;
        }
        return (1000 - i3) % 10;
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC3005k
    /* renamed from: b */
    public C2945o mo15424b(int i, C2957a c2957a, Map<EnumC2935e, ?> map) {
        return mo15480l(i, c2957a, m15477o(c2957a), map);
    }

    /* renamed from: g */
    public boolean mo15475g(String str) {
        return m15482h(str);
    }

    /* renamed from: j */
    int[] mo15474j(C2957a c2957a, int i) {
        return m15479m(c2957a, i, false, f12646a);
    }

    /* renamed from: k */
    public abstract int mo15473k(C2957a c2957a, int[] iArr, StringBuilder sb);

    /* renamed from: l */
    public C2945o mo15480l(int i, C2957a c2957a, int[] iArr, Map<EnumC2935e, ?> map) {
        int i2;
        String m15505c;
        int[] iArr2 = null;
        AbstractC2948r abstractC2948r = map == null ? null : (AbstractC2948r) map.get(EnumC2935e.NEED_RESULT_POINT_CALLBACK);
        boolean z = true;
        if (abstractC2948r != null) {
            abstractC2948r.m15732a(new C2947q((iArr[0] + iArr[1]) / 2.0f, i));
        }
        StringBuilder sb = this.f12651f;
        sb.setLength(0);
        int mo15473k = mo15473k(c2957a, iArr, sb);
        if (abstractC2948r != null) {
            abstractC2948r.m15732a(new C2947q(mo15473k, i));
        }
        int[] mo15474j = mo15474j(c2957a, mo15473k);
        if (abstractC2948r != null) {
            abstractC2948r.m15732a(new C2947q((mo15474j[0] + mo15474j[1]) / 2.0f, i));
        }
        int i3 = mo15474j[1];
        int i4 = (i3 - mo15474j[0]) + i3;
        if (i4 >= c2957a.m15687k() || !c2957a.m15685n(i3, i4, false)) {
            throw C2940j.m15749a();
        }
        String sb2 = sb.toString();
        if (sb2.length() < 8) {
            throw C2937g.m15758a();
        }
        if (!mo15475g(sb2)) {
            throw C2934d.m15759a();
        }
        EnumC2931a mo15472p = mo15472p();
        float f = i;
        C2945o c2945o = new C2945o(sb2, null, new C2947q[]{new C2947q((iArr[1] + iArr[0]) / 2.0f, f), new C2947q((mo15474j[1] + mo15474j[0]) / 2.0f, f)}, mo15472p);
        try {
            C2945o m15483a = this.f12652g.m15483a(i, c2957a, mo15474j[1]);
            c2945o.m15738h(EnumC2946p.UPC_EAN_EXTENSION, m15483a.m15740f());
            c2945o.m15739g(m15483a.m15742d());
            c2945o.m15745a(m15483a.m15741e());
            i2 = m15483a.m15740f().length();
        } catch (AbstractC2944n unused) {
            i2 = 0;
        }
        if (map != null) {
            iArr2 = (int[]) map.get(EnumC2935e.ALLOWED_EAN_EXTENSIONS);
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
                throw C2940j.m15749a();
            }
        }
        if ((mo15472p == EnumC2931a.EAN_13 || mo15472p == EnumC2931a.UPC_A) && (m15505c = this.f12653h.m15505c(sb2)) != null) {
            c2945o.m15738h(EnumC2946p.POSSIBLE_COUNTRY, m15505c);
        }
        return c2945o;
    }

    /* renamed from: p */
    abstract EnumC2931a mo15472p();
}
