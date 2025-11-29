package p063c.p118i.p119a.p120a.p154n2.p163v;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2460j;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.n2.v.c */
/* loaded from: classes.dex */
final class C2381c {

    /* renamed from: a */
    private static final Pattern f10142a = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* renamed from: b */
    private final C2437b0 f10143b = new C2437b0();

    /* renamed from: c */
    private final StringBuilder f10144c = new StringBuilder();

    /* renamed from: a */
    private void m17874a(C2384f c2384f, String str) {
        if ("".equals(str)) {
            return;
        }
        int indexOf = str.indexOf(91);
        if (indexOf != -1) {
            Matcher matcher = f10142a.matcher(str.substring(indexOf));
            if (matcher.matches()) {
                c2384f.m17837x((String) C2445f.m17560e(matcher.group(1)));
            }
            str = str.substring(0, indexOf);
        }
        String[] m17428N0 = C2476p0.m17428N0(str, "\\.");
        String str2 = m17428N0[0];
        int indexOf2 = str2.indexOf(35);
        if (indexOf2 != -1) {
            c2384f.m17838w(str2.substring(0, indexOf2));
            c2384f.m17839v(str2.substring(indexOf2 + 1));
        } else {
            c2384f.m17838w(str2);
        }
        if (m17428N0.length <= 1) {
            return;
        }
        c2384f.m17840u((String[]) C2476p0.m17450C0(m17428N0, 1, m17428N0.length));
    }

    /* renamed from: b */
    private static boolean m17873b(C2437b0 c2437b0) {
        int m17603e = c2437b0.m17603e();
        int m17602f = c2437b0.m17602f();
        byte[] m17604d = c2437b0.m17604d();
        if (m17603e + 2 <= m17602f) {
            int i = m17603e + 1;
            if (m17604d[m17603e] != 47) {
                return false;
            }
            int i2 = i + 1;
            if (m17604d[i] != 42) {
                return false;
            }
            while (true) {
                int i3 = i2 + 1;
                if (i3 >= m17602f) {
                    c2437b0.m17608Q(m17602f - c2437b0.m17603e());
                    return true;
                } else if (((char) m17604d[i2]) == '*' && ((char) m17604d[i3]) == '/') {
                    i2 = i3 + 1;
                    m17602f = i2;
                } else {
                    i2 = i3;
                }
            }
        } else {
            return false;
        }
    }

    /* renamed from: c */
    private static boolean m17872c(C2437b0 c2437b0) {
        char m17865j = m17865j(c2437b0, c2437b0.m17603e());
        if (m17865j == '\t' || m17865j == '\n' || m17865j == '\f' || m17865j == '\r' || m17865j == ' ') {
            c2437b0.m17608Q(1);
            return true;
        }
        return false;
    }

    /* renamed from: e */
    private static String m17870e(C2437b0 c2437b0, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int m17603e = c2437b0.m17603e();
        int m17602f = c2437b0.m17602f();
        while (m17603e < m17602f && !z) {
            char c = (char) c2437b0.m17604d()[m17603e];
            if ((c < 'A' || c > 'Z') && ((c < 'a' || c > 'z') && !((c >= '0' && c <= '9') || c == '#' || c == '-' || c == '.' || c == '_'))) {
                z = true;
            } else {
                m17603e++;
                sb.append(c);
            }
        }
        c2437b0.m17608Q(m17603e - c2437b0.m17603e());
        return sb.toString();
    }

    /* renamed from: f */
    static String m17869f(C2437b0 c2437b0, StringBuilder sb) {
        m17862m(c2437b0);
        if (c2437b0.m17607a() == 0) {
            return null;
        }
        String m17870e = m17870e(c2437b0, sb);
        if (!"".equals(m17870e)) {
            return m17870e;
        }
        StringBuilder sb2 = new StringBuilder(1);
        sb2.append((char) c2437b0.m17621D());
        return sb2.toString();
    }

    /* renamed from: g */
    private static String m17868g(C2437b0 c2437b0, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z = false;
        while (!z) {
            int m17603e = c2437b0.m17603e();
            String m17869f = m17869f(c2437b0, sb);
            if (m17869f == null) {
                return null;
            }
            if ("}".equals(m17869f) || ";".equals(m17869f)) {
                c2437b0.m17609P(m17603e);
                z = true;
            } else {
                sb2.append(m17869f);
            }
        }
        return sb2.toString();
    }

    /* renamed from: h */
    private static String m17867h(C2437b0 c2437b0, StringBuilder sb) {
        m17862m(c2437b0);
        if (c2437b0.m17607a() >= 5 && "::cue".equals(c2437b0.m17624A(5))) {
            int m17603e = c2437b0.m17603e();
            String m17869f = m17869f(c2437b0, sb);
            if (m17869f == null) {
                return null;
            }
            if ("{".equals(m17869f)) {
                c2437b0.m17609P(m17603e);
                return "";
            }
            String m17864k = "(".equals(m17869f) ? m17864k(c2437b0) : null;
            if (")".equals(m17869f(c2437b0, sb))) {
                return m17864k;
            }
            return null;
        }
        return null;
    }

    /* renamed from: i */
    private static void m17866i(C2437b0 c2437b0, C2384f c2384f, StringBuilder sb) {
        m17862m(c2437b0);
        String m17870e = m17870e(c2437b0, sb);
        if (!"".equals(m17870e) && ":".equals(m17869f(c2437b0, sb))) {
            m17862m(c2437b0);
            String m17868g = m17868g(c2437b0, sb);
            if (m17868g == null || "".equals(m17868g)) {
                return;
            }
            int m17603e = c2437b0.m17603e();
            String m17869f = m17869f(c2437b0, sb);
            if (!";".equals(m17869f)) {
                if (!"}".equals(m17869f)) {
                    return;
                }
                c2437b0.m17609P(m17603e);
            }
            if ("color".equals(m17870e)) {
                c2384f.m17844q(C2460j.m17513b(m17868g));
            } else if ("background-color".equals(m17870e)) {
                c2384f.m17847n(C2460j.m17513b(m17868g));
            } else {
                boolean z = true;
                if ("ruby-position".equals(m17870e)) {
                    if ("over".equals(m17868g)) {
                        c2384f.m17841t(1);
                    } else if (!"under".equals(m17868g)) {
                    } else {
                        c2384f.m17841t(2);
                    }
                } else if ("text-combine-upright".equals(m17870e)) {
                    if (!"all".equals(m17868g) && !m17868g.startsWith("digits")) {
                        z = false;
                    }
                    c2384f.m17845p(z);
                } else if ("text-decoration".equals(m17870e)) {
                    if (!"underline".equals(m17868g)) {
                        return;
                    }
                    c2384f.m17836y(true);
                } else if ("font-family".equals(m17870e)) {
                    c2384f.m17843r(m17868g);
                } else if ("font-weight".equals(m17870e)) {
                    if (!"bold".equals(m17868g)) {
                        return;
                    }
                    c2384f.m17846o(true);
                } else if (!"font-style".equals(m17870e) || !"italic".equals(m17868g)) {
                } else {
                    c2384f.m17842s(true);
                }
            }
        }
    }

    /* renamed from: j */
    private static char m17865j(C2437b0 c2437b0, int i) {
        return (char) c2437b0.m17604d()[i];
    }

    /* renamed from: k */
    private static String m17864k(C2437b0 c2437b0) {
        int m17603e = c2437b0.m17603e();
        int m17602f = c2437b0.m17602f();
        boolean z = false;
        while (m17603e < m17602f && !z) {
            int i = m17603e + 1;
            z = ((char) c2437b0.m17604d()[m17603e]) == ')';
            m17603e = i;
        }
        return c2437b0.m17624A((m17603e - 1) - c2437b0.m17603e()).trim();
    }

    /* renamed from: l */
    static void m17863l(C2437b0 c2437b0) {
        do {
        } while (!TextUtils.isEmpty(c2437b0.m17592p()));
    }

    /* renamed from: m */
    static void m17862m(C2437b0 c2437b0) {
        while (true) {
            for (boolean z = true; c2437b0.m17607a() > 0 && z; z = false) {
                if (!m17872c(c2437b0) && !m17873b(c2437b0)) {
                }
            }
            return;
        }
    }

    /* renamed from: d */
    public List<C2384f> m17871d(C2437b0 c2437b0) {
        this.f10144c.setLength(0);
        int m17603e = c2437b0.m17603e();
        m17863l(c2437b0);
        this.f10143b.m17611N(c2437b0.m17604d(), c2437b0.m17603e());
        this.f10143b.m17609P(m17603e);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String m17867h = m17867h(this.f10143b, this.f10144c);
            if (m17867h == null || !"{".equals(m17869f(this.f10143b, this.f10144c))) {
                return arrayList;
            }
            C2384f c2384f = new C2384f();
            m17874a(c2384f, m17867h);
            String str = null;
            boolean z = false;
            while (!z) {
                int m17603e2 = this.f10143b.m17603e();
                String m17869f = m17869f(this.f10143b, this.f10144c);
                boolean z2 = m17869f == null || "}".equals(m17869f);
                if (!z2) {
                    this.f10143b.m17609P(m17603e2);
                    m17866i(this.f10143b, c2384f, this.f10144c);
                }
                str = m17869f;
                z = z2;
            }
            if ("}".equals(str)) {
                arrayList.add(c2384f);
            }
        }
    }
}
