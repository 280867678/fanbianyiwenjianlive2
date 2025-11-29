package p423f.p426c0;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import p423f.p427s.AbstractC7157y;
import p423f.p437x.p439c.C7234l;
import p423f.p437x.p439c.C7243t;
import p423f.p443z.C7256c;
import p423f.p443z.C7260f;

/* renamed from: f.c0.p */
/* loaded from: classes2.dex */
public class C7095p extends C7094o {
    /* renamed from: k */
    public static final boolean m30313k(String str, String str2, boolean z) {
        C7234l.m30617e(str, "$this$endsWith");
        C7234l.m30617e(str2, "suffix");
        return !z ? str.endsWith(str2) : m30318p(str, str.length() - str2.length(), str2, 0, str2.length(), true);
    }

    /* renamed from: l */
    public static /* synthetic */ boolean m30314l(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m30313k(str, str2, z);
    }

    /* renamed from: m */
    public static boolean m30315m(String str, String str2, boolean z) {
        return str == null ? str2 == null : !z ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    /* renamed from: n */
    public static Comparator<String> m30316n(C7243t c7243t) {
        C7234l.m30617e(c7243t, "$this$CASE_INSENSITIVE_ORDER");
        Comparator<String> comparator = String.CASE_INSENSITIVE_ORDER;
        C7234l.m30616d(comparator, "java.lang.String.CASE_INSENSITIVE_ORDER");
        return comparator;
    }

    /* renamed from: o */
    public static final boolean m30317o(CharSequence charSequence) {
        boolean z;
        C7234l.m30617e(charSequence, "$this$isBlank");
        if (charSequence.length() != 0) {
            C7256c m30337I = C7096q.m30337I(charSequence);
            if (!(m30337I instanceof Collection) || !((Collection) m30337I).isEmpty()) {
                Iterator<Integer> it = m30337I.iterator();
                while (it.hasNext()) {
                    if (!C7077b.m30258c(charSequence.charAt(((AbstractC7157y) it).mo24980b()))) {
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
    public static final boolean m30318p(String str, int i, String str2, int i2, int i3, boolean z) {
        C7234l.m30617e(str, "$this$regionMatches");
        C7234l.m30617e(str2, "other");
        return !z ? str.regionMatches(i, str2, i2, i3) : str.regionMatches(z, i, str2, i2, i3);
    }

    /* renamed from: q */
    public static /* synthetic */ boolean m30319q(String str, int i, String str2, int i2, int i3, boolean z, int i4, Object obj) {
        return m30318p(str, i, str2, i2, i3, (i4 & 16) != 0 ? false : z);
    }

    /* renamed from: r */
    public static String m30320r(CharSequence charSequence, int i) {
        C7234l.m30617e(charSequence, "$this$repeat");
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
            C7234l.m30616d(sb2, "sb.toString()");
            return sb2;
        }
    }

    /* renamed from: s */
    public static final String m30321s(String str, char c, char c2, boolean z) {
        String sb;
        String str2;
        C7234l.m30617e(str, "$this$replace");
        if (!z) {
            sb = str.replace(c, c2);
            str2 = "(this as java.lang.Strin…replace(oldChar, newChar)";
        } else {
            StringBuilder sb2 = new StringBuilder(str.length());
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (C7078c.m30259d(charAt, c, z)) {
                    charAt = c2;
                }
                sb2.append(charAt);
            }
            sb = sb2.toString();
            str2 = "StringBuilder(capacity).…builderAction).toString()";
        }
        C7234l.m30616d(sb, str2);
        return sb;
    }

    /* renamed from: t */
    public static final String m30322t(String str, String str2, String str3, boolean z) {
        int m30688b;
        C7234l.m30617e(str, "$this$replace");
        C7234l.m30617e(str2, "oldValue");
        C7234l.m30617e(str3, "newValue");
        int i = 0;
        int m30340L = C7096q.m30340L(str, str2, 0, z);
        if (m30340L < 0) {
            return str;
        }
        int length = str2.length();
        m30688b = C7260f.m30688b(length, 1);
        int length2 = (str.length() - length) + str3.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        do {
            sb.append((CharSequence) str, i, m30340L);
            sb.append(str3);
            i = m30340L + length;
            if (m30340L >= str.length()) {
                break;
            }
            m30340L = C7096q.m30340L(str, str2, m30340L + m30688b, z);
        } while (m30340L > 0);
        sb.append((CharSequence) str, i, str.length());
        String sb2 = sb.toString();
        C7234l.m30616d(sb2, "stringBuilder.append(this, i, length).toString()");
        return sb2;
    }

    /* renamed from: u */
    public static /* synthetic */ String m30323u(String str, char c, char c2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return m30321s(str, c, c2, z);
    }

    /* renamed from: v */
    public static /* synthetic */ String m30324v(String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return m30322t(str, str2, str3, z);
    }

    /* renamed from: w */
    public static boolean m30325w(String str, String str2, int i, boolean z) {
        C7234l.m30617e(str, "$this$startsWith");
        C7234l.m30617e(str2, "prefix");
        return !z ? str.startsWith(str2, i) : m30318p(str, i, str2, 0, str2.length(), z);
    }

    /* renamed from: x */
    public static boolean m30326x(String str, String str2, boolean z) {
        C7234l.m30617e(str, "$this$startsWith");
        C7234l.m30617e(str2, "prefix");
        return !z ? str.startsWith(str2) : m30318p(str, 0, str2, 0, str2.length(), z);
    }

    /* renamed from: y */
    public static /* synthetic */ boolean m30327y(String str, String str2, int i, boolean z, int i2, Object obj) {
        boolean m30325w;
        if ((i2 & 4) != 0) {
            z = false;
        }
        m30325w = m30325w(str, str2, i, z);
        return m30325w;
    }

    /* renamed from: z */
    public static /* synthetic */ boolean m30328z(String str, String str2, boolean z, int i, Object obj) {
        boolean m30326x;
        if ((i & 2) != 0) {
            z = false;
        }
        m30326x = m30326x(str, str2, z);
        return m30326x;
    }
}
