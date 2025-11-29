package p426f.p429c0;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import p426f.p430s.AbstractC7526y;
import p426f.p440x.p442c.C7603l;
import p426f.p440x.p442c.C7613u;
import p426f.p446z.C7626c;
import p426f.p446z.C7630f;

/* renamed from: f.c0.p */
/* loaded from: classes2.dex */
public class C7464p extends C7463o {
    /* renamed from: A */
    public static /* synthetic */ boolean m2274A(String str, String str2, boolean z, int i, Object obj) {
        boolean m2259y;
        if ((i & 2) != 0) {
            z = false;
        }
        m2259y = m2259y(str, str2, z);
        return m2259y;
    }

    /* renamed from: k */
    public static final boolean m2273k(String str, String str2, boolean z) {
        C7603l.m1980e(str, "$this$endsWith");
        C7603l.m1980e(str2, "suffix");
        return !z ? str.endsWith(str2) : m2267q(str, str.length() - str2.length(), str2, 0, str2.length(), true);
    }

    /* renamed from: l */
    public static /* synthetic */ boolean m2272l(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m2273k(str, str2, z);
    }

    /* renamed from: m */
    public static boolean m2271m(String str, String str2, boolean z) {
        return str == null ? str2 == null : !z ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    /* renamed from: n */
    public static /* synthetic */ boolean m2270n(String str, String str2, boolean z, int i, Object obj) {
        boolean m2271m;
        if ((i & 2) != 0) {
            z = false;
        }
        m2271m = m2271m(str, str2, z);
        return m2271m;
    }

    /* renamed from: o */
    public static Comparator<String> m2269o(C7613u c7613u) {
        C7603l.m1980e(c7613u, "$this$CASE_INSENSITIVE_ORDER");
        Comparator<String> comparator = String.CASE_INSENSITIVE_ORDER;
        C7603l.m1981d(comparator, "java.lang.String.CASE_INSENSITIVE_ORDER");
        return comparator;
    }

    /* renamed from: p */
    public static final boolean m2268p(CharSequence charSequence) {
        boolean z;
        C7603l.m1980e(charSequence, "$this$isBlank");
        if (charSequence.length() != 0) {
            C7626c m2249J = C7465q.m2249J(charSequence);
            if (!(m2249J instanceof Collection) || !((Collection) m2249J).isEmpty()) {
                Iterator<Integer> it = m2249J.iterator();
                while (it.hasNext()) {
                    if (!C7446b.m2329c(charSequence.charAt(((AbstractC7526y) it).mo1932b()))) {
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

    /* renamed from: q */
    public static final boolean m2267q(String str, int i, String str2, int i2, int i3, boolean z) {
        C7603l.m1980e(str, "$this$regionMatches");
        C7603l.m1980e(str2, "other");
        return !z ? str.regionMatches(i, str2, i2, i3) : str.regionMatches(z, i, str2, i2, i3);
    }

    /* renamed from: r */
    public static /* synthetic */ boolean m2266r(String str, int i, String str2, int i2, int i3, boolean z, int i4, Object obj) {
        return m2267q(str, i, str2, i2, i3, (i4 & 16) != 0 ? false : z);
    }

    /* renamed from: s */
    public static String m2265s(CharSequence charSequence, int i) {
        C7603l.m1980e(charSequence, "$this$repeat");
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
            C7603l.m1981d(sb2, "sb.toString()");
            return sb2;
        }
    }

    /* renamed from: t */
    public static final String m2264t(String str, char c, char c2, boolean z) {
        String sb;
        String str2;
        C7603l.m1980e(str, "$this$replace");
        if (!z) {
            sb = str.replace(c, c2);
            str2 = "(this as java.lang.Strin…replace(oldChar, newChar)";
        } else {
            StringBuilder sb2 = new StringBuilder(str.length());
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (C7447c.m2328d(charAt, c, z)) {
                    charAt = c2;
                }
                sb2.append(charAt);
            }
            sb = sb2.toString();
            str2 = "StringBuilder(capacity).…builderAction).toString()";
        }
        C7603l.m1981d(sb, str2);
        return sb;
    }

    /* renamed from: u */
    public static final String m2263u(String str, String str2, String str3, boolean z) {
        int m1919b;
        C7603l.m1980e(str, "$this$replace");
        C7603l.m1980e(str2, "oldValue");
        C7603l.m1980e(str3, "newValue");
        int i = 0;
        int m2246M = C7465q.m2246M(str, str2, 0, z);
        if (m2246M < 0) {
            return str;
        }
        int length = str2.length();
        m1919b = C7630f.m1919b(length, 1);
        int length2 = (str.length() - length) + str3.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        do {
            sb.append((CharSequence) str, i, m2246M);
            sb.append(str3);
            i = m2246M + length;
            if (m2246M >= str.length()) {
                break;
            }
            m2246M = C7465q.m2246M(str, str2, m2246M + m1919b, z);
        } while (m2246M > 0);
        sb.append((CharSequence) str, i, str.length());
        String sb2 = sb.toString();
        C7603l.m1981d(sb2, "stringBuilder.append(this, i, length).toString()");
        return sb2;
    }

    /* renamed from: v */
    public static /* synthetic */ String m2262v(String str, char c, char c2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return m2264t(str, c, c2, z);
    }

    /* renamed from: w */
    public static /* synthetic */ String m2261w(String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return m2263u(str, str2, str3, z);
    }

    /* renamed from: x */
    public static boolean m2260x(String str, String str2, int i, boolean z) {
        C7603l.m1980e(str, "$this$startsWith");
        C7603l.m1980e(str2, "prefix");
        return !z ? str.startsWith(str2, i) : m2267q(str, i, str2, 0, str2.length(), z);
    }

    /* renamed from: y */
    public static boolean m2259y(String str, String str2, boolean z) {
        C7603l.m1980e(str, "$this$startsWith");
        C7603l.m1980e(str2, "prefix");
        return !z ? str.startsWith(str2) : m2267q(str, 0, str2, 0, str2.length(), z);
    }

    /* renamed from: z */
    public static /* synthetic */ boolean m2258z(String str, String str2, int i, boolean z, int i2, Object obj) {
        boolean m2260x;
        if ((i2 & 4) != 0) {
            z = false;
        }
        m2260x = m2260x(str, str2, i, z);
        return m2260x;
    }
}
