package org.jsoup.parser;

import java.io.Reader;
import java.io.StringReader;
import java.util.List;
import org.jsoup.nodes.AbstractC21239j;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

/* renamed from: org.jsoup.parser.e */
/* loaded from: classes.dex */
public class C21350e {

    /* renamed from: a */
    private AbstractC21354i f66064a;

    /* renamed from: b */
    private ParseErrorList f66065b = ParseErrorList.noTracking();

    /* renamed from: c */
    private C21349d f66066c;

    public C21350e(AbstractC21354i iVar) {
        this.f66064a = iVar;
        this.f66066c = iVar.mo1711a();
    }

    /* renamed from: a */
    public Document m1805a(String str, String str2) {
        return this.f66064a.m1716b(new StringReader(str), str2, this);
    }

    /* renamed from: a */
    public Document m1806a(Reader reader, String str) {
        return this.f66064a.m1716b(reader, str, this);
    }

    /* renamed from: a */
    public List<AbstractC21239j> m1804a(String str, Element element, String str2) {
        return this.f66064a.mo1706a(str, element, str2, this);
    }

    /* renamed from: a */
    public AbstractC21354i m1808a() {
        return this.f66064a;
    }

    /* renamed from: a */
    public C21350e m1800a(AbstractC21354i iVar) {
        this.f66064a = iVar;
        iVar.f66110j = this;
        return this;
    }

    /* renamed from: b */
    public boolean m1799b() {
        return this.f66065b.getMaxSize() > 0;
    }

    /* renamed from: a */
    public C21350e m1807a(int i) {
        this.f66065b = i > 0 ? ParseErrorList.tracking(i) : ParseErrorList.noTracking();
        return this;
    }

    /* renamed from: c */
    public ParseErrorList m1796c() {
        return this.f66065b;
    }

    /* renamed from: a */
    public C21350e m1801a(C21349d dVar) {
        this.f66066c = dVar;
        return this;
    }

    /* renamed from: d */
    public C21349d m1794d() {
        return this.f66066c;
    }

    /* renamed from: b */
    public static Document m1798b(String str, String str2) {
        C21347b bVar = new C21347b();
        return bVar.m1716b(new StringReader(str), str2, new C21350e(bVar));
    }

    /* renamed from: b */
    public static List<AbstractC21239j> m1797b(String str, Element element, String str2) {
        C21347b bVar = new C21347b();
        return bVar.mo1706a(str, element, str2, new C21350e(bVar));
    }

    /* renamed from: a */
    public static List<AbstractC21239j> m1803a(String str, Element element, String str2, ParseErrorList parseErrorList) {
        C21347b bVar = new C21347b();
        C21350e eVar = new C21350e(bVar);
        eVar.f66065b = parseErrorList;
        return bVar.mo1706a(str, element, str2, eVar);
    }

    /* renamed from: c */
    public static List<AbstractC21239j> m1795c(String str, String str2) {
        C21355j jVar = new C21355j();
        return jVar.m1707a(str, str2, new C21350e(jVar));
    }

    /* renamed from: d */
    public static Document m1793d(String str, String str2) {
        Document a = Document.m2314a(str2);
        Element f = a.m2301f();
        List<AbstractC21239j> b = m1797b(str, f, str2);
        AbstractC21239j[] jVarArr = (AbstractC21239j[]) b.toArray(new AbstractC21239j[0]);
        for (int length = jVarArr.length - 1; length > 0; length--) {
            jVarArr[length].m2048aq();
        }
        for (AbstractC21239j jVar : jVarArr) {
            f.m2221a(jVar);
        }
        return a;
    }

    /* renamed from: a */
    public static String m1802a(String str, boolean z) {
        return new C21353h(new C21346a(str), ParseErrorList.noTracking()).m1731b(z);
    }

    /* renamed from: e */
    public static C21350e m1792e() {
        return new C21350e(new C21347b());
    }

    /* renamed from: f */
    public static C21350e m1791f() {
        return new C21350e(new C21355j());
    }
}
