package org.jsoup.parser;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.Arrays;
import java.util.Locale;
import org.jsoup.UncheckedIOException;
import org.jsoup.helper.C21220c;

/* renamed from: org.jsoup.parser.a */
/* loaded from: classes.dex */
public final class C21346a {

    /* renamed from: a */
    static final char f66021a = 65535;

    /* renamed from: b */
    static final int f66022b = 32768;

    /* renamed from: c */
    static final int f66023c = 24576;

    /* renamed from: d */
    private static final int f66024d = 12;

    /* renamed from: e */
    private static final int f66025e = 1024;

    /* renamed from: m */
    private static final int f66026m = 512;

    /* renamed from: f */
    private char[] f66027f;

    /* renamed from: g */
    private Reader f66028g;

    /* renamed from: h */
    private int f66029h;

    /* renamed from: i */
    private int f66030i;

    /* renamed from: j */
    private int f66031j;

    /* renamed from: k */
    private int f66032k;

    /* renamed from: l */
    private int f66033l;

    /* renamed from: n */
    private String[] f66034n;

    /* renamed from: o */
    private boolean f66035o;

    public C21346a(Reader reader, int i) {
        this.f66033l = -1;
        this.f66034n = new String[512];
        C21220c.m2337a(reader);
        C21220c.m2333a(reader.markSupported());
        this.f66028g = reader;
        this.f66027f = new char[i <= 32768 ? i : 32768];
        m1888u();
    }

    public C21346a(Reader reader) {
        this(reader, 32768);
    }

    public C21346a(String str) {
        this(new StringReader(str), str.length());
    }

    /* renamed from: a */
    public void m1925a() {
        Reader reader = this.f66028g;
        if (reader != null) {
            try {
                reader.close();
            } catch (IOException unused) {
            } catch (Throwable th) {
                this.f66028g = null;
                this.f66027f = null;
                this.f66034n = null;
                throw th;
            }
            this.f66028g = null;
            this.f66027f = null;
            this.f66034n = null;
        }
    }

    /* renamed from: u */
    private void m1888u() {
        int i;
        int i2;
        boolean z;
        if (!this.f66035o && (i = this.f66031j) >= this.f66030i) {
            int i3 = this.f66033l;
            if (i3 != -1) {
                i2 = i - i3;
                i = i3;
            } else {
                i2 = 0;
            }
            try {
                long j = i;
                long skip = this.f66028g.skip(j);
                this.f66028g.mark(32768);
                int i4 = 0;
                while (true) {
                    z = true;
                    if (i4 > 1024) {
                        break;
                    }
                    int read = this.f66028g.read(this.f66027f, i4, this.f66027f.length - i4);
                    if (read == -1) {
                        this.f66035o = true;
                    }
                    if (read <= 0) {
                        break;
                    }
                    i4 += read;
                }
                this.f66028g.reset();
                if (i4 > 0) {
                    if (skip != j) {
                        z = false;
                    }
                    C21220c.m2333a(z);
                    this.f66029h = i4;
                    this.f66032k += i;
                    this.f66031j = i2;
                    if (this.f66033l != -1) {
                        this.f66033l = 0;
                    }
                    int i5 = this.f66029h;
                    int i6 = f66023c;
                    if (i5 <= f66023c) {
                        i6 = this.f66029h;
                    }
                    this.f66030i = i6;
                }
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
        }
    }

    /* renamed from: b */
    public int m1917b() {
        return this.f66032k + this.f66031j;
    }

    /* renamed from: c */
    public boolean m1913c() {
        m1888u();
        return this.f66031j >= this.f66029h;
    }

    /* renamed from: v */
    private boolean m1887v() {
        return this.f66031j >= this.f66029h;
    }

    /* renamed from: d */
    public char m1909d() {
        m1888u();
        if (m1887v()) {
            return (char) 65535;
        }
        return this.f66027f[this.f66031j];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public char m1906e() {
        m1888u();
        char c = m1887v() ? (char) 65535 : this.f66027f[this.f66031j];
        this.f66031j++;
        return c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m1904f() {
        int i = this.f66031j;
        if (i >= 1) {
            this.f66031j = i - 1;
            return;
        }
        throw new UncheckedIOException(new IOException("No buffer left to unconsume"));
    }

    /* renamed from: g */
    public void m1902g() {
        this.f66031j++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public void m1901h() {
        if (this.f66029h - this.f66031j < 1024) {
            this.f66030i = 0;
        }
        m1888u();
        this.f66033l = this.f66031j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public void m1900i() {
        this.f66033l = -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public void m1899j() {
        int i = this.f66033l;
        if (i != -1) {
            this.f66031j = i;
            m1900i();
            return;
        }
        throw new UncheckedIOException(new IOException("Mark invalid"));
    }

    /* renamed from: a */
    int m1924a(char c) {
        m1888u();
        for (int i = this.f66031j; i < this.f66029h; i++) {
            if (c == this.f66027f[i]) {
                return i - this.f66031j;
            }
        }
        return -1;
    }

    /* renamed from: a */
    int m1922a(CharSequence charSequence) {
        m1888u();
        char charAt = charSequence.charAt(0);
        int i = this.f66031j;
        while (i < this.f66029h) {
            if (charAt != this.f66027f[i]) {
                do {
                    i++;
                    if (i >= this.f66029h) {
                        break;
                    }
                } while (charAt != this.f66027f[i]);
            }
            int i2 = i + 1;
            int length = (charSequence.length() + i2) - 1;
            int i3 = this.f66029h;
            if (i < i3 && length <= i3) {
                int i4 = i2;
                for (int i5 = 1; i4 < length && charSequence.charAt(i5) == this.f66027f[i4]; i5++) {
                    i4++;
                }
                if (i4 == length) {
                    return i - this.f66031j;
                }
            }
            i = i2;
        }
        return -1;
    }

    /* renamed from: b */
    public String m1916b(char c) {
        int a = m1924a(c);
        if (a == -1) {
            return m1895n();
        }
        String a2 = m1918a(this.f66027f, this.f66034n, this.f66031j, a);
        this.f66031j += a;
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public String m1921a(String str) {
        int a = m1922a((CharSequence) str);
        if (a != -1) {
            String a2 = m1918a(this.f66027f, this.f66034n, this.f66031j, a);
            this.f66031j += a;
            return a2;
        } else if (this.f66029h - this.f66031j < str.length()) {
            return m1895n();
        } else {
            int length = (this.f66029h - str.length()) + 1;
            char[] cArr = this.f66027f;
            String[] strArr = this.f66034n;
            int i = this.f66031j;
            String a3 = m1918a(cArr, strArr, i, length - i);
            this.f66031j = length;
            return a3;
        }
    }

    /* renamed from: a */
    public String m1920a(char... cArr) {
        m1888u();
        int i = this.f66031j;
        int i2 = this.f66029h;
        char[] cArr2 = this.f66027f;
        int i3 = i;
        loop0: while (i3 < i2) {
            for (char c : cArr) {
                if (cArr2[i3] == c) {
                    break loop0;
                }
            }
            i3++;
        }
        this.f66031j = i3;
        return i3 > i ? m1918a(this.f66027f, this.f66034n, i, i3 - i) : "";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public String m1914b(char... cArr) {
        m1888u();
        int i = this.f66031j;
        int i2 = this.f66029h;
        char[] cArr2 = this.f66027f;
        int i3 = i;
        while (i3 < i2 && Arrays.binarySearch(cArr, cArr2[i3]) < 0) {
            i3++;
        }
        this.f66031j = i3;
        return this.f66031j > i ? m1918a(this.f66027f, this.f66034n, i, i3 - i) : "";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public String m1898k() {
        int i = this.f66031j;
        int i2 = this.f66029h;
        char[] cArr = this.f66027f;
        int i3 = i;
        while (i3 < i2) {
            char c = cArr[i3];
            if (c == 0 || c == '&' || c == '<') {
                break;
            }
            i3++;
        }
        this.f66031j = i3;
        return i3 > i ? m1918a(this.f66027f, this.f66034n, i, i3 - i) : "";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public String m1897l() {
        int i = this.f66031j;
        int i2 = this.f66029h;
        char[] cArr = this.f66027f;
        int i3 = i;
        while (i3 < i2) {
            char c = cArr[i3];
            if (c == 0 || c == '<') {
                break;
            }
            i3++;
        }
        this.f66031j = i3;
        return i3 > i ? m1918a(this.f66027f, this.f66034n, i, i3 - i) : "";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public String m1896m() {
        m1888u();
        int i = this.f66031j;
        int i2 = this.f66029h;
        char[] cArr = this.f66027f;
        int i3 = i;
        while (i3 < i2) {
            char c = cArr[i3];
            if (c == 0 || c == ' ' || c == '/' || c == '<' || c == '>' || c == '\t' || c == '\n' || c == '\f' || c == '\r') {
                break;
            }
            i3++;
        }
        this.f66031j = i3;
        return i3 > i ? m1918a(this.f66027f, this.f66034n, i, i3 - i) : "";
    }

    /* renamed from: n */
    String m1895n() {
        m1888u();
        char[] cArr = this.f66027f;
        String[] strArr = this.f66034n;
        int i = this.f66031j;
        String a = m1918a(cArr, strArr, i, this.f66029h - i);
        this.f66031j = this.f66029h;
        return a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public String m1894o() {
        char c;
        m1888u();
        int i = this.f66031j;
        while (true) {
            int i2 = this.f66031j;
            if (i2 >= this.f66029h || (((c = this.f66027f[i2]) < 'A' || c > 'Z') && ((c < 'a' || c > 'z') && !Character.isLetter(c)))) {
                break;
            }
            this.f66031j++;
        }
        return m1918a(this.f66027f, this.f66034n, i, this.f66031j - i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p */
    public String m1893p() {
        char c;
        m1888u();
        int i = this.f66031j;
        while (true) {
            int i2 = this.f66031j;
            if (i2 >= this.f66029h || (((c = this.f66027f[i2]) < 'A' || c > 'Z') && ((c < 'a' || c > 'z') && !Character.isLetter(c)))) {
                break;
            }
            this.f66031j++;
        }
        while (!m1887v()) {
            char[] cArr = this.f66027f;
            int i3 = this.f66031j;
            char c2 = cArr[i3];
            if (c2 < '0' || c2 > '9') {
                break;
            }
            this.f66031j = i3 + 1;
        }
        return m1918a(this.f66027f, this.f66034n, i, this.f66031j - i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: q */
    public String m1892q() {
        char c;
        m1888u();
        int i = this.f66031j;
        while (true) {
            int i2 = this.f66031j;
            if (i2 >= this.f66029h || (((c = this.f66027f[i2]) < '0' || c > '9') && ((c < 'A' || c > 'F') && (c < 'a' || c > 'f')))) {
                break;
            }
            this.f66031j++;
        }
        return m1918a(this.f66027f, this.f66034n, i, this.f66031j - i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public String m1891r() {
        char c;
        m1888u();
        int i = this.f66031j;
        while (true) {
            int i2 = this.f66031j;
            if (i2 >= this.f66029h || (c = this.f66027f[i2]) < '0' || c > '9') {
                break;
            }
            this.f66031j = i2 + 1;
        }
        return m1918a(this.f66027f, this.f66034n, i, this.f66031j - i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m1912c(char c) {
        return !m1913c() && this.f66027f[this.f66031j] == c;
    }

    /* renamed from: b */
    boolean m1915b(String str) {
        m1888u();
        int length = str.length();
        if (length > this.f66029h - this.f66031j) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (str.charAt(i) != this.f66027f[this.f66031j + i]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    boolean m1911c(String str) {
        m1888u();
        int length = str.length();
        if (length > this.f66029h - this.f66031j) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (Character.toUpperCase(str.charAt(i)) != Character.toUpperCase(this.f66027f[this.f66031j + i])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m1910c(char... cArr) {
        if (m1913c()) {
            return false;
        }
        m1888u();
        char c = this.f66027f[this.f66031j];
        for (char c2 : cArr) {
            if (c2 == c) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m1907d(char[] cArr) {
        m1888u();
        return !m1913c() && Arrays.binarySearch(cArr, this.f66027f[this.f66031j]) >= 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public boolean m1890s() {
        if (m1913c()) {
            return false;
        }
        char c = this.f66027f[this.f66031j];
        return (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') || Character.isLetter(c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: t */
    public boolean m1889t() {
        char c;
        return !m1913c() && (c = this.f66027f[this.f66031j]) >= '0' && c <= '9';
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m1908d(String str) {
        m1888u();
        if (!m1915b(str)) {
            return false;
        }
        this.f66031j += str.length();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean m1905e(String str) {
        if (!m1911c(str)) {
            return false;
        }
        this.f66031j += str.length();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public boolean m1903f(String str) {
        return m1922a((CharSequence) str.toLowerCase(Locale.ENGLISH)) > -1 || m1922a((CharSequence) str.toUpperCase(Locale.ENGLISH)) > -1;
    }

    public String toString() {
        int i = this.f66029h;
        int i2 = this.f66031j;
        return i - i2 < 0 ? "" : new String(this.f66027f, i2, i - i2);
    }

    /* renamed from: a */
    private static String m1918a(char[] cArr, String[] strArr, int i, int i2) {
        if (i2 > 12) {
            return new String(cArr, i, i2);
        }
        if (i2 < 1) {
            return "";
        }
        int i3 = i2 * 31;
        int i4 = i;
        for (int i5 = 0; i5 < i2; i5++) {
            i4++;
            i3 = (i3 * 31) + cArr[i4];
        }
        int i6 = i3 & 511;
        String str = strArr[i6];
        if (str == null) {
            String str2 = new String(cArr, i, i2);
            strArr[i6] = str2;
            return str2;
        } else if (m1919a(cArr, i, i2, str)) {
            return str;
        } else {
            String str3 = new String(cArr, i, i2);
            strArr[i6] = str3;
            return str3;
        }
    }

    /* renamed from: a */
    static boolean m1919a(char[] cArr, int i, int i2, String str) {
        if (i2 != str.length()) {
            return false;
        }
        int i3 = 0;
        while (true) {
            i2--;
            if (i2 == 0) {
                return true;
            }
            i++;
            i3++;
            if (cArr[i] != str.charAt(i3)) {
                return false;
            }
        }
    }

    /* renamed from: a */
    boolean m1923a(int i, int i2, String str) {
        return m1919a(this.f66027f, i, i2, str);
    }
}
