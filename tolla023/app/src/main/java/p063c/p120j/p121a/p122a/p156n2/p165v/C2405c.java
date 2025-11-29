package p063c.p120j.p121a.p122a.p156n2.p165v;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2484j;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.n2.v.c */
/* loaded from: classes.dex */
final class C2405c {

    /* renamed from: a */
    private static final Pattern f10170a = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* renamed from: b */
    private final C2461b0 f10171b = new C2461b0();

    /* renamed from: c */
    private final StringBuilder f10172c = new StringBuilder();

    /* renamed from: a */
    private void m18881a(C2408f c2408f, String str) {
        if ("".equals(str)) {
            return;
        }
        int indexOf = str.indexOf(91);
        if (indexOf != -1) {
            Matcher matcher = f10170a.matcher(str.substring(indexOf));
            if (matcher.matches()) {
                c2408f.m18844x((String) C2469f.m18567e(matcher.group(1)));
            }
            str = str.substring(0, indexOf);
        }
        String[] m18435N0 = C2500p0.m18435N0(str, "\\.");
        String str2 = m18435N0[0];
        int indexOf2 = str2.indexOf(35);
        if (indexOf2 != -1) {
            c2408f.m18845w(str2.substring(0, indexOf2));
            c2408f.m18846v(str2.substring(indexOf2 + 1));
        } else {
            c2408f.m18845w(str2);
        }
        if (m18435N0.length <= 1) {
            return;
        }
        c2408f.m18847u((String[]) C2500p0.m18457C0(m18435N0, 1, m18435N0.length));
    }

    /* renamed from: b */
    private static boolean m18880b(C2461b0 c2461b0) {
        int m18610e = c2461b0.m18610e();
        int m18609f = c2461b0.m18609f();
        byte[] m18611d = c2461b0.m18611d();
        if (m18610e + 2 <= m18609f) {
            int i = m18610e + 1;
            if (m18611d[m18610e] != 47) {
                return false;
            }
            int i2 = i + 1;
            if (m18611d[i] != 42) {
                return false;
            }
            while (true) {
                int i3 = i2 + 1;
                if (i3 >= m18609f) {
                    c2461b0.m18615Q(m18609f - c2461b0.m18610e());
                    return true;
                } else if (((char) m18611d[i2]) == '*' && ((char) m18611d[i3]) == '/') {
                    i2 = i3 + 1;
                    m18609f = i2;
                } else {
                    i2 = i3;
                }
            }
        } else {
            return false;
        }
    }

    /* renamed from: c */
    private static boolean m18879c(C2461b0 c2461b0) {
        char m18872j = m18872j(c2461b0, c2461b0.m18610e());
        if (m18872j == '\t' || m18872j == '\n' || m18872j == '\f' || m18872j == '\r' || m18872j == ' ') {
            c2461b0.m18615Q(1);
            return true;
        }
        return false;
    }

    /* renamed from: e */
    private static String m18877e(C2461b0 c2461b0, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int m18610e = c2461b0.m18610e();
        int m18609f = c2461b0.m18609f();
        while (m18610e < m18609f && !z) {
            char c = (char) c2461b0.m18611d()[m18610e];
            if ((c < 'A' || c > 'Z') && ((c < 'a' || c > 'z') && !((c >= '0' && c <= '9') || c == '#' || c == '-' || c == '.' || c == '_'))) {
                z = true;
            } else {
                m18610e++;
                sb.append(c);
            }
        }
        c2461b0.m18615Q(m18610e - c2461b0.m18610e());
        return sb.toString();
    }

    /* renamed from: f */
    static String m18876f(C2461b0 c2461b0, StringBuilder sb) {
        m18869m(c2461b0);
        if (c2461b0.m18614a() == 0) {
            return null;
        }
        String m18877e = m18877e(c2461b0, sb);
        if (!"".equals(m18877e)) {
            return m18877e;
        }
        StringBuilder sb2 = new StringBuilder(1);
        sb2.append((char) c2461b0.m18628D());
        return sb2.toString();
    }

    /* renamed from: g */
    private static String m18875g(C2461b0 c2461b0, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z = false;
        while (!z) {
            int m18610e = c2461b0.m18610e();
            String m18876f = m18876f(c2461b0, sb);
            if (m18876f == null) {
                return null;
            }
            if ("}".equals(m18876f) || ";".equals(m18876f)) {
                c2461b0.m18616P(m18610e);
                z = true;
            } else {
                sb2.append(m18876f);
            }
        }
        return sb2.toString();
    }

    /* renamed from: h */
    private static String m18874h(C2461b0 c2461b0, StringBuilder sb) {
        m18869m(c2461b0);
        if (c2461b0.m18614a() >= 5 && "::cue".equals(c2461b0.m18631A(5))) {
            int m18610e = c2461b0.m18610e();
            String m18876f = m18876f(c2461b0, sb);
            if (m18876f == null) {
                return null;
            }
            if ("{".equals(m18876f)) {
                c2461b0.m18616P(m18610e);
                return "";
            }
            String m18871k = "(".equals(m18876f) ? m18871k(c2461b0) : null;
            if (")".equals(m18876f(c2461b0, sb))) {
                return m18871k;
            }
            return null;
        }
        return null;
    }

    /* renamed from: i */
    private static void m18873i(C2461b0 c2461b0, C2408f c2408f, StringBuilder sb) {
        m18869m(c2461b0);
        String m18877e = m18877e(c2461b0, sb);
        if (!"".equals(m18877e) && ":".equals(m18876f(c2461b0, sb))) {
            m18869m(c2461b0);
            String m18875g = m18875g(c2461b0, sb);
            if (m18875g == null || "".equals(m18875g)) {
                return;
            }
            int m18610e = c2461b0.m18610e();
            String m18876f = m18876f(c2461b0, sb);
            if (!";".equals(m18876f)) {
                if (!"}".equals(m18876f)) {
                    return;
                }
                c2461b0.m18616P(m18610e);
            }
            if ("color".equals(m18877e)) {
                c2408f.m18851q(C2484j.m18520b(m18875g));
            } else if ("background-color".equals(m18877e)) {
                c2408f.m18854n(C2484j.m18520b(m18875g));
            } else {
                boolean z = true;
                if ("ruby-position".equals(m18877e)) {
                    if ("over".equals(m18875g)) {
                        c2408f.m18848t(1);
                    } else if (!"under".equals(m18875g)) {
                    } else {
                        c2408f.m18848t(2);
                    }
                } else if ("text-combine-upright".equals(m18877e)) {
                    if (!"all".equals(m18875g) && !m18875g.startsWith("digits")) {
                        z = false;
                    }
                    c2408f.m18852p(z);
                } else if ("text-decoration".equals(m18877e)) {
                    if (!"underline".equals(m18875g)) {
                        return;
                    }
                    c2408f.m18843y(true);
                } else if ("font-family".equals(m18877e)) {
                    c2408f.m18850r(m18875g);
                } else if ("font-weight".equals(m18877e)) {
                    if (!"bold".equals(m18875g)) {
                        return;
                    }
                    c2408f.m18853o(true);
                } else if (!"font-style".equals(m18877e) || !"italic".equals(m18875g)) {
                } else {
                    c2408f.m18849s(true);
                }
            }
        }
    }

    /* renamed from: j */
    private static char m18872j(C2461b0 c2461b0, int i) {
        return (char) c2461b0.m18611d()[i];
    }

    /* renamed from: k */
    private static String m18871k(C2461b0 c2461b0) {
        int m18610e = c2461b0.m18610e();
        int m18609f = c2461b0.m18609f();
        boolean z = false;
        while (m18610e < m18609f && !z) {
            int i = m18610e + 1;
            z = ((char) c2461b0.m18611d()[m18610e]) == ')';
            m18610e = i;
        }
        return c2461b0.m18631A((m18610e - 1) - c2461b0.m18610e()).trim();
    }

    /* renamed from: l */
    static void m18870l(C2461b0 c2461b0) {
        do {
        } while (!TextUtils.isEmpty(c2461b0.m18599p()));
    }

    /* renamed from: m */
    static void m18869m(C2461b0 c2461b0) {
        while (true) {
            for (boolean z = true; c2461b0.m18614a() > 0 && z; z = false) {
                if (!m18879c(c2461b0) && !m18880b(c2461b0)) {
                }
            }
            return;
        }
    }

    /* renamed from: d */
    public List<C2408f> m18878d(C2461b0 c2461b0) {
        this.f10172c.setLength(0);
        int m18610e = c2461b0.m18610e();
        m18870l(c2461b0);
        this.f10171b.m18618N(c2461b0.m18611d(), c2461b0.m18610e());
        this.f10171b.m18616P(m18610e);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String m18874h = m18874h(this.f10171b, this.f10172c);
            if (m18874h == null || !"{".equals(m18876f(this.f10171b, this.f10172c))) {
                return arrayList;
            }
            C2408f c2408f = new C2408f();
            m18881a(c2408f, m18874h);
            String str = null;
            boolean z = false;
            while (!z) {
                int m18610e2 = this.f10171b.m18610e();
                String m18876f = m18876f(this.f10171b, this.f10172c);
                boolean z2 = m18876f == null || "}".equals(m18876f);
                if (!z2) {
                    this.f10171b.m18616P(m18610e2);
                    m18873i(this.f10171b, c2408f, this.f10172c);
                }
                str = m18876f;
                z = z2;
            }
            if ("}".equals(str)) {
                arrayList.add(c2408f);
            }
        }
    }
}
