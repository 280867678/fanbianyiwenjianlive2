package p446h;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p421f.p424c0.C7122p;
import p421f.p425s.C7165h;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p421f.p441z.C7280a;
import p421f.p441z.C7283c;
import p421f.p441z.C7287f;

/* renamed from: h.y */
/* loaded from: classes2.dex */
public final class C7560y {

    /* renamed from: d */
    private final String f30203d;

    /* renamed from: e */
    private final String f30204e;

    /* renamed from: f */
    private final String f30205f;

    /* renamed from: g */
    private final String[] f30206g;

    /* renamed from: c */
    public static final C7561a f30202c = new C7561a(null);

    /* renamed from: a */
    private static final Pattern f30200a = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* renamed from: b */
    private static final Pattern f30201b = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* renamed from: h.y$a */
    /* loaded from: classes2.dex */
    public static final class C7561a {
        private C7561a() {
        }

        public /* synthetic */ C7561a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final C7560y m703a(String str) {
            boolean m2132z;
            boolean m2146l;
            C7261l.m1863e(str, "$this$toMediaType");
            Matcher matcher = C7560y.f30200a.matcher(str);
            if (!matcher.lookingAt()) {
                throw new IllegalArgumentException(("No subtype found for: \"" + str + '\"').toString());
            }
            String group = matcher.group(1);
            C7261l.m1864d(group, "typeSubtype.group(1)");
            Locale locale = Locale.US;
            C7261l.m1864d(locale, "Locale.US");
            Objects.requireNonNull(group, "null cannot be cast to non-null type java.lang.String");
            String lowerCase = group.toLowerCase(locale);
            C7261l.m1864d(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            String group2 = matcher.group(2);
            C7261l.m1864d(group2, "typeSubtype.group(2)");
            C7261l.m1864d(locale, "Locale.US");
            Objects.requireNonNull(group2, "null cannot be cast to non-null type java.lang.String");
            String lowerCase2 = group2.toLowerCase(locale);
            C7261l.m1864d(lowerCase2, "(this as java.lang.String).toLowerCase(locale)");
            ArrayList arrayList = new ArrayList();
            Matcher matcher2 = C7560y.f30201b.matcher(str);
            for (int end = matcher.end(); end < str.length(); end = matcher2.end()) {
                matcher2.region(end, str.length());
                if (!matcher2.lookingAt()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Parameter is not formatted correctly: \"");
                    String substring = str.substring(end);
                    C7261l.m1864d(substring, "(this as java.lang.String).substring(startIndex)");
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
                        m2132z = C7122p.m2132z(group4, "'", false, 2, null);
                        if (m2132z) {
                            m2146l = C7122p.m2146l(group4, "'", false, 2, null);
                            if (m2146l && group4.length() > 2) {
                                group4 = group4.substring(1, group4.length() - 1);
                                C7261l.m1864d(group4, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                            }
                        }
                    }
                    arrayList.add(group3);
                    arrayList.add(group4);
                }
            }
            Object[] array = arrayList.toArray(new String[0]);
            Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
            return new C7560y(str, lowerCase, lowerCase2, (String[]) array, null);
        }

        /* renamed from: b */
        public final C7560y m702b(String str) {
            C7261l.m1863e(str, "$this$toMediaTypeOrNull");
            try {
                return m703a(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
    }

    private C7560y(String str, String str2, String str3, String[] strArr) {
        this.f30203d = str;
        this.f30204e = str2;
        this.f30205f = str3;
        this.f30206g = strArr;
    }

    public /* synthetic */ C7560y(String str, String str2, String str3, String[] strArr, C7256g c7256g) {
        this(str, str2, str3, strArr);
    }

    /* renamed from: d */
    public static /* synthetic */ Charset m708d(C7560y c7560y, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = null;
        }
        return c7560y.m709c(charset);
    }

    /* renamed from: e */
    public static final C7560y m707e(String str) {
        return f30202c.m703a(str);
    }

    /* renamed from: g */
    public static final C7560y m705g(String str) {
        return f30202c.m702b(str);
    }

    /* renamed from: c */
    public final Charset m709c(Charset charset) {
        String m706f = m706f("charset");
        if (m706f != null) {
            try {
                return Charset.forName(m706f);
            } catch (IllegalArgumentException unused) {
                return charset;
            }
        }
        return charset;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C7560y) && C7261l.m1867a(((C7560y) obj).f30203d, this.f30203d);
    }

    /* JADX WARN: Incorrect condition in loop: B:8:0x002c */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m706f(String str) {
        C7283c m2023k;
        C7280a m1797g;
        boolean m2145m;
        C7261l.m1863e(str, "name");
        m2023k = C7165h.m2023k(this.f30206g);
        m1797g = C7287f.m1797g(m2023k, 2);
        int m1820b = m1797g.m1820b();
        int m1819c = m1797g.m1819c();
        int m1818d = m1797g.m1818d();
        if (m1818d >= 0) {
            if (m1820b > m1819c) {
                return null;
            }
        } else if (m1820b < m1819c) {
            return null;
        }
        while (!m2145m) {
            if (m1820b == m1819c) {
                return null;
            }
            m1820b += m1818d;
        }
        return this.f30206g[m1820b + 1];
    }

    /* renamed from: h */
    public final String m704h() {
        return this.f30204e;
    }

    public int hashCode() {
        return this.f30203d.hashCode();
    }

    public String toString() {
        return this.f30203d;
    }
}
