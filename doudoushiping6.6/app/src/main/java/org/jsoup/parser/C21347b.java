package org.jsoup.parser;

import com.alipay.sdk.p078a.C2721c;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.p117c.p118a.p119a.C3819ag;
import com.tencent.tinker.loader.shareutil.SharePatchInfo;
import com.umeng.p412qq.handler.QQConstant;
import com.umeng.socialize.net.utils.C16443b;
import com.umeng.socialize.p421e.p425d.C16323b;
import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jsoup.helper.C21220c;
import org.jsoup.nodes.AbstractC21239j;
import org.jsoup.nodes.C21227b;
import org.jsoup.nodes.C21232c;
import org.jsoup.nodes.C21233d;
import org.jsoup.nodes.C21234e;
import org.jsoup.nodes.C21237h;
import org.jsoup.nodes.C21243m;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.p588a.C21201c;
import org.jsoup.parser.Token;
import org.jsoup.select.Elements;

/* renamed from: org.jsoup.parser.b */
/* loaded from: classes.dex */
public class C21347b extends AbstractC21354i {

    /* renamed from: h */
    public static final int f66043h = 100;

    /* renamed from: A */
    private boolean f66045A;

    /* renamed from: B */
    private boolean f66046B;

    /* renamed from: C */
    private boolean f66047C;

    /* renamed from: D */
    private String[] f66048D = {null};

    /* renamed from: r */
    private HtmlTreeBuilderState f66049r;

    /* renamed from: s */
    private HtmlTreeBuilderState f66050s;

    /* renamed from: t */
    private boolean f66051t;

    /* renamed from: u */
    private Element f66052u;

    /* renamed from: v */
    private C21237h f66053v;

    /* renamed from: w */
    private Element f66054w;

    /* renamed from: x */
    private ArrayList<Element> f66055x;

    /* renamed from: y */
    private List<String> f66056y;

    /* renamed from: z */
    private Token.C21276f f66057z;

    /* renamed from: i */
    static final /* synthetic */ boolean f66044i = !C21347b.class.desiredAssertionStatus();

    /* renamed from: a */
    static final String[] f66036a = {"applet", "caption", "html", "marquee", "object", "table", "td", "th"};

    /* renamed from: b */
    static final String[] f66037b = {"ol", "ul"};

    /* renamed from: c */
    static final String[] f66038c = {"button"};

    /* renamed from: d */
    static final String[] f66039d = {"html", "table"};

    /* renamed from: e */
    static final String[] f66040e = {"optgroup", "option"};

    /* renamed from: f */
    static final String[] f66041f = {"dd", C16443b.f51501m, "li", "optgroup", "option", "p", "rp", "rt"};

    /* renamed from: g */
    static final String[] f66042g = {"address", "applet", "area", "article", "aside", "base", "basefont", "bgsound", "blockquote", C6639b.f21507c, C6639b.f21511g, "button", "caption", C6639b.f21501J, "col", "colgroup", "command", "dd", "details", SharePatchInfo.OAT_DIR, C6639b.f21508d, "dl", C16443b.f51501m, "embed", "fieldset", "figcaption", "figure", "footer", C2721c.f5373c, "frame", "frameset", "h1", "h2", "h3", "h4", "h5", "h6", C6639b.f21506b, "header", "hgroup", "hr", "html", "iframe", C16323b.f50959s, "input", "isindex", "li", "link", "listing", "marquee", "menu", C3819ag.f11223a, "nav", "noembed", "noframes", "noscript", "object", "ol", "p", "param", "plaintext", "pre", "script", "section", "select", C6639b.f21512h, QQConstant.f50556d, "table", "tbody", "td", "textarea", "tfoot", "th", "thead", "title", "tr", "ul", "wbr", "xmp"};

    @Override // org.jsoup.parser.AbstractC21354i
    /* renamed from: a */
    public /* bridge */ /* synthetic */ boolean mo1705a(String str, C21227b bVar) {
        return super.mo1705a(str, bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.jsoup.parser.AbstractC21354i
    /* renamed from: a */
    public C21349d mo1711a() {
        return C21349d.f66060a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.jsoup.parser.AbstractC21354i
    /* renamed from: a */
    public void mo1709a(Reader reader, String str, C21350e eVar) {
        super.mo1709a(reader, str, eVar);
        this.f66049r = HtmlTreeBuilderState.Initial;
        this.f66050s = null;
        this.f66051t = false;
        this.f66052u = null;
        this.f66053v = null;
        this.f66054w = null;
        this.f66055x = new ArrayList<>();
        this.f66056y = new ArrayList();
        this.f66057z = new Token.C21276f();
        this.f66045A = true;
        this.f66046B = false;
        this.f66047C = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.jsoup.parser.AbstractC21354i
    /* renamed from: a */
    public List<AbstractC21239j> mo1706a(String str, Element element, String str2, C21350e eVar) {
        Element element2;
        this.f66049r = HtmlTreeBuilderState.Initial;
        mo1709a(new StringReader(str), str2, eVar);
        this.f66054w = element;
        this.f66047C = true;
        if (element != null) {
            if (element.m2049ap() != null) {
                this.f66113m.m2309a(element.m2049ap().m2292q());
            }
            String x = element.m2171x();
            if (C21201c.m2524a(x, "title", "textarea")) {
                this.f66112l.m1738a(TokeniserState.Rcdata);
            } else if (C21201c.m2524a(x, "iframe", "noembed", "noframes", C6639b.f21512h, "xmp")) {
                this.f66112l.m1738a(TokeniserState.Rawtext);
            } else if (x.equals("script")) {
                this.f66112l.m1738a(TokeniserState.ScriptData);
            } else if (x.equals("noscript")) {
                this.f66112l.m1738a(TokeniserState.Data);
            } else if (x.equals("plaintext")) {
                this.f66112l.m1738a(TokeniserState.Data);
            } else {
                this.f66112l.m1738a(TokeniserState.Data);
            }
            element2 = new Element(C21351f.m1788a("html", this.f66117q), str2);
            this.f66113m.m2221a((AbstractC21239j) element2);
            this.f66114n.add(element2);
            m1827n();
            Elements D = element.m2268D();
            D.add(0, element);
            Iterator<Element> it2 = D.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Element next = it2.next();
                if (next instanceof C21237h) {
                    this.f66053v = (C21237h) next;
                    break;
                }
            }
        } else {
            element2 = null;
        }
        m1712z();
        if (element != null) {
            return element2.m2053al();
        }
        return this.f66113m.m2053al();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.jsoup.parser.AbstractC21354i
    /* renamed from: a */
    public boolean mo1698a(Token token) {
        this.f66116p = token;
        return this.f66049r.process(token, this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m1872a(Token token, HtmlTreeBuilderState htmlTreeBuilderState) {
        this.f66116p = token;
        return htmlTreeBuilderState.process(token, this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1877a(HtmlTreeBuilderState htmlTreeBuilderState) {
        this.f66049r = htmlTreeBuilderState;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public HtmlTreeBuilderState m1868b() {
        return this.f66049r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m1859c() {
        this.f66050s = this.f66049r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public HtmlTreeBuilderState m1854d() {
        return this.f66050s;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1871a(boolean z) {
        this.f66045A = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean m1850e() {
        return this.f66045A;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public Document m1847f() {
        return this.f66113m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public String m1844g() {
        return this.f66115o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1881a(Element element) {
        if (!this.f66051t) {
            String b = element.mo2005b("href");
            if (b.length() != 0) {
                this.f66115o = b;
                this.f66051t = true;
                this.f66113m.m2066Q(b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public boolean m1841h() {
        return this.f66047C;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m1863b(HtmlTreeBuilderState htmlTreeBuilderState) {
        if (this.f66110j.m1796c().canAddError()) {
            this.f66110j.m1796c().add(new C21348c(this.f66111k.m1917b(), "Unexpected token [%s] when in state [%s]", this.f66116p.m1976a(), htmlTreeBuilderState));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Element m1874a(Token.C21277g gVar) {
        if (gVar.f66011e != null && !gVar.f66011e.m2124b() && gVar.f66011e.m2126a(this.f66117q) > 0) {
            m1713n("Duplicate attribute");
        }
        if (gVar.m1935t()) {
            Element b = m1862b(gVar);
            this.f66114n.add(b);
            this.f66112l.m1738a(TokeniserState.Data);
            this.f66112l.m1739a(this.f66057z.mo1946b().m1949a(b.m2173w()));
            return b;
        }
        Element element = new Element(C21351f.m1788a(gVar.m1937r(), this.f66117q), null, this.f66117q.m1811a(gVar.f66011e));
        m1866b(element);
        return element;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Element m1886a(String str) {
        Element element = new Element(C21351f.m1788a(str, this.f66117q), null);
        m1866b(element);
        return element;
    }

    /* renamed from: b */
    void m1866b(Element element) {
        m1864b((AbstractC21239j) element);
        this.f66114n.add(element);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public Element m1862b(Token.C21277g gVar) {
        C21351f a = C21351f.m1788a(gVar.m1937r(), this.f66117q);
        Element element = new Element(a, null, this.f66117q.m1811a(gVar.f66011e));
        m1864b((AbstractC21239j) element);
        if (gVar.m1935t()) {
            if (!a.m1779h()) {
                a.m1775l();
            } else if (!a.m1781f()) {
                this.f66112l.m1733b("Tag cannot be self closing; not a void tag");
            }
        }
        return element;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C21237h m1873a(Token.C21277g gVar, boolean z) {
        C21237h hVar = new C21237h(C21351f.m1788a(gVar.m1937r(), this.f66117q), null, this.f66117q.m1811a(gVar.f66011e));
        m1879a(hVar);
        m1864b((AbstractC21239j) hVar);
        if (z) {
            this.f66114n.add(hVar);
        }
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1875a(Token.C21273c cVar) {
        m1864b(new C21233d(cVar.m1958o()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1876a(Token.C21272b bVar) {
        AbstractC21239j jVar;
        Element A = m1717A();
        if (A == null) {
            A = this.f66113m;
        }
        String x = A.m2171x();
        String o = bVar.m1961o();
        if (bVar.m1965l()) {
            jVar = new C21232c(o);
        } else if (x.equals("script") || x.equals(C6639b.f21512h)) {
            jVar = new C21234e(o);
        } else {
            jVar = new C21243m(o);
        }
        A.m2221a(jVar);
    }

    /* renamed from: b */
    private void m1864b(AbstractC21239j jVar) {
        C21237h hVar;
        if (this.f66114n.isEmpty()) {
            this.f66113m.m2221a(jVar);
        } else if (m1825p()) {
            m1878a(jVar);
        } else {
            m1717A().m2221a(jVar);
        }
        if (jVar instanceof Element) {
            Element element = (Element) jVar;
            if (element.m2169y().m1777j() && (hVar = this.f66053v) != null) {
                hVar.m2078c(element);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public Element m1838i() {
        return this.f66114n.remove(this.f66114n.size() - 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m1857c(Element element) {
        this.f66114n.add(element);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public ArrayList<Element> m1835j() {
        return this.f66114n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m1852d(Element element) {
        return m1883a(this.f66114n, element);
    }

    /* renamed from: a */
    private boolean m1883a(ArrayList<Element> arrayList, Element element) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == element) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public Element m1867b(String str) {
        for (int size = this.f66114n.size() - 1; size >= 0; size--) {
            Element element = this.f66114n.get(size);
            if (element.m2171x().equals(str)) {
                return element;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean m1848e(Element element) {
        for (int size = this.f66114n.size() - 1; size >= 0; size--) {
            if (this.f66114n.get(size) == element) {
                this.f66114n.remove(size);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public Element m1858c(String str) {
        for (int size = this.f66114n.size() - 1; size >= 0; size--) {
            Element element = this.f66114n.get(size);
            this.f66114n.remove(size);
            if (element.m2171x().equals(str)) {
                return element;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1870a(String... strArr) {
        for (int size = this.f66114n.size() - 1; size >= 0; size--) {
            this.f66114n.remove(size);
            if (C21201c.m2515b(this.f66114n.get(size).m2171x(), strArr)) {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m1853d(String str) {
        for (int size = this.f66114n.size() - 1; size >= 0 && !this.f66114n.get(size).m2171x().equals(str); size--) {
            this.f66114n.remove(size);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public void m1832k() {
        m1855c("table");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public void m1829l() {
        m1855c("tbody", "tfoot", "thead", "template");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public void m1828m() {
        m1855c("tr", "template");
    }

    /* renamed from: c */
    private void m1855c(String... strArr) {
        for (int size = this.f66114n.size() - 1; size >= 0; size--) {
            Element element = this.f66114n.get(size);
            if (!C21201c.m2524a(element.m2171x(), strArr) && !element.m2171x().equals("html")) {
                this.f66114n.remove(size);
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public Element m1845f(Element element) {
        if (f66044i || m1852d(element)) {
            for (int size = this.f66114n.size() - 1; size >= 0; size--) {
                if (this.f66114n.get(size) == element) {
                    return this.f66114n.get(size - 1);
                }
            }
            return null;
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1880a(Element element, Element element2) {
        int lastIndexOf = this.f66114n.lastIndexOf(element);
        C21220c.m2333a(lastIndexOf != -1);
        this.f66114n.add(lastIndexOf + 1, element2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m1865b(Element element, Element element2) {
        m1882a(this.f66114n, element, element2);
    }

    /* renamed from: a */
    private void m1882a(ArrayList<Element> arrayList, Element element, Element element2) {
        int lastIndexOf = arrayList.lastIndexOf(element);
        C21220c.m2333a(lastIndexOf != -1);
        arrayList.set(lastIndexOf, element2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public void m1827n() {
        boolean z = false;
        for (int size = this.f66114n.size() - 1; size >= 0; size--) {
            Element element = this.f66114n.get(size);
            if (size == 0) {
                element = this.f66054w;
                z = true;
            }
            String x = element.m2171x();
            if ("select".equals(x)) {
                m1877a(HtmlTreeBuilderState.InSelect);
                return;
            } else if ("td".equals(x) || ("th".equals(x) && !z)) {
                m1877a(HtmlTreeBuilderState.InCell);
                return;
            } else if ("tr".equals(x)) {
                m1877a(HtmlTreeBuilderState.InRow);
                return;
            } else if ("tbody".equals(x) || "thead".equals(x) || "tfoot".equals(x)) {
                m1877a(HtmlTreeBuilderState.InTableBody);
                return;
            } else if ("caption".equals(x)) {
                m1877a(HtmlTreeBuilderState.InCaption);
                return;
            } else if ("colgroup".equals(x)) {
                m1877a(HtmlTreeBuilderState.InColumnGroup);
                return;
            } else if ("table".equals(x)) {
                m1877a(HtmlTreeBuilderState.InTable);
                return;
            } else if (C6639b.f21506b.equals(x)) {
                m1877a(HtmlTreeBuilderState.InBody);
                return;
            } else if (C6639b.f21507c.equals(x)) {
                m1877a(HtmlTreeBuilderState.InBody);
                return;
            } else if ("frameset".equals(x)) {
                m1877a(HtmlTreeBuilderState.InFrameset);
                return;
            } else if ("html".equals(x)) {
                m1877a(HtmlTreeBuilderState.BeforeHead);
                return;
            } else if (z) {
                m1877a(HtmlTreeBuilderState.InBody);
                return;
            }
        }
    }

    /* renamed from: a */
    private boolean m1884a(String str, String[] strArr, String[] strArr2) {
        String[] strArr3 = this.f66048D;
        strArr3[0] = str;
        return m1869a(strArr3, strArr, strArr2);
    }

    /* renamed from: a */
    private boolean m1869a(String[] strArr, String[] strArr2, String[] strArr3) {
        int size = this.f66114n.size() - 1;
        int i = size > 100 ? size - 100 : 0;
        while (size >= i) {
            String x = this.f66114n.get(size).m2171x();
            if (C21201c.m2515b(x, strArr)) {
                return true;
            }
            if (C21201c.m2515b(x, strArr2)) {
                return false;
            }
            if (strArr3 != null && C21201c.m2515b(x, strArr3)) {
                return false;
            }
            size--;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m1860b(String[] strArr) {
        return m1869a(strArr, f66036a, (String[]) null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean m1849e(String str) {
        return m1885a(str, (String[]) null);
    }

    /* renamed from: a */
    boolean m1885a(String str, String[] strArr) {
        return m1884a(str, f66036a, strArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public boolean m1846f(String str) {
        return m1885a(str, f66037b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public boolean m1843g(String str) {
        return m1885a(str, f66038c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public boolean m1840h(String str) {
        return m1884a(str, f66039d, (String[]) null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public boolean m1837i(String str) {
        for (int size = this.f66114n.size() - 1; size >= 0; size--) {
            String x = this.f66114n.get(size).m2171x();
            if (x.equals(str)) {
                return true;
            }
            if (!C21201c.m2515b(x, f66040e)) {
                return false;
            }
        }
        C21220c.m2326c("Should not be reachable");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void m1842g(Element element) {
        this.f66052u = element;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public Element m1826o() {
        return this.f66052u;
    }

    /* renamed from: p */
    boolean m1825p() {
        return this.f66046B;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m1861b(boolean z) {
        this.f66046B = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: q */
    public C21237h m1824q() {
        return this.f66053v;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1879a(C21237h hVar) {
        this.f66053v = hVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public void m1823r() {
        this.f66056y = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public List<String> m1822s() {
        return this.f66056y;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public void m1834j(String str) {
        while (str != null && !m1717A().m2171x().equals(str) && C21201c.m2515b(m1717A().m2171x(), f66041f)) {
            m1838i();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: t */
    public void m1821t() {
        m1834j((String) null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public boolean m1839h(Element element) {
        return C21201c.m2515b(element.m2171x(), f66042g);
    }

    /* renamed from: u */
    Element m1820u() {
        if (this.f66055x.size() <= 0) {
            return null;
        }
        ArrayList<Element> arrayList = this.f66055x;
        return arrayList.get(arrayList.size() - 1);
    }

    /* renamed from: v */
    Element m1819v() {
        int size = this.f66055x.size();
        if (size > 0) {
            return this.f66055x.remove(size - 1);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public void m1836i(Element element) {
        int size = this.f66055x.size() - 1;
        int i = 0;
        while (true) {
            if (size >= 0) {
                Element element2 = this.f66055x.get(size);
                if (element2 == null) {
                    break;
                }
                if (m1851d(element, element2)) {
                    i++;
                }
                if (i == 3) {
                    this.f66055x.remove(size);
                    break;
                }
                size--;
            } else {
                break;
            }
        }
        this.f66055x.add(element);
    }

    /* renamed from: d */
    private boolean m1851d(Element element, Element element2) {
        return element.m2171x().equals(element2.m2171x()) && element.mo2024v().equals(element2.mo2024v());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m1818w() {
        /*
            r7 = this;
            org.jsoup.nodes.Element r0 = r7.m1820u()
            if (r0 == 0) goto L58
            boolean r1 = r7.m1852d(r0)
            if (r1 == 0) goto Ld
            goto L58
        Ld:
            java.util.ArrayList<org.jsoup.nodes.Element> r1 = r7.f66055x
            int r1 = r1.size()
            r2 = 1
            int r1 = r1 - r2
            r3 = r0
            r0 = r1
        L17:
            r4 = 0
            if (r0 != 0) goto L1b
            goto L2e
        L1b:
            java.util.ArrayList<org.jsoup.nodes.Element> r3 = r7.f66055x
            int r0 = r0 + (-1)
            java.lang.Object r3 = r3.get(r0)
            org.jsoup.nodes.Element r3 = (org.jsoup.nodes.Element) r3
            if (r3 == 0) goto L2d
            boolean r5 = r7.m1852d(r3)
            if (r5 == 0) goto L17
        L2d:
            r2 = 0
        L2e:
            if (r2 != 0) goto L3b
            java.util.ArrayList<org.jsoup.nodes.Element> r2 = r7.f66055x
            int r0 = r0 + 1
            java.lang.Object r2 = r2.get(r0)
            org.jsoup.nodes.Element r2 = (org.jsoup.nodes.Element) r2
            r3 = r2
        L3b:
            org.jsoup.helper.C21220c.m2337a(r3)
            java.lang.String r2 = r3.m2171x()
            org.jsoup.nodes.Element r2 = r7.m1886a(r2)
            org.jsoup.nodes.b r5 = r2.mo2024v()
            org.jsoup.nodes.b r6 = r3.mo2024v()
            r5.m2129a(r6)
            java.util.ArrayList<org.jsoup.nodes.Element> r5 = r7.f66055x
            r5.set(r0, r2)
            if (r0 != r1) goto L2d
        L58:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.C21347b.m1818w():void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: x */
    public void m1817x() {
        while (!this.f66055x.isEmpty() && m1819v() != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public void m1833j(Element element) {
        for (int size = this.f66055x.size() - 1; size >= 0; size--) {
            if (this.f66055x.get(size) == element) {
                this.f66055x.remove(size);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public boolean m1830k(Element element) {
        return m1883a(this.f66055x, element);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public Element m1831k(String str) {
        for (int size = this.f66055x.size() - 1; size >= 0; size--) {
            Element element = this.f66055x.get(size);
            if (element == null) {
                return null;
            }
            if (element.m2171x().equals(str)) {
                return element;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m1856c(Element element, Element element2) {
        m1882a(this.f66055x, element, element2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: y */
    public void m1816y() {
        this.f66055x.add(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1878a(AbstractC21239j jVar) {
        Element element;
        Element b = m1867b("table");
        boolean z = false;
        if (b == null) {
            element = this.f66114n.get(0);
        } else if (b.mo2056ai() != null) {
            element = b.mo2056ai();
            z = true;
        } else {
            element = m1845f(b);
        }
        if (z) {
            C21220c.m2337a(b);
            b.mo2032i(jVar);
            return;
        }
        element.m2221a(jVar);
    }

    public String toString() {
        return "TreeBuilder{currentToken=" + this.f66116p + ", state=" + this.f66049r + ", currentElement=" + m1717A() + '}';
    }
}
