package p063c.p118i.p119a.p120a.p154n2.p163v;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2442j;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.n2.v.c */
/* loaded from: classes.dex */
final class C2363c {

    /* renamed from: a */
    private static final Pattern f10136a = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* renamed from: b */
    private final C2419b0 f10137b = new C2419b0();

    /* renamed from: c */
    private final StringBuilder f10138c = new StringBuilder();

    /* renamed from: a */
    private void m11403a(C2366f c2366f, String str) {
        if ("".equals(str)) {
            return;
        }
        int indexOf = str.indexOf(91);
        if (indexOf != -1) {
            Matcher matcher = f10136a.matcher(str.substring(indexOf));
            if (matcher.matches()) {
                c2366f.mo8707x((String) C2427f.m11766e(matcher.group(1)));
            }
            str = str.substring(0, indexOf);
        }
        String[] m11921N0 = C2458p0.m11921N0(str, "\\.");
        String str2 = m11921N0[0];
        int indexOf2 = str2.indexOf(35);
        if (indexOf2 != -1) {
            c2366f.mo8706w(str2.substring(0, indexOf2));
            c2366f.mo8705v(str2.substring(indexOf2 + 1));
        } else {
            c2366f.mo8706w(str2);
        }
        if (m11921N0.length <= 1) {
            return;
        }
        c2366f.mo8704u((String[]) C2458p0.m11899C0(m11921N0, 1, m11921N0.length));
    }

    /* renamed from: b */
    private static boolean m11404b(C2419b0 c2419b0) {
        int mo8871e = c2419b0.mo8871e();
        int mo8872f = c2419b0.mo8872f();
        byte[] mo8870d = c2419b0.mo8870d();
        if (mo8871e + 2 <= mo8872f) {
            int i = mo8871e + 1;
            if (mo8870d[mo8871e] != 47) {
                return false;
            }
            int i2 = i + 1;
            if (mo8870d[i] != 42) {
                return false;
            }
            while (true) {
                int i3 = i2 + 1;
                if (i3 >= mo8872f) {
                    c2419b0.mo8866Q(mo8872f - c2419b0.mo8871e());
                    return true;
                } else if (((char) mo8870d[i2]) == '*' && ((char) mo8870d[i3]) == '/') {
                    i2 = i3 + 1;
                    mo8872f = i2;
                } else {
                    i2 = i3;
                }
            }
        } else {
            return false;
        }
    }

    /* renamed from: c */
    private static boolean m11405c(C2419b0 c2419b0) {
        char m11411j = m11411j(c2419b0, c2419b0.mo8871e());
        if (m11411j == '\t' || m11411j == '\n' || m11411j == '\f' || m11411j == '\r' || m11411j == ' ') {
            c2419b0.mo8866Q(1);
            return true;
        }
        return false;
    }

    /* renamed from: e */
    private static String m11406e(C2419b0 c2419b0, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int mo8871e = c2419b0.mo8871e();
        int mo8872f = c2419b0.mo8872f();
        while (mo8871e < mo8872f && !z) {
            char c = (char) c2419b0.mo8870d()[mo8871e];
            if ((c < 'A' || c > 'Z') && ((c < 'a' || c > 'z') && !((c >= '0' && c <= '9') || c == '#' || c == '-' || c == '.' || c == '_'))) {
                z = true;
            } else {
                mo8871e++;
                sb.append(c);
            }
        }
        c2419b0.mo8866Q(mo8871e - c2419b0.mo8871e());
        return sb.toString();
    }

    /* renamed from: f */
    static String m11407f(C2419b0 c2419b0, StringBuilder sb) {
        m11414m(c2419b0);
        if (c2419b0.mo8867a() == 0) {
            return null;
        }
        String m11406e = m11406e(c2419b0, sb);
        if (!"".equals(m11406e)) {
            return m11406e;
        }
        StringBuilder sb2 = new StringBuilder(1);
        sb2.append((char) c2419b0.mo8853D());
        return sb2.toString();
    }

    /* renamed from: g */
    private static String m11408g(C2419b0 c2419b0, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z = false;
        while (!z) {
            int mo8871e = c2419b0.mo8871e();
            String m11407f = m11407f(c2419b0, sb);
            if (m11407f == null) {
                return null;
            }
            if ("}".equals(m11407f) || ";".equals(m11407f)) {
                c2419b0.mo8865P(mo8871e);
                z = true;
            } else {
                sb2.append(m11407f);
            }
        }
        return sb2.toString();
    }

    /* renamed from: h */
    private static String m11409h(C2419b0 c2419b0, StringBuilder sb) {
        m11414m(c2419b0);
        if (c2419b0.mo8867a() >= 5 && "::cue".equals(c2419b0.mo8850A(5))) {
            int mo8871e = c2419b0.mo8871e();
            String m11407f = m11407f(c2419b0, sb);
            if (m11407f == null) {
                return null;
            }
            if ("{".equals(m11407f)) {
                c2419b0.mo8865P(mo8871e);
                return "";
            }
            String m11412k = "(".equals(m11407f) ? m11412k(c2419b0) : null;
            if (")".equals(m11407f(c2419b0, sb))) {
                return m11412k;
            }
            return null;
        }
        return null;
    }

    /* renamed from: i */
    private static void m11410i(C2419b0 c2419b0, C2366f c2366f, StringBuilder sb) {
        m11414m(c2419b0);
        String m11406e = m11406e(c2419b0, sb);
        if (!"".equals(m11406e) && ":".equals(m11407f(c2419b0, sb))) {
            m11414m(c2419b0);
            String m11408g = m11408g(c2419b0, sb);
            if (m11408g == null || "".equals(m11408g)) {
                return;
            }
            int mo8871e = c2419b0.mo8871e();
            String m11407f = m11407f(c2419b0, sb);
            if (!";".equals(m11407f)) {
                if (!"}".equals(m11407f)) {
                    return;
                }
                c2419b0.mo8865P(mo8871e);
            }
            if ("color".equals(m11406e)) {
                c2366f.mo8700q(C2442j.m11826b(m11408g));
            } else if ("background-color".equals(m11406e)) {
                c2366f.mo8697n(C2442j.m11826b(m11408g));
            } else {
                boolean z = true;
                if ("ruby-position".equals(m11406e)) {
                    if ("over".equals(m11408g)) {
                        c2366f.mo8703t(1);
                    } else if (!"under".equals(m11408g)) {
                    } else {
                        c2366f.mo8703t(2);
                    }
                } else if ("text-combine-upright".equals(m11406e)) {
                    if (!"all".equals(m11408g) && !m11408g.startsWith("digits")) {
                        z = false;
                    }
                    c2366f.mo8699p(z);
                } else if ("text-decoration".equals(m11406e)) {
                    if (!"underline".equals(m11408g)) {
                        return;
                    }
                    c2366f.mo8708y(true);
                } else if ("font-family".equals(m11406e)) {
                    c2366f.mo8701r(m11408g);
                } else if ("font-weight".equals(m11406e)) {
                    if (!"bold".equals(m11408g)) {
                        return;
                    }
                    c2366f.mo8698o(true);
                } else if (!"font-style".equals(m11406e) || !"italic".equals(m11408g)) {
                } else {
                    c2366f.mo8702s(true);
                }
            }
        }
    }

    /* renamed from: j */
    private static char m11411j(C2419b0 c2419b0, int i) {
        return (char) c2419b0.mo8870d()[i];
    }

    /* renamed from: k */
    private static String m11412k(C2419b0 c2419b0) {
        int mo8871e = c2419b0.mo8871e();
        int mo8872f = c2419b0.mo8872f();
        boolean z = false;
        while (mo8871e < mo8872f && !z) {
            int i = mo8871e + 1;
            z = ((char) c2419b0.mo8870d()[mo8871e]) == ')';
            mo8871e = i;
        }
        return c2419b0.mo8850A((mo8871e - 1) - c2419b0.mo8871e()).trim();
    }

    /* renamed from: l */
    static void m11413l(C2419b0 c2419b0) {
        do {
        } while (!TextUtils.isEmpty(c2419b0.mo8882p()));
    }

    /* renamed from: m */
    static void m11414m(C2419b0 c2419b0) {
        while (true) {
            for (boolean z = true; c2419b0.mo8867a() > 0 && z; z = false) {
                if (!m11405c(c2419b0) && !m11404b(c2419b0)) {
                }
            }
            return;
        }
    }

    /* renamed from: d */
    public List<C2366f> mo8683d(C2419b0 c2419b0) {
        this.f10138c.setLength(0);
        int mo8871e = c2419b0.mo8871e();
        m11413l(c2419b0);
        this.f10137b.mo8863N(c2419b0.mo8870d(), c2419b0.mo8871e());
        this.f10137b.mo8865P(mo8871e);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String m11409h = m11409h(this.f10137b, this.f10138c);
            if (m11409h == null || !"{".equals(m11407f(this.f10137b, this.f10138c))) {
                return arrayList;
            }
            C2366f c2366f = new C2366f();
            m11403a(c2366f, m11409h);
            String str = null;
            boolean z = false;
            while (!z) {
                int mo8871e2 = this.f10137b.mo8871e();
                String m11407f = m11407f(this.f10137b, this.f10138c);
                boolean z2 = m11407f == null || "}".equals(m11407f);
                if (!z2) {
                    this.f10137b.mo8865P(mo8871e2);
                    m11410i(this.f10137b, c2366f, this.f10138c);
                }
                str = m11407f;
                z = z2;
            }
            if ("}".equals(str)) {
                arrayList.add(c2366f);
            }
        }
    }
}
