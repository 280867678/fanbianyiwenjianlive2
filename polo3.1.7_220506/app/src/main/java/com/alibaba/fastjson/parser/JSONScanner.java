package com.alibaba.fastjson.parser;

import android.support.p001v4.util.TimeUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.util.ASMUtils;
import com.alibaba.fastjson.util.IOUtils;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.SimpleTimeZone;
import java.util.TimeZone;

/* loaded from: classes.dex */
public final class JSONScanner extends JSONLexerBase {
    public final int len;
    public final String text;

    public JSONScanner(String str) {
        this(str, JSON.DEFAULT_PARSER_FEATURE);
    }

    public static boolean charArrayCompare(String str, int i, char[] cArr) {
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

    public static boolean checkDate(char c, char c2, char c3, char c4, char c5, char c6, int i, int i2) {
        if (c >= '0' && c <= '9' && c2 >= '0' && c2 <= '9' && c3 >= '0' && c3 <= '9' && c4 >= '0' && c4 <= '9') {
            if (c5 == '0') {
                if (c6 < '1' || c6 > '9') {
                    return false;
                }
            } else if (!(c5 == '1' && (c6 == '0' || c6 == '1' || c6 == '2'))) {
                return false;
            }
            if (i == 48) {
                return i2 >= 49 && i2 <= 57;
            }
            if (i != 49 && i != 50) {
                return i == 51 && (i2 == 48 || i2 == 49);
            }
            if (i2 >= 48 && i2 <= 57) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x001d, code lost:
        if (r6 <= '4') goto L_0x0020;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean checkTime(char c, char c2, char c3, char c4, char c5, char c6) {
        if (c == '0') {
            if (c2 < '0' || c2 > '9') {
                return false;
            }
        } else if (c != '1') {
            if (c == '2') {
                if (c2 >= '0') {
                }
            }
            return false;
        } else if (c2 < '0' || c2 > '9') {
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

    private void setCalendar(char c, char c2, char c3, char c4, char c5, char c6, char c7, char c8) {
        this.calendar = Calendar.getInstance(this.timeZone, this.locale);
        this.calendar.set(1, ((c - '0') * 1000) + ((c2 - '0') * 100) + ((c3 - '0') * 10) + (c4 - '0'));
        this.calendar.set(2, (((c5 - '0') * 10) + (c6 - '0')) - 1);
        this.calendar.set(5, ((c7 - '0') * 10) + (c8 - '0'));
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final String addSymbol(int i, int i2, int i3, SymbolTable symbolTable) {
        return symbolTable.addSymbol(this.text, i, i2, i3);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final void arrayCopy(int i, char[] cArr, int i2, int i3) {
        this.text.getChars(i, i3 + i, cArr, i2);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public byte[] bytesValue() {
        if (this.token == 26) {
            int i = this.f239np + 1;
            int i2 = this.f240sp;
            if (i2 % 2 == 0) {
                byte[] bArr = new byte[i2 / 2];
                for (int i3 = 0; i3 < bArr.length; i3++) {
                    int i4 = (i3 * 2) + i;
                    char charAt = this.text.charAt(i4);
                    char charAt2 = this.text.charAt(i4 + 1);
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
        } else if (!this.hasSpecial) {
            return IOUtils.decodeBase64(this.text, this.f239np + 1, this.f240sp);
        } else {
            return IOUtils.decodeBase64(new String(this.sbuf, 0, this.f240sp));
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final char charAt(int i) {
        return i >= this.len ? JSONLexer.EOI : this.text.charAt(i);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final void copyTo(int i, int i2, char[] cArr) {
        this.text.getChars(i, i2 + i, cArr, 0);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final BigDecimal decimalValue() {
        char charAt = charAt((this.f239np + this.f240sp) - 1);
        int i = this.f240sp;
        if (charAt == 'L' || charAt == 'S' || charAt == 'B' || charAt == 'F' || charAt == 'D') {
            i--;
        }
        if (i <= 65535) {
            int i2 = this.f239np;
            char[] cArr = this.sbuf;
            if (i < cArr.length) {
                this.text.getChars(i2, i2 + i, cArr, 0);
                return new BigDecimal(this.sbuf, 0, i, MathContext.UNLIMITED);
            }
            char[] cArr2 = new char[i];
            this.text.getChars(i2, i + i2, cArr2, 0);
            return new BigDecimal(cArr2, 0, cArr2.length, MathContext.UNLIMITED);
        }
        throw new JSONException("decimal overflow");
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final int indexOf(char c, int i) {
        return this.text.indexOf(c, i);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public String info() {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int i2 = 1;
        int i3 = 1;
        while (i < this.f237bp) {
            if (this.text.charAt(i) == '\n') {
                i2++;
                i3 = 1;
            }
            i++;
            i3++;
        }
        sb.append("pos ");
        sb.append(this.f237bp);
        sb.append(", line ");
        sb.append(i2);
        sb.append(", column ");
        sb.append(i3);
        if (this.text.length() < 65535) {
            sb.append(this.text);
        } else {
            sb.append(this.text.substring(0, 65535));
        }
        return sb.toString();
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public boolean isEOF() {
        int i = this.f237bp;
        int i2 = this.len;
        if (i != i2) {
            return this.f238ch == 26 && i + 1 >= i2;
        }
        return true;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public boolean matchField2(char[] cArr) {
        while (JSONLexerBase.isWhitespace(this.f238ch)) {
            next();
        }
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return false;
        }
        int length = this.f237bp + cArr.length;
        int i = length + 1;
        char charAt = this.text.charAt(length);
        while (JSONLexerBase.isWhitespace(charAt)) {
            i++;
            charAt = this.text.charAt(i);
        }
        if (charAt == ':') {
            this.f237bp = i;
            this.f238ch = charAt(this.f237bp);
            return true;
        }
        this.matchStat = -2;
        return false;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final char next() {
        int i = this.f237bp + 1;
        this.f237bp = i;
        char charAt = i >= this.len ? JSONLexer.EOI : this.text.charAt(i);
        this.f238ch = charAt;
        return charAt;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final String numberString() {
        char charAt = charAt((this.f239np + this.f240sp) - 1);
        int i = this.f240sp;
        if (charAt == 'L' || charAt == 'S' || charAt == 'B' || charAt == 'F' || charAt == 'D') {
            i--;
        }
        return subString(this.f239np, i);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public Date scanDate(char c) {
        char c2;
        Date date;
        boolean z;
        int i;
        long j;
        int i2;
        this.matchStat = 0;
        int i3 = this.f237bp;
        char c3 = this.f238ch;
        int i4 = i3 + 1;
        char charAt = charAt(i3);
        if (charAt == '\"') {
            int indexOf = indexOf('\"', i4);
            if (indexOf != -1) {
                this.f237bp = i4;
                if (scanISO8601DateIfMatch(false, indexOf - i4)) {
                    date = this.calendar.getTime();
                    c2 = charAt(indexOf + 1);
                    this.f237bp = i3;
                    while (c2 != ',' && c2 != ']') {
                        if (JSONLexerBase.isWhitespace(c2)) {
                            indexOf++;
                            c2 = charAt(indexOf + 1);
                        } else {
                            this.f237bp = i3;
                            this.f238ch = c3;
                            this.matchStat = -1;
                            return null;
                        }
                    }
                    this.f237bp = indexOf + 1;
                    this.f238ch = c2;
                } else {
                    this.f237bp = i3;
                    this.f238ch = c3;
                    this.matchStat = -1;
                    return null;
                }
            } else {
                throw new JSONException("unclosed str");
            }
        } else {
            char c4 = '9';
            char c5 = '0';
            if (charAt == '-' || (charAt >= '0' && charAt <= '9')) {
                if (charAt == '-') {
                    i = i4 + 1;
                    charAt = charAt(i4);
                    z = true;
                } else {
                    i = i4;
                    z = false;
                }
                if (charAt < '0' || charAt > '9') {
                    c2 = charAt;
                    j = 0;
                } else {
                    j = charAt - '0';
                    while (true) {
                        i2 = i + 1;
                        c2 = charAt(i);
                        if (c2 < c5 || c2 > c4) {
                            break;
                        }
                        j = (j * 10) + (c2 - '0');
                        i = i2;
                        c4 = '9';
                        c5 = '0';
                    }
                    if (c2 == ',' || c2 == ']') {
                        this.f237bp = i2 - 1;
                    }
                }
                if (j < 0) {
                    this.f237bp = i3;
                    this.f238ch = c3;
                    this.matchStat = -1;
                    return null;
                }
                if (z) {
                    j = -j;
                }
                date = new Date(j);
            } else {
                if (charAt == 'n') {
                    int i5 = i4 + 1;
                    if (charAt(i4) == 'u') {
                        int i6 = i5 + 1;
                        if (charAt(i5) == 'l') {
                            int i7 = i6 + 1;
                            if (charAt(i6) == 'l') {
                                c2 = charAt(i7);
                                this.f237bp = i7;
                                date = null;
                            }
                        }
                    }
                }
                this.f237bp = i3;
                this.f238ch = c3;
                this.matchStat = -1;
                return null;
            }
        }
        if (c2 == ',') {
            int i8 = this.f237bp + 1;
            this.f237bp = i8;
            this.f238ch = charAt(i8);
            this.matchStat = 3;
            return date;
        }
        int i9 = this.f237bp + 1;
        this.f237bp = i9;
        char charAt2 = charAt(i9);
        if (charAt2 == ',') {
            this.token = 16;
            int i10 = this.f237bp + 1;
            this.f237bp = i10;
            this.f238ch = charAt(i10);
        } else if (charAt2 == ']') {
            this.token = 15;
            int i11 = this.f237bp + 1;
            this.f237bp = i11;
            this.f238ch = charAt(i11);
        } else if (charAt2 == '}') {
            this.token = 13;
            int i12 = this.f237bp + 1;
            this.f237bp = i12;
            this.f238ch = charAt(i12);
        } else if (charAt2 == 26) {
            this.f238ch = JSONLexer.EOI;
            this.token = 20;
        } else {
            this.f237bp = i3;
            this.f238ch = c3;
            this.matchStat = -1;
            return null;
        }
        this.matchStat = 4;
        return date;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00c0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x00c4 -> B:50:0x00b4). Please submit an issue!!! */
    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public double scanDouble(char c) {
        int i;
        char charAt;
        long j;
        int i2;
        int i3;
        double d;
        int i4;
        this.matchStat = 0;
        int i5 = this.f237bp;
        int i6 = i5 + 1;
        char charAt2 = charAt(i5);
        boolean z = charAt2 == '\"';
        if (z) {
            i6++;
            charAt2 = charAt(i6);
        }
        boolean z2 = charAt2 == '-';
        if (z2) {
            i6++;
            charAt2 = charAt(i6);
        }
        if (charAt2 >= '0') {
            char c2 = '9';
            if (charAt2 <= '9') {
                long j2 = charAt2 - '0';
                while (true) {
                    i = i6 + 1;
                    charAt = charAt(i6);
                    if (charAt < '0' || charAt > '9') {
                        break;
                    }
                    j2 = (j2 * 10) + (charAt - '0');
                    i6 = i;
                }
                if (charAt == '.') {
                    int i7 = i + 1;
                    char charAt3 = charAt(i);
                    if (charAt3 < '0' || charAt3 > '9') {
                        this.matchStat = -1;
                        return 0.0d;
                    }
                    j2 = (j2 * 10) + (charAt3 - '0');
                    j = 10;
                    while (true) {
                        i4 = i7 + 1;
                        charAt = charAt(i7);
                        if (charAt < '0' || charAt > c2) {
                            break;
                        }
                        j2 = (j2 * 10) + (charAt - '0');
                        j *= 10;
                        i7 = i4;
                        c2 = '9';
                    }
                    i = i4;
                } else {
                    j = 1;
                }
                boolean z3 = charAt == 'e' || charAt == 'E';
                if (z3) {
                    i++;
                    charAt = charAt(i);
                    if (charAt == '+' || charAt == '-') {
                        i++;
                        charAt = charAt(i);
                        if (charAt >= '0' && charAt <= '9') {
                            i++;
                            charAt = charAt(i);
                        }
                    }
                    if (charAt >= '0') {
                        i++;
                        charAt = charAt(i);
                        if (charAt >= '0') {
                        }
                    }
                }
                if (!z) {
                    i3 = this.f237bp;
                    i2 = (i - i3) - 1;
                } else if (charAt != '\"') {
                    this.matchStat = -1;
                    return 0.0d;
                } else {
                    int i8 = i + 1;
                    char charAt4 = charAt(i);
                    i3 = this.f237bp + 1;
                    i2 = (i8 - i3) - 2;
                    i = i8;
                    charAt = charAt4;
                }
                if (z3 || i2 >= 18) {
                    d = Double.parseDouble(subString(i3, i2));
                } else {
                    double d2 = j2;
                    double d3 = j;
                    Double.isNaN(d2);
                    Double.isNaN(d3);
                    d = d2 / d3;
                    if (z2) {
                        d = -d;
                    }
                }
                if (charAt == c) {
                    this.f237bp = i;
                    this.f238ch = charAt(this.f237bp);
                    this.matchStat = 3;
                    this.token = 16;
                    return d;
                }
                this.matchStat = -1;
                return d;
            }
        }
        if (charAt2 == 'n') {
            int i9 = i6 + 1;
            if (charAt(i6) == 'u') {
                int i10 = i9 + 1;
                if (charAt(i9) == 'l') {
                    int i11 = i10 + 1;
                    if (charAt(i10) == 'l') {
                        this.matchStat = 5;
                        int i12 = i11 + 1;
                        char charAt5 = charAt(i11);
                        if (z && charAt5 == '\"') {
                            i12++;
                            charAt5 = charAt(i12);
                        }
                        while (charAt5 != ',') {
                            if (charAt5 == ']') {
                                this.f237bp = i12;
                                this.f238ch = charAt(this.f237bp);
                                this.matchStat = 5;
                                this.token = 15;
                                return 0.0d;
                            } else if (JSONLexerBase.isWhitespace(charAt5)) {
                                i12++;
                                charAt5 = charAt(i12);
                            } else {
                                this.matchStat = -1;
                                return 0.0d;
                            }
                        }
                        this.f237bp = i12;
                        this.f238ch = charAt(this.f237bp);
                        this.matchStat = 5;
                        this.token = 16;
                        return 0.0d;
                    }
                }
            }
        }
        this.matchStat = -1;
        return 0.0d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:94:0x0157, code lost:
        r10.matchStat = 4;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00fb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x010c  */
    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean scanFieldBoolean(char[] cArr) {
        char c;
        boolean z;
        int i;
        int i2;
        int i3;
        this.matchStat = 0;
        if (!charArrayCompare(this.text, this.f237bp, cArr)) {
            this.matchStat = -2;
            return false;
        }
        int i4 = this.f237bp;
        int length = cArr.length + i4;
        int i5 = length + 1;
        char charAt = charAt(length);
        boolean z2 = charAt == '\"';
        if (z2) {
            i5++;
            charAt = charAt(i5);
        }
        if (charAt == 't') {
            int i6 = i5 + 1;
            if (charAt(i5) != 'r') {
                this.matchStat = -1;
                return false;
            }
            int i7 = i6 + 1;
            if (charAt(i6) != 'u') {
                this.matchStat = -1;
                return false;
            }
            int i8 = i7 + 1;
            if (charAt(i7) != 'e') {
                this.matchStat = -1;
                return false;
            }
            if (z2) {
                i8++;
                if (charAt(i8) != '\"') {
                    this.matchStat = -1;
                    return false;
                }
            }
            this.f237bp = i8;
            c = charAt(this.f237bp);
        } else {
            if (charAt == 'f') {
                int i9 = i5 + 1;
                if (charAt(i5) != 'a') {
                    this.matchStat = -1;
                    return false;
                }
                int i10 = i9 + 1;
                if (charAt(i9) != 'l') {
                    this.matchStat = -1;
                    return false;
                }
                int i11 = i10 + 1;
                if (charAt(i10) != 's') {
                    this.matchStat = -1;
                    return false;
                }
                int i12 = i11 + 1;
                if (charAt(i11) != 'e') {
                    this.matchStat = -1;
                    return false;
                }
                if (z2) {
                    i3 = i12 + 1;
                    if (charAt(i12) != '\"') {
                        this.matchStat = -1;
                        return false;
                    }
                } else {
                    i3 = i12;
                }
                this.f237bp = i3;
                c = charAt(this.f237bp);
            } else if (charAt == '1') {
                if (z2) {
                    i2 = i5 + 1;
                    if (charAt(i5) != '\"') {
                        this.matchStat = -1;
                        return false;
                    }
                } else {
                    i2 = i5;
                }
                this.f237bp = i2;
                c = charAt(this.f237bp);
            } else if (charAt == '0') {
                if (z2) {
                    i = i5 + 1;
                    if (charAt(i5) != '\"') {
                        this.matchStat = -1;
                        return false;
                    }
                } else {
                    i = i5;
                }
                this.f237bp = i;
                c = charAt(this.f237bp);
            } else {
                this.matchStat = -1;
                return false;
            }
            z = false;
            while (true) {
                if (c != ',') {
                    int i13 = this.f237bp + 1;
                    this.f237bp = i13;
                    this.f238ch = charAt(i13);
                    this.matchStat = 3;
                    this.token = 16;
                    break;
                } else if (c == '}') {
                    int i14 = this.f237bp + 1;
                    this.f237bp = i14;
                    char charAt2 = charAt(i14);
                    while (true) {
                        if (charAt2 == ',') {
                            this.token = 16;
                            int i15 = this.f237bp + 1;
                            this.f237bp = i15;
                            this.f238ch = charAt(i15);
                            break;
                        } else if (charAt2 == ']') {
                            this.token = 15;
                            int i16 = this.f237bp + 1;
                            this.f237bp = i16;
                            this.f238ch = charAt(i16);
                            break;
                        } else if (charAt2 == '}') {
                            this.token = 13;
                            int i17 = this.f237bp + 1;
                            this.f237bp = i17;
                            this.f238ch = charAt(i17);
                            break;
                        } else if (charAt2 == 26) {
                            this.token = 20;
                            break;
                        } else if (JSONLexerBase.isWhitespace(charAt2)) {
                            int i18 = this.f237bp + 1;
                            this.f237bp = i18;
                            charAt2 = charAt(i18);
                        } else {
                            this.matchStat = -1;
                            return false;
                        }
                    }
                } else if (JSONLexerBase.isWhitespace(c)) {
                    int i19 = this.f237bp + 1;
                    this.f237bp = i19;
                    c = charAt(i19);
                } else {
                    this.f237bp = i4;
                    charAt(this.f237bp);
                    this.matchStat = -1;
                    return false;
                }
            }
            return z;
        }
        z = true;
        while (true) {
            if (c != ',') {
            }
            int i192 = this.f237bp + 1;
            this.f237bp = i192;
            c = charAt(i192);
        }
        return z;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public Date scanFieldDate(char[] cArr) {
        Date date;
        char c;
        long j;
        int i;
        boolean z = false;
        this.matchStat = 0;
        int i2 = this.f237bp;
        char c2 = this.f238ch;
        if (!charArrayCompare(this.text, i2, cArr)) {
            this.matchStat = -2;
            return null;
        }
        int length = this.f237bp + cArr.length;
        int i3 = length + 1;
        char charAt = charAt(length);
        if (charAt == '\"') {
            int indexOf = indexOf('\"', i3);
            if (indexOf != -1) {
                this.f237bp = i3;
                if (scanISO8601DateIfMatch(false, indexOf - i3)) {
                    date = this.calendar.getTime();
                    char charAt2 = charAt(indexOf + 1);
                    this.f237bp = i2;
                    while (charAt2 != ',' && charAt2 != '}') {
                        if (JSONLexerBase.isWhitespace(charAt2)) {
                            indexOf++;
                            charAt2 = charAt(indexOf + 1);
                        } else {
                            this.matchStat = -1;
                            return null;
                        }
                    }
                    this.f237bp = indexOf + 1;
                    this.f238ch = charAt2;
                    c = charAt2;
                } else {
                    this.f237bp = i2;
                    this.matchStat = -1;
                    return null;
                }
            } else {
                throw new JSONException("unclosed str");
            }
        } else {
            char c3 = '9';
            char c4 = '0';
            if (charAt == '-' || (charAt >= '0' && charAt <= '9')) {
                if (charAt == '-') {
                    i3++;
                    charAt = charAt(i3);
                    z = true;
                }
                if (charAt < '0' || charAt > '9') {
                    c = charAt;
                    j = 0;
                } else {
                    j = charAt - '0';
                    while (true) {
                        i = i3 + 1;
                        c = charAt(i3);
                        if (c < c4 || c > c3) {
                            break;
                        }
                        j = (j * 10) + (c - '0');
                        i3 = i;
                        c3 = '9';
                        c4 = '0';
                    }
                    if (c == ',' || c == '}') {
                        this.f237bp = i - 1;
                    }
                }
                if (j < 0) {
                    this.matchStat = -1;
                    return null;
                }
                if (z) {
                    j = -j;
                }
                date = new Date(j);
            } else {
                this.matchStat = -1;
                return null;
            }
        }
        if (c == ',') {
            int i4 = this.f237bp + 1;
            this.f237bp = i4;
            this.f238ch = charAt(i4);
            this.matchStat = 3;
            this.token = 16;
            return date;
        }
        int i5 = this.f237bp + 1;
        this.f237bp = i5;
        char charAt3 = charAt(i5);
        if (charAt3 == ',') {
            this.token = 16;
            int i6 = this.f237bp + 1;
            this.f237bp = i6;
            this.f238ch = charAt(i6);
        } else if (charAt3 == ']') {
            this.token = 15;
            int i7 = this.f237bp + 1;
            this.f237bp = i7;
            this.f238ch = charAt(i7);
        } else if (charAt3 == '}') {
            this.token = 13;
            int i8 = this.f237bp + 1;
            this.f237bp = i8;
            this.f238ch = charAt(i8);
        } else if (charAt3 == 26) {
            this.token = 20;
        } else {
            this.f237bp = i2;
            this.f238ch = c2;
            this.matchStat = -1;
            return null;
        }
        this.matchStat = 4;
        return date;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0066, code lost:
        if (r3 != '.') goto L_0x006b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0068, code lost:
        r14.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006a, code lost:
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006b, code lost:
        if (r15 >= 0) goto L_0x0070;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006d, code lost:
        r14.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x006f, code lost:
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0070, code lost:
        if (r6 == false) goto L_0x007f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0072, code lost:
        if (r3 == '\"') goto L_0x0077;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0074, code lost:
        r14.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0076, code lost:
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0077, code lost:
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007d, code lost:
        r3 = charAt(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0083, code lost:
        if (r3 == ',') goto L_0x0098;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0085, code lost:
        if (r3 != '}') goto L_0x0088;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x008c, code lost:
        if (com.alibaba.fastjson.parser.JSONLexerBase.isWhitespace(r3) == false) goto L_0x0095;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008e, code lost:
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0095, code lost:
        r14.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0097, code lost:
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0098, code lost:
        r11 = r11 - 1;
        r14.f237bp = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x009d, code lost:
        if (r3 != ',') goto L_0x00b3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x009f, code lost:
        r0 = r14.f237bp + 1;
        r14.f237bp = r0;
        r14.f238ch = charAt(r0);
        r14.matchStat = 3;
        r14.token = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00af, code lost:
        if (r7 == false) goto L_?;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b2, code lost:
        return -r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00b3, code lost:
        if (r3 != '}') goto L_0x0119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00b5, code lost:
        r14.f237bp = r11;
        r3 = r14.f237bp + 1;
        r14.f237bp = r3;
        r3 = charAt(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00c0, code lost:
        if (r3 != ',') goto L_0x00d0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00c2, code lost:
        r14.token = 16;
        r0 = r14.f237bp + 1;
        r14.f237bp = r0;
        r14.f238ch = charAt(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00d2, code lost:
        if (r3 != ']') goto L_0x00e4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00d4, code lost:
        r14.token = 15;
        r0 = r14.f237bp + 1;
        r14.f237bp = r0;
        r14.f238ch = charAt(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00e4, code lost:
        if (r3 != '}') goto L_0x00f6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00e6, code lost:
        r14.token = 13;
        r0 = r14.f237bp + 1;
        r14.f237bp = r0;
        r14.f238ch = charAt(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00f8, code lost:
        if (r3 != 26) goto L_0x0102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00fa, code lost:
        r14.token = 20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00fe, code lost:
        r14.matchStat = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0106, code lost:
        if (com.alibaba.fastjson.parser.JSONLexerBase.isWhitespace(r3) == false) goto L_0x0112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0108, code lost:
        r3 = r14.f237bp + 1;
        r14.f237bp = r3;
        r3 = charAt(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0112, code lost:
        r14.f237bp = r1;
        r14.f238ch = r2;
        r14.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0118, code lost:
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0119, code lost:
        if (r7 == false) goto L_?;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x011c, code lost:
        return -r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x007d, code lost:
        r3 = charAt(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:?, code lost:
        return r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:?, code lost:
        return r15;
     */
    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int scanFieldInt(char[] cArr) {
        char c;
        int i;
        this.matchStat = 0;
        int i2 = this.f237bp;
        char c2 = this.f238ch;
        if (!charArrayCompare(this.text, i2, cArr)) {
            this.matchStat = -2;
            return 0;
        }
        int length = this.f237bp + cArr.length;
        int i3 = length + 1;
        char charAt = charAt(length);
        boolean z = charAt == '\"';
        if (z) {
            i = i3 + 1;
            c = charAt(i3);
        } else {
            i = i3;
            c = charAt;
        }
        boolean z2 = c == '-';
        if (z2) {
            i++;
            c = charAt(i);
        }
        if (c < '0' || c > '9') {
            this.matchStat = -1;
            return 0;
        }
        int i4 = c - '0';
        while (true) {
            int i5 = i + 1;
            char charAt2 = charAt(i);
            if (charAt2 < '0' || charAt2 > '9') {
                break;
            }
            int i6 = i4 * 10;
            if (i6 < i4) {
                this.matchStat = -1;
                return 0;
            }
            i4 = i6 + (charAt2 - '0');
            i = i5;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x0114, code lost:
        r20.matchStat = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0117, code lost:
        if (r11 == false) goto L_?;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x011a, code lost:
        return -r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:?, code lost:
        return r2;
     */
    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long scanFieldLong(char[] cArr) {
        int i;
        char c;
        boolean z;
        int i2;
        char charAt;
        int i3;
        char c2;
        this.matchStat = 0;
        int i4 = this.f237bp;
        char c3 = this.f238ch;
        if (!charArrayCompare(this.text, i4, cArr)) {
            this.matchStat = -2;
            return 0L;
        }
        int length = this.f237bp + cArr.length;
        int i5 = length + 1;
        char charAt2 = charAt(length);
        boolean z2 = charAt2 == '\"';
        if (z2) {
            i = i5 + 1;
            c = charAt(i5);
        } else {
            i = i5;
            c = charAt2;
        }
        if (c == '-') {
            i++;
            z = true;
            c = charAt(i);
        } else {
            z = false;
        }
        if (c >= '0') {
            char c4 = '9';
            if (c <= '9') {
                long j = c - '0';
                while (true) {
                    i2 = i + 1;
                    charAt = charAt(i);
                    if (charAt < '0' || charAt > c4) {
                        break;
                    }
                    j = (j * 10) + (charAt - '0');
                    i = i2;
                    c4 = '9';
                }
                if (charAt == '.') {
                    this.matchStat = -1;
                    return 0L;
                }
                if (!z2) {
                    i3 = i2;
                    c2 = charAt;
                } else if (charAt != '\"') {
                    this.matchStat = -1;
                    return 0L;
                } else {
                    i3 = i2 + 1;
                    c2 = charAt(i2);
                }
                if (c2 == ',' || c2 == '}') {
                    this.f237bp = i3 - 1;
                }
                if (!(j >= 0 || (j == Long.MIN_VALUE && z))) {
                    this.f237bp = i4;
                    this.f238ch = c3;
                    this.matchStat = -1;
                    return 0L;
                }
                while (c2 != ',') {
                    if (c2 == '}') {
                        int i6 = this.f237bp + 1;
                        this.f237bp = i6;
                        char charAt3 = charAt(i6);
                        while (true) {
                            if (charAt3 == ',') {
                                this.token = 16;
                                int i7 = this.f237bp + 1;
                                this.f237bp = i7;
                                this.f238ch = charAt(i7);
                                break;
                            } else if (charAt3 == ']') {
                                this.token = 15;
                                int i8 = this.f237bp + 1;
                                this.f237bp = i8;
                                this.f238ch = charAt(i8);
                                break;
                            } else if (charAt3 == '}') {
                                this.token = 13;
                                int i9 = this.f237bp + 1;
                                this.f237bp = i9;
                                this.f238ch = charAt(i9);
                                break;
                            } else if (charAt3 == 26) {
                                this.token = 20;
                                break;
                            } else if (JSONLexerBase.isWhitespace(charAt3)) {
                                int i10 = this.f237bp + 1;
                                this.f237bp = i10;
                                charAt3 = charAt(i10);
                            } else {
                                this.f237bp = i4;
                                this.f238ch = c3;
                                this.matchStat = -1;
                                return 0L;
                            }
                        }
                    } else if (JSONLexerBase.isWhitespace(c2)) {
                        this.f237bp = i3;
                        i3++;
                        c2 = charAt(i3);
                    } else {
                        this.matchStat = -1;
                        return 0L;
                    }
                }
                int i11 = this.f237bp + 1;
                this.f237bp = i11;
                this.f238ch = charAt(i11);
                this.matchStat = 3;
                this.token = 16;
                return z ? -j : j;
            }
        }
        this.f237bp = i4;
        this.f238ch = c3;
        this.matchStat = -1;
        return 0L;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public String scanFieldString(char[] cArr) {
        int i;
        this.matchStat = 0;
        int i2 = this.f237bp;
        char c = this.f238ch;
        while (!charArrayCompare(this.text, this.f237bp, cArr)) {
            if (JSONLexerBase.isWhitespace(this.f238ch)) {
                next();
                while (JSONLexerBase.isWhitespace(this.f238ch)) {
                    next();
                }
            } else {
                this.matchStat = -2;
                return stringDefaultValue();
            }
        }
        int length = this.f237bp + cArr.length;
        int i3 = length + 1;
        char charAt = charAt(length);
        if (charAt != '\"') {
            int i4 = i3;
            int i5 = 0;
            while (JSONLexerBase.isWhitespace(charAt)) {
                i5++;
                i4++;
                charAt = charAt(i4);
            }
            if (charAt != '\"') {
                this.matchStat = -1;
                return stringDefaultValue();
            }
            i = i5;
            i3 = i4;
        } else {
            i = 0;
        }
        int indexOf = indexOf('\"', i3);
        if (indexOf != -1) {
            String subString = subString(i3, indexOf - i3);
            if (subString.indexOf(92) != -1) {
                while (true) {
                    int i6 = 0;
                    for (int i7 = indexOf - 1; i7 >= 0 && charAt(i7) == '\\'; i7--) {
                        i6++;
                    }
                    if (i6 % 2 == 0) {
                        break;
                    }
                    indexOf = indexOf('\"', indexOf + 1);
                }
                int i8 = this.f237bp;
                int length2 = indexOf - (((cArr.length + i8) + 1) + i);
                subString = JSONLexerBase.readString(sub_chars(i8 + cArr.length + 1 + i, length2), length2);
            }
            if ((this.features & Feature.TrimStringFieldValue.mask) != 0) {
                subString = subString.trim();
            }
            char charAt2 = charAt(indexOf + 1);
            while (charAt2 != ',' && charAt2 != '}') {
                if (JSONLexerBase.isWhitespace(charAt2)) {
                    indexOf++;
                    charAt2 = charAt(indexOf + 1);
                } else {
                    this.matchStat = -1;
                    return stringDefaultValue();
                }
            }
            this.f237bp = indexOf + 1;
            this.f238ch = charAt2;
            if (charAt2 == ',') {
                int i9 = this.f237bp + 1;
                this.f237bp = i9;
                this.f238ch = charAt(i9);
                this.matchStat = 3;
                return subString;
            }
            int i10 = this.f237bp + 1;
            this.f237bp = i10;
            char charAt3 = charAt(i10);
            if (charAt3 == ',') {
                this.token = 16;
                int i11 = this.f237bp + 1;
                this.f237bp = i11;
                this.f238ch = charAt(i11);
            } else if (charAt3 == ']') {
                this.token = 15;
                int i12 = this.f237bp + 1;
                this.f237bp = i12;
                this.f238ch = charAt(i12);
            } else if (charAt3 == '}') {
                this.token = 13;
                int i13 = this.f237bp + 1;
                this.f237bp = i13;
                this.f238ch = charAt(i13);
            } else if (charAt3 == 26) {
                this.token = 20;
            } else {
                this.f237bp = i2;
                this.f238ch = c;
                this.matchStat = -1;
                return stringDefaultValue();
            }
            this.matchStat = 4;
            return subString;
        }
        throw new JSONException("unclosed str");
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00db, code lost:
        if (r9 != ']') goto L_0x00ed;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e1, code lost:
        if (r3.size() != 0) goto L_0x00ed;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e3, code lost:
        r2 = r1 + 1;
        r1 = charAt(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ed, code lost:
        r17.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f0, code lost:
        return null;
     */
    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Collection<String> scanFieldStringArray(char[] cArr, Class<?> cls) {
        Collection<String> collection;
        char c;
        int i;
        int i2;
        char c2;
        int i3;
        this.matchStat = 0;
        while (true) {
            char c3 = this.f238ch;
            if (!(c3 == '\n' || c3 == ' ')) {
                break;
            }
            int i4 = this.f237bp + 1;
            this.f237bp = i4;
            this.f238ch = i4 >= this.len ? JSONLexer.EOI : this.text.charAt(i4);
        }
        if (!charArrayCompare(this.text, this.f237bp, cArr)) {
            this.matchStat = -2;
            return null;
        }
        Collection<String> newCollectionByType = newCollectionByType(cls);
        int i5 = this.f237bp;
        char c4 = this.f238ch;
        int length = cArr.length + i5;
        int i6 = length + 1;
        int i7 = -1;
        if (charAt(length) == '[') {
            int i8 = i6 + 1;
            char charAt = charAt(i6);
            while (true) {
                if (charAt == '\"') {
                    int indexOf = indexOf('\"', i8);
                    if (indexOf != i7) {
                        String subString = subString(i8, indexOf - i8);
                        if (subString.indexOf(92) != i7) {
                            while (true) {
                                int i9 = 0;
                                for (int i10 = indexOf - 1; i10 >= 0 && charAt(i10) == '\\'; i10--) {
                                    i9++;
                                }
                                if (i9 % 2 == 0) {
                                    break;
                                }
                                indexOf = indexOf('\"', indexOf + 1);
                            }
                            int i11 = indexOf - i8;
                            subString = JSONLexerBase.readString(sub_chars(i8, i11), i11);
                        }
                        int i12 = indexOf + 1;
                        i3 = i12 + 1;
                        c2 = charAt(i12);
                        newCollectionByType.add(subString);
                    } else {
                        throw new JSONException("unclosed str");
                    }
                } else if (charAt != 'n' || !this.text.startsWith("ull", i8)) {
                    break;
                } else {
                    int i13 = i8 + 3;
                    i3 = i13 + 1;
                    c2 = charAt(i13);
                    newCollectionByType.add(null);
                }
                if (c2 == ',') {
                    i8 = i3 + 1;
                    charAt = charAt(i3);
                    i7 = -1;
                } else if (c2 == ']') {
                    i = i3 + 1;
                    c = charAt(i3);
                    while (JSONLexerBase.isWhitespace(c)) {
                        i++;
                        c = charAt(i);
                    }
                } else {
                    this.matchStat = -1;
                    return null;
                }
            }
            collection = newCollectionByType;
            i2 = 3;
        } else if (this.text.startsWith("ull", i6)) {
            i2 = 3;
            int i14 = i6 + 3;
            i = i14 + 1;
            c = charAt(i14);
            collection = null;
        } else {
            this.matchStat = -1;
            return null;
        }
        this.f237bp = i;
        if (c == ',') {
            this.f238ch = charAt(this.f237bp);
            this.matchStat = i2;
            return collection;
        } else if (c == '}') {
            char charAt2 = charAt(this.f237bp);
            while (true) {
                if (charAt2 == ',') {
                    this.token = 16;
                    int i15 = this.f237bp + 1;
                    this.f237bp = i15;
                    this.f238ch = charAt(i15);
                    break;
                } else if (charAt2 == ']') {
                    this.token = 15;
                    int i16 = this.f237bp + 1;
                    this.f237bp = i16;
                    this.f238ch = charAt(i16);
                    break;
                } else if (charAt2 == '}') {
                    this.token = 13;
                    int i17 = this.f237bp + 1;
                    this.f237bp = i17;
                    this.f238ch = charAt(i17);
                    break;
                } else if (charAt2 == 26) {
                    this.token = 20;
                    this.f238ch = charAt2;
                    break;
                } else {
                    boolean z = false;
                    while (JSONLexerBase.isWhitespace(charAt2)) {
                        int i18 = i + 1;
                        charAt2 = charAt(i);
                        this.f237bp = i18;
                        i = i18;
                        z = true;
                    }
                    if (z) {
                        i = i;
                    } else {
                        this.matchStat = -1;
                        return null;
                    }
                }
            }
            this.matchStat = 4;
            return collection;
        } else {
            this.f238ch = c4;
            this.f237bp = i5;
            this.matchStat = -1;
            return null;
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public long scanFieldSymbol(char[] cArr) {
        this.matchStat = 0;
        while (!charArrayCompare(this.text, this.f237bp, cArr)) {
            if (JSONLexerBase.isWhitespace(this.f238ch)) {
                next();
                while (JSONLexerBase.isWhitespace(this.f238ch)) {
                    next();
                }
            } else {
                this.matchStat = -2;
                return 0L;
            }
        }
        int length = this.f237bp + cArr.length;
        int i = length + 1;
        char charAt = charAt(length);
        if (charAt != '\"') {
            while (JSONLexerBase.isWhitespace(charAt)) {
                i++;
                charAt = charAt(i);
            }
            if (charAt != '\"') {
                this.matchStat = -1;
                return 0L;
            }
        }
        long j = -3750763034362895579L;
        while (true) {
            int i2 = i + 1;
            char charAt2 = charAt(i);
            if (charAt2 == '\"') {
                this.f237bp = i2;
                char charAt3 = charAt(this.f237bp);
                this.f238ch = charAt3;
                while (charAt3 != ',') {
                    if (charAt3 == '}') {
                        next();
                        skipWhitespace();
                        char current = getCurrent();
                        if (current == ',') {
                            this.token = 16;
                            int i3 = this.f237bp + 1;
                            this.f237bp = i3;
                            this.f238ch = charAt(i3);
                        } else if (current == ']') {
                            this.token = 15;
                            int i4 = this.f237bp + 1;
                            this.f237bp = i4;
                            this.f238ch = charAt(i4);
                        } else if (current == '}') {
                            this.token = 13;
                            int i5 = this.f237bp + 1;
                            this.f237bp = i5;
                            this.f238ch = charAt(i5);
                        } else if (current == 26) {
                            this.token = 20;
                        } else {
                            this.matchStat = -1;
                            return 0L;
                        }
                        this.matchStat = 4;
                        return j;
                    } else if (JSONLexerBase.isWhitespace(charAt3)) {
                        int i6 = this.f237bp + 1;
                        this.f237bp = i6;
                        charAt3 = charAt(i6);
                    } else {
                        this.matchStat = -1;
                        return 0L;
                    }
                }
                int i7 = this.f237bp + 1;
                this.f237bp = i7;
                this.f238ch = charAt(i7);
                this.matchStat = 3;
                return j;
            } else if (i2 > this.len) {
                this.matchStat = -1;
                return 0L;
            } else {
                j = (j ^ charAt2) * 1099511628211L;
                i = i2;
            }
        }
    }

    public boolean scanISO8601DateIfMatch() {
        return scanISO8601DateIfMatch(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0081, code lost:
        if (r4 != '.') goto L_0x0086;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0083, code lost:
        r16.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0085, code lost:
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0086, code lost:
        if (r7 == false) goto L_0x0094;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0088, code lost:
        if (r4 == '\"') goto L_0x008d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008a, code lost:
        r16.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008c, code lost:
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008d, code lost:
        r2 = r13 + 1;
        r4 = charAt(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0094, code lost:
        r2 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0095, code lost:
        if (r3 >= 0) goto L_0x009a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0097, code lost:
        r16.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0099, code lost:
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x009c, code lost:
        if (r4 != r17) goto L_0x00b1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009e, code lost:
        r16.f237bp = r2;
        r16.f238ch = charAt(r16.f237bp);
        r16.matchStat = 3;
        r16.token = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ad, code lost:
        if (r8 == false) goto L_?;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b0, code lost:
        return -r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b5, code lost:
        if (com.alibaba.fastjson.parser.JSONLexerBase.isWhitespace(r4) == false) goto L_0x00c1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b7, code lost:
        r2 = r2 + 1;
        r4 = charAt(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00c1, code lost:
        r16.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00c3, code lost:
        if (r8 == false) goto L_?;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00c6, code lost:
        return -r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:?, code lost:
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:?, code lost:
        return r3;
     */
    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int scanInt(char c) {
        int i;
        char c2;
        this.matchStat = 0;
        int i2 = this.f237bp;
        int i3 = i2 + 1;
        char charAt = charAt(i2);
        while (JSONLexerBase.isWhitespace(charAt)) {
            i3++;
            charAt = charAt(i3);
        }
        boolean z = charAt == '\"';
        if (z) {
            i = i3 + 1;
            c2 = charAt(i3);
        } else {
            i = i3;
            c2 = charAt;
        }
        boolean z2 = c2 == '-';
        if (z2) {
            i++;
            c2 = charAt(i);
        }
        if (c2 < '0' || c2 > '9') {
            if (c2 == 'n') {
                int i4 = i + 1;
                if (charAt(i) == 'u') {
                    int i5 = i4 + 1;
                    if (charAt(i4) == 'l') {
                        int i6 = i5 + 1;
                        if (charAt(i5) == 'l') {
                            this.matchStat = 5;
                            int i7 = i6 + 1;
                            char charAt2 = charAt(i6);
                            if (z && charAt2 == '\"') {
                                i7++;
                                charAt2 = charAt(i7);
                            }
                            while (charAt2 != ',') {
                                if (charAt2 == ']') {
                                    this.f237bp = i7;
                                    this.f238ch = charAt(this.f237bp);
                                    this.matchStat = 5;
                                    this.token = 15;
                                    return 0;
                                } else if (JSONLexerBase.isWhitespace(charAt2)) {
                                    i7++;
                                    charAt2 = charAt(i7);
                                } else {
                                    this.matchStat = -1;
                                    return 0;
                                }
                            }
                            this.f237bp = i7;
                            this.f238ch = charAt(this.f237bp);
                            this.matchStat = 5;
                            this.token = 16;
                            return 0;
                        }
                    }
                }
            }
            this.matchStat = -1;
            return 0;
        }
        int i8 = c2 - '0';
        while (true) {
            int i9 = i + 1;
            char charAt3 = charAt(i);
            if (charAt3 < '0' || charAt3 > '9') {
                break;
            }
            int i10 = i8 * 10;
            if (i10 >= i8) {
                i8 = i10 + (charAt3 - '0');
                i = i9;
            } else {
                throw new JSONException("parseInt error : " + subString(i2, i9 - 1));
            }
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public long scanLong(char c) {
        int i;
        char charAt;
        boolean z = false;
        this.matchStat = 0;
        int i2 = this.f237bp;
        int i3 = i2 + 1;
        char charAt2 = charAt(i2);
        boolean z2 = charAt2 == '\"';
        if (z2) {
            i3++;
            charAt2 = charAt(i3);
        }
        boolean z3 = charAt2 == '-';
        if (z3) {
            i3++;
            charAt2 = charAt(i3);
        }
        char c2 = '0';
        if (charAt2 < '0' || charAt2 > '9') {
            if (charAt2 == 'n') {
                int i4 = i3 + 1;
                if (charAt(i3) == 'u') {
                    int i5 = i4 + 1;
                    if (charAt(i4) == 'l') {
                        int i6 = i5 + 1;
                        if (charAt(i5) == 'l') {
                            this.matchStat = 5;
                            int i7 = i6 + 1;
                            char charAt3 = charAt(i6);
                            if (z2 && charAt3 == '\"') {
                                i7++;
                                charAt3 = charAt(i7);
                            }
                            while (charAt3 != ',') {
                                if (charAt3 == ']') {
                                    this.f237bp = i7;
                                    this.f238ch = charAt(this.f237bp);
                                    this.matchStat = 5;
                                    this.token = 15;
                                    return 0L;
                                } else if (JSONLexerBase.isWhitespace(charAt3)) {
                                    i7++;
                                    charAt3 = charAt(i7);
                                } else {
                                    this.matchStat = -1;
                                    return 0L;
                                }
                            }
                            this.f237bp = i7;
                            this.f238ch = charAt(this.f237bp);
                            this.matchStat = 5;
                            this.token = 16;
                            return 0L;
                        }
                    }
                }
            }
            this.matchStat = -1;
            return 0L;
        }
        long j = charAt2 - '0';
        while (true) {
            i = i3 + 1;
            charAt = charAt(i3);
            if (charAt < c2 || charAt > '9') {
                break;
            }
            j = (j * 10) + (charAt - '0');
            i3 = i;
            c2 = '0';
        }
        if (charAt == '.') {
            this.matchStat = -1;
            return 0L;
        }
        if (z2) {
            if (charAt != '\"') {
                this.matchStat = -1;
                return 0L;
            }
            i++;
            charAt = charAt(i);
        }
        if (j >= 0 || (j == Long.MIN_VALUE && z3)) {
            z = true;
        }
        if (!z) {
            this.matchStat = -1;
            return 0L;
        }
        while (charAt != c) {
            if (JSONLexerBase.isWhitespace(charAt)) {
                i++;
                charAt = charAt(i);
            } else {
                this.matchStat = -1;
                return j;
            }
        }
        this.f237bp = i;
        this.f238ch = charAt(this.f237bp);
        this.matchStat = 3;
        this.token = 16;
        return z3 ? -j : j;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public String scanTypeName(SymbolTable symbolTable) {
        int indexOf;
        if (!this.text.startsWith("\"@type\":\"", this.f237bp) || (indexOf = this.text.indexOf(34, this.f237bp + 9)) == -1) {
            return null;
        }
        this.f237bp += 9;
        int i = 0;
        for (int i2 = this.f237bp; i2 < indexOf; i2++) {
            i = (i * 31) + this.text.charAt(i2);
        }
        int i3 = this.f237bp;
        String addSymbol = addSymbol(i3, indexOf - i3, i, symbolTable);
        char charAt = this.text.charAt(indexOf + 1);
        if (!(charAt == ',' || charAt == ']')) {
            return null;
        }
        this.f237bp = indexOf + 2;
        this.f238ch = this.text.charAt(this.f237bp);
        return addSymbol;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public boolean seekArrayToItem(int i) {
        if (i >= 0) {
            int i2 = this.token;
            if (i2 == 20) {
                return false;
            }
            if (i2 == 14) {
                int i3 = 0;
                while (true) {
                    boolean z = true;
                    if (i3 < i) {
                        skipWhitespace();
                        char c = this.f238ch;
                        if (c == '\"' || c == '\'') {
                            skipString();
                            char c2 = this.f238ch;
                            if (c2 == ',') {
                                next();
                            } else if (c2 == ']') {
                                next();
                                nextToken(16);
                                return false;
                            } else {
                                throw new JSONException("illegal json.");
                            }
                        } else {
                            if (c == '{') {
                                next();
                                this.token = 12;
                                skipObject(false);
                            } else if (c == '[') {
                                next();
                                this.token = 14;
                                skipArray(false);
                            } else {
                                int i4 = this.f237bp + 1;
                                while (true) {
                                    if (i4 >= this.text.length()) {
                                        z = false;
                                        break;
                                    }
                                    char charAt = this.text.charAt(i4);
                                    if (charAt == ',') {
                                        this.f237bp = i4 + 1;
                                        this.f238ch = charAt(this.f237bp);
                                        break;
                                    } else if (charAt == ']') {
                                        this.f237bp = i4 + 1;
                                        this.f238ch = charAt(this.f237bp);
                                        nextToken();
                                        return false;
                                    } else {
                                        i4++;
                                    }
                                }
                                if (!z) {
                                    throw new JSONException("illegal json.");
                                }
                            }
                            int i5 = this.token;
                            if (i5 != 16) {
                                if (i5 == 15) {
                                    return false;
                                }
                                throw new UnsupportedOperationException();
                            }
                        }
                        i3++;
                    } else {
                        nextToken();
                        return true;
                    }
                }
            } else {
                throw new UnsupportedOperationException();
            }
        } else {
            throw new IllegalArgumentException("index must > 0, but " + i);
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public int seekObjectToField(long j, boolean z) {
        int i = this.token;
        if (i == 20) {
            return -1;
        }
        if (i == 13 || i == 15) {
            nextToken();
            return -1;
        } else if (i == 12 || i == 16) {
            while (true) {
                char c = this.f238ch;
                if (c == '}') {
                    next();
                    nextToken();
                    return -1;
                }
                char c2 = JSONLexer.EOI;
                if (c == 26) {
                    return -1;
                }
                if (c != '\"') {
                    skipWhitespace();
                }
                if (this.f238ch == '\"') {
                    long j2 = -3750763034362895579L;
                    int i2 = this.f237bp + 1;
                    while (true) {
                        if (i2 >= this.text.length()) {
                            break;
                        }
                        char charAt = this.text.charAt(i2);
                        if (charAt == '\\') {
                            i2++;
                            if (i2 != this.text.length()) {
                                charAt = this.text.charAt(i2);
                            } else {
                                throw new JSONException("unclosed str, " + info());
                            }
                        }
                        if (charAt == '\"') {
                            this.f237bp = i2 + 1;
                            this.f238ch = this.f237bp >= this.text.length() ? JSONLexer.EOI : this.text.charAt(this.f237bp);
                        } else {
                            j2 = (j2 ^ charAt) * 1099511628211L;
                            i2++;
                        }
                    }
                    if (j2 == j) {
                        if (this.f238ch != ':') {
                            skipWhitespace();
                        }
                        if (this.f238ch != ':') {
                            return 3;
                        }
                        int i3 = this.f237bp + 1;
                        this.f237bp = i3;
                        this.f238ch = i3 >= this.text.length() ? JSONLexer.EOI : this.text.charAt(i3);
                        char c3 = this.f238ch;
                        if (c3 == ',') {
                            int i4 = this.f237bp + 1;
                            this.f237bp = i4;
                            if (i4 < this.text.length()) {
                                c2 = this.text.charAt(i4);
                            }
                            this.f238ch = c2;
                            this.token = 16;
                            return 3;
                        } else if (c3 == ']') {
                            int i5 = this.f237bp + 1;
                            this.f237bp = i5;
                            if (i5 < this.text.length()) {
                                c2 = this.text.charAt(i5);
                            }
                            this.f238ch = c2;
                            this.token = 15;
                            return 3;
                        } else if (c3 == '}') {
                            int i6 = this.f237bp + 1;
                            this.f237bp = i6;
                            if (i6 < this.text.length()) {
                                c2 = this.text.charAt(i6);
                            }
                            this.f238ch = c2;
                            this.token = 13;
                            return 3;
                        } else if (c3 < '0' || c3 > '9') {
                            nextToken(2);
                            return 3;
                        } else {
                            this.f240sp = 0;
                            this.pos = this.f237bp;
                            scanNumber();
                            return 3;
                        }
                    } else {
                        if (this.f238ch != ':') {
                            skipWhitespace();
                        }
                        if (this.f238ch == ':') {
                            int i7 = this.f237bp + 1;
                            this.f237bp = i7;
                            this.f238ch = i7 >= this.text.length() ? JSONLexer.EOI : this.text.charAt(i7);
                            char c4 = this.f238ch;
                            if (!(c4 == '\"' || c4 == '\'' || c4 == '{' || c4 == '[' || c4 == '0' || c4 == '1' || c4 == '2' || c4 == '3' || c4 == '4' || c4 == '5' || c4 == '6' || c4 == '7' || c4 == '8' || c4 == '9' || c4 == '+' || c4 == '-')) {
                                skipWhitespace();
                            }
                            char c5 = this.f238ch;
                            if (c5 == '-' || c5 == '+' || (c5 >= '0' && c5 <= '9')) {
                                next();
                                while (true) {
                                    char c6 = this.f238ch;
                                    if (c6 < '0' || c6 > '9') {
                                        break;
                                    }
                                    next();
                                }
                                if (this.f238ch == '.') {
                                    next();
                                    while (true) {
                                        char c7 = this.f238ch;
                                        if (c7 < '0' || c7 > '9') {
                                            break;
                                        }
                                        next();
                                    }
                                }
                                char c8 = this.f238ch;
                                if (c8 == 'E' || c8 == 'e') {
                                    next();
                                    char c9 = this.f238ch;
                                    if (c9 == '-' || c9 == '+') {
                                        next();
                                    }
                                    while (true) {
                                        char c10 = this.f238ch;
                                        if (c10 < '0' || c10 > '9') {
                                            break;
                                        }
                                        next();
                                    }
                                }
                                if (this.f238ch != ',') {
                                    skipWhitespace();
                                }
                                if (this.f238ch == ',') {
                                    next();
                                }
                            } else {
                                char c11 = this.f238ch;
                                if (c11 == '\"') {
                                    skipString();
                                    char c12 = this.f238ch;
                                    if (!(c12 == ',' || c12 == '}')) {
                                        skipWhitespace();
                                    }
                                    if (this.f238ch == ',') {
                                        next();
                                    }
                                } else if (c11 == 't') {
                                    next();
                                    if (this.f238ch == 'r') {
                                        next();
                                        if (this.f238ch == 'u') {
                                            next();
                                            if (this.f238ch == 'e') {
                                                next();
                                            }
                                        }
                                    }
                                    char c13 = this.f238ch;
                                    if (!(c13 == ',' || c13 == '}')) {
                                        skipWhitespace();
                                    }
                                    if (this.f238ch == ',') {
                                        next();
                                    }
                                } else if (c11 == 'n') {
                                    next();
                                    if (this.f238ch == 'u') {
                                        next();
                                        if (this.f238ch == 'l') {
                                            next();
                                            if (this.f238ch == 'l') {
                                                next();
                                            }
                                        }
                                    }
                                    char c14 = this.f238ch;
                                    if (!(c14 == ',' || c14 == '}')) {
                                        skipWhitespace();
                                    }
                                    if (this.f238ch == ',') {
                                        next();
                                    }
                                } else if (c11 == 'f') {
                                    next();
                                    if (this.f238ch == 'a') {
                                        next();
                                        if (this.f238ch == 'l') {
                                            next();
                                            if (this.f238ch == 's') {
                                                next();
                                                if (this.f238ch == 'e') {
                                                    next();
                                                }
                                            }
                                        }
                                    }
                                    char c15 = this.f238ch;
                                    if (!(c15 == ',' || c15 == '}')) {
                                        skipWhitespace();
                                    }
                                    if (this.f238ch == ',') {
                                        next();
                                    }
                                } else if (c11 == '{') {
                                    int i8 = this.f237bp + 1;
                                    this.f237bp = i8;
                                    if (i8 < this.text.length()) {
                                        c2 = this.text.charAt(i8);
                                    }
                                    this.f238ch = c2;
                                    if (z) {
                                        this.token = 12;
                                        return 1;
                                    }
                                    skipObject(false);
                                    if (this.token == 13) {
                                        return -1;
                                    }
                                } else if (c11 == '[') {
                                    next();
                                    if (z) {
                                        this.token = 14;
                                        return 2;
                                    }
                                    skipArray(false);
                                    if (this.token == 13) {
                                        return -1;
                                    }
                                } else {
                                    throw new UnsupportedOperationException();
                                }
                            }
                        } else {
                            throw new JSONException("illegal json, " + info());
                        }
                    }
                } else {
                    throw new UnsupportedOperationException();
                }
            }
        } else {
            throw new UnsupportedOperationException(JSONToken.name(i));
        }
    }

    public void setTime(char c, char c2, char c3, char c4, char c5, char c6) {
        this.calendar.set(11, ((c - '0') * 10) + (c2 - '0'));
        this.calendar.set(12, ((c3 - '0') * 10) + (c4 - '0'));
        this.calendar.set(13, ((c5 - '0') * 10) + (c6 - '0'));
    }

    public void setTimeZone(char c, char c2, char c3) {
        setTimeZone(c, c2, c3, '0', '0');
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final void skipArray() {
        skipArray(false);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final void skipObject() {
        skipObject(false);
    }

    public final void skipString() {
        if (this.f238ch == '\"') {
            int i = this.f237bp;
            while (true) {
                i++;
                if (i < this.text.length()) {
                    char charAt = this.text.charAt(i);
                    if (charAt == '\\') {
                        if (i < this.len - 1) {
                            i++;
                        }
                    } else if (charAt == '\"') {
                        String str = this.text;
                        int i2 = i + 1;
                        this.f237bp = i2;
                        this.f238ch = str.charAt(i2);
                        return;
                    }
                } else {
                    throw new JSONException("unclosed str");
                }
            }
        } else {
            throw new UnsupportedOperationException();
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final String stringVal() {
        if (!this.hasSpecial) {
            return subString(this.f239np + 1, this.f240sp);
        }
        return new String(this.sbuf, 0, this.f240sp);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final String subString(int i, int i2) {
        if (!ASMUtils.IS_ANDROID) {
            return this.text.substring(i, i2 + i);
        }
        char[] cArr = this.sbuf;
        if (i2 < cArr.length) {
            this.text.getChars(i, i + i2, cArr, 0);
            return new String(this.sbuf, 0, i2);
        }
        char[] cArr2 = new char[i2];
        this.text.getChars(i, i2 + i, cArr2, 0);
        return new String(cArr2);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final char[] sub_chars(int i, int i2) {
        if (ASMUtils.IS_ANDROID) {
            char[] cArr = this.sbuf;
            if (i2 < cArr.length) {
                this.text.getChars(i, i2 + i, cArr, 0);
                return this.sbuf;
            }
        }
        char[] cArr2 = new char[i2];
        this.text.getChars(i, i2 + i, cArr2, 0);
        return cArr2;
    }

    public JSONScanner(String str, int i) {
        super(i);
        this.text = str;
        this.len = this.text.length();
        this.f237bp = -1;
        next();
        if (this.f238ch == 65279) {
            next();
        }
    }

    public boolean scanISO8601DateIfMatch(boolean z) {
        return scanISO8601DateIfMatch(z, this.len - this.f237bp);
    }

    public void setTimeZone(char c, char c2, char c3, char c4, char c5) {
        int i = ((((c2 - '0') * 10) + (c3 - '0')) * TimeUtils.SECONDS_PER_HOUR * 1000) + ((((c4 - '0') * 10) + (c5 - '0')) * 60 * 1000);
        if (c == '-') {
            i = -i;
        }
        if (this.calendar.getTimeZone().getRawOffset() != i) {
            this.calendar.setTimeZone(new SimpleTimeZone(i, Integer.toString(i)));
        }
    }

    public final void skipArray(boolean z) {
        int i = this.f237bp;
        boolean z2 = false;
        int i2 = 0;
        while (i < this.text.length()) {
            char charAt = this.text.charAt(i);
            if (charAt == '\\') {
                if (i < this.len - 1) {
                    i++;
                } else {
                    this.f238ch = charAt;
                    this.f237bp = i;
                    throw new JSONException("illegal str, " + info());
                }
            } else if (charAt == '\"') {
                z2 = !z2;
            } else if (charAt != '[') {
                char c = JSONLexer.EOI;
                if (charAt == '{' && z) {
                    int i3 = this.f237bp + 1;
                    this.f237bp = i3;
                    if (i3 < this.text.length()) {
                        c = this.text.charAt(i3);
                    }
                    this.f238ch = c;
                    skipObject(z);
                } else if (charAt == ']' && !z2 && i2 - 1 == -1) {
                    this.f237bp = i + 1;
                    if (this.f237bp == this.text.length()) {
                        this.f238ch = JSONLexer.EOI;
                        this.token = 20;
                        return;
                    }
                    this.f238ch = this.text.charAt(this.f237bp);
                    nextToken(16);
                    return;
                }
            } else if (!z2) {
                i2++;
            }
            i++;
        }
        if (i == this.text.length()) {
            throw new JSONException("illegal str, " + info());
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final void skipObject(boolean z) {
        int i = this.f237bp;
        boolean z2 = false;
        int i2 = 0;
        while (i < this.text.length()) {
            char charAt = this.text.charAt(i);
            if (charAt == '\\') {
                if (i < this.len - 1) {
                    i++;
                } else {
                    this.f238ch = charAt;
                    this.f237bp = i;
                    throw new JSONException("illegal str, " + info());
                }
            } else if (charAt == '\"') {
                z2 = !z2;
            } else if (charAt == '{') {
                if (!z2) {
                    i2++;
                }
            } else if (charAt == '}' && !z2 && i2 - 1 == -1) {
                this.f237bp = i + 1;
                int i3 = this.f237bp;
                int length = this.text.length();
                char c = JSONLexer.EOI;
                if (i3 == length) {
                    this.f238ch = JSONLexer.EOI;
                    this.token = 20;
                    return;
                }
                this.f238ch = this.text.charAt(this.f237bp);
                char c2 = this.f238ch;
                if (c2 == ',') {
                    this.token = 16;
                    int i4 = this.f237bp + 1;
                    this.f237bp = i4;
                    if (i4 < this.text.length()) {
                        c = this.text.charAt(i4);
                    }
                    this.f238ch = c;
                    return;
                } else if (c2 == '}') {
                    this.token = 13;
                    next();
                    return;
                } else if (c2 == ']') {
                    this.token = 15;
                    next();
                    return;
                } else {
                    nextToken(16);
                    return;
                }
            }
            i++;
        }
        for (int i5 = 0; i5 < this.f237bp; i5++) {
            if (i5 < this.text.length() && this.text.charAt(i5) == ' ') {
                i++;
            }
        }
        if (i == this.text.length()) {
            throw new JSONException("illegal str, " + info());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0210 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0212  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean scanISO8601DateIfMatch(boolean z, int i) {
        char c;
        char c2;
        char c3;
        char c4;
        int i2;
        int i3;
        int i4;
        int i5;
        char c5;
        char c6;
        char c7;
        char c8;
        char c9;
        char c10;
        char c11;
        char c12;
        char c13;
        char c14;
        int i6;
        int i7;
        char charAt;
        char c15;
        char c16;
        char charAt2;
        int i8;
        int i9;
        char charAt3;
        char charAt4;
        char charAt5;
        if (i < 8) {
            return false;
        }
        char charAt6 = charAt(this.f237bp);
        char charAt7 = charAt(this.f237bp + 1);
        char charAt8 = charAt(this.f237bp + 2);
        int i10 = 3;
        char charAt9 = charAt(this.f237bp + 3);
        char charAt10 = charAt(this.f237bp + 4);
        char charAt11 = charAt(this.f237bp + 5);
        char charAt12 = charAt(this.f237bp + 6);
        char charAt13 = charAt(this.f237bp + 7);
        if (!z) {
            if (i > 13) {
                char charAt14 = charAt((this.f237bp + i) - 1);
                char charAt15 = charAt((this.f237bp + i) - 2);
                if (charAt6 == '/' && charAt7 == 'D' && charAt8 == 'a' && charAt9 == 't' && charAt10 == 'e' && charAt11 == '(' && charAt14 == '/' && charAt15 == ')') {
                    int i11 = -1;
                    for (int i12 = 6; i12 < i; i12++) {
                        char charAt16 = charAt(this.f237bp + i12);
                        if (charAt16 != '+') {
                            if (charAt16 < '0' || charAt16 > '9') {
                                break;
                            }
                        } else {
                            i11 = i12;
                        }
                    }
                    if (i11 == -1) {
                        return false;
                    }
                    int i13 = this.f237bp;
                    int i14 = i13 + 6;
                    long parseLong = Long.parseLong(subString(i14, (i13 + i11) - i14));
                    this.calendar = Calendar.getInstance(this.timeZone, this.locale);
                    this.calendar.setTimeInMillis(parseLong);
                    this.token = 5;
                    return true;
                }
            }
        }
        if (i == 8 || i == 14 || ((i == 16 && ((charAt5 = charAt(this.f237bp + 10)) == 'T' || charAt5 == ' ')) || (i == 17 && charAt(this.f237bp + 6) != '-'))) {
            if (z) {
                return false;
            }
            char charAt17 = charAt(this.f237bp + 8);
            boolean z2 = charAt10 == '-' && charAt13 == '-';
            boolean z3 = z2 && i == 16;
            boolean z4 = z2 && i == 17;
            if (z4 || z3) {
                c = charAt(this.f237bp + 9);
                c4 = charAt11;
                c3 = charAt12;
                c2 = charAt17;
            } else if (charAt10 == '-' && charAt12 == '-') {
                c3 = charAt11;
                c = charAt13;
                c4 = '0';
                c2 = '0';
            } else {
                c4 = charAt10;
                c3 = charAt11;
                c2 = charAt12;
                c = charAt13;
            }
            if (!checkDate(charAt6, charAt7, charAt8, charAt9, c4, c3, c2, c)) {
                return false;
            }
            setCalendar(charAt6, charAt7, charAt8, charAt9, c4, c3, c2, c);
            if (i != 8) {
                char charAt18 = charAt(this.f237bp + 9);
                char charAt19 = charAt(this.f237bp + 10);
                char charAt20 = charAt(this.f237bp + 11);
                char charAt21 = charAt(this.f237bp + 12);
                char charAt22 = charAt(this.f237bp + 13);
                if (!(z4 && charAt19 == 'T' && charAt22 == ':' && charAt(this.f237bp + 16) == 'Z') && (!z3 || !((charAt19 == ' ' || charAt19 == 'T') && charAt22 == ':'))) {
                    c9 = charAt18;
                    c8 = charAt19;
                    c7 = charAt20;
                    c6 = charAt21;
                    c5 = charAt22;
                } else {
                    c8 = charAt(this.f237bp + 14);
                    c7 = charAt(this.f237bp + 15);
                    charAt17 = charAt20;
                    c9 = charAt21;
                    c6 = '0';
                    c5 = '0';
                }
                if (!checkTime(charAt17, c9, c8, c7, c6, c5)) {
                    return false;
                }
                if (i != 17 || z4) {
                    c10 = '0';
                    i2 = 0;
                } else {
                    char charAt23 = charAt(this.f237bp + 14);
                    char charAt24 = charAt(this.f237bp + 15);
                    char charAt25 = charAt(this.f237bp + 16);
                    if (charAt23 < '0' || charAt23 > '9' || charAt24 < '0' || charAt24 > '9' || charAt25 < '0' || charAt25 > '9') {
                        return false;
                    }
                    i2 = ((charAt23 - '0') * 100) + ((charAt24 - '0') * 10) + (charAt25 - '0');
                    c10 = '0';
                }
                i4 = ((charAt17 - '0') * 10) + (c9 - c10);
                i3 = ((c8 - c10) * 10) + (c7 - c10);
                i5 = ((c6 - c10) * 10) + (c5 - c10);
            } else {
                i2 = 0;
                i5 = 0;
                i4 = 0;
                i3 = 0;
            }
            this.calendar.set(11, i4);
            this.calendar.set(12, i3);
            this.calendar.set(13, i5);
            this.calendar.set(14, i2);
            this.token = 5;
            return true;
        } else if (i < 9) {
            return false;
        } else {
            char charAt26 = charAt(this.f237bp + 8);
            char charAt27 = charAt(this.f237bp + 9);
            if ((charAt10 == '-' && charAt13 == '-') || (charAt10 == '/' && charAt13 == '/')) {
                if (charAt27 == ' ') {
                    c14 = charAt11;
                    c13 = charAt12;
                    c11 = charAt26;
                    i6 = 9;
                    c12 = '0';
                    charAt26 = charAt8;
                    if (!checkDate(charAt6, charAt7, charAt26, charAt9, c14, c13, c12, c11)) {
                    }
                } else {
                    c13 = charAt12;
                    c12 = charAt26;
                    c11 = charAt27;
                    i6 = 10;
                    charAt26 = charAt8;
                    c14 = charAt11;
                    if (!checkDate(charAt6, charAt7, charAt26, charAt9, c14, c13, c12, c11)) {
                    }
                }
            } else if (charAt10 != '-' || charAt12 != '-') {
                if ((charAt8 == '.' && charAt11 == '.') || (charAt8 == '-' && charAt11 == '-')) {
                    c13 = charAt10;
                    c12 = charAt6;
                    c11 = charAt7;
                    charAt6 = charAt12;
                    charAt7 = charAt13;
                    i6 = 10;
                    charAt9 = charAt27;
                    c14 = charAt9;
                } else if (charAt26 == 'T') {
                    charAt26 = charAt8;
                    c14 = charAt10;
                    c13 = charAt11;
                    c12 = charAt12;
                    c11 = charAt13;
                    i6 = 8;
                } else if (charAt10 != 24180 && charAt10 != 45380) {
                    return false;
                } else {
                    if (charAt13 == 26376 || charAt13 == 50900) {
                        if (charAt27 == 26085 || charAt27 == 51068) {
                            c14 = charAt11;
                            c13 = charAt12;
                            c11 = charAt26;
                            i6 = 10;
                            c12 = '0';
                            charAt26 = charAt8;
                        } else if (charAt(this.f237bp + 10) != 26085 && charAt(this.f237bp + 10) != 51068) {
                            return false;
                        } else {
                            c13 = charAt12;
                            c12 = charAt26;
                            c11 = charAt27;
                            i6 = 11;
                            charAt26 = charAt8;
                            c14 = charAt11;
                        }
                    } else if (charAt12 != 26376 && charAt12 != 50900) {
                        return false;
                    } else {
                        if (charAt26 == 26085 || charAt26 == 51068) {
                            charAt26 = charAt8;
                            c13 = charAt11;
                            c11 = charAt13;
                            i6 = 10;
                            c14 = '0';
                            c12 = '0';
                        } else if (charAt27 != 26085 && charAt27 != 51068) {
                            return false;
                        } else {
                            c13 = charAt11;
                            c12 = charAt13;
                            c11 = charAt26;
                            i6 = 10;
                            c14 = '0';
                            charAt26 = charAt8;
                        }
                    }
                }
                if (!checkDate(charAt6, charAt7, charAt26, charAt9, c14, c13, c12, c11)) {
                    return false;
                }
                setCalendar(charAt6, charAt7, charAt26, charAt9, c14, c13, c12, c11);
                char charAt28 = charAt(this.f237bp + i6);
                if (charAt28 == 'T' && i == 16 && i6 == 8 && charAt(this.f237bp + 15) == 'Z') {
                    char charAt29 = charAt(this.f237bp + i6 + 1);
                    char charAt30 = charAt(this.f237bp + i6 + 2);
                    char charAt31 = charAt(this.f237bp + i6 + 3);
                    char charAt32 = charAt(this.f237bp + i6 + 4);
                    char charAt33 = charAt(this.f237bp + i6 + 5);
                    char charAt34 = charAt(this.f237bp + i6 + 6);
                    if (!checkTime(charAt29, charAt30, charAt31, charAt32, charAt33, charAt34)) {
                        return false;
                    }
                    setTime(charAt29, charAt30, charAt31, charAt32, charAt33, charAt34);
                    this.calendar.set(14, 0);
                    if (this.calendar.getTimeZone().getRawOffset() != 0) {
                        String[] availableIDs = TimeZone.getAvailableIDs(0);
                        if (availableIDs.length > 0) {
                            this.calendar.setTimeZone(TimeZone.getTimeZone(availableIDs[0]));
                        }
                    }
                    this.token = 5;
                    return true;
                } else if (charAt28 == 'T' || (charAt28 == ' ' && !z)) {
                    if (!(i >= i6 + 9 && charAt(this.f237bp + i6 + 3) == ':' && charAt(this.f237bp + i6 + 6) == ':')) {
                        return false;
                    }
                    char charAt35 = charAt(this.f237bp + i6 + 1);
                    char charAt36 = charAt(this.f237bp + i6 + 2);
                    char charAt37 = charAt(this.f237bp + i6 + 4);
                    char charAt38 = charAt(this.f237bp + i6 + 5);
                    char charAt39 = charAt(this.f237bp + i6 + 7);
                    char charAt40 = charAt(this.f237bp + i6 + 8);
                    if (!checkTime(charAt35, charAt36, charAt37, charAt38, charAt39, charAt40)) {
                        return false;
                    }
                    setTime(charAt35, charAt36, charAt37, charAt38, charAt39, charAt40);
                    int i15 = -1;
                    if (charAt(this.f237bp + i6 + 9) == '.') {
                        int i16 = i6 + 11;
                        if (i < i16 || (charAt2 = charAt(this.f237bp + i6 + 10)) < '0' || charAt2 > '9') {
                            return false;
                        }
                        int i17 = charAt2 - '0';
                        if (i <= i16 || (charAt4 = charAt(this.f237bp + i6 + 11)) < '0' || charAt4 > '9') {
                            i8 = i17;
                            i9 = 1;
                        } else {
                            i8 = (i17 * 10) + (charAt4 - '0');
                            i9 = 2;
                        }
                        if (i9 != 2 || (charAt3 = charAt(this.f237bp + i6 + 12)) < '0' || charAt3 > '9') {
                            i15 = i9;
                            i7 = i8;
                        } else {
                            i7 = (i8 * 10) + (charAt3 - '0');
                            i15 = 3;
                        }
                    } else {
                        i7 = 0;
                    }
                    this.calendar.set(14, i7);
                    char charAt41 = charAt(this.f237bp + i6 + 10 + i15);
                    if (charAt41 == ' ') {
                        i15++;
                        charAt41 = charAt(this.f237bp + i6 + 10 + i15);
                    }
                    if (charAt41 == '+' || charAt41 == '-') {
                        char charAt42 = charAt(this.f237bp + i6 + 10 + i15 + 1);
                        if (charAt42 < '0' || charAt42 > '1' || (charAt = charAt(this.f237bp + i6 + 10 + i15 + 2)) < '0' || charAt > '9') {
                            return false;
                        }
                        char charAt43 = charAt(this.f237bp + i6 + 10 + i15 + 3);
                        if (charAt43 == ':') {
                            char charAt44 = charAt(this.f237bp + i6 + 10 + i15 + 4);
                            char charAt45 = charAt(this.f237bp + i6 + 10 + i15 + 5);
                            if (charAt44 == '4' && charAt45 == '5') {
                                if (!(charAt42 == '1' && (charAt == '2' || charAt == '3'))) {
                                    if (charAt42 != '0') {
                                        return false;
                                    }
                                    if (!(charAt == '5' || charAt == '8')) {
                                        return false;
                                    }
                                }
                            } else if (!((charAt44 == '0' || charAt44 == '3') && charAt45 == '0')) {
                                return false;
                            }
                            c15 = charAt45;
                            i10 = 6;
                            c16 = charAt44;
                        } else {
                            if (charAt43 == '0') {
                                char charAt46 = charAt(this.f237bp + i6 + 10 + i15 + 4);
                                if (!(charAt46 == '0' || charAt46 == '3')) {
                                    return false;
                                }
                                c16 = charAt46;
                            } else if (charAt43 == '3' && charAt(this.f237bp + i6 + 10 + i15 + 4) == '0') {
                                c16 = '3';
                            } else if (charAt43 == '4' && charAt(this.f237bp + i6 + 10 + i15 + 4) == '5') {
                                c16 = '4';
                                c15 = '5';
                                i10 = 5;
                            } else {
                                c16 = '0';
                                c15 = '0';
                            }
                            c15 = '0';
                            i10 = 5;
                        }
                        setTimeZone(charAt41, charAt42, charAt, c16, c15);
                    } else if (charAt41 == 'Z') {
                        if (this.calendar.getTimeZone().getRawOffset() != 0) {
                            String[] availableIDs2 = TimeZone.getAvailableIDs(0);
                            if (availableIDs2.length > 0) {
                                this.calendar.setTimeZone(TimeZone.getTimeZone(availableIDs2[0]));
                            }
                        }
                        i10 = 1;
                    } else {
                        i10 = 0;
                    }
                    int i18 = i6 + 10 + i15 + i10;
                    char charAt47 = charAt(this.f237bp + i18);
                    if (!(charAt47 == 26 || charAt47 == '\"')) {
                        return false;
                    }
                    int i19 = this.f237bp + i18;
                    this.f237bp = i19;
                    this.f238ch = charAt(i19);
                    this.token = 5;
                    return true;
                } else if (charAt28 == '\"' || charAt28 == 26 || charAt28 == 26085 || charAt28 == 51068) {
                    this.calendar.set(11, 0);
                    this.calendar.set(12, 0);
                    this.calendar.set(13, 0);
                    this.calendar.set(14, 0);
                    int i20 = this.f237bp + i6;
                    this.f237bp = i20;
                    this.f238ch = charAt(i20);
                    this.token = 5;
                    return true;
                } else if ((charAt28 != '+' && charAt28 != '-') || this.len != i6 + 6 || charAt(this.f237bp + i6 + 3) != ':' || charAt(this.f237bp + i6 + 4) != '0' || charAt(this.f237bp + i6 + 5) != '0') {
                    return false;
                } else {
                    setTime('0', '0', '0', '0', '0', '0');
                    this.calendar.set(14, 0);
                    setTimeZone(charAt28, charAt(this.f237bp + i6 + 1), charAt(this.f237bp + i6 + 2));
                    return true;
                }
            } else if (charAt26 == ' ') {
                charAt26 = charAt8;
                c13 = charAt11;
                c11 = charAt13;
                i6 = 8;
                c14 = '0';
                c12 = '0';
                if (!checkDate(charAt6, charAt7, charAt26, charAt9, c14, c13, c12, c11)) {
                }
            } else {
                c13 = charAt11;
                c12 = charAt13;
                c11 = charAt26;
                i6 = 9;
                c14 = '0';
                charAt26 = charAt8;
                if (!checkDate(charAt6, charAt7, charAt26, charAt9, c14, c13, c12, c11)) {
                }
            }
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final boolean charArrayCompare(char[] cArr) {
        return charArrayCompare(this.text, this.f237bp, cArr);
    }

    public JSONScanner(char[] cArr, int i) {
        this(cArr, i, JSON.DEFAULT_PARSER_FEATURE);
    }

    public JSONScanner(char[] cArr, int i, int i2) {
        this(new String(cArr, 0, i), i2);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public String[] scanFieldStringArray(char[] cArr, int i, SymbolTable symbolTable) {
        char c;
        int i2;
        int i3 = this.f237bp;
        char c2 = this.f238ch;
        while (JSONLexerBase.isWhitespace(this.f238ch)) {
            next();
        }
        if (cArr != null) {
            this.matchStat = 0;
            if (!charArrayCompare(cArr)) {
                this.matchStat = -2;
                return null;
            }
            int length = this.f237bp + cArr.length;
            int i4 = length + 1;
            char charAt = this.text.charAt(length);
            while (JSONLexerBase.isWhitespace(charAt)) {
                i4++;
                charAt = this.text.charAt(i4);
            }
            if (charAt == ':') {
                i2 = i4 + 1;
                c = this.text.charAt(i4);
                while (JSONLexerBase.isWhitespace(c)) {
                    i2++;
                    c = this.text.charAt(i2);
                }
            } else {
                this.matchStat = -1;
                return null;
            }
        } else {
            i2 = this.f237bp + 1;
            c = this.f238ch;
        }
        if (c == '[') {
            this.f237bp = i2;
            this.f238ch = this.text.charAt(this.f237bp);
            String[] strArr = i >= 0 ? new String[i] : new String[4];
            int i5 = 0;
            while (true) {
                if (JSONLexerBase.isWhitespace(this.f238ch)) {
                    next();
                } else if (this.f238ch != '\"') {
                    this.f237bp = i3;
                    this.f238ch = c2;
                    this.matchStat = -1;
                    return null;
                } else {
                    String scanSymbol = scanSymbol(symbolTable, '\"');
                    if (i5 == strArr.length) {
                        String[] strArr2 = new String[strArr.length + (strArr.length >> 1) + 1];
                        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
                        strArr = strArr2;
                    }
                    int i6 = i5 + 1;
                    strArr[i5] = scanSymbol;
                    while (JSONLexerBase.isWhitespace(this.f238ch)) {
                        next();
                    }
                    if (this.f238ch == ',') {
                        next();
                        i5 = i6;
                    } else {
                        if (strArr.length != i6) {
                            String[] strArr3 = new String[i6];
                            System.arraycopy(strArr, 0, strArr3, 0, i6);
                            strArr = strArr3;
                        }
                        while (JSONLexerBase.isWhitespace(this.f238ch)) {
                            next();
                        }
                        if (this.f238ch == ']') {
                            next();
                            return strArr;
                        }
                        this.f237bp = i3;
                        this.f238ch = c2;
                        this.matchStat = -1;
                        return null;
                    }
                }
            }
        } else if (c != 'n' || !this.text.startsWith("ull", this.f237bp + 1)) {
            this.matchStat = -1;
            return null;
        } else {
            this.f237bp += 4;
            this.f238ch = this.text.charAt(this.f237bp);
            return null;
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public int seekObjectToField(long[] jArr) {
        int i = this.token;
        if (i == 12 || i == 16) {
            while (true) {
                char c = this.f238ch;
                if (c == '}') {
                    next();
                    nextToken();
                    this.matchStat = -1;
                    return -1;
                }
                char c2 = JSONLexer.EOI;
                if (c == 26) {
                    this.matchStat = -1;
                    return -1;
                }
                if (c != '\"') {
                    skipWhitespace();
                }
                if (this.f238ch == '\"') {
                    long j = -3750763034362895579L;
                    int i2 = this.f237bp;
                    while (true) {
                        i2++;
                        if (i2 >= this.text.length()) {
                            break;
                        }
                        char charAt = this.text.charAt(i2);
                        if (charAt == '\\') {
                            i2++;
                            if (i2 != this.text.length()) {
                                charAt = this.text.charAt(i2);
                            } else {
                                throw new JSONException("unclosed str, " + info());
                            }
                        }
                        if (charAt == '\"') {
                            this.f237bp = i2 + 1;
                            this.f238ch = this.f237bp >= this.text.length() ? JSONLexer.EOI : this.text.charAt(this.f237bp);
                        } else {
                            j = (j ^ charAt) * 1099511628211L;
                        }
                    }
                    int i3 = 0;
                    while (true) {
                        if (i3 >= jArr.length) {
                            i3 = -1;
                            break;
                        } else if (j == jArr[i3]) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                    if (i3 != -1) {
                        if (this.f238ch != ':') {
                            skipWhitespace();
                        }
                        if (this.f238ch == ':') {
                            int i4 = this.f237bp + 1;
                            this.f237bp = i4;
                            this.f238ch = i4 >= this.text.length() ? JSONLexer.EOI : this.text.charAt(i4);
                            char c3 = this.f238ch;
                            if (c3 == ',') {
                                int i5 = this.f237bp + 1;
                                this.f237bp = i5;
                                if (i5 < this.text.length()) {
                                    c2 = this.text.charAt(i5);
                                }
                                this.f238ch = c2;
                                this.token = 16;
                            } else if (c3 == ']') {
                                int i6 = this.f237bp + 1;
                                this.f237bp = i6;
                                if (i6 < this.text.length()) {
                                    c2 = this.text.charAt(i6);
                                }
                                this.f238ch = c2;
                                this.token = 15;
                            } else if (c3 == '}') {
                                int i7 = this.f237bp + 1;
                                this.f237bp = i7;
                                if (i7 < this.text.length()) {
                                    c2 = this.text.charAt(i7);
                                }
                                this.f238ch = c2;
                                this.token = 13;
                            } else if (c3 < '0' || c3 > '9') {
                                nextToken(2);
                            } else {
                                this.f240sp = 0;
                                this.pos = this.f237bp;
                                scanNumber();
                            }
                        }
                        this.matchStat = 3;
                        return i3;
                    }
                    if (this.f238ch != ':') {
                        skipWhitespace();
                    }
                    if (this.f238ch == ':') {
                        int i8 = this.f237bp + 1;
                        this.f237bp = i8;
                        this.f238ch = i8 >= this.text.length() ? JSONLexer.EOI : this.text.charAt(i8);
                        char c4 = this.f238ch;
                        if (!(c4 == '\"' || c4 == '\'' || c4 == '{' || c4 == '[' || c4 == '0' || c4 == '1' || c4 == '2' || c4 == '3' || c4 == '4' || c4 == '5' || c4 == '6' || c4 == '7' || c4 == '8' || c4 == '9' || c4 == '+' || c4 == '-')) {
                            skipWhitespace();
                        }
                        char c5 = this.f238ch;
                        if (c5 == '-' || c5 == '+' || (c5 >= '0' && c5 <= '9')) {
                            next();
                            while (true) {
                                char c6 = this.f238ch;
                                if (c6 < '0' || c6 > '9') {
                                    break;
                                }
                                next();
                            }
                            if (this.f238ch == '.') {
                                next();
                                while (true) {
                                    char c7 = this.f238ch;
                                    if (c7 < '0' || c7 > '9') {
                                        break;
                                    }
                                    next();
                                }
                            }
                            char c8 = this.f238ch;
                            if (c8 == 'E' || c8 == 'e') {
                                next();
                                char c9 = this.f238ch;
                                if (c9 == '-' || c9 == '+') {
                                    next();
                                }
                                while (true) {
                                    char c10 = this.f238ch;
                                    if (c10 < '0' || c10 > '9') {
                                        break;
                                    }
                                    next();
                                }
                            }
                            if (this.f238ch != ',') {
                                skipWhitespace();
                            }
                            if (this.f238ch == ',') {
                                next();
                            }
                        } else {
                            char c11 = this.f238ch;
                            if (c11 == '\"') {
                                skipString();
                                char c12 = this.f238ch;
                                if (!(c12 == ',' || c12 == '}')) {
                                    skipWhitespace();
                                }
                                if (this.f238ch == ',') {
                                    next();
                                }
                            } else if (c11 == '{') {
                                int i9 = this.f237bp + 1;
                                this.f237bp = i9;
                                if (i9 < this.text.length()) {
                                    c2 = this.text.charAt(i9);
                                }
                                this.f238ch = c2;
                                skipObject(false);
                            } else if (c11 == '[') {
                                next();
                                skipArray(false);
                            } else {
                                throw new UnsupportedOperationException();
                            }
                        }
                    } else {
                        throw new JSONException("illegal json, " + info());
                    }
                } else {
                    throw new UnsupportedOperationException();
                }
            }
        } else {
            throw new UnsupportedOperationException();
        }
    }
}
