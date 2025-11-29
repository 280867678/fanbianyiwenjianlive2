package com.p168a.p169a.p172c;

import com.p168a.p169a.JSON;
import com.p168a.p169a.JSONException;
import com.p168a.p169a.p177f.ASMUtils;
import com.p168a.p169a.p177f.IOUtils;
import com.p416ut.device.AidConstants;
import java.math.BigDecimal;
import java.util.Calendar;
import java.util.TimeZone;

/* renamed from: com.a.a.c.f */
/* loaded from: classes.dex */
public final class JSONScanner extends JSONLexerBase {

    /* renamed from: r */
    private final String f7578r;

    /* renamed from: s */
    private final int f7579s;

    /* renamed from: a */
    static boolean m17171a(char c, char c2, char c3, char c4, char c5, char c6, int i, int i2) {
        if ((c != '1' && c != '2') || c2 < '0' || c2 > '9' || c3 < '0' || c3 > '9' || c4 < '0' || c4 > '9') {
            return false;
        }
        if (c5 == '0') {
            if (c6 < '1' || c6 > '9') {
                return false;
            }
        } else if (c5 != '1') {
            return false;
        } else {
            if (!(c6 == '0' || c6 == '1' || c6 == '2')) {
                return false;
            }
        }
        if (i == 48) {
            return i2 >= 49 && i2 <= 57;
        }
        if (i == 49 || i == 50) {
            return i2 >= 48 && i2 <= 57;
        }
        if (i == 51) {
            return i2 == 48 || i2 == 49;
        }
        return false;
    }

    /* renamed from: b */
    private boolean m17163b(char c, char c2, char c3, char c4, char c5, char c6) {
        if (c == '0') {
            if (c2 < '0' || c2 > '9') {
                return false;
            }
        } else if (c == '1') {
            if (c2 < '0' || c2 > '9') {
                return false;
            }
        } else if (c != '2' || c2 < '0' || c2 > '4') {
            return false;
        }
        if (c3 < '0' || c3 > '5') {
            if (!(c3 == '6' && c4 == '0')) {
                return false;
            }
        } else if (c4 < '0' || c4 > '9') {
            return false;
        }
        return (c5 < '0' || c5 > '5') ? c5 == '6' && c6 == '0' : c6 >= '0' && c6 <= '9';
    }

    public JSONScanner(String str) {
        this(str, JSON.f7385f);
    }

    public JSONScanner(String str, int i) {
        super(i);
        this.f7578r = str;
        this.f7579s = this.f7578r.length();
        this.f7563e = -1;
        mo17156f();
        if (this.f7562d == 65279) {
            mo17156f();
        }
    }

    @Override // com.p168a.p169a.p172c.JSONLexerBase
    /* renamed from: d */
    public final char mo17158d(int i) {
        if (i >= this.f7579s) {
            return (char) 26;
        }
        return this.f7578r.charAt(i);
    }

    @Override // com.p168a.p169a.p172c.JSONLexerBase, com.p168a.p169a.p172c.JSONLexer
    /* renamed from: f */
    public final char mo17156f() {
        int i = this.f7563e + 1;
        this.f7563e = i;
        char charAt = i >= this.f7579s ? (char) 26 : this.f7578r.charAt(i);
        this.f7562d = charAt;
        return charAt;
    }

    @Override // com.p168a.p169a.p172c.JSONLexerBase
    /* renamed from: a */
    protected final void mo17167a(int i, int i2, char[] cArr) {
        this.f7578r.getChars(i, i2 + i, cArr, 0);
    }

    /* renamed from: a */
    static boolean m17165a(String str, int i, char[] cArr) {
        int length = cArr.length;
        if (length + i > str.length()) {
            return false;
        }
        for (int i2 = 0; i2 < length; i2++) {
            if (cArr[i2] != str.charAt(i + i2)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.p168a.p169a.p172c.JSONLexerBase
    /* renamed from: l */
    public final boolean mo17151l(char[] cArr) {
        return m17165a(this.f7578r, this.f7563e, cArr);
    }

    @Override // com.p168a.p169a.p172c.JSONLexerBase
    /* renamed from: a */
    public final int mo17170a(char c, int i) {
        return this.f7578r.indexOf(c, i);
    }

    @Override // com.p168a.p169a.p172c.JSONLexerBase
    /* renamed from: a */
    public final String mo17168a(int i, int i2, int i3, SymbolTable jVar) {
        return jVar.m17128a(this.f7578r, i, i2, i3);
    }

    @Override // com.p168a.p169a.p172c.JSONLexer
    /* renamed from: t */
    public byte[] mo17149t() {
        if (this.f7559a != 26) {
            return IOUtils.m16926a(this.f7578r, this.f7567i + 1, this.f7566h);
        }
        int i = this.f7567i + 1;
        int i2 = this.f7566h;
        if (i2 % 2 == 0) {
            byte[] bArr = new byte[i2 / 2];
            for (int i3 = 0; i3 < bArr.length; i3++) {
                int i4 = (i3 * 2) + i;
                char charAt = this.f7578r.charAt(i4);
                char charAt2 = this.f7578r.charAt(i4 + 1);
                char c = '0';
                int i5 = charAt - (charAt <= '9' ? '0' : '7');
                if (charAt2 > '9') {
                    c = '7';
                }
                bArr[i3] = (byte) ((i5 << 4) | (charAt2 - c));
            }
            return bArr;
        }
        throw new JSONException("illegal state. " + i2);
    }

    @Override // com.p168a.p169a.p172c.JSONLexerBase, com.p168a.p169a.p172c.JSONLexer
    /* renamed from: l */
    public final String mo17152l() {
        if (!this.f7568j) {
            return mo17169a(this.f7567i + 1, this.f7566h);
        }
        return new String(this.f7565g, 0, this.f7566h);
    }

    @Override // com.p168a.p169a.p172c.JSONLexerBase
    /* renamed from: a */
    public final String mo17169a(int i, int i2) {
        if (!ASMUtils.f7796b) {
            return this.f7578r.substring(i, i2 + i);
        }
        if (i2 < this.f7565g.length) {
            this.f7578r.getChars(i, i + i2, this.f7565g, 0);
            return new String(this.f7565g, 0, i2);
        }
        char[] cArr = new char[i2];
        this.f7578r.getChars(i, i2 + i, cArr, 0);
        return new String(cArr);
    }

    @Override // com.p168a.p169a.p172c.JSONLexerBase
    /* renamed from: b */
    public final char[] mo17162b(int i, int i2) {
        if (!ASMUtils.f7796b || i2 >= this.f7565g.length) {
            char[] cArr = new char[i2];
            this.f7578r.getChars(i, i2 + i, cArr, 0);
            return cArr;
        }
        this.f7578r.getChars(i, i2 + i, this.f7565g, 0);
        return this.f7565g;
    }

    @Override // com.p168a.p169a.p172c.JSONLexerBase, com.p168a.p169a.p172c.JSONLexer
    /* renamed from: s */
    public final String mo17150s() {
        char d = mo17158d((this.f7567i + this.f7566h) - 1);
        int i = this.f7566h;
        if (d == 'L' || d == 'S' || d == 'B' || d == 'F' || d == 'D') {
            i--;
        }
        return mo17169a(this.f7567i, i);
    }

    @Override // com.p168a.p169a.p172c.JSONLexerBase, com.p168a.p169a.p172c.JSONLexer
    /* renamed from: k */
    public final BigDecimal mo17153k() {
        char d = mo17158d((this.f7567i + this.f7566h) - 1);
        int i = this.f7566h;
        if (d == 'L' || d == 'S' || d == 'B' || d == 'F' || d == 'D') {
            i--;
        }
        int i2 = this.f7567i;
        if (i < this.f7565g.length) {
            this.f7578r.getChars(i2, i2 + i, this.f7565g, 0);
            return new BigDecimal(this.f7565g, 0, i);
        }
        char[] cArr = new char[i];
        this.f7578r.getChars(i2, i + i2, cArr, 0);
        return new BigDecimal(cArr);
    }

    /* renamed from: J */
    public boolean m17176J() {
        return m17161b(true);
    }

    /* renamed from: b */
    public boolean m17161b(boolean z) {
        int i;
        int i2;
        int i3;
        char c;
        char c2;
        char c3;
        char d;
        int i4;
        int i5;
        int i6;
        char d2;
        char d3;
        char d4;
        int i7 = this.f7579s - this.f7563e;
        if (!z && i7 > 13) {
            char d5 = mo17158d(this.f7563e);
            char d6 = mo17158d(this.f7563e + 1);
            char d7 = mo17158d(this.f7563e + 2);
            char d8 = mo17158d(this.f7563e + 3);
            char d9 = mo17158d(this.f7563e + 4);
            char d10 = mo17158d(this.f7563e + 5);
            char d11 = mo17158d((this.f7563e + i7) - 1);
            char d12 = mo17158d((this.f7563e + i7) - 2);
            if (d5 == '/' && d6 == 'D' && d7 == 'a' && d8 == 't' && d9 == 'e' && d10 == '(' && d11 == '/' && d12 == ')') {
                int i8 = -1;
                for (int i9 = 6; i9 < i7; i9++) {
                    char d13 = mo17158d(this.f7563e + i9);
                    if (d13 != '+') {
                        if (d13 < '0' || d13 > '9') {
                            break;
                        }
                    } else {
                        i8 = i9;
                    }
                }
                if (i8 == -1) {
                    return false;
                }
                int i10 = this.f7563e + 6;
                long parseLong = Long.parseLong(mo17169a(i10, i8 - i10));
                this.f7569k = Calendar.getInstance(this.f7570l, this.f7571m);
                this.f7569k.setTimeInMillis(parseLong);
                this.f7559a = 5;
                return true;
            }
        }
        if (i7 == 8 || i7 == 14 || (i7 == 17 && mo17158d(this.f7563e + 6) != '-')) {
            int i11 = 0;
            if (z) {
                return false;
            }
            char d14 = mo17158d(this.f7563e);
            char d15 = mo17158d(this.f7563e + 1);
            char d16 = mo17158d(this.f7563e + 2);
            char d17 = mo17158d(this.f7563e + 3);
            char d18 = mo17158d(this.f7563e + 4);
            char d19 = mo17158d(this.f7563e + 5);
            char d20 = mo17158d(this.f7563e + 6);
            char d21 = mo17158d(this.f7563e + 7);
            if (!m17171a(d14, d15, d16, d17, d18, d19, (int) d20, (int) d21)) {
                return false;
            }
            m17172a(d14, d15, d16, d17, d18, d19, d20, d21);
            if (i7 != 8) {
                char d22 = mo17158d(this.f7563e + 8);
                char d23 = mo17158d(this.f7563e + 9);
                char d24 = mo17158d(this.f7563e + 10);
                char d25 = mo17158d(this.f7563e + 11);
                char d26 = mo17158d(this.f7563e + 12);
                char d27 = mo17158d(this.f7563e + 13);
                if (!m17163b(d22, d23, d24, d25, d26, d27)) {
                    return false;
                }
                if (i7 == 17) {
                    char d28 = mo17158d(this.f7563e + 14);
                    char d29 = mo17158d(this.f7563e + 15);
                    char d30 = mo17158d(this.f7563e + 16);
                    if (d28 < '0' || d28 > '9' || d29 < '0' || d29 > '9' || d30 < '0' || d30 > '9') {
                        return false;
                    }
                    i11 = ((d28 - '0') * 100) + ((d29 - '0') * 10) + (d30 - '0');
                }
                i11 = ((d22 - '0') * 10) + (d23 - '0');
                i2 = ((d24 - '0') * 10) + (d25 - '0');
                i = ((d26 - '0') * 10) + (d27 - '0');
            } else {
                i2 = 0;
                i = 0;
                i11 = 0;
            }
            this.f7569k.set(11, i11);
            this.f7569k.set(12, i2);
            this.f7569k.set(13, i);
            this.f7569k.set(14, i11);
            this.f7559a = 5;
            return true;
        } else if (i7 < 9) {
            return false;
        } else {
            char d31 = mo17158d(this.f7563e);
            char d32 = mo17158d(this.f7563e + 1);
            char d33 = mo17158d(this.f7563e + 2);
            char d34 = mo17158d(this.f7563e + 3);
            char d35 = mo17158d(this.f7563e + 4);
            char d36 = mo17158d(this.f7563e + 5);
            char d37 = mo17158d(this.f7563e + 6);
            char d38 = mo17158d(this.f7563e + 7);
            char d39 = mo17158d(this.f7563e + 8);
            char d40 = mo17158d(this.f7563e + 9);
            if ((d35 == '-' && d38 == '-') || (d35 == '/' && d38 == '/')) {
                d38 = d32;
                c = d40;
                c3 = d37;
                c2 = d39;
                i3 = 10;
                d37 = d31;
                d39 = d33;
                d40 = d34;
            } else if (d35 == '-' && d37 == '-') {
                if (d39 == ' ') {
                    d37 = d31;
                    d39 = d33;
                    d40 = d34;
                    c3 = d36;
                    c = d38;
                    d36 = '0';
                    c2 = '0';
                    i3 = 8;
                    d38 = d32;
                } else {
                    d37 = d31;
                    d40 = d34;
                    c3 = d36;
                    c2 = d38;
                    c = d39;
                    d36 = '0';
                    i3 = 9;
                    d38 = d32;
                    d39 = d33;
                }
            } else if ((d33 == '.' && d36 == '.') || (d33 == '-' && d36 == '-')) {
                c2 = d31;
                c = d32;
                d36 = d34;
                c3 = d35;
                i3 = 10;
            } else if (d35 != 24180 && d35 != 45380) {
                return false;
            } else {
                if (d38 == 26376 || d38 == 50900) {
                    if (d40 == 26085 || d40 == 51068) {
                        d38 = d32;
                        d40 = d34;
                        c3 = d37;
                        c = d39;
                        c2 = '0';
                        i3 = 10;
                        d37 = d31;
                        d39 = d33;
                    } else if (mo17158d(this.f7563e + 10) != 26085 && mo17158d(this.f7563e + 10) != 51068) {
                        return false;
                    } else {
                        d38 = d32;
                        c = d40;
                        c3 = d37;
                        c2 = d39;
                        i3 = 11;
                        d37 = d31;
                        d39 = d33;
                        d40 = d34;
                    }
                } else if (d37 != 26376 && d37 != 50900) {
                    return false;
                } else {
                    if (d39 == 26085 || d39 == 51068) {
                        d37 = d31;
                        d39 = d33;
                        d40 = d34;
                        c3 = d36;
                        c = d38;
                        d36 = '0';
                        c2 = '0';
                        i3 = 10;
                        d38 = d32;
                    } else if (d40 != 26085 && d40 != 51068) {
                        return false;
                    } else {
                        d37 = d31;
                        d40 = d34;
                        c3 = d36;
                        c2 = d38;
                        c = d39;
                        d36 = '0';
                        i3 = 10;
                        d38 = d32;
                        d39 = d33;
                    }
                }
            }
            if (!m17171a(d37, d38, d39, d40, d36, c3, (int) c2, (int) c)) {
                return false;
            }
            m17172a(d37, d38, d39, d40, d36, c3, c2, c);
            char d41 = mo17158d(this.f7563e + i3);
            if (d41 == 'T' || (d41 == ' ' && !z)) {
                int i12 = i3 + 9;
                if (!(i7 >= i12 && mo17158d(this.f7563e + i3 + 3) == ':' && mo17158d(this.f7563e + i3 + 6) == ':')) {
                    return false;
                }
                char d42 = mo17158d(this.f7563e + i3 + 1);
                char d43 = mo17158d(this.f7563e + i3 + 2);
                char d44 = mo17158d(this.f7563e + i3 + 4);
                char d45 = mo17158d(this.f7563e + i3 + 5);
                char d46 = mo17158d(this.f7563e + i3 + 7);
                char d47 = mo17158d(this.f7563e + i3 + 8);
                if (!m17163b(d42, d43, d44, d45, d46, d47)) {
                    return false;
                }
                m17173a(d42, d43, d44, d45, d46, d47);
                char d48 = mo17158d(this.f7563e + i3 + 9);
                if (d48 == '.') {
                    int i13 = i3 + 11;
                    if (i7 < i13 || (d = mo17158d(this.f7563e + i3 + 10)) < '0' || d > '9') {
                        return false;
                    }
                    int i14 = d - '0';
                    if (i7 <= i13 || (d4 = mo17158d(this.f7563e + i3 + 11)) < '0' || d4 > '9') {
                        i5 = 1;
                        i4 = 2;
                    } else {
                        i14 = (i14 * 10) + (d4 - '0');
                        i5 = 2;
                        i4 = 2;
                    }
                    if (i5 == i4 && (d3 = mo17158d(this.f7563e + i3 + 12)) >= '0' && d3 <= '9') {
                        i14 = (i14 * 10) + (d3 - '0');
                        i5 = 3;
                    }
                    this.f7569k.set(14, i14);
                    char d49 = mo17158d(this.f7563e + i3 + 10 + i5);
                    if (d49 == '+' || d49 == '-') {
                        char d50 = mo17158d(this.f7563e + i3 + 10 + i5 + 1);
                        if (d50 < '0' || d50 > '1' || (d2 = mo17158d(this.f7563e + i3 + 10 + i5 + 2)) < '0' || d2 > '9') {
                            return false;
                        }
                        char d51 = mo17158d(this.f7563e + i3 + 10 + i5 + 3);
                        if (d51 == ':') {
                            if (!(mo17158d(this.f7563e + i3 + 10 + i5 + 4) == '0' && mo17158d(this.f7563e + i3 + 10 + i5 + 5) == '0')) {
                                return false;
                            }
                            i6 = 6;
                        } else if (d51 != '0') {
                            i6 = 3;
                        } else if (mo17158d(this.f7563e + i3 + 10 + i5 + 4) != '0') {
                            return false;
                        } else {
                            i6 = 5;
                        }
                        m17174a(d49, d50, d2);
                    } else if (d49 == 'Z') {
                        if (this.f7569k.getTimeZone().getRawOffset() != 0) {
                            String[] availableIDs = TimeZone.getAvailableIDs(0);
                            if (availableIDs.length > 0) {
                                this.f7569k.setTimeZone(TimeZone.getTimeZone(availableIDs[0]));
                            }
                        }
                        i6 = 1;
                    } else {
                        i6 = 0;
                    }
                    int i15 = i3 + 10 + i5 + i6;
                    char d52 = mo17158d(this.f7563e + i15);
                    if (!(d52 == 26 || d52 == '\"')) {
                        return false;
                    }
                    int i16 = this.f7563e + i15;
                    this.f7563e = i16;
                    this.f7562d = mo17158d(i16);
                    this.f7559a = 5;
                    return true;
                }
                this.f7569k.set(14, 0);
                int i17 = this.f7563e + i12;
                this.f7563e = i17;
                this.f7562d = mo17158d(i17);
                this.f7559a = 5;
                if (d48 == 'Z' && this.f7569k.getTimeZone().getRawOffset() != 0) {
                    String[] availableIDs2 = TimeZone.getAvailableIDs(0);
                    if (availableIDs2.length > 0) {
                        this.f7569k.setTimeZone(TimeZone.getTimeZone(availableIDs2[0]));
                    }
                }
                return true;
            } else if (d41 == '\"' || d41 == 26 || d41 == 26085 || d41 == 51068) {
                this.f7569k.set(11, 0);
                this.f7569k.set(12, 0);
                this.f7569k.set(13, 0);
                this.f7569k.set(14, 0);
                int i18 = this.f7563e + i3;
                this.f7563e = i18;
                this.f7562d = mo17158d(i18);
                this.f7559a = 5;
                return true;
            } else if ((d41 != '+' && d41 != '-') || this.f7579s != i3 + 6 || mo17158d(this.f7563e + i3 + 3) != ':' || mo17158d(this.f7563e + i3 + 4) != '0' || mo17158d(this.f7563e + i3 + 5) != '0') {
                return false;
            } else {
                m17173a('0', '0', '0', '0', '0', '0');
                this.f7569k.set(14, 0);
                m17174a(d41, mo17158d(this.f7563e + i3 + 1), mo17158d(this.f7563e + i3 + 2));
                return true;
            }
        }
    }

    /* renamed from: a */
    protected void m17173a(char c, char c2, char c3, char c4, char c5, char c6) {
        this.f7569k.set(11, ((c - '0') * 10) + (c2 - '0'));
        this.f7569k.set(12, ((c3 - '0') * 10) + (c4 - '0'));
        this.f7569k.set(13, ((c5 - '0') * 10) + (c6 - '0'));
    }

    /* renamed from: a */
    protected void m17174a(char c, char c2, char c3) {
        int i = (((c2 - '0') * 10) + (c3 - '0')) * 3600 * AidConstants.EVENT_REQUEST_STARTED;
        if (c == '-') {
            i = -i;
        }
        if (this.f7569k.getTimeZone().getRawOffset() != i) {
            String[] availableIDs = TimeZone.getAvailableIDs(i);
            if (availableIDs.length > 0) {
                this.f7569k.setTimeZone(TimeZone.getTimeZone(availableIDs[0]));
            }
        }
    }

    /* renamed from: a */
    private void m17172a(char c, char c2, char c3, char c4, char c5, char c6, char c7, char c8) {
        this.f7569k = Calendar.getInstance(this.f7570l, this.f7571m);
        this.f7569k.set(1, ((c - '0') * AidConstants.EVENT_REQUEST_STARTED) + ((c2 - '0') * 100) + ((c3 - '0') * 10) + (c4 - '0'));
        this.f7569k.set(2, (((c5 - '0') * 10) + (c6 - '0')) - 1);
        this.f7569k.set(5, ((c7 - '0') * 10) + (c8 - '0'));
    }

    @Override // com.p168a.p169a.p172c.JSONLexerBase
    /* renamed from: B */
    public boolean mo17177B() {
        if (this.f7563e != this.f7579s) {
            return this.f7562d == 26 && this.f7563e + 1 == this.f7579s;
        }
        return true;
    }

    @Override // com.p168a.p169a.p172c.JSONLexerBase
    /* renamed from: d */
    public int mo17157d(char[] cArr) {
        char c;
        boolean z;
        int i;
        int i2;
        char d;
        this.f7572n = 0;
        int i3 = this.f7563e;
        char c2 = this.f7562d;
        if (!m17165a(this.f7578r, this.f7563e, cArr)) {
            this.f7572n = -2;
            return 0;
        }
        int length = this.f7563e + cArr.length;
        int i4 = length + 1;
        char d2 = mo17158d(length);
        if (d2 == '-') {
            i = i4 + 1;
            c = mo17158d(i4);
            z = true;
        } else {
            z = false;
            i = i4;
            c = d2;
        }
        if (c < '0' || c > '9') {
            this.f7572n = -1;
            return 0;
        }
        int i5 = c - '0';
        while (true) {
            i2 = i + 1;
            d = mo17158d(i);
            if (d < '0' || d > '9') {
                break;
            }
            i5 = (i5 * 10) + (d - '0');
            i = i2;
        }
        if (d == '.') {
            this.f7572n = -1;
            return 0;
        } else if (i5 < 0) {
            this.f7572n = -1;
            return 0;
        } else {
            while (d != ',' && d != '}') {
                if (m17193i(d)) {
                    i2++;
                    d = mo17158d(i2);
                } else {
                    this.f7572n = -1;
                    return 0;
                }
            }
            int i6 = i2 - 1;
            this.f7563e = i6;
            if (d == ',') {
                int i7 = this.f7563e + 1;
                this.f7563e = i7;
                this.f7562d = mo17158d(i7);
                this.f7572n = 3;
                this.f7559a = 16;
                return z ? -i5 : i5;
            }
            if (d == '}') {
                this.f7563e = i6;
                int i8 = this.f7563e + 1;
                this.f7563e = i8;
                char d3 = mo17158d(i8);
                while (true) {
                    if (d3 == ',') {
                        this.f7559a = 16;
                        int i9 = this.f7563e + 1;
                        this.f7563e = i9;
                        this.f7562d = mo17158d(i9);
                        break;
                    } else if (d3 == ']') {
                        this.f7559a = 15;
                        int i10 = this.f7563e + 1;
                        this.f7563e = i10;
                        this.f7562d = mo17158d(i10);
                        break;
                    } else if (d3 == '}') {
                        this.f7559a = 13;
                        int i11 = this.f7563e + 1;
                        this.f7563e = i11;
                        this.f7562d = mo17158d(i11);
                        break;
                    } else if (d3 == 26) {
                        this.f7559a = 20;
                        break;
                    } else if (m17193i(d3)) {
                        int i12 = this.f7563e + 1;
                        this.f7563e = i12;
                        d3 = mo17158d(i12);
                    } else {
                        this.f7563e = i3;
                        this.f7562d = c2;
                        this.f7572n = -1;
                        return 0;
                    }
                }
                this.f7572n = 4;
            }
            return z ? -i5 : i5;
        }
    }

    @Override // com.p168a.p169a.p172c.JSONLexerBase
    /* renamed from: b */
    public String mo17160b(char[] cArr) {
        this.f7572n = 0;
        int i = this.f7563e;
        char c = this.f7562d;
        if (!m17165a(this.f7578r, this.f7563e, cArr)) {
            this.f7572n = -2;
            return m17179z();
        }
        int length = this.f7563e + cArr.length;
        int i2 = length + 1;
        if (mo17158d(length) != '\"') {
            this.f7572n = -1;
            return m17179z();
        }
        int a = mo17170a('\"', i2);
        if (a != -1) {
            String a2 = mo17169a(i2, a - i2);
            if (a2.indexOf(92) != -1) {
                while (true) {
                    int i3 = 0;
                    for (int i4 = a - 1; i4 >= 0 && mo17158d(i4) == '\\'; i4--) {
                        i3++;
                    }
                    if (i3 % 2 == 0) {
                        break;
                    }
                    a = mo17170a('\"', a + 1);
                }
                int length2 = a - ((this.f7563e + cArr.length) + 1);
                a2 = m17213a(mo17162b(this.f7563e + cArr.length + 1, length2), length2);
            }
            char d = mo17158d(a + 1);
            while (d != ',' && d != '}') {
                if (m17193i(d)) {
                    a++;
                    d = mo17158d(a + 1);
                } else {
                    this.f7572n = -1;
                    return m17179z();
                }
            }
            this.f7563e = a + 1;
            this.f7562d = d;
            if (d == ',') {
                int i5 = this.f7563e + 1;
                this.f7563e = i5;
                this.f7562d = mo17158d(i5);
                this.f7572n = 3;
                return a2;
            }
            int i6 = this.f7563e + 1;
            this.f7563e = i6;
            char d2 = mo17158d(i6);
            if (d2 == ',') {
                this.f7559a = 16;
                int i7 = this.f7563e + 1;
                this.f7563e = i7;
                this.f7562d = mo17158d(i7);
            } else if (d2 == ']') {
                this.f7559a = 15;
                int i8 = this.f7563e + 1;
                this.f7563e = i8;
                this.f7562d = mo17158d(i8);
            } else if (d2 == '}') {
                this.f7559a = 13;
                int i9 = this.f7563e + 1;
                this.f7563e = i9;
                this.f7562d = mo17158d(i9);
            } else if (d2 == 26) {
                this.f7559a = 20;
            } else {
                this.f7563e = i;
                this.f7562d = c;
                this.f7572n = -1;
                return m17179z();
            }
            this.f7572n = 4;
            return a2;
        }
        throw new JSONException("unclosed str");
    }

    @Override // com.p168a.p169a.p172c.JSONLexerBase
    /* renamed from: c */
    public long mo17159c(char[] cArr) {
        this.f7572n = 0;
        if (!m17165a(this.f7578r, this.f7563e, cArr)) {
            this.f7572n = -2;
            return 0L;
        }
        int length = this.f7563e + cArr.length;
        int i = length + 1;
        if (mo17158d(length) != '\"') {
            this.f7572n = -1;
            return 0L;
        }
        long j = -2128831035;
        while (true) {
            int i2 = i + 1;
            char d = mo17158d(i);
            if (d == '\"') {
                this.f7563e = i2;
                char d2 = mo17158d(this.f7563e);
                this.f7562d = d2;
                while (d2 != ',') {
                    if (d2 == '}') {
                        mo17156f();
                        mo17208c();
                        char e = mo17203e();
                        if (e == ',') {
                            this.f7559a = 16;
                            int i3 = this.f7563e + 1;
                            this.f7563e = i3;
                            this.f7562d = mo17158d(i3);
                        } else if (e == ']') {
                            this.f7559a = 15;
                            int i4 = this.f7563e + 1;
                            this.f7563e = i4;
                            this.f7562d = mo17158d(i4);
                        } else if (e == '}') {
                            this.f7559a = 13;
                            int i5 = this.f7563e + 1;
                            this.f7563e = i5;
                            this.f7562d = mo17158d(i5);
                        } else if (e == 26) {
                            this.f7559a = 20;
                        } else {
                            this.f7572n = -1;
                            return 0L;
                        }
                        this.f7572n = 4;
                        return j;
                    } else if (m17193i(d2)) {
                        int i6 = this.f7563e + 1;
                        this.f7563e = i6;
                        d2 = mo17158d(i6);
                    } else {
                        this.f7572n = -1;
                        return 0L;
                    }
                }
                int i7 = this.f7563e + 1;
                this.f7563e = i7;
                this.f7562d = mo17158d(i7);
                this.f7572n = 3;
                return j;
            } else if (i2 > this.f7579s) {
                this.f7572n = -1;
                return 0L;
            } else {
                j = (j ^ d) * 16777619;
                i = i2;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d0, code lost:
        r17.f7572n = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00d3, code lost:
        if (r2 == false) goto L_?;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d6, code lost:
        return -r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:?, code lost:
        return r12;
     */
    @Override // com.p168a.p169a.p172c.JSONLexerBase
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo17154g(char[] r18) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p168a.p169a.p172c.JSONScanner.mo17154g(char[]):long");
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x00f6, code lost:
        return r1;
     */
    @Override // com.p168a.p169a.p172c.JSONLexerBase
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo17155f(char[] r9) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p168a.p169a.p172c.JSONScanner.mo17155f(char[]):boolean");
    }

    @Override // com.p168a.p169a.p172c.JSONLexerBase, com.p168a.p169a.p172c.JSONLexer
    /* renamed from: a */
    public final int mo17175a(char c) {
        int i;
        char d;
        this.f7572n = 0;
        int i2 = this.f7563e;
        int i3 = i2 + 1;
        char d2 = mo17158d(i2);
        boolean z = d2 == '-';
        if (z) {
            i3++;
            d2 = mo17158d(i3);
        }
        if (d2 < '0' || d2 > '9') {
            this.f7572n = -1;
            return 0;
        }
        int i4 = d2 - '0';
        while (true) {
            i = i3 + 1;
            d = mo17158d(i3);
            if (d < '0' || d > '9') {
                break;
            }
            i4 = (i4 * 10) + (d - '0');
            i3 = i;
        }
        if (d == '.') {
            this.f7572n = -1;
            return 0;
        } else if (i4 < 0) {
            this.f7572n = -1;
            return 0;
        } else {
            while (d != c) {
                if (m17193i(d)) {
                    i++;
                    d = mo17158d(i);
                } else {
                    this.f7572n = -1;
                    return z ? -i4 : i4;
                }
            }
            this.f7563e = i;
            this.f7562d = mo17158d(this.f7563e);
            this.f7572n = 3;
            this.f7559a = 16;
            return z ? -i4 : i4;
        }
    }

    @Override // com.p168a.p169a.p172c.JSONLexerBase, com.p168a.p169a.p172c.JSONLexer
    /* renamed from: b */
    public long mo17164b(char c) {
        int i;
        char d;
        boolean z = false;
        this.f7572n = 0;
        int i2 = this.f7563e;
        int i3 = i2 + 1;
        char d2 = mo17158d(i2);
        if (d2 == '-') {
            z = true;
        }
        if (z) {
            i3++;
            d2 = mo17158d(i3);
        }
        if (d2 < '0' || d2 > '9') {
            this.f7572n = -1;
            return 0L;
        }
        long j = d2 - '0';
        while (true) {
            i = i3 + 1;
            d = mo17158d(i3);
            if (d < '0' || d > '9') {
                break;
            }
            j = (j * 10) + (d - '0');
            i3 = i;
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
                    d = mo17158d(i);
                } else {
                    this.f7572n = -1;
                    return j;
                }
            }
            this.f7563e = i;
            this.f7562d = mo17158d(this.f7563e);
            this.f7572n = 3;
            this.f7559a = 16;
            return z ? -j : j;
        }
    }

    @Override // com.p168a.p169a.p172c.JSONLexerBase
    /* renamed from: a */
    protected final void mo17166a(int i, char[] cArr, int i2, int i3) {
        this.f7578r.getChars(i, i3 + i, cArr, i2);
    }

    @Override // com.p168a.p169a.p172c.JSONLexerBase, com.p168a.p169a.p172c.JSONLexer
    /* renamed from: x */
    public String mo17148x() {
        StringBuilder sb = new StringBuilder();
        sb.append("pos ");
        sb.append(this.f7563e);
        sb.append(", json : ");
        sb.append(this.f7578r.length() < 65536 ? this.f7578r : this.f7578r.substring(0, 65536));
        return sb.toString();
    }
}
