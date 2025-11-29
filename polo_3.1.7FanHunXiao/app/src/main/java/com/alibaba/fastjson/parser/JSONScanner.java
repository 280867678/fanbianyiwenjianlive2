package com.alibaba.fastjson.parser;

import android.support.p001v4.util.TimeUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.util.ASMUtils;
import com.alibaba.fastjson.util.IOUtils;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Calendar;
import java.util.Date;
import java.util.SimpleTimeZone;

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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean checkTime(char r5, char r6, char r7, char r8, char r9, char r10) {
        /*
            r4 = this;
            r0 = 57
            r1 = 0
            r2 = 48
            if (r5 != r2) goto L_0x000c
            if (r6 < r2) goto L_0x000b
            if (r6 <= r0) goto L_0x0020
        L_0x000b:
            return r1
        L_0x000c:
            r3 = 49
            if (r5 != r3) goto L_0x0015
            if (r6 < r2) goto L_0x0014
            if (r6 <= r0) goto L_0x0020
        L_0x0014:
            return r1
        L_0x0015:
            r3 = 50
            if (r5 != r3) goto L_0x0042
            if (r6 < r2) goto L_0x0042
            r5 = 52
            if (r6 <= r5) goto L_0x0020
            goto L_0x0042
        L_0x0020:
            r5 = 53
            r6 = 54
            if (r7 < r2) goto L_0x002d
            if (r7 > r5) goto L_0x002d
            if (r8 < r2) goto L_0x002c
            if (r8 <= r0) goto L_0x0032
        L_0x002c:
            return r1
        L_0x002d:
            if (r7 != r6) goto L_0x0042
            if (r8 == r2) goto L_0x0032
            return r1
        L_0x0032:
            if (r9 < r2) goto L_0x003b
            if (r9 > r5) goto L_0x003b
            if (r10 < r2) goto L_0x003a
            if (r10 <= r0) goto L_0x0040
        L_0x003a:
            return r1
        L_0x003b:
            if (r9 != r6) goto L_0x0042
            if (r10 == r2) goto L_0x0040
            return r1
        L_0x0040:
            r5 = 1
            return r5
        L_0x0042:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONScanner.checkTime(char, char, char, char, char, char):boolean");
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public double scanDouble(char r22) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONScanner.scanDouble(char):double");
    }

    /* JADX WARN: Code restructure failed: missing block: B:94:0x0157, code lost:
        r10.matchStat = 4;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00fb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x010c  */
    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean scanFieldBoolean(char[] r11) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONScanner.scanFieldBoolean(char[]):boolean");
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int scanFieldInt(char[] r15) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONScanner.scanFieldInt(char[]):int");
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long scanFieldLong(char[] r21) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONScanner.scanFieldLong(char[]):long");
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.Collection<java.lang.String> scanFieldStringArray(char[] r18, java.lang.Class<?> r19) {
        /*
            Method dump skipped, instructions count: 417
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONScanner.scanFieldStringArray(char[], java.lang.Class):java.util.Collection");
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int scanInt(char r17) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONScanner.scanInt(char):int");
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean scanISO8601DateIfMatch(boolean r36, int r37) {
        /*
            Method dump skipped, instructions count: 1831
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONScanner.scanISO8601DateIfMatch(boolean, int):boolean");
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
