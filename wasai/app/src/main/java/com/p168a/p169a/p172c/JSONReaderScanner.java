package com.p168a.p169a.p172c;

import com.p168a.p169a.JSONException;
import com.p168a.p169a.p177f.IOUtils;
import java.io.IOException;
import java.io.Reader;
import java.math.BigDecimal;

/* renamed from: com.a.a.c.e */
/* loaded from: classes.dex */
public final class JSONReaderScanner extends JSONLexerBase {

    /* renamed from: r */
    private static final ThreadLocal<char[]> f7574r = new ThreadLocal<>();

    /* renamed from: s */
    private Reader f7575s;

    /* renamed from: t */
    private char[] f7576t;

    /* renamed from: u */
    private int f7577u;

    @Override // com.p168a.p169a.p172c.JSONLexerBase
    /* renamed from: d */
    public final char mo17158d(int i) {
        int i2 = this.f7577u;
        if (i >= i2) {
            if (i2 == -1) {
                if (i < this.f7566h) {
                    return this.f7576t[i];
                }
                return (char) 26;
            } else if (this.f7563e == 0) {
                char[] cArr = this.f7576t;
                char[] cArr2 = new char[(cArr.length * 3) / 2];
                System.arraycopy(cArr, this.f7563e, cArr2, 0, this.f7577u);
                int length = cArr2.length;
                int i3 = this.f7577u;
                try {
                    this.f7577u += this.f7575s.read(cArr2, i3, length - i3);
                    this.f7576t = cArr2;
                } catch (IOException e) {
                    throw new JSONException(e.getMessage(), e);
                }
            } else {
                int i4 = this.f7577u - this.f7563e;
                if (i4 > 0) {
                    System.arraycopy(this.f7576t, this.f7563e, this.f7576t, 0, i4);
                }
                try {
                    this.f7577u = this.f7575s.read(this.f7576t, i4, this.f7576t.length - i4);
                    int i5 = this.f7577u;
                    if (i5 == 0) {
                        throw new JSONException("illegal state, textLength is zero");
                    } else if (i5 == -1) {
                        return (char) 26;
                    } else {
                        this.f7577u = i5 + i4;
                        i -= this.f7563e;
                        this.f7567i -= this.f7563e;
                        this.f7563e = 0;
                    }
                } catch (IOException e2) {
                    throw new JSONException(e2.getMessage(), e2);
                }
            }
        }
        return this.f7576t[i];
    }

    @Override // com.p168a.p169a.p172c.JSONLexerBase
    /* renamed from: a */
    public final int mo17170a(char c, int i) {
        int i2 = i - this.f7563e;
        while (true) {
            char d = mo17158d(this.f7563e + i2);
            if (c == d) {
                return i2 + this.f7563e;
            }
            if (d == 26) {
                return -1;
            }
            i2++;
        }
    }

    @Override // com.p168a.p169a.p172c.JSONLexerBase
    /* renamed from: a */
    public final String mo17168a(int i, int i2, int i3, SymbolTable jVar) {
        return jVar.m17127a(this.f7576t, i, i2, i3);
    }

    @Override // com.p168a.p169a.p172c.JSONLexerBase, com.p168a.p169a.p172c.JSONLexer
    /* renamed from: f */
    public final char mo17156f() {
        int i = this.f7563e + 1;
        this.f7563e = i;
        int i2 = this.f7577u;
        if (i >= i2) {
            if (i2 == -1) {
                return (char) 26;
            }
            if (this.f7566h > 0) {
                int i3 = this.f7577u - this.f7566h;
                if (this.f7562d == '\"' && i3 > 0) {
                    i3--;
                }
                char[] cArr = this.f7576t;
                System.arraycopy(cArr, i3, cArr, 0, this.f7566h);
            }
            this.f7567i = -1;
            int i4 = this.f7566h;
            this.f7563e = i4;
            try {
                int i5 = this.f7563e;
                int length = this.f7576t.length - i5;
                if (length == 0) {
                    char[] cArr2 = new char[this.f7576t.length * 2];
                    System.arraycopy(this.f7576t, 0, cArr2, 0, this.f7576t.length);
                    this.f7576t = cArr2;
                    length = this.f7576t.length - i5;
                }
                this.f7577u = this.f7575s.read(this.f7576t, this.f7563e, length);
                int i6 = this.f7577u;
                if (i6 == 0) {
                    throw new JSONException("illegal stat, textLength is zero");
                } else if (i6 == -1) {
                    this.f7562d = (char) 26;
                    return (char) 26;
                } else {
                    this.f7577u = i6 + this.f7563e;
                    i = i4;
                }
            } catch (IOException e) {
                throw new JSONException(e.getMessage(), e);
            }
        }
        char c = this.f7576t[i];
        this.f7562d = c;
        return c;
    }

    @Override // com.p168a.p169a.p172c.JSONLexerBase
    /* renamed from: a */
    protected final void mo17167a(int i, int i2, char[] cArr) {
        System.arraycopy(this.f7576t, i, cArr, 0, i2);
    }

    @Override // com.p168a.p169a.p172c.JSONLexerBase
    /* renamed from: l */
    public final boolean mo17151l(char[] cArr) {
        for (int i = 0; i < cArr.length; i++) {
            if (mo17158d(this.f7563e + i) != cArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: t */
    public byte[] mo17149t() {
        if (this.f7559a != 26) {
            return IOUtils.m16925a(this.f7576t, this.f7567i + 1, this.f7566h);
        }
        throw new JSONException("TODO");
    }

    @Override // com.p168a.p169a.p172c.JSONLexerBase
    /* renamed from: a */
    protected final void mo17166a(int i, char[] cArr, int i2, int i3) {
        System.arraycopy(this.f7576t, i, cArr, i2, i3);
    }

    @Override // com.p168a.p169a.p172c.JSONLexerBase, com.p168a.p169a.p172c.JSONLexer
    /* renamed from: l */
    public final String mo17152l() {
        if (this.f7568j) {
            return new String(this.f7565g, 0, this.f7566h);
        }
        int i = this.f7567i + 1;
        if (i < 0) {
            throw new IllegalStateException();
        } else if (i <= this.f7576t.length - this.f7566h) {
            return new String(this.f7576t, i, this.f7566h);
        } else {
            throw new IllegalStateException();
        }
    }

    @Override // com.p168a.p169a.p172c.JSONLexerBase
    /* renamed from: a */
    public final String mo17169a(int i, int i2) {
        if (i2 >= 0) {
            return new String(this.f7576t, i, i2);
        }
        throw new StringIndexOutOfBoundsException(i2);
    }

    @Override // com.p168a.p169a.p172c.JSONLexerBase
    /* renamed from: b */
    public final char[] mo17162b(int i, int i2) {
        if (i2 < 0) {
            throw new StringIndexOutOfBoundsException(i2);
        } else if (i == 0) {
            return this.f7576t;
        } else {
            char[] cArr = new char[i2];
            System.arraycopy(this.f7576t, i, cArr, 0, i2);
            return cArr;
        }
    }

    @Override // com.p168a.p169a.p172c.JSONLexerBase, com.p168a.p169a.p172c.JSONLexer
    /* renamed from: s */
    public final String mo17150s() {
        int i = this.f7567i;
        if (i == -1) {
            i = 0;
        }
        char d = mo17158d((this.f7566h + i) - 1);
        int i2 = this.f7566h;
        if (d == 'L' || d == 'S' || d == 'B' || d == 'F' || d == 'D') {
            i2--;
        }
        return new String(this.f7576t, i, i2);
    }

    @Override // com.p168a.p169a.p172c.JSONLexerBase, com.p168a.p169a.p172c.JSONLexer
    /* renamed from: k */
    public final BigDecimal mo17153k() {
        int i = this.f7567i;
        if (i == -1) {
            i = 0;
        }
        char d = mo17158d((this.f7566h + i) - 1);
        int i2 = this.f7566h;
        if (d == 'L' || d == 'S' || d == 'B' || d == 'F' || d == 'D') {
            i2--;
        }
        return new BigDecimal(this.f7576t, i, i2);
    }

    @Override // com.p168a.p169a.p172c.JSONLexerBase, com.p168a.p169a.p172c.JSONLexer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        super.close();
        char[] cArr = this.f7576t;
        if (cArr.length <= 65536) {
            f7574r.set(cArr);
        }
        this.f7576t = null;
        IOUtils.m16928a(this.f7575s);
    }

    @Override // com.p168a.p169a.p172c.JSONLexerBase
    /* renamed from: B */
    public boolean mo17177B() {
        if (this.f7577u == -1 || this.f7563e == this.f7576t.length) {
            return true;
        }
        return this.f7562d == 26 && this.f7563e + 1 == this.f7576t.length;
    }

    @Override // com.p168a.p169a.p172c.JSONLexerBase, com.p168a.p169a.p172c.JSONLexer
    /* renamed from: p */
    public final boolean mo17178p() {
        int i = 0;
        while (true) {
            char c = this.f7576t[i];
            if (c == 26) {
                this.f7559a = 20;
                return true;
            } else if (!m17193i(c)) {
                return false;
            } else {
                i++;
            }
        }
    }
}
