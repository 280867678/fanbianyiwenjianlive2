package org.jsoup.parser;

import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import org.jsoup.helper.C21220c;
import org.jsoup.nodes.AbstractC21239j;
import org.jsoup.nodes.C21227b;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.parser.Token;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.jsoup.parser.i */
/* loaded from: classes.dex */
public abstract class AbstractC21354i {

    /* renamed from: a */
    private Token.C21277g f66108a = new Token.C21277g();

    /* renamed from: b */
    private Token.C21276f f66109b = new Token.C21276f();

    /* renamed from: j */
    protected C21350e f66110j;

    /* renamed from: k */
    C21346a f66111k;

    /* renamed from: l */
    C21353h f66112l;

    /* renamed from: m */
    protected Document f66113m;

    /* renamed from: n */
    protected ArrayList<Element> f66114n;

    /* renamed from: o */
    protected String f66115o;

    /* renamed from: p */
    protected Token f66116p;

    /* renamed from: q */
    protected C21349d f66117q;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract List<AbstractC21239j> mo1706a(String str, Element element, String str2, C21350e eVar);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract C21349d mo1711a();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public abstract boolean mo1698a(Token token);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo1709a(Reader reader, String str, C21350e eVar) {
        C21220c.m2336a(reader, "String input must not be null");
        C21220c.m2336a((Object) str, "BaseURI must not be null");
        this.f66113m = new Document(str);
        this.f66113m.m2308a(eVar);
        this.f66110j = eVar;
        this.f66117q = eVar.m1794d();
        this.f66111k = new C21346a(reader);
        this.f66116p = null;
        this.f66112l = new C21353h(this.f66111k, eVar.m1796c());
        this.f66114n = new ArrayList<>(32);
        this.f66115o = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public Document m1716b(Reader reader, String str, C21350e eVar) {
        mo1709a(reader, str, eVar);
        m1712z();
        this.f66111k.m1925a();
        this.f66111k = null;
        this.f66112l = null;
        this.f66114n = null;
        return this.f66113m;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: z */
    public void m1712z() {
        Token a;
        C21353h hVar = this.f66112l;
        Token.TokenType tokenType = Token.TokenType.EOF;
        do {
            a = hVar.m1743a();
            mo1698a(a);
            a.mo1946b();
        } while (a.f65997a != tokenType);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: l */
    public boolean m1715l(String str) {
        Token.C21277g gVar = this.f66108a;
        if (this.f66116p == gVar) {
            return mo1698a(new Token.C21277g().m1949a(str));
        }
        return mo1698a(gVar.mo1946b().m1949a(str));
    }

    /* renamed from: a */
    public boolean mo1705a(String str, C21227b bVar) {
        Token.C21277g gVar = this.f66108a;
        if (this.f66116p == gVar) {
            return mo1698a(new Token.C21277g().m1951a(str, bVar));
        }
        gVar.mo1946b();
        gVar.m1951a(str, bVar);
        return mo1698a(gVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: m */
    public boolean m1714m(String str) {
        Token token = this.f66116p;
        Token.C21276f fVar = this.f66109b;
        if (token == fVar) {
            return mo1698a(new Token.C21276f().m1949a(str));
        }
        return mo1698a(fVar.mo1946b().m1949a(str));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: A */
    public Element m1717A() {
        int size = this.f66114n.size();
        if (size > 0) {
            return this.f66114n.get(size - 1);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: n */
    public void m1713n(String str) {
        ParseErrorList c = this.f66110j.m1796c();
        if (c.canAddError()) {
            c.add(new C21348c(this.f66111k.m1917b(), str));
        }
    }
}
