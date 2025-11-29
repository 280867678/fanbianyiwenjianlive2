package org.jsoup.parser;

import java.io.Reader;
import java.io.StringReader;
import java.util.List;
import org.jsoup.helper.C21220c;
import org.jsoup.nodes.AbstractC21239j;
import org.jsoup.nodes.C21227b;
import org.jsoup.nodes.C21232c;
import org.jsoup.nodes.C21233d;
import org.jsoup.nodes.C21235f;
import org.jsoup.nodes.C21243m;
import org.jsoup.nodes.C21244n;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.parser.Token;

/* renamed from: org.jsoup.parser.j */
/* loaded from: classes.dex */
public class C21355j extends AbstractC21354i {
    @Override // org.jsoup.parser.AbstractC21354i
    /* renamed from: a */
    public /* bridge */ /* synthetic */ boolean mo1705a(String str, C21227b bVar) {
        return super.mo1705a(str, bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.jsoup.parser.AbstractC21354i
    /* renamed from: a */
    public C21349d mo1711a() {
        return C21349d.f66061b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.jsoup.parser.AbstractC21354i
    /* renamed from: a */
    public void mo1709a(Reader reader, String str, C21350e eVar) {
        super.mo1709a(reader, str, eVar);
        this.f66114n.add(this.f66113m);
        this.f66113m.m2293p().m2286a(Document.OutputSettings.Syntax.xml);
    }

    /* renamed from: a */
    Document m1710a(Reader reader, String str) {
        return m1716b(reader, str, new C21350e(this));
    }

    /* renamed from: a */
    Document m1708a(String str, String str2) {
        return m1716b(new StringReader(str), str2, new C21350e(this));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.jsoup.parser.AbstractC21354i
    /* renamed from: a */
    public boolean mo1698a(Token token) {
        switch (token.f65997a) {
            case StartTag:
                m1699a(token.m1971f());
                return true;
            case EndTag:
                m1700a(token.m1969h());
                return true;
            case Comment:
                m1702a(token.m1967j());
                return true;
            case Character:
                m1703a(token.m1964m());
                return true;
            case Doctype:
                m1701a(token.m1973d());
                return true;
            case EOF:
                return true;
            default:
                C21220c.m2326c("Unexpected token type: " + token.f65997a);
                return true;
        }
    }

    /* renamed from: a */
    private void m1704a(AbstractC21239j jVar) {
        m1717A().m2221a(jVar);
    }

    /* renamed from: a */
    Element m1699a(Token.C21277g gVar) {
        C21351f a = C21351f.m1788a(gVar.m1937r(), this.f66117q);
        if (gVar.f66011e != null) {
            gVar.f66011e.m2126a(this.f66117q);
        }
        Element element = new Element(a, null, this.f66117q.m1811a(gVar.f66011e));
        m1704a(element);
        if (!gVar.m1935t()) {
            this.f66114n.add(element);
        } else if (!a.m1779h()) {
            a.m1775l();
        }
        return element;
    }

    /* renamed from: a */
    void m1702a(Token.C21273c cVar) {
        C21244n nVar;
        C21233d dVar = new C21233d(cVar.m1958o());
        if (!cVar.f66000b || !dVar.m2092d() || (nVar = dVar.m2091f()) == null) {
            nVar = dVar;
        }
        m1704a(nVar);
    }

    /* renamed from: a */
    void m1703a(Token.C21272b bVar) {
        String o = bVar.m1961o();
        m1704a(bVar.m1965l() ? new C21232c(o) : new C21243m(o));
    }

    /* renamed from: a */
    void m1701a(Token.C21274d dVar) {
        C21235f fVar = new C21235f(this.f66117q.m1812a(dVar.m1956o()), dVar.m1954q(), dVar.m1953r());
        fVar.m2086a(dVar.m1955p());
        m1704a(fVar);
    }

    /* renamed from: a */
    private void m1700a(Token.C21276f fVar) {
        Element element;
        String a = this.f66117q.m1812a(fVar.f66008b);
        int size = this.f66114n.size() - 1;
        while (true) {
            if (size < 0) {
                element = null;
                break;
            }
            element = this.f66114n.get(size);
            if (element.mo2011a().equals(a)) {
                break;
            }
            size--;
        }
        if (element != null) {
            for (int size2 = this.f66114n.size() - 1; size2 >= 0; size2--) {
                Element element2 = this.f66114n.get(size2);
                this.f66114n.remove(size2);
                if (element2 == element) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public List<AbstractC21239j> m1707a(String str, String str2, C21350e eVar) {
        mo1709a(new StringReader(str), str2, eVar);
        m1712z();
        return this.f66113m.m2053al();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.jsoup.parser.AbstractC21354i
    /* renamed from: a */
    public List<AbstractC21239j> mo1706a(String str, Element element, String str2, C21350e eVar) {
        return m1707a(str, str2, eVar);
    }
}
