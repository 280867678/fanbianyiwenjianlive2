package p448h;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p423f.p426c0.C7095p;
import p423f.p427s.C7138h;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p423f.p443z.C7253a;
import p423f.p443z.C7256c;
import p423f.p443z.C7260f;

/* renamed from: h.y */
/* loaded from: classes2.dex */
public final class C7533y {

    /* renamed from: d */
    private final String f27354d;

    /* renamed from: e */
    private final String f27355e;

    /* renamed from: f */
    private final String f27356f;

    /* renamed from: g */
    private final String[] f27357g;

    /* renamed from: c */
    public static final C7534a f27353c = new C7534a(null);

    /* renamed from: a */
    private static final Pattern f27351a = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* renamed from: b */
    private static final Pattern f27352b = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* renamed from: h.y$a */
    /* loaded from: classes2.dex */
    public static final class C7534a {
        private C7534a() {
        }

        public /* synthetic */ C7534a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final C7533y mo25938a(String str) {
            boolean m30328z;
            boolean m30314l;
            C7234l.m30617e(str, "$this$toMediaType");
            Matcher matcher = C7533y.f27351a.matcher(str);
            if (!matcher.lookingAt()) {
                throw new IllegalArgumentException(("No subtype found for: \"" + str + '\"').toString());
            }
            String group = matcher.group(1);
            C7234l.m30616d(group, "typeSubtype.group(1)");
            Locale locale = Locale.US;
            C7234l.m30616d(locale, "Locale.US");
            Objects.requireNonNull(group, "null cannot be cast to non-null type java.lang.String");
            String lowerCase = group.toLowerCase(locale);
            C7234l.m30616d(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            String group2 = matcher.group(2);
            C7234l.m30616d(group2, "typeSubtype.group(2)");
            C7234l.m30616d(locale, "Locale.US");
            Objects.requireNonNull(group2, "null cannot be cast to non-null type java.lang.String");
            String lowerCase2 = group2.toLowerCase(locale);
            C7234l.m30616d(lowerCase2, "(this as java.lang.String).toLowerCase(locale)");
            ArrayList arrayList = new ArrayList();
            Matcher matcher2 = C7533y.f27352b.matcher(str);
            for (int end = matcher.end(); end < str.length(); end = matcher2.end()) {
                matcher2.region(end, str.length());
                if (!matcher2.lookingAt()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Parameter is not formatted correctly: \"");
                    String substring = str.substring(end);
                    C7234l.m30616d(substring, "(this as java.lang.String).substring(startIndex)");
                    sb.append(substring);
                    sb.append("\" for: \"");
                    sb.append(str);
                    sb.append('\"');
                    throw new IllegalArgumentException(sb.toString().toString());
                }
                String group3 = matcher2.group(1);
                if (group3 != null) {
                    String group4 = matcher2.group(2);
                    if (group4 == null) {
                        group4 = matcher2.group(3);
                    } else {
                        m30328z = C7095p.m30328z(group4, "'", false, 2, null);
                        if (m30328z) {
                            m30314l = C7095p.m30314l(group4, "'", false, 2, null);
                            if (m30314l && group4.length() > 2) {
                                group4 = group4.substring(1, group4.length() - 1);
                                C7234l.m30616d(group4, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                            }
                        }
                    }
                    arrayList.add(group3);
                    arrayList.add(group4);
                }
            }
            Object[] array = arrayList.toArray(new String[0]);
            Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
            return new C7533y(str, lowerCase, lowerCase2, (String[]) array, null);
        }

        /* renamed from: b */
        public final C7533y mo25939b(String str) {
            C7234l.m30617e(str, "$this$toMediaTypeOrNull");
            try {
                return mo25938a(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
    }

    private C7533y(String str, String str2, String str3, String[] strArr) {
        this.f27354d = str;
        this.f27355e = str2;
        this.f27356f = str3;
        this.f27357g = strArr;
    }

    public /* synthetic */ C7533y(String str, String str2, String str3, String[] strArr, C7229g c7229g) {
        this(str, str2, str3, strArr);
    }

    /* renamed from: d */
    public static /* synthetic */ Charset m31964d(C7533y c7533y, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = null;
        }
        return c7533y.mo25932c(charset);
    }

    /* renamed from: e */
    public static final C7533y m31965e(String str) {
        return f27353c.mo25938a(str);
    }

    /* renamed from: g */
    public static final C7533y m31966g(String str) {
        return f27353c.mo25939b(str);
    }

    /* renamed from: c */
    public final Charset mo25932c(Charset charset) {
        String mo25934f = mo25934f("charset");
        if (mo25934f != null) {
            try {
                return Charset.forName(mo25934f);
            } catch (IllegalArgumentException unused) {
                return charset;
            }
        }
        return charset;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C7533y) && C7234l.m30613a(((C7533y) obj).f27354d, this.f27354d);
    }

    /* JADX WARN: Incorrect condition in loop: B:8:0x002c */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String mo25934f(String str) {
        C7256c m30443k;
        C7253a m30693g;
        boolean m30315m;
        C7234l.m30617e(str, "name");
        m30443k = C7138h.m30443k(this.f27357g);
        m30693g = C7260f.m30693g(m30443k, 2);
        int mo25046b = m30693g.mo25046b();
        int mo25047c = m30693g.mo25047c();
        int mo25048d = m30693g.mo25048d();
        if (mo25048d >= 0) {
            if (mo25046b > mo25047c) {
                return null;
            }
        } else if (mo25046b < mo25047c) {
            return null;
        }
        while (!m30315m) {
            if (mo25046b == mo25047c) {
                return null;
            }
            mo25046b += mo25048d;
        }
        return this.f27357g[mo25046b + 1];
    }

    /* renamed from: h */
    public final String mo25935h() {
        return this.f27355e;
    }

    public int hashCode() {
        return this.f27354d.hashCode();
    }

    public String toString() {
        return this.f27354d;
    }
}
