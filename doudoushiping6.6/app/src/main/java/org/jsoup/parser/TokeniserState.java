package org.jsoup.parser;

import com.fasterxml.jackson.core.C4781d;
import kotlin.text.C19749ac;
import org.jsoup.nodes.C21235f;
import org.jsoup.parser.Token;
import org.seamless.xml.AbstractC21512b;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public enum TokeniserState {
    Data { // from class: org.jsoup.parser.TokeniserState.1
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            char d = aVar.m1909d();
            if (d == 0) {
                hVar.m1728c(this);
                hVar.m1742a(aVar.m1906e());
            } else if (d == '&') {
                hVar.m1732b(CharacterReferenceInData);
            } else if (d == '<') {
                hVar.m1732b(TagOpen);
            } else if (d != 65535) {
                hVar.m1740a(aVar.m1898k());
            } else {
                hVar.m1739a(new Token.C21275e());
            }
        }
    },
    CharacterReferenceInData { // from class: org.jsoup.parser.TokeniserState.2
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            TokeniserState.m1931a(hVar, Data);
        }
    },
    Rcdata { // from class: org.jsoup.parser.TokeniserState.3
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            char d = aVar.m1909d();
            if (d == 0) {
                hVar.m1728c(this);
                aVar.m1902g();
                hVar.m1742a((char) 65533);
            } else if (d == '&') {
                hVar.m1732b(CharacterReferenceInRcdata);
            } else if (d == '<') {
                hVar.m1732b(RcdataLessthanSign);
            } else if (d != 65535) {
                hVar.m1740a(aVar.m1898k());
            } else {
                hVar.m1739a(new Token.C21275e());
            }
        }
    },
    CharacterReferenceInRcdata { // from class: org.jsoup.parser.TokeniserState.4
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            TokeniserState.m1931a(hVar, Rcdata);
        }
    },
    Rawtext { // from class: org.jsoup.parser.TokeniserState.5
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            TokeniserState.m1929a(hVar, aVar, this, RawtextLessthanSign);
        }
    },
    ScriptData { // from class: org.jsoup.parser.TokeniserState.6
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            TokeniserState.m1929a(hVar, aVar, this, ScriptDataLessthanSign);
        }
    },
    PLAINTEXT { // from class: org.jsoup.parser.TokeniserState.7
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            char d = aVar.m1909d();
            if (d == 0) {
                hVar.m1728c(this);
                aVar.m1902g();
                hVar.m1742a((char) 65533);
            } else if (d != 65535) {
                hVar.m1740a(aVar.m1916b((char) 0));
            } else {
                hVar.m1739a(new Token.C21275e());
            }
        }
    },
    TagOpen { // from class: org.jsoup.parser.TokeniserState.8
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            char d = aVar.m1909d();
            if (d == '!') {
                hVar.m1732b(MarkupDeclarationOpen);
            } else if (d == '/') {
                hVar.m1732b(EndTagOpen);
            } else if (d == '?') {
                hVar.m1724f();
                hVar.m1732b(BogusComment);
            } else if (aVar.m1890s()) {
                hVar.m1737a(true);
                hVar.m1738a(TagName);
            } else {
                hVar.m1728c(this);
                hVar.m1742a(C19749ac.f60354d);
                hVar.m1738a(Data);
            }
        }
    },
    EndTagOpen { // from class: org.jsoup.parser.TokeniserState.9
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            if (aVar.m1913c()) {
                hVar.m1726d(this);
                hVar.m1740a("</");
                hVar.m1738a(Data);
            } else if (aVar.m1890s()) {
                hVar.m1737a(false);
                hVar.m1738a(TagName);
            } else if (aVar.m1912c(C19749ac.f60355e)) {
                hVar.m1728c(this);
                hVar.m1732b(Data);
            } else {
                hVar.m1728c(this);
                hVar.m1724f();
                hVar.m1732b(BogusComment);
            }
        }
    },
    TagName { // from class: org.jsoup.parser.TokeniserState.10
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            hVar.f66092e.m1944b(aVar.m1896m());
            char e = aVar.m1906e();
            if (e != 0) {
                if (e != ' ') {
                    if (e != '/') {
                        if (e == '<') {
                            aVar.m1904f();
                            hVar.m1728c(this);
                        } else if (e != '>') {
                            if (e == 65535) {
                                hVar.m1726d(this);
                                hVar.m1738a(Data);
                                return;
                            } else if (!(e == '\t' || e == '\n' || e == '\f' || e == '\r')) {
                                hVar.f66092e.m1950a(e);
                                return;
                            }
                        }
                        hVar.m1730c();
                        hVar.m1738a(Data);
                        return;
                    }
                    hVar.m1738a(SelfClosingStartTag);
                    return;
                }
                hVar.m1738a(BeforeAttributeName);
                return;
            }
            hVar.f66092e.m1944b(TokeniserState.f66018b);
        }
    },
    RcdataLessthanSign { // from class: org.jsoup.parser.TokeniserState.11
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            if (aVar.m1912c(C4781d.f14060a)) {
                hVar.m1721i();
                hVar.m1732b(RCDATAEndTagOpen);
                return;
            }
            if (aVar.m1890s() && hVar.m1719k() != null) {
                if (!aVar.m1903f("</" + hVar.m1719k())) {
                    hVar.f66092e = hVar.m1737a(false).m1949a(hVar.m1719k());
                    hVar.m1730c();
                    aVar.m1904f();
                    hVar.m1738a(Data);
                    return;
                }
            }
            hVar.m1740a("<");
            hVar.m1738a(Rcdata);
        }
    },
    RCDATAEndTagOpen { // from class: org.jsoup.parser.TokeniserState.12
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            if (aVar.m1890s()) {
                hVar.m1737a(false);
                hVar.f66092e.m1950a(aVar.m1909d());
                hVar.f66091d.append(aVar.m1909d());
                hVar.m1732b(RCDATAEndTagName);
                return;
            }
            hVar.m1740a("</");
            hVar.m1738a(Rcdata);
        }
    },
    RCDATAEndTagName { // from class: org.jsoup.parser.TokeniserState.13
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            if (aVar.m1890s()) {
                String o = aVar.m1894o();
                hVar.f66092e.m1944b(o);
                hVar.f66091d.append(o);
                return;
            }
            char e = aVar.m1906e();
            if (e == '\t' || e == '\n' || e == '\f' || e == '\r' || e == ' ') {
                if (hVar.m1720j()) {
                    hVar.m1738a(BeforeAttributeName);
                } else {
                    m1926a(hVar, aVar);
                }
            } else if (e != '/') {
                if (e != '>') {
                    m1926a(hVar, aVar);
                } else if (hVar.m1720j()) {
                    hVar.m1730c();
                    hVar.m1738a(Data);
                } else {
                    m1926a(hVar, aVar);
                }
            } else if (hVar.m1720j()) {
                hVar.m1738a(SelfClosingStartTag);
            } else {
                m1926a(hVar, aVar);
            }
        }

        /* renamed from: a */
        private void m1926a(C21353h hVar, C21346a aVar) {
            hVar.m1740a("</" + hVar.f66091d.toString());
            aVar.m1904f();
            hVar.m1738a(Rcdata);
        }
    },
    RawtextLessthanSign { // from class: org.jsoup.parser.TokeniserState.14
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            if (aVar.m1912c(C4781d.f14060a)) {
                hVar.m1721i();
                hVar.m1732b(RawtextEndTagOpen);
                return;
            }
            hVar.m1742a(C19749ac.f60354d);
            hVar.m1738a(Rawtext);
        }
    },
    RawtextEndTagOpen { // from class: org.jsoup.parser.TokeniserState.15
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            TokeniserState.m1928b(hVar, aVar, RawtextEndTagName, Rawtext);
        }
    },
    RawtextEndTagName { // from class: org.jsoup.parser.TokeniserState.16
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            TokeniserState.m1930a(hVar, aVar, Rawtext);
        }
    },
    ScriptDataLessthanSign { // from class: org.jsoup.parser.TokeniserState.17
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            char e = aVar.m1906e();
            if (e == '!') {
                hVar.m1740a("<!");
                hVar.m1738a(ScriptDataEscapeStart);
            } else if (e == '/') {
                hVar.m1721i();
                hVar.m1738a(ScriptDataEndTagOpen);
            } else if (e != 65535) {
                hVar.m1740a("<");
                aVar.m1904f();
                hVar.m1738a(ScriptData);
            } else {
                hVar.m1740a("<");
                hVar.m1726d(this);
                hVar.m1738a(Data);
            }
        }
    },
    ScriptDataEndTagOpen { // from class: org.jsoup.parser.TokeniserState.18
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            TokeniserState.m1928b(hVar, aVar, ScriptDataEndTagName, ScriptData);
        }
    },
    ScriptDataEndTagName { // from class: org.jsoup.parser.TokeniserState.19
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            TokeniserState.m1930a(hVar, aVar, ScriptData);
        }
    },
    ScriptDataEscapeStart { // from class: org.jsoup.parser.TokeniserState.20
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            if (aVar.m1912c('-')) {
                hVar.m1742a('-');
                hVar.m1732b(ScriptDataEscapeStartDash);
                return;
            }
            hVar.m1738a(ScriptData);
        }
    },
    ScriptDataEscapeStartDash { // from class: org.jsoup.parser.TokeniserState.21
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            if (aVar.m1912c('-')) {
                hVar.m1742a('-');
                hVar.m1732b(ScriptDataEscapedDashDash);
                return;
            }
            hVar.m1738a(ScriptData);
        }
    },
    ScriptDataEscaped { // from class: org.jsoup.parser.TokeniserState.22
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            if (aVar.m1913c()) {
                hVar.m1726d(this);
                hVar.m1738a(Data);
                return;
            }
            char d = aVar.m1909d();
            if (d == 0) {
                hVar.m1728c(this);
                aVar.m1902g();
                hVar.m1742a((char) 65533);
            } else if (d == '-') {
                hVar.m1742a('-');
                hVar.m1732b(ScriptDataEscapedDash);
            } else if (d != '<') {
                hVar.m1740a(aVar.m1920a('-', C19749ac.f60354d, 0));
            } else {
                hVar.m1732b(ScriptDataEscapedLessthanSign);
            }
        }
    },
    ScriptDataEscapedDash { // from class: org.jsoup.parser.TokeniserState.23
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            if (aVar.m1913c()) {
                hVar.m1726d(this);
                hVar.m1738a(Data);
                return;
            }
            char e = aVar.m1906e();
            if (e == 0) {
                hVar.m1728c(this);
                hVar.m1742a((char) 65533);
                hVar.m1738a(ScriptDataEscaped);
            } else if (e == '-') {
                hVar.m1742a(e);
                hVar.m1738a(ScriptDataEscapedDashDash);
            } else if (e != '<') {
                hVar.m1742a(e);
                hVar.m1738a(ScriptDataEscaped);
            } else {
                hVar.m1738a(ScriptDataEscapedLessthanSign);
            }
        }
    },
    ScriptDataEscapedDashDash { // from class: org.jsoup.parser.TokeniserState.24
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            if (aVar.m1913c()) {
                hVar.m1726d(this);
                hVar.m1738a(Data);
                return;
            }
            char e = aVar.m1906e();
            if (e == 0) {
                hVar.m1728c(this);
                hVar.m1742a((char) 65533);
                hVar.m1738a(ScriptDataEscaped);
            } else if (e == '-') {
                hVar.m1742a(e);
            } else if (e == '<') {
                hVar.m1738a(ScriptDataEscapedLessthanSign);
            } else if (e != '>') {
                hVar.m1742a(e);
                hVar.m1738a(ScriptDataEscaped);
            } else {
                hVar.m1742a(e);
                hVar.m1738a(ScriptData);
            }
        }
    },
    ScriptDataEscapedLessthanSign { // from class: org.jsoup.parser.TokeniserState.25
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            if (aVar.m1890s()) {
                hVar.m1721i();
                hVar.f66091d.append(aVar.m1909d());
                hVar.m1740a("<" + aVar.m1909d());
                hVar.m1732b(ScriptDataDoubleEscapeStart);
            } else if (aVar.m1912c(C4781d.f14060a)) {
                hVar.m1721i();
                hVar.m1732b(ScriptDataEscapedEndTagOpen);
            } else {
                hVar.m1742a(C19749ac.f60354d);
                hVar.m1738a(ScriptDataEscaped);
            }
        }
    },
    ScriptDataEscapedEndTagOpen { // from class: org.jsoup.parser.TokeniserState.26
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            if (aVar.m1890s()) {
                hVar.m1737a(false);
                hVar.f66092e.m1950a(aVar.m1909d());
                hVar.f66091d.append(aVar.m1909d());
                hVar.m1732b(ScriptDataEscapedEndTagName);
                return;
            }
            hVar.m1740a("</");
            hVar.m1738a(ScriptDataEscaped);
        }
    },
    ScriptDataEscapedEndTagName { // from class: org.jsoup.parser.TokeniserState.27
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            TokeniserState.m1930a(hVar, aVar, ScriptDataEscaped);
        }
    },
    ScriptDataDoubleEscapeStart { // from class: org.jsoup.parser.TokeniserState.28
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            TokeniserState.m1927c(hVar, aVar, ScriptDataDoubleEscaped, ScriptDataEscaped);
        }
    },
    ScriptDataDoubleEscaped { // from class: org.jsoup.parser.TokeniserState.29
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            char d = aVar.m1909d();
            if (d == 0) {
                hVar.m1728c(this);
                aVar.m1902g();
                hVar.m1742a((char) 65533);
            } else if (d == '-') {
                hVar.m1742a(d);
                hVar.m1732b(ScriptDataDoubleEscapedDash);
            } else if (d == '<') {
                hVar.m1742a(d);
                hVar.m1732b(ScriptDataDoubleEscapedLessthanSign);
            } else if (d != 65535) {
                hVar.m1740a(aVar.m1920a('-', C19749ac.f60354d, 0));
            } else {
                hVar.m1726d(this);
                hVar.m1738a(Data);
            }
        }
    },
    ScriptDataDoubleEscapedDash { // from class: org.jsoup.parser.TokeniserState.30
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            char e = aVar.m1906e();
            if (e == 0) {
                hVar.m1728c(this);
                hVar.m1742a((char) 65533);
                hVar.m1738a(ScriptDataDoubleEscaped);
            } else if (e == '-') {
                hVar.m1742a(e);
                hVar.m1738a(ScriptDataDoubleEscapedDashDash);
            } else if (e == '<') {
                hVar.m1742a(e);
                hVar.m1738a(ScriptDataDoubleEscapedLessthanSign);
            } else if (e != 65535) {
                hVar.m1742a(e);
                hVar.m1738a(ScriptDataDoubleEscaped);
            } else {
                hVar.m1726d(this);
                hVar.m1738a(Data);
            }
        }
    },
    ScriptDataDoubleEscapedDashDash { // from class: org.jsoup.parser.TokeniserState.31
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            char e = aVar.m1906e();
            if (e == 0) {
                hVar.m1728c(this);
                hVar.m1742a((char) 65533);
                hVar.m1738a(ScriptDataDoubleEscaped);
            } else if (e == '-') {
                hVar.m1742a(e);
            } else if (e == '<') {
                hVar.m1742a(e);
                hVar.m1738a(ScriptDataDoubleEscapedLessthanSign);
            } else if (e == '>') {
                hVar.m1742a(e);
                hVar.m1738a(ScriptData);
            } else if (e != 65535) {
                hVar.m1742a(e);
                hVar.m1738a(ScriptDataDoubleEscaped);
            } else {
                hVar.m1726d(this);
                hVar.m1738a(Data);
            }
        }
    },
    ScriptDataDoubleEscapedLessthanSign { // from class: org.jsoup.parser.TokeniserState.32
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            if (aVar.m1912c(C4781d.f14060a)) {
                hVar.m1742a(C4781d.f14060a);
                hVar.m1721i();
                hVar.m1732b(ScriptDataDoubleEscapeEnd);
                return;
            }
            hVar.m1738a(ScriptDataDoubleEscaped);
        }
    },
    ScriptDataDoubleEscapeEnd { // from class: org.jsoup.parser.TokeniserState.33
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            TokeniserState.m1927c(hVar, aVar, ScriptDataEscaped, ScriptDataDoubleEscaped);
        }
    },
    BeforeAttributeName { // from class: org.jsoup.parser.TokeniserState.34
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            char e = aVar.m1906e();
            if (e == 0) {
                aVar.m1904f();
                hVar.m1728c(this);
                hVar.f66092e.m1939p();
                hVar.m1738a(AttributeName);
            } else if (e != ' ') {
                if (!(e == '\"' || e == '\'')) {
                    if (e == '/') {
                        hVar.m1738a(SelfClosingStartTag);
                        return;
                    } else if (e == 65535) {
                        hVar.m1726d(this);
                        hVar.m1738a(Data);
                        return;
                    } else if (e != '\t' && e != '\n' && e != '\f' && e != '\r') {
                        switch (e) {
                            case '<':
                                aVar.m1904f();
                                hVar.m1728c(this);
                                hVar.m1730c();
                                hVar.m1738a(Data);
                                return;
                            case '=':
                                break;
                            case '>':
                                hVar.m1730c();
                                hVar.m1738a(Data);
                                return;
                            default:
                                hVar.f66092e.m1939p();
                                aVar.m1904f();
                                hVar.m1738a(AttributeName);
                                return;
                        }
                    } else {
                        return;
                    }
                }
                hVar.m1728c(this);
                hVar.f66092e.m1939p();
                hVar.f66092e.m1945b(e);
                hVar.m1738a(AttributeName);
            }
        }
    },
    AttributeName { // from class: org.jsoup.parser.TokeniserState.35
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            hVar.f66092e.m1942c(aVar.m1914b(attributeNameCharsSorted));
            char e = aVar.m1906e();
            if (e != 0) {
                if (e != ' ') {
                    if (!(e == '\"' || e == '\'')) {
                        if (e == '/') {
                            hVar.m1738a(SelfClosingStartTag);
                            return;
                        } else if (e == 65535) {
                            hVar.m1726d(this);
                            hVar.m1738a(Data);
                            return;
                        } else if (!(e == '\t' || e == '\n' || e == '\f' || e == '\r')) {
                            switch (e) {
                                case '<':
                                    break;
                                case '=':
                                    hVar.m1738a(BeforeAttributeValue);
                                    return;
                                case '>':
                                    hVar.m1730c();
                                    hVar.m1738a(Data);
                                    return;
                                default:
                                    hVar.f66092e.m1945b(e);
                                    return;
                            }
                        }
                    }
                    hVar.m1728c(this);
                    hVar.f66092e.m1945b(e);
                    return;
                }
                hVar.m1738a(AfterAttributeName);
                return;
            }
            hVar.m1728c(this);
            hVar.f66092e.m1945b((char) 65533);
        }
    },
    AfterAttributeName { // from class: org.jsoup.parser.TokeniserState.36
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            char e = aVar.m1906e();
            if (e == 0) {
                hVar.m1728c(this);
                hVar.f66092e.m1945b((char) 65533);
                hVar.m1738a(AttributeName);
            } else if (e != ' ') {
                if (!(e == '\"' || e == '\'')) {
                    if (e == '/') {
                        hVar.m1738a(SelfClosingStartTag);
                        return;
                    } else if (e == 65535) {
                        hVar.m1726d(this);
                        hVar.m1738a(Data);
                        return;
                    } else if (e != '\t' && e != '\n' && e != '\f' && e != '\r') {
                        switch (e) {
                            case '<':
                                break;
                            case '=':
                                hVar.m1738a(BeforeAttributeValue);
                                return;
                            case '>':
                                hVar.m1730c();
                                hVar.m1738a(Data);
                                return;
                            default:
                                hVar.f66092e.m1939p();
                                aVar.m1904f();
                                hVar.m1738a(AttributeName);
                                return;
                        }
                    } else {
                        return;
                    }
                }
                hVar.m1728c(this);
                hVar.f66092e.m1939p();
                hVar.f66092e.m1945b(e);
                hVar.m1738a(AttributeName);
            }
        }
    },
    BeforeAttributeValue { // from class: org.jsoup.parser.TokeniserState.37
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            char e = aVar.m1906e();
            if (e == 0) {
                hVar.m1728c(this);
                hVar.f66092e.m1943c((char) 65533);
                hVar.m1738a(AttributeValue_unquoted);
            } else if (e == ' ') {
            } else {
                if (e != '\"') {
                    if (e != '`') {
                        if (e == 65535) {
                            hVar.m1726d(this);
                            hVar.m1730c();
                            hVar.m1738a(Data);
                            return;
                        } else if (e != '\t' && e != '\n' && e != '\f' && e != '\r') {
                            if (e == '&') {
                                aVar.m1904f();
                                hVar.m1738a(AttributeValue_unquoted);
                                return;
                            } else if (e != '\'') {
                                switch (e) {
                                    case '<':
                                    case '=':
                                        break;
                                    case '>':
                                        hVar.m1728c(this);
                                        hVar.m1730c();
                                        hVar.m1738a(Data);
                                        return;
                                    default:
                                        aVar.m1904f();
                                        hVar.m1738a(AttributeValue_unquoted);
                                        return;
                                }
                            } else {
                                hVar.m1738a(AttributeValue_singleQuoted);
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    hVar.m1728c(this);
                    hVar.f66092e.m1943c(e);
                    hVar.m1738a(AttributeValue_unquoted);
                    return;
                }
                hVar.m1738a(AttributeValue_doubleQuoted);
            }
        }
    },
    AttributeValue_doubleQuoted { // from class: org.jsoup.parser.TokeniserState.38
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            String b = aVar.m1914b(attributeDoubleValueCharsSorted);
            if (b.length() > 0) {
                hVar.f66092e.m1941d(b);
            } else {
                hVar.f66092e.m1933v();
            }
            char e = aVar.m1906e();
            if (e == 0) {
                hVar.m1728c(this);
                hVar.f66092e.m1943c((char) 65533);
            } else if (e == '\"') {
                hVar.m1738a(AfterAttributeValue_quoted);
            } else if (e == '&') {
                int[] a = hVar.m1741a(Character.valueOf(C19749ac.f60351a), true);
                if (a != null) {
                    hVar.f66092e.m1947a(a);
                } else {
                    hVar.f66092e.m1943c(C19749ac.f60353c);
                }
            } else if (e != 65535) {
                hVar.f66092e.m1943c(e);
            } else {
                hVar.m1726d(this);
                hVar.m1738a(Data);
            }
        }
    },
    AttributeValue_singleQuoted { // from class: org.jsoup.parser.TokeniserState.39
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            String b = aVar.m1914b(attributeSingleValueCharsSorted);
            if (b.length() > 0) {
                hVar.f66092e.m1941d(b);
            } else {
                hVar.f66092e.m1933v();
            }
            char e = aVar.m1906e();
            if (e == 0) {
                hVar.m1728c(this);
                hVar.f66092e.m1943c((char) 65533);
            } else if (e == 65535) {
                hVar.m1726d(this);
                hVar.m1738a(Data);
            } else if (e == '&') {
                int[] a = hVar.m1741a('\'', true);
                if (a != null) {
                    hVar.f66092e.m1947a(a);
                } else {
                    hVar.f66092e.m1943c(C19749ac.f60353c);
                }
            } else if (e != '\'') {
                hVar.f66092e.m1943c(e);
            } else {
                hVar.m1738a(AfterAttributeValue_quoted);
            }
        }
    },
    AttributeValue_unquoted { // from class: org.jsoup.parser.TokeniserState.40
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            String b = aVar.m1914b(attributeValueUnquoted);
            if (b.length() > 0) {
                hVar.f66092e.m1941d(b);
            }
            char e = aVar.m1906e();
            if (e != 0) {
                if (e != ' ') {
                    if (!(e == '\"' || e == '`')) {
                        if (e == 65535) {
                            hVar.m1726d(this);
                            hVar.m1738a(Data);
                            return;
                        } else if (!(e == '\t' || e == '\n' || e == '\f' || e == '\r')) {
                            if (e == '&') {
                                int[] a = hVar.m1741a(Character.valueOf(C19749ac.f60355e), true);
                                if (a != null) {
                                    hVar.f66092e.m1947a(a);
                                    return;
                                } else {
                                    hVar.f66092e.m1943c(C19749ac.f60353c);
                                    return;
                                }
                            } else if (e != '\'') {
                                switch (e) {
                                    case '<':
                                    case '=':
                                        break;
                                    case '>':
                                        hVar.m1730c();
                                        hVar.m1738a(Data);
                                        return;
                                    default:
                                        hVar.f66092e.m1943c(e);
                                        return;
                                }
                            }
                        }
                    }
                    hVar.m1728c(this);
                    hVar.f66092e.m1943c(e);
                    return;
                }
                hVar.m1738a(BeforeAttributeName);
                return;
            }
            hVar.m1728c(this);
            hVar.f66092e.m1943c((char) 65533);
        }
    },
    AfterAttributeValue_quoted { // from class: org.jsoup.parser.TokeniserState.41
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            char e = aVar.m1906e();
            if (e == '\t' || e == '\n' || e == '\f' || e == '\r' || e == ' ') {
                hVar.m1738a(BeforeAttributeName);
            } else if (e == '/') {
                hVar.m1738a(SelfClosingStartTag);
            } else if (e == '>') {
                hVar.m1730c();
                hVar.m1738a(Data);
            } else if (e != 65535) {
                aVar.m1904f();
                hVar.m1728c(this);
                hVar.m1738a(BeforeAttributeName);
            } else {
                hVar.m1726d(this);
                hVar.m1738a(Data);
            }
        }
    },
    SelfClosingStartTag { // from class: org.jsoup.parser.TokeniserState.42
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            char e = aVar.m1906e();
            if (e == '>') {
                hVar.f66092e.f66010d = true;
                hVar.m1730c();
                hVar.m1738a(Data);
            } else if (e != 65535) {
                aVar.m1904f();
                hVar.m1728c(this);
                hVar.m1738a(BeforeAttributeName);
            } else {
                hVar.m1726d(this);
                hVar.m1738a(Data);
            }
        }
    },
    BogusComment { // from class: org.jsoup.parser.TokeniserState.43
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            aVar.m1904f();
            hVar.f66097j.m1959a(aVar.m1916b(C19749ac.f60355e));
            char e = aVar.m1906e();
            if (e == '>' || e == 65535) {
                hVar.m1725e();
                hVar.m1738a(Data);
            }
        }
    },
    MarkupDeclarationOpen { // from class: org.jsoup.parser.TokeniserState.44
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            if (aVar.m1908d("--")) {
                hVar.m1727d();
                hVar.m1738a(CommentStart);
            } else if (aVar.m1905e("DOCTYPE")) {
                hVar.m1738a(Doctype);
            } else if (aVar.m1908d("[CDATA[")) {
                hVar.m1721i();
                hVar.m1738a(CdataSection);
            } else {
                hVar.m1728c(this);
                hVar.m1724f();
                hVar.m1732b(BogusComment);
            }
        }
    },
    CommentStart { // from class: org.jsoup.parser.TokeniserState.45
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            char e = aVar.m1906e();
            if (e == 0) {
                hVar.m1728c(this);
                hVar.f66097j.m1960a((char) 65533);
                hVar.m1738a(Comment);
            } else if (e == '-') {
                hVar.m1738a(CommentStartDash);
            } else if (e == '>') {
                hVar.m1728c(this);
                hVar.m1725e();
                hVar.m1738a(Data);
            } else if (e != 65535) {
                aVar.m1904f();
                hVar.m1738a(Comment);
            } else {
                hVar.m1726d(this);
                hVar.m1725e();
                hVar.m1738a(Data);
            }
        }
    },
    CommentStartDash { // from class: org.jsoup.parser.TokeniserState.46
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            char e = aVar.m1906e();
            if (e == 0) {
                hVar.m1728c(this);
                hVar.f66097j.m1960a((char) 65533);
                hVar.m1738a(Comment);
            } else if (e == '-') {
                hVar.m1738a(CommentStartDash);
            } else if (e == '>') {
                hVar.m1728c(this);
                hVar.m1725e();
                hVar.m1738a(Data);
            } else if (e != 65535) {
                hVar.f66097j.m1960a(e);
                hVar.m1738a(Comment);
            } else {
                hVar.m1726d(this);
                hVar.m1725e();
                hVar.m1738a(Data);
            }
        }
    },
    Comment { // from class: org.jsoup.parser.TokeniserState.47
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            char d = aVar.m1909d();
            if (d == 0) {
                hVar.m1728c(this);
                aVar.m1902g();
                hVar.f66097j.m1960a((char) 65533);
            } else if (d == '-') {
                hVar.m1732b(CommentEndDash);
            } else if (d != 65535) {
                hVar.f66097j.m1959a(aVar.m1920a('-', 0));
            } else {
                hVar.m1726d(this);
                hVar.m1725e();
                hVar.m1738a(Data);
            }
        }
    },
    CommentEndDash { // from class: org.jsoup.parser.TokeniserState.48
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            char e = aVar.m1906e();
            if (e == 0) {
                hVar.m1728c(this);
                hVar.f66097j.m1960a('-').m1960a((char) 65533);
                hVar.m1738a(Comment);
            } else if (e == '-') {
                hVar.m1738a(CommentEnd);
            } else if (e != 65535) {
                hVar.f66097j.m1960a('-').m1960a(e);
                hVar.m1738a(Comment);
            } else {
                hVar.m1726d(this);
                hVar.m1725e();
                hVar.m1738a(Data);
            }
        }
    },
    CommentEnd { // from class: org.jsoup.parser.TokeniserState.49
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            char e = aVar.m1906e();
            if (e == 0) {
                hVar.m1728c(this);
                hVar.f66097j.m1959a("--").m1960a((char) 65533);
                hVar.m1738a(Comment);
            } else if (e == '!') {
                hVar.m1728c(this);
                hVar.m1738a(CommentEndBang);
            } else if (e == '-') {
                hVar.m1728c(this);
                hVar.f66097j.m1960a('-');
            } else if (e == '>') {
                hVar.m1725e();
                hVar.m1738a(Data);
            } else if (e != 65535) {
                hVar.m1728c(this);
                hVar.f66097j.m1959a("--").m1960a(e);
                hVar.m1738a(Comment);
            } else {
                hVar.m1726d(this);
                hVar.m1725e();
                hVar.m1738a(Data);
            }
        }
    },
    CommentEndBang { // from class: org.jsoup.parser.TokeniserState.50
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            char e = aVar.m1906e();
            if (e == 0) {
                hVar.m1728c(this);
                hVar.f66097j.m1959a("--!").m1960a((char) 65533);
                hVar.m1738a(Comment);
            } else if (e == '-') {
                hVar.f66097j.m1959a("--!");
                hVar.m1738a(CommentEndDash);
            } else if (e == '>') {
                hVar.m1725e();
                hVar.m1738a(Data);
            } else if (e != 65535) {
                hVar.f66097j.m1959a("--!").m1960a(e);
                hVar.m1738a(Comment);
            } else {
                hVar.m1726d(this);
                hVar.m1725e();
                hVar.m1738a(Data);
            }
        }
    },
    Doctype { // from class: org.jsoup.parser.TokeniserState.51
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            char e = aVar.m1906e();
            if (e == '\t' || e == '\n' || e == '\f' || e == '\r' || e == ' ') {
                hVar.m1738a(BeforeDoctypeName);
                return;
            }
            if (e != '>') {
                if (e != 65535) {
                    hVar.m1728c(this);
                    hVar.m1738a(BeforeDoctypeName);
                    return;
                }
                hVar.m1726d(this);
            }
            hVar.m1728c(this);
            hVar.m1723g();
            hVar.f66096i.f66007f = true;
            hVar.m1722h();
            hVar.m1738a(Data);
        }
    },
    BeforeDoctypeName { // from class: org.jsoup.parser.TokeniserState.52
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            if (aVar.m1890s()) {
                hVar.m1723g();
                hVar.m1738a(DoctypeName);
                return;
            }
            char e = aVar.m1906e();
            if (e == 0) {
                hVar.m1728c(this);
                hVar.m1723g();
                hVar.f66096i.f66003b.append((char) 65533);
                hVar.m1738a(DoctypeName);
            } else if (e == ' ') {
            } else {
                if (e == 65535) {
                    hVar.m1726d(this);
                    hVar.m1723g();
                    hVar.f66096i.f66007f = true;
                    hVar.m1722h();
                    hVar.m1738a(Data);
                } else if (e != '\t' && e != '\n' && e != '\f' && e != '\r') {
                    hVar.m1723g();
                    hVar.f66096i.f66003b.append(e);
                    hVar.m1738a(DoctypeName);
                }
            }
        }
    },
    DoctypeName { // from class: org.jsoup.parser.TokeniserState.53
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            if (aVar.m1890s()) {
                hVar.f66096i.f66003b.append(aVar.m1894o());
                return;
            }
            char e = aVar.m1906e();
            if (e != 0) {
                if (e != ' ') {
                    if (e == '>') {
                        hVar.m1722h();
                        hVar.m1738a(Data);
                        return;
                    } else if (e == 65535) {
                        hVar.m1726d(this);
                        hVar.f66096i.f66007f = true;
                        hVar.m1722h();
                        hVar.m1738a(Data);
                        return;
                    } else if (!(e == '\t' || e == '\n' || e == '\f' || e == '\r')) {
                        hVar.f66096i.f66003b.append(e);
                        return;
                    }
                }
                hVar.m1738a(AfterDoctypeName);
                return;
            }
            hVar.m1728c(this);
            hVar.f66096i.f66003b.append((char) 65533);
        }
    },
    AfterDoctypeName { // from class: org.jsoup.parser.TokeniserState.54
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            if (aVar.m1913c()) {
                hVar.m1726d(this);
                hVar.f66096i.f66007f = true;
                hVar.m1722h();
                hVar.m1738a(Data);
            } else if (aVar.m1910c('\t', '\n', '\r', '\f', ' ')) {
                aVar.m1902g();
            } else if (aVar.m1912c(C19749ac.f60355e)) {
                hVar.m1722h();
                hVar.m1732b(Data);
            } else if (aVar.m1905e(C21235f.f65937a)) {
                hVar.f66096i.f66004c = C21235f.f65937a;
                hVar.m1738a(AfterDoctypePublicKeyword);
            } else if (aVar.m1905e(C21235f.f65938b)) {
                hVar.f66096i.f66004c = C21235f.f65938b;
                hVar.m1738a(AfterDoctypeSystemKeyword);
            } else {
                hVar.m1728c(this);
                hVar.f66096i.f66007f = true;
                hVar.m1732b(BogusDoctype);
            }
        }
    },
    AfterDoctypePublicKeyword { // from class: org.jsoup.parser.TokeniserState.55
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            char e = aVar.m1906e();
            if (e == '\t' || e == '\n' || e == '\f' || e == '\r' || e == ' ') {
                hVar.m1738a(BeforeDoctypePublicIdentifier);
            } else if (e == '\"') {
                hVar.m1728c(this);
                hVar.m1738a(DoctypePublicIdentifier_doubleQuoted);
            } else if (e == '\'') {
                hVar.m1728c(this);
                hVar.m1738a(DoctypePublicIdentifier_singleQuoted);
            } else if (e == '>') {
                hVar.m1728c(this);
                hVar.f66096i.f66007f = true;
                hVar.m1722h();
                hVar.m1738a(Data);
            } else if (e != 65535) {
                hVar.m1728c(this);
                hVar.f66096i.f66007f = true;
                hVar.m1738a(BogusDoctype);
            } else {
                hVar.m1726d(this);
                hVar.f66096i.f66007f = true;
                hVar.m1722h();
                hVar.m1738a(Data);
            }
        }
    },
    BeforeDoctypePublicIdentifier { // from class: org.jsoup.parser.TokeniserState.56
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            char e = aVar.m1906e();
            if (e != '\t' && e != '\n' && e != '\f' && e != '\r' && e != ' ') {
                if (e == '\"') {
                    hVar.m1738a(DoctypePublicIdentifier_doubleQuoted);
                } else if (e == '\'') {
                    hVar.m1738a(DoctypePublicIdentifier_singleQuoted);
                } else if (e == '>') {
                    hVar.m1728c(this);
                    hVar.f66096i.f66007f = true;
                    hVar.m1722h();
                    hVar.m1738a(Data);
                } else if (e != 65535) {
                    hVar.m1728c(this);
                    hVar.f66096i.f66007f = true;
                    hVar.m1738a(BogusDoctype);
                } else {
                    hVar.m1726d(this);
                    hVar.f66096i.f66007f = true;
                    hVar.m1722h();
                    hVar.m1738a(Data);
                }
            }
        }
    },
    DoctypePublicIdentifier_doubleQuoted { // from class: org.jsoup.parser.TokeniserState.57
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            char e = aVar.m1906e();
            if (e == 0) {
                hVar.m1728c(this);
                hVar.f66096i.f66005d.append((char) 65533);
            } else if (e == '\"') {
                hVar.m1738a(AfterDoctypePublicIdentifier);
            } else if (e == '>') {
                hVar.m1728c(this);
                hVar.f66096i.f66007f = true;
                hVar.m1722h();
                hVar.m1738a(Data);
            } else if (e != 65535) {
                hVar.f66096i.f66005d.append(e);
            } else {
                hVar.m1726d(this);
                hVar.f66096i.f66007f = true;
                hVar.m1722h();
                hVar.m1738a(Data);
            }
        }
    },
    DoctypePublicIdentifier_singleQuoted { // from class: org.jsoup.parser.TokeniserState.58
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            char e = aVar.m1906e();
            if (e == 0) {
                hVar.m1728c(this);
                hVar.f66096i.f66005d.append((char) 65533);
            } else if (e == '\'') {
                hVar.m1738a(AfterDoctypePublicIdentifier);
            } else if (e == '>') {
                hVar.m1728c(this);
                hVar.f66096i.f66007f = true;
                hVar.m1722h();
                hVar.m1738a(Data);
            } else if (e != 65535) {
                hVar.f66096i.f66005d.append(e);
            } else {
                hVar.m1726d(this);
                hVar.f66096i.f66007f = true;
                hVar.m1722h();
                hVar.m1738a(Data);
            }
        }
    },
    AfterDoctypePublicIdentifier { // from class: org.jsoup.parser.TokeniserState.59
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            char e = aVar.m1906e();
            if (e == '\t' || e == '\n' || e == '\f' || e == '\r' || e == ' ') {
                hVar.m1738a(BetweenDoctypePublicAndSystemIdentifiers);
            } else if (e == '\"') {
                hVar.m1728c(this);
                hVar.m1738a(DoctypeSystemIdentifier_doubleQuoted);
            } else if (e == '\'') {
                hVar.m1728c(this);
                hVar.m1738a(DoctypeSystemIdentifier_singleQuoted);
            } else if (e == '>') {
                hVar.m1722h();
                hVar.m1738a(Data);
            } else if (e != 65535) {
                hVar.m1728c(this);
                hVar.f66096i.f66007f = true;
                hVar.m1738a(BogusDoctype);
            } else {
                hVar.m1726d(this);
                hVar.f66096i.f66007f = true;
                hVar.m1722h();
                hVar.m1738a(Data);
            }
        }
    },
    BetweenDoctypePublicAndSystemIdentifiers { // from class: org.jsoup.parser.TokeniserState.60
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            char e = aVar.m1906e();
            if (e != '\t' && e != '\n' && e != '\f' && e != '\r' && e != ' ') {
                if (e == '\"') {
                    hVar.m1728c(this);
                    hVar.m1738a(DoctypeSystemIdentifier_doubleQuoted);
                } else if (e == '\'') {
                    hVar.m1728c(this);
                    hVar.m1738a(DoctypeSystemIdentifier_singleQuoted);
                } else if (e == '>') {
                    hVar.m1722h();
                    hVar.m1738a(Data);
                } else if (e != 65535) {
                    hVar.m1728c(this);
                    hVar.f66096i.f66007f = true;
                    hVar.m1738a(BogusDoctype);
                } else {
                    hVar.m1726d(this);
                    hVar.f66096i.f66007f = true;
                    hVar.m1722h();
                    hVar.m1738a(Data);
                }
            }
        }
    },
    AfterDoctypeSystemKeyword { // from class: org.jsoup.parser.TokeniserState.61
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            char e = aVar.m1906e();
            if (e == '\t' || e == '\n' || e == '\f' || e == '\r' || e == ' ') {
                hVar.m1738a(BeforeDoctypeSystemIdentifier);
            } else if (e == '\"') {
                hVar.m1728c(this);
                hVar.m1738a(DoctypeSystemIdentifier_doubleQuoted);
            } else if (e == '\'') {
                hVar.m1728c(this);
                hVar.m1738a(DoctypeSystemIdentifier_singleQuoted);
            } else if (e == '>') {
                hVar.m1728c(this);
                hVar.f66096i.f66007f = true;
                hVar.m1722h();
                hVar.m1738a(Data);
            } else if (e != 65535) {
                hVar.m1728c(this);
                hVar.f66096i.f66007f = true;
                hVar.m1722h();
            } else {
                hVar.m1726d(this);
                hVar.f66096i.f66007f = true;
                hVar.m1722h();
                hVar.m1738a(Data);
            }
        }
    },
    BeforeDoctypeSystemIdentifier { // from class: org.jsoup.parser.TokeniserState.62
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            char e = aVar.m1906e();
            if (e != '\t' && e != '\n' && e != '\f' && e != '\r' && e != ' ') {
                if (e == '\"') {
                    hVar.m1738a(DoctypeSystemIdentifier_doubleQuoted);
                } else if (e == '\'') {
                    hVar.m1738a(DoctypeSystemIdentifier_singleQuoted);
                } else if (e == '>') {
                    hVar.m1728c(this);
                    hVar.f66096i.f66007f = true;
                    hVar.m1722h();
                    hVar.m1738a(Data);
                } else if (e != 65535) {
                    hVar.m1728c(this);
                    hVar.f66096i.f66007f = true;
                    hVar.m1738a(BogusDoctype);
                } else {
                    hVar.m1726d(this);
                    hVar.f66096i.f66007f = true;
                    hVar.m1722h();
                    hVar.m1738a(Data);
                }
            }
        }
    },
    DoctypeSystemIdentifier_doubleQuoted { // from class: org.jsoup.parser.TokeniserState.63
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            char e = aVar.m1906e();
            if (e == 0) {
                hVar.m1728c(this);
                hVar.f66096i.f66006e.append((char) 65533);
            } else if (e == '\"') {
                hVar.m1738a(AfterDoctypeSystemIdentifier);
            } else if (e == '>') {
                hVar.m1728c(this);
                hVar.f66096i.f66007f = true;
                hVar.m1722h();
                hVar.m1738a(Data);
            } else if (e != 65535) {
                hVar.f66096i.f66006e.append(e);
            } else {
                hVar.m1726d(this);
                hVar.f66096i.f66007f = true;
                hVar.m1722h();
                hVar.m1738a(Data);
            }
        }
    },
    DoctypeSystemIdentifier_singleQuoted { // from class: org.jsoup.parser.TokeniserState.64
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            char e = aVar.m1906e();
            if (e == 0) {
                hVar.m1728c(this);
                hVar.f66096i.f66006e.append((char) 65533);
            } else if (e == '\'') {
                hVar.m1738a(AfterDoctypeSystemIdentifier);
            } else if (e == '>') {
                hVar.m1728c(this);
                hVar.f66096i.f66007f = true;
                hVar.m1722h();
                hVar.m1738a(Data);
            } else if (e != 65535) {
                hVar.f66096i.f66006e.append(e);
            } else {
                hVar.m1726d(this);
                hVar.f66096i.f66007f = true;
                hVar.m1722h();
                hVar.m1738a(Data);
            }
        }
    },
    AfterDoctypeSystemIdentifier { // from class: org.jsoup.parser.TokeniserState.65
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            char e = aVar.m1906e();
            if (e != '\t' && e != '\n' && e != '\f' && e != '\r' && e != ' ') {
                if (e == '>') {
                    hVar.m1722h();
                    hVar.m1738a(Data);
                } else if (e != 65535) {
                    hVar.m1728c(this);
                    hVar.m1738a(BogusDoctype);
                } else {
                    hVar.m1726d(this);
                    hVar.f66096i.f66007f = true;
                    hVar.m1722h();
                    hVar.m1738a(Data);
                }
            }
        }
    },
    BogusDoctype { // from class: org.jsoup.parser.TokeniserState.66
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            char e = aVar.m1906e();
            if (e == '>') {
                hVar.m1722h();
                hVar.m1738a(Data);
            } else if (e == 65535) {
                hVar.m1722h();
                hVar.m1738a(Data);
            }
        }
    },
    CdataSection { // from class: org.jsoup.parser.TokeniserState.67
        @Override // org.jsoup.parser.TokeniserState
        void read(C21353h hVar, C21346a aVar) {
            hVar.f66091d.append(aVar.m1921a(AbstractC21512b.CDATA_END));
            if (aVar.m1908d(AbstractC21512b.CDATA_END) || aVar.m1913c()) {
                hVar.m1739a(new Token.C21271a(hVar.f66091d.toString()));
                hVar.m1738a(Data);
            }
        }
    };
    

    /* renamed from: a */
    private static final char f66017a = 65533;

    /* renamed from: c */
    private static final char f66019c = 65535;
    static final char nullChar = 0;
    static final char[] attributeSingleValueCharsSorted = {0, C19749ac.f60353c, '\''};
    static final char[] attributeDoubleValueCharsSorted = {0, C19749ac.f60351a, C19749ac.f60353c};
    static final char[] attributeNameCharsSorted = {0, '\t', '\n', '\f', '\r', ' ', C19749ac.f60351a, '\'', C4781d.f14060a, C19749ac.f60354d, '=', C19749ac.f60355e};
    static final char[] attributeValueUnquoted = {0, '\t', '\n', '\f', '\r', ' ', C19749ac.f60351a, C19749ac.f60353c, '\'', C19749ac.f60354d, '=', C19749ac.f60355e, '`'};

    /* renamed from: b */
    private static final String f66018b = String.valueOf((char) 65533);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void read(C21353h hVar, C21346a aVar);

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static void m1930a(C21353h hVar, C21346a aVar, TokeniserState tokeniserState) {
        if (aVar.m1890s()) {
            String o = aVar.m1894o();
            hVar.f66092e.m1944b(o);
            hVar.f66091d.append(o);
            return;
        }
        boolean z = true;
        if (hVar.m1720j() && !aVar.m1913c()) {
            char e = aVar.m1906e();
            if (e == '\t' || e == '\n' || e == '\f' || e == '\r' || e == ' ') {
                hVar.m1738a(BeforeAttributeName);
            } else if (e == '/') {
                hVar.m1738a(SelfClosingStartTag);
            } else if (e != '>') {
                hVar.f66091d.append(e);
            } else {
                hVar.m1730c();
                hVar.m1738a(Data);
            }
            z = false;
        }
        if (z) {
            hVar.m1740a("</" + hVar.f66091d.toString());
            hVar.m1738a(tokeniserState);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static void m1929a(C21353h hVar, C21346a aVar, TokeniserState tokeniserState, TokeniserState tokeniserState2) {
        char d = aVar.m1909d();
        if (d == 0) {
            hVar.m1728c(tokeniserState);
            aVar.m1902g();
            hVar.m1742a((char) 65533);
        } else if (d == '<') {
            hVar.m1732b(tokeniserState2);
        } else if (d != 65535) {
            hVar.m1740a(aVar.m1897l());
        } else {
            hVar.m1739a(new Token.C21275e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static void m1931a(C21353h hVar, TokeniserState tokeniserState) {
        int[] a = hVar.m1741a(null, false);
        if (a == null) {
            hVar.m1742a(C19749ac.f60353c);
        } else {
            hVar.m1735a(a);
        }
        hVar.m1738a(tokeniserState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m1928b(C21353h hVar, C21346a aVar, TokeniserState tokeniserState, TokeniserState tokeniserState2) {
        if (aVar.m1890s()) {
            hVar.m1737a(false);
            hVar.m1738a(tokeniserState);
            return;
        }
        hVar.m1740a("</");
        hVar.m1738a(tokeniserState2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m1927c(C21353h hVar, C21346a aVar, TokeniserState tokeniserState, TokeniserState tokeniserState2) {
        if (aVar.m1890s()) {
            String o = aVar.m1894o();
            hVar.f66091d.append(o);
            hVar.m1740a(o);
            return;
        }
        char e = aVar.m1906e();
        if (e == '\t' || e == '\n' || e == '\f' || e == '\r' || e == ' ' || e == '/' || e == '>') {
            if (hVar.f66091d.toString().equals("script")) {
                hVar.m1738a(tokeniserState);
            } else {
                hVar.m1738a(tokeniserState2);
            }
            hVar.m1742a(e);
            return;
        }
        aVar.m1904f();
        hVar.m1738a(tokeniserState2);
    }
}
