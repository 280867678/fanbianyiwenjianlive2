package org.jsoup.nodes;

import com.google.android.exoplayer2.text.p214f.C6639b;
import com.p117c.p118a.p119a.C3819ag;
import com.tomatolive.library.utils.ConstantUtils;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import javax.xml.XMLConstants;
import javax.xml.transform.OutputKeys;
import org.jsoup.helper.C21220c;
import org.jsoup.nodes.Entities;
import org.jsoup.p588a.C21201c;
import org.jsoup.parser.C21349d;
import org.jsoup.parser.C21350e;
import org.jsoup.parser.C21351f;
import org.jsoup.select.Elements;

/* loaded from: classes.dex */
public class Document extends Element {

    /* renamed from: c */
    private C21350e f65882c;

    /* renamed from: h */
    private String f65884h;

    /* renamed from: b */
    private OutputSettings f65881b = new OutputSettings();

    /* renamed from: g */
    private QuirksMode f65883g = QuirksMode.noQuirks;

    /* renamed from: i */
    private boolean f65885i = false;

    /* loaded from: classes.dex */
    public enum QuirksMode {
        noQuirks,
        quirks,
        limitedQuirks
    }

    @Override // org.jsoup.nodes.Element, org.jsoup.nodes.AbstractC21239j
    /* renamed from: a */
    public String mo2011a() {
        return "#document";
    }

    public Document(String str) {
        super(C21351f.m1788a("#root", C21349d.f66060a), str);
        this.f65884h = str;
    }

    /* renamed from: a */
    public static Document m2314a(String str) {
        C21220c.m2337a((Object) str);
        Document document = new Document(str);
        document.f65882c = document.m2291r();
        Element o = document.m2181o("html");
        o.m2181o(C6639b.f21506b);
        o.m2181o(C6639b.f21507c);
        return document;
    }

    /* renamed from: b */
    public String m2305b() {
        return this.f65884h;
    }

    /* renamed from: c */
    public C21235f m2304c() {
        for (AbstractC21239j jVar : this.f65899a) {
            if (jVar instanceof C21235f) {
                return (C21235f) jVar;
            }
            if (!(jVar instanceof AbstractC21238i)) {
                return null;
            }
        }
        return null;
    }

    /* renamed from: d */
    public Element m2302d() {
        return m2312a(C6639b.f21506b, (AbstractC21239j) this);
    }

    /* renamed from: f */
    public Element m2301f() {
        return m2312a(C6639b.f21507c, (AbstractC21239j) this);
    }

    /* renamed from: j */
    public String m2298j() {
        Element first = m2170x("title").first();
        return first != null ? C21201c.m2513c(first.m2242U()).trim() : "";
    }

    /* renamed from: f */
    public void m2300f(String str) {
        C21220c.m2337a((Object) str);
        Element first = m2170x("title").first();
        if (first == null) {
            m2302d().m2181o("title").mo2188h(str);
        } else {
            first.mo2188h(str);
        }
    }

    /* renamed from: g */
    public Element m2299g(String str) {
        return new Element(C21351f.m1788a(str, C21349d.f66061b), mo1996i());
    }

    /* renamed from: k */
    public Document m2297k() {
        Element a = m2312a("html", (AbstractC21239j) this);
        if (a == null) {
            a = m2181o("html");
        }
        if (m2302d() == null) {
            a.m2180p(C6639b.f21506b);
        }
        if (m2301f() == null) {
            a.m2181o(C6639b.f21507c);
        }
        m2303c(m2302d());
        m2303c(a);
        m2303c((Element) this);
        m2313a(C6639b.f21506b, a);
        m2313a(C6639b.f21507c, a);
        m2306aw();
        return this;
    }

    /* renamed from: c */
    private void m2303c(Element element) {
        ArrayList arrayList = new ArrayList();
        for (AbstractC21239j jVar : element.f65899a) {
            if (jVar instanceof C21243m) {
                C21243m mVar = (C21243m) jVar;
                if (!mVar.m2012k()) {
                    arrayList.add(mVar);
                }
            }
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            AbstractC21239j jVar2 = (AbstractC21239j) arrayList.get(size);
            element.mo2031j(jVar2);
            m2301f().m2203b(new C21243m(ConstantUtils.PLACEHOLDER_STR_ONE));
            m2301f().m2203b(jVar2);
        }
    }

    /* renamed from: a */
    private void m2313a(String str, Element element) {
        Elements x = m2170x(str);
        Element first = x.first();
        if (x.size() > 1) {
            ArrayList<AbstractC21239j> arrayList = new ArrayList();
            for (int i = 1; i < x.size(); i++) {
                Element element2 = x.get(i);
                arrayList.addAll(element2.mo2026t());
                element2.m2048aq();
            }
            for (AbstractC21239j jVar : arrayList) {
                first.m2221a(jVar);
            }
        }
        if (!first.mo2056ai().equals(element)) {
            element.m2221a((AbstractC21239j) first);
        }
    }

    /* renamed from: a */
    private Element m2312a(String str, AbstractC21239j jVar) {
        if (jVar.mo2011a().equals(str)) {
            return (Element) jVar;
        }
        int h = jVar.mo1997h();
        for (int i = 0; i < h; i++) {
            Element a = m2312a(str, jVar.m2037e(i));
            if (a != null) {
                return a;
            }
        }
        return null;
    }

    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: l */
    public String mo2029l() {
        return super.m2214ac();
    }

    @Override // org.jsoup.nodes.Element
    /* renamed from: h */
    public Element mo2188h(String str) {
        m2301f().mo2188h(str);
        return this;
    }

    /* renamed from: a */
    public void m2311a(Charset charset) {
        m2307a(true);
        this.f65881b.m2287a(charset);
        m2306aw();
    }

    /* renamed from: m */
    public Charset m2296m() {
        return this.f65881b.m2283b();
    }

    /* renamed from: a */
    public void m2307a(boolean z) {
        this.f65885i = z;
    }

    /* renamed from: n */
    public boolean m2295n() {
        return this.f65885i;
    }

    /* renamed from: o */
    public Document mo2075s() {
        Document document = (Document) super.mo2000e();
        document.f65881b = this.f65881b.clone();
        return document;
    }

    /* renamed from: aw */
    private void m2306aw() {
        if (this.f65885i) {
            OutputSettings.Syntax e = m2293p().m2279e();
            if (e == OutputSettings.Syntax.html) {
                Element first = m2185k("meta[charset]").first();
                if (first != null) {
                    first.mo2008a("charset", m2296m().displayName());
                } else {
                    Element d = m2302d();
                    if (d != null) {
                        d.m2181o(C3819ag.f11223a).mo2008a("charset", m2296m().displayName());
                    }
                }
                m2185k("meta[name=charset]").remove();
            } else if (e == OutputSettings.Syntax.xml) {
                AbstractC21239j jVar = m2053al().get(0);
                if (jVar instanceof C21244n) {
                    C21244n nVar = (C21244n) jVar;
                    if (nVar.m2007b().equals(XMLConstants.XML_NS_PREFIX)) {
                        nVar.mo2008a(OutputKeys.ENCODING, m2296m().displayName());
                        if (nVar.mo1999e("version") != null) {
                            nVar.mo2008a("version", "1.0");
                            return;
                        }
                        return;
                    }
                    C21244n nVar2 = new C21244n(XMLConstants.XML_NS_PREFIX, false);
                    nVar2.mo2008a("version", "1.0");
                    nVar2.mo2008a(OutputKeys.ENCODING, m2296m().displayName());
                    m2203b(nVar2);
                    return;
                }
                C21244n nVar3 = new C21244n(XMLConstants.XML_NS_PREFIX, false);
                nVar3.mo2008a("version", "1.0");
                nVar3.mo2008a(OutputKeys.ENCODING, m2296m().displayName());
                m2203b(nVar3);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class OutputSettings implements Cloneable {

        /* renamed from: a */
        Entities.CoreCharset f65886a;

        /* renamed from: c */
        private Charset f65888c;

        /* renamed from: b */
        private Entities.EscapeMode f65887b = Entities.EscapeMode.base;

        /* renamed from: d */
        private ThreadLocal<CharsetEncoder> f65889d = new ThreadLocal<>();

        /* renamed from: e */
        private boolean f65890e = true;

        /* renamed from: f */
        private boolean f65891f = false;

        /* renamed from: g */
        private int f65892g = 1;

        /* renamed from: h */
        private Syntax f65893h = Syntax.html;

        /* loaded from: classes.dex */
        public enum Syntax {
            html,
            xml
        }

        public OutputSettings() {
            m2287a(Charset.forName("UTF8"));
        }

        /* renamed from: a */
        public Entities.EscapeMode m2290a() {
            return this.f65887b;
        }

        /* renamed from: a */
        public OutputSettings m2285a(Entities.EscapeMode escapeMode) {
            this.f65887b = escapeMode;
            return this;
        }

        /* renamed from: b */
        public Charset m2283b() {
            return this.f65888c;
        }

        /* renamed from: a */
        public OutputSettings m2287a(Charset charset) {
            this.f65888c = charset;
            return this;
        }

        /* renamed from: a */
        public OutputSettings m2288a(String str) {
            m2287a(Charset.forName(str));
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: c */
        public CharsetEncoder m2281c() {
            CharsetEncoder newEncoder = this.f65888c.newEncoder();
            this.f65889d.set(newEncoder);
            this.f65886a = Entities.CoreCharset.byName(newEncoder.charset().name());
            return newEncoder;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: d */
        public CharsetEncoder m2280d() {
            CharsetEncoder charsetEncoder = this.f65889d.get();
            return charsetEncoder != null ? charsetEncoder : m2281c();
        }

        /* renamed from: e */
        public Syntax m2279e() {
            return this.f65893h;
        }

        /* renamed from: a */
        public OutputSettings m2286a(Syntax syntax) {
            this.f65893h = syntax;
            return this;
        }

        /* renamed from: f */
        public boolean m2278f() {
            return this.f65890e;
        }

        /* renamed from: a */
        public OutputSettings m2284a(boolean z) {
            this.f65890e = z;
            return this;
        }

        /* renamed from: g */
        public boolean m2277g() {
            return this.f65891f;
        }

        /* renamed from: b */
        public OutputSettings m2282b(boolean z) {
            this.f65891f = z;
            return this;
        }

        /* renamed from: h */
        public int m2276h() {
            return this.f65892g;
        }

        /* renamed from: a */
        public OutputSettings m2289a(int i) {
            C21220c.m2333a(i >= 0);
            this.f65892g = i;
            return this;
        }

        /* renamed from: i */
        public OutputSettings clone() {
            try {
                OutputSettings outputSettings = (OutputSettings) super.clone();
                outputSettings.m2288a(this.f65888c.name());
                outputSettings.f65887b = Entities.EscapeMode.valueOf(this.f65887b.name());
                return outputSettings;
            } catch (CloneNotSupportedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* renamed from: p */
    public OutputSettings m2293p() {
        return this.f65881b;
    }

    /* renamed from: a */
    public Document m2310a(OutputSettings outputSettings) {
        C21220c.m2337a(outputSettings);
        this.f65881b = outputSettings;
        return this;
    }

    /* renamed from: q */
    public QuirksMode m2292q() {
        return this.f65883g;
    }

    /* renamed from: a */
    public Document m2309a(QuirksMode quirksMode) {
        this.f65883g = quirksMode;
        return this;
    }

    /* renamed from: r */
    public C21350e m2291r() {
        return this.f65882c;
    }

    /* renamed from: a */
    public Document m2308a(C21350e eVar) {
        this.f65882c = eVar;
        return this;
    }
}
