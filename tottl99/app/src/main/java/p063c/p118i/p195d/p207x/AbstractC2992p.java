package p063c.p118i.p195d.p207x;

import java.util.Arrays;
import java.util.Map;
import p063c.p118i.p195d.AbstractC2926n;
import p063c.p118i.p195d.AbstractC2930r;
import p063c.p118i.p195d.C2916d;
import p063c.p118i.p195d.C2919g;
import p063c.p118i.p195d.C2922j;
import p063c.p118i.p195d.C2927o;
import p063c.p118i.p195d.C2929q;
import p063c.p118i.p195d.EnumC2913a;
import p063c.p118i.p195d.EnumC2917e;
import p063c.p118i.p195d.EnumC2928p;
import p063c.p118i.p195d.p199u.C2939a;

/* renamed from: c.i.d.x.p */
/* loaded from: classes.dex */
public abstract class AbstractC2992p extends AbstractC2987k {

    /* renamed from: a */
    static final int[] f12640a = {1, 1, 1};

    /* renamed from: b */
    static final int[] f12641b = {1, 1, 1, 1, 1};

    /* renamed from: c */
    static final int[] f12642c = {1, 1, 1, 1, 1, 1};

    /* renamed from: d */
    static final int[][] f12643d;

    /* renamed from: e */
    static final int[][] f12644e;

    /* renamed from: f */
    private final StringBuilder f12645f = new StringBuilder(20);

    /* renamed from: g */
    private final C2991o f12646g = new C2991o();

    /* renamed from: h */
    private final C2983g f12647h = new C2983g();

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        f12643d = iArr;
        int[][] iArr2 = new int[20];
        f12644e = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i = 10; i < 20; i++) {
            int[] iArr3 = f12643d[i - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i2 = 0; i2 < iArr3.length; i2++) {
                iArr4[i2] = iArr3[(iArr3.length - i2) - 1];
            }
            f12644e[i] = iArr4;
        }
    }

    /* renamed from: h */
    static boolean m14258h(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i = length - 1;
        return m14263q(charSequence.subSequence(0, i)) == Character.digit(charSequence.charAt(i), 10);
    }

    /* renamed from: i */
    public static int m14259i(C2939a c2939a, int[] iArr, int i, int[][] iArr2) {
        AbstractC2987k.m14238e(c2939a, i, iArr);
        int length = iArr2.length;
        float f = 0.48f;
        int i2 = -1;
        for (int i3 = 0; i3 < length; i3++) {
            float m14237d = AbstractC2987k.m14237d(iArr, iArr2[i3], 0.7f);
            if (m14237d < f) {
                i2 = i3;
                f = m14237d;
            }
        }
        if (i2 >= 0) {
            return i2;
        }
        throw C2922j.m13963a();
    }

    /* renamed from: m */
    public static int[] m14260m(C2939a c2939a, int i, boolean z, int[] iArr) {
        return m14261n(c2939a, i, z, iArr, new int[iArr.length]);
    }

    /* renamed from: n */
    private static int[] m14261n(C2939a c2939a, int i, boolean z, int[] iArr, int[] iArr2) {
        int mo10177k = c2939a.mo10177k();
        int mo10176j = z ? c2939a.mo10176j(i) : c2939a.mo10175i(i);
        int length = iArr.length;
        boolean z2 = z;
        int i2 = 0;
        int i3 = mo10176j;
        while (mo10176j < mo10177k) {
            if (c2939a.mo10172g(mo10176j) != z2) {
                iArr2[i2] = iArr2[i2] + 1;
            } else {
                if (i2 != length - 1) {
                    i2++;
                } else if (AbstractC2987k.m14237d(iArr2, iArr, 0.7f) < 0.48f) {
                    return new int[]{i3, mo10176j};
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
            mo10176j++;
        }
        throw C2922j.m13963a();
    }

    /* renamed from: o */
    public static int[] m14262o(C2939a c2939a) {
        int[] iArr = new int[f12640a.length];
        int[] iArr2 = null;
        boolean z = false;
        int i = 0;
        while (!z) {
            int[] iArr3 = f12640a;
            Arrays.fill(iArr, 0, iArr3.length, 0);
            iArr2 = m14261n(c2939a, i, false, iArr3, iArr);
            int i2 = iArr2[0];
            int i3 = iArr2[1];
            int i4 = i2 - (i3 - i2);
            if (i4 >= 0) {
                z = c2939a.mo10179n(i4, i2, false);
            }
            i = i3;
        }
        return iArr2;
    }

    /* renamed from: q */
    static int m14263q(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        for (int i2 = length - 1; i2 >= 0; i2 -= 2) {
            int charAt = charSequence.charAt(i2) - '0';
            if (charAt < 0 || charAt > 9) {
                throw C2919g.m13951a();
            }
            i += charAt;
        }
        int i3 = i * 3;
        for (int i4 = length - 2; i4 >= 0; i4 -= 2) {
            int charAt2 = charSequence.charAt(i4) - '0';
            if (charAt2 < 0 || charAt2 > 9) {
                throw C2919g.m13951a();
            }
            i3 += charAt2;
        }
        return (1000 - i3) % 10;
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC2987k
    /* renamed from: b */
    public C2927o mo10279b(int i, C2939a c2939a, Map<EnumC2917e, ?> map) {
        return mo10283l(i, c2939a, m14262o(c2939a), map);
    }

    /* renamed from: g */
    public boolean mo10287g(String str) {
        return m14258h(str);
    }

    /* renamed from: j */
    int[] mo10288j(C2939a c2939a, int i) {
        return m14260m(c2939a, i, false, f12640a);
    }

    /* renamed from: k */
    public abstract int mo10280k(C2939a c2939a, int[] iArr, StringBuilder sb);

    /* renamed from: l */
    public C2927o mo10283l(int i, C2939a c2939a, int[] iArr, Map<EnumC2917e, ?> map) {
        int i2;
        String mo10282c;
        int[] iArr2 = null;
        AbstractC2930r abstractC2930r = map == null ? null : (AbstractC2930r) map.get(EnumC2917e.NEED_RESULT_POINT_CALLBACK);
        boolean z = true;
        if (abstractC2930r != null) {
            abstractC2930r.mo10155a(new C2929q((iArr[0] + iArr[1]) / 2.0f, i));
        }
        StringBuilder sb = this.f12645f;
        sb.setLength(0);
        int mo10280k = mo10280k(c2939a, iArr, sb);
        if (abstractC2930r != null) {
            abstractC2930r.mo10155a(new C2929q(mo10280k, i));
        }
        int[] mo10288j = mo10288j(c2939a, mo10280k);
        if (abstractC2930r != null) {
            abstractC2930r.mo10155a(new C2929q((mo10288j[0] + mo10288j[1]) / 2.0f, i));
        }
        int i3 = mo10288j[1];
        int i4 = (i3 - mo10288j[0]) + i3;
        if (i4 >= c2939a.mo10177k() || !c2939a.mo10179n(i3, i4, false)) {
            throw C2922j.m13963a();
        }
        String sb2 = sb.toString();
        if (sb2.length() < 8) {
            throw C2919g.m13951a();
        }
        if (!mo10287g(sb2)) {
            throw C2916d.m13950a();
        }
        EnumC2913a mo10281p = mo10281p();
        float f = i;
        C2927o c2927o = new C2927o(sb2, null, new C2929q[]{new C2929q((iArr[1] + iArr[0]) / 2.0f, f), new C2929q((mo10288j[1] + mo10288j[0]) / 2.0f, f)}, mo10281p);
        try {
            C2927o mo10286a = this.f12646g.mo10286a(i, c2939a, mo10288j[1]);
            c2927o.mo10148h(EnumC2928p.UPC_EAN_EXTENSION, mo10286a.mo10146f());
            c2927o.mo10147g(mo10286a.mo10144d());
            c2927o.mo10141a(mo10286a.mo10145e());
            i2 = mo10286a.mo10146f().length();
        } catch (AbstractC2926n unused) {
            i2 = 0;
        }
        if (map != null) {
            iArr2 = (int[]) map.get(EnumC2917e.ALLOWED_EAN_EXTENSIONS);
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
                throw C2922j.m13963a();
            }
        }
        if ((mo10281p == EnumC2913a.EAN_13 || mo10281p == EnumC2913a.UPC_A) && (mo10282c = this.f12647h.mo10282c(sb2)) != null) {
            c2927o.mo10148h(EnumC2928p.POSSIBLE_COUNTRY, mo10282c);
        }
        return c2927o;
    }

    /* renamed from: p */
    abstract EnumC2913a mo10281p();
}
