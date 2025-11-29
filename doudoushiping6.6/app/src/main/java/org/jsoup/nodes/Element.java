package org.jsoup.nodes;

import com.google.android.exoplayer2.text.p214f.C6639b;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import kotlin.text.C19749ac;
import org.jsoup.helper.C21220c;
import org.jsoup.helper.ChangeNotifyingArrayList;
import org.jsoup.nodes.Document;
import org.jsoup.p588a.C21200b;
import org.jsoup.p588a.C21201c;
import org.jsoup.parser.C21351f;
import org.jsoup.select.AbstractC21363c;
import org.jsoup.select.AbstractC21402e;
import org.jsoup.select.C21357a;
import org.jsoup.select.C21401d;
import org.jsoup.select.C21403f;
import org.jsoup.select.Elements;
import org.jsoup.select.NodeFilter;
import org.jsoup.select.Selector;
import org.seamless.xhtml.XHTML;

/* loaded from: classes.dex */
public class Element extends AbstractC21239j {

    /* renamed from: b */
    private static final List<AbstractC21239j> f65896b = Collections.emptyList();

    /* renamed from: c */
    private static final Pattern f65897c = Pattern.compile("\\s+");

    /* renamed from: g */
    private static final String f65898g = C21227b.m2105k("baseUri");

    /* renamed from: a */
    List<AbstractC21239j> f65899a;

    /* renamed from: h */
    private C21351f f65900h;

    /* renamed from: i */
    private WeakReference<List<Element>> f65901i;

    /* renamed from: j */
    private C21227b f65902j;

    public Element(String str) {
        this(C21351f.m1789a(str), "", null);
    }

    public Element(C21351f fVar, String str, C21227b bVar) {
        C21220c.m2337a(fVar);
        this.f65899a = f65896b;
        this.f65902j = bVar;
        this.f65900h = fVar;
        if (str != null) {
            m2066Q(str);
        }
    }

    public Element(C21351f fVar, String str) {
        this(fVar, str, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: t */
    public List<AbstractC21239j> mo2026t() {
        if (this.f65899a == f65896b) {
            this.f65899a = new NodeList(this, 4);
        }
        return this.f65899a;
    }

    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: u */
    protected boolean mo2025u() {
        return this.f65902j != null;
    }

    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: v */
    public C21227b mo2024v() {
        if (!mo2025u()) {
            this.f65902j = new C21227b();
        }
        return this.f65902j;
    }

    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: i */
    public String mo1996i() {
        return m2225a(this, f65898g);
    }

    /* renamed from: a */
    private static String m2225a(Element element, String str) {
        while (element != null) {
            if (element.mo2025u() && element.f65902j.m2109g(str)) {
                return element.f65902j.m2118c(str);
            }
            element = element.mo2056ai();
        }
        return "";
    }

    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: i */
    protected void mo2033i(String str) {
        mo2024v().m2121b(f65898g, str);
    }

    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: h */
    public int mo1997h() {
        return this.f65899a.size();
    }

    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: a */
    public String mo2011a() {
        return this.f65900h.m1790a();
    }

    /* renamed from: w */
    public String m2173w() {
        return this.f65900h.m1790a();
    }

    /* renamed from: x */
    public String m2171x() {
        return this.f65900h.m1786b();
    }

    /* renamed from: j */
    public Element m2186j(String str) {
        C21220c.m2334a(str, "Tag name must not be empty.");
        this.f65900h = C21351f.m1788a(str, C21241k.m2022b(this).m1794d());
        return this;
    }

    /* renamed from: y */
    public C21351f m2169y() {
        return this.f65900h;
    }

    /* renamed from: z */
    public boolean m2167z() {
        return this.f65900h.m1784c();
    }

    /* renamed from: A */
    public String m2274A() {
        return mo2025u() ? this.f65902j.m2115d("id") : "";
    }

    /* renamed from: b */
    public Element mo2008a(String str, String str2) {
        super.mo2008a(str, str2);
        return this;
    }

    /* renamed from: a */
    public Element m2232a(String str, boolean z) {
        mo2024v().m2131a(str, z);
        return this;
    }

    /* renamed from: B */
    public Map<String, String> m2272B() {
        return mo2024v().m2116d();
    }

    /* renamed from: C */
    public final Element mo2056ai() {
        return (Element) this.f65950e;
    }

    /* renamed from: D */
    public Elements m2268D() {
        Elements elements = new Elements();
        m2222a(this, elements);
        return elements;
    }

    /* renamed from: a */
    private static void m2222a(Element element, Elements elements) {
        Element C = element.mo2056ai();
        if (C != null && !C.m2173w().equals("#root")) {
            elements.add(C);
            m2222a(C, elements);
        }
    }

    /* renamed from: a */
    public Element m2236a(int i) {
        return m2210b().get(i);
    }

    /* renamed from: E */
    public int m2266E() {
        return m2210b().size();
    }

    /* renamed from: F */
    public Elements m2264F() {
        return new Elements(m2210b());
    }

    /* renamed from: b */
    private List<Element> m2210b() {
        List<Element> list;
        WeakReference<List<Element>> weakReference = this.f65901i;
        if (!(weakReference == null || (list = weakReference.get()) == null)) {
            return list;
        }
        int size = this.f65899a.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            AbstractC21239j jVar = this.f65899a.get(i);
            if (jVar instanceof Element) {
                arrayList.add((Element) jVar);
            }
        }
        this.f65901i = new WeakReference<>(arrayList);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: G */
    public void mo2070G() {
        super.mo2070G();
        this.f65901i = null;
    }

    /* renamed from: H */
    public List<C21243m> m2261H() {
        ArrayList arrayList = new ArrayList();
        for (AbstractC21239j jVar : this.f65899a) {
            if (jVar instanceof C21243m) {
                arrayList.add((C21243m) jVar);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: I */
    public List<C21234e> m2259I() {
        ArrayList arrayList = new ArrayList();
        for (AbstractC21239j jVar : this.f65899a) {
            if (jVar instanceof C21234e) {
                arrayList.add((C21234e) jVar);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: k */
    public Elements m2185k(String str) {
        return Selector.m1692a(str, this);
    }

    /* renamed from: a */
    public Elements m2219a(AbstractC21363c cVar) {
        return Selector.m1690a(cVar, this);
    }

    /* renamed from: l */
    public Element m2184l(String str) {
        return Selector.m1689b(str, this);
    }

    /* renamed from: b */
    public Element m2202b(AbstractC21363c cVar) {
        return C21357a.m1687b(cVar, this);
    }

    /* renamed from: m */
    public boolean m2183m(String str) {
        return m2198c(C21403f.m1669a(str));
    }

    /* renamed from: c */
    public boolean m2198c(AbstractC21363c cVar) {
        return cVar.mo1651a(mo2057ah(), this);
    }

    /* renamed from: n */
    public Element m2182n(String str) {
        return m2194d(C21403f.m1669a(str));
    }

    /* renamed from: d */
    public Element m2194d(AbstractC21363c cVar) {
        C21220c.m2337a(cVar);
        Element af = mo2057ah();
        Element element = this;
        while (!cVar.mo1651a(af, element)) {
            element = element.mo2056ai();
            if (element == null) {
                return null;
            }
        }
        return element;
    }

    /* renamed from: a */
    public Element m2221a(AbstractC21239j jVar) {
        C21220c.m2337a(jVar);
        m2027m(jVar);
        mo2026t();
        this.f65899a.add(jVar);
        jVar.m2036f(this.f65899a.size() - 1);
        return this;
    }

    /* renamed from: a */
    public Element m2226a(Element element) {
        C21220c.m2337a(element);
        element.m2221a((AbstractC21239j) this);
        return this;
    }

    /* renamed from: b */
    public Element m2203b(AbstractC21239j jVar) {
        C21220c.m2337a(jVar);
        m2042b(0, jVar);
        return this;
    }

    /* renamed from: a */
    public Element m2235a(int i, Collection<? extends AbstractC21239j> collection) {
        C21220c.m2336a(collection, "Children collection to be inserted must not be null.");
        int h = mo1997h();
        if (i < 0) {
            i += h + 1;
        }
        C21220c.m2332a(i >= 0 && i <= h, "Insert position out of bounds.");
        m2042b(i, (AbstractC21239j[]) new ArrayList(collection).toArray(new AbstractC21239j[0]));
        return this;
    }

    /* renamed from: a */
    public Element m2234a(int i, AbstractC21239j... jVarArr) {
        C21220c.m2336a((Object) jVarArr, "Children collection to be inserted must not be null.");
        int h = mo1997h();
        if (i < 0) {
            i += h + 1;
        }
        C21220c.m2332a(i >= 0 && i <= h, "Insert position out of bounds.");
        m2042b(i, jVarArr);
        return this;
    }

    /* renamed from: o */
    public Element m2181o(String str) {
        Element element = new Element(C21351f.m1788a(str, C21241k.m2022b(this).m1794d()), mo1996i());
        m2221a((AbstractC21239j) element);
        return element;
    }

    /* renamed from: p */
    public Element m2180p(String str) {
        Element element = new Element(C21351f.m1788a(str, C21241k.m2022b(this).m1794d()), mo1996i());
        m2203b((AbstractC21239j) element);
        return element;
    }

    /* renamed from: q */
    public Element m2179q(String str) {
        C21220c.m2337a((Object) str);
        m2221a((AbstractC21239j) new C21243m(str));
        return this;
    }

    /* renamed from: r */
    public Element m2178r(String str) {
        C21220c.m2337a((Object) str);
        m2203b(new C21243m(str));
        return this;
    }

    /* renamed from: s */
    public Element m2177s(String str) {
        C21220c.m2337a((Object) str);
        m2059a((AbstractC21239j[]) C21241k.m2022b(this).m1804a(str, this, mo1996i()).toArray(new AbstractC21239j[0]));
        return this;
    }

    /* renamed from: t */
    public Element m2176t(String str) {
        C21220c.m2337a((Object) str);
        m2042b(0, (AbstractC21239j[]) C21241k.m2022b(this).m1804a(str, this, mo1996i()).toArray(new AbstractC21239j[0]));
        return this;
    }

    /* renamed from: u */
    public Element mo2067P(String str) {
        return (Element) super.mo2067P(str);
    }

    /* renamed from: c */
    public Element mo2032i(AbstractC21239j jVar) {
        return (Element) super.mo2032i(jVar);
    }

    /* renamed from: v */
    public Element mo2068O(String str) {
        return (Element) super.mo2068O(str);
    }

    /* renamed from: d */
    public Element mo2034h(AbstractC21239j jVar) {
        return (Element) super.mo2034h(jVar);
    }

    /* renamed from: J */
    public Element mo1998g() {
        this.f65899a.clear();
        return this;
    }

    /* renamed from: w */
    public Element mo2069N(String str) {
        return (Element) super.mo2069N(str);
    }

    /* renamed from: K */
    public String m2255K() {
        if (m2274A().length() > 0) {
            return "#" + m2274A();
        }
        StringBuilder sb = new StringBuilder(m2173w().replace(':', '|'));
        String a = C21201c.m2520a(m2216aa(), ".");
        if (a.length() > 0) {
            sb.append('.');
            sb.append(a);
        }
        if (mo2056ai() == null || (mo2056ai() instanceof Document)) {
            return sb.toString();
        }
        sb.insert(0, " > ");
        if (mo2056ai().m2185k(sb.toString()).size() > 1) {
            sb.append(String.format(":nth-child(%d)", Integer.valueOf(m2245R() + 1)));
        }
        return mo2056ai().m2255K() + sb.toString();
    }

    /* renamed from: L */
    public Elements m2253L() {
        if (this.f65950e == null) {
            return new Elements(0);
        }
        List<Element> b = mo2056ai().m2210b();
        Elements elements = new Elements(b.size() - 1);
        for (Element element : b) {
            if (element != this) {
                elements.add(element);
            }
        }
        return elements;
    }

    /* renamed from: M */
    public Element m2251M() {
        if (this.f65950e == null) {
            return null;
        }
        List<Element> b = mo2056ai().m2210b();
        int a = m2223a(this, b) + 1;
        if (b.size() > a) {
            return b.get(a);
        }
        return null;
    }

    /* renamed from: N */
    public Elements m2249N() {
        return m2217a(true);
    }

    /* renamed from: O */
    public Element m2248O() {
        List<Element> b;
        int a;
        if (this.f65950e != null && (a = m2223a(this, (b = mo2056ai().m2210b()))) > 0) {
            return b.get(a - 1);
        }
        return null;
    }

    /* renamed from: P */
    public Elements m2247P() {
        return m2217a(false);
    }

    /* renamed from: a */
    private Elements m2217a(boolean z) {
        Elements elements = new Elements();
        if (this.f65950e == null) {
            return elements;
        }
        elements.add(this);
        return z ? elements.nextAll() : elements.prevAll();
    }

    /* renamed from: Q */
    public Element m2246Q() {
        List<Element> b = mo2056ai().m2210b();
        if (b.size() > 1) {
            return b.get(0);
        }
        return null;
    }

    /* renamed from: R */
    public int m2245R() {
        if (mo2056ai() == null) {
            return 0;
        }
        return m2223a(this, mo2056ai().m2210b());
    }

    /* renamed from: S */
    public Element m2244S() {
        List<Element> b = mo2056ai().m2210b();
        if (b.size() > 1) {
            return b.get(b.size() - 1);
        }
        return null;
    }

    /* renamed from: a */
    private static <E extends Element> int m2223a(Element element, List<E> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (list.get(i) == element) {
                return i;
            }
        }
        return 0;
    }

    /* renamed from: x */
    public Elements m2170x(String str) {
        C21220c.m2335a(str);
        return C21357a.m1688a(new AbstractC21363c.C21374aj(C21200b.m2529b(str)), this);
    }

    /* renamed from: y */
    public Element m2168y(String str) {
        C21220c.m2335a(str);
        Elements a = C21357a.m1688a(new AbstractC21363c.C21390p(str), this);
        if (a.size() > 0) {
            return a.get(0);
        }
        return null;
    }

    /* renamed from: z */
    public Elements m2166z(String str) {
        C21220c.m2335a(str);
        return C21357a.m1688a(new AbstractC21363c.C21385k(str), this);
    }

    /* renamed from: A */
    public Elements m2273A(String str) {
        C21220c.m2335a(str);
        return C21357a.m1688a(new AbstractC21363c.C21376b(str.trim()), this);
    }

    /* renamed from: B */
    public Elements m2271B(String str) {
        C21220c.m2335a(str);
        return C21357a.m1688a(new AbstractC21363c.C21378d(str.trim()), this);
    }

    /* renamed from: c */
    public Elements m2200c(String str, String str2) {
        return C21357a.m1688a(new AbstractC21363c.C21379e(str, str2), this);
    }

    /* renamed from: d */
    public Elements m2196d(String str, String str2) {
        return C21357a.m1688a(new AbstractC21363c.C21383i(str, str2), this);
    }

    /* renamed from: e */
    public Elements m2193e(String str, String str2) {
        return C21357a.m1688a(new AbstractC21363c.C21384j(str, str2), this);
    }

    /* renamed from: f */
    public Elements m2191f(String str, String str2) {
        return C21357a.m1688a(new AbstractC21363c.C21381g(str, str2), this);
    }

    /* renamed from: g */
    public Elements m2189g(String str, String str2) {
        return C21357a.m1688a(new AbstractC21363c.C21380f(str, str2), this);
    }

    /* renamed from: a */
    public Elements m2233a(String str, Pattern pattern) {
        return C21357a.m1688a(new AbstractC21363c.C21382h(str, pattern), this);
    }

    /* renamed from: h */
    public Elements m2187h(String str, String str2) {
        try {
            return m2233a(str, Pattern.compile(str2));
        } catch (PatternSyntaxException e) {
            throw new IllegalArgumentException("Pattern syntax error: " + str2, e);
        }
    }

    /* renamed from: b */
    public Elements m2209b(int i) {
        return C21357a.m1688a(new AbstractC21363c.C21394t(i), this);
    }

    /* renamed from: c */
    public Elements m2201c(int i) {
        return C21357a.m1688a(new AbstractC21363c.C21393s(i), this);
    }

    /* renamed from: d */
    public Elements m2197d(int i) {
        return C21357a.m1688a(new AbstractC21363c.C21391q(i), this);
    }

    /* renamed from: C */
    public Elements m2269C(String str) {
        return C21357a.m1688a(new AbstractC21363c.C21388n(str), this);
    }

    /* renamed from: D */
    public Elements m2267D(String str) {
        return C21357a.m1688a(new AbstractC21363c.C21387m(str), this);
    }

    /* renamed from: a */
    public Elements m2228a(Pattern pattern) {
        return C21357a.m1688a(new AbstractC21363c.C21372ah(pattern), this);
    }

    /* renamed from: E */
    public Elements m2265E(String str) {
        try {
            return m2228a(Pattern.compile(str));
        } catch (PatternSyntaxException e) {
            throw new IllegalArgumentException("Pattern syntax error: " + str, e);
        }
    }

    /* renamed from: b */
    public Elements m2206b(Pattern pattern) {
        return C21357a.m1688a(new AbstractC21363c.C21373ai(pattern), this);
    }

    /* renamed from: F */
    public Elements m2263F(String str) {
        try {
            return m2206b(Pattern.compile(str));
        } catch (PatternSyntaxException e) {
            throw new IllegalArgumentException("Pattern syntax error: " + str, e);
        }
    }

    /* renamed from: T */
    public Elements m2243T() {
        return C21357a.m1688a(new AbstractC21363c.C21364a(), this);
    }

    /* renamed from: U */
    public String m2242U() {
        final StringBuilder a = C21201c.m2528a();
        C21401d.m1675a(new AbstractC21402e() { // from class: org.jsoup.nodes.Element.1
            @Override // org.jsoup.select.AbstractC21402e
            /* renamed from: a */
            public void mo1673a(AbstractC21239j jVar, int i) {
                if (jVar instanceof C21243m) {
                    Element.m2207b(a, (C21243m) jVar);
                } else if (jVar instanceof Element) {
                    Element element = (Element) jVar;
                    if (a.length() <= 0) {
                        return;
                    }
                    if ((element.m2167z() || element.f65900h.m1790a().equals(C6639b.f21511g)) && !C21243m.m2019a(a)) {
                        a.append(' ');
                    }
                }
            }

            @Override // org.jsoup.select.AbstractC21402e
            /* renamed from: b */
            public void mo1672b(AbstractC21239j jVar, int i) {
                if ((jVar instanceof Element) && ((Element) jVar).m2167z() && (jVar.m2045at() instanceof C21243m) && !C21243m.m2019a(a)) {
                    a.append(' ');
                }
            }
        }, this);
        return C21201c.m2523a(a).trim();
    }

    /* renamed from: V */
    public String m2241V() {
        final StringBuilder a = C21201c.m2528a();
        C21401d.m1675a(new AbstractC21402e() { // from class: org.jsoup.nodes.Element.2
            @Override // org.jsoup.select.AbstractC21402e
            /* renamed from: b */
            public void mo1672b(AbstractC21239j jVar, int i) {
            }

            @Override // org.jsoup.select.AbstractC21402e
            /* renamed from: a */
            public void mo1673a(AbstractC21239j jVar, int i) {
                if (jVar instanceof C21243m) {
                    a.append(((C21243m) jVar).m2016f());
                }
            }
        }, this);
        return C21201c.m2523a(a);
    }

    /* renamed from: W */
    public String m2240W() {
        StringBuilder a = C21201c.m2528a();
        m2231a(a);
        return C21201c.m2523a(a).trim();
    }

    /* renamed from: a */
    private void m2231a(StringBuilder sb) {
        for (AbstractC21239j jVar : this.f65899a) {
            if (jVar instanceof C21243m) {
                m2207b(sb, (C21243m) jVar);
            } else if (jVar instanceof Element) {
                m2224a((Element) jVar, sb);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m2207b(StringBuilder sb, C21243m mVar) {
        String f = mVar.m2016f();
        if (m2192e(mVar.f65950e) || (mVar instanceof C21232c)) {
            sb.append(f);
        } else {
            C21201c.m2522a(sb, f, C21243m.m2019a(sb));
        }
    }

    /* renamed from: a */
    private static void m2224a(Element element, StringBuilder sb) {
        if (element.f65900h.m1790a().equals(C6639b.f21511g) && !C21243m.m2019a(sb)) {
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static boolean m2192e(AbstractC21239j jVar) {
        if (jVar instanceof Element) {
            Element element = (Element) jVar;
            int i = 0;
            while (!element.f65900h.m1778i()) {
                element = element.mo2056ai();
                i++;
                if (i < 6) {
                    if (element == null) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: h */
    public Element mo2188h(String str) {
        C21220c.m2337a((Object) str);
        mo1998g();
        m2221a((AbstractC21239j) new C21243m(str));
        return this;
    }

    /* renamed from: X */
    public boolean m2239X() {
        for (AbstractC21239j jVar : this.f65899a) {
            if (jVar instanceof C21243m) {
                if (!((C21243m) jVar).m2012k()) {
                    return true;
                }
            } else if ((jVar instanceof Element) && ((Element) jVar).m2239X()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: Y */
    public String m2238Y() {
        StringBuilder a = C21201c.m2528a();
        for (AbstractC21239j jVar : this.f65899a) {
            if (jVar instanceof C21234e) {
                a.append(((C21234e) jVar).m2089b());
            } else if (jVar instanceof C21233d) {
                a.append(((C21233d) jVar).m2094b());
            } else if (jVar instanceof Element) {
                a.append(((Element) jVar).m2238Y());
            } else if (jVar instanceof C21232c) {
                a.append(((C21232c) jVar).m2016f());
            }
        }
        return C21201c.m2523a(a);
    }

    /* renamed from: Z */
    public String m2237Z() {
        return mo1999e(XHTML.ATTR.CLASS).trim();
    }

    /* renamed from: aa */
    public Set<String> m2216aa() {
        LinkedHashSet linkedHashSet = new LinkedHashSet(Arrays.asList(f65897c.split(m2237Z())));
        linkedHashSet.remove("");
        return linkedHashSet;
    }

    /* renamed from: a */
    public Element m2229a(Set<String> set) {
        C21220c.m2337a(set);
        if (set.isEmpty()) {
            mo2024v().m2113e(XHTML.ATTR.CLASS);
        } else {
            mo2024v().m2121b(XHTML.ATTR.CLASS, C21201c.m2520a(set, ConstantUtils.PLACEHOLDER_STR_ONE));
        }
        return this;
    }

    /* renamed from: G */
    public boolean m2262G(String str) {
        if (!mo2025u()) {
            return false;
        }
        String d = this.f65902j.m2115d(XHTML.ATTR.CLASS);
        int length = d.length();
        int length2 = str.length();
        if (length != 0 && length >= length2) {
            if (length == length2) {
                return str.equalsIgnoreCase(d);
            }
            boolean z = false;
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                if (Character.isWhitespace(d.charAt(i2))) {
                    if (!z) {
                        continue;
                    } else if (i2 - i == length2 && d.regionMatches(true, i, str, 0, length2)) {
                        return true;
                    } else {
                        z = false;
                    }
                } else if (!z) {
                    i = i2;
                    z = true;
                }
            }
            if (z && length - i == length2) {
                return d.regionMatches(true, i, str, 0, length2);
            }
        }
        return false;
    }

    /* renamed from: H */
    public Element m2260H(String str) {
        C21220c.m2337a((Object) str);
        Set<String> aa = m2216aa();
        aa.add(str);
        m2229a(aa);
        return this;
    }

    /* renamed from: I */
    public Element m2258I(String str) {
        C21220c.m2337a((Object) str);
        Set<String> aa = m2216aa();
        aa.remove(str);
        m2229a(aa);
        return this;
    }

    /* renamed from: J */
    public Element m2256J(String str) {
        C21220c.m2337a((Object) str);
        Set<String> aa = m2216aa();
        if (aa.contains(str)) {
            aa.remove(str);
        } else {
            aa.add(str);
        }
        m2229a(aa);
        return this;
    }

    /* renamed from: ab */
    public String m2215ab() {
        if (m2171x().equals("textarea")) {
            return m2242U();
        }
        return mo1999e("value");
    }

    /* renamed from: K */
    public Element m2254K(String str) {
        if (m2171x().equals("textarea")) {
            mo2188h(str);
        } else {
            mo2008a("value", str);
        }
        return this;
    }

    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: a */
    void mo2010a(Appendable appendable, int i, Document.OutputSettings outputSettings) throws IOException {
        if (outputSettings.m2278f() && m2227a(outputSettings) && !m2205b(outputSettings)) {
            if (!(appendable instanceof StringBuilder)) {
                m2038c(appendable, i, outputSettings);
            } else if (((StringBuilder) appendable).length() > 0) {
                m2038c(appendable, i, outputSettings);
            }
        }
        appendable.append(C19749ac.f60354d).append(m2173w());
        C21227b bVar = this.f65902j;
        if (bVar != null) {
            bVar.m2134a(appendable, outputSettings);
        }
        if (!this.f65899a.isEmpty() || !this.f65900h.m1780g()) {
            appendable.append(C19749ac.f60355e);
        } else if (outputSettings.m2279e() != Document.OutputSettings.Syntax.html || !this.f65900h.m1781f()) {
            appendable.append(" />");
        } else {
            appendable.append(C19749ac.f60355e);
        }
    }

    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: b */
    void mo2006b(Appendable appendable, int i, Document.OutputSettings outputSettings) throws IOException {
        if (!this.f65899a.isEmpty() || !this.f65900h.m1780g()) {
            if (outputSettings.m2278f() && !this.f65899a.isEmpty() && (this.f65900h.m1783d() || (outputSettings.m2277g() && (this.f65899a.size() > 1 || (this.f65899a.size() == 1 && !(this.f65899a.get(0) instanceof C21243m)))))) {
                m2038c(appendable, i, outputSettings);
            }
            appendable.append("</").append(m2173w()).append(C19749ac.f60355e);
        }
    }

    /* renamed from: ac */
    public String m2214ac() {
        StringBuilder a = C21201c.m2528a();
        mo2063a((Element) a);
        String a2 = C21201c.m2523a(a);
        return C21241k.m2023a(this).m2278f() ? a2.trim() : a2;
    }

    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: a */
    public <T extends Appendable> T mo2063a(T t) {
        int size = this.f65899a.size();
        for (int i = 0; i < size; i++) {
            this.f65899a.get(i).m2041b(t);
        }
        return t;
    }

    /* renamed from: L */
    public Element m2252L(String str) {
        mo1998g();
        m2177s(str);
        return this;
    }

    /* renamed from: s */
    public Element mo2000e() {
        return (Element) super.clone();
    }

    /* renamed from: ad */
    public Element mo2058ag() {
        C21351f fVar = this.f65900h;
        String i = mo1996i();
        C21227b bVar = this.f65902j;
        return new Element(fVar, i, bVar == null ? null : bVar.clone());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public Element mo2035g(AbstractC21239j jVar) {
        Element element = (Element) super.mo2035g(jVar);
        C21227b bVar = this.f65902j;
        element.f65902j = bVar != null ? bVar.clone() : null;
        element.f65899a = new NodeList(element, this.f65899a.size());
        element.f65899a.addAll(this.f65899a);
        element.m2066Q(mo1996i());
        return element;
    }

    /* renamed from: ae */
    public Element mo2055aj() {
        if (this.f65902j != null) {
            super.mo2055aj();
            this.f65902j = null;
        }
        return this;
    }

    /* renamed from: M */
    public Element mo2003c(String str) {
        return (Element) super.mo2003c(str);
    }

    /* renamed from: af */
    public Element mo2057ah() {
        return (Element) super.mo2057ah();
    }

    /* renamed from: a */
    public Element mo2039b(AbstractC21402e eVar) {
        return (Element) super.mo2039b(eVar);
    }

    /* renamed from: a */
    public Element mo2040b(NodeFilter nodeFilter) {
        return (Element) super.mo2040b(nodeFilter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class NodeList extends ChangeNotifyingArrayList<AbstractC21239j> {
        private final Element owner;

        NodeList(Element element, int i) {
            super(i);
            this.owner = element;
        }

        @Override // org.jsoup.helper.ChangeNotifyingArrayList
        public void onContentsChanged() {
            this.owner.mo2070G();
        }
    }

    /* renamed from: a */
    private boolean m2227a(Document.OutputSettings outputSettings) {
        return this.f65900h.m1783d() || (mo2056ai() != null && mo2056ai().m2169y().m1783d()) || outputSettings.m2277g();
    }

    /* renamed from: b */
    private boolean m2205b(Document.OutputSettings outputSettings) {
        return m2169y().m1782e() && !m2169y().m1781f() && mo2056ai().m2167z() && m2044au() != null && !outputSettings.m2277g();
    }
}
