package p421f.p424c0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p421f.C7135j;
import p421f.C7142o;
import p421f.p423b0.AbstractC7092c;
import p421f.p423b0.C7098i;
import p421f.p425s.C7163g;
import p421f.p425s.C7165h;
import p421f.p425s.C7168j;
import p421f.p425s.C7169k;
import p421f.p425s.C7171m;
import p421f.p435x.p436b.AbstractC7236l;
import p421f.p435x.p436b.AbstractC7240p;
import p421f.p435x.p437c.AbstractC7263m;
import p421f.p435x.p437c.C7261l;
import p421f.p441z.C7280a;
import p421f.p441z.C7283c;
import p421f.p441z.C7287f;

/* renamed from: f.c0.q */
/* loaded from: classes2.dex */
public class C7123q extends C7122p {

    /* renamed from: f.c0.q$a */
    /* loaded from: classes2.dex */
    public static final class C7124a extends AbstractC7263m implements AbstractC7240p<CharSequence, Integer, C7135j<? extends Integer, ? extends Integer>> {

        /* renamed from: b */
        final /* synthetic */ char[] f29127b;

        /* renamed from: c */
        final /* synthetic */ boolean f29128c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7124a(char[] cArr, boolean z) {
            super(2);
            this.f29127b = cArr;
            this.f29128c = z;
        }

        @Override // p421f.p435x.p436b.AbstractC7240p
        /* renamed from: c */
        public /* bridge */ /* synthetic */ C7135j<? extends Integer, ? extends Integer> mo1882c(CharSequence charSequence, Integer num) {
            return m2087d(charSequence, num.intValue());
        }

        /* renamed from: d */
        public final C7135j<Integer, Integer> m2087d(CharSequence charSequence, int i) {
            C7261l.m1863e(charSequence, "$receiver");
            int m2115Q = C7123q.m2115Q(charSequence, this.f29127b, i, this.f29128c);
            if (m2115Q < 0) {
                return null;
            }
            return C7142o.m2069a(Integer.valueOf(m2115Q), 1);
        }
    }

    /* renamed from: f.c0.q$b */
    /* loaded from: classes2.dex */
    public static final class C7125b extends AbstractC7263m implements AbstractC7240p<CharSequence, Integer, C7135j<? extends Integer, ? extends Integer>> {

        /* renamed from: b */
        final /* synthetic */ List f29129b;

        /* renamed from: c */
        final /* synthetic */ boolean f29130c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7125b(List list, boolean z) {
            super(2);
            this.f29129b = list;
            this.f29130c = z;
        }

        @Override // p421f.p435x.p436b.AbstractC7240p
        /* renamed from: c */
        public /* bridge */ /* synthetic */ C7135j<? extends Integer, ? extends Integer> mo1882c(CharSequence charSequence, Integer num) {
            return m2086d(charSequence, num.intValue());
        }

        /* renamed from: d */
        public final C7135j<Integer, Integer> m2086d(CharSequence charSequence, int i) {
            C7261l.m1863e(charSequence, "$receiver");
            C7135j m2124H = C7123q.m2124H(charSequence, this.f29129b, i, this.f29130c, false);
            if (m2124H != null) {
                return C7142o.m2069a(m2124H.m2078c(), Integer.valueOf(((String) m2124H.m2077d()).length()));
            }
            return null;
        }
    }

    /* renamed from: f.c0.q$c */
    /* loaded from: classes2.dex */
    public static final class C7126c extends AbstractC7263m implements AbstractC7236l<C7283c, String> {

        /* renamed from: b */
        final /* synthetic */ CharSequence f29131b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7126c(CharSequence charSequence) {
            super(1);
            this.f29131b = charSequence;
        }

        @Override // p421f.p435x.p436b.AbstractC7236l
        /* renamed from: d */
        public final String mo336a(C7283c c7283c) {
            C7261l.m1863e(c7283c, "it");
            return C7123q.m2091o0(this.f29131b, c7283c);
        }
    }

    /* renamed from: B */
    public static final boolean m2130B(CharSequence charSequence, char c, boolean z) {
        int m2117O;
        C7261l.m1863e(charSequence, "$this$contains");
        m2117O = m2117O(charSequence, c, 0, z, 2, null);
        return m2117O >= 0;
    }

    /* renamed from: C */
    public static final boolean m2129C(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        int m2116P;
        C7261l.m1863e(charSequence, "$this$contains");
        C7261l.m1863e(charSequence2, "other");
        if (charSequence2 instanceof String) {
            m2116P = m2116P(charSequence, (String) charSequence2, 0, z, 2, null);
            if (m2116P >= 0) {
                return true;
            }
        } else if (m2118N(charSequence, charSequence2, 0, charSequence.length(), z, false, 16, null) >= 0) {
            return true;
        }
        return false;
    }

    /* renamed from: D */
    public static /* synthetic */ boolean m2128D(CharSequence charSequence, char c, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m2130B(charSequence, c, z);
    }

    /* renamed from: E */
    public static /* synthetic */ boolean m2127E(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m2129C(charSequence, charSequence2, z);
    }

    /* renamed from: F */
    public static final boolean m2126F(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        boolean m2146l;
        C7261l.m1863e(charSequence, "$this$endsWith");
        C7261l.m1863e(charSequence2, "suffix");
        if (z || !(charSequence instanceof String) || !(charSequence2 instanceof String)) {
            return m2103c0(charSequence, charSequence.length() - charSequence2.length(), charSequence2, 0, charSequence2.length(), z);
        }
        m2146l = C7122p.m2146l((String) charSequence, (String) charSequence2, false, 2, null);
        return m2146l;
    }

    /* renamed from: G */
    public static /* synthetic */ boolean m2125G(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m2126F(charSequence, charSequence2, z);
    }

    /* renamed from: H */
    public static final C7135j<Integer, String> m2124H(CharSequence charSequence, Collection<String> collection, int i, boolean z, boolean z2) {
        int m1801c;
        C7280a m1799e;
        int m1820b;
        Object obj;
        String str;
        Object obj2;
        int m1802b;
        if (!z && collection.size() == 1) {
            String str2 = (String) C7168j.m2010F(collection);
            int m2116P = !z2 ? m2116P(charSequence, str2, i, false, 4, null) : m2111U(charSequence, str2, i, false, 4, null);
            if (m2116P >= 0) {
                return C7142o.m2069a(Integer.valueOf(m2116P), str2);
            }
            return null;
        }
        if (!z2) {
            m1802b = C7287f.m1802b(i, 0);
            m1799e = new C7283c(m1802b, charSequence.length());
        } else {
            m1801c = C7287f.m1801c(i, m2122J(charSequence));
            m1799e = C7287f.m1799e(m1801c, 0);
        }
        if (!(charSequence instanceof String)) {
            m1820b = m1799e.m1820b();
            int m1819c = m1799e.m1819c();
            int m1818d = m1799e.m1818d();
            if (m1818d < 0 ? m1820b >= m1819c : m1820b <= m1819c) {
                while (true) {
                    Iterator<T> it = collection.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        String str3 = (String) obj;
                        if (m2103c0(str3, 0, charSequence, m1820b, str3.length(), z)) {
                            break;
                        }
                    }
                    str = (String) obj;
                    if (str == null) {
                        if (m1820b == m1819c) {
                            break;
                        }
                        m1820b += m1818d;
                    } else {
                        break;
                    }
                }
            }
            return null;
        }
        m1820b = m1799e.m1820b();
        int m1819c2 = m1799e.m1819c();
        int m1818d2 = m1799e.m1818d();
        if (m1818d2 < 0 ? m1820b >= m1819c2 : m1820b <= m1819c2) {
            while (true) {
                Iterator<T> it2 = collection.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it2.next();
                    String str4 = (String) obj2;
                    if (C7122p.m2142p(str4, 0, (String) charSequence, m1820b, str4.length(), z)) {
                        break;
                    }
                }
                str = (String) obj2;
                if (str == null) {
                    if (m1820b == m1819c2) {
                        break;
                    }
                    m1820b += m1818d2;
                } else {
                    break;
                }
            }
            return C7142o.m2069a(Integer.valueOf(m1820b), str);
        }
        return null;
    }

    /* renamed from: I */
    public static final C7283c m2123I(CharSequence charSequence) {
        C7261l.m1863e(charSequence, "$this$indices");
        return new C7283c(0, charSequence.length() - 1);
    }

    /* renamed from: J */
    public static final int m2122J(CharSequence charSequence) {
        C7261l.m1863e(charSequence, "$this$lastIndex");
        return charSequence.length() - 1;
    }

    /* renamed from: K */
    public static final int m2121K(CharSequence charSequence, char c, int i, boolean z) {
        C7261l.m1863e(charSequence, "$this$indexOf");
        return (z || !(charSequence instanceof String)) ? m2115Q(charSequence, new char[]{c}, i, z) : ((String) charSequence).indexOf(c, i);
    }

    /* renamed from: L */
    public static final int m2120L(CharSequence charSequence, String str, int i, boolean z) {
        C7261l.m1863e(charSequence, "$this$indexOf");
        C7261l.m1863e(str, "string");
        return (z || !(charSequence instanceof String)) ? m2118N(charSequence, str, i, charSequence.length(), z, false, 16, null) : ((String) charSequence).indexOf(str, i);
    }

    /* renamed from: M */
    private static final int m2119M(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        int m1801c;
        int m1802b;
        C7280a m1799e;
        int m1802b2;
        int m1801c2;
        if (!z2) {
            m1802b2 = C7287f.m1802b(i, 0);
            m1801c2 = C7287f.m1801c(i2, charSequence.length());
            m1799e = new C7283c(m1802b2, m1801c2);
        } else {
            m1801c = C7287f.m1801c(i, m2122J(charSequence));
            m1802b = C7287f.m1802b(i2, 0);
            m1799e = C7287f.m1799e(m1801c, m1802b);
        }
        if (!(charSequence instanceof String) || !(charSequence2 instanceof String)) {
            int m1820b = m1799e.m1820b();
            int m1819c = m1799e.m1819c();
            int m1818d = m1799e.m1818d();
            if (m1818d >= 0) {
                if (m1820b > m1819c) {
                    return -1;
                }
            } else if (m1820b < m1819c) {
                return -1;
            }
            while (!m2103c0(charSequence2, 0, charSequence, m1820b, charSequence2.length(), z)) {
                if (m1820b == m1819c) {
                    return -1;
                }
                m1820b += m1818d;
            }
            return m1820b;
        }
        int m1820b2 = m1799e.m1820b();
        int m1819c2 = m1799e.m1819c();
        int m1818d2 = m1799e.m1818d();
        if (m1818d2 >= 0) {
            if (m1820b2 > m1819c2) {
                return -1;
            }
        } else if (m1820b2 < m1819c2) {
            return -1;
        }
        while (!C7122p.m2142p((String) charSequence2, 0, (String) charSequence, m1820b2, charSequence2.length(), z)) {
            if (m1820b2 == m1819c2) {
                return -1;
            }
            m1820b2 += m1818d2;
        }
        return m1820b2;
    }

    /* renamed from: N */
    static /* synthetic */ int m2118N(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2, int i3, Object obj) {
        return m2119M(charSequence, charSequence2, i, i2, z, (i3 & 16) != 0 ? false : z2);
    }

    /* renamed from: O */
    public static /* synthetic */ int m2117O(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return m2121K(charSequence, c, i, z);
    }

    /* renamed from: P */
    public static /* synthetic */ int m2116P(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return m2120L(charSequence, str, i, z);
    }

    /* renamed from: Q */
    public static final int m2115Q(CharSequence charSequence, char[] cArr, int i, boolean z) {
        int m1802b;
        boolean z2;
        char m2020n;
        C7261l.m1863e(charSequence, "$this$indexOfAny");
        C7261l.m1863e(cArr, "chars");
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            m2020n = C7165h.m2020n(cArr);
            return ((String) charSequence).indexOf(m2020n, i);
        }
        m1802b = C7287f.m1802b(i, 0);
        int m2122J = m2122J(charSequence);
        if (m1802b > m2122J) {
            return -1;
        }
        while (true) {
            char charAt = charSequence.charAt(m1802b);
            int length = cArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    z2 = false;
                    break;
                } else if (C7105c.m2199d(cArr[i2], charAt, z)) {
                    z2 = true;
                    break;
                } else {
                    i2++;
                }
            }
            if (z2) {
                return m1802b;
            }
            if (m1802b == m2122J) {
                return -1;
            }
            m1802b++;
        }
    }

    /* renamed from: R */
    public static final int m2114R(CharSequence charSequence, char c, int i, boolean z) {
        C7261l.m1863e(charSequence, "$this$lastIndexOf");
        return (z || !(charSequence instanceof String)) ? m2110V(charSequence, new char[]{c}, i, z) : ((String) charSequence).lastIndexOf(c, i);
    }

    /* renamed from: S */
    public static final int m2113S(CharSequence charSequence, String str, int i, boolean z) {
        C7261l.m1863e(charSequence, "$this$lastIndexOf");
        C7261l.m1863e(str, "string");
        return (z || !(charSequence instanceof String)) ? m2119M(charSequence, str, i, 0, z, true) : ((String) charSequence).lastIndexOf(str, i);
    }

    /* renamed from: T */
    public static /* synthetic */ int m2112T(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = m2122J(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return m2114R(charSequence, c, i, z);
    }

    /* renamed from: U */
    public static /* synthetic */ int m2111U(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = m2122J(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return m2113S(charSequence, str, i, z);
    }

    /* renamed from: V */
    public static final int m2110V(CharSequence charSequence, char[] cArr, int i, boolean z) {
        int m1801c;
        char m2020n;
        C7261l.m1863e(charSequence, "$this$lastIndexOfAny");
        C7261l.m1863e(cArr, "chars");
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            m2020n = C7165h.m2020n(cArr);
            return ((String) charSequence).lastIndexOf(m2020n, i);
        }
        for (m1801c = C7287f.m1801c(i, m2122J(charSequence)); m1801c >= 0; m1801c--) {
            char charAt = charSequence.charAt(m1801c);
            int length = cArr.length;
            boolean z2 = false;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                } else if (C7105c.m2199d(cArr[i2], charAt, z)) {
                    z2 = true;
                    break;
                } else {
                    i2++;
                }
            }
            if (z2) {
                return m1801c;
            }
        }
        return -1;
    }

    /* renamed from: W */
    public static final AbstractC7092c<String> m2109W(CharSequence charSequence) {
        C7261l.m1863e(charSequence, "$this$lineSequence");
        return m2094l0(charSequence, new String[]{"\r\n", "\n", "\r"}, false, 0, 6, null);
    }

    /* renamed from: X */
    public static final List<String> m2108X(CharSequence charSequence) {
        List<String> m2207h;
        C7261l.m1863e(charSequence, "$this$lines");
        m2207h = C7098i.m2207h(m2109W(charSequence));
        return m2207h;
    }

    /* renamed from: Y */
    private static final AbstractC7092c<C7283c> m2107Y(CharSequence charSequence, char[] cArr, int i, boolean z, int i2) {
        if (i2 >= 0) {
            return new C7107e(charSequence, i, i2, new C7124a(cArr, z));
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i2 + '.').toString());
    }

    /* renamed from: Z */
    private static final AbstractC7092c<C7283c> m2106Z(CharSequence charSequence, String[] strArr, int i, boolean z, int i2) {
        List m2034b;
        if (i2 >= 0) {
            m2034b = C7163g.m2034b(strArr);
            return new C7107e(charSequence, i, i2, new C7125b(m2034b, z));
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i2 + '.').toString());
    }

    /* renamed from: a0 */
    static /* synthetic */ AbstractC7092c m2105a0(CharSequence charSequence, char[] cArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return m2107Y(charSequence, cArr, i, z, i2);
    }

    /* renamed from: b0 */
    static /* synthetic */ AbstractC7092c m2104b0(CharSequence charSequence, String[] strArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return m2106Z(charSequence, strArr, i, z, i2);
    }

    /* renamed from: c0 */
    public static final boolean m2103c0(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        C7261l.m1863e(charSequence, "$this$regionMatchesImpl");
        C7261l.m1863e(charSequence2, "other");
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!C7105c.m2199d(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d0 */
    public static String m2102d0(String str, CharSequence charSequence) {
        boolean m2092n0;
        C7261l.m1863e(str, "$this$removePrefix");
        C7261l.m1863e(charSequence, "prefix");
        m2092n0 = m2092n0(str, charSequence, false, 2, null);
        if (m2092n0) {
            String substring = str.substring(charSequence.length());
            C7261l.m1864d(substring, "(this as java.lang.String).substring(startIndex)");
            return substring;
        }
        return str;
    }

    /* renamed from: e0 */
    public static String m2101e0(String str, CharSequence charSequence) {
        C7261l.m1863e(str, "$this$removeSuffix");
        C7261l.m1863e(charSequence, "suffix");
        if (m2125G(str, charSequence, false, 2, null)) {
            String substring = str.substring(0, str.length() - charSequence.length());
            C7261l.m1864d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }
        return str;
    }

    /* renamed from: f0 */
    public static final List<String> m2100f0(CharSequence charSequence, char[] cArr, boolean z, int i) {
        Iterable<C7283c> m2214a;
        int m1971p;
        C7261l.m1863e(charSequence, "$this$split");
        C7261l.m1863e(cArr, "delimiters");
        if (cArr.length == 1) {
            return m2098h0(charSequence, String.valueOf(cArr[0]), z, i);
        }
        m2214a = C7098i.m2214a(m2105a0(charSequence, cArr, 0, z, i, 2, null));
        m1971p = C7171m.m1971p(m2214a, 10);
        ArrayList arrayList = new ArrayList(m1971p);
        for (C7283c c7283c : m2214a) {
            arrayList.add(m2091o0(charSequence, c7283c));
        }
        return arrayList;
    }

    /* renamed from: g0 */
    public static final List<String> m2099g0(CharSequence charSequence, String[] strArr, boolean z, int i) {
        Iterable<C7283c> m2214a;
        int m1971p;
        C7261l.m1863e(charSequence, "$this$split");
        C7261l.m1863e(strArr, "delimiters");
        boolean z2 = true;
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                z2 = false;
            }
            if (!z2) {
                return m2098h0(charSequence, str, z, i);
            }
        }
        m2214a = C7098i.m2214a(m2104b0(charSequence, strArr, 0, z, i, 2, null));
        m1971p = C7171m.m1971p(m2214a, 10);
        ArrayList arrayList = new ArrayList(m1971p);
        for (C7283c c7283c : m2214a) {
            arrayList.add(m2091o0(charSequence, c7283c));
        }
        return arrayList;
    }

    /* renamed from: h0 */
    private static final List<String> m2098h0(CharSequence charSequence, String str, boolean z, int i) {
        List<String> m1985b;
        int i2 = 0;
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("Limit must be non-negative, but was " + i + '.').toString());
        }
        int m2120L = m2120L(charSequence, str, 0, z);
        if (m2120L == -1 || i == 1) {
            m1985b = C7169k.m1985b(charSequence.toString());
            return m1985b;
        }
        boolean z2 = i > 0;
        int i3 = 10;
        if (z2) {
            i3 = C7287f.m1801c(i, 10);
        }
        ArrayList arrayList = new ArrayList(i3);
        do {
            arrayList.add(charSequence.subSequence(i2, m2120L).toString());
            i2 = str.length() + m2120L;
            if (z2 && arrayList.size() == i - 1) {
                break;
            }
            m2120L = m2120L(charSequence, str, i2, z);
        } while (m2120L != -1);
        arrayList.add(charSequence.subSequence(i2, charSequence.length()).toString());
        return arrayList;
    }

    /* renamed from: i0 */
    public static /* synthetic */ List m2097i0(CharSequence charSequence, char[] cArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return m2100f0(charSequence, cArr, z, i);
    }

    /* renamed from: j0 */
    public static /* synthetic */ List m2096j0(CharSequence charSequence, String[] strArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return m2099g0(charSequence, strArr, z, i);
    }

    /* renamed from: k0 */
    public static final AbstractC7092c<String> m2095k0(CharSequence charSequence, String[] strArr, boolean z, int i) {
        AbstractC7092c<String> m2209f;
        C7261l.m1863e(charSequence, "$this$splitToSequence");
        C7261l.m1863e(strArr, "delimiters");
        m2209f = C7098i.m2209f(m2104b0(charSequence, strArr, 0, z, i, 2, null), new C7126c(charSequence));
        return m2209f;
    }

    /* renamed from: l0 */
    public static /* synthetic */ AbstractC7092c m2094l0(CharSequence charSequence, String[] strArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return m2095k0(charSequence, strArr, z, i);
    }

    /* renamed from: m0 */
    public static final boolean m2093m0(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        boolean m2132z;
        C7261l.m1863e(charSequence, "$this$startsWith");
        C7261l.m1863e(charSequence2, "prefix");
        if (z || !(charSequence instanceof String) || !(charSequence2 instanceof String)) {
            return m2103c0(charSequence, 0, charSequence2, 0, charSequence2.length(), z);
        }
        m2132z = C7122p.m2132z((String) charSequence, (String) charSequence2, false, 2, null);
        return m2132z;
    }

    /* renamed from: n0 */
    public static /* synthetic */ boolean m2092n0(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m2093m0(charSequence, charSequence2, z);
    }

    /* renamed from: o0 */
    public static final String m2091o0(CharSequence charSequence, C7283c c7283c) {
        C7261l.m1863e(charSequence, "$this$substring");
        C7261l.m1863e(c7283c, "range");
        return charSequence.subSequence(c7283c.m1812h().intValue(), c7283c.m1813g().intValue() + 1).toString();
    }

    /* renamed from: p0 */
    public static final String m2090p0(String str, char c, String str2) {
        int m2112T;
        C7261l.m1863e(str, "$this$substringAfterLast");
        C7261l.m1863e(str2, "missingDelimiterValue");
        m2112T = m2112T(str, c, 0, false, 6, null);
        if (m2112T == -1) {
            return str2;
        }
        String substring = str.substring(m2112T + 1, str.length());
        C7261l.m1864d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: q0 */
    public static /* synthetic */ String m2089q0(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return m2090p0(str, c, str2);
    }

    /* renamed from: r0 */
    public static CharSequence m2088r0(CharSequence charSequence) {
        C7261l.m1863e(charSequence, "$this$trim");
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean m2200c = C7104b.m2200c(charSequence.charAt(!z ? i : length));
            if (!z) {
                if (!m2200c) {
                    z = true;
                } else {
                    i++;
                }
            } else if (!m2200c) {
                break;
            } else {
                length--;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }
}
