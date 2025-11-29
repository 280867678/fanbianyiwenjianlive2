package com.p168a.p169a.p172c;

import com.p168a.p169a.JSON;
import com.p168a.p169a.JSONException;
import com.tencent.bugly.BUGLY;
import com.tencent.qcloud.core.util.IOUtils;
import java.io.Closeable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

/* renamed from: com.a.a.c.d */
/* loaded from: classes.dex */
public abstract class JSONLexerBase implements JSONLexer, Closeable {

    /* renamed from: a */
    protected int f7559a;

    /* renamed from: b */
    protected int f7560b;

    /* renamed from: c */
    protected int f7561c;

    /* renamed from: d */
    protected char f7562d;

    /* renamed from: e */
    protected int f7563e;

    /* renamed from: f */
    protected int f7564f;

    /* renamed from: g */
    protected char[] f7565g;

    /* renamed from: h */
    protected int f7566h;

    /* renamed from: i */
    protected int f7567i;

    /* renamed from: j */
    protected boolean f7568j;

    /* renamed from: k */
    protected Calendar f7569k = null;

    /* renamed from: l */
    protected TimeZone f7570l = JSON.f7380a;

    /* renamed from: m */
    protected Locale f7571m = JSON.f7381b;

    /* renamed from: n */
    public int f7572n = 0;

    /* renamed from: o */
    protected String f7573o;

    /* renamed from: r */
    private static final ThreadLocal<char[]> f7558r = new ThreadLocal<>();

    /* renamed from: p */
    protected static final char[] f7556p = ("\"" + JSON.f7382c + "\":\"").toCharArray();

    /* renamed from: q */
    protected static final int[] f7557q = new int[103];

    /* renamed from: i */
    public static boolean m17193i(char c) {
        return c <= ' ' && (c == ' ' || c == '\n' || c == '\r' || c == '\t' || c == '\f' || c == '\b');
    }

    /* renamed from: B */
    public abstract boolean mo17177B();

    /* renamed from: a */
    public abstract int mo17170a(char c, int i);

    /* renamed from: a */
    public abstract String mo17169a(int i, int i2);

    /* renamed from: a */
    public abstract String mo17168a(int i, int i2, int i3, SymbolTable jVar);

    /* renamed from: a */
    protected abstract void mo17167a(int i, int i2, char[] cArr);

    /* renamed from: a */
    protected abstract void mo17166a(int i, char[] cArr, int i2, int i3);

    /* renamed from: b */
    protected abstract char[] mo17162b(int i, int i2);

    /* renamed from: d */
    public abstract char mo17158d(int i);

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: f */
    public abstract char mo17156f();

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: k */
    public abstract BigDecimal mo17153k();

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: l */
    public abstract String mo17152l();

    /* renamed from: l */
    protected abstract boolean mo17151l(char[] cArr);

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: s */
    public abstract String mo17150s();

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: x */
    public String mo17148x() {
        return "";
    }

    /* renamed from: a */
    protected void m17216a(String str, Object... objArr) {
        this.f7559a = 1;
    }

    static {
        for (int i = 48; i <= 57; i++) {
            f7557q[i] = i - 48;
        }
        for (int i2 = 97; i2 <= 102; i2++) {
            f7557q[i2] = (i2 - 97) + 10;
        }
        for (int i3 = 65; i3 <= 70; i3++) {
            f7557q[i3] = (i3 - 65) + 10;
        }
    }

    public JSONLexerBase(int i) {
        this.f7573o = null;
        this.f7561c = i;
        if ((i & Feature.InitStringFieldAsEmpty.f7555u) != 0) {
            this.f7573o = "";
        }
        this.f7565g = f7558r.get();
        if (this.f7565g == null) {
            this.f7565g = new char[512];
        }
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: d */
    public final void mo17205d() {
        this.f7566h = 0;
        while (true) {
            this.f7560b = this.f7563e;
            char c = this.f7562d;
            if (c == '/') {
                m17230C();
            } else if (c == '\"') {
                mo17188m();
                return;
            } else if (c == ',') {
                mo17156f();
                this.f7559a = 16;
                return;
            } else if (c < '0' || c > '9') {
                char c2 = this.f7562d;
                if (c2 == '-') {
                    mo17197h();
                    return;
                }
                switch (c2) {
                    case '\b':
                    case '\t':
                    case '\n':
                    case '\f':
                    case '\r':
                    case ' ':
                        mo17156f();
                        continue;
                    case '\'':
                        if (mo17220a(Feature.AllowSingleQuotes)) {
                            m17223J();
                            return;
                        }
                        throw new JSONException("Feature.AllowSingleQuotes is false");
                    case '(':
                        mo17156f();
                        this.f7559a = 10;
                        return;
                    case ')':
                        mo17156f();
                        this.f7559a = 11;
                        return;
                    case '+':
                        mo17156f();
                        mo17197h();
                        return;
                    case '.':
                        mo17156f();
                        this.f7559a = 25;
                        return;
                    case ':':
                        mo17156f();
                        this.f7559a = 17;
                        return;
                    case ';':
                        mo17156f();
                        this.f7559a = 24;
                        return;
                    case 'N':
                    case 'S':
                    case 'T':
                    case 'u':
                        m17225H();
                        return;
                    case '[':
                        mo17156f();
                        this.f7559a = 14;
                        return;
                    case ']':
                        mo17156f();
                        this.f7559a = 15;
                        return;
                    case 'f':
                        m17226G();
                        return;
                    case 'n':
                        m17227F();
                        return;
                    case 't':
                        m17228E();
                        return;
                    case 'x':
                        m17224I();
                        return;
                    case '{':
                        mo17156f();
                        this.f7559a = 12;
                        return;
                    case '}':
                        mo17156f();
                        this.f7559a = 13;
                        return;
                    default:
                        if (!mo17177B()) {
                            char c3 = this.f7562d;
                            if (c3 <= 31 || c3 == 127) {
                                mo17156f();
                                continue;
                            } else {
                                m17216a("illegal.char", String.valueOf((int) c3));
                                mo17156f();
                                return;
                            }
                        } else if (this.f7559a != 20) {
                            this.f7559a = 20;
                            int i = this.f7564f;
                            this.f7563e = i;
                            this.f7560b = i;
                            return;
                        } else {
                            throw new JSONException("EOF error");
                        }
                }
            } else {
                mo17197h();
                return;
            }
        }
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: a */
    public final void mo17221a(int i) {
        this.f7566h = 0;
        while (true) {
            if (i == 2) {
                char c = this.f7562d;
                if (c < '0' || c > '9') {
                    char c2 = this.f7562d;
                    if (c2 == '\"') {
                        this.f7560b = this.f7563e;
                        mo17188m();
                        return;
                    } else if (c2 == '[') {
                        this.f7559a = 14;
                        mo17156f();
                        return;
                    } else if (c2 == '{') {
                        this.f7559a = 12;
                        mo17156f();
                        return;
                    }
                } else {
                    this.f7560b = this.f7563e;
                    mo17197h();
                    return;
                }
            } else if (i == 4) {
                char c3 = this.f7562d;
                if (c3 == '\"') {
                    this.f7560b = this.f7563e;
                    mo17188m();
                    return;
                } else if (c3 < '0' || c3 > '9') {
                    char c4 = this.f7562d;
                    if (c4 == '[') {
                        this.f7559a = 14;
                        mo17156f();
                        return;
                    } else if (c4 == '{') {
                        this.f7559a = 12;
                        mo17156f();
                        return;
                    }
                } else {
                    this.f7560b = this.f7563e;
                    mo17197h();
                    return;
                }
            } else if (i == 12) {
                char c5 = this.f7562d;
                if (c5 == '{') {
                    this.f7559a = 12;
                    mo17156f();
                    return;
                } else if (c5 == '[') {
                    this.f7559a = 14;
                    mo17156f();
                    return;
                }
            } else if (i != 18) {
                if (i != 20) {
                    switch (i) {
                        case 14:
                            char c6 = this.f7562d;
                            if (c6 == '[') {
                                this.f7559a = 14;
                                mo17156f();
                                return;
                            } else if (c6 == '{') {
                                this.f7559a = 12;
                                mo17156f();
                                return;
                            }
                            break;
                        case 15:
                            if (this.f7562d == ']') {
                                this.f7559a = 15;
                                mo17156f();
                                return;
                            }
                            break;
                        case 16:
                            char c7 = this.f7562d;
                            if (c7 == ',') {
                                this.f7559a = 16;
                                mo17156f();
                                return;
                            } else if (c7 == '}') {
                                this.f7559a = 13;
                                mo17156f();
                                return;
                            } else if (c7 == ']') {
                                this.f7559a = 15;
                                mo17156f();
                                return;
                            } else if (c7 == 26) {
                                this.f7559a = 20;
                                return;
                            }
                            break;
                    }
                }
                if (this.f7562d == 26) {
                    this.f7559a = 20;
                    return;
                }
            } else {
                m17180y();
                return;
            }
            char c8 = this.f7562d;
            if (c8 == ' ' || c8 == '\n' || c8 == '\r' || c8 == '\t' || c8 == '\f' || c8 == '\b') {
                mo17156f();
            } else {
                mo17205d();
                return;
            }
        }
    }

    /* renamed from: y */
    public final void m17180y() {
        while (m17193i(this.f7562d)) {
            mo17156f();
        }
        char c = this.f7562d;
        if (c == '_' || Character.isLetter(c)) {
            m17225H();
        } else {
            mo17205d();
        }
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: o */
    public final void mo17186o() {
        m17198g(':');
    }

    /* renamed from: g */
    public final void m17198g(char c) {
        this.f7566h = 0;
        while (true) {
            char c2 = this.f7562d;
            if (c2 == c) {
                mo17156f();
                mo17205d();
                return;
            } else if (c2 == ' ' || c2 == '\n' || c2 == '\r' || c2 == '\t' || c2 == '\f' || c2 == '\b') {
                mo17156f();
            } else {
                throw new JSONException("not match " + c + " - " + this.f7562d + ", info : " + mo17148x());
            }
        }
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: a */
    public final int mo17222a() {
        return this.f7559a;
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: b */
    public final String mo17212b() {
        return JSONToken.m17147a(this.f7559a);
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: i */
    public final int mo17194i() {
        return this.f7560b;
    }

    /* renamed from: z */
    public final String m17179z() {
        return this.f7573o;
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: j */
    public final Number mo17191j() throws NumberFormatException {
        long j;
        long j2;
        boolean z = false;
        if (this.f7567i == -1) {
            this.f7567i = 0;
        }
        int i = this.f7567i;
        int i2 = this.f7566h + i;
        char c = ' ';
        char d = mo17158d(i2 - 1);
        if (d == 'B') {
            i2--;
            c = 'B';
        } else if (d == 'L') {
            i2--;
            c = 'L';
        } else if (d == 'S') {
            i2--;
            c = 'S';
        }
        if (mo17158d(this.f7567i) == '-') {
            j = Long.MIN_VALUE;
            i++;
            z = true;
        } else {
            j = -9223372036854775807L;
        }
        long j3 = -922337203685477580L;
        if (i < i2) {
            i++;
            j2 = -(mo17158d(i) - '0');
        } else {
            j2 = 0;
        }
        while (i < i2) {
            i++;
            int d2 = mo17158d(i) - '0';
            if (j2 < j3) {
                return new BigInteger(mo17150s());
            }
            long j4 = j2 * 10;
            long j5 = d2;
            if (j4 < j + j5) {
                return new BigInteger(mo17150s());
            }
            j2 = j4 - j5;
            j3 = -922337203685477580L;
        }
        if (!z) {
            long j6 = -j2;
            if (j6 > 2147483647L || c == 'L') {
                return Long.valueOf(j6);
            }
            if (c == 'S') {
                return Short.valueOf((short) j6);
            }
            if (c == 'B') {
                return Byte.valueOf((byte) j6);
            }
            return Integer.valueOf((int) j6);
        } else if (i <= this.f7567i + 1) {
            throw new NumberFormatException(mo17150s());
        } else if (j2 < -2147483648L || c == 'L') {
            return Long.valueOf(j2);
        } else {
            if (c == 'S') {
                return Short.valueOf((short) j2);
            }
            if (c == 'B') {
                return Byte.valueOf((byte) j2);
            }
            return Integer.valueOf((int) j2);
        }
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: c */
    public final void mo17206c(int i) {
        m17198g(':');
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: u */
    public float mo17183u() {
        char charAt;
        String s = mo17150s();
        float parseFloat = Float.parseFloat(s);
        if ((parseFloat != 0.0f && parseFloat != Float.POSITIVE_INFINITY) || (charAt = s.charAt(0)) <= '0' || charAt > '9') {
            return parseFloat;
        }
        throw new JSONException("float overflow : " + s);
    }

    /* renamed from: A */
    public double m17231A() {
        return Double.parseDouble(mo17150s());
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: a */
    public final boolean mo17220a(Feature bVar) {
        return mo17211b(bVar.f7555u);
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: b */
    public final boolean mo17211b(int i) {
        return (i & this.f7561c) != 0;
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: e */
    public final char mo17203e() {
        return this.f7562d;
    }

    /* renamed from: C */
    protected void m17230C() {
        char c;
        mo17156f();
        char c2 = this.f7562d;
        if (c2 == '/') {
            do {
                mo17156f();
                c = this.f7562d;
                if (c == '\n') {
                    mo17156f();
                    return;
                }
            } while (c != 26);
        } else if (c2 == '*') {
            mo17156f();
            while (true) {
                char c3 = this.f7562d;
                if (c3 == 26) {
                    return;
                }
                if (c3 == '*') {
                    mo17156f();
                    if (this.f7562d == '/') {
                        mo17156f();
                        return;
                    }
                } else {
                    mo17156f();
                }
            }
        } else {
            throw new JSONException("invalid comment");
        }
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: a */
    public final String mo17219a(SymbolTable jVar) {
        mo17208c();
        char c = this.f7562d;
        if (c == '\"') {
            return mo17218a(jVar, '\"');
        }
        if (c == '\'') {
            if (mo17220a(Feature.AllowSingleQuotes)) {
                return mo17218a(jVar, '\'');
            }
            throw new JSONException("syntax error");
        } else if (c == '}') {
            mo17156f();
            this.f7559a = 13;
            return null;
        } else if (c == ',') {
            mo17156f();
            this.f7559a = 16;
            return null;
        } else if (c == 26) {
            this.f7559a = 20;
            return null;
        } else if (mo17220a(Feature.AllowUnQuotedFieldNames)) {
            return mo17210b(jVar);
        } else {
            throw new JSONException("syntax error");
        }
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: a */
    public final String mo17218a(SymbolTable jVar, char c) {
        String str;
        this.f7567i = this.f7563e;
        this.f7566h = 0;
        boolean z = false;
        int i = 0;
        while (true) {
            char f = mo17156f();
            if (f == c) {
                this.f7559a = 4;
                if (!z) {
                    int i2 = this.f7567i;
                    str = mo17168a(i2 == -1 ? 0 : i2 + 1, this.f7566h, i, jVar);
                } else {
                    str = jVar.m17127a(this.f7565g, 0, this.f7566h, i);
                }
                this.f7566h = 0;
                mo17156f();
                return str;
            } else if (f == 26) {
                throw new JSONException("unclosed.str");
            } else if (f == '\\') {
                if (!z) {
                    int i3 = this.f7566h;
                    char[] cArr = this.f7565g;
                    if (i3 >= cArr.length) {
                        int length = cArr.length * 2;
                        if (i3 <= length) {
                            i3 = length;
                        }
                        char[] cArr2 = new char[i3];
                        char[] cArr3 = this.f7565g;
                        System.arraycopy(cArr3, 0, cArr2, 0, cArr3.length);
                        this.f7565g = cArr2;
                    }
                    mo17166a(this.f7567i + 1, this.f7565g, 0, this.f7566h);
                    z = true;
                }
                char f2 = mo17156f();
                switch (f2) {
                    case '/':
                        i = (i * 31) + 47;
                        m17196h(IOUtils.DIR_SEPARATOR_UNIX);
                        continue;
                    case '0':
                        i = (i * 31) + f2;
                        m17196h((char) 0);
                        continue;
                    case '1':
                        i = (i * 31) + f2;
                        m17196h((char) 1);
                        continue;
                    case '2':
                        i = (i * 31) + f2;
                        m17196h((char) 2);
                        continue;
                    case '3':
                        i = (i * 31) + f2;
                        m17196h((char) 3);
                        continue;
                    case '4':
                        i = (i * 31) + f2;
                        m17196h((char) 4);
                        continue;
                    case '5':
                        i = (i * 31) + f2;
                        m17196h((char) 5);
                        continue;
                    case '6':
                        i = (i * 31) + f2;
                        m17196h((char) 6);
                        continue;
                    case '7':
                        i = (i * 31) + f2;
                        m17196h((char) 7);
                        continue;
                    default:
                        switch (f2) {
                            case 't':
                                i = (i * 31) + 9;
                                m17196h('\t');
                                continue;
                            case 'u':
                                int parseInt = Integer.parseInt(new String(new char[]{mo17156f(), mo17156f(), mo17156f(), mo17156f()}), 16);
                                i = (i * 31) + parseInt;
                                m17196h((char) parseInt);
                                continue;
                            case 'v':
                                i = (i * 31) + 11;
                                m17196h((char) 11);
                                continue;
                            default:
                                switch (f2) {
                                    case '\"':
                                        i = (i * 31) + 34;
                                        m17196h('\"');
                                        continue;
                                    case '\'':
                                        i = (i * 31) + 39;
                                        m17196h('\'');
                                        continue;
                                    case 'F':
                                    case 'f':
                                        i = (i * 31) + 12;
                                        m17196h('\f');
                                        continue;
                                    case '\\':
                                        i = (i * 31) + 92;
                                        m17196h(IOUtils.DIR_SEPARATOR_WINDOWS);
                                        continue;
                                    case 'b':
                                        i = (i * 31) + 8;
                                        m17196h('\b');
                                        continue;
                                    case 'n':
                                        i = (i * 31) + 10;
                                        m17196h('\n');
                                        continue;
                                    case 'r':
                                        i = (i * 31) + 13;
                                        m17196h('\r');
                                        continue;
                                    case 'x':
                                        char f3 = mo17156f();
                                        this.f7562d = f3;
                                        char f4 = mo17156f();
                                        this.f7562d = f4;
                                        int[] iArr = f7557q;
                                        char c2 = (char) ((iArr[f3] * 16) + iArr[f4]);
                                        i = (i * 31) + c2;
                                        m17196h(c2);
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        this.f7562d = f2;
                                        throw new JSONException("unclosed.str.lit");
                                }
                        }
                }
            } else {
                i = (i * 31) + f;
                if (!z) {
                    this.f7566h++;
                } else {
                    int i4 = this.f7566h;
                    char[] cArr4 = this.f7565g;
                    if (i4 == cArr4.length) {
                        m17196h(f);
                    } else {
                        this.f7566h = i4 + 1;
                        cArr4[i4] = f;
                    }
                }
            }
        }
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: g */
    public final void mo17199g() {
        this.f7566h = 0;
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: b */
    public final String mo17210b(SymbolTable jVar) {
        boolean z = false;
        if (this.f7559a == 1 && this.f7560b == 0 && this.f7563e == 1) {
            this.f7563e = 0;
        }
        boolean[] zArr = com.p168a.p169a.p177f.IOUtils.f7821d;
        int i = this.f7562d;
        if (i >= zArr.length || zArr[i]) {
            z = true;
        }
        if (z) {
            boolean[] zArr2 = com.p168a.p169a.p177f.IOUtils.f7822e;
            this.f7567i = this.f7563e;
            this.f7566h = 1;
            while (true) {
                char f = mo17156f();
                if (f < zArr2.length && !zArr2[f]) {
                    break;
                }
                i = (i * 31) + f;
                this.f7566h++;
            }
            this.f7562d = mo17158d(this.f7563e);
            this.f7559a = 18;
            if (this.f7566h == 4 && i == 3392903 && mo17158d(this.f7567i) == 'n' && mo17158d(this.f7567i + 1) == 'u' && mo17158d(this.f7567i + 2) == 'l' && mo17158d(this.f7567i + 3) == 'l') {
                return null;
            }
            if (jVar == null) {
                return mo17169a(this.f7567i, this.f7566h);
            }
            return mo17168a(this.f7567i, this.f7566h, i, jVar);
        }
        throw new JSONException("illegal identifier : " + this.f7562d + mo17148x());
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: m */
    public final void mo17188m() {
        this.f7567i = this.f7563e;
        this.f7568j = false;
        while (true) {
            char f = mo17156f();
            if (f == '\"') {
                this.f7559a = 4;
                this.f7562d = mo17156f();
                return;
            } else if (f == 26) {
                if (!mo17177B()) {
                    m17196h((char) 26);
                } else {
                    throw new JSONException("unclosed string : " + f);
                }
            } else if (f == '\\') {
                if (!this.f7568j) {
                    this.f7568j = true;
                    int i = this.f7566h;
                    char[] cArr = this.f7565g;
                    if (i >= cArr.length) {
                        int length = cArr.length * 2;
                        if (i <= length) {
                            i = length;
                        }
                        char[] cArr2 = new char[i];
                        char[] cArr3 = this.f7565g;
                        System.arraycopy(cArr3, 0, cArr2, 0, cArr3.length);
                        this.f7565g = cArr2;
                    }
                    mo17167a(this.f7567i + 1, this.f7566h, this.f7565g);
                }
                char f2 = mo17156f();
                switch (f2) {
                    case '/':
                        m17196h(IOUtils.DIR_SEPARATOR_UNIX);
                        continue;
                    case '0':
                        m17196h((char) 0);
                        continue;
                    case '1':
                        m17196h((char) 1);
                        continue;
                    case '2':
                        m17196h((char) 2);
                        continue;
                    case '3':
                        m17196h((char) 3);
                        continue;
                    case '4':
                        m17196h((char) 4);
                        continue;
                    case '5':
                        m17196h((char) 5);
                        continue;
                    case '6':
                        m17196h((char) 6);
                        continue;
                    case '7':
                        m17196h((char) 7);
                        continue;
                    default:
                        switch (f2) {
                            case 't':
                                m17196h('\t');
                                continue;
                            case 'u':
                                m17196h((char) Integer.parseInt(new String(new char[]{mo17156f(), mo17156f(), mo17156f(), mo17156f()}), 16));
                                continue;
                            case 'v':
                                m17196h((char) 11);
                                continue;
                            default:
                                switch (f2) {
                                    case '\"':
                                        m17196h('\"');
                                        continue;
                                    case '\'':
                                        m17196h('\'');
                                        continue;
                                    case 'F':
                                    case 'f':
                                        m17196h('\f');
                                        continue;
                                    case '\\':
                                        m17196h(IOUtils.DIR_SEPARATOR_WINDOWS);
                                        continue;
                                    case 'b':
                                        m17196h('\b');
                                        continue;
                                    case 'n':
                                        m17196h('\n');
                                        continue;
                                    case 'r':
                                        m17196h('\r');
                                        continue;
                                    case 'x':
                                        char f3 = mo17156f();
                                        char f4 = mo17156f();
                                        int[] iArr = f7557q;
                                        m17196h((char) ((iArr[f3] * 16) + iArr[f4]));
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        this.f7562d = f2;
                                        throw new JSONException("unclosed string : " + f2);
                                }
                        }
                }
            } else if (!this.f7568j) {
                this.f7566h++;
            } else {
                int i2 = this.f7566h;
                char[] cArr4 = this.f7565g;
                if (i2 == cArr4.length) {
                    m17196h(f);
                } else {
                    this.f7566h = i2 + 1;
                    cArr4[i2] = f;
                }
            }
        }
    }

    /* renamed from: D */
    public Calendar m17229D() {
        return this.f7569k;
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: v */
    public TimeZone mo17182v() {
        return this.f7570l;
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: w */
    public Locale mo17181w() {
        return this.f7571m;
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: n */
    public final int mo17187n() {
        int i;
        boolean z;
        int i2 = 0;
        if (this.f7567i == -1) {
            this.f7567i = 0;
        }
        int i3 = this.f7567i;
        int i4 = this.f7566h + i3;
        if (mo17158d(i3) == '-') {
            i3++;
            z = true;
            i = Integer.MIN_VALUE;
        } else {
            z = false;
            i = -2147483647;
        }
        if (i3 < i4) {
            i3++;
            i2 = -(mo17158d(i3) - '0');
        }
        while (i3 < i4) {
            int i5 = i3 + 1;
            char d = mo17158d(i3);
            if (d == 'L' || d == 'S' || d == 'B') {
                i3 = i5;
                break;
            }
            int i6 = d - '0';
            if (i2 >= -214748364) {
                int i7 = i2 * 10;
                if (i7 >= i + i6) {
                    i2 = i7 - i6;
                    i3 = i5;
                } else {
                    throw new NumberFormatException(mo17150s());
                }
            } else {
                throw new NumberFormatException(mo17150s());
            }
        }
        if (!z) {
            return -i2;
        }
        if (i3 > this.f7567i + 1) {
            return i2;
        }
        throw new NumberFormatException(mo17150s());
    }

    @Override // com.p168a.p169a.p172c.JSONLexer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        char[] cArr = this.f7565g;
        if (cArr.length <= 8192) {
            f7558r.set(cArr);
        }
        this.f7565g = null;
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: r */
    public final boolean mo17184r() {
        return this.f7566h == 4 && mo17158d(this.f7567i + 1) == '$' && mo17158d(this.f7567i + 2) == 'r' && mo17158d(this.f7567i + 3) == 'e' && mo17158d(this.f7567i + 4) == 'f';
    }

    /* renamed from: a */
    public final boolean m17214a(char[] cArr) {
        if (!mo17151l(cArr)) {
            return false;
        }
        this.f7563e += cArr.length;
        this.f7562d = mo17158d(this.f7563e);
        char c = this.f7562d;
        if (c == '{') {
            mo17156f();
            this.f7559a = 12;
        } else if (c == '[') {
            mo17156f();
            this.f7559a = 14;
        } else if (c == 'S' && mo17158d(this.f7563e + 1) == 'e' && mo17158d(this.f7563e + 2) == 't' && mo17158d(this.f7563e + 3) == '[') {
            this.f7563e += 3;
            this.f7562d = mo17158d(this.f7563e);
            this.f7559a = 21;
        } else {
            mo17205d();
        }
        return true;
    }

    /* renamed from: b */
    public String mo17160b(char[] cArr) {
        this.f7572n = 0;
        if (!mo17151l(cArr)) {
            this.f7572n = -2;
            return m17179z();
        }
        int length = cArr.length;
        int i = length + 1;
        if (mo17158d(this.f7563e + length) != '\"') {
            this.f7572n = -1;
            return m17179z();
        }
        int a = mo17170a('\"', this.f7563e + cArr.length + 1);
        if (a != -1) {
            int length2 = this.f7563e + cArr.length + 1;
            String a2 = mo17169a(length2, a - length2);
            if (a2.indexOf(92) != -1) {
                while (true) {
                    int i2 = 0;
                    for (int i3 = a - 1; i3 >= 0 && mo17158d(i3) == '\\'; i3--) {
                        i2++;
                    }
                    if (i2 % 2 == 0) {
                        break;
                    }
                    a = mo17170a('\"', a + 1);
                }
                int i4 = this.f7563e;
                int length3 = a - ((cArr.length + i4) + 1);
                a2 = m17213a(mo17162b(i4 + cArr.length + 1, length3), length3);
            }
            int i5 = this.f7563e;
            int length4 = i + (a - ((cArr.length + i5) + 1)) + 1;
            int i6 = length4 + 1;
            char d = mo17158d(i5 + length4);
            if (d == ',') {
                this.f7563e += i6;
                this.f7562d = mo17158d(this.f7563e);
                this.f7572n = 3;
                return a2;
            } else if (d == '}') {
                int i7 = i6 + 1;
                char d2 = mo17158d(this.f7563e + i6);
                if (d2 == ',') {
                    this.f7559a = 16;
                    this.f7563e += i7;
                    this.f7562d = mo17158d(this.f7563e);
                } else if (d2 == ']') {
                    this.f7559a = 15;
                    this.f7563e += i7;
                    this.f7562d = mo17158d(this.f7563e);
                } else if (d2 == '}') {
                    this.f7559a = 13;
                    this.f7563e += i7;
                    this.f7562d = mo17158d(this.f7563e);
                } else if (d2 == 26) {
                    this.f7559a = 20;
                    this.f7563e += i7 - 1;
                    this.f7562d = (char) 26;
                } else {
                    this.f7572n = -1;
                    return m17179z();
                }
                this.f7572n = 4;
                return a2;
            } else {
                this.f7572n = -1;
                return m17179z();
            }
        } else {
            throw new JSONException("unclosed str");
        }
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: f */
    public String mo17200f(char c) {
        this.f7572n = 0;
        char d = mo17158d(this.f7563e + 0);
        if (d == 'n') {
            if (mo17158d(this.f7563e + 1) != 'u' || mo17158d(this.f7563e + 1 + 1) != 'l' || mo17158d(this.f7563e + 1 + 2) != 'l') {
                this.f7572n = -1;
                return null;
            } else if (mo17158d(this.f7563e + 4) == c) {
                this.f7563e += 5;
                this.f7562d = mo17158d(this.f7563e);
                this.f7572n = 3;
                return null;
            } else {
                this.f7572n = -1;
                return null;
            }
        } else if (d != '\"') {
            this.f7572n = -1;
            return m17179z();
        } else {
            int i = this.f7563e + 1;
            int a = mo17170a('\"', i);
            if (a != -1) {
                String a2 = mo17169a(this.f7563e + 1, a - i);
                if (a2.indexOf(92) != -1) {
                    while (true) {
                        int i2 = 0;
                        for (int i3 = a - 1; i3 >= 0 && mo17158d(i3) == '\\'; i3--) {
                            i2++;
                        }
                        if (i2 % 2 == 0) {
                            break;
                        }
                        a = mo17170a('\"', a + 1);
                    }
                    int i4 = a - i;
                    a2 = m17213a(mo17162b(this.f7563e + 1, i4), i4);
                }
                int i5 = this.f7563e;
                int i6 = 1 + (a - (i5 + 1)) + 1;
                int i7 = i6 + 1;
                if (mo17158d(i5 + i6) == c) {
                    this.f7563e += i7;
                    this.f7562d = mo17158d(this.f7563e);
                    this.f7572n = 3;
                    return a2;
                }
                this.f7572n = -1;
                return a2;
            }
            throw new JSONException("unclosed str");
        }
    }

    /* renamed from: c */
    public long mo17159c(char[] cArr) {
        this.f7572n = 0;
        if (!mo17151l(cArr)) {
            this.f7572n = -2;
            return 0L;
        }
        int length = cArr.length;
        int i = length + 1;
        if (mo17158d(this.f7563e + length) != '\"') {
            this.f7572n = -1;
            return 0L;
        }
        long j = -2128831035;
        while (true) {
            int i2 = i + 1;
            char d = mo17158d(this.f7563e + i);
            if (d == '\"') {
                int i3 = i2 + 1;
                char d2 = mo17158d(this.f7563e + i2);
                if (d2 == ',') {
                    this.f7563e += i3;
                    this.f7562d = mo17158d(this.f7563e);
                    this.f7572n = 3;
                    return j;
                } else if (d2 == '}') {
                    int i4 = i3 + 1;
                    char d3 = mo17158d(this.f7563e + i3);
                    if (d3 == ',') {
                        this.f7559a = 16;
                        this.f7563e += i4;
                        this.f7562d = mo17158d(this.f7563e);
                    } else if (d3 == ']') {
                        this.f7559a = 15;
                        this.f7563e += i4;
                        this.f7562d = mo17158d(this.f7563e);
                    } else if (d3 == '}') {
                        this.f7559a = 13;
                        this.f7563e += i4;
                        this.f7562d = mo17158d(this.f7563e);
                    } else if (d3 == 26) {
                        this.f7559a = 20;
                        this.f7563e += i4 - 1;
                        this.f7562d = (char) 26;
                    } else {
                        this.f7572n = -1;
                        return 0L;
                    }
                    this.f7572n = 4;
                    return j;
                } else {
                    this.f7572n = -1;
                    return 0L;
                }
            } else {
                j = (j ^ d) * 16777619;
                if (d == '\\') {
                    this.f7572n = -1;
                    return 0L;
                }
                i = i2;
            }
        }
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: a */
    public Enum<?> mo17217a(Class<?> cls, SymbolTable jVar, char c) {
        String b = m17209b(jVar, c);
        if (b == null) {
            return null;
        }
        return Enum.valueOf(cls, b);
    }

    /* renamed from: b */
    public String m17209b(SymbolTable jVar, char c) {
        this.f7572n = 0;
        char d = mo17158d(this.f7563e + 0);
        if (d == 'n') {
            if (mo17158d(this.f7563e + 1) != 'u' || mo17158d(this.f7563e + 1 + 1) != 'l' || mo17158d(this.f7563e + 1 + 2) != 'l') {
                this.f7572n = -1;
                return null;
            } else if (mo17158d(this.f7563e + 4) == c) {
                this.f7563e += 5;
                this.f7562d = mo17158d(this.f7563e);
                this.f7572n = 3;
                return null;
            } else {
                this.f7572n = -1;
                return null;
            }
        } else if (d != '\"') {
            this.f7572n = -1;
            return null;
        } else {
            int i = 1;
            int i2 = 0;
            while (true) {
                int i3 = i + 1;
                char d2 = mo17158d(this.f7563e + i);
                if (d2 == '\"') {
                    int i4 = this.f7563e;
                    int i5 = i4 + 0 + 1;
                    String a = mo17168a(i5, ((i4 + i3) - i5) - 1, i2, jVar);
                    int i6 = i3 + 1;
                    char d3 = mo17158d(this.f7563e + i3);
                    while (d3 != c) {
                        if (m17193i(d3)) {
                            i6++;
                            d3 = mo17158d(this.f7563e + i6);
                        } else {
                            this.f7572n = -1;
                            return a;
                        }
                    }
                    this.f7563e += i6;
                    this.f7562d = mo17158d(this.f7563e);
                    this.f7572n = 3;
                    return a;
                }
                i2 = (i2 * 31) + d2;
                if (d2 == '\\') {
                    this.f7572n = -1;
                    return null;
                }
                i = i3;
            }
        }
    }

    /* renamed from: d */
    public int mo17157d(char[] cArr) {
        int i;
        char d;
        this.f7572n = 0;
        if (!mo17151l(cArr)) {
            this.f7572n = -2;
            return 0;
        }
        int length = cArr.length;
        int i2 = length + 1;
        char d2 = mo17158d(this.f7563e + length);
        boolean z = d2 == '-';
        if (z) {
            i2++;
            d2 = mo17158d(this.f7563e + i2);
        }
        if (d2 < '0' || d2 > '9') {
            this.f7572n = -1;
            return 0;
        }
        int i3 = d2 - '0';
        while (true) {
            i = i2 + 1;
            d = mo17158d(this.f7563e + i2);
            if (d < '0' || d > '9') {
                break;
            }
            i3 = (i3 * 10) + (d - '0');
            i2 = i;
        }
        if (d == '.') {
            this.f7572n = -1;
            return 0;
        } else if ((i3 < 0 || i > cArr.length + 14) && !(i3 == Integer.MIN_VALUE && i == 17 && z)) {
            this.f7572n = -1;
            return 0;
        } else if (d == ',') {
            this.f7563e += i;
            this.f7562d = mo17158d(this.f7563e);
            this.f7572n = 3;
            this.f7559a = 16;
            return z ? -i3 : i3;
        } else if (d == '}') {
            int i4 = i + 1;
            char d3 = mo17158d(this.f7563e + i);
            if (d3 == ',') {
                this.f7559a = 16;
                this.f7563e += i4;
                this.f7562d = mo17158d(this.f7563e);
            } else if (d3 == ']') {
                this.f7559a = 15;
                this.f7563e += i4;
                this.f7562d = mo17158d(this.f7563e);
            } else if (d3 == '}') {
                this.f7559a = 13;
                this.f7563e += i4;
                this.f7562d = mo17158d(this.f7563e);
            } else if (d3 == 26) {
                this.f7559a = 20;
                this.f7563e += i4 - 1;
                this.f7562d = (char) 26;
            } else {
                this.f7572n = -1;
                return 0;
            }
            this.f7572n = 4;
            return z ? -i3 : i3;
        } else {
            this.f7572n = -1;
            return 0;
        }
    }

    /* renamed from: e */
    public final int[] m17201e(char[] cArr) {
        int i;
        int i2;
        char c;
        int[] iArr;
        boolean z;
        int i3;
        char d;
        this.f7572n = 0;
        int[] iArr2 = null;
        if (!mo17151l(cArr)) {
            this.f7572n = -2;
            return null;
        }
        int length = cArr.length;
        int i4 = length + 1;
        if (mo17158d(this.f7563e + length) != '[') {
            this.f7572n = -2;
            return null;
        }
        int i5 = i4 + 1;
        char d2 = mo17158d(this.f7563e + i4);
        int[] iArr3 = new int[16];
        if (d2 == ']') {
            i = i5 + 1;
            c = mo17158d(this.f7563e + i5);
            i2 = 0;
        } else {
            int i6 = 0;
            while (true) {
                if (d2 == '-') {
                    i5++;
                    d2 = mo17158d(this.f7563e + i5);
                    z = true;
                } else {
                    z = false;
                }
                if (d2 < '0' || d2 > '9') {
                    break;
                }
                int i7 = d2 - '0';
                while (true) {
                    i3 = i5 + 1;
                    d = mo17158d(this.f7563e + i5);
                    if (d < '0' || d > '9') {
                        break;
                    }
                    i7 = (i7 * 10) + (d - '0');
                    i5 = i3;
                }
                if (i6 >= iArr3.length) {
                    int[] iArr4 = new int[(iArr3.length * 3) / 2];
                    System.arraycopy(iArr3, 0, iArr4, 0, i6);
                    iArr3 = iArr4;
                }
                i2 = i6 + 1;
                if (z) {
                    i7 = -i7;
                }
                iArr3[i6] = i7;
                if (d == ',') {
                    i5 = i3 + 1;
                    d2 = mo17158d(this.f7563e + i3);
                    iArr2 = null;
                } else if (d == ']') {
                    i = i3 + 1;
                    c = mo17158d(this.f7563e + i3);
                    break;
                } else {
                    iArr2 = null;
                    d2 = d;
                    i5 = i3;
                }
                i6 = i2;
            }
            this.f7572n = -1;
            return iArr2;
        }
        if (i2 != iArr3.length) {
            iArr = new int[i2];
            System.arraycopy(iArr3, 0, iArr, 0, i2);
        } else {
            iArr = iArr3;
        }
        if (c == ',') {
            this.f7563e += i - 1;
            mo17156f();
            this.f7572n = 3;
            this.f7559a = 16;
            return iArr;
        } else if (c == '}') {
            int i8 = i + 1;
            char d3 = mo17158d(this.f7563e + i);
            if (d3 == ',') {
                this.f7559a = 16;
                this.f7563e += i8 - 1;
                mo17156f();
            } else if (d3 == ']') {
                this.f7559a = 15;
                this.f7563e += i8 - 1;
                mo17156f();
            } else if (d3 == '}') {
                this.f7559a = 13;
                this.f7563e += i8 - 1;
                mo17156f();
            } else if (d3 == 26) {
                this.f7563e += i8 - 1;
                this.f7559a = 20;
                this.f7562d = (char) 26;
            } else {
                this.f7572n = -1;
                return null;
            }
            this.f7572n = 4;
            return iArr;
        } else {
            this.f7572n = -1;
            return null;
        }
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: e */
    public boolean mo17202e(char c) {
        boolean z = false;
        this.f7572n = 0;
        char d = mo17158d(this.f7563e + 0);
        int i = 2;
        if (d == 't') {
            if (mo17158d(this.f7563e + 1) == 'r' && mo17158d(this.f7563e + 1 + 1) == 'u' && mo17158d(this.f7563e + 1 + 2) == 'e') {
                d = mo17158d(this.f7563e + 4);
                z = true;
                i = 5;
            } else {
                this.f7572n = -1;
                return false;
            }
        } else if (d == 'f') {
            if (mo17158d(this.f7563e + 1) == 'a' && mo17158d(this.f7563e + 1 + 1) == 'l' && mo17158d(this.f7563e + 1 + 2) == 's' && mo17158d(this.f7563e + 1 + 3) == 'e') {
                d = mo17158d(this.f7563e + 5);
                i = 6;
            } else {
                this.f7572n = -1;
                return false;
            }
        } else if (d == '1') {
            d = mo17158d(this.f7563e + 1);
            z = true;
        } else if (d == '0') {
            d = mo17158d(this.f7563e + 1);
        } else {
            i = 1;
        }
        while (d != c) {
            if (m17193i(d)) {
                i++;
                d = mo17158d(this.f7563e + i);
            } else {
                this.f7572n = -1;
                return z;
            }
        }
        this.f7563e += i;
        this.f7562d = mo17158d(this.f7563e);
        this.f7572n = 3;
        return z;
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: a */
    public int mo17175a(char c) {
        int i;
        char d;
        this.f7572n = 0;
        char d2 = mo17158d(this.f7563e + 0);
        int i2 = 1;
        boolean z = d2 == '-';
        if (z) {
            d2 = mo17158d(this.f7563e + 1);
            i2 = 2;
        }
        if (d2 < '0' || d2 > '9') {
            this.f7572n = -1;
            return 0;
        }
        int i3 = d2 - '0';
        while (true) {
            i = i2 + 1;
            d = mo17158d(this.f7563e + i2);
            if (d < '0' || d > '9') {
                break;
            }
            i3 = (i3 * 10) + (d - '0');
            i2 = i;
        }
        if (d == '.') {
            this.f7572n = -1;
            return 0;
        } else if (i3 < 0) {
            this.f7572n = -1;
            return 0;
        } else {
            while (d != c) {
                if (m17193i(d)) {
                    i++;
                    d = mo17158d(this.f7563e + i);
                } else {
                    this.f7572n = -1;
                    return z ? -i3 : i3;
                }
            }
            this.f7563e += i;
            this.f7562d = mo17158d(this.f7563e);
            this.f7572n = 3;
            this.f7559a = 16;
            return z ? -i3 : i3;
        }
    }

    /* renamed from: f */
    public boolean mo17155f(char[] cArr) {
        boolean z;
        int i;
        this.f7572n = 0;
        if (!mo17151l(cArr)) {
            this.f7572n = -2;
            return false;
        }
        int length = cArr.length;
        int i2 = length + 1;
        char d = mo17158d(this.f7563e + length);
        if (d == 't') {
            int i3 = i2 + 1;
            if (mo17158d(this.f7563e + i2) != 'r') {
                this.f7572n = -1;
                return false;
            }
            int i4 = i3 + 1;
            if (mo17158d(this.f7563e + i3) != 'u') {
                this.f7572n = -1;
                return false;
            }
            i = i4 + 1;
            if (mo17158d(this.f7563e + i4) != 'e') {
                this.f7572n = -1;
                return false;
            }
            z = true;
        } else if (d == 'f') {
            int i5 = i2 + 1;
            if (mo17158d(this.f7563e + i2) != 'a') {
                this.f7572n = -1;
                return false;
            }
            int i6 = i5 + 1;
            if (mo17158d(this.f7563e + i5) != 'l') {
                this.f7572n = -1;
                return false;
            }
            int i7 = i6 + 1;
            if (mo17158d(this.f7563e + i6) != 's') {
                this.f7572n = -1;
                return false;
            }
            i = i7 + 1;
            if (mo17158d(this.f7563e + i7) != 'e') {
                this.f7572n = -1;
                return false;
            }
            z = false;
        } else {
            this.f7572n = -1;
            return false;
        }
        int i8 = i + 1;
        char d2 = mo17158d(this.f7563e + i);
        if (d2 == ',') {
            this.f7563e += i8;
            this.f7562d = mo17158d(this.f7563e);
            this.f7572n = 3;
            this.f7559a = 16;
            return z;
        } else if (d2 == '}') {
            int i9 = i8 + 1;
            char d3 = mo17158d(this.f7563e + i8);
            if (d3 == ',') {
                this.f7559a = 16;
                this.f7563e += i9;
                this.f7562d = mo17158d(this.f7563e);
            } else if (d3 == ']') {
                this.f7559a = 15;
                this.f7563e += i9;
                this.f7562d = mo17158d(this.f7563e);
            } else if (d3 == '}') {
                this.f7559a = 13;
                this.f7563e += i9;
                this.f7562d = mo17158d(this.f7563e);
            } else if (d3 == 26) {
                this.f7559a = 20;
                this.f7563e += i9 - 1;
                this.f7562d = (char) 26;
            } else {
                this.f7572n = -1;
                return false;
            }
            this.f7572n = 4;
            return z;
        } else {
            this.f7572n = -1;
            return false;
        }
    }

    /* renamed from: g */
    public long mo17154g(char[] cArr) {
        boolean z;
        int i;
        int i2;
        char d;
        this.f7572n = 0;
        if (!mo17151l(cArr)) {
            this.f7572n = -2;
            return 0L;
        }
        int length = cArr.length;
        int i3 = length + 1;
        char d2 = mo17158d(this.f7563e + length);
        if (d2 == '-') {
            i = i3 + 1;
            d2 = mo17158d(this.f7563e + i3);
            z = true;
        } else {
            i = i3;
            z = false;
        }
        if (d2 < '0' || d2 > '9') {
            this.f7572n = -1;
            return 0L;
        }
        long j = d2 - '0';
        while (true) {
            i2 = i + 1;
            d = mo17158d(this.f7563e + i);
            if (d < '0' || d > '9') {
                break;
            }
            j = (j * 10) + (d - '0');
            i = i2;
        }
        if (d == '.') {
            this.f7572n = -1;
            return 0L;
        } else if (j < 0 || i2 > 21) {
            this.f7572n = -1;
            return 0L;
        } else if (d == ',') {
            this.f7563e += i2;
            this.f7562d = mo17158d(this.f7563e);
            this.f7572n = 3;
            this.f7559a = 16;
            return z ? -j : j;
        } else if (d == '}') {
            int i4 = i2 + 1;
            char d3 = mo17158d(this.f7563e + i2);
            if (d3 == ',') {
                this.f7559a = 16;
                this.f7563e += i4;
                this.f7562d = mo17158d(this.f7563e);
            } else if (d3 == ']') {
                this.f7559a = 15;
                this.f7563e += i4;
                this.f7562d = mo17158d(this.f7563e);
            } else if (d3 == '}') {
                this.f7559a = 13;
                this.f7563e += i4;
                this.f7562d = mo17158d(this.f7563e);
            } else if (d3 == 26) {
                this.f7559a = 20;
                this.f7563e += i4 - 1;
                this.f7562d = (char) 26;
            } else {
                this.f7572n = -1;
                return 0L;
            }
            this.f7572n = 4;
            return z ? -j : j;
        } else {
            this.f7572n = -1;
            return 0L;
        }
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: b */
    public long mo17164b(char c) {
        int i;
        char d;
        boolean z = false;
        this.f7572n = 0;
        char d2 = mo17158d(this.f7563e + 0);
        int i2 = 1;
        if (d2 == '-') {
            z = true;
        }
        if (z) {
            d2 = mo17158d(this.f7563e + 1);
            i2 = 2;
        }
        if (d2 < '0' || d2 > '9') {
            this.f7572n = -1;
            return 0L;
        }
        long j = d2 - '0';
        while (true) {
            i = i2 + 1;
            d = mo17158d(this.f7563e + i2);
            if (d < '0' || d > '9') {
                break;
            }
            j = (j * 10) + (d - '0');
            i2 = i;
        }
        if (d == '.') {
            this.f7572n = -1;
            return 0L;
        } else if (j < 0) {
            this.f7572n = -1;
            return 0L;
        } else {
            while (d != c) {
                if (m17193i(d)) {
                    i++;
                    d = mo17158d(this.f7563e + i);
                } else {
                    this.f7572n = -1;
                    return j;
                }
            }
            this.f7563e += i;
            this.f7562d = mo17158d(this.f7563e);
            this.f7572n = 3;
            this.f7559a = 16;
            return z ? -j : j;
        }
    }

    /* renamed from: h */
    public final float m17195h(char[] cArr) {
        int i;
        char d;
        int i2;
        int length;
        this.f7572n = 0;
        if (!mo17151l(cArr)) {
            this.f7572n = -2;
            return 0.0f;
        }
        int length2 = cArr.length;
        int i3 = length2 + 1;
        char d2 = mo17158d(this.f7563e + length2);
        if (d2 < '0' || d2 > '9') {
            this.f7572n = -1;
            return 0.0f;
        }
        while (true) {
            i = i3 + 1;
            d = mo17158d(this.f7563e + i3);
            if (d < '0' || d > '9') {
                break;
            }
            i3 = i;
        }
        if (d == '.') {
            int i4 = i + 1;
            char d3 = mo17158d(this.f7563e + i);
            if (d3 >= '0' && d3 <= '9') {
                while (true) {
                    i = i4 + 1;
                    d = mo17158d(this.f7563e + i4);
                    if (d < '0' || d > '9') {
                        break;
                    }
                    i4 = i;
                }
            } else {
                this.f7572n = -1;
                return 0.0f;
            }
        }
        float parseFloat = Float.parseFloat(mo17169a(cArr.length + this.f7563e, ((i2 + i) - length) - 1));
        if (d == ',') {
            this.f7563e += i;
            this.f7562d = mo17158d(this.f7563e);
            this.f7572n = 3;
            this.f7559a = 16;
            return parseFloat;
        } else if (d == '}') {
            int i5 = i + 1;
            char d4 = mo17158d(this.f7563e + i);
            if (d4 == ',') {
                this.f7559a = 16;
                this.f7563e += i5;
                this.f7562d = mo17158d(this.f7563e);
            } else if (d4 == ']') {
                this.f7559a = 15;
                this.f7563e += i5;
                this.f7562d = mo17158d(this.f7563e);
            } else if (d4 == '}') {
                this.f7559a = 13;
                this.f7563e += i5;
                this.f7562d = mo17158d(this.f7563e);
            } else if (d4 == 26) {
                this.f7563e += i5 - 1;
                this.f7559a = 20;
                this.f7562d = (char) 26;
            } else {
                this.f7572n = -1;
                return 0.0f;
            }
            this.f7572n = 4;
            return parseFloat;
        } else {
            this.f7572n = -1;
            return 0.0f;
        }
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: c */
    public final float mo17207c(char c) {
        int i;
        char d;
        int i2;
        char c2;
        this.f7572n = 0;
        char d2 = mo17158d(this.f7563e + 0);
        if (d2 < '0' || d2 > '9') {
            this.f7572n = -1;
            return 0.0f;
        }
        int i3 = 1;
        while (true) {
            i = i3 + 1;
            d = mo17158d(this.f7563e + i3);
            if (d < '0' || d > '9') {
                break;
            }
            i3 = i;
        }
        if (d == '.') {
            int i4 = i + 1;
            char d3 = mo17158d(this.f7563e + i);
            if (d3 >= '0' && d3 <= '9') {
                while (true) {
                    i2 = i4 + 1;
                    c2 = mo17158d(this.f7563e + i4);
                    if (c2 < '0' || c2 > '9') {
                        break;
                    }
                    i4 = i2;
                }
            } else {
                this.f7572n = -1;
                return 0.0f;
            }
        } else {
            c2 = d;
            i2 = i;
        }
        int i5 = this.f7563e;
        float parseFloat = Float.parseFloat(mo17169a(i5, ((i5 + i2) - i5) - 1));
        if (c2 == c) {
            this.f7563e += i2;
            this.f7562d = mo17158d(this.f7563e);
            this.f7572n = 3;
            this.f7559a = 16;
            return parseFloat;
        }
        this.f7572n = -1;
        return parseFloat;
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: d */
    public final double mo17204d(char c) {
        int i;
        char d;
        int i2;
        this.f7572n = 0;
        char d2 = mo17158d(this.f7563e + 0);
        if (d2 < '0' || d2 > '9') {
            this.f7572n = -1;
            return 0.0d;
        }
        int i3 = 1;
        while (true) {
            i = i3 + 1;
            d = mo17158d(this.f7563e + i3);
            if (d < '0' || d > '9') {
                break;
            }
            i3 = i;
        }
        if (d == '.') {
            int i4 = i + 1;
            char d3 = mo17158d(this.f7563e + i);
            if (d3 >= '0' && d3 <= '9') {
                while (true) {
                    i2 = i4 + 1;
                    d = mo17158d(this.f7563e + i4);
                    if (d < '0' || d > '9') {
                        break;
                    }
                    i4 = i2;
                }
            } else {
                this.f7572n = -1;
                return 0.0d;
            }
        } else {
            i2 = i;
        }
        int i5 = this.f7563e;
        double parseDouble = Double.parseDouble(mo17169a(i5, ((i5 + i2) - i5) - 1));
        if (d == c) {
            this.f7563e += i2;
            this.f7562d = mo17158d(this.f7563e);
            this.f7572n = 3;
            this.f7559a = 16;
            return parseDouble;
        }
        this.f7572n = -1;
        return parseDouble;
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x01b9, code lost:
        r18.f7572n = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01bc, code lost:
        return r4;
     */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float[] m17192i(char[] r19) {
        /*
            Method dump skipped, instructions count: 445
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p168a.p169a.p172c.JSONLexerBase.m17192i(char[]):float[]");
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x0227, code lost:
        r19.f7572n = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x022d, code lost:
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b2, code lost:
        r19.f7572n = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b6, code lost:
        return r4;
     */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float[][] m17190j(char[] r20) {
        /*
            Method dump skipped, instructions count: 566
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p168a.p169a.p172c.JSONLexerBase.m17190j(char[]):float[][]");
    }

    /* renamed from: k */
    public final double m17189k(char[] cArr) {
        int i;
        char d;
        int i2;
        int length;
        this.f7572n = 0;
        if (!mo17151l(cArr)) {
            this.f7572n = -2;
            return 0.0d;
        }
        int length2 = cArr.length;
        int i3 = length2 + 1;
        char d2 = mo17158d(this.f7563e + length2);
        if (d2 < '0' || d2 > '9') {
            this.f7572n = -1;
            return 0.0d;
        }
        while (true) {
            i = i3 + 1;
            d = mo17158d(this.f7563e + i3);
            if (d < '0' || d > '9') {
                break;
            }
            i3 = i;
        }
        if (d == '.') {
            int i4 = i + 1;
            char d3 = mo17158d(this.f7563e + i);
            if (d3 >= '0' && d3 <= '9') {
                while (true) {
                    i = i4 + 1;
                    d = mo17158d(this.f7563e + i4);
                    if (d < '0' || d > '9') {
                        break;
                    }
                    i4 = i;
                }
            } else {
                this.f7572n = -1;
                return 0.0d;
            }
        }
        if (d == 'e' || d == 'E') {
            int i5 = i + 1;
            d = mo17158d(this.f7563e + i);
            if (d == '+' || d == '-') {
                i = i5 + 1;
                d = mo17158d(this.f7563e + i5);
            } else {
                i = i5;
            }
            while (d >= '0' && d <= '9') {
                i++;
                d = mo17158d(this.f7563e + i);
            }
        }
        double parseDouble = Double.parseDouble(mo17169a(cArr.length + this.f7563e, ((i2 + i) - length) - 1));
        if (d == ',') {
            this.f7563e += i;
            this.f7562d = mo17158d(this.f7563e);
            this.f7572n = 3;
            this.f7559a = 16;
            return parseDouble;
        } else if (d == '}') {
            int i6 = i + 1;
            char d4 = mo17158d(this.f7563e + i);
            if (d4 == ',') {
                this.f7559a = 16;
                this.f7563e += i6;
                this.f7562d = mo17158d(this.f7563e);
            } else if (d4 == ']') {
                this.f7559a = 15;
                this.f7563e += i6;
                this.f7562d = mo17158d(this.f7563e);
            } else if (d4 == '}') {
                this.f7559a = 13;
                this.f7563e += i6;
                this.f7562d = mo17158d(this.f7563e);
            } else if (d4 == 26) {
                this.f7559a = 20;
                this.f7563e += i6 - 1;
                this.f7562d = (char) 26;
            } else {
                this.f7572n = -1;
                return 0.0d;
            }
            this.f7572n = 4;
            return parseDouble;
        } else {
            this.f7572n = -1;
            return 0.0d;
        }
    }

    /* renamed from: E */
    public final void m17228E() {
        if (this.f7562d == 't') {
            mo17156f();
            if (this.f7562d == 'r') {
                mo17156f();
                if (this.f7562d == 'u') {
                    mo17156f();
                    if (this.f7562d == 'e') {
                        mo17156f();
                        char c = this.f7562d;
                        if (c == ' ' || c == ',' || c == '}' || c == ']' || c == '\n' || c == '\r' || c == '\t' || c == 26 || c == '\f' || c == '\b' || c == ':' || c == '/') {
                            this.f7559a = 6;
                            return;
                        }
                        throw new JSONException("scan true error");
                    }
                    throw new JSONException("error parse true");
                }
                throw new JSONException("error parse true");
            }
            throw new JSONException("error parse true");
        }
        throw new JSONException("error parse true");
    }

    /* renamed from: F */
    public final void m17227F() {
        if (this.f7562d == 'n') {
            mo17156f();
            char c = this.f7562d;
            if (c == 'u') {
                mo17156f();
                if (this.f7562d == 'l') {
                    mo17156f();
                    if (this.f7562d == 'l') {
                        mo17156f();
                        char c2 = this.f7562d;
                        if (c2 == ' ' || c2 == ',' || c2 == '}' || c2 == ']' || c2 == '\n' || c2 == '\r' || c2 == '\t' || c2 == 26 || c2 == '\f' || c2 == '\b') {
                            this.f7559a = 8;
                            return;
                        }
                        throw new JSONException("scan null error");
                    }
                    throw new JSONException("error parse null");
                }
                throw new JSONException("error parse null");
            } else if (c == 'e') {
                mo17156f();
                if (this.f7562d == 'w') {
                    mo17156f();
                    char c3 = this.f7562d;
                    if (c3 == ' ' || c3 == ',' || c3 == '}' || c3 == ']' || c3 == '\n' || c3 == '\r' || c3 == '\t' || c3 == 26 || c3 == '\f' || c3 == '\b') {
                        this.f7559a = 9;
                        return;
                    }
                    throw new JSONException("scan new error");
                }
                throw new JSONException("error parse new");
            } else {
                throw new JSONException("error parse new");
            }
        } else {
            throw new JSONException("error parse null or new");
        }
    }

    /* renamed from: G */
    public final void m17226G() {
        if (this.f7562d == 'f') {
            mo17156f();
            if (this.f7562d == 'a') {
                mo17156f();
                if (this.f7562d == 'l') {
                    mo17156f();
                    if (this.f7562d == 's') {
                        mo17156f();
                        if (this.f7562d == 'e') {
                            mo17156f();
                            char c = this.f7562d;
                            if (c == ' ' || c == ',' || c == '}' || c == ']' || c == '\n' || c == '\r' || c == '\t' || c == 26 || c == '\f' || c == '\b' || c == ':' || c == '/') {
                                this.f7559a = 7;
                                return;
                            }
                            throw new JSONException("scan false error");
                        }
                        throw new JSONException("error parse false");
                    }
                    throw new JSONException("error parse false");
                }
                throw new JSONException("error parse false");
            }
            throw new JSONException("error parse false");
        }
        throw new JSONException("error parse false");
    }

    /* renamed from: H */
    public final void m17225H() {
        this.f7567i = this.f7563e - 1;
        this.f7568j = false;
        do {
            this.f7566h++;
            mo17156f();
        } while (Character.isLetterOrDigit(this.f7562d));
        String l = mo17152l();
        if ("null".equalsIgnoreCase(l)) {
            this.f7559a = 8;
        } else if ("new".equals(l)) {
            this.f7559a = 9;
        } else if ("true".equals(l)) {
            this.f7559a = 6;
        } else if (BUGLY.SDK_IS_DEV.equals(l)) {
            this.f7559a = 7;
        } else if ("undefined".equals(l)) {
            this.f7559a = 23;
        } else if ("Set".equals(l)) {
            this.f7559a = 21;
        } else if ("TreeSet".equals(l)) {
            this.f7559a = 22;
        } else {
            this.f7559a = 18;
        }
    }

    /* renamed from: a */
    public static String m17213a(char[] cArr, int i) {
        char[] cArr2 = new char[i];
        int i2 = 0;
        int i3 = 0;
        while (i2 < i) {
            char c = cArr[i2];
            if (c != '\\') {
                i3++;
                cArr2[i3] = c;
            } else {
                i2++;
                char c2 = cArr[i2];
                switch (c2) {
                    case '/':
                        i3++;
                        cArr2[i3] = IOUtils.DIR_SEPARATOR_UNIX;
                        continue;
                    case '0':
                        i3++;
                        cArr2[i3] = 0;
                        continue;
                    case '1':
                        i3++;
                        cArr2[i3] = 1;
                        continue;
                    case '2':
                        i3++;
                        cArr2[i3] = 2;
                        continue;
                    case '3':
                        i3++;
                        cArr2[i3] = 3;
                        continue;
                    case '4':
                        i3++;
                        cArr2[i3] = 4;
                        continue;
                    case '5':
                        i3++;
                        cArr2[i3] = 5;
                        continue;
                    case '6':
                        i3++;
                        cArr2[i3] = 6;
                        continue;
                    case '7':
                        i3++;
                        cArr2[i3] = 7;
                        continue;
                    default:
                        switch (c2) {
                            case 't':
                                i3++;
                                cArr2[i3] = '\t';
                                continue;
                            case 'u':
                                i3++;
                                int i4 = i2 + 1;
                                int i5 = i4 + 1;
                                int i6 = i5 + 1;
                                i2 = i6 + 1;
                                cArr2[i3] = (char) Integer.parseInt(new String(new char[]{cArr[i4], cArr[i5], cArr[i6], cArr[i2]}), 16);
                                continue;
                            case 'v':
                                i3++;
                                cArr2[i3] = 11;
                                continue;
                            default:
                                switch (c2) {
                                    case '\"':
                                        i3++;
                                        cArr2[i3] = '\"';
                                        continue;
                                    case '\'':
                                        i3++;
                                        cArr2[i3] = '\'';
                                        continue;
                                    case 'F':
                                    case 'f':
                                        i3++;
                                        cArr2[i3] = '\f';
                                        continue;
                                    case '\\':
                                        i3++;
                                        cArr2[i3] = IOUtils.DIR_SEPARATOR_WINDOWS;
                                        continue;
                                    case 'b':
                                        i3++;
                                        cArr2[i3] = '\b';
                                        continue;
                                    case 'n':
                                        i3++;
                                        cArr2[i3] = '\n';
                                        continue;
                                    case 'r':
                                        i3++;
                                        cArr2[i3] = '\r';
                                        continue;
                                    case 'x':
                                        i3++;
                                        int[] iArr = f7557q;
                                        int i7 = i2 + 1;
                                        i2 = i7 + 1;
                                        cArr2[i3] = (char) ((iArr[cArr[i7]] * 16) + iArr[cArr[i2]]);
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        throw new JSONException("unclosed.str.lit");
                                }
                        }
                }
            }
            i2++;
        }
        return new String(cArr2, 0, i3);
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: p */
    public boolean mo17178p() {
        int i = 0;
        while (true) {
            char d = mo17158d(i);
            if (d == 26) {
                this.f7559a = 20;
                return true;
            } else if (!m17193i(d)) {
                return false;
            } else {
                i++;
            }
        }
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: c */
    public final void mo17208c() {
        while (true) {
            char c = this.f7562d;
            if (c > '/') {
                return;
            }
            if (c == ' ' || c == '\r' || c == '\n' || c == '\t' || c == '\f' || c == '\b') {
                mo17156f();
            } else if (c == '/') {
                m17230C();
            } else {
                return;
            }
        }
    }

    /* renamed from: J */
    private void m17223J() {
        this.f7567i = this.f7563e;
        this.f7568j = false;
        while (true) {
            char f = mo17156f();
            if (f == '\'') {
                this.f7559a = 4;
                mo17156f();
                return;
            } else if (f == 26) {
                if (!mo17177B()) {
                    m17196h((char) 26);
                } else {
                    throw new JSONException("unclosed single-quote string");
                }
            } else if (f == '\\') {
                if (!this.f7568j) {
                    this.f7568j = true;
                    int i = this.f7566h;
                    char[] cArr = this.f7565g;
                    if (i > cArr.length) {
                        char[] cArr2 = new char[i * 2];
                        System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
                        this.f7565g = cArr2;
                    }
                    mo17167a(this.f7567i + 1, this.f7566h, this.f7565g);
                }
                char f2 = mo17156f();
                switch (f2) {
                    case '/':
                        m17196h(IOUtils.DIR_SEPARATOR_UNIX);
                        continue;
                    case '0':
                        m17196h((char) 0);
                        continue;
                    case '1':
                        m17196h((char) 1);
                        continue;
                    case '2':
                        m17196h((char) 2);
                        continue;
                    case '3':
                        m17196h((char) 3);
                        continue;
                    case '4':
                        m17196h((char) 4);
                        continue;
                    case '5':
                        m17196h((char) 5);
                        continue;
                    case '6':
                        m17196h((char) 6);
                        continue;
                    case '7':
                        m17196h((char) 7);
                        continue;
                    default:
                        switch (f2) {
                            case 't':
                                m17196h('\t');
                                continue;
                            case 'u':
                                m17196h((char) Integer.parseInt(new String(new char[]{mo17156f(), mo17156f(), mo17156f(), mo17156f()}), 16));
                                continue;
                            case 'v':
                                m17196h((char) 11);
                                continue;
                            default:
                                switch (f2) {
                                    case '\"':
                                        m17196h('\"');
                                        continue;
                                    case '\'':
                                        m17196h('\'');
                                        continue;
                                    case 'F':
                                    case 'f':
                                        m17196h('\f');
                                        continue;
                                    case '\\':
                                        m17196h(IOUtils.DIR_SEPARATOR_WINDOWS);
                                        continue;
                                    case 'b':
                                        m17196h('\b');
                                        continue;
                                    case 'n':
                                        m17196h('\n');
                                        continue;
                                    case 'r':
                                        m17196h('\r');
                                        continue;
                                    case 'x':
                                        m17196h((char) ((f7557q[mo17156f()] * 16) + f7557q[mo17156f()]));
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        this.f7562d = f2;
                                        throw new JSONException("unclosed single-quote string");
                                }
                        }
                }
            } else if (!this.f7568j) {
                this.f7566h++;
            } else {
                int i2 = this.f7566h;
                char[] cArr3 = this.f7565g;
                if (i2 == cArr3.length) {
                    m17196h(f);
                } else {
                    this.f7566h = i2 + 1;
                    cArr3[i2] = f;
                }
            }
        }
    }

    /* renamed from: h */
    protected final void m17196h(char c) {
        int i = this.f7566h;
        char[] cArr = this.f7565g;
        if (i == cArr.length) {
            char[] cArr2 = new char[cArr.length * 2];
            System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
            this.f7565g = cArr2;
        }
        char[] cArr3 = this.f7565g;
        int i2 = this.f7566h;
        this.f7566h = i2 + 1;
        cArr3[i2] = c;
    }

    /* renamed from: I */
    public final void m17224I() {
        char f;
        if (this.f7562d == 'x') {
            mo17156f();
            if (this.f7562d == '\'') {
                this.f7567i = this.f7563e;
                mo17156f();
                while (true) {
                    f = mo17156f();
                    if ((f < '0' || f > '9') && (f < 'A' || f > 'F')) {
                        break;
                    }
                    this.f7566h++;
                }
                if (f == '\'') {
                    this.f7566h++;
                    mo17156f();
                    this.f7559a = 26;
                    return;
                }
                throw new JSONException("illegal state. " + f);
            }
            throw new JSONException("illegal state. " + this.f7562d);
        }
        throw new JSONException("illegal state. " + this.f7562d);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ce  */
    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo17197h() {
        /*
            Method dump skipped, instructions count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p168a.p169a.p172c.JSONLexerBase.mo17197h():void");
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: q */
    public final long mo17185q() throws NumberFormatException {
        long j;
        long j2;
        boolean z = false;
        if (this.f7567i == -1) {
            this.f7567i = 0;
        }
        int i = this.f7567i;
        int i2 = this.f7566h + i;
        if (mo17158d(i) == '-') {
            j = Long.MIN_VALUE;
            i++;
            z = true;
        } else {
            j = -9223372036854775807L;
        }
        if (i < i2) {
            i++;
            j2 = -(mo17158d(i) - '0');
        } else {
            j2 = 0;
        }
        while (i < i2) {
            int i3 = i + 1;
            char d = mo17158d(i);
            if (d == 'L' || d == 'S' || d == 'B') {
                i = i3;
                break;
            }
            int i4 = d - '0';
            if (j2 >= -922337203685477580L) {
                long j3 = j2 * 10;
                long j4 = i4;
                if (j3 >= j + j4) {
                    j2 = j3 - j4;
                    i = i3;
                } else {
                    throw new NumberFormatException(mo17150s());
                }
            } else {
                throw new NumberFormatException(mo17150s());
            }
        }
        if (!z) {
            return -j2;
        }
        if (i > this.f7567i + 1) {
            return j2;
        }
        throw new NumberFormatException(mo17150s());
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: a */
    public final Number mo17215a(boolean z) {
        char d = mo17158d((this.f7567i + this.f7566h) - 1);
        try {
            if (d == 'F') {
                return Float.valueOf(Float.parseFloat(mo17150s()));
            }
            if (d == 'D') {
                return Double.valueOf(Double.parseDouble(mo17150s()));
            }
            if (z) {
                return mo17153k();
            }
            return Double.valueOf(m17231A());
        } catch (NumberFormatException e) {
            throw new JSONException(e.getMessage() + ", " + mo17148x());
        }
    }
}
