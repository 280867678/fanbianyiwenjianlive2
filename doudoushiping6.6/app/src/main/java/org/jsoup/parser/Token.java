package org.jsoup.parser;

import com.tomatolive.library.utils.ConstantUtils;
import org.jsoup.helper.C21220c;
import org.jsoup.nodes.C21227b;
import org.jsoup.p588a.C21200b;
import org.seamless.xml.AbstractC21512b;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class Token {

    /* renamed from: a */
    TokenType f65997a;

    /* loaded from: classes.dex */
    public enum TokenType {
        Doctype,
        StartTag,
        EndTag,
        Comment,
        Character,
        EOF
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public abstract Token mo1946b();

    private Token() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public String m1976a() {
        return getClass().getSimpleName();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m1975a(StringBuilder sb) {
        if (sb != null) {
            sb.delete(0, sb.length());
        }
    }

    /* renamed from: org.jsoup.parser.Token$d */
    /* loaded from: classes.dex */
    static final class C21274d extends Token {

        /* renamed from: b */
        final StringBuilder f66003b = new StringBuilder();

        /* renamed from: c */
        String f66004c = null;

        /* renamed from: d */
        final StringBuilder f66005d = new StringBuilder();

        /* renamed from: e */
        final StringBuilder f66006e = new StringBuilder();

        /* renamed from: f */
        boolean f66007f = false;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C21274d() {
            super();
            this.f65997a = TokenType.Doctype;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.jsoup.parser.Token
        /* renamed from: b */
        public Token mo1946b() {
            m1975a(this.f66003b);
            this.f66004c = null;
            m1975a(this.f66005d);
            m1975a(this.f66006e);
            this.f66007f = false;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: o */
        public String m1956o() {
            return this.f66003b.toString();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: p */
        public String m1955p() {
            return this.f66004c;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: q */
        public String m1954q() {
            return this.f66005d.toString();
        }

        /* renamed from: r */
        public String m1953r() {
            return this.f66006e.toString();
        }

        /* renamed from: s */
        public boolean m1952s() {
            return this.f66007f;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.jsoup.parser.Token$h */
    /* loaded from: classes.dex */
    public static abstract class AbstractC21278h extends Token {

        /* renamed from: b */
        protected String f66008b;

        /* renamed from: c */
        protected String f66009c;

        /* renamed from: e */
        C21227b f66011e;

        /* renamed from: f */
        private String f66012f;

        /* renamed from: h */
        private String f66014h;

        /* renamed from: g */
        private StringBuilder f66013g = new StringBuilder();

        /* renamed from: i */
        private boolean f66015i = false;

        /* renamed from: j */
        private boolean f66016j = false;

        /* renamed from: d */
        boolean f66010d = false;

        AbstractC21278h() {
            super();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: o */
        public AbstractC21278h mo1946b() {
            this.f66008b = null;
            this.f66009c = null;
            this.f66012f = null;
            m1975a(this.f66013g);
            this.f66014h = null;
            this.f66015i = false;
            this.f66016j = false;
            this.f66010d = false;
            this.f66011e = null;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: p */
        public final void m1939p() {
            String str;
            if (this.f66011e == null) {
                this.f66011e = new C21227b();
            }
            String str2 = this.f66012f;
            if (str2 != null) {
                this.f66012f = str2.trim();
                if (this.f66012f.length() > 0) {
                    if (this.f66016j) {
                        str = this.f66013g.length() > 0 ? this.f66013g.toString() : this.f66014h;
                    } else {
                        str = this.f66015i ? "" : null;
                    }
                    this.f66011e.m2132a(this.f66012f, str);
                }
            }
            this.f66012f = null;
            this.f66015i = false;
            this.f66016j = false;
            m1975a(this.f66013g);
            this.f66014h = null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: q */
        public final void m1938q() {
            if (this.f66012f != null) {
                m1939p();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: r */
        public final String m1937r() {
            String str = this.f66008b;
            C21220c.m2328b(str == null || str.length() == 0);
            return this.f66008b;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: s */
        public final String m1936s() {
            return this.f66009c;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public final AbstractC21278h m1949a(String str) {
            this.f66008b = str;
            this.f66009c = C21200b.m2531a(str);
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: t */
        public final boolean m1935t() {
            return this.f66010d;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: u */
        public final C21227b m1934u() {
            if (this.f66011e == null) {
                this.f66011e = new C21227b();
            }
            return this.f66011e;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public final void m1944b(String str) {
            String str2 = this.f66008b;
            if (str2 != null) {
                str = str2.concat(str);
            }
            this.f66008b = str;
            this.f66009c = C21200b.m2531a(this.f66008b);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public final void m1950a(char c) {
            m1944b(String.valueOf(c));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: c */
        public final void m1942c(String str) {
            String str2 = this.f66012f;
            if (str2 != null) {
                str = str2.concat(str);
            }
            this.f66012f = str;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public final void m1945b(char c) {
            m1942c(String.valueOf(c));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: d */
        public final void m1941d(String str) {
            m1932w();
            if (this.f66013g.length() == 0) {
                this.f66014h = str;
            } else {
                this.f66013g.append(str);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: c */
        public final void m1943c(char c) {
            m1932w();
            this.f66013g.append(c);
        }

        /* renamed from: a */
        final void m1948a(char[] cArr) {
            m1932w();
            this.f66013g.append(cArr);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public final void m1947a(int[] iArr) {
            m1932w();
            for (int i : iArr) {
                this.f66013g.appendCodePoint(i);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: v */
        public final void m1933v() {
            this.f66015i = true;
        }

        /* renamed from: w */
        private void m1932w() {
            this.f66016j = true;
            String str = this.f66014h;
            if (str != null) {
                this.f66013g.append(str);
                this.f66014h = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.jsoup.parser.Token$g */
    /* loaded from: classes.dex */
    public static final class C21277g extends AbstractC21278h {
        /* JADX INFO: Access modifiers changed from: package-private */
        public C21277g() {
            this.f65997a = TokenType.StartTag;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.jsoup.parser.Token.AbstractC21278h
        /* renamed from: o */
        public AbstractC21278h mo1946b() {
            super.mo1946b();
            this.f66011e = null;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public C21277g m1951a(String str, C21227b bVar) {
            this.f66008b = str;
            this.f66011e = bVar;
            this.f66009c = C21200b.m2531a(this.f66008b);
            return this;
        }

        public String toString() {
            if (this.f66011e == null || this.f66011e.m2136a() <= 0) {
                return "<" + m1937r() + ">";
            }
            return "<" + m1937r() + ConstantUtils.PLACEHOLDER_STR_ONE + this.f66011e.toString() + ">";
        }
    }

    /* renamed from: org.jsoup.parser.Token$f */
    /* loaded from: classes.dex */
    static final class C21276f extends AbstractC21278h {
        /* JADX INFO: Access modifiers changed from: package-private */
        public C21276f() {
            this.f65997a = TokenType.EndTag;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("</");
            sb.append(this.f66008b != null ? this.f66008b : "(unset)");
            sb.append(">");
            return sb.toString();
        }
    }

    /* renamed from: org.jsoup.parser.Token$c */
    /* loaded from: classes.dex */
    static final class C21273c extends Token {

        /* renamed from: d */
        private String f66002d;

        /* renamed from: c */
        private final StringBuilder f66001c = new StringBuilder();

        /* renamed from: b */
        boolean f66000b = false;

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.jsoup.parser.Token
        /* renamed from: b */
        public Token mo1946b() {
            m1975a(this.f66001c);
            this.f66002d = null;
            this.f66000b = false;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public C21273c() {
            super();
            this.f65997a = TokenType.Comment;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: o */
        public String m1958o() {
            String str = this.f66002d;
            return str != null ? str : this.f66001c.toString();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public final C21273c m1959a(String str) {
            m1957p();
            if (this.f66001c.length() == 0) {
                this.f66002d = str;
            } else {
                this.f66001c.append(str);
            }
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public final C21273c m1960a(char c) {
            m1957p();
            this.f66001c.append(c);
            return this;
        }

        /* renamed from: p */
        private void m1957p() {
            String str = this.f66002d;
            if (str != null) {
                this.f66001c.append(str);
                this.f66002d = null;
            }
        }

        public String toString() {
            return "<!--" + m1958o() + "-->";
        }
    }

    /* renamed from: org.jsoup.parser.Token$b */
    /* loaded from: classes.dex */
    static class C21272b extends Token {

        /* renamed from: b */
        private String f65999b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C21272b() {
            super();
            this.f65997a = TokenType.Character;
        }

        @Override // org.jsoup.parser.Token
        /* renamed from: b */
        Token mo1946b() {
            this.f65999b = null;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public C21272b m1962a(String str) {
            this.f65999b = str;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: o */
        public String m1961o() {
            return this.f65999b;
        }

        public String toString() {
            return m1961o();
        }
    }

    /* renamed from: org.jsoup.parser.Token$a */
    /* loaded from: classes.dex */
    static final class C21271a extends C21272b {
        /* JADX INFO: Access modifiers changed from: package-private */
        public C21271a(String str) {
            m1962a(str);
        }

        @Override // org.jsoup.parser.Token.C21272b
        public String toString() {
            return AbstractC21512b.CDATA_BEGIN + m1961o() + AbstractC21512b.CDATA_END;
        }
    }

    /* renamed from: org.jsoup.parser.Token$e */
    /* loaded from: classes.dex */
    static final class C21275e extends Token {
        @Override // org.jsoup.parser.Token
        /* renamed from: b */
        Token mo1946b() {
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public C21275e() {
            super();
            this.f65997a = TokenType.EOF;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final boolean m1974c() {
        return this.f65997a == TokenType.Doctype;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public final C21274d m1973d() {
        return (C21274d) this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public final boolean m1972e() {
        return this.f65997a == TokenType.StartTag;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public final C21277g m1971f() {
        return (C21277g) this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public final boolean m1970g() {
        return this.f65997a == TokenType.EndTag;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public final C21276f m1969h() {
        return (C21276f) this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public final boolean m1968i() {
        return this.f65997a == TokenType.Comment;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public final C21273c m1967j() {
        return (C21273c) this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public final boolean m1966k() {
        return this.f65997a == TokenType.Character;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public final boolean m1965l() {
        return this instanceof C21271a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public final C21272b m1964m() {
        return (C21272b) this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public final boolean m1963n() {
        return this.f65997a == TokenType.EOF;
    }
}
