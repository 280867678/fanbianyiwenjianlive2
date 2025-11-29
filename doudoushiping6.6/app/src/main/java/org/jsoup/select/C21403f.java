package org.jsoup.select;

import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jsoup.helper.C21220c;
import org.jsoup.p588a.C21200b;
import org.jsoup.p588a.C21201c;
import org.jsoup.parser.C21352g;
import org.jsoup.select.AbstractC21360b;
import org.jsoup.select.AbstractC21363c;
import org.jsoup.select.AbstractC21404g;
import org.jsoup.select.Selector;
import org.slf4j.Marker;

/* renamed from: org.jsoup.select.f */
/* loaded from: classes.dex */
public class C21403f {

    /* renamed from: a */
    private static final String[] f66146a = {C16737c.f52602r, ">", Marker.ANY_NON_NULL_MARKER, C16737c.f52580J, ConstantUtils.PLACEHOLDER_STR_ONE};

    /* renamed from: b */
    private static final String[] f66147b = {"=", "!=", "^=", "$=", "*=", "~="};

    /* renamed from: f */
    private static final Pattern f66148f = Pattern.compile("(([+-])?(\\d+)?)n(\\s*([+-])?\\s*\\d+)?", 2);

    /* renamed from: g */
    private static final Pattern f66149g = Pattern.compile("([+-])?(\\d+)");

    /* renamed from: c */
    private C21352g f66150c;

    /* renamed from: d */
    private String f66151d;

    /* renamed from: e */
    private List<AbstractC21363c> f66152e = new ArrayList();

    private C21403f(String str) {
        C21220c.m2335a(str);
        String trim = str.trim();
        this.f66151d = trim;
        this.f66150c = new C21352g(trim);
    }

    /* renamed from: a */
    public static AbstractC21363c m1669a(String str) {
        try {
            return new C21403f(str).m1671a();
        } catch (IllegalArgumentException e) {
            throw new Selector.SelectorParseException(e.getMessage(), new Object[0]);
        }
    }

    /* renamed from: a */
    AbstractC21363c m1671a() {
        this.f66150c.m1754h();
        if (this.f66150c.m1768a(f66146a)) {
            this.f66152e.add(new AbstractC21404g.C21411g());
            m1670a(this.f66150c.m1756g());
        } else {
            m1664c();
        }
        while (!this.f66150c.m1773a()) {
            boolean h = this.f66150c.m1754h();
            if (this.f66150c.m1768a(f66146a)) {
                m1670a(this.f66150c.m1756g());
            } else if (h) {
                m1670a(' ');
            } else {
                m1664c();
            }
        }
        if (this.f66152e.size() == 1) {
            return this.f66152e.get(0);
        }
        return new AbstractC21360b.C21361a(this.f66152e);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b0  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m1670a(char r11) {
        /*
            Method dump skipped, instructions count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.select.C21403f.m1670a(char):void");
    }

    /* renamed from: b */
    private String m1666b() {
        StringBuilder a = C21201c.m2528a();
        while (!this.f66150c.m1773a()) {
            if (this.f66150c.m1766b("(")) {
                a.append("(");
                a.append(this.f66150c.m1772a('(', ')'));
                a.append(")");
            } else if (this.f66150c.m1766b("[")) {
                a.append("[");
                a.append(this.f66150c.m1772a('[', ']'));
                a.append("]");
            } else if (this.f66150c.m1768a(f66146a)) {
                break;
            } else {
                a.append(this.f66150c.m1756g());
            }
        }
        return C21201c.m2523a(a);
    }

    /* renamed from: c */
    private void m1664c() {
        if (this.f66150c.m1761d("#")) {
            m1663d();
        } else if (this.f66150c.m1761d(".")) {
            m1662e();
        } else if (this.f66150c.m1760e() || this.f66150c.m1766b("*|")) {
            m1661f();
        } else if (this.f66150c.m1766b("[")) {
            m1660g();
        } else if (this.f66150c.m1761d("*")) {
            m1659h();
        } else if (this.f66150c.m1761d(":lt(")) {
            m1658i();
        } else if (this.f66150c.m1761d(":gt(")) {
            m1657j();
        } else if (this.f66150c.m1761d(":eq(")) {
            m1656k();
        } else if (this.f66150c.m1766b(":has(")) {
            m1654m();
        } else if (this.f66150c.m1766b(":contains(")) {
            m1668a(false);
        } else if (this.f66150c.m1766b(":containsOwn(")) {
            m1668a(true);
        } else if (this.f66150c.m1766b(":containsData(")) {
            m1653n();
        } else if (this.f66150c.m1766b(":matches(")) {
            m1665b(false);
        } else if (this.f66150c.m1766b(":matchesOwn(")) {
            m1665b(true);
        } else if (this.f66150c.m1766b(":not(")) {
            m1652o();
        } else if (this.f66150c.m1761d(":nth-child(")) {
            m1667a(false, false);
        } else if (this.f66150c.m1761d(":nth-last-child(")) {
            m1667a(true, false);
        } else if (this.f66150c.m1761d(":nth-of-type(")) {
            m1667a(false, true);
        } else if (this.f66150c.m1761d(":nth-last-of-type(")) {
            m1667a(true, true);
        } else if (this.f66150c.m1761d(":first-child")) {
            this.f66152e.add(new AbstractC21363c.C21396v());
        } else if (this.f66150c.m1761d(":last-child")) {
            this.f66152e.add(new AbstractC21363c.C21398x());
        } else if (this.f66150c.m1761d(":first-of-type")) {
            this.f66152e.add(new AbstractC21363c.C21397w());
        } else if (this.f66150c.m1761d(":last-of-type")) {
            this.f66152e.add(new AbstractC21363c.C21399y());
        } else if (this.f66150c.m1761d(":only-child")) {
            this.f66152e.add(new AbstractC21363c.C21368ad());
        } else if (this.f66150c.m1761d(":only-of-type")) {
            this.f66152e.add(new AbstractC21363c.C21369ae());
        } else if (this.f66150c.m1761d(":empty")) {
            this.f66152e.add(new AbstractC21363c.C21395u());
        } else if (this.f66150c.m1761d(":root")) {
            this.f66152e.add(new AbstractC21363c.C21370af());
        } else if (this.f66150c.m1761d(":matchText")) {
            this.f66152e.add(new AbstractC21363c.C21371ag());
        } else {
            throw new Selector.SelectorParseException("Could not parse query '%s': unexpected token at '%s'", this.f66151d, this.f66150c.m1745n());
        }
    }

    /* renamed from: d */
    private void m1663d() {
        String l = this.f66150c.m1747l();
        C21220c.m2335a(l);
        this.f66152e.add(new AbstractC21363c.C21390p(l));
    }

    /* renamed from: e */
    private void m1662e() {
        String l = this.f66150c.m1747l();
        C21220c.m2335a(l);
        this.f66152e.add(new AbstractC21363c.C21385k(l.trim()));
    }

    /* renamed from: f */
    private void m1661f() {
        String b = C21200b.m2529b(this.f66150c.m1748k());
        C21220c.m2335a(b);
        if (b.startsWith("*|")) {
            this.f66152e.add(new AbstractC21360b.C21362b(new AbstractC21363c.C21374aj(b), new AbstractC21363c.C21375ak(b.replace("*|", C16737c.f52579I))));
            return;
        }
        if (b.contains("|")) {
            b = b.replace("|", C16737c.f52579I);
        }
        this.f66152e.add(new AbstractC21363c.C21374aj(b));
    }

    /* renamed from: g */
    private void m1660g() {
        C21352g gVar = new C21352g(this.f66150c.m1772a('[', ']'));
        String b = gVar.m1765b(f66147b);
        C21220c.m2335a(b);
        gVar.m1754h();
        if (gVar.m1773a()) {
            if (b.startsWith("^")) {
                this.f66152e.add(new AbstractC21363c.C21378d(b.substring(1)));
            } else {
                this.f66152e.add(new AbstractC21363c.C21376b(b));
            }
        } else if (gVar.m1761d("=")) {
            this.f66152e.add(new AbstractC21363c.C21379e(b, gVar.m1745n()));
        } else if (gVar.m1761d("!=")) {
            this.f66152e.add(new AbstractC21363c.C21383i(b, gVar.m1745n()));
        } else if (gVar.m1761d("^=")) {
            this.f66152e.add(new AbstractC21363c.C21384j(b, gVar.m1745n()));
        } else if (gVar.m1761d("$=")) {
            this.f66152e.add(new AbstractC21363c.C21381g(b, gVar.m1745n()));
        } else if (gVar.m1761d("*=")) {
            this.f66152e.add(new AbstractC21363c.C21380f(b, gVar.m1745n()));
        } else if (gVar.m1761d("~=")) {
            this.f66152e.add(new AbstractC21363c.C21382h(b, Pattern.compile(gVar.m1745n())));
        } else {
            throw new Selector.SelectorParseException("Could not parse attribute query '%s': unexpected token at '%s'", this.f66151d, gVar.m1745n());
        }
    }

    /* renamed from: h */
    private void m1659h() {
        this.f66152e.add(new AbstractC21363c.C21364a());
    }

    /* renamed from: i */
    private void m1658i() {
        this.f66152e.add(new AbstractC21363c.C21394t(m1655l()));
    }

    /* renamed from: j */
    private void m1657j() {
        this.f66152e.add(new AbstractC21363c.C21393s(m1655l()));
    }

    /* renamed from: k */
    private void m1656k() {
        this.f66152e.add(new AbstractC21363c.C21391q(m1655l()));
    }

    /* renamed from: a */
    private void m1667a(boolean z, boolean z2) {
        String b = C21200b.m2529b(this.f66150c.m1753h(")"));
        Matcher matcher = f66148f.matcher(b);
        Matcher matcher2 = f66149g.matcher(b);
        int i = 2;
        int i2 = 0;
        if ("odd".equals(b)) {
            i2 = 1;
        } else if (!"even".equals(b)) {
            if (matcher.matches()) {
                int parseInt = matcher.group(3) != null ? Integer.parseInt(matcher.group(1).replaceFirst("^\\+", "")) : 1;
                if (matcher.group(4) != null) {
                    i2 = Integer.parseInt(matcher.group(4).replaceFirst("^\\+", ""));
                }
                i = parseInt;
            } else if (matcher2.matches()) {
                i2 = Integer.parseInt(matcher2.group().replaceFirst("^\\+", ""));
                i = 0;
            } else {
                throw new Selector.SelectorParseException("Could not parse nth-index '%s': unexpected format", b);
            }
        }
        if (z2) {
            if (z) {
                this.f66152e.add(new AbstractC21363c.C21366ab(i, i2));
            } else {
                this.f66152e.add(new AbstractC21363c.C21367ac(i, i2));
            }
        } else if (z) {
            this.f66152e.add(new AbstractC21363c.C21365aa(i, i2));
        } else {
            this.f66152e.add(new AbstractC21363c.C21400z(i, i2));
        }
    }

    /* renamed from: l */
    private int m1655l() {
        String trim = this.f66150c.m1753h(")").trim();
        C21220c.m2332a(C21201c.m2516b(trim), "Index must be numeric");
        return Integer.parseInt(trim);
    }

    /* renamed from: m */
    private void m1654m() {
        this.f66150c.m1759e(":has");
        String a = this.f66150c.m1772a('(', ')');
        C21220c.m2334a(a, ":has(el) subselect must not be empty");
        this.f66152e.add(new AbstractC21404g.C21405a(m1669a(a)));
    }

    /* renamed from: a */
    private void m1668a(boolean z) {
        this.f66150c.m1759e(z ? ":containsOwn" : ":contains");
        String j = C21352g.m1749j(this.f66150c.m1772a('(', ')'));
        C21220c.m2334a(j, ":contains(text) query must not be empty");
        if (z) {
            this.f66152e.add(new AbstractC21363c.C21387m(j));
        } else {
            this.f66152e.add(new AbstractC21363c.C21388n(j));
        }
    }

    /* renamed from: n */
    private void m1653n() {
        this.f66150c.m1759e(":containsData");
        String j = C21352g.m1749j(this.f66150c.m1772a('(', ')'));
        C21220c.m2334a(j, ":containsData(text) query must not be empty");
        this.f66152e.add(new AbstractC21363c.C21386l(j));
    }

    /* renamed from: b */
    private void m1665b(boolean z) {
        this.f66150c.m1759e(z ? ":matchesOwn" : ":matches");
        String a = this.f66150c.m1772a('(', ')');
        C21220c.m2334a(a, ":matches(regex) query must not be empty");
        if (z) {
            this.f66152e.add(new AbstractC21363c.C21373ai(Pattern.compile(a)));
        } else {
            this.f66152e.add(new AbstractC21363c.C21372ah(Pattern.compile(a)));
        }
    }

    /* renamed from: o */
    private void m1652o() {
        this.f66150c.m1759e(":not");
        String a = this.f66150c.m1772a('(', ')');
        C21220c.m2334a(a, ":not(selector) subselect must not be empty");
        this.f66152e.add(new AbstractC21404g.C21408d(m1669a(a)));
    }
}
