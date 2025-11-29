package p421f.p424c0;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import p421f.p425s.AbstractC7184y;
import p421f.p435x.p437c.C7261l;
import p421f.p435x.p437c.C7270t;
import p421f.p441z.C7283c;
import p421f.p441z.C7287f;

/* renamed from: f.c0.p */
/* loaded from: classes2.dex */
public class C7122p extends C7121o {
    /* renamed from: k */
    public static final boolean m2147k(String str, String str2, boolean z) {
        C7261l.m1863e(str, "$this$endsWith");
        C7261l.m1863e(str2, "suffix");
        return !z ? str.endsWith(str2) : m2142p(str, str.length() - str2.length(), str2, 0, str2.length(), true);
    }

    /* renamed from: l */
    public static /* synthetic */ boolean m2146l(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m2147k(str, str2, z);
    }

    /* renamed from: m */
    public static boolean m2145m(String str, String str2, boolean z) {
        return str == null ? str2 == null : !z ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    /* renamed from: n */
    public static Comparator<String> m2144n(C7270t c7270t) {
        C7261l.m1863e(c7270t, "$this$CASE_INSENSITIVE_ORDER");
        Comparator<String> comparator = String.CASE_INSENSITIVE_ORDER;
        C7261l.m1864d(comparator, "java.lang.String.CASE_INSENSITIVE_ORDER");
        return comparator;
    }

    /* renamed from: o */
    public static final boolean m2143o(CharSequence charSequence) {
        boolean z;
        C7261l.m1863e(charSequence, "$this$isBlank");
        if (charSequence.length() != 0) {
            C7283c m2123I = C7123q.m2123I(charSequence);
            if (!(m2123I instanceof Collection) || !((Collection) m2123I).isEmpty()) {
                Iterator<Integer> it = m2123I.iterator();
                while (it.hasNext()) {
                    if (!C7104b.m2200c(charSequence.charAt(((AbstractC7184y) it).mo1815b()))) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            if (!z) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: p */
    public static final boolean m2142p(String str, int i, String str2, int i2, int i3, boolean z) {
        C7261l.m1863e(str, "$this$regionMatches");
        C7261l.m1863e(str2, "other");
        return !z ? str.regionMatches(i, str2, i2, i3) : str.regionMatches(z, i, str2, i2, i3);
    }

    /* renamed from: q */
    public static /* synthetic */ boolean m2141q(String str, int i, String str2, int i2, int i3, boolean z, int i4, Object obj) {
        return m2142p(str, i, str2, i2, i3, (i4 & 16) != 0 ? false : z);
    }

    /* renamed from: r */
    public static String m2140r(CharSequence charSequence, int i) {
        C7261l.m1863e(charSequence, "$this$repeat");
        int i2 = 1;
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i + '.').toString());
        } else if (i == 0) {
            return "";
        } else {
            if (i == 1) {
                return charSequence.toString();
            }
            int length = charSequence.length();
            if (length == 0) {
                return "";
            }
            if (length == 1) {
                char charAt = charSequence.charAt(0);
                char[] cArr = new char[i];
                for (int i3 = 0; i3 < i; i3++) {
                    cArr[i3] = charAt;
                }
                return new String(cArr);
            }
            StringBuilder sb = new StringBuilder(charSequence.length() * i);
            if (1 <= i) {
                while (true) {
                    sb.append(charSequence);
                    if (i2 == i) {
                        break;
                    }
                    i2++;
                }
            }
            String sb2 = sb.toString();
            C7261l.m1864d(sb2, "sb.toString()");
            return sb2;
        }
    }

    /* renamed from: s */
    public static final String m2139s(String str, char c, char c2, boolean z) {
        String sb;
        String str2;
        C7261l.m1863e(str, "$this$replace");
        if (!z) {
            sb = str.replace(c, c2);
            str2 = "(this as java.lang.Strin…replace(oldChar, newChar)";
        } else {
            StringBuilder sb2 = new StringBuilder(str.length());
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (C7105c.m2199d(charAt, c, z)) {
                    charAt = c2;
                }
                sb2.append(charAt);
            }
            sb = sb2.toString();
            str2 = "StringBuilder(capacity).…builderAction).toString()";
        }
        C7261l.m1864d(sb, str2);
        return sb;
    }

    /* renamed from: t */
    public static final String m2138t(String str, String str2, String str3, boolean z) {
        int m1802b;
        C7261l.m1863e(str, "$this$replace");
        C7261l.m1863e(str2, "oldValue");
        C7261l.m1863e(str3, "newValue");
        int i = 0;
        int m2120L = C7123q.m2120L(str, str2, 0, z);
        if (m2120L < 0) {
            return str;
        }
        int length = str2.length();
        m1802b = C7287f.m1802b(length, 1);
        int length2 = (str.length() - length) + str3.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        do {
            sb.append((CharSequence) str, i, m2120L);
            sb.append(str3);
            i = m2120L + length;
            if (m2120L >= str.length()) {
                break;
            }
            m2120L = C7123q.m2120L(str, str2, m2120L + m1802b, z);
        } while (m2120L > 0);
        sb.append((CharSequence) str, i, str.length());
        String sb2 = sb.toString();
        C7261l.m1864d(sb2, "stringBuilder.append(this, i, length).toString()");
        return sb2;
    }

    /* renamed from: u */
    public static /* synthetic */ String m2137u(String str, char c, char c2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return m2139s(str, c, c2, z);
    }

    /* renamed from: v */
    public static /* synthetic */ String m2136v(String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return m2138t(str, str2, str3, z);
    }

    /* renamed from: w */
    public static boolean m2135w(String str, String str2, int i, boolean z) {
        C7261l.m1863e(str, "$this$startsWith");
        C7261l.m1863e(str2, "prefix");
        return !z ? str.startsWith(str2, i) : m2142p(str, i, str2, 0, str2.length(), z);
    }

    /* renamed from: x */
    public static boolean m2134x(String str, String str2, boolean z) {
        C7261l.m1863e(str, "$this$startsWith");
        C7261l.m1863e(str2, "prefix");
        return !z ? str.startsWith(str2) : m2142p(str, 0, str2, 0, str2.length(), z);
    }

    /* renamed from: y */
    public static /* synthetic */ boolean m2133y(String str, String str2, int i, boolean z, int i2, Object obj) {
        boolean m2135w;
        if ((i2 & 4) != 0) {
            z = false;
        }
        m2135w = m2135w(str, str2, i, z);
        return m2135w;
    }

    /* renamed from: z */
    public static /* synthetic */ boolean m2132z(String str, String str2, boolean z, int i, Object obj) {
        boolean m2134x;
        if ((i & 2) != 0) {
            z = false;
        }
        m2134x = m2134x(str, str2, z);
        return m2134x;
    }
}
