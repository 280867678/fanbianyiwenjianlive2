package org.jsoup.parser;

import com.alipay.sdk.util.C2794j;
import com.tencent.tinker.android.p396dx.instruction.Opcodes;
import io.agora.rtc.Constants;
import java.util.Arrays;
import kotlin.text.C19749ac;
import org.jsoup.helper.C21220c;
import org.jsoup.nodes.Entities;
import org.jsoup.p588a.C21201c;
import org.jsoup.parser.Token;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.jsoup.parser.h */
/* loaded from: classes.dex */
public final class C21353h {

    /* renamed from: a */
    static final char f66087a = 65533;

    /* renamed from: b */
    static final int f66088b = 128;

    /* renamed from: e */
    Token.AbstractC21278h f66092e;

    /* renamed from: l */
    private final C21346a f66098l;

    /* renamed from: m */
    private final ParseErrorList f66099m;

    /* renamed from: o */
    private Token f66101o;

    /* renamed from: s */
    private String f66105s;

    /* renamed from: k */
    private static final char[] f66090k = {'\t', '\n', '\r', '\f', ' ', C19749ac.f60354d, C19749ac.f60353c};

    /* renamed from: c */
    static final int[] f66089c = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, Constants.MEDIA_ENGINE_AUDIO_EVENT_MIXING_PLAY, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, Opcodes.MUL_LONG, 382, 376};

    /* renamed from: n */
    private TokeniserState f66100n = TokeniserState.Data;

    /* renamed from: p */
    private boolean f66102p = false;

    /* renamed from: q */
    private String f66103q = null;

    /* renamed from: r */
    private StringBuilder f66104r = new StringBuilder(1024);

    /* renamed from: d */
    StringBuilder f66091d = new StringBuilder(1024);

    /* renamed from: f */
    Token.C21277g f66093f = new Token.C21277g();

    /* renamed from: g */
    Token.C21276f f66094g = new Token.C21276f();

    /* renamed from: h */
    Token.C21272b f66095h = new Token.C21272b();

    /* renamed from: i */
    Token.C21274d f66096i = new Token.C21274d();

    /* renamed from: j */
    Token.C21273c f66097j = new Token.C21273c();

    /* renamed from: t */
    private final int[] f66106t = new int[1];

    /* renamed from: u */
    private final int[] f66107u = new int[2];

    /* renamed from: l */
    boolean m1718l() {
        return true;
    }

    static {
        Arrays.sort(f66090k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C21353h(C21346a aVar, ParseErrorList parseErrorList) {
        this.f66098l = aVar;
        this.f66099m = parseErrorList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Token m1743a() {
        while (!this.f66102p) {
            this.f66100n.read(this, this.f66098l);
        }
        StringBuilder sb = this.f66104r;
        if (sb.length() != 0) {
            String sb2 = sb.toString();
            sb.delete(0, sb.length());
            this.f66103q = null;
            return this.f66095h.m1962a(sb2);
        }
        String str = this.f66103q;
        if (str != null) {
            Token.C21272b a = this.f66095h.m1962a(str);
            this.f66103q = null;
            return a;
        }
        this.f66102p = false;
        return this.f66101o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1739a(Token token) {
        C21220c.m2328b(this.f66102p);
        this.f66101o = token;
        this.f66102p = true;
        if (token.f65997a == Token.TokenType.StartTag) {
            this.f66105s = ((Token.C21277g) token).f66008b;
        } else if (token.f65997a == Token.TokenType.EndTag && ((Token.C21276f) token).f66011e != null) {
            m1733b("Attributes incorrectly present on end tag");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1740a(String str) {
        if (this.f66103q == null) {
            this.f66103q = str;
            return;
        }
        if (this.f66104r.length() == 0) {
            this.f66104r.append(this.f66103q);
        }
        this.f66104r.append(str);
    }

    /* renamed from: a */
    void m1736a(char[] cArr) {
        m1740a(String.valueOf(cArr));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1735a(int[] iArr) {
        m1740a(new String(iArr, 0, iArr.length));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1742a(char c) {
        m1740a(String.valueOf(c));
    }

    /* renamed from: b */
    TokeniserState m1734b() {
        return this.f66100n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1738a(TokeniserState tokeniserState) {
        this.f66100n = tokeniserState;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m1732b(TokeniserState tokeniserState) {
        this.f66098l.m1902g();
        this.f66100n = tokeniserState;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int[] m1741a(Character ch, boolean z) {
        int i;
        if (this.f66098l.m1913c()) {
            return null;
        }
        if ((ch != null && ch.charValue() == this.f66098l.m1909d()) || this.f66098l.m1907d(f66090k)) {
            return null;
        }
        int[] iArr = this.f66106t;
        this.f66098l.m1901h();
        if (this.f66098l.m1908d("#")) {
            boolean e = this.f66098l.m1905e("X");
            String q = e ? this.f66098l.m1892q() : this.f66098l.m1891r();
            if (q.length() == 0) {
                m1729c("numeric reference with no numerals");
                this.f66098l.m1899j();
                return null;
            }
            this.f66098l.m1900i();
            if (!this.f66098l.m1908d(C2794j.f5764b)) {
                m1729c("missing semicolon");
            }
            try {
                i = Integer.valueOf(q, e ? 16 : 10).intValue();
            } catch (NumberFormatException unused) {
                i = -1;
            }
            if (i == -1 || ((i >= 55296 && i <= 57343) || i > 1114111)) {
                m1729c("character outside of valid range");
                iArr[0] = 65533;
                return iArr;
            }
            if (i >= 128 && i < f66089c.length + 128) {
                m1729c("character is not a valid unicode code point");
                i = f66089c[i - 128];
            }
            iArr[0] = i;
            return iArr;
        }
        String p = this.f66098l.m1893p();
        boolean c = this.f66098l.m1912c(';');
        if (!(Entities.m2157b(p) || (Entities.m2163a(p) && c))) {
            this.f66098l.m1899j();
            if (c) {
                m1729c("invalid named reference");
            }
            return null;
        } else if (!z || (!this.f66098l.m1890s() && !this.f66098l.m1889t() && !this.f66098l.m1910c('=', '-', '_'))) {
            this.f66098l.m1900i();
            if (!this.f66098l.m1908d(C2794j.f5764b)) {
                m1729c("missing semicolon");
            }
            int a = Entities.m2160a(p, this.f66107u);
            if (a == 1) {
                iArr[0] = this.f66107u[0];
                return iArr;
            } else if (a == 2) {
                return this.f66107u;
            } else {
                C21220c.m2326c("Unexpected characters returned for " + p);
                return this.f66107u;
            }
        } else {
            this.f66098l.m1899j();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Token.AbstractC21278h m1737a(boolean z) {
        this.f66092e = z ? this.f66093f.mo1946b() : this.f66094g.mo1946b();
        return this.f66092e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m1730c() {
        this.f66092e.m1938q();
        m1739a(this.f66092e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m1727d() {
        this.f66097j.mo1946b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m1725e() {
        m1739a(this.f66097j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m1724f() {
        this.f66097j.mo1946b();
        this.f66097j.f66000b = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void m1723g() {
        this.f66096i.mo1946b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public void m1722h() {
        m1739a(this.f66096i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public void m1721i() {
        Token.m1975a(this.f66091d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public boolean m1720j() {
        return this.f66105s != null && this.f66092e.m1937r().equalsIgnoreCase(this.f66105s);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public String m1719k() {
        return this.f66105s;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m1728c(TokeniserState tokeniserState) {
        if (this.f66099m.canAddError()) {
            this.f66099m.add(new C21348c(this.f66098l.m1917b(), "Unexpected character '%s' in input state [%s]", Character.valueOf(this.f66098l.m1909d()), tokeniserState));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m1726d(TokeniserState tokeniserState) {
        if (this.f66099m.canAddError()) {
            this.f66099m.add(new C21348c(this.f66098l.m1917b(), "Unexpectedly reached end of file (EOF) in input state [%s]", tokeniserState));
        }
    }

    /* renamed from: c */
    private void m1729c(String str) {
        if (this.f66099m.canAddError()) {
            this.f66099m.add(new C21348c(this.f66098l.m1917b(), "Invalid character reference: %s", str));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m1733b(String str) {
        if (this.f66099m.canAddError()) {
            this.f66099m.add(new C21348c(this.f66098l.m1917b(), str));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public String m1731b(boolean z) {
        StringBuilder a = C21201c.m2528a();
        while (!this.f66098l.m1913c()) {
            a.append(this.f66098l.m1916b(C19749ac.f60353c));
            if (this.f66098l.m1912c(C19749ac.f60353c)) {
                this.f66098l.m1906e();
                int[] a2 = m1741a(null, z);
                if (a2 == null || a2.length == 0) {
                    a.append(C19749ac.f60353c);
                } else {
                    a.appendCodePoint(a2[0]);
                    if (a2.length == 2) {
                        a.appendCodePoint(a2[1]);
                    }
                }
            }
        }
        return C21201c.m2523a(a);
    }
}
