package org.jsoup.select;

import java.util.Iterator;
import java.util.regex.Pattern;
import org.jsoup.helper.C21220c;
import org.jsoup.nodes.AbstractC21239j;
import org.jsoup.nodes.C21226a;
import org.jsoup.nodes.C21233d;
import org.jsoup.nodes.C21235f;
import org.jsoup.nodes.C21242l;
import org.jsoup.nodes.C21244n;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.p588a.C21200b;
import org.jsoup.parser.C21351f;

/* renamed from: org.jsoup.select.c */
/* loaded from: classes.dex */
public abstract class AbstractC21363c {

    /* renamed from: org.jsoup.select.c$a */
    /* loaded from: classes.dex */
    public static final class C21364a extends AbstractC21363c {
        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            return true;
        }

        public String toString() {
            return "*";
        }
    }

    /* renamed from: a */
    public abstract boolean mo1651a(Element element, Element element2);

    /* renamed from: org.jsoup.select.c$aj */
    /* loaded from: classes.dex */
    public static final class C21374aj extends AbstractC21363c {

        /* renamed from: a */
        private String f66130a;

        public C21374aj(String str) {
            this.f66130a = str;
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            return element2.m2171x().equals(this.f66130a);
        }

        public String toString() {
            return String.format("%s", this.f66130a);
        }
    }

    /* renamed from: org.jsoup.select.c$ak */
    /* loaded from: classes.dex */
    public static final class C21375ak extends AbstractC21363c {

        /* renamed from: a */
        private String f66131a;

        public C21375ak(String str) {
            this.f66131a = str;
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            return element2.m2171x().endsWith(this.f66131a);
        }

        public String toString() {
            return String.format("%s", this.f66131a);
        }
    }

    /* renamed from: org.jsoup.select.c$p */
    /* loaded from: classes.dex */
    public static final class C21390p extends AbstractC21363c {

        /* renamed from: a */
        private String f66144a;

        public C21390p(String str) {
            this.f66144a = str;
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            return this.f66144a.equals(element2.m2274A());
        }

        public String toString() {
            return String.format("#%s", this.f66144a);
        }
    }

    /* renamed from: org.jsoup.select.c$k */
    /* loaded from: classes.dex */
    public static final class C21385k extends AbstractC21363c {

        /* renamed from: a */
        private String f66138a;

        public C21385k(String str) {
            this.f66138a = str;
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            return element2.m2262G(this.f66138a);
        }

        public String toString() {
            return String.format(".%s", this.f66138a);
        }
    }

    /* renamed from: org.jsoup.select.c$b */
    /* loaded from: classes.dex */
    public static final class C21376b extends AbstractC21363c {

        /* renamed from: a */
        private String f66132a;

        public C21376b(String str) {
            this.f66132a = str;
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            return element2.mo2001d(this.f66132a);
        }

        public String toString() {
            return String.format("[%s]", this.f66132a);
        }
    }

    /* renamed from: org.jsoup.select.c$d */
    /* loaded from: classes.dex */
    public static final class C21378d extends AbstractC21363c {

        /* renamed from: a */
        private String f66135a;

        public C21378d(String str) {
            C21220c.m2335a(str);
            this.f66135a = C21200b.m2531a(str);
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            for (C21226a aVar : element2.mo2024v().m2119c()) {
                if (C21200b.m2531a(aVar.getKey()).startsWith(this.f66135a)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return String.format("[^%s]", this.f66135a);
        }
    }

    /* renamed from: org.jsoup.select.c$e */
    /* loaded from: classes.dex */
    public static final class C21379e extends AbstractC21377c {
        public C21379e(String str, String str2) {
            super(str, str2);
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            return element2.mo2001d(this.f66133a) && this.f66134b.equalsIgnoreCase(element2.mo1999e(this.f66133a).trim());
        }

        public String toString() {
            return String.format("[%s=%s]", this.f66133a, this.f66134b);
        }
    }

    /* renamed from: org.jsoup.select.c$i */
    /* loaded from: classes.dex */
    public static final class C21383i extends AbstractC21377c {
        public C21383i(String str, String str2) {
            super(str, str2);
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            return !this.f66134b.equalsIgnoreCase(element2.mo1999e(this.f66133a));
        }

        public String toString() {
            return String.format("[%s!=%s]", this.f66133a, this.f66134b);
        }
    }

    /* renamed from: org.jsoup.select.c$j */
    /* loaded from: classes.dex */
    public static final class C21384j extends AbstractC21377c {
        public C21384j(String str, String str2) {
            super(str, str2, false);
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            return element2.mo2001d(this.f66133a) && C21200b.m2531a(element2.mo1999e(this.f66133a)).startsWith(this.f66134b);
        }

        public String toString() {
            return String.format("[%s^=%s]", this.f66133a, this.f66134b);
        }
    }

    /* renamed from: org.jsoup.select.c$g */
    /* loaded from: classes.dex */
    public static final class C21381g extends AbstractC21377c {
        public C21381g(String str, String str2) {
            super(str, str2, false);
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            return element2.mo2001d(this.f66133a) && C21200b.m2531a(element2.mo1999e(this.f66133a)).endsWith(this.f66134b);
        }

        public String toString() {
            return String.format("[%s$=%s]", this.f66133a, this.f66134b);
        }
    }

    /* renamed from: org.jsoup.select.c$f */
    /* loaded from: classes.dex */
    public static final class C21380f extends AbstractC21377c {
        public C21380f(String str, String str2) {
            super(str, str2);
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            return element2.mo2001d(this.f66133a) && C21200b.m2531a(element2.mo1999e(this.f66133a)).contains(this.f66134b);
        }

        public String toString() {
            return String.format("[%s*=%s]", this.f66133a, this.f66134b);
        }
    }

    /* renamed from: org.jsoup.select.c$h */
    /* loaded from: classes.dex */
    public static final class C21382h extends AbstractC21363c {

        /* renamed from: a */
        String f66136a;

        /* renamed from: b */
        Pattern f66137b;

        public C21382h(String str, Pattern pattern) {
            this.f66136a = C21200b.m2529b(str);
            this.f66137b = pattern;
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            return element2.mo2001d(this.f66136a) && this.f66137b.matcher(element2.mo1999e(this.f66136a)).find();
        }

        public String toString() {
            return String.format("[%s~=%s]", this.f66136a, this.f66137b.toString());
        }
    }

    /* renamed from: org.jsoup.select.c$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC21377c extends AbstractC21363c {

        /* renamed from: a */
        String f66133a;

        /* renamed from: b */
        String f66134b;

        public AbstractC21377c(String str, String str2) {
            this(str, str2, true);
        }

        public AbstractC21377c(String str, String str2, boolean z) {
            C21220c.m2335a(str);
            C21220c.m2335a(str2);
            this.f66133a = C21200b.m2529b(str);
            boolean z2 = (str2.startsWith("'") && str2.endsWith("'")) || (str2.startsWith("\"") && str2.endsWith("\""));
            str2 = z2 ? str2.substring(1, str2.length() - 1) : str2;
            this.f66134b = z ? C21200b.m2529b(str2) : C21200b.m2530a(str2, z2);
        }
    }

    /* renamed from: org.jsoup.select.c$t */
    /* loaded from: classes.dex */
    public static final class C21394t extends AbstractC21392r {
        public C21394t(int i) {
            super(i);
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            return element != element2 && element2.m2245R() < this.f66145a;
        }

        public String toString() {
            return String.format(":lt(%d)", Integer.valueOf(this.f66145a));
        }
    }

    /* renamed from: org.jsoup.select.c$s */
    /* loaded from: classes.dex */
    public static final class C21393s extends AbstractC21392r {
        public C21393s(int i) {
            super(i);
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            return element2.m2245R() > this.f66145a;
        }

        public String toString() {
            return String.format(":gt(%d)", Integer.valueOf(this.f66145a));
        }
    }

    /* renamed from: org.jsoup.select.c$q */
    /* loaded from: classes.dex */
    public static final class C21391q extends AbstractC21392r {
        public C21391q(int i) {
            super(i);
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            return element2.m2245R() == this.f66145a;
        }

        public String toString() {
            return String.format(":eq(%d)", Integer.valueOf(this.f66145a));
        }
    }

    /* renamed from: org.jsoup.select.c$x */
    /* loaded from: classes.dex */
    public static final class C21398x extends AbstractC21363c {
        public String toString() {
            return ":last-child";
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            Element C = element2.mo2056ai();
            return C != null && !(C instanceof Document) && element2.m2245R() == C.m2264F().size() - 1;
        }
    }

    /* renamed from: org.jsoup.select.c$w */
    /* loaded from: classes.dex */
    public static final class C21397w extends C21367ac {
        @Override // org.jsoup.select.AbstractC21363c.AbstractC21389o
        public String toString() {
            return ":first-of-type";
        }

        public C21397w() {
            super(0, 1);
        }
    }

    /* renamed from: org.jsoup.select.c$y */
    /* loaded from: classes.dex */
    public static final class C21399y extends C21366ab {
        @Override // org.jsoup.select.AbstractC21363c.AbstractC21389o
        public String toString() {
            return ":last-of-type";
        }

        public C21399y() {
            super(0, 1);
        }
    }

    /* renamed from: org.jsoup.select.c$o */
    /* loaded from: classes.dex */
    public static abstract class AbstractC21389o extends AbstractC21363c {

        /* renamed from: a */
        protected final int f66142a;

        /* renamed from: b */
        protected final int f66143b;

        /* renamed from: a */
        protected abstract String mo1679a();

        /* renamed from: b */
        protected abstract int mo1678b(Element element, Element element2);

        public AbstractC21389o(int i, int i2) {
            this.f66142a = i;
            this.f66143b = i2;
        }

        public AbstractC21389o(int i) {
            this(0, i);
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            Element C = element2.mo2056ai();
            if (C == null || (C instanceof Document)) {
                return false;
            }
            int b = mo1678b(element, element2);
            int i = this.f66142a;
            if (i == 0) {
                return b == this.f66143b;
            }
            int i2 = this.f66143b;
            return (b - i2) * i >= 0 && (b - i2) % i == 0;
        }

        public String toString() {
            return this.f66142a == 0 ? String.format(":%s(%d)", mo1679a(), Integer.valueOf(this.f66143b)) : this.f66143b == 0 ? String.format(":%s(%dn)", mo1679a(), Integer.valueOf(this.f66142a)) : String.format(":%s(%dn%+d)", mo1679a(), Integer.valueOf(this.f66142a), Integer.valueOf(this.f66143b));
        }
    }

    /* renamed from: org.jsoup.select.c$z */
    /* loaded from: classes.dex */
    public static final class C21400z extends AbstractC21389o {
        @Override // org.jsoup.select.AbstractC21363c.AbstractC21389o
        /* renamed from: a */
        protected String mo1679a() {
            return "nth-child";
        }

        public C21400z(int i, int i2) {
            super(i, i2);
        }

        @Override // org.jsoup.select.AbstractC21363c.AbstractC21389o
        /* renamed from: b */
        protected int mo1678b(Element element, Element element2) {
            return element2.m2245R() + 1;
        }
    }

    /* renamed from: org.jsoup.select.c$aa */
    /* loaded from: classes.dex */
    public static final class C21365aa extends AbstractC21389o {
        @Override // org.jsoup.select.AbstractC21363c.AbstractC21389o
        /* renamed from: a */
        protected String mo1679a() {
            return "nth-last-child";
        }

        public C21365aa(int i, int i2) {
            super(i, i2);
        }

        @Override // org.jsoup.select.AbstractC21363c.AbstractC21389o
        /* renamed from: b */
        protected int mo1678b(Element element, Element element2) {
            return element2.mo2056ai().m2264F().size() - element2.m2245R();
        }
    }

    /* renamed from: org.jsoup.select.c$ac */
    /* loaded from: classes.dex */
    public static class C21367ac extends AbstractC21389o {
        @Override // org.jsoup.select.AbstractC21363c.AbstractC21389o
        /* renamed from: a */
        protected String mo1679a() {
            return "nth-of-type";
        }

        public C21367ac(int i, int i2) {
            super(i, i2);
        }

        @Override // org.jsoup.select.AbstractC21363c.AbstractC21389o
        /* renamed from: b */
        protected int mo1678b(Element element, Element element2) {
            Iterator<Element> it2 = element2.mo2056ai().m2264F().iterator();
            int i = 0;
            while (it2.hasNext()) {
                Element next = it2.next();
                if (next.m2169y().equals(element2.m2169y())) {
                    i++;
                    continue;
                }
                if (next == element2) {
                    break;
                }
            }
            return i;
        }
    }

    /* renamed from: org.jsoup.select.c$ab */
    /* loaded from: classes.dex */
    public static class C21366ab extends AbstractC21389o {
        @Override // org.jsoup.select.AbstractC21363c.AbstractC21389o
        /* renamed from: a */
        protected String mo1679a() {
            return "nth-last-of-type";
        }

        public C21366ab(int i, int i2) {
            super(i, i2);
        }

        @Override // org.jsoup.select.AbstractC21363c.AbstractC21389o
        /* renamed from: b */
        protected int mo1678b(Element element, Element element2) {
            Elements F = element2.mo2056ai().m2264F();
            int i = 0;
            for (int R = element2.m2245R(); R < F.size(); R++) {
                if (F.get(R).m2169y().equals(element2.m2169y())) {
                    i++;
                }
            }
            return i;
        }
    }

    /* renamed from: org.jsoup.select.c$v */
    /* loaded from: classes.dex */
    public static final class C21396v extends AbstractC21363c {
        public String toString() {
            return ":first-child";
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            Element C = element2.mo2056ai();
            return C != null && !(C instanceof Document) && element2.m2245R() == 0;
        }
    }

    /* renamed from: org.jsoup.select.c$af */
    /* loaded from: classes.dex */
    public static final class C21370af extends AbstractC21363c {
        public String toString() {
            return ":root";
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            if (element instanceof Document) {
                element = element.m2236a(0);
            }
            return element2 == element;
        }
    }

    /* renamed from: org.jsoup.select.c$ad */
    /* loaded from: classes.dex */
    public static final class C21368ad extends AbstractC21363c {
        public String toString() {
            return ":only-child";
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            Element C = element2.mo2056ai();
            return C != null && !(C instanceof Document) && element2.m2253L().isEmpty();
        }
    }

    /* renamed from: org.jsoup.select.c$ae */
    /* loaded from: classes.dex */
    public static final class C21369ae extends AbstractC21363c {
        public String toString() {
            return ":only-of-type";
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            Element C = element2.mo2056ai();
            if (C == null || (C instanceof Document)) {
                return false;
            }
            Iterator<Element> it2 = C.m2264F().iterator();
            int i = 0;
            while (it2.hasNext()) {
                if (it2.next().m2169y().equals(element2.m2169y())) {
                    i++;
                }
            }
            return i == 1;
        }
    }

    /* renamed from: org.jsoup.select.c$u */
    /* loaded from: classes.dex */
    public static final class C21395u extends AbstractC21363c {
        public String toString() {
            return ":empty";
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            for (AbstractC21239j jVar : element2.m2053al()) {
                if (!((jVar instanceof C21233d) || (jVar instanceof C21244n) || (jVar instanceof C21235f))) {
                    return false;
                }
            }
            return true;
        }
    }

    /* renamed from: org.jsoup.select.c$r */
    /* loaded from: classes.dex */
    public static abstract class AbstractC21392r extends AbstractC21363c {

        /* renamed from: a */
        int f66145a;

        public AbstractC21392r(int i) {
            this.f66145a = i;
        }
    }

    /* renamed from: org.jsoup.select.c$n */
    /* loaded from: classes.dex */
    public static final class C21388n extends AbstractC21363c {

        /* renamed from: a */
        private String f66141a;

        public C21388n(String str) {
            this.f66141a = C21200b.m2531a(str);
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            return C21200b.m2531a(element2.m2242U()).contains(this.f66141a);
        }

        public String toString() {
            return String.format(":contains(%s)", this.f66141a);
        }
    }

    /* renamed from: org.jsoup.select.c$l */
    /* loaded from: classes.dex */
    public static final class C21386l extends AbstractC21363c {

        /* renamed from: a */
        private String f66139a;

        public C21386l(String str) {
            this.f66139a = C21200b.m2531a(str);
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            return C21200b.m2531a(element2.m2238Y()).contains(this.f66139a);
        }

        public String toString() {
            return String.format(":containsData(%s)", this.f66139a);
        }
    }

    /* renamed from: org.jsoup.select.c$m */
    /* loaded from: classes.dex */
    public static final class C21387m extends AbstractC21363c {

        /* renamed from: a */
        private String f66140a;

        public C21387m(String str) {
            this.f66140a = C21200b.m2531a(str);
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            return C21200b.m2531a(element2.m2240W()).contains(this.f66140a);
        }

        public String toString() {
            return String.format(":containsOwn(%s)", this.f66140a);
        }
    }

    /* renamed from: org.jsoup.select.c$ah */
    /* loaded from: classes.dex */
    public static final class C21372ah extends AbstractC21363c {

        /* renamed from: a */
        private Pattern f66128a;

        public C21372ah(Pattern pattern) {
            this.f66128a = pattern;
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            return this.f66128a.matcher(element2.m2242U()).find();
        }

        public String toString() {
            return String.format(":matches(%s)", this.f66128a);
        }
    }

    /* renamed from: org.jsoup.select.c$ai */
    /* loaded from: classes.dex */
    public static final class C21373ai extends AbstractC21363c {

        /* renamed from: a */
        private Pattern f66129a;

        public C21373ai(Pattern pattern) {
            this.f66129a = pattern;
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            return this.f66129a.matcher(element2.m2240W()).find();
        }

        public String toString() {
            return String.format(":matchesOwn(%s)", this.f66129a);
        }
    }

    /* renamed from: org.jsoup.select.c$ag */
    /* loaded from: classes.dex */
    public static final class C21371ag extends AbstractC21363c {
        public String toString() {
            return ":matchText";
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            if (element2 instanceof C21242l) {
                return true;
            }
            for (AbstractC21239j jVar : element2.m2261H()) {
                C21242l lVar = new C21242l(C21351f.m1789a(element2.m2173w()), element2.mo1996i(), element2.mo2024v());
                jVar.m2030k(lVar);
                lVar.m2221a(jVar);
            }
            return false;
        }
    }
}
