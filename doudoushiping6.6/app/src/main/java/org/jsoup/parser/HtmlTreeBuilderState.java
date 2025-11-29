package org.jsoup.parser;

import com.alipay.sdk.p078a.C2721c;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.one.cucumber.p292ui.search.SearchItemFragment;
import com.p117c.p118a.p119a.C3819ag;
import com.tencent.tinker.loader.shareutil.SharePatchInfo;
import com.umeng.commonsdk.proguard.C16041ao;
import com.umeng.p412qq.handler.QQConstant;
import com.umeng.socialize.net.utils.C16443b;
import com.umeng.socialize.p421e.p425d.C16323b;
import io.fabric.sdk.android.services.settings.C17720u;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.text.C19749ac;
import org.jsoup.nodes.AbstractC21239j;
import org.jsoup.nodes.C21226a;
import org.jsoup.nodes.C21227b;
import org.jsoup.nodes.C21235f;
import org.jsoup.nodes.C21237h;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.p588a.C21201c;
import org.jsoup.parser.Token;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public enum HtmlTreeBuilderState {
    Initial { // from class: org.jsoup.parser.HtmlTreeBuilderState.1
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C21347b bVar) {
            if (HtmlTreeBuilderState.m1993a(token)) {
                return true;
            }
            if (token.m1968i()) {
                bVar.m1875a(token.m1967j());
            } else if (token.m1974c()) {
                Token.C21274d d = token.m1973d();
                C21235f fVar = new C21235f(bVar.f66117q.m1812a(d.m1956o()), d.m1954q(), d.m1953r());
                fVar.m2086a(d.m1955p());
                bVar.m1847f().m2221a((AbstractC21239j) fVar);
                if (d.m1952s()) {
                    bVar.m1847f().m2309a(Document.QuirksMode.quirks);
                }
                bVar.m1877a(BeforeHtml);
            } else {
                bVar.m1877a(BeforeHtml);
                return bVar.mo1698a(token);
            }
            return true;
        }
    },
    BeforeHtml { // from class: org.jsoup.parser.HtmlTreeBuilderState.2
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C21347b bVar) {
            if (token.m1974c()) {
                bVar.m1863b(this);
                return false;
            } else if (token.m1968i()) {
                bVar.m1875a(token.m1967j());
                return true;
            } else if (HtmlTreeBuilderState.m1993a(token)) {
                bVar.m1876a(token.m1964m());
                return true;
            } else if (token.m1972e() && token.m1971f().m1936s().equals("html")) {
                bVar.m1874a(token.m1971f());
                bVar.m1877a(BeforeHead);
                return true;
            } else if (token.m1970g() && C21201c.m2515b(token.m1969h().m1936s(), C21269a.f65974e)) {
                return m1983a(token, bVar);
            } else {
                if (!token.m1970g()) {
                    return m1983a(token, bVar);
                }
                bVar.m1863b(this);
                return false;
            }
        }

        /* renamed from: a */
        private boolean m1983a(Token token, C21347b bVar) {
            bVar.m1886a("html");
            bVar.m1877a(BeforeHead);
            return bVar.mo1698a(token);
        }
    },
    BeforeHead { // from class: org.jsoup.parser.HtmlTreeBuilderState.3
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C21347b bVar) {
            if (HtmlTreeBuilderState.m1993a(token)) {
                bVar.m1876a(token.m1964m());
                return true;
            } else if (token.m1968i()) {
                bVar.m1875a(token.m1967j());
                return true;
            } else if (token.m1974c()) {
                bVar.m1863b(this);
                return false;
            } else if (token.m1972e() && token.m1971f().m1936s().equals("html")) {
                return InBody.process(token, bVar);
            } else {
                if (token.m1972e() && token.m1971f().m1936s().equals(C6639b.f21506b)) {
                    bVar.m1842g(bVar.m1874a(token.m1971f()));
                    bVar.m1877a(InHead);
                    return true;
                } else if (token.m1970g() && C21201c.m2515b(token.m1969h().m1936s(), C21269a.f65974e)) {
                    bVar.m1715l(C6639b.f21506b);
                    return bVar.mo1698a(token);
                } else if (token.m1970g()) {
                    bVar.m1863b(this);
                    return false;
                } else {
                    bVar.m1715l(C6639b.f21506b);
                    return bVar.mo1698a(token);
                }
            }
        }
    },
    InHead { // from class: org.jsoup.parser.HtmlTreeBuilderState.4
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C21347b bVar) {
            if (HtmlTreeBuilderState.m1993a(token)) {
                bVar.m1876a(token.m1964m());
                return true;
            }
            int i = C2126124.f65957a[token.f65997a.ordinal()];
            if (i == 1) {
                bVar.m1875a(token.m1967j());
            } else if (i == 2) {
                bVar.m1863b(this);
                return false;
            } else if (i == 3) {
                Token.C21277g f = token.m1971f();
                String s = f.m1936s();
                if (s.equals("html")) {
                    return InBody.process(token, bVar);
                }
                if (C21201c.m2515b(s, C21269a.f65970a)) {
                    Element b = bVar.m1862b(f);
                    if (s.equals("base") && b.mo2001d("href")) {
                        bVar.m1881a(b);
                    }
                } else if (s.equals(C3819ag.f11223a)) {
                    bVar.m1862b(f);
                } else if (s.equals("title")) {
                    HtmlTreeBuilderState.m1994a(f, bVar);
                } else if (C21201c.m2515b(s, C21269a.f65971b)) {
                    HtmlTreeBuilderState.m1992b(f, bVar);
                } else if (s.equals("noscript")) {
                    bVar.m1874a(f);
                    bVar.m1877a(InHeadNoscript);
                } else if (s.equals("script")) {
                    bVar.f66112l.m1738a(TokeniserState.ScriptData);
                    bVar.m1859c();
                    bVar.m1877a(Text);
                    bVar.m1874a(f);
                } else if (!s.equals(C6639b.f21506b)) {
                    return m1982a(token, bVar);
                } else {
                    bVar.m1863b(this);
                    return false;
                }
            } else if (i != 4) {
                return m1982a(token, bVar);
            } else {
                String s2 = token.m1969h().m1936s();
                if (s2.equals(C6639b.f21506b)) {
                    bVar.m1838i();
                    bVar.m1877a(AfterHead);
                } else if (C21201c.m2515b(s2, C21269a.f65972c)) {
                    return m1982a(token, bVar);
                } else {
                    bVar.m1863b(this);
                    return false;
                }
            }
            return true;
        }

        /* renamed from: a */
        private boolean m1982a(Token token, AbstractC21354i iVar) {
            iVar.m1714m(C6639b.f21506b);
            return iVar.mo1698a(token);
        }
    },
    InHeadNoscript { // from class: org.jsoup.parser.HtmlTreeBuilderState.5
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C21347b bVar) {
            if (token.m1974c()) {
                bVar.m1863b(this);
                return true;
            } else if (token.m1972e() && token.m1971f().m1936s().equals("html")) {
                return bVar.m1872a(token, InBody);
            } else {
                if (token.m1970g() && token.m1969h().m1936s().equals("noscript")) {
                    bVar.m1838i();
                    bVar.m1877a(InHead);
                    return true;
                } else if (HtmlTreeBuilderState.m1993a(token) || token.m1968i() || (token.m1972e() && C21201c.m2515b(token.m1971f().m1936s(), C21269a.f65975f))) {
                    return bVar.m1872a(token, InHead);
                } else {
                    if (token.m1970g() && token.m1969h().m1936s().equals(C6639b.f21511g)) {
                        return m1981a(token, bVar);
                    }
                    if ((!token.m1972e() || !C21201c.m2515b(token.m1971f().m1936s(), C21269a.f65968K)) && !token.m1970g()) {
                        return m1981a(token, bVar);
                    }
                    bVar.m1863b(this);
                    return false;
                }
            }
        }

        /* renamed from: a */
        private boolean m1981a(Token token, C21347b bVar) {
            bVar.m1863b(this);
            bVar.m1876a(new Token.C21272b().m1962a(token.toString()));
            return true;
        }
    },
    AfterHead { // from class: org.jsoup.parser.HtmlTreeBuilderState.6
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C21347b bVar) {
            if (HtmlTreeBuilderState.m1993a(token)) {
                bVar.m1876a(token.m1964m());
                return true;
            } else if (token.m1968i()) {
                bVar.m1875a(token.m1967j());
                return true;
            } else if (token.m1974c()) {
                bVar.m1863b(this);
                return true;
            } else if (token.m1972e()) {
                Token.C21277g f = token.m1971f();
                String s = f.m1936s();
                if (s.equals("html")) {
                    return bVar.m1872a(token, InBody);
                }
                if (s.equals(C6639b.f21507c)) {
                    bVar.m1874a(f);
                    bVar.m1871a(false);
                    bVar.m1877a(InBody);
                    return true;
                } else if (s.equals("frameset")) {
                    bVar.m1874a(f);
                    bVar.m1877a(InFrameset);
                    return true;
                } else if (C21201c.m2515b(s, C21269a.f65976g)) {
                    bVar.m1863b(this);
                    Element o = bVar.m1826o();
                    bVar.m1857c(o);
                    bVar.m1872a(token, InHead);
                    bVar.m1848e(o);
                    return true;
                } else if (s.equals(C6639b.f21506b)) {
                    bVar.m1863b(this);
                    return false;
                } else {
                    m1980a(token, bVar);
                    return true;
                }
            } else if (!token.m1970g()) {
                m1980a(token, bVar);
                return true;
            } else if (C21201c.m2515b(token.m1969h().m1936s(), C21269a.f65973d)) {
                m1980a(token, bVar);
                return true;
            } else {
                bVar.m1863b(this);
                return false;
            }
        }

        /* renamed from: a */
        private boolean m1980a(Token token, C21347b bVar) {
            bVar.m1715l(C6639b.f21507c);
            bVar.m1871a(true);
            return bVar.mo1698a(token);
        }
    },
    InBody { // from class: org.jsoup.parser.HtmlTreeBuilderState.7
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C21347b bVar) {
            int i = C2126124.f65957a[token.f65997a.ordinal()];
            if (i == 1) {
                bVar.m1875a(token.m1967j());
            } else if (i == 2) {
                bVar.m1863b(this);
                return false;
            } else if (i == 3) {
                return m1979a(token, bVar);
            } else {
                if (i == 4) {
                    return m1978b(token, bVar);
                }
                if (i == 5) {
                    Token.C21272b m = token.m1964m();
                    if (m.m1961o().equals(HtmlTreeBuilderState.f65955a)) {
                        bVar.m1863b(this);
                        return false;
                    } else if (!bVar.m1850e() || !HtmlTreeBuilderState.m1993a(m)) {
                        bVar.m1818w();
                        bVar.m1876a(m);
                        bVar.m1871a(false);
                    } else {
                        bVar.m1818w();
                        bVar.m1876a(m);
                    }
                }
            }
            return true;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* renamed from: a */
        private boolean m1979a(Token token, C21347b bVar) {
            char c;
            Token.C21277g f = token.m1971f();
            String s = f.m1936s();
            int hashCode = s.hashCode();
            switch (hashCode) {
                case -1644953643:
                    if (s.equals("frameset")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case -1377687758:
                    if (s.equals("button")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case -1191214428:
                    if (s.equals("iframe")) {
                        c = 17;
                        break;
                    }
                    c = 65535;
                    break;
                case -1010136971:
                    if (s.equals("option")) {
                        c = '!';
                        break;
                    }
                    c = 65535;
                    break;
                case -1003243718:
                    if (s.equals("textarea")) {
                        c = 15;
                        break;
                    }
                    c = 65535;
                    break;
                case -906021636:
                    if (s.equals("select")) {
                        c = 19;
                        break;
                    }
                    c = 65535;
                    break;
                case -80773204:
                    if (s.equals("optgroup")) {
                        c = ' ';
                        break;
                    }
                    c = 65535;
                    break;
                case 97:
                    if (s.equals("a")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 3200:
                    if (s.equals("dd")) {
                        c = 30;
                        break;
                    }
                    c = 65535;
                    break;
                case 3216:
                    if (s.equals(C16443b.f51501m)) {
                        c = 31;
                        break;
                    }
                    c = 65535;
                    break;
                case 3338:
                    if (s.equals("hr")) {
                        c = '\f';
                        break;
                    }
                    c = 65535;
                    break;
                case 3453:
                    if (s.equals("li")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 3646:
                    if (s.equals("rp")) {
                        c = C19749ac.f60351a;
                        break;
                    }
                    c = 65535;
                    break;
                case 3650:
                    if (s.equals("rt")) {
                        c = '#';
                        break;
                    }
                    c = 65535;
                    break;
                case 111267:
                    if (s.equals("pre")) {
                        c = 28;
                        break;
                    }
                    c = 65535;
                    break;
                case 114276:
                    if (s.equals("svg")) {
                        c = 21;
                        break;
                    }
                    c = 65535;
                    break;
                case 118811:
                    if (s.equals("xmp")) {
                        c = 16;
                        break;
                    }
                    c = 65535;
                    break;
                case 3029410:
                    if (s.equals(C6639b.f21507c)) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 3148996:
                    if (s.equals(C2721c.f5373c)) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 3213227:
                    if (s.equals("html")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 3344136:
                    if (s.equals("math")) {
                        c = 20;
                        break;
                    }
                    c = 65535;
                    break;
                case 3386833:
                    if (s.equals("nobr")) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case 3536714:
                    if (s.equals(C6639b.f21510f)) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 100313435:
                    if (s.equals("image")) {
                        c = '\r';
                        break;
                    }
                    c = 65535;
                    break;
                case 100358090:
                    if (s.equals("input")) {
                        c = 11;
                        break;
                    }
                    c = 65535;
                    break;
                case 110115790:
                    if (s.equals("table")) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                case 181975684:
                    if (s.equals("listing")) {
                        c = 29;
                        break;
                    }
                    c = 65535;
                    break;
                case 1973234167:
                    if (s.equals("plaintext")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 2091304424:
                    if (s.equals("isindex")) {
                        c = 14;
                        break;
                    }
                    c = 65535;
                    break;
                case 2115613112:
                    if (s.equals("noembed")) {
                        c = 18;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    switch (hashCode) {
                        case 3273:
                            if (s.equals("h1")) {
                                c = 22;
                                break;
                            }
                            c = 65535;
                            break;
                        case 3274:
                            if (s.equals("h2")) {
                                c = 23;
                                break;
                            }
                            c = 65535;
                            break;
                        case 3275:
                            if (s.equals("h3")) {
                                c = 24;
                                break;
                            }
                            c = 65535;
                            break;
                        case 3276:
                            if (s.equals("h4")) {
                                c = 25;
                                break;
                            }
                            c = 65535;
                            break;
                        case 3277:
                            if (s.equals("h5")) {
                                c = 26;
                                break;
                            }
                            c = 65535;
                            break;
                        case 3278:
                            if (s.equals("h6")) {
                                c = 27;
                                break;
                            }
                            c = 65535;
                            break;
                        default:
                            c = 65535;
                            break;
                    }
            }
            switch (c) {
                case 0:
                    if (bVar.m1831k("a") != null) {
                        bVar.m1863b(this);
                        bVar.m1714m("a");
                        Element b = bVar.m1867b("a");
                        if (b != null) {
                            bVar.m1833j(b);
                            bVar.m1848e(b);
                        }
                    }
                    bVar.m1818w();
                    bVar.m1836i(bVar.m1874a(f));
                    break;
                case 1:
                    bVar.m1818w();
                    bVar.m1874a(f);
                    break;
                case 2:
                    bVar.m1871a(false);
                    ArrayList<Element> j = bVar.m1835j();
                    int size = j.size() - 1;
                    while (true) {
                        if (size > 0) {
                            Element element = j.get(size);
                            if (element.m2171x().equals("li")) {
                                bVar.m1714m("li");
                            } else if (!bVar.m1839h(element) || C21201c.m2515b(element.m2171x(), C21269a.f65979j)) {
                                size--;
                            }
                        }
                    }
                    if (bVar.m1843g("p")) {
                        bVar.m1714m("p");
                    }
                    bVar.m1874a(f);
                    break;
                case 3:
                    bVar.m1863b(this);
                    Element element2 = bVar.m1835j().get(0);
                    Iterator<C21226a> it2 = f.m1934u().iterator();
                    while (it2.hasNext()) {
                        C21226a next = it2.next();
                        if (!element2.mo2001d(next.getKey())) {
                            element2.mo2024v().m2130a(next);
                        }
                    }
                    break;
                case 4:
                    bVar.m1863b(this);
                    ArrayList<Element> j2 = bVar.m1835j();
                    if (j2.size() != 1 && (j2.size() <= 2 || j2.get(1).m2171x().equals(C6639b.f21507c))) {
                        bVar.m1871a(false);
                        Element element3 = j2.get(1);
                        Iterator<C21226a> it3 = f.m1934u().iterator();
                        while (it3.hasNext()) {
                            C21226a next2 = it3.next();
                            if (!element3.mo2001d(next2.getKey())) {
                                element3.mo2024v().m2130a(next2);
                            }
                        }
                        break;
                    } else {
                        return false;
                    }
                case 5:
                    bVar.m1863b(this);
                    ArrayList<Element> j3 = bVar.m1835j();
                    if (j3.size() != 1 && ((j3.size() <= 2 || j3.get(1).m2171x().equals(C6639b.f21507c)) && bVar.m1850e())) {
                        Element element4 = j3.get(1);
                        if (element4.mo2056ai() != null) {
                            element4.m2048aq();
                        }
                        while (j3.size() > 1) {
                            j3.remove(j3.size() - 1);
                        }
                        bVar.m1874a(f);
                        bVar.m1877a(InFrameset);
                        break;
                    } else {
                        return false;
                    }
                case 6:
                    if (bVar.m1824q() == null) {
                        if (bVar.m1843g("p")) {
                            bVar.m1714m("p");
                        }
                        bVar.m1873a(f, true);
                        break;
                    } else {
                        bVar.m1863b(this);
                        return false;
                    }
                case 7:
                    if (bVar.m1843g("p")) {
                        bVar.m1714m("p");
                    }
                    bVar.m1874a(f);
                    bVar.f66112l.m1738a(TokeniserState.PLAINTEXT);
                    break;
                case '\b':
                    if (!bVar.m1843g("button")) {
                        bVar.m1818w();
                        bVar.m1874a(f);
                        bVar.m1871a(false);
                        break;
                    } else {
                        bVar.m1863b(this);
                        bVar.m1714m("button");
                        bVar.mo1698a((Token) f);
                        break;
                    }
                case '\t':
                    bVar.m1818w();
                    if (bVar.m1849e("nobr")) {
                        bVar.m1863b(this);
                        bVar.m1714m("nobr");
                        bVar.m1818w();
                    }
                    bVar.m1836i(bVar.m1874a(f));
                    break;
                case '\n':
                    if (bVar.m1847f().m2292q() != Document.QuirksMode.quirks && bVar.m1843g("p")) {
                        bVar.m1714m("p");
                    }
                    bVar.m1874a(f);
                    bVar.m1871a(false);
                    bVar.m1877a(InTable);
                    break;
                case 11:
                    bVar.m1818w();
                    if (!bVar.m1862b(f).mo1999e("type").equalsIgnoreCase("hidden")) {
                        bVar.m1871a(false);
                        break;
                    }
                    break;
                case '\f':
                    if (bVar.m1843g("p")) {
                        bVar.m1714m("p");
                    }
                    bVar.m1862b(f);
                    bVar.m1871a(false);
                    break;
                case '\r':
                    if (bVar.m1867b("svg") != null) {
                        bVar.m1874a(f);
                        break;
                    } else {
                        return bVar.mo1698a(f.m1949a(C16323b.f50959s));
                    }
                case 14:
                    bVar.m1863b(this);
                    if (bVar.m1824q() == null) {
                        bVar.m1715l(C2721c.f5373c);
                        if (f.f66011e.m2109g("action")) {
                            bVar.m1824q().mo2008a("action", f.f66011e.m2118c("action"));
                        }
                        bVar.m1715l("hr");
                        bVar.m1715l(SearchItemFragment.f33956c);
                        bVar.mo1698a((Token) new Token.C21272b().m1962a(f.f66011e.m2109g(C17720u.f56333f) ? f.f66011e.m2118c(C17720u.f56333f) : "This is a searchable index. Enter search keywords: "));
                        C21227b bVar2 = new C21227b();
                        Iterator<C21226a> it4 = f.f66011e.iterator();
                        while (it4.hasNext()) {
                            C21226a next3 = it4.next();
                            if (!C21201c.m2515b(next3.getKey(), C21269a.f65985p)) {
                                bVar2.m2130a(next3);
                            }
                        }
                        bVar2.m2121b("name", "isindex");
                        bVar.mo1705a("input", bVar2);
                        bVar.m1714m(SearchItemFragment.f33956c);
                        bVar.m1715l("hr");
                        bVar.m1714m(C2721c.f5373c);
                        break;
                    } else {
                        return false;
                    }
                case 15:
                    bVar.m1874a(f);
                    if (!f.m1935t()) {
                        bVar.f66112l.m1738a(TokeniserState.Rcdata);
                        bVar.m1859c();
                        bVar.m1871a(false);
                        bVar.m1877a(Text);
                        break;
                    }
                    break;
                case 16:
                    if (bVar.m1843g("p")) {
                        bVar.m1714m("p");
                    }
                    bVar.m1818w();
                    bVar.m1871a(false);
                    HtmlTreeBuilderState.m1992b(f, bVar);
                    break;
                case 17:
                    bVar.m1871a(false);
                    HtmlTreeBuilderState.m1992b(f, bVar);
                    break;
                case 18:
                    HtmlTreeBuilderState.m1992b(f, bVar);
                    break;
                case 19:
                    bVar.m1818w();
                    bVar.m1874a(f);
                    bVar.m1871a(false);
                    HtmlTreeBuilderState b2 = bVar.m1868b();
                    if (!b2.equals(InTable) && !b2.equals(InCaption) && !b2.equals(InTableBody) && !b2.equals(InRow) && !b2.equals(InCell)) {
                        bVar.m1877a(InSelect);
                        break;
                    } else {
                        bVar.m1877a(InSelectInTable);
                        break;
                    }
                    break;
                case 20:
                    bVar.m1818w();
                    bVar.m1874a(f);
                    break;
                case 21:
                    bVar.m1818w();
                    bVar.m1874a(f);
                    break;
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                    if (bVar.m1843g("p")) {
                        bVar.m1714m("p");
                    }
                    if (C21201c.m2515b(bVar.m1717A().m2171x(), C21269a.f65978i)) {
                        bVar.m1863b(this);
                        bVar.m1838i();
                    }
                    bVar.m1874a(f);
                    break;
                case 28:
                case 29:
                    if (bVar.m1843g("p")) {
                        bVar.m1714m("p");
                    }
                    bVar.m1874a(f);
                    bVar.f66111k.m1908d("\n");
                    bVar.m1871a(false);
                    break;
                case 30:
                case 31:
                    bVar.m1871a(false);
                    ArrayList<Element> j4 = bVar.m1835j();
                    int size2 = j4.size() - 1;
                    while (true) {
                        if (size2 > 0) {
                            Element element5 = j4.get(size2);
                            if (C21201c.m2515b(element5.m2171x(), C21269a.f65980k)) {
                                bVar.m1714m(element5.m2171x());
                            } else if (!bVar.m1839h(element5) || C21201c.m2515b(element5.m2171x(), C21269a.f65979j)) {
                                size2--;
                            }
                        }
                    }
                    if (bVar.m1843g("p")) {
                        bVar.m1714m("p");
                    }
                    bVar.m1874a(f);
                    break;
                case ' ':
                case '!':
                    if (bVar.m1717A().m2171x().equals("option")) {
                        bVar.m1714m("option");
                    }
                    bVar.m1818w();
                    bVar.m1874a(f);
                    break;
                case '\"':
                case '#':
                    if (bVar.m1849e("ruby")) {
                        bVar.m1821t();
                        if (!bVar.m1717A().m2171x().equals("ruby")) {
                            bVar.m1863b(this);
                            bVar.m1853d("ruby");
                        }
                        bVar.m1874a(f);
                        break;
                    }
                    break;
                default:
                    if (!C21201c.m2515b(s, C21269a.f65983n)) {
                        if (!C21201c.m2515b(s, C21269a.f65977h)) {
                            if (!C21201c.m2515b(s, C21269a.f65976g)) {
                                if (!C21201c.m2515b(s, C21269a.f65981l)) {
                                    if (!C21201c.m2515b(s, C21269a.f65982m)) {
                                        if (!C21201c.m2515b(s, C21269a.f65984o)) {
                                            if (!C21201c.m2515b(s, C21269a.f65986q)) {
                                                bVar.m1818w();
                                                bVar.m1874a(f);
                                                break;
                                            } else {
                                                bVar.m1863b(this);
                                                return false;
                                            }
                                        } else {
                                            bVar.m1862b(f);
                                            break;
                                        }
                                    } else {
                                        bVar.m1818w();
                                        bVar.m1874a(f);
                                        bVar.m1816y();
                                        bVar.m1871a(false);
                                        break;
                                    }
                                } else {
                                    bVar.m1818w();
                                    bVar.m1836i(bVar.m1874a(f));
                                    break;
                                }
                            } else {
                                return bVar.m1872a(token, InHead);
                            }
                        } else {
                            if (bVar.m1843g("p")) {
                                bVar.m1714m("p");
                            }
                            bVar.m1874a(f);
                            break;
                        }
                    } else {
                        bVar.m1818w();
                        bVar.m1862b(f);
                        bVar.m1871a(false);
                        break;
                    }
            }
            return true;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* renamed from: b */
        private boolean m1978b(Token token, C21347b bVar) {
            char c;
            Token.C21276f h = token.m1969h();
            String s = h.m1936s();
            int hashCode = s.hashCode();
            switch (hashCode) {
                case 112:
                    if (s.equals("p")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 3152:
                    if (s.equals(C6639b.f21511g)) {
                        c = 15;
                        break;
                    }
                    c = 65535;
                    break;
                case 3200:
                    if (s.equals("dd")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 3216:
                    if (s.equals(C16443b.f51501m)) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case 3453:
                    if (s.equals("li")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 3029410:
                    if (s.equals(C6639b.f21507c)) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 3148996:
                    if (s.equals(C2721c.f5373c)) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 3213227:
                    if (s.equals("html")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 3536714:
                    if (s.equals(C6639b.f21510f)) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 1869063452:
                    if (s.equals("sarcasm")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    switch (hashCode) {
                        case 3273:
                            if (s.equals("h1")) {
                                c = '\t';
                                break;
                            }
                            c = 65535;
                            break;
                        case 3274:
                            if (s.equals("h2")) {
                                c = '\n';
                                break;
                            }
                            c = 65535;
                            break;
                        case 3275:
                            if (s.equals("h3")) {
                                c = 11;
                                break;
                            }
                            c = 65535;
                            break;
                        case 3276:
                            if (s.equals("h4")) {
                                c = '\f';
                                break;
                            }
                            c = 65535;
                            break;
                        case 3277:
                            if (s.equals("h5")) {
                                c = '\r';
                                break;
                            }
                            c = 65535;
                            break;
                        case 3278:
                            if (s.equals("h6")) {
                                c = 14;
                                break;
                            }
                            c = 65535;
                            break;
                        default:
                            c = 65535;
                            break;
                    }
            }
            switch (c) {
                case 0:
                case 1:
                    return anyOtherEndTag(token, bVar);
                case 2:
                    if (bVar.m1846f(s)) {
                        bVar.m1834j(s);
                        if (!bVar.m1717A().m2171x().equals(s)) {
                            bVar.m1863b(this);
                        }
                        bVar.m1858c(s);
                        break;
                    } else {
                        bVar.m1863b(this);
                        return false;
                    }
                case 3:
                    if (bVar.m1849e(C6639b.f21507c)) {
                        bVar.m1877a(AfterBody);
                        break;
                    } else {
                        bVar.m1863b(this);
                        return false;
                    }
                case 4:
                    if (bVar.m1714m(C6639b.f21507c)) {
                        return bVar.mo1698a(h);
                    }
                    break;
                case 5:
                    C21237h q = bVar.m1824q();
                    bVar.m1879a((C21237h) null);
                    if (q != null && bVar.m1849e(s)) {
                        bVar.m1821t();
                        if (!bVar.m1717A().m2171x().equals(s)) {
                            bVar.m1863b(this);
                        }
                        bVar.m1848e(q);
                        break;
                    } else {
                        bVar.m1863b(this);
                        return false;
                    }
                case 6:
                    if (bVar.m1843g(s)) {
                        bVar.m1834j(s);
                        if (!bVar.m1717A().m2171x().equals(s)) {
                            bVar.m1863b(this);
                        }
                        bVar.m1858c(s);
                        break;
                    } else {
                        bVar.m1863b(this);
                        bVar.m1715l(s);
                        return bVar.mo1698a(h);
                    }
                case 7:
                case '\b':
                    if (bVar.m1849e(s)) {
                        bVar.m1834j(s);
                        if (!bVar.m1717A().m2171x().equals(s)) {
                            bVar.m1863b(this);
                        }
                        bVar.m1858c(s);
                        break;
                    } else {
                        bVar.m1863b(this);
                        return false;
                    }
                case '\t':
                case '\n':
                case 11:
                case '\f':
                case '\r':
                case 14:
                    if (bVar.m1860b(C21269a.f65978i)) {
                        bVar.m1834j(s);
                        if (!bVar.m1717A().m2171x().equals(s)) {
                            bVar.m1863b(this);
                        }
                        bVar.m1870a(C21269a.f65978i);
                        break;
                    } else {
                        bVar.m1863b(this);
                        return false;
                    }
                case 15:
                    bVar.m1863b(this);
                    bVar.m1715l(C6639b.f21511g);
                    return false;
                default:
                    if (C21201c.m2515b(s, C21269a.f65988s)) {
                        return m1977c(token, bVar);
                    }
                    if (C21201c.m2515b(s, C21269a.f65987r)) {
                        if (bVar.m1849e(s)) {
                            bVar.m1821t();
                            if (!bVar.m1717A().m2171x().equals(s)) {
                                bVar.m1863b(this);
                            }
                            bVar.m1858c(s);
                            break;
                        } else {
                            bVar.m1863b(this);
                            return false;
                        }
                    } else if (C21201c.m2515b(s, C21269a.f65982m)) {
                        if (!bVar.m1849e("name")) {
                            if (bVar.m1849e(s)) {
                                bVar.m1821t();
                                if (!bVar.m1717A().m2171x().equals(s)) {
                                    bVar.m1863b(this);
                                }
                                bVar.m1858c(s);
                                bVar.m1817x();
                                break;
                            } else {
                                bVar.m1863b(this);
                                return false;
                            }
                        }
                    } else {
                        return anyOtherEndTag(token, bVar);
                    }
                    break;
            }
            return true;
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0048, code lost:
            return true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        boolean anyOtherEndTag(org.jsoup.parser.Token r6, org.jsoup.parser.C21347b r7) {
            /*
                r5 = this;
                org.jsoup.parser.Token$f r6 = r6.m1969h()
                java.lang.String r6 = r6.f66009c
                java.util.ArrayList r0 = r7.m1835j()
                int r1 = r0.size()
                r2 = 1
                int r1 = r1 - r2
            L10:
                if (r1 < 0) goto L48
                java.lang.Object r3 = r0.get(r1)
                org.jsoup.nodes.Element r3 = (org.jsoup.nodes.Element) r3
                java.lang.String r4 = r3.m2171x()
                boolean r4 = r4.equals(r6)
                if (r4 == 0) goto L3a
                r7.m1834j(r6)
                org.jsoup.nodes.Element r0 = r7.m1717A()
                java.lang.String r0 = r0.m2171x()
                boolean r0 = r6.equals(r0)
                if (r0 != 0) goto L36
                r7.m1863b(r5)
            L36:
                r7.m1858c(r6)
                goto L48
            L3a:
                boolean r3 = r7.m1839h(r3)
                if (r3 == 0) goto L45
                r7.m1863b(r5)
                r6 = 0
                return r6
            L45:
                int r1 = r1 + (-1)
                goto L10
            L48:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.HtmlTreeBuilderState.C212667.anyOtherEndTag(org.jsoup.parser.Token, org.jsoup.parser.b):boolean");
        }

        /* renamed from: c */
        private boolean m1977c(Token token, C21347b bVar) {
            String s = token.m1969h().m1936s();
            ArrayList<Element> j = bVar.m1835j();
            for (int i = 0; i < 8; i++) {
                Element k = bVar.m1831k(s);
                if (k == null) {
                    return anyOtherEndTag(token, bVar);
                }
                if (!bVar.m1852d(k)) {
                    bVar.m1863b(this);
                    bVar.m1833j(k);
                    return true;
                } else if (!bVar.m1849e(k.m2171x())) {
                    bVar.m1863b(this);
                    return false;
                } else {
                    if (bVar.m1717A() != k) {
                        bVar.m1863b(this);
                    }
                    int size = j.size();
                    Element element = null;
                    Element element2 = null;
                    int i2 = 0;
                    boolean z = false;
                    while (true) {
                        if (i2 >= size || i2 >= 64) {
                            break;
                        }
                        Element element3 = j.get(i2);
                        if (element3 != k) {
                            if (z && bVar.m1839h(element3)) {
                                element = element3;
                                break;
                            }
                        } else {
                            element2 = j.get(i2 - 1);
                            z = true;
                        }
                        i2++;
                    }
                    if (element == null) {
                        bVar.m1858c(k.m2171x());
                        bVar.m1833j(k);
                        return true;
                    }
                    Element element4 = element;
                    Element element5 = element4;
                    for (int i3 = 0; i3 < 3; i3++) {
                        if (bVar.m1852d(element4)) {
                            element4 = bVar.m1845f(element4);
                        }
                        if (!bVar.m1830k(element4)) {
                            bVar.m1848e(element4);
                        } else if (element4 == k) {
                            break;
                        } else {
                            Element element6 = new Element(C21351f.m1788a(element4.mo2011a(), C21349d.f66061b), bVar.m1844g());
                            bVar.m1856c(element4, element6);
                            bVar.m1865b(element4, element6);
                            if (element5.mo2056ai() != null) {
                                element5.m2048aq();
                            }
                            element6.m2221a((AbstractC21239j) element5);
                            element4 = element6;
                            element5 = element4;
                        }
                    }
                    if (C21201c.m2515b(element2.m2171x(), C21269a.f65989t)) {
                        if (element5.mo2056ai() != null) {
                            element5.m2048aq();
                        }
                        bVar.m1878a((AbstractC21239j) element5);
                    } else {
                        if (element5.mo2056ai() != null) {
                            element5.m2048aq();
                        }
                        element2.m2221a((AbstractC21239j) element5);
                    }
                    Element element7 = new Element(k.m2169y(), bVar.m1844g());
                    element7.mo2024v().m2129a(k.mo2024v());
                    for (AbstractC21239j jVar : (AbstractC21239j[]) element.m2053al().toArray(new AbstractC21239j[0])) {
                        element7.m2221a(jVar);
                    }
                    element.m2221a((AbstractC21239j) element7);
                    bVar.m1833j(k);
                    bVar.m1848e(k);
                    bVar.m1880a(element, element7);
                }
            }
            return true;
        }
    },
    Text { // from class: org.jsoup.parser.HtmlTreeBuilderState.8
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C21347b bVar) {
            if (token.m1966k()) {
                bVar.m1876a(token.m1964m());
                return true;
            } else if (token.m1963n()) {
                bVar.m1863b(this);
                bVar.m1838i();
                bVar.m1877a(bVar.m1854d());
                return bVar.mo1698a(token);
            } else if (!token.m1970g()) {
                return true;
            } else {
                bVar.m1838i();
                bVar.m1877a(bVar.m1854d());
                return true;
            }
        }
    },
    InTable { // from class: org.jsoup.parser.HtmlTreeBuilderState.9
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C21347b bVar) {
            if (token.m1966k()) {
                bVar.m1823r();
                bVar.m1859c();
                bVar.m1877a(InTableText);
                return bVar.mo1698a(token);
            } else if (token.m1968i()) {
                bVar.m1875a(token.m1967j());
                return true;
            } else if (token.m1974c()) {
                bVar.m1863b(this);
                return false;
            } else if (token.m1972e()) {
                Token.C21277g f = token.m1971f();
                String s = f.m1936s();
                if (s.equals("caption")) {
                    bVar.m1832k();
                    bVar.m1816y();
                    bVar.m1874a(f);
                    bVar.m1877a(InCaption);
                } else if (s.equals("colgroup")) {
                    bVar.m1832k();
                    bVar.m1874a(f);
                    bVar.m1877a(InColumnGroup);
                } else if (s.equals("col")) {
                    bVar.m1715l("colgroup");
                    return bVar.mo1698a(token);
                } else if (C21201c.m2515b(s, C21269a.f65990u)) {
                    bVar.m1832k();
                    bVar.m1874a(f);
                    bVar.m1877a(InTableBody);
                } else if (C21201c.m2515b(s, C21269a.f65991v)) {
                    bVar.m1715l("tbody");
                    return bVar.mo1698a(token);
                } else if (s.equals("table")) {
                    bVar.m1863b(this);
                    if (bVar.m1714m("table")) {
                        return bVar.mo1698a(token);
                    }
                } else if (C21201c.m2515b(s, C21269a.f65992w)) {
                    return bVar.m1872a(token, InHead);
                } else {
                    if (s.equals("input")) {
                        if (!f.f66011e.m2118c("type").equalsIgnoreCase("hidden")) {
                            return anythingElse(token, bVar);
                        }
                        bVar.m1862b(f);
                    } else if (!s.equals(C2721c.f5373c)) {
                        return anythingElse(token, bVar);
                    } else {
                        bVar.m1863b(this);
                        if (bVar.m1824q() != null) {
                            return false;
                        }
                        bVar.m1873a(f, false);
                    }
                }
                return true;
            } else if (token.m1970g()) {
                String s2 = token.m1969h().m1936s();
                if (s2.equals("table")) {
                    if (!bVar.m1840h(s2)) {
                        bVar.m1863b(this);
                        return false;
                    }
                    bVar.m1858c("table");
                    bVar.m1827n();
                    return true;
                } else if (!C21201c.m2515b(s2, C21269a.f65959B)) {
                    return anythingElse(token, bVar);
                } else {
                    bVar.m1863b(this);
                    return false;
                }
            } else if (!token.m1963n()) {
                return anythingElse(token, bVar);
            } else {
                if (bVar.m1717A().m2171x().equals("html")) {
                    bVar.m1863b(this);
                }
                return true;
            }
        }

        boolean anythingElse(Token token, C21347b bVar) {
            bVar.m1863b(this);
            if (!C21201c.m2515b(bVar.m1717A().m2171x(), C21269a.f65960C)) {
                return bVar.m1872a(token, InBody);
            }
            bVar.m1861b(true);
            boolean a = bVar.m1872a(token, InBody);
            bVar.m1861b(false);
            return a;
        }
    },
    InTableText { // from class: org.jsoup.parser.HtmlTreeBuilderState.10
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C21347b bVar) {
            if (token.f65997a == Token.TokenType.Character) {
                Token.C21272b m = token.m1964m();
                if (m.m1961o().equals(HtmlTreeBuilderState.f65955a)) {
                    bVar.m1863b(this);
                    return false;
                }
                bVar.m1822s().add(m.m1961o());
                return true;
            }
            if (bVar.m1822s().size() > 0) {
                for (String str : bVar.m1822s()) {
                    if (!HtmlTreeBuilderState.m1995a(str)) {
                        bVar.m1863b(this);
                        if (C21201c.m2515b(bVar.m1717A().m2171x(), C21269a.f65960C)) {
                            bVar.m1861b(true);
                            bVar.m1872a(new Token.C21272b().m1962a(str), InBody);
                            bVar.m1861b(false);
                        } else {
                            bVar.m1872a(new Token.C21272b().m1962a(str), InBody);
                        }
                    } else {
                        bVar.m1876a(new Token.C21272b().m1962a(str));
                    }
                }
                bVar.m1823r();
            }
            bVar.m1877a(bVar.m1854d());
            return bVar.mo1698a(token);
        }
    },
    InCaption { // from class: org.jsoup.parser.HtmlTreeBuilderState.11
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C21347b bVar) {
            if (!token.m1970g() || !token.m1969h().m1936s().equals("caption")) {
                if ((token.m1972e() && C21201c.m2515b(token.m1971f().m1936s(), C21269a.f65958A)) || (token.m1970g() && token.m1969h().m1936s().equals("table"))) {
                    bVar.m1863b(this);
                    if (bVar.m1714m("caption")) {
                        return bVar.mo1698a(token);
                    }
                    return true;
                } else if (!token.m1970g() || !C21201c.m2515b(token.m1969h().m1936s(), C21269a.f65969L)) {
                    return bVar.m1872a(token, InBody);
                } else {
                    bVar.m1863b(this);
                    return false;
                }
            } else if (!bVar.m1840h(token.m1969h().m1936s())) {
                bVar.m1863b(this);
                return false;
            } else {
                bVar.m1821t();
                if (!bVar.m1717A().m2171x().equals("caption")) {
                    bVar.m1863b(this);
                }
                bVar.m1858c("caption");
                bVar.m1817x();
                bVar.m1877a(InTable);
                return true;
            }
        }
    },
    InColumnGroup { // from class: org.jsoup.parser.HtmlTreeBuilderState.12
        /* JADX WARN: Code restructure failed: missing block: B:37:0x008d, code lost:
            if (r2.equals("html") == false) goto L41;
         */
        /* JADX WARN: Removed duplicated region for block: B:43:0x009d  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00a8  */
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        boolean process(org.jsoup.parser.Token r9, org.jsoup.parser.C21347b r10) {
            /*
                r8 = this;
                boolean r0 = org.jsoup.parser.HtmlTreeBuilderState.access$100(r9)
                r1 = 1
                if (r0 == 0) goto Lf
                org.jsoup.parser.Token$b r9 = r9.m1964m()
                r10.m1876a(r9)
                return r1
            Lf:
                int[] r0 = org.jsoup.parser.HtmlTreeBuilderState.C2126124.f65957a
                org.jsoup.parser.Token$TokenType r2 = r9.f65997a
                int r2 = r2.ordinal()
                r0 = r0[r2]
                if (r0 == r1) goto Lb3
                r2 = 2
                if (r0 == r2) goto Laf
                r2 = 3
                r3 = 0
                java.lang.String r4 = "html"
                if (r0 == r2) goto L71
                r2 = 4
                if (r0 == r2) goto L43
                r2 = 6
                if (r0 == r2) goto L2f
                boolean r9 = r8.m1991a(r9, r10)
                return r9
            L2f:
                org.jsoup.nodes.Element r0 = r10.m1717A()
                java.lang.String r0 = r0.m2171x()
                boolean r0 = r0.equals(r4)
                if (r0 == 0) goto L3e
                return r1
            L3e:
                boolean r9 = r8.m1991a(r9, r10)
                return r9
            L43:
                org.jsoup.parser.Token$f r0 = r9.m1969h()
                java.lang.String r0 = r0.f66009c
                java.lang.String r2 = "colgroup"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L6c
                org.jsoup.nodes.Element r9 = r10.m1717A()
                java.lang.String r9 = r9.m2171x()
                boolean r9 = r9.equals(r4)
                if (r9 == 0) goto L63
                r10.m1863b(r8)
                return r3
            L63:
                r10.m1838i()
                org.jsoup.parser.HtmlTreeBuilderState r9 = org.jsoup.parser.HtmlTreeBuilderState.C2124812.InTable
                r10.m1877a(r9)
                goto Lba
            L6c:
                boolean r9 = r8.m1991a(r9, r10)
                return r9
            L71:
                org.jsoup.parser.Token$g r0 = r9.m1971f()
                java.lang.String r2 = r0.m1936s()
                r5 = -1
                int r6 = r2.hashCode()
                r7 = 98688(0x18180, float:1.38291E-40)
                if (r6 == r7) goto L90
                r7 = 3213227(0x3107ab, float:4.50269E-39)
                if (r6 == r7) goto L89
                goto L9a
            L89:
                boolean r2 = r2.equals(r4)
                if (r2 == 0) goto L9a
                goto L9b
            L90:
                java.lang.String r3 = "col"
                boolean r2 = r2.equals(r3)
                if (r2 == 0) goto L9a
                r3 = 1
                goto L9b
            L9a:
                r3 = -1
            L9b:
                if (r3 == 0) goto La8
                if (r3 == r1) goto La4
                boolean r9 = r8.m1991a(r9, r10)
                return r9
            La4:
                r10.m1862b(r0)
                goto Lba
            La8:
                org.jsoup.parser.HtmlTreeBuilderState r0 = org.jsoup.parser.HtmlTreeBuilderState.C2124812.InBody
                boolean r9 = r10.m1872a(r9, r0)
                return r9
            Laf:
                r10.m1863b(r8)
                goto Lba
            Lb3:
                org.jsoup.parser.Token$c r9 = r9.m1967j()
                r10.m1875a(r9)
            Lba:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.HtmlTreeBuilderState.C2124812.process(org.jsoup.parser.Token, org.jsoup.parser.b):boolean");
        }

        /* renamed from: a */
        private boolean m1991a(Token token, AbstractC21354i iVar) {
            if (iVar.m1714m("colgroup")) {
                return iVar.mo1698a(token);
            }
            return true;
        }
    },
    InTableBody { // from class: org.jsoup.parser.HtmlTreeBuilderState.13
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C21347b bVar) {
            int i = C2126124.f65957a[token.f65997a.ordinal()];
            if (i == 3) {
                Token.C21277g f = token.m1971f();
                String s = f.m1936s();
                if (s.equals("template")) {
                    bVar.m1874a(f);
                    return true;
                } else if (s.equals("tr")) {
                    bVar.m1829l();
                    bVar.m1874a(f);
                    bVar.m1877a(InRow);
                    return true;
                } else if (C21201c.m2515b(s, C21269a.f65993x)) {
                    bVar.m1863b(this);
                    bVar.m1715l("tr");
                    return bVar.mo1698a((Token) f);
                } else if (C21201c.m2515b(s, C21269a.f65961D)) {
                    return m1990a(token, bVar);
                } else {
                    return m1989b(token, bVar);
                }
            } else if (i != 4) {
                return m1989b(token, bVar);
            } else {
                String s2 = token.m1969h().m1936s();
                if (C21201c.m2515b(s2, C21269a.f65967J)) {
                    if (!bVar.m1840h(s2)) {
                        bVar.m1863b(this);
                        return false;
                    }
                    bVar.m1829l();
                    bVar.m1838i();
                    bVar.m1877a(InTable);
                    return true;
                } else if (s2.equals("table")) {
                    return m1990a(token, bVar);
                } else {
                    if (!C21201c.m2515b(s2, C21269a.f65962E)) {
                        return m1989b(token, bVar);
                    }
                    bVar.m1863b(this);
                    return false;
                }
            }
        }

        /* renamed from: a */
        private boolean m1990a(Token token, C21347b bVar) {
            if (bVar.m1840h("tbody") || bVar.m1840h("thead") || bVar.m1849e("tfoot")) {
                bVar.m1829l();
                bVar.m1714m(bVar.m1717A().m2171x());
                return bVar.mo1698a(token);
            }
            bVar.m1863b(this);
            return false;
        }

        /* renamed from: b */
        private boolean m1989b(Token token, C21347b bVar) {
            return bVar.m1872a(token, InTable);
        }
    },
    InRow { // from class: org.jsoup.parser.HtmlTreeBuilderState.14
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C21347b bVar) {
            if (token.m1972e()) {
                Token.C21277g f = token.m1971f();
                String s = f.m1936s();
                if (s.equals("template")) {
                    bVar.m1874a(f);
                    return true;
                } else if (C21201c.m2515b(s, C21269a.f65993x)) {
                    bVar.m1828m();
                    bVar.m1874a(f);
                    bVar.m1877a(InCell);
                    bVar.m1816y();
                    return true;
                } else if (C21201c.m2515b(s, C21269a.f65963F)) {
                    return m1987a(token, (AbstractC21354i) bVar);
                } else {
                    return m1988a(token, bVar);
                }
            } else if (!token.m1970g()) {
                return m1988a(token, bVar);
            } else {
                String s2 = token.m1969h().m1936s();
                if (s2.equals("tr")) {
                    if (!bVar.m1840h(s2)) {
                        bVar.m1863b(this);
                        return false;
                    }
                    bVar.m1828m();
                    bVar.m1838i();
                    bVar.m1877a(InTableBody);
                    return true;
                } else if (s2.equals("table")) {
                    return m1987a(token, (AbstractC21354i) bVar);
                } else {
                    if (C21201c.m2515b(s2, C21269a.f65990u)) {
                        if (!bVar.m1840h(s2)) {
                            bVar.m1863b(this);
                            return false;
                        }
                        bVar.m1714m("tr");
                        return bVar.mo1698a(token);
                    } else if (!C21201c.m2515b(s2, C21269a.f65964G)) {
                        return m1988a(token, bVar);
                    } else {
                        bVar.m1863b(this);
                        return false;
                    }
                }
            }
        }

        /* renamed from: a */
        private boolean m1988a(Token token, C21347b bVar) {
            return bVar.m1872a(token, InTable);
        }

        /* renamed from: a */
        private boolean m1987a(Token token, AbstractC21354i iVar) {
            if (iVar.m1714m("tr")) {
                return iVar.mo1698a(token);
            }
            return false;
        }
    },
    InCell { // from class: org.jsoup.parser.HtmlTreeBuilderState.15
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C21347b bVar) {
            if (token.m1970g()) {
                String s = token.m1969h().m1936s();
                if (C21201c.m2515b(s, C21269a.f65993x)) {
                    if (!bVar.m1840h(s)) {
                        bVar.m1863b(this);
                        bVar.m1877a(InRow);
                        return false;
                    }
                    bVar.m1821t();
                    if (!bVar.m1717A().m2171x().equals(s)) {
                        bVar.m1863b(this);
                    }
                    bVar.m1858c(s);
                    bVar.m1817x();
                    bVar.m1877a(InRow);
                    return true;
                } else if (C21201c.m2515b(s, C21269a.f65994y)) {
                    bVar.m1863b(this);
                    return false;
                } else if (!C21201c.m2515b(s, C21269a.f65995z)) {
                    return m1986a(token, bVar);
                } else {
                    if (!bVar.m1840h(s)) {
                        bVar.m1863b(this);
                        return false;
                    }
                    m1985a(bVar);
                    return bVar.mo1698a(token);
                }
            } else if (!token.m1972e() || !C21201c.m2515b(token.m1971f().m1936s(), C21269a.f65958A)) {
                return m1986a(token, bVar);
            } else {
                if (bVar.m1840h("td") || bVar.m1840h("th")) {
                    m1985a(bVar);
                    return bVar.mo1698a(token);
                }
                bVar.m1863b(this);
                return false;
            }
        }

        /* renamed from: a */
        private boolean m1986a(Token token, C21347b bVar) {
            return bVar.m1872a(token, InBody);
        }

        /* renamed from: a */
        private void m1985a(C21347b bVar) {
            if (bVar.m1840h("td")) {
                bVar.m1714m("td");
            } else {
                bVar.m1714m("th");
            }
        }
    },
    InSelect { // from class: org.jsoup.parser.HtmlTreeBuilderState.16
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C21347b bVar) {
            switch (C2126124.f65957a[token.f65997a.ordinal()]) {
                case 1:
                    bVar.m1875a(token.m1967j());
                    break;
                case 2:
                    bVar.m1863b(this);
                    return false;
                case 3:
                    Token.C21277g f = token.m1971f();
                    String s = f.m1936s();
                    if (s.equals("html")) {
                        return bVar.m1872a(f, InBody);
                    }
                    if (s.equals("option")) {
                        if (bVar.m1717A().m2171x().equals("option")) {
                            bVar.m1714m("option");
                        }
                        bVar.m1874a(f);
                        break;
                    } else if (s.equals("optgroup")) {
                        if (bVar.m1717A().m2171x().equals("option")) {
                            bVar.m1714m("option");
                        }
                        if (bVar.m1717A().m2171x().equals("optgroup")) {
                            bVar.m1714m("optgroup");
                        }
                        bVar.m1874a(f);
                        break;
                    } else if (s.equals("select")) {
                        bVar.m1863b(this);
                        return bVar.m1714m("select");
                    } else if (C21201c.m2515b(s, C21269a.f65965H)) {
                        bVar.m1863b(this);
                        if (!bVar.m1837i("select")) {
                            return false;
                        }
                        bVar.m1714m("select");
                        return bVar.mo1698a((Token) f);
                    } else if (s.equals("script")) {
                        return bVar.m1872a(token, InHead);
                    } else {
                        return m1984a(token, bVar);
                    }
                case 4:
                    String s2 = token.m1969h().m1936s();
                    char c = 65535;
                    int hashCode = s2.hashCode();
                    if (hashCode != -1010136971) {
                        if (hashCode != -906021636) {
                            if (hashCode == -80773204 && s2.equals("optgroup")) {
                                c = 0;
                            }
                        } else if (s2.equals("select")) {
                            c = 2;
                        }
                    } else if (s2.equals("option")) {
                        c = 1;
                    }
                    if (c != 0) {
                        if (c == 1) {
                            if (!bVar.m1717A().m2171x().equals("option")) {
                                bVar.m1863b(this);
                                break;
                            } else {
                                bVar.m1838i();
                                break;
                            }
                        } else if (c == 2) {
                            if (bVar.m1837i(s2)) {
                                bVar.m1858c(s2);
                                bVar.m1827n();
                                break;
                            } else {
                                bVar.m1863b(this);
                                return false;
                            }
                        } else {
                            return m1984a(token, bVar);
                        }
                    } else {
                        if (bVar.m1717A().m2171x().equals("option") && bVar.m1845f(bVar.m1717A()) != null && bVar.m1845f(bVar.m1717A()).m2171x().equals("optgroup")) {
                            bVar.m1714m("option");
                        }
                        if (!bVar.m1717A().m2171x().equals("optgroup")) {
                            bVar.m1863b(this);
                            break;
                        } else {
                            bVar.m1838i();
                            break;
                        }
                    }
                    break;
                case 5:
                    Token.C21272b m = token.m1964m();
                    if (!m.m1961o().equals(HtmlTreeBuilderState.f65955a)) {
                        bVar.m1876a(m);
                        break;
                    } else {
                        bVar.m1863b(this);
                        return false;
                    }
                case 6:
                    if (!bVar.m1717A().m2171x().equals("html")) {
                        bVar.m1863b(this);
                        break;
                    }
                    break;
                default:
                    return m1984a(token, bVar);
            }
            return true;
        }

        /* renamed from: a */
        private boolean m1984a(Token token, C21347b bVar) {
            bVar.m1863b(this);
            return false;
        }
    },
    InSelectInTable { // from class: org.jsoup.parser.HtmlTreeBuilderState.17
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C21347b bVar) {
            if (token.m1972e() && C21201c.m2515b(token.m1971f().m1936s(), C21269a.f65966I)) {
                bVar.m1863b(this);
                bVar.m1714m("select");
                return bVar.mo1698a(token);
            } else if (!token.m1970g() || !C21201c.m2515b(token.m1969h().m1936s(), C21269a.f65966I)) {
                return bVar.m1872a(token, InSelect);
            } else {
                bVar.m1863b(this);
                if (!bVar.m1840h(token.m1969h().m1936s())) {
                    return false;
                }
                bVar.m1714m("select");
                return bVar.mo1698a(token);
            }
        }
    },
    AfterBody { // from class: org.jsoup.parser.HtmlTreeBuilderState.18
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C21347b bVar) {
            if (HtmlTreeBuilderState.m1993a(token)) {
                bVar.m1876a(token.m1964m());
                return true;
            } else if (token.m1968i()) {
                bVar.m1875a(token.m1967j());
                return true;
            } else if (token.m1974c()) {
                bVar.m1863b(this);
                return false;
            } else if (token.m1972e() && token.m1971f().m1936s().equals("html")) {
                return bVar.m1872a(token, InBody);
            } else {
                if (!token.m1970g() || !token.m1969h().m1936s().equals("html")) {
                    if (token.m1963n()) {
                        return true;
                    }
                    bVar.m1863b(this);
                    bVar.m1877a(InBody);
                    return bVar.mo1698a(token);
                } else if (bVar.m1841h()) {
                    bVar.m1863b(this);
                    return false;
                } else {
                    bVar.m1877a(AfterAfterBody);
                    return true;
                }
            }
        }
    },
    InFrameset { // from class: org.jsoup.parser.HtmlTreeBuilderState.19
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C21347b bVar) {
            if (HtmlTreeBuilderState.m1993a(token)) {
                bVar.m1876a(token.m1964m());
            } else if (token.m1968i()) {
                bVar.m1875a(token.m1967j());
            } else if (token.m1974c()) {
                bVar.m1863b(this);
                return false;
            } else if (token.m1972e()) {
                Token.C21277g f = token.m1971f();
                String s = f.m1936s();
                char c = 65535;
                switch (s.hashCode()) {
                    case -1644953643:
                        if (s.equals("frameset")) {
                            c = 1;
                            break;
                        }
                        break;
                    case 3213227:
                        if (s.equals("html")) {
                            c = 0;
                            break;
                        }
                        break;
                    case 97692013:
                        if (s.equals("frame")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 1192721831:
                        if (s.equals("noframes")) {
                            c = 3;
                            break;
                        }
                        break;
                }
                if (c == 0) {
                    return bVar.m1872a(f, InBody);
                }
                if (c == 1) {
                    bVar.m1874a(f);
                } else if (c == 2) {
                    bVar.m1862b(f);
                } else if (c == 3) {
                    return bVar.m1872a(f, InHead);
                } else {
                    bVar.m1863b(this);
                    return false;
                }
            } else if (!token.m1970g() || !token.m1969h().m1936s().equals("frameset")) {
                if (!token.m1963n()) {
                    bVar.m1863b(this);
                    return false;
                } else if (!bVar.m1717A().m2171x().equals("html")) {
                    bVar.m1863b(this);
                }
            } else if (bVar.m1717A().m2171x().equals("html")) {
                bVar.m1863b(this);
                return false;
            } else {
                bVar.m1838i();
                if (!bVar.m1841h() && !bVar.m1717A().m2171x().equals("frameset")) {
                    bVar.m1877a(AfterFrameset);
                }
            }
            return true;
        }
    },
    AfterFrameset { // from class: org.jsoup.parser.HtmlTreeBuilderState.20
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C21347b bVar) {
            if (HtmlTreeBuilderState.m1993a(token)) {
                bVar.m1876a(token.m1964m());
                return true;
            } else if (token.m1968i()) {
                bVar.m1875a(token.m1967j());
                return true;
            } else if (token.m1974c()) {
                bVar.m1863b(this);
                return false;
            } else if (token.m1972e() && token.m1971f().m1936s().equals("html")) {
                return bVar.m1872a(token, InBody);
            } else {
                if (token.m1970g() && token.m1969h().m1936s().equals("html")) {
                    bVar.m1877a(AfterAfterFrameset);
                    return true;
                } else if (token.m1972e() && token.m1971f().m1936s().equals("noframes")) {
                    return bVar.m1872a(token, InHead);
                } else {
                    if (token.m1963n()) {
                        return true;
                    }
                    bVar.m1863b(this);
                    return false;
                }
            }
        }
    },
    AfterAfterBody { // from class: org.jsoup.parser.HtmlTreeBuilderState.21
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C21347b bVar) {
            if (token.m1968i()) {
                bVar.m1875a(token.m1967j());
                return true;
            } else if (token.m1974c() || (token.m1972e() && token.m1971f().m1936s().equals("html"))) {
                return bVar.m1872a(token, InBody);
            } else {
                if (HtmlTreeBuilderState.m1993a(token)) {
                    Element c = bVar.m1858c("html");
                    bVar.m1876a(token.m1964m());
                    bVar.f66114n.add(c);
                    bVar.f66114n.add(c.m2184l(C6639b.f21507c));
                    return true;
                } else if (token.m1963n()) {
                    return true;
                } else {
                    bVar.m1863b(this);
                    bVar.m1877a(InBody);
                    return bVar.mo1698a(token);
                }
            }
        }
    },
    AfterAfterFrameset { // from class: org.jsoup.parser.HtmlTreeBuilderState.22
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C21347b bVar) {
            if (token.m1968i()) {
                bVar.m1875a(token.m1967j());
                return true;
            } else if (token.m1974c() || HtmlTreeBuilderState.m1993a(token) || (token.m1972e() && token.m1971f().m1936s().equals("html"))) {
                return bVar.m1872a(token, InBody);
            } else {
                if (token.m1963n()) {
                    return true;
                }
                if (token.m1972e() && token.m1971f().m1936s().equals("noframes")) {
                    return bVar.m1872a(token, InHead);
                }
                bVar.m1863b(this);
                return false;
            }
        }
    },
    ForeignContent { // from class: org.jsoup.parser.HtmlTreeBuilderState.23
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        boolean process(Token token, C21347b bVar) {
            return true;
        }
    };
    

    /* renamed from: a */
    private static final String f65955a = String.valueOf((char) 0);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean process(Token token, C21347b bVar);

    /* renamed from: org.jsoup.parser.HtmlTreeBuilderState$24 */
    /* loaded from: classes.dex */
    static /* synthetic */ class C2126124 {

        /* renamed from: a */
        static final /* synthetic */ int[] f65957a = new int[Token.TokenType.values().length];

        static {
            try {
                f65957a[Token.TokenType.Comment.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f65957a[Token.TokenType.Doctype.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f65957a[Token.TokenType.StartTag.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f65957a[Token.TokenType.EndTag.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f65957a[Token.TokenType.Character.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f65957a[Token.TokenType.EOF.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static boolean m1993a(Token token) {
        if (token.m1966k()) {
            return C21201c.m2526a(token.m1964m().m1961o());
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static boolean m1995a(String str) {
        return C21201c.m2526a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static void m1994a(Token.C21277g gVar, C21347b bVar) {
        bVar.f66112l.m1738a(TokeniserState.Rcdata);
        bVar.m1859c();
        bVar.m1877a(Text);
        bVar.m1874a(gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m1992b(Token.C21277g gVar, C21347b bVar) {
        bVar.f66112l.m1738a(TokeniserState.Rawtext);
        bVar.m1859c();
        bVar.m1877a(Text);
        bVar.m1874a(gVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.jsoup.parser.HtmlTreeBuilderState$a */
    /* loaded from: classes.dex */
    public static final class C21269a {

        /* renamed from: a */
        static final String[] f65970a = {"base", "basefont", "bgsound", "command", "link"};

        /* renamed from: b */
        static final String[] f65971b = {"noframes", C6639b.f21512h};

        /* renamed from: c */
        static final String[] f65972c = {C6639b.f21507c, C6639b.f21511g, "html"};

        /* renamed from: d */
        static final String[] f65973d = {C6639b.f21507c, "html"};

        /* renamed from: e */
        static final String[] f65974e = {C6639b.f21507c, C6639b.f21511g, C6639b.f21506b, "html"};

        /* renamed from: f */
        static final String[] f65975f = {"basefont", "bgsound", "link", C3819ag.f11223a, "noframes", C6639b.f21512h};

        /* renamed from: g */
        static final String[] f65976g = {"base", "basefont", "bgsound", "command", "link", C3819ag.f11223a, "noframes", "script", C6639b.f21512h, "title"};

        /* renamed from: h */
        static final String[] f65977h = {"address", "article", "aside", "blockquote", C6639b.f21501J, "details", SharePatchInfo.OAT_DIR, C6639b.f21508d, "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "menu", "nav", "ol", "p", "section", QQConstant.f50556d, "ul"};

        /* renamed from: i */
        static final String[] f65978i = {"h1", "h2", "h3", "h4", "h5", "h6"};

        /* renamed from: j */
        static final String[] f65979j = {"address", C6639b.f21508d, "p"};

        /* renamed from: k */
        static final String[] f65980k = {"dd", C16443b.f51501m};

        /* renamed from: l */
        static final String[] f65981l = {"b", "big", C16323b.f50960t, "em", "font", "i", C16041ao.f49863ap, "small", "strike", "strong", C6639b.f21505a, "u"};

        /* renamed from: m */
        static final String[] f65982m = {"applet", "marquee", "object"};

        /* renamed from: n */
        static final String[] f65983n = {"area", C6639b.f21511g, "embed", C16323b.f50959s, "keygen", "wbr"};

        /* renamed from: o */
        static final String[] f65984o = {"param", "source", "track"};

        /* renamed from: p */
        static final String[] f65985p = {"action", "name", C17720u.f56333f};

        /* renamed from: q */
        static final String[] f65986q = {"caption", "col", "colgroup", "frame", C6639b.f21506b, "tbody", "td", "tfoot", "th", "thead", "tr"};

        /* renamed from: r */
        static final String[] f65987r = {"address", "article", "aside", "blockquote", "button", C6639b.f21501J, "details", SharePatchInfo.OAT_DIR, C6639b.f21508d, "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "listing", "menu", "nav", "ol", "pre", "section", QQConstant.f50556d, "ul"};

        /* renamed from: s */
        static final String[] f65988s = {"a", "b", "big", C16323b.f50960t, "em", "font", "i", "nobr", C16041ao.f49863ap, "small", "strike", "strong", C6639b.f21505a, "u"};

        /* renamed from: t */
        static final String[] f65989t = {"table", "tbody", "tfoot", "thead", "tr"};

        /* renamed from: u */
        static final String[] f65990u = {"tbody", "tfoot", "thead"};

        /* renamed from: v */
        static final String[] f65991v = {"td", "th", "tr"};

        /* renamed from: w */
        static final String[] f65992w = {"script", C6639b.f21512h};

        /* renamed from: x */
        static final String[] f65993x = {"td", "th"};

        /* renamed from: y */
        static final String[] f65994y = {C6639b.f21507c, "caption", "col", "colgroup", "html"};

        /* renamed from: z */
        static final String[] f65995z = {"table", "tbody", "tfoot", "thead", "tr"};

        /* renamed from: A */
        static final String[] f65958A = {"caption", "col", "colgroup", "tbody", "td", "tfoot", "th", "thead", "tr"};

        /* renamed from: B */
        static final String[] f65959B = {C6639b.f21507c, "caption", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr"};

        /* renamed from: C */
        static final String[] f65960C = {"table", "tbody", "tfoot", "thead", "tr"};

        /* renamed from: D */
        static final String[] f65961D = {"caption", "col", "colgroup", "tbody", "tfoot", "thead"};

        /* renamed from: E */
        static final String[] f65962E = {C6639b.f21507c, "caption", "col", "colgroup", "html", "td", "th", "tr"};

        /* renamed from: F */
        static final String[] f65963F = {"caption", "col", "colgroup", "tbody", "tfoot", "thead", "tr"};

        /* renamed from: G */
        static final String[] f65964G = {C6639b.f21507c, "caption", "col", "colgroup", "html", "td", "th"};

        /* renamed from: H */
        static final String[] f65965H = {"input", "keygen", "textarea"};

        /* renamed from: I */
        static final String[] f65966I = {"caption", "table", "tbody", "td", "tfoot", "th", "thead", "tr"};

        /* renamed from: J */
        static final String[] f65967J = {"tbody", "tfoot", "thead"};

        /* renamed from: K */
        static final String[] f65968K = {C6639b.f21506b, "noscript"};

        /* renamed from: L */
        static final String[] f65969L = {C6639b.f21507c, "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr"};

        C21269a() {
        }
    }
}
