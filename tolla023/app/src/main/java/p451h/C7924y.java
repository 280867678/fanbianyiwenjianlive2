package p451h;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p426f.p429c0.C7464p;
import p426f.p430s.C7507h;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p426f.p446z.C7623a;
import p426f.p446z.C7626c;
import p426f.p446z.C7630f;

/* renamed from: h.y */
/* loaded from: classes2.dex */
public final class C7924y {

    /* renamed from: d */
    private final String f31065d;

    /* renamed from: e */
    private final String f31066e;

    /* renamed from: f */
    private final String f31067f;

    /* renamed from: g */
    private final String[] f31068g;

    /* renamed from: c */
    public static final C7925a f31064c = new C7925a(null);

    /* renamed from: a */
    private static final Pattern f31062a = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* renamed from: b */
    private static final Pattern f31063b = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* renamed from: h.y$a */
    /* loaded from: classes2.dex */
    public static final class C7925a {
        private C7925a() {
        }

        public /* synthetic */ C7925a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final C7924y m751a(String str) {
            boolean m2274A;
            boolean m2272l;
            C7603l.m1980e(str, "$this$toMediaType");
            Matcher matcher = C7924y.f31062a.matcher(str);
            if (!matcher.lookingAt()) {
                throw new IllegalArgumentException(("No subtype found for: \"" + str + '\"').toString());
            }
            String group = matcher.group(1);
            C7603l.m1981d(group, "typeSubtype.group(1)");
            Locale locale = Locale.US;
            C7603l.m1981d(locale, "Locale.US");
            Objects.requireNonNull(group, "null cannot be cast to non-null type java.lang.String");
            String lowerCase = group.toLowerCase(locale);
            C7603l.m1981d(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            String group2 = matcher.group(2);
            C7603l.m1981d(group2, "typeSubtype.group(2)");
            C7603l.m1981d(locale, "Locale.US");
            Objects.requireNonNull(group2, "null cannot be cast to non-null type java.lang.String");
            String lowerCase2 = group2.toLowerCase(locale);
            C7603l.m1981d(lowerCase2, "(this as java.lang.String).toLowerCase(locale)");
            ArrayList arrayList = new ArrayList();
            Matcher matcher2 = C7924y.f31063b.matcher(str);
            for (int end = matcher.end(); end < str.length(); end = matcher2.end()) {
                matcher2.region(end, str.length());
                if (!matcher2.lookingAt()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Parameter is not formatted correctly: \"");
                    String substring = str.substring(end);
                    C7603l.m1981d(substring, "(this as java.lang.String).substring(startIndex)");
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
                        m2274A = C7464p.m2274A(group4, "'", false, 2, null);
                        if (m2274A) {
                            m2272l = C7464p.m2272l(group4, "'", false, 2, null);
                            if (m2272l && group4.length() > 2) {
                                group4 = group4.substring(1, group4.length() - 1);
                                C7603l.m1981d(group4, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                            }
                        }
                    }
                    arrayList.add(group3);
                    arrayList.add(group4);
                }
            }
            Object[] array = arrayList.toArray(new String[0]);
            Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
            return new C7924y(str, lowerCase, lowerCase2, (String[]) array, null);
        }

        /* renamed from: b */
        public final C7924y m750b(String str) {
            C7603l.m1980e(str, "$this$toMediaTypeOrNull");
            try {
                return m751a(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
    }

    private C7924y(String str, String str2, String str3, String[] strArr) {
        this.f31065d = str;
        this.f31066e = str2;
        this.f31067f = str3;
        this.f31068g = strArr;
    }

    public /* synthetic */ C7924y(String str, String str2, String str3, String[] strArr, C7598g c7598g) {
        this(str, str2, str3, strArr);
    }

    /* renamed from: d */
    public static /* synthetic */ Charset m756d(C7924y c7924y, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = null;
        }
        return c7924y.m757c(charset);
    }

    /* renamed from: e */
    public static final C7924y m755e(String str) {
        return f31064c.m751a(str);
    }

    /* renamed from: g */
    public static final C7924y m753g(String str) {
        return f31064c.m750b(str);
    }

    /* renamed from: c */
    public final Charset m757c(Charset charset) {
        String m754f = m754f("charset");
        if (m754f != null) {
            try {
                return Charset.forName(m754f);
            } catch (IllegalArgumentException unused) {
                return charset;
            }
        }
        return charset;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C7924y) && C7603l.m1984a(((C7924y) obj).f31065d, this.f31065d);
    }

    /* JADX WARN: Incorrect condition in loop: B:8:0x002c */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m754f(String str) {
        C7626c m2146l;
        C7623a m1914g;
        boolean m2271m;
        C7603l.m1980e(str, "name");
        m2146l = C7507h.m2146l(this.f31068g);
        m1914g = C7630f.m1914g(m2146l, 2);
        int m1937b = m1914g.m1937b();
        int m1936c = m1914g.m1936c();
        int m1935d = m1914g.m1935d();
        if (m1935d >= 0) {
            if (m1937b > m1936c) {
                return null;
            }
        } else if (m1937b < m1936c) {
            return null;
        }
        while (!m2271m) {
            if (m1937b == m1936c) {
                return null;
            }
            m1937b += m1935d;
        }
        return this.f31068g[m1937b + 1];
    }

    /* renamed from: h */
    public final String m752h() {
        return this.f31066e;
    }

    public int hashCode() {
        return this.f31065d.hashCode();
    }

    public String toString() {
        return this.f31065d;
    }
}
