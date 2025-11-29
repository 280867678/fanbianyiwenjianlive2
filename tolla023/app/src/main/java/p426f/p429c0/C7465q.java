package p426f.p429c0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p426f.C7477j;
import p426f.C7484o;
import p426f.p428b0.AbstractC7434c;
import p426f.p428b0.C7440i;
import p426f.p430s.C7505g;
import p426f.p430s.C7507h;
import p426f.p430s.C7510j;
import p426f.p430s.C7511k;
import p426f.p430s.C7513m;
import p426f.p440x.p441b.AbstractC7578l;
import p426f.p440x.p441b.AbstractC7582p;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7603l;
import p426f.p446z.C7623a;
import p426f.p446z.C7626c;
import p426f.p446z.C7630f;

/* renamed from: f.c0.q */
/* loaded from: classes2.dex */
public class C7465q extends C7464p {

    /* renamed from: f.c0.q$a */
    /* loaded from: classes2.dex */
    public static final class C7466a extends AbstractC7605m implements AbstractC7582p<CharSequence, Integer, C7477j<? extends Integer, ? extends Integer>> {

        /* renamed from: b */
        final /* synthetic */ char[] f29885b;

        /* renamed from: c */
        final /* synthetic */ boolean f29886c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7466a(char[] cArr, boolean z) {
            super(2);
            this.f29885b = cArr;
            this.f29886c = z;
        }

        @Override // p426f.p440x.p441b.AbstractC7582p
        /* renamed from: c */
        public /* bridge */ /* synthetic */ C7477j<? extends Integer, ? extends Integer> mo1999c(CharSequence charSequence, Integer num) {
            return m2211d(charSequence, num.intValue());
        }

        /* renamed from: d */
        public final C7477j<Integer, Integer> m2211d(CharSequence charSequence, int i) {
            C7603l.m1980e(charSequence, "$receiver");
            int m2241R = C7465q.m2241R(charSequence, this.f29885b, i, this.f29886c);
            if (m2241R < 0) {
                return null;
            }
            return C7484o.m2193a(Integer.valueOf(m2241R), 1);
        }
    }

    /* renamed from: f.c0.q$b */
    /* loaded from: classes2.dex */
    public static final class C7467b extends AbstractC7605m implements AbstractC7582p<CharSequence, Integer, C7477j<? extends Integer, ? extends Integer>> {

        /* renamed from: b */
        final /* synthetic */ List f29887b;

        /* renamed from: c */
        final /* synthetic */ boolean f29888c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7467b(List list, boolean z) {
            super(2);
            this.f29887b = list;
            this.f29888c = z;
        }

        @Override // p426f.p440x.p441b.AbstractC7582p
        /* renamed from: c */
        public /* bridge */ /* synthetic */ C7477j<? extends Integer, ? extends Integer> mo1999c(CharSequence charSequence, Integer num) {
            return m2210d(charSequence, num.intValue());
        }

        /* renamed from: d */
        public final C7477j<Integer, Integer> m2210d(CharSequence charSequence, int i) {
            C7603l.m1980e(charSequence, "$receiver");
            C7477j m2250I = C7465q.m2250I(charSequence, this.f29887b, i, this.f29888c, false);
            if (m2250I != null) {
                return C7484o.m2193a(m2250I.m2202c(), Integer.valueOf(((String) m2250I.m2201d()).length()));
            }
            return null;
        }
    }

    /* renamed from: f.c0.q$c */
    /* loaded from: classes2.dex */
    public static final class C7468c extends AbstractC7605m implements AbstractC7578l<C7626c, String> {

        /* renamed from: b */
        final /* synthetic */ CharSequence f29889b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7468c(CharSequence charSequence) {
            super(1);
            this.f29889b = charSequence;
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: d */
        public final String mo368a(C7626c c7626c) {
            C7603l.m1980e(c7626c, "it");
            return C7465q.m2215r0(this.f29889b, c7626c);
        }
    }

    /* renamed from: C */
    public static final boolean m2256C(CharSequence charSequence, char c, boolean z) {
        int m2243P;
        C7603l.m1980e(charSequence, "$this$contains");
        m2243P = m2243P(charSequence, c, 0, z, 2, null);
        return m2243P >= 0;
    }

    /* renamed from: D */
    public static final boolean m2255D(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        int m2242Q;
        C7603l.m1980e(charSequence, "$this$contains");
        C7603l.m1980e(charSequence2, "other");
        if (charSequence2 instanceof String) {
            m2242Q = m2242Q(charSequence, (String) charSequence2, 0, z, 2, null);
            if (m2242Q >= 0) {
                return true;
            }
        } else if (m2244O(charSequence, charSequence2, 0, charSequence.length(), z, false, 16, null) >= 0) {
            return true;
        }
        return false;
    }

    /* renamed from: E */
    public static /* synthetic */ boolean m2254E(CharSequence charSequence, char c, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m2256C(charSequence, c, z);
    }

    /* renamed from: F */
    public static /* synthetic */ boolean m2253F(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m2255D(charSequence, charSequence2, z);
    }

    /* renamed from: G */
    public static final boolean m2252G(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        boolean m2272l;
        C7603l.m1980e(charSequence, "$this$endsWith");
        C7603l.m1980e(charSequence2, "suffix");
        if (z || !(charSequence instanceof String) || !(charSequence2 instanceof String)) {
            return m2229d0(charSequence, charSequence.length() - charSequence2.length(), charSequence2, 0, charSequence2.length(), z);
        }
        m2272l = C7464p.m2272l((String) charSequence, (String) charSequence2, false, 2, null);
        return m2272l;
    }

    /* renamed from: H */
    public static /* synthetic */ boolean m2251H(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m2252G(charSequence, charSequence2, z);
    }

    /* renamed from: I */
    public static final C7477j<Integer, String> m2250I(CharSequence charSequence, Collection<String> collection, int i, boolean z, boolean z2) {
        int m1918c;
        C7623a m1916e;
        int m1937b;
        Object obj;
        String str;
        Object obj2;
        int m1919b;
        if (!z && collection.size() == 1) {
            String str2 = (String) C7510j.m2132H(collection);
            int m2242Q = !z2 ? m2242Q(charSequence, str2, i, false, 4, null) : m2237V(charSequence, str2, i, false, 4, null);
            if (m2242Q >= 0) {
                return C7484o.m2193a(Integer.valueOf(m2242Q), str2);
            }
            return null;
        }
        if (!z2) {
            m1919b = C7630f.m1919b(i, 0);
            m1916e = new C7626c(m1919b, charSequence.length());
        } else {
            m1918c = C7630f.m1918c(i, m2248K(charSequence));
            m1916e = C7630f.m1916e(m1918c, 0);
        }
        if (!(charSequence instanceof String)) {
            m1937b = m1916e.m1937b();
            int m1936c = m1916e.m1936c();
            int m1935d = m1916e.m1935d();
            if (m1935d < 0 ? m1937b >= m1936c : m1937b <= m1936c) {
                while (true) {
                    Iterator<T> it = collection.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        String str3 = (String) obj;
                        if (m2229d0(str3, 0, charSequence, m1937b, str3.length(), z)) {
                            break;
                        }
                    }
                    str = (String) obj;
                    if (str == null) {
                        if (m1937b == m1936c) {
                            break;
                        }
                        m1937b += m1935d;
                    } else {
                        break;
                    }
                }
            }
            return null;
        }
        m1937b = m1916e.m1937b();
        int m1936c2 = m1916e.m1936c();
        int m1935d2 = m1916e.m1935d();
        if (m1935d2 < 0 ? m1937b >= m1936c2 : m1937b <= m1936c2) {
            while (true) {
                Iterator<T> it2 = collection.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it2.next();
                    String str4 = (String) obj2;
                    if (C7464p.m2267q(str4, 0, (String) charSequence, m1937b, str4.length(), z)) {
                        break;
                    }
                }
                str = (String) obj2;
                if (str == null) {
                    if (m1937b == m1936c2) {
                        break;
                    }
                    m1937b += m1935d2;
                } else {
                    break;
                }
            }
            return C7484o.m2193a(Integer.valueOf(m1937b), str);
        }
        return null;
    }

    /* renamed from: J */
    public static final C7626c m2249J(CharSequence charSequence) {
        C7603l.m1980e(charSequence, "$this$indices");
        return new C7626c(0, charSequence.length() - 1);
    }

    /* renamed from: K */
    public static final int m2248K(CharSequence charSequence) {
        C7603l.m1980e(charSequence, "$this$lastIndex");
        return charSequence.length() - 1;
    }

    /* renamed from: L */
    public static final int m2247L(CharSequence charSequence, char c, int i, boolean z) {
        C7603l.m1980e(charSequence, "$this$indexOf");
        return (z || !(charSequence instanceof String)) ? m2241R(charSequence, new char[]{c}, i, z) : ((String) charSequence).indexOf(c, i);
    }

    /* renamed from: M */
    public static final int m2246M(CharSequence charSequence, String str, int i, boolean z) {
        C7603l.m1980e(charSequence, "$this$indexOf");
        C7603l.m1980e(str, "string");
        return (z || !(charSequence instanceof String)) ? m2244O(charSequence, str, i, charSequence.length(), z, false, 16, null) : ((String) charSequence).indexOf(str, i);
    }

    /* renamed from: N */
    private static final int m2245N(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        int m1918c;
        int m1919b;
        C7623a m1916e;
        int m1919b2;
        int m1918c2;
        if (!z2) {
            m1919b2 = C7630f.m1919b(i, 0);
            m1918c2 = C7630f.m1918c(i2, charSequence.length());
            m1916e = new C7626c(m1919b2, m1918c2);
        } else {
            m1918c = C7630f.m1918c(i, m2248K(charSequence));
            m1919b = C7630f.m1919b(i2, 0);
            m1916e = C7630f.m1916e(m1918c, m1919b);
        }
        if (!(charSequence instanceof String) || !(charSequence2 instanceof String)) {
            int m1937b = m1916e.m1937b();
            int m1936c = m1916e.m1936c();
            int m1935d = m1916e.m1935d();
            if (m1935d >= 0) {
                if (m1937b > m1936c) {
                    return -1;
                }
            } else if (m1937b < m1936c) {
                return -1;
            }
            while (!m2229d0(charSequence2, 0, charSequence, m1937b, charSequence2.length(), z)) {
                if (m1937b == m1936c) {
                    return -1;
                }
                m1937b += m1935d;
            }
            return m1937b;
        }
        int m1937b2 = m1916e.m1937b();
        int m1936c2 = m1916e.m1936c();
        int m1935d2 = m1916e.m1935d();
        if (m1935d2 >= 0) {
            if (m1937b2 > m1936c2) {
                return -1;
            }
        } else if (m1937b2 < m1936c2) {
            return -1;
        }
        while (!C7464p.m2267q((String) charSequence2, 0, (String) charSequence, m1937b2, charSequence2.length(), z)) {
            if (m1937b2 == m1936c2) {
                return -1;
            }
            m1937b2 += m1935d2;
        }
        return m1937b2;
    }

    /* renamed from: O */
    static /* synthetic */ int m2244O(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2, int i3, Object obj) {
        return m2245N(charSequence, charSequence2, i, i2, z, (i3 & 16) != 0 ? false : z2);
    }

    /* renamed from: P */
    public static /* synthetic */ int m2243P(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return m2247L(charSequence, c, i, z);
    }

    /* renamed from: Q */
    public static /* synthetic */ int m2242Q(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return m2246M(charSequence, str, i, z);
    }

    /* renamed from: R */
    public static final int m2241R(CharSequence charSequence, char[] cArr, int i, boolean z) {
        int m1919b;
        boolean z2;
        char m2143o;
        C7603l.m1980e(charSequence, "$this$indexOfAny");
        C7603l.m1980e(cArr, "chars");
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            m2143o = C7507h.m2143o(cArr);
            return ((String) charSequence).indexOf(m2143o, i);
        }
        m1919b = C7630f.m1919b(i, 0);
        int m2248K = m2248K(charSequence);
        if (m1919b > m2248K) {
            return -1;
        }
        while (true) {
            char charAt = charSequence.charAt(m1919b);
            int length = cArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    z2 = false;
                    break;
                } else if (C7447c.m2328d(cArr[i2], charAt, z)) {
                    z2 = true;
                    break;
                } else {
                    i2++;
                }
            }
            if (z2) {
                return m1919b;
            }
            if (m1919b == m2248K) {
                return -1;
            }
            m1919b++;
        }
    }

    /* renamed from: S */
    public static final int m2240S(CharSequence charSequence, char c, int i, boolean z) {
        C7603l.m1980e(charSequence, "$this$lastIndexOf");
        return (z || !(charSequence instanceof String)) ? m2236W(charSequence, new char[]{c}, i, z) : ((String) charSequence).lastIndexOf(c, i);
    }

    /* renamed from: T */
    public static final int m2239T(CharSequence charSequence, String str, int i, boolean z) {
        C7603l.m1980e(charSequence, "$this$lastIndexOf");
        C7603l.m1980e(str, "string");
        return (z || !(charSequence instanceof String)) ? m2245N(charSequence, str, i, 0, z, true) : ((String) charSequence).lastIndexOf(str, i);
    }

    /* renamed from: U */
    public static /* synthetic */ int m2238U(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = m2248K(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return m2240S(charSequence, c, i, z);
    }

    /* renamed from: V */
    public static /* synthetic */ int m2237V(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = m2248K(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return m2239T(charSequence, str, i, z);
    }

    /* renamed from: W */
    public static final int m2236W(CharSequence charSequence, char[] cArr, int i, boolean z) {
        int m1918c;
        char m2143o;
        C7603l.m1980e(charSequence, "$this$lastIndexOfAny");
        C7603l.m1980e(cArr, "chars");
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            m2143o = C7507h.m2143o(cArr);
            return ((String) charSequence).lastIndexOf(m2143o, i);
        }
        for (m1918c = C7630f.m1918c(i, m2248K(charSequence)); m1918c >= 0; m1918c--) {
            char charAt = charSequence.charAt(m1918c);
            int length = cArr.length;
            boolean z2 = false;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                } else if (C7447c.m2328d(cArr[i2], charAt, z)) {
                    z2 = true;
                    break;
                } else {
                    i2++;
                }
            }
            if (z2) {
                return m1918c;
            }
        }
        return -1;
    }

    /* renamed from: X */
    public static final AbstractC7434c<String> m2235X(CharSequence charSequence) {
        C7603l.m1980e(charSequence, "$this$lineSequence");
        return m2218o0(charSequence, new String[]{"\r\n", "\n", "\r"}, false, 0, 6, null);
    }

    /* renamed from: Y */
    public static final List<String> m2234Y(CharSequence charSequence) {
        List<String> m2336h;
        C7603l.m1980e(charSequence, "$this$lines");
        m2336h = C7440i.m2336h(m2235X(charSequence));
        return m2336h;
    }

    /* renamed from: Z */
    private static final AbstractC7434c<C7626c> m2233Z(CharSequence charSequence, char[] cArr, int i, boolean z, int i2) {
        if (i2 >= 0) {
            return new C7449e(charSequence, i, i2, new C7466a(cArr, z));
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i2 + '.').toString());
    }

    /* renamed from: a0 */
    private static final AbstractC7434c<C7626c> m2232a0(CharSequence charSequence, String[] strArr, int i, boolean z, int i2) {
        List m2158b;
        if (i2 >= 0) {
            m2158b = C7505g.m2158b(strArr);
            return new C7449e(charSequence, i, i2, new C7467b(m2158b, z));
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i2 + '.').toString());
    }

    /* renamed from: b0 */
    static /* synthetic */ AbstractC7434c m2231b0(CharSequence charSequence, char[] cArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return m2233Z(charSequence, cArr, i, z, i2);
    }

    /* renamed from: c0 */
    static /* synthetic */ AbstractC7434c m2230c0(CharSequence charSequence, String[] strArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return m2232a0(charSequence, strArr, i, z, i2);
    }

    /* renamed from: d0 */
    public static final boolean m2229d0(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        C7603l.m1980e(charSequence, "$this$regionMatchesImpl");
        C7603l.m1980e(charSequence2, "other");
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!C7447c.m2328d(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: e0 */
    public static String m2228e0(String str, CharSequence charSequence) {
        boolean m2216q0;
        C7603l.m1980e(str, "$this$removePrefix");
        C7603l.m1980e(charSequence, "prefix");
        m2216q0 = m2216q0(str, charSequence, false, 2, null);
        if (m2216q0) {
            String substring = str.substring(charSequence.length());
            C7603l.m1981d(substring, "(this as java.lang.String).substring(startIndex)");
            return substring;
        }
        return str;
    }

    /* renamed from: f0 */
    public static String m2227f0(String str, CharSequence charSequence) {
        C7603l.m1980e(str, "$this$removeSuffix");
        C7603l.m1980e(charSequence, "suffix");
        if (m2251H(str, charSequence, false, 2, null)) {
            String substring = str.substring(0, str.length() - charSequence.length());
            C7603l.m1981d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }
        return str;
    }

    /* renamed from: g0 */
    public static String m2226g0(String str, CharSequence charSequence) {
        C7603l.m1980e(str, "$this$removeSurrounding");
        C7603l.m1980e(charSequence, "delimiter");
        return m2225h0(str, charSequence, charSequence);
    }

    /* renamed from: h0 */
    public static final String m2225h0(String str, CharSequence charSequence, CharSequence charSequence2) {
        boolean m2216q0;
        C7603l.m1980e(str, "$this$removeSurrounding");
        C7603l.m1980e(charSequence, "prefix");
        C7603l.m1980e(charSequence2, "suffix");
        if (str.length() >= charSequence.length() + charSequence2.length()) {
            m2216q0 = m2216q0(str, charSequence, false, 2, null);
            if (!m2216q0 || !m2251H(str, charSequence2, false, 2, null)) {
                return str;
            }
            String substring = str.substring(charSequence.length(), str.length() - charSequence2.length());
            C7603l.m1981d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }
        return str;
    }

    /* renamed from: i0 */
    public static final List<String> m2224i0(CharSequence charSequence, char[] cArr, boolean z, int i) {
        Iterable<C7626c> m2343a;
        int m2090q;
        C7603l.m1980e(charSequence, "$this$split");
        C7603l.m1980e(cArr, "delimiters");
        if (cArr.length == 1) {
            return m2222k0(charSequence, String.valueOf(cArr[0]), z, i);
        }
        m2343a = C7440i.m2343a(m2231b0(charSequence, cArr, 0, z, i, 2, null));
        m2090q = C7513m.m2090q(m2343a, 10);
        ArrayList arrayList = new ArrayList(m2090q);
        for (C7626c c7626c : m2343a) {
            arrayList.add(m2215r0(charSequence, c7626c));
        }
        return arrayList;
    }

    /* renamed from: j0 */
    public static final List<String> m2223j0(CharSequence charSequence, String[] strArr, boolean z, int i) {
        Iterable<C7626c> m2343a;
        int m2090q;
        C7603l.m1980e(charSequence, "$this$split");
        C7603l.m1980e(strArr, "delimiters");
        boolean z2 = true;
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                z2 = false;
            }
            if (!z2) {
                return m2222k0(charSequence, str, z, i);
            }
        }
        m2343a = C7440i.m2343a(m2230c0(charSequence, strArr, 0, z, i, 2, null));
        m2090q = C7513m.m2090q(m2343a, 10);
        ArrayList arrayList = new ArrayList(m2090q);
        for (C7626c c7626c : m2343a) {
            arrayList.add(m2215r0(charSequence, c7626c));
        }
        return arrayList;
    }

    /* renamed from: k0 */
    private static final List<String> m2222k0(CharSequence charSequence, String str, boolean z, int i) {
        List<String> m2105b;
        int i2 = 0;
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("Limit must be non-negative, but was " + i + '.').toString());
        }
        int m2246M = m2246M(charSequence, str, 0, z);
        if (m2246M == -1 || i == 1) {
            m2105b = C7511k.m2105b(charSequence.toString());
            return m2105b;
        }
        boolean z2 = i > 0;
        int i3 = 10;
        if (z2) {
            i3 = C7630f.m1918c(i, 10);
        }
        ArrayList arrayList = new ArrayList(i3);
        do {
            arrayList.add(charSequence.subSequence(i2, m2246M).toString());
            i2 = str.length() + m2246M;
            if (z2 && arrayList.size() == i - 1) {
                break;
            }
            m2246M = m2246M(charSequence, str, i2, z);
        } while (m2246M != -1);
        arrayList.add(charSequence.subSequence(i2, charSequence.length()).toString());
        return arrayList;
    }

    /* renamed from: l0 */
    public static /* synthetic */ List m2221l0(CharSequence charSequence, char[] cArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return m2224i0(charSequence, cArr, z, i);
    }

    /* renamed from: m0 */
    public static /* synthetic */ List m2220m0(CharSequence charSequence, String[] strArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return m2223j0(charSequence, strArr, z, i);
    }

    /* renamed from: n0 */
    public static final AbstractC7434c<String> m2219n0(CharSequence charSequence, String[] strArr, boolean z, int i) {
        AbstractC7434c<String> m2338f;
        C7603l.m1980e(charSequence, "$this$splitToSequence");
        C7603l.m1980e(strArr, "delimiters");
        m2338f = C7440i.m2338f(m2230c0(charSequence, strArr, 0, z, i, 2, null), new C7468c(charSequence));
        return m2338f;
    }

    /* renamed from: o0 */
    public static /* synthetic */ AbstractC7434c m2218o0(CharSequence charSequence, String[] strArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return m2219n0(charSequence, strArr, z, i);
    }

    /* renamed from: p0 */
    public static final boolean m2217p0(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        boolean m2274A;
        C7603l.m1980e(charSequence, "$this$startsWith");
        C7603l.m1980e(charSequence2, "prefix");
        if (z || !(charSequence instanceof String) || !(charSequence2 instanceof String)) {
            return m2229d0(charSequence, 0, charSequence2, 0, charSequence2.length(), z);
        }
        m2274A = C7464p.m2274A((String) charSequence, (String) charSequence2, false, 2, null);
        return m2274A;
    }

    /* renamed from: q0 */
    public static /* synthetic */ boolean m2216q0(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m2217p0(charSequence, charSequence2, z);
    }

    /* renamed from: r0 */
    public static final String m2215r0(CharSequence charSequence, C7626c c7626c) {
        C7603l.m1980e(charSequence, "$this$substring");
        C7603l.m1980e(c7626c, "range");
        return charSequence.subSequence(c7626c.m1929h().intValue(), c7626c.m1930g().intValue() + 1).toString();
    }

    /* renamed from: s0 */
    public static final String m2214s0(String str, char c, String str2) {
        int m2238U;
        C7603l.m1980e(str, "$this$substringAfterLast");
        C7603l.m1980e(str2, "missingDelimiterValue");
        m2238U = m2238U(str, c, 0, false, 6, null);
        if (m2238U == -1) {
            return str2;
        }
        String substring = str.substring(m2238U + 1, str.length());
        C7603l.m1981d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: t0 */
    public static /* synthetic */ String m2213t0(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return m2214s0(str, c, str2);
    }

    /* renamed from: u0 */
    public static CharSequence m2212u0(CharSequence charSequence) {
        C7603l.m1980e(charSequence, "$this$trim");
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean m2329c = C7446b.m2329c(charSequence.charAt(!z ? i : length));
            if (!z) {
                if (!m2329c) {
                    z = true;
                } else {
                    i++;
                }
            } else if (!m2329c) {
                break;
            } else {
                length--;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }
}
