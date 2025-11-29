package org.jsoup.parser;

import com.xiaomi.mipush.sdk.C16737c;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import org.jsoup.helper.C21220c;
import org.jsoup.p588a.C21201c;

/* renamed from: org.jsoup.parser.g */
/* loaded from: classes.dex */
public class C21352g {

    /* renamed from: c */
    private static final char f66084c = '\\';

    /* renamed from: a */
    private String f66085a;

    /* renamed from: b */
    private int f66086b = 0;

    public C21352g(String str) {
        C21220c.m2337a((Object) str);
        this.f66085a = str;
    }

    /* renamed from: a */
    public boolean m1773a() {
        return m1744o() == 0;
    }

    /* renamed from: o */
    private int m1744o() {
        return this.f66085a.length() - this.f66086b;
    }

    /* renamed from: b */
    public char m1767b() {
        if (m1773a()) {
            return (char) 0;
        }
        return this.f66085a.charAt(this.f66086b);
    }

    /* renamed from: a */
    public void m1771a(Character ch) {
        m1770a(ch.toString());
    }

    /* renamed from: a */
    public void m1770a(String str) {
        this.f66085a = str + this.f66085a.substring(this.f66086b);
        this.f66086b = 0;
    }

    /* renamed from: b */
    public boolean m1766b(String str) {
        return this.f66085a.regionMatches(true, this.f66086b, str, 0, str.length());
    }

    /* renamed from: c */
    public boolean m1763c(String str) {
        return this.f66085a.startsWith(str, this.f66086b);
    }

    /* renamed from: a */
    public boolean m1768a(String... strArr) {
        for (String str : strArr) {
            if (m1766b(str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean m1769a(char... cArr) {
        if (m1773a()) {
            return false;
        }
        for (char c : cArr) {
            if (this.f66085a.charAt(this.f66086b) == c) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public boolean m1764c() {
        return m1744o() >= 2 && this.f66085a.charAt(this.f66086b) == '<' && Character.isLetter(this.f66085a.charAt(this.f66086b + 1));
    }

    /* renamed from: d */
    public boolean m1761d(String str) {
        if (!m1766b(str)) {
            return false;
        }
        this.f66086b += str.length();
        return true;
    }

    /* renamed from: d */
    public boolean m1762d() {
        return !m1773a() && C21201c.m2517b(this.f66085a.charAt(this.f66086b));
    }

    /* renamed from: e */
    public boolean m1760e() {
        return !m1773a() && Character.isLetterOrDigit(this.f66085a.charAt(this.f66086b));
    }

    /* renamed from: f */
    public void m1758f() {
        if (!m1773a()) {
            this.f66086b++;
        }
    }

    /* renamed from: g */
    public char m1756g() {
        String str = this.f66085a;
        int i = this.f66086b;
        this.f66086b = i + 1;
        return str.charAt(i);
    }

    /* renamed from: e */
    public void m1759e(String str) {
        if (m1766b(str)) {
            int length = str.length();
            if (length <= m1744o()) {
                this.f66086b += length;
                return;
            }
            throw new IllegalStateException("Queue not long enough to consume sequence");
        }
        throw new IllegalStateException("Queue did not match expected sequence");
    }

    /* renamed from: f */
    public String m1757f(String str) {
        int indexOf = this.f66085a.indexOf(str, this.f66086b);
        if (indexOf == -1) {
            return m1745n();
        }
        String substring = this.f66085a.substring(this.f66086b, indexOf);
        this.f66086b += substring.length();
        return substring;
    }

    /* renamed from: g */
    public String m1755g(String str) {
        int i = this.f66086b;
        String substring = str.substring(0, 1);
        boolean equals = substring.toLowerCase().equals(substring.toUpperCase());
        while (!m1773a() && !m1766b(str)) {
            if (equals) {
                int indexOf = this.f66085a.indexOf(substring, this.f66086b);
                int i2 = this.f66086b;
                int i3 = indexOf - i2;
                if (i3 == 0) {
                    this.f66086b = i2 + 1;
                } else if (i3 < 0) {
                    this.f66086b = this.f66085a.length();
                } else {
                    this.f66086b = i2 + i3;
                }
            } else {
                this.f66086b++;
            }
        }
        return this.f66085a.substring(i, this.f66086b);
    }

    /* renamed from: b */
    public String m1765b(String... strArr) {
        int i = this.f66086b;
        while (!m1773a() && !m1768a(strArr)) {
            this.f66086b++;
        }
        return this.f66085a.substring(i, this.f66086b);
    }

    /* renamed from: h */
    public String m1753h(String str) {
        String f = m1757f(str);
        m1761d(str);
        return f;
    }

    /* renamed from: i */
    public String m1751i(String str) {
        String g = m1755g(str);
        m1761d(str);
        return g;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0048 A[EDGE_INSN: B:38:0x0048->B:32:0x0048 ?: BREAK  , SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String m1772a(char r10, char r11) {
        /*
            r9 = this;
            r0 = 0
            r1 = -1
            r2 = 0
            r3 = 0
            r4 = -1
            r5 = -1
            r6 = 0
        L7:
            boolean r7 = r9.m1773a()
            if (r7 == 0) goto Le
            goto L48
        Le:
            char r7 = r9.m1756g()
            if (r0 == 0) goto L18
            r8 = 92
            if (r0 == r8) goto L3f
        L18:
            r8 = 39
            if (r7 != r8) goto L23
            if (r7 == r10) goto L23
            if (r2 != 0) goto L23
            r3 = r3 ^ 1
            goto L2d
        L23:
            r8 = 34
            if (r7 != r8) goto L2d
            if (r7 == r10) goto L2d
            if (r3 != 0) goto L2d
            r2 = r2 ^ 1
        L2d:
            if (r3 != 0) goto L46
            if (r2 == 0) goto L32
            goto L46
        L32:
            if (r7 != r10) goto L3b
            int r6 = r6 + 1
            if (r4 != r1) goto L3f
            int r4 = r9.f66086b
            goto L3f
        L3b:
            if (r7 != r11) goto L3f
            int r6 = r6 + (-1)
        L3f:
            if (r6 <= 0) goto L45
            if (r0 == 0) goto L45
            int r5 = r9.f66086b
        L45:
            r0 = r7
        L46:
            if (r6 > 0) goto L7
        L48:
            if (r5 < 0) goto L51
            java.lang.String r10 = r9.f66085a
            java.lang.String r10 = r10.substring(r4, r5)
            goto L53
        L51:
            java.lang.String r10 = ""
        L53:
            if (r6 <= 0) goto L6e
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r0 = "Did not find balanced marker at '"
            r11.append(r0)
            r11.append(r10)
            java.lang.String r0 = "'"
            r11.append(r0)
            java.lang.String r11 = r11.toString()
            org.jsoup.helper.C21220c.m2326c(r11)
        L6e:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.C21352g.m1772a(char, char):java.lang.String");
    }

    /* renamed from: j */
    public static String m1749j(String str) {
        StringBuilder a = C21201c.m2528a();
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        int i = 0;
        char c = 0;
        while (i < length) {
            char c2 = charArray[i];
            if (c2 != '\\') {
                a.append(c2);
            } else if (c != 0 && c == '\\') {
                a.append(c2);
            }
            i++;
            c = c2;
        }
        return C21201c.m2523a(a);
    }

    /* renamed from: h */
    public boolean m1754h() {
        boolean z = false;
        while (m1762d()) {
            this.f66086b++;
            z = true;
        }
        return z;
    }

    /* renamed from: i */
    public String m1752i() {
        int i = this.f66086b;
        while (m1760e()) {
            this.f66086b++;
        }
        return this.f66085a.substring(i, this.f66086b);
    }

    /* renamed from: j */
    public String m1750j() {
        int i = this.f66086b;
        while (!m1773a() && (m1760e() || m1769a(':', '_', '-'))) {
            this.f66086b++;
        }
        return this.f66085a.substring(i, this.f66086b);
    }

    /* renamed from: k */
    public String m1748k() {
        int i = this.f66086b;
        while (!m1773a() && (m1760e() || m1768a("*|", "|", AbstractC17582d.f55805a, C16737c.f52603s))) {
            this.f66086b++;
        }
        return this.f66085a.substring(i, this.f66086b);
    }

    /* renamed from: l */
    public String m1747l() {
        int i = this.f66086b;
        while (!m1773a() && (m1760e() || m1769a('-', '_'))) {
            this.f66086b++;
        }
        return this.f66085a.substring(i, this.f66086b);
    }

    /* renamed from: m */
    public String m1746m() {
        int i = this.f66086b;
        while (!m1773a() && (m1760e() || m1769a('-', '_', ':'))) {
            this.f66086b++;
        }
        return this.f66085a.substring(i, this.f66086b);
    }

    /* renamed from: n */
    public String m1745n() {
        String str = this.f66085a;
        String substring = str.substring(this.f66086b, str.length());
        this.f66086b = this.f66085a.length();
        return substring;
    }

    public String toString() {
        return this.f66085a.substring(this.f66086b);
    }
}
