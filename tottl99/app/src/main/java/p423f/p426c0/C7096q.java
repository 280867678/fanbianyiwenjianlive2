package p423f.p426c0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p423f.C7108j;
import p423f.C7115o;
import p423f.p425b0.AbstractC7065c;
import p423f.p425b0.C7071i;
import p423f.p427s.C7136g;
import p423f.p427s.C7138h;
import p423f.p427s.C7141j;
import p423f.p427s.C7142k;
import p423f.p427s.C7144m;
import p423f.p437x.p438b.AbstractC7209l;
import p423f.p437x.p438b.AbstractC7213p;
import p423f.p437x.p439c.AbstractC7236m;
import p423f.p437x.p439c.C7234l;
import p423f.p443z.C7253a;
import p423f.p443z.C7256c;
import p423f.p443z.C7260f;

/* renamed from: f.c0.q */
/* loaded from: classes2.dex */
public class C7096q extends C7095p {

    /* renamed from: f.c0.q$a */
    /* loaded from: classes2.dex */
    public static final class C7097a extends AbstractC7236m implements AbstractC7213p<CharSequence, Integer, C7108j<? extends Integer, ? extends Integer>> {

        /* renamed from: b */
        final /* synthetic */ char[] f26278b;

        /* renamed from: c */
        final /* synthetic */ boolean f26279c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7097a(char[] cArr, boolean z) {
            super(2);
            this.f26278b = cArr;
            this.f26279c = z;
        }

        @Override // p423f.p437x.p438b.AbstractC7213p
        /* renamed from: c */
        public /* bridge */ /* synthetic */ C7108j<? extends Integer, ? extends Integer> mo6776c(CharSequence charSequence, Integer num) {
            return mo24817d(charSequence, num.intValue());
        }

        /* renamed from: d */
        public final C7108j<Integer, Integer> mo24817d(CharSequence charSequence, int i) {
            C7234l.m30617e(charSequence, "$receiver");
            int m30345Q = C7096q.m30345Q(charSequence, this.f26278b, i, this.f26279c);
            if (m30345Q < 0) {
                return null;
            }
            return C7115o.m30394a(Integer.valueOf(m30345Q), 1);
        }
    }

    /* renamed from: f.c0.q$b */
    /* loaded from: classes2.dex */
    public static final class C7098b extends AbstractC7236m implements AbstractC7213p<CharSequence, Integer, C7108j<? extends Integer, ? extends Integer>> {

        /* renamed from: b */
        final /* synthetic */ List f26280b;

        /* renamed from: c */
        final /* synthetic */ boolean f26281c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7098b(List list, boolean z) {
            super(2);
            this.f26280b = list;
            this.f26281c = z;
        }

        @Override // p423f.p437x.p438b.AbstractC7213p
        /* renamed from: c */
        public /* bridge */ /* synthetic */ C7108j<? extends Integer, ? extends Integer> mo6776c(CharSequence charSequence, Integer num) {
            return mo24818d(charSequence, num.intValue());
        }

        /* renamed from: d */
        public final C7108j<Integer, Integer> mo24818d(CharSequence charSequence, int i) {
            C7234l.m30617e(charSequence, "$receiver");
            C7108j m30336H = C7096q.m30336H(charSequence, this.f26280b, i, this.f26281c, false);
            if (m30336H != null) {
                return C7115o.m30394a(m30336H.mo24823c(), Integer.valueOf(((String) m30336H.mo24824d()).length()));
            }
            return null;
        }
    }

    /* renamed from: f.c0.q$c */
    /* loaded from: classes2.dex */
    public static final class C7099c extends AbstractC7236m implements AbstractC7209l<C7256c, String> {

        /* renamed from: b */
        final /* synthetic */ CharSequence f26282b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7099c(CharSequence charSequence) {
            super(1);
            this.f26282b = charSequence;
        }

        @Override // p423f.p437x.p438b.AbstractC7209l
        /* renamed from: d */
        public final String mo21298a(C7256c c7256c) {
            C7234l.m30617e(c7256c, "it");
            return C7096q.m30369o0(this.f26282b, c7256c);
        }
    }

    /* renamed from: B */
    public static final boolean m30330B(CharSequence charSequence, char c, boolean z) {
        int m30343O;
        C7234l.m30617e(charSequence, "$this$contains");
        m30343O = m30343O(charSequence, c, 0, z, 2, null);
        return m30343O >= 0;
    }

    /* renamed from: C */
    public static final boolean m30331C(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        int m30344P;
        C7234l.m30617e(charSequence, "$this$contains");
        C7234l.m30617e(charSequence2, "other");
        if (charSequence2 instanceof String) {
            m30344P = m30344P(charSequence, (String) charSequence2, 0, z, 2, null);
            if (m30344P >= 0) {
                return true;
            }
        } else if (m30342N(charSequence, charSequence2, 0, charSequence.length(), z, false, 16, null) >= 0) {
            return true;
        }
        return false;
    }

    /* renamed from: D */
    public static /* synthetic */ boolean m30332D(CharSequence charSequence, char c, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m30330B(charSequence, c, z);
    }

    /* renamed from: E */
    public static /* synthetic */ boolean m30333E(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m30331C(charSequence, charSequence2, z);
    }

    /* renamed from: F */
    public static final boolean m30334F(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        boolean m30314l;
        C7234l.m30617e(charSequence, "$this$endsWith");
        C7234l.m30617e(charSequence2, "suffix");
        if (z || !(charSequence instanceof String) || !(charSequence2 instanceof String)) {
            return m30357c0(charSequence, charSequence.length() - charSequence2.length(), charSequence2, 0, charSequence2.length(), z);
        }
        m30314l = C7095p.m30314l((String) charSequence, (String) charSequence2, false, 2, null);
        return m30314l;
    }

    /* renamed from: G */
    public static /* synthetic */ boolean m30335G(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m30334F(charSequence, charSequence2, z);
    }

    /* renamed from: H */
    public static final C7108j<Integer, String> m30336H(CharSequence charSequence, Collection<String> collection, int i, boolean z, boolean z2) {
        int m30689c;
        C7253a m30691e;
        int mo25046b;
        Object obj;
        String str;
        Object obj2;
        int m30688b;
        if (!z && collection.size() == 1) {
            String str2 = (String) C7141j.m30456F(collection);
            int m30344P = !z2 ? m30344P(charSequence, str2, i, false, 4, null) : m30349U(charSequence, str2, i, false, 4, null);
            if (m30344P >= 0) {
                return C7115o.m30394a(Integer.valueOf(m30344P), str2);
            }
            return null;
        }
        if (!z2) {
            m30688b = C7260f.m30688b(i, 0);
            m30691e = new C7256c(m30688b, charSequence.length());
        } else {
            m30689c = C7260f.m30689c(i, m30338J(charSequence));
            m30691e = C7260f.m30691e(m30689c, 0);
        }
        if (!(charSequence instanceof String)) {
            mo25046b = m30691e.mo25046b();
            int mo25047c = m30691e.mo25047c();
            int mo25048d = m30691e.mo25048d();
            if (mo25048d < 0 ? mo25046b >= mo25047c : mo25046b <= mo25047c) {
                while (true) {
                    Iterator<T> it = collection.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        String str3 = (String) obj;
                        if (m30357c0(str3, 0, charSequence, mo25046b, str3.length(), z)) {
                            break;
                        }
                    }
                    str = (String) obj;
                    if (str == null) {
                        if (mo25046b == mo25047c) {
                            break;
                        }
                        mo25046b += mo25048d;
                    } else {
                        break;
                    }
                }
            }
            return null;
        }
        mo25046b = m30691e.mo25046b();
        int mo25047c2 = m30691e.mo25047c();
        int mo25048d2 = m30691e.mo25048d();
        if (mo25048d2 < 0 ? mo25046b >= mo25047c2 : mo25046b <= mo25047c2) {
            while (true) {
                Iterator<T> it2 = collection.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it2.next();
                    String str4 = (String) obj2;
                    if (C7095p.m30318p(str4, 0, (String) charSequence, mo25046b, str4.length(), z)) {
                        break;
                    }
                }
                str = (String) obj2;
                if (str == null) {
                    if (mo25046b == mo25047c2) {
                        break;
                    }
                    mo25046b += mo25048d2;
                } else {
                    break;
                }
            }
            return C7115o.m30394a(Integer.valueOf(mo25046b), str);
        }
        return null;
    }

    /* renamed from: I */
    public static final C7256c m30337I(CharSequence charSequence) {
        C7234l.m30617e(charSequence, "$this$indices");
        return new C7256c(0, charSequence.length() - 1);
    }

    /* renamed from: J */
    public static final int m30338J(CharSequence charSequence) {
        C7234l.m30617e(charSequence, "$this$lastIndex");
        return charSequence.length() - 1;
    }

    /* renamed from: K */
    public static final int m30339K(CharSequence charSequence, char c, int i, boolean z) {
        C7234l.m30617e(charSequence, "$this$indexOf");
        return (z || !(charSequence instanceof String)) ? m30345Q(charSequence, new char[]{c}, i, z) : ((String) charSequence).indexOf(c, i);
    }

    /* renamed from: L */
    public static final int m30340L(CharSequence charSequence, String str, int i, boolean z) {
        C7234l.m30617e(charSequence, "$this$indexOf");
        C7234l.m30617e(str, "string");
        return (z || !(charSequence instanceof String)) ? m30342N(charSequence, str, i, charSequence.length(), z, false, 16, null) : ((String) charSequence).indexOf(str, i);
    }

    /* renamed from: M */
    private static final int m30341M(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        int m30689c;
        int m30688b;
        C7253a m30691e;
        int m30688b2;
        int m30689c2;
        if (!z2) {
            m30688b2 = C7260f.m30688b(i, 0);
            m30689c2 = C7260f.m30689c(i2, charSequence.length());
            m30691e = new C7256c(m30688b2, m30689c2);
        } else {
            m30689c = C7260f.m30689c(i, m30338J(charSequence));
            m30688b = C7260f.m30688b(i2, 0);
            m30691e = C7260f.m30691e(m30689c, m30688b);
        }
        if (!(charSequence instanceof String) || !(charSequence2 instanceof String)) {
            int mo25046b = m30691e.mo25046b();
            int mo25047c = m30691e.mo25047c();
            int mo25048d = m30691e.mo25048d();
            if (mo25048d >= 0) {
                if (mo25046b > mo25047c) {
                    return -1;
                }
            } else if (mo25046b < mo25047c) {
                return -1;
            }
            while (!m30357c0(charSequence2, 0, charSequence, mo25046b, charSequence2.length(), z)) {
                if (mo25046b == mo25047c) {
                    return -1;
                }
                mo25046b += mo25048d;
            }
            return mo25046b;
        }
        int mo25046b2 = m30691e.mo25046b();
        int mo25047c2 = m30691e.mo25047c();
        int mo25048d2 = m30691e.mo25048d();
        if (mo25048d2 >= 0) {
            if (mo25046b2 > mo25047c2) {
                return -1;
            }
        } else if (mo25046b2 < mo25047c2) {
            return -1;
        }
        while (!C7095p.m30318p((String) charSequence2, 0, (String) charSequence, mo25046b2, charSequence2.length(), z)) {
            if (mo25046b2 == mo25047c2) {
                return -1;
            }
            mo25046b2 += mo25048d2;
        }
        return mo25046b2;
    }

    /* renamed from: N */
    static /* synthetic */ int m30342N(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2, int i3, Object obj) {
        return m30341M(charSequence, charSequence2, i, i2, z, (i3 & 16) != 0 ? false : z2);
    }

    /* renamed from: O */
    public static /* synthetic */ int m30343O(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return m30339K(charSequence, c, i, z);
    }

    /* renamed from: P */
    public static /* synthetic */ int m30344P(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return m30340L(charSequence, str, i, z);
    }

    /* renamed from: Q */
    public static final int m30345Q(CharSequence charSequence, char[] cArr, int i, boolean z) {
        int m30688b;
        boolean z2;
        char m30446n;
        C7234l.m30617e(charSequence, "$this$indexOfAny");
        C7234l.m30617e(cArr, "chars");
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            m30446n = C7138h.m30446n(cArr);
            return ((String) charSequence).indexOf(m30446n, i);
        }
        m30688b = C7260f.m30688b(i, 0);
        int m30338J = m30338J(charSequence);
        if (m30688b > m30338J) {
            return -1;
        }
        while (true) {
            char charAt = charSequence.charAt(m30688b);
            int length = cArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    z2 = false;
                    break;
                } else if (C7078c.m30259d(cArr[i2], charAt, z)) {
                    z2 = true;
                    break;
                } else {
                    i2++;
                }
            }
            if (z2) {
                return m30688b;
            }
            if (m30688b == m30338J) {
                return -1;
            }
            m30688b++;
        }
    }

    /* renamed from: R */
    public static final int m30346R(CharSequence charSequence, char c, int i, boolean z) {
        C7234l.m30617e(charSequence, "$this$lastIndexOf");
        return (z || !(charSequence instanceof String)) ? m30350V(charSequence, new char[]{c}, i, z) : ((String) charSequence).lastIndexOf(c, i);
    }

    /* renamed from: S */
    public static final int m30347S(CharSequence charSequence, String str, int i, boolean z) {
        C7234l.m30617e(charSequence, "$this$lastIndexOf");
        C7234l.m30617e(str, "string");
        return (z || !(charSequence instanceof String)) ? m30341M(charSequence, str, i, 0, z, true) : ((String) charSequence).lastIndexOf(str, i);
    }

    /* renamed from: T */
    public static /* synthetic */ int m30348T(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = m30338J(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return m30346R(charSequence, c, i, z);
    }

    /* renamed from: U */
    public static /* synthetic */ int m30349U(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = m30338J(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return m30347S(charSequence, str, i, z);
    }

    /* renamed from: V */
    public static final int m30350V(CharSequence charSequence, char[] cArr, int i, boolean z) {
        int m30689c;
        char m30446n;
        C7234l.m30617e(charSequence, "$this$lastIndexOfAny");
        C7234l.m30617e(cArr, "chars");
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            m30446n = C7138h.m30446n(cArr);
            return ((String) charSequence).lastIndexOf(m30446n, i);
        }
        for (m30689c = C7260f.m30689c(i, m30338J(charSequence)); m30689c >= 0; m30689c--) {
            char charAt = charSequence.charAt(m30689c);
            int length = cArr.length;
            boolean z2 = false;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                } else if (C7078c.m30259d(cArr[i2], charAt, z)) {
                    z2 = true;
                    break;
                } else {
                    i2++;
                }
            }
            if (z2) {
                return m30689c;
            }
        }
        return -1;
    }

    /* renamed from: W */
    public static final AbstractC7065c<String> m30351W(CharSequence charSequence) {
        C7234l.m30617e(charSequence, "$this$lineSequence");
        return m30366l0(charSequence, new String[]{"\r\n", "\n", "\r"}, false, 0, 6, null);
    }

    /* renamed from: X */
    public static final List<String> m30352X(CharSequence charSequence) {
        List<String> m30251h;
        C7234l.m30617e(charSequence, "$this$lines");
        m30251h = C7071i.m30251h(m30351W(charSequence));
        return m30251h;
    }

    /* renamed from: Y */
    private static final AbstractC7065c<C7256c> m30353Y(CharSequence charSequence, char[] cArr, int i, boolean z, int i2) {
        if (i2 >= 0) {
            return new C7080e(charSequence, i, i2, new C7097a(cArr, z));
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i2 + '.').toString());
    }

    /* renamed from: Z */
    private static final AbstractC7065c<C7256c> m30354Z(CharSequence charSequence, String[] strArr, int i, boolean z, int i2) {
        List m30432b;
        if (i2 >= 0) {
            m30432b = C7136g.m30432b(strArr);
            return new C7080e(charSequence, i, i2, new C7098b(m30432b, z));
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i2 + '.').toString());
    }

    /* renamed from: a0 */
    static /* synthetic */ AbstractC7065c m30355a0(CharSequence charSequence, char[] cArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return m30353Y(charSequence, cArr, i, z, i2);
    }

    /* renamed from: b0 */
    static /* synthetic */ AbstractC7065c m30356b0(CharSequence charSequence, String[] strArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return m30354Z(charSequence, strArr, i, z, i2);
    }

    /* renamed from: c0 */
    public static final boolean m30357c0(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        C7234l.m30617e(charSequence, "$this$regionMatchesImpl");
        C7234l.m30617e(charSequence2, "other");
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!C7078c.m30259d(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d0 */
    public static String m30358d0(String str, CharSequence charSequence) {
        boolean m30368n0;
        C7234l.m30617e(str, "$this$removePrefix");
        C7234l.m30617e(charSequence, "prefix");
        m30368n0 = m30368n0(str, charSequence, false, 2, null);
        if (m30368n0) {
            String substring = str.substring(charSequence.length());
            C7234l.m30616d(substring, "(this as java.lang.String).substring(startIndex)");
            return substring;
        }
        return str;
    }

    /* renamed from: e0 */
    public static String m30359e0(String str, CharSequence charSequence) {
        C7234l.m30617e(str, "$this$removeSuffix");
        C7234l.m30617e(charSequence, "suffix");
        if (m30335G(str, charSequence, false, 2, null)) {
            String substring = str.substring(0, str.length() - charSequence.length());
            C7234l.m30616d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }
        return str;
    }

    /* renamed from: f0 */
    public static final List<String> m30360f0(CharSequence charSequence, char[] cArr, boolean z, int i) {
        Iterable<C7256c> m30244a;
        int m30495p;
        C7234l.m30617e(charSequence, "$this$split");
        C7234l.m30617e(cArr, "delimiters");
        if (cArr.length == 1) {
            return m30362h0(charSequence, String.valueOf(cArr[0]), z, i);
        }
        m30244a = C7071i.m30244a(m30355a0(charSequence, cArr, 0, z, i, 2, null));
        m30495p = C7144m.m30495p(m30244a, 10);
        ArrayList arrayList = new ArrayList(m30495p);
        for (C7256c c7256c : m30244a) {
            arrayList.add(m30369o0(charSequence, c7256c));
        }
        return arrayList;
    }

    /* renamed from: g0 */
    public static final List<String> m30361g0(CharSequence charSequence, String[] strArr, boolean z, int i) {
        Iterable<C7256c> m30244a;
        int m30495p;
        C7234l.m30617e(charSequence, "$this$split");
        C7234l.m30617e(strArr, "delimiters");
        boolean z2 = true;
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                z2 = false;
            }
            if (!z2) {
                return m30362h0(charSequence, str, z, i);
            }
        }
        m30244a = C7071i.m30244a(m30356b0(charSequence, strArr, 0, z, i, 2, null));
        m30495p = C7144m.m30495p(m30244a, 10);
        ArrayList arrayList = new ArrayList(m30495p);
        for (C7256c c7256c : m30244a) {
            arrayList.add(m30369o0(charSequence, c7256c));
        }
        return arrayList;
    }

    /* renamed from: h0 */
    private static final List<String> m30362h0(CharSequence charSequence, String str, boolean z, int i) {
        List<String> m30481b;
        int i2 = 0;
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("Limit must be non-negative, but was " + i + '.').toString());
        }
        int m30340L = m30340L(charSequence, str, 0, z);
        if (m30340L == -1 || i == 1) {
            m30481b = C7142k.m30481b(charSequence.toString());
            return m30481b;
        }
        boolean z2 = i > 0;
        int i3 = 10;
        if (z2) {
            i3 = C7260f.m30689c(i, 10);
        }
        ArrayList arrayList = new ArrayList(i3);
        do {
            arrayList.add(charSequence.subSequence(i2, m30340L).toString());
            i2 = str.length() + m30340L;
            if (z2 && arrayList.size() == i - 1) {
                break;
            }
            m30340L = m30340L(charSequence, str, i2, z);
        } while (m30340L != -1);
        arrayList.add(charSequence.subSequence(i2, charSequence.length()).toString());
        return arrayList;
    }

    /* renamed from: i0 */
    public static /* synthetic */ List m30363i0(CharSequence charSequence, char[] cArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return m30360f0(charSequence, cArr, z, i);
    }

    /* renamed from: j0 */
    public static /* synthetic */ List m30364j0(CharSequence charSequence, String[] strArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return m30361g0(charSequence, strArr, z, i);
    }

    /* renamed from: k0 */
    public static final AbstractC7065c<String> m30365k0(CharSequence charSequence, String[] strArr, boolean z, int i) {
        AbstractC7065c<String> m30249f;
        C7234l.m30617e(charSequence, "$this$splitToSequence");
        C7234l.m30617e(strArr, "delimiters");
        m30249f = C7071i.m30249f(m30356b0(charSequence, strArr, 0, z, i, 2, null), new C7099c(charSequence));
        return m30249f;
    }

    /* renamed from: l0 */
    public static /* synthetic */ AbstractC7065c m30366l0(CharSequence charSequence, String[] strArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return m30365k0(charSequence, strArr, z, i);
    }

    /* renamed from: m0 */
    public static final boolean m30367m0(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        boolean m30328z;
        C7234l.m30617e(charSequence, "$this$startsWith");
        C7234l.m30617e(charSequence2, "prefix");
        if (z || !(charSequence instanceof String) || !(charSequence2 instanceof String)) {
            return m30357c0(charSequence, 0, charSequence2, 0, charSequence2.length(), z);
        }
        m30328z = C7095p.m30328z((String) charSequence, (String) charSequence2, false, 2, null);
        return m30328z;
    }

    /* renamed from: n0 */
    public static /* synthetic */ boolean m30368n0(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m30367m0(charSequence, charSequence2, z);
    }

    /* renamed from: o0 */
    public static final String m30369o0(CharSequence charSequence, C7256c c7256c) {
        C7234l.m30617e(charSequence, "$this$substring");
        C7234l.m30617e(c7256c, "range");
        return charSequence.subSequence(c7256c.mo25058h().intValue(), c7256c.mo25057g().intValue() + 1).toString();
    }

    /* renamed from: p0 */
    public static final String m30370p0(String str, char c, String str2) {
        int m30348T;
        C7234l.m30617e(str, "$this$substringAfterLast");
        C7234l.m30617e(str2, "missingDelimiterValue");
        m30348T = m30348T(str, c, 0, false, 6, null);
        if (m30348T == -1) {
            return str2;
        }
        String substring = str.substring(m30348T + 1, str.length());
        C7234l.m30616d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: q0 */
    public static /* synthetic */ String m30371q0(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return m30370p0(str, c, str2);
    }

    /* renamed from: r0 */
    public static CharSequence m30372r0(CharSequence charSequence) {
        C7234l.m30617e(charSequence, "$this$trim");
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean m30258c = C7077b.m30258c(charSequence.charAt(!z ? i : length));
            if (!z) {
                if (!m30258c) {
                    z = true;
                } else {
                    i++;
                }
            } else if (!m30258c) {
                break;
            } else {
                length--;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }
}
