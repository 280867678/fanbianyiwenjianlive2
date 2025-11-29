package com.alibaba.fastjson.parser;

import android.support.v4.util.TimeUtils;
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

    public static boolean charArrayCompare(String str, int i2, char[] cArr) {
        int length = cArr.length;
        if (length + i2 > str.length()) {
            return false;
        }
        for (int i3 = 0; i3 < length; i3++) {
            if (cArr[i3] != str.charAt(i2 + i3)) {
                return false;
            }
        }
        return true;
    }

    public static boolean checkDate(char c2, char c3, char c4, char c5, char c6, char c7, int i2, int i3) {
        if (c2 >= '0' && c2 <= '9' && c3 >= '0' && c3 <= '9' && c4 >= '0' && c4 <= '9' && c5 >= '0' && c5 <= '9') {
            if (c6 == '0') {
                if (c7 < '1' || c7 > '9') {
                    return false;
                }
            } else if (!(c6 == '1' && (c7 == '0' || c7 == '1' || c7 == '2'))) {
                return false;
            }
            if (i2 == 48) {
                return i3 >= 49 && i3 <= 57;
            }
            if (i2 != 49 && i2 != 50) {
                return i2 == 51 && (i3 == 48 || i3 == 49);
            }
            if (i3 >= 48 && i3 <= 57) {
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

    private void setCalendar(char c2, char c3, char c4, char c5, char c6, char c7, char c8, char c9) {
        this.calendar = Calendar.getInstance(this.timeZone, this.locale);
        this.calendar.set(1, ((c2 - '0') * 1000) + ((c3 - '0') * 100) + ((c4 - '0') * 10) + (c5 - '0'));
        this.calendar.set(2, (((c6 - '0') * 10) + (c7 - '0')) - 1);
        this.calendar.set(5, ((c8 - '0') * 10) + (c9 - '0'));
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final String addSymbol(int i2, int i3, int i4, SymbolTable symbolTable) {
        return symbolTable.addSymbol(this.text, i2, i3, i4);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final void arrayCopy(int i2, char[] cArr, int i3, int i4) {
        this.text.getChars(i2, i4 + i2, cArr, i3);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public byte[] bytesValue() {
        if (this.token == 26) {
            int i2 = this.np + 1;
            int i3 = this.sp;
            if (i3 % 2 == 0) {
                byte[] bArr = new byte[i3 / 2];
                for (int i4 = 0; i4 < bArr.length; i4++) {
                    int i5 = (i4 * 2) + i2;
                    char charAt = this.text.charAt(i5);
                    char charAt2 = this.text.charAt(i5 + 1);
                    char c2 = '0';
                    int i6 = charAt - (charAt <= '9' ? '0' : '7');
                    if (charAt2 > '9') {
                        c2 = '7';
                    }
                    bArr[i4] = (byte) ((i6 << 4) | (charAt2 - c2));
                }
                return bArr;
            }
            throw new JSONException("illegal state. " + i3);
        } else if (!this.hasSpecial) {
            return IOUtils.decodeBase64(this.text, this.np + 1, this.sp);
        } else {
            return IOUtils.decodeBase64(new String(this.sbuf, 0, this.sp));
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final char charAt(int i2) {
        return i2 >= this.len ? JSONLexer.EOI : this.text.charAt(i2);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final void copyTo(int i2, int i3, char[] cArr) {
        this.text.getChars(i2, i3 + i2, cArr, 0);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final BigDecimal decimalValue() {
        char charAt = charAt((this.np + this.sp) - 1);
        int i2 = this.sp;
        if (charAt == 'L' || charAt == 'S' || charAt == 'B' || charAt == 'F' || charAt == 'D') {
            i2--;
        }
        if (i2 <= 65535) {
            int i3 = this.np;
            char[] cArr = this.sbuf;
            if (i2 < cArr.length) {
                this.text.getChars(i3, i3 + i2, cArr, 0);
                return new BigDecimal(this.sbuf, 0, i2, MathContext.UNLIMITED);
            }
            char[] cArr2 = new char[i2];
            this.text.getChars(i3, i2 + i3, cArr2, 0);
            return new BigDecimal(cArr2, 0, cArr2.length, MathContext.UNLIMITED);
        }
        throw new JSONException("decimal overflow");
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final int indexOf(char c2, int i2) {
        return this.text.indexOf(c2, i2);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public String info() {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        int i3 = 1;
        int i4 = 1;
        while (i2 < this.bp) {
            if (this.text.charAt(i2) == '\n') {
                i3++;
                i4 = 1;
            }
            i2++;
            i4++;
        }
        sb.append("pos ");
        sb.append(this.bp);
        sb.append(", line ");
        sb.append(i3);
        sb.append(", column ");
        sb.append(i4);
        if (this.text.length() < 65535) {
            sb.append(this.text);
        } else {
            sb.append(this.text.substring(0, 65535));
        }
        return sb.toString();
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public boolean isEOF() {
        int i2 = this.bp;
        int i3 = this.len;
        if (i2 != i3) {
            return this.ch == 26 && i2 + 1 >= i3;
        }
        return true;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public boolean matchField2(char[] cArr) {
        while (JSONLexerBase.isWhitespace(this.ch)) {
            next();
        }
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return false;
        }
        int length = this.bp + cArr.length;
        int i2 = length + 1;
        char charAt = this.text.charAt(length);
        while (JSONLexerBase.isWhitespace(charAt)) {
            i2++;
            charAt = this.text.charAt(i2);
        }
        if (charAt == ':') {
            this.bp = i2;
            this.ch = charAt(this.bp);
            return true;
        }
        this.matchStat = -2;
        return false;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final char next() {
        int i2 = this.bp + 1;
        this.bp = i2;
        char charAt = i2 >= this.len ? JSONLexer.EOI : this.text.charAt(i2);
        this.ch = charAt;
        return charAt;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final String numberString() {
        char charAt = charAt((this.np + this.sp) - 1);
        int i2 = this.sp;
        if (charAt == 'L' || charAt == 'S' || charAt == 'B' || charAt == 'F' || charAt == 'D') {
            i2--;
        }
        return subString(this.np, i2);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public Date scanDate(char c2) {
        char c3;
        Date date;
        boolean z;
        int i2;
        long j;
        int i3;
        this.matchStat = 0;
        int i4 = this.bp;
        char c4 = this.ch;
        int i5 = i4 + 1;
        char charAt = charAt(i4);
        if (charAt == '\"') {
            int indexOf = indexOf('\"', i5);
            if (indexOf != -1) {
                this.bp = i5;
                if (scanISO8601DateIfMatch(false, indexOf - i5)) {
                    date = this.calendar.getTime();
                    c3 = charAt(indexOf + 1);
                    this.bp = i4;
                    while (c3 != ',' && c3 != ']') {
                        if (JSONLexerBase.isWhitespace(c3)) {
                            indexOf++;
                            c3 = charAt(indexOf + 1);
                        } else {
                            this.bp = i4;
                            this.ch = c4;
                            this.matchStat = -1;
                            return null;
                        }
                    }
                    this.bp = indexOf + 1;
                    this.ch = c3;
                } else {
                    this.bp = i4;
                    this.ch = c4;
                    this.matchStat = -1;
                    return null;
                }
            } else {
                throw new JSONException("unclosed str");
            }
        } else {
            char c5 = '9';
            char c6 = '0';
            if (charAt == '-' || (charAt >= '0' && charAt <= '9')) {
                if (charAt == '-') {
                    i2 = i5 + 1;
                    charAt = charAt(i5);
                    z = true;
                } else {
                    i2 = i5;
                    z = false;
                }
                if (charAt < '0' || charAt > '9') {
                    c3 = charAt;
                    j = 0;
                } else {
                    j = charAt - '0';
                    while (true) {
                        i3 = i2 + 1;
                        c3 = charAt(i2);
                        if (c3 < c6 || c3 > c5) {
                            break;
                        }
                        j = (j * 10) + (c3 - '0');
                        i2 = i3;
                        c5 = '9';
                        c6 = '0';
                    }
                    if (c3 == ',' || c3 == ']') {
                        this.bp = i3 - 1;
                    }
                }
                if (j < 0) {
                    this.bp = i4;
                    this.ch = c4;
                    this.matchStat = -1;
                    return null;
                }
                if (z) {
                    j = -j;
                }
                date = new Date(j);
            } else {
                if (charAt == 'n') {
                    int i6 = i5 + 1;
                    if (charAt(i5) == 'u') {
                        int i7 = i6 + 1;
                        if (charAt(i6) == 'l') {
                            int i8 = i7 + 1;
                            if (charAt(i7) == 'l') {
                                c3 = charAt(i8);
                                this.bp = i8;
                                date = null;
                            }
                        }
                    }
                }
                this.bp = i4;
                this.ch = c4;
                this.matchStat = -1;
                return null;
            }
        }
        if (c3 == ',') {
            int i9 = this.bp + 1;
            this.bp = i9;
            this.ch = charAt(i9);
            this.matchStat = 3;
            return date;
        }
        int i10 = this.bp + 1;
        this.bp = i10;
        char charAt2 = charAt(i10);
        if (charAt2 == ',') {
            this.token = 16;
            int i11 = this.bp + 1;
            this.bp = i11;
            this.ch = charAt(i11);
        } else if (charAt2 == ']') {
            this.token = 15;
            int i12 = this.bp + 1;
            this.bp = i12;
            this.ch = charAt(i12);
        } else if (charAt2 == '}') {
            this.token = 13;
            int i13 = this.bp + 1;
            this.bp = i13;
            this.ch = charAt(i13);
        } else if (charAt2 == 26) {
            this.ch = JSONLexer.EOI;
            this.token = 20;
        } else {
            this.bp = i4;
            this.ch = c4;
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
        char c2;
        long j;
        int i2;
        boolean z = false;
        this.matchStat = 0;
        int i3 = this.bp;
        char c3 = this.ch;
        if (!charArrayCompare(this.text, i3, cArr)) {
            this.matchStat = -2;
            return null;
        }
        int length = this.bp + cArr.length;
        int i4 = length + 1;
        char charAt = charAt(length);
        if (charAt == '\"') {
            int indexOf = indexOf('\"', i4);
            if (indexOf != -1) {
                this.bp = i4;
                if (scanISO8601DateIfMatch(false, indexOf - i4)) {
                    date = this.calendar.getTime();
                    char charAt2 = charAt(indexOf + 1);
                    this.bp = i3;
                    while (charAt2 != ',' && charAt2 != '}') {
                        if (JSONLexerBase.isWhitespace(charAt2)) {
                            indexOf++;
                            charAt2 = charAt(indexOf + 1);
                        } else {
                            this.matchStat = -1;
                            return null;
                        }
                    }
                    this.bp = indexOf + 1;
                    this.ch = charAt2;
                    c2 = charAt2;
                } else {
                    this.bp = i3;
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
                    i4++;
                    charAt = charAt(i4);
                    z = true;
                }
                if (charAt < '0' || charAt > '9') {
                    c2 = charAt;
                    j = 0;
                } else {
                    j = charAt - '0';
                    while (true) {
                        i2 = i4 + 1;
                        c2 = charAt(i4);
                        if (c2 < c5 || c2 > c4) {
                            break;
                        }
                        j = (j * 10) + (c2 - '0');
                        i4 = i2;
                        c4 = '9';
                        c5 = '0';
                    }
                    if (c2 == ',' || c2 == '}') {
                        this.bp = i2 - 1;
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
        if (c2 == ',') {
            int i5 = this.bp + 1;
            this.bp = i5;
            this.ch = charAt(i5);
            this.matchStat = 3;
            this.token = 16;
            return date;
        }
        int i6 = this.bp + 1;
        this.bp = i6;
        char charAt3 = charAt(i6);
        if (charAt3 == ',') {
            this.token = 16;
            int i7 = this.bp + 1;
            this.bp = i7;
            this.ch = charAt(i7);
        } else if (charAt3 == ']') {
            this.token = 15;
            int i8 = this.bp + 1;
            this.bp = i8;
            this.ch = charAt(i8);
        } else if (charAt3 == '}') {
            this.token = 13;
            int i9 = this.bp + 1;
            this.bp = i9;
            this.ch = charAt(i9);
        } else if (charAt3 == 26) {
            this.token = 20;
        } else {
            this.bp = i3;
            this.ch = c3;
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
        r14.bp = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x009d, code lost:
        if (r3 != ',') goto L_0x00b3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x009f, code lost:
        r0 = r14.bp + 1;
        r14.bp = r0;
        r14.ch = charAt(r0);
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
        r14.bp = r11;
        r3 = r14.bp + 1;
        r14.bp = r3;
        r3 = charAt(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00c0, code lost:
        if (r3 != ',') goto L_0x00d0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00c2, code lost:
        r14.token = 16;
        r0 = r14.bp + 1;
        r14.bp = r0;
        r14.ch = charAt(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00d2, code lost:
        if (r3 != ']') goto L_0x00e4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00d4, code lost:
        r14.token = 15;
        r0 = r14.bp + 1;
        r14.bp = r0;
        r14.ch = charAt(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00e4, code lost:
        if (r3 != '}') goto L_0x00f6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00e6, code lost:
        r14.token = 13;
        r0 = r14.bp + 1;
        r14.bp = r0;
        r14.ch = charAt(r0);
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
        r3 = r14.bp + 1;
        r14.bp = r3;
        r3 = charAt(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0112, code lost:
        r14.bp = r1;
        r14.ch = r2;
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
        int i2;
        this.matchStat = 0;
        int i3 = this.bp;
        char c2 = this.ch;
        while (!charArrayCompare(this.text, this.bp, cArr)) {
            if (JSONLexerBase.isWhitespace(this.ch)) {
                next();
                while (JSONLexerBase.isWhitespace(this.ch)) {
                    next();
                }
            } else {
                this.matchStat = -2;
                return stringDefaultValue();
            }
        }
        int length = this.bp + cArr.length;
        int i4 = length + 1;
        char charAt = charAt(length);
        if (charAt != '\"') {
            int i5 = i4;
            int i6 = 0;
            while (JSONLexerBase.isWhitespace(charAt)) {
                i6++;
                i5++;
                charAt = charAt(i5);
            }
            if (charAt != '\"') {
                this.matchStat = -1;
                return stringDefaultValue();
            }
            i2 = i6;
            i4 = i5;
        } else {
            i2 = 0;
        }
        int indexOf = indexOf('\"', i4);
        if (indexOf != -1) {
            String subString = subString(i4, indexOf - i4);
            if (subString.indexOf(92) != -1) {
                while (true) {
                    int i7 = 0;
                    for (int i8 = indexOf - 1; i8 >= 0 && charAt(i8) == '\\'; i8--) {
                        i7++;
                    }
                    if (i7 % 2 == 0) {
                        break;
                    }
                    indexOf = indexOf('\"', indexOf + 1);
                }
                int i9 = this.bp;
                int length2 = indexOf - (((cArr.length + i9) + 1) + i2);
                subString = JSONLexerBase.readString(sub_chars(i9 + cArr.length + 1 + i2, length2), length2);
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
            this.bp = indexOf + 1;
            this.ch = charAt2;
            if (charAt2 == ',') {
                int i10 = this.bp + 1;
                this.bp = i10;
                this.ch = charAt(i10);
                this.matchStat = 3;
                return subString;
            }
            int i11 = this.bp + 1;
            this.bp = i11;
            char charAt3 = charAt(i11);
            if (charAt3 == ',') {
                this.token = 16;
                int i12 = this.bp + 1;
                this.bp = i12;
                this.ch = charAt(i12);
            } else if (charAt3 == ']') {
                this.token = 15;
                int i13 = this.bp + 1;
                this.bp = i13;
                this.ch = charAt(i13);
            } else if (charAt3 == '}') {
                this.token = 13;
                int i14 = this.bp + 1;
                this.bp = i14;
                this.ch = charAt(i14);
            } else if (charAt3 == 26) {
                this.token = 20;
            } else {
                this.bp = i3;
                this.ch = c2;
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
        while (!charArrayCompare(this.text, this.bp, cArr)) {
            if (JSONLexerBase.isWhitespace(this.ch)) {
                next();
                while (JSONLexerBase.isWhitespace(this.ch)) {
                    next();
                }
            } else {
                this.matchStat = -2;
                return 0L;
            }
        }
        int length = this.bp + cArr.length;
        int i2 = length + 1;
        char charAt = charAt(length);
        if (charAt != '\"') {
            while (JSONLexerBase.isWhitespace(charAt)) {
                i2++;
                charAt = charAt(i2);
            }
            if (charAt != '\"') {
                this.matchStat = -1;
                return 0L;
            }
        }
        long j = -3750763034362895579L;
        while (true) {
            int i3 = i2 + 1;
            char charAt2 = charAt(i2);
            if (charAt2 == '\"') {
                this.bp = i3;
                char charAt3 = charAt(this.bp);
                this.ch = charAt3;
                while (charAt3 != ',') {
                    if (charAt3 == '}') {
                        next();
                        skipWhitespace();
                        char current = getCurrent();
                        if (current == ',') {
                            this.token = 16;
                            int i4 = this.bp + 1;
                            this.bp = i4;
                            this.ch = charAt(i4);
                        } else if (current == ']') {
                            this.token = 15;
                            int i5 = this.bp + 1;
                            this.bp = i5;
                            this.ch = charAt(i5);
                        } else if (current == '}') {
                            this.token = 13;
                            int i6 = this.bp + 1;
                            this.bp = i6;
                            this.ch = charAt(i6);
                        } else if (current == 26) {
                            this.token = 20;
                        } else {
                            this.matchStat = -1;
                            return 0L;
                        }
                        this.matchStat = 4;
                        return j;
                    } else if (JSONLexerBase.isWhitespace(charAt3)) {
                        int i7 = this.bp + 1;
                        this.bp = i7;
                        charAt3 = charAt(i7);
                    } else {
                        this.matchStat = -1;
                        return 0L;
                    }
                }
                int i8 = this.bp + 1;
                this.bp = i8;
                this.ch = charAt(i8);
                this.matchStat = 3;
                return j;
            } else if (i3 > this.len) {
                this.matchStat = -1;
                return 0L;
            } else {
                j = (j ^ charAt2) * 1099511628211L;
                i2 = i3;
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
        r16.bp = r2;
        r16.ch = charAt(r16.bp);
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
    public long scanLong(char c2) {
        int i2;
        char charAt;
        boolean z = false;
        this.matchStat = 0;
        int i3 = this.bp;
        int i4 = i3 + 1;
        char charAt2 = charAt(i3);
        boolean z2 = charAt2 == '\"';
        if (z2) {
            i4++;
            charAt2 = charAt(i4);
        }
        boolean z3 = charAt2 == '-';
        if (z3) {
            i4++;
            charAt2 = charAt(i4);
        }
        char c3 = '0';
        if (charAt2 < '0' || charAt2 > '9') {
            if (charAt2 == 'n') {
                int i5 = i4 + 1;
                if (charAt(i4) == 'u') {
                    int i6 = i5 + 1;
                    if (charAt(i5) == 'l') {
                        int i7 = i6 + 1;
                        if (charAt(i6) == 'l') {
                            this.matchStat = 5;
                            int i8 = i7 + 1;
                            char charAt3 = charAt(i7);
                            if (z2 && charAt3 == '\"') {
                                i8++;
                                charAt3 = charAt(i8);
                            }
                            while (charAt3 != ',') {
                                if (charAt3 == ']') {
                                    this.bp = i8;
                                    this.ch = charAt(this.bp);
                                    this.matchStat = 5;
                                    this.token = 15;
                                    return 0L;
                                } else if (JSONLexerBase.isWhitespace(charAt3)) {
                                    i8++;
                                    charAt3 = charAt(i8);
                                } else {
                                    this.matchStat = -1;
                                    return 0L;
                                }
                            }
                            this.bp = i8;
                            this.ch = charAt(this.bp);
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
            i2 = i4 + 1;
            charAt = charAt(i4);
            if (charAt < c3 || charAt > '9') {
                break;
            }
            j = (j * 10) + (charAt - '0');
            i4 = i2;
            c3 = '0';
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
            i2++;
            charAt = charAt(i2);
        }
        if (j >= 0 || (j == Long.MIN_VALUE && z3)) {
            z = true;
        }
        if (!z) {
            this.matchStat = -1;
            return 0L;
        }
        while (charAt != c2) {
            if (JSONLexerBase.isWhitespace(charAt)) {
                i2++;
                charAt = charAt(i2);
            } else {
                this.matchStat = -1;
                return j;
            }
        }
        this.bp = i2;
        this.ch = charAt(this.bp);
        this.matchStat = 3;
        this.token = 16;
        return z3 ? -j : j;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public String scanTypeName(SymbolTable symbolTable) {
        int indexOf;
        if (!this.text.startsWith("\"@type\":\"", this.bp) || (indexOf = this.text.indexOf(34, this.bp + 9)) == -1) {
            return null;
        }
        this.bp += 9;
        int i2 = 0;
        for (int i3 = this.bp; i3 < indexOf; i3++) {
            i2 = (i2 * 31) + this.text.charAt(i3);
        }
        int i4 = this.bp;
        String addSymbol = addSymbol(i4, indexOf - i4, i2, symbolTable);
        char charAt = this.text.charAt(indexOf + 1);
        if (!(charAt == ',' || charAt == ']')) {
            return null;
        }
        this.bp = indexOf + 2;
        this.ch = this.text.charAt(this.bp);
        return addSymbol;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public boolean seekArrayToItem(int i2) {
        if (i2 >= 0) {
            int i3 = this.token;
            if (i3 == 20) {
                return false;
            }
            if (i3 == 14) {
                int i4 = 0;
                while (true) {
                    boolean z = true;
                    if (i4 < i2) {
                        skipWhitespace();
                        char c2 = this.ch;
                        if (c2 == '\"' || c2 == '\'') {
                            skipString();
                            char c3 = this.ch;
                            if (c3 == ',') {
                                next();
                            } else if (c3 == ']') {
                                next();
                                nextToken(16);
                                return false;
                            } else {
                                throw new JSONException("illegal json.");
                            }
                        } else {
                            if (c2 == '{') {
                                next();
                                this.token = 12;
                                skipObject(false);
                            } else if (c2 == '[') {
                                next();
                                this.token = 14;
                                skipArray(false);
                            } else {
                                int i5 = this.bp + 1;
                                while (true) {
                                    if (i5 >= this.text.length()) {
                                        z = false;
                                        break;
                                    }
                                    char charAt = this.text.charAt(i5);
                                    if (charAt == ',') {
                                        this.bp = i5 + 1;
                                        this.ch = charAt(this.bp);
                                        break;
                                    } else if (charAt == ']') {
                                        this.bp = i5 + 1;
                                        this.ch = charAt(this.bp);
                                        nextToken();
                                        return false;
                                    } else {
                                        i5++;
                                    }
                                }
                                if (!z) {
                                    throw new JSONException("illegal json.");
                                }
                            }
                            int i6 = this.token;
                            if (i6 != 16) {
                                if (i6 == 15) {
                                    return false;
                                }
                                throw new UnsupportedOperationException();
                            }
                        }
                        i4++;
                    } else {
                        nextToken();
                        return true;
                    }
                }
            } else {
                throw new UnsupportedOperationException();
            }
        } else {
            throw new IllegalArgumentException("index must > 0, but " + i2);
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public int seekObjectToField(long j, boolean z) {
        int i2 = this.token;
        if (i2 == 20) {
            return -1;
        }
        if (i2 == 13 || i2 == 15) {
            nextToken();
            return -1;
        } else if (i2 == 12 || i2 == 16) {
            while (true) {
                char c2 = this.ch;
                if (c2 == '}') {
                    next();
                    nextToken();
                    return -1;
                }
                char c3 = JSONLexer.EOI;
                if (c2 == 26) {
                    return -1;
                }
                if (c2 != '\"') {
                    skipWhitespace();
                }
                if (this.ch == '\"') {
                    long j2 = -3750763034362895579L;
                    int i3 = this.bp + 1;
                    while (true) {
                        if (i3 >= this.text.length()) {
                            break;
                        }
                        char charAt = this.text.charAt(i3);
                        if (charAt == '\\') {
                            i3++;
                            if (i3 != this.text.length()) {
                                charAt = this.text.charAt(i3);
                            } else {
                                throw new JSONException("unclosed str, " + info());
                            }
                        }
                        if (charAt == '\"') {
                            this.bp = i3 + 1;
                            this.ch = this.bp >= this.text.length() ? JSONLexer.EOI : this.text.charAt(this.bp);
                        } else {
                            j2 = (j2 ^ charAt) * 1099511628211L;
                            i3++;
                        }
                    }
                    if (j2 == j) {
                        if (this.ch != ':') {
                            skipWhitespace();
                        }
                        if (this.ch != ':') {
                            return 3;
                        }
                        int i4 = this.bp + 1;
                        this.bp = i4;
                        this.ch = i4 >= this.text.length() ? JSONLexer.EOI : this.text.charAt(i4);
                        char c4 = this.ch;
                        if (c4 == ',') {
                            int i5 = this.bp + 1;
                            this.bp = i5;
                            if (i5 < this.text.length()) {
                                c3 = this.text.charAt(i5);
                            }
                            this.ch = c3;
                            this.token = 16;
                            return 3;
                        } else if (c4 == ']') {
                            int i6 = this.bp + 1;
                            this.bp = i6;
                            if (i6 < this.text.length()) {
                                c3 = this.text.charAt(i6);
                            }
                            this.ch = c3;
                            this.token = 15;
                            return 3;
                        } else if (c4 == '}') {
                            int i7 = this.bp + 1;
                            this.bp = i7;
                            if (i7 < this.text.length()) {
                                c3 = this.text.charAt(i7);
                            }
                            this.ch = c3;
                            this.token = 13;
                            return 3;
                        } else if (c4 < '0' || c4 > '9') {
                            nextToken(2);
                            return 3;
                        } else {
                            this.sp = 0;
                            this.pos = this.bp;
                            scanNumber();
                            return 3;
                        }
                    } else {
                        if (this.ch != ':') {
                            skipWhitespace();
                        }
                        if (this.ch == ':') {
                            int i8 = this.bp + 1;
                            this.bp = i8;
                            this.ch = i8 >= this.text.length() ? JSONLexer.EOI : this.text.charAt(i8);
                            char c5 = this.ch;
                            if (!(c5 == '\"' || c5 == '\'' || c5 == '{' || c5 == '[' || c5 == '0' || c5 == '1' || c5 == '2' || c5 == '3' || c5 == '4' || c5 == '5' || c5 == '6' || c5 == '7' || c5 == '8' || c5 == '9' || c5 == '+' || c5 == '-')) {
                                skipWhitespace();
                            }
                            char c6 = this.ch;
                            if (c6 == '-' || c6 == '+' || (c6 >= '0' && c6 <= '9')) {
                                next();
                                while (true) {
                                    char c7 = this.ch;
                                    if (c7 < '0' || c7 > '9') {
                                        break;
                                    }
                                    next();
                                }
                                if (this.ch == '.') {
                                    next();
                                    while (true) {
                                        char c8 = this.ch;
                                        if (c8 < '0' || c8 > '9') {
                                            break;
                                        }
                                        next();
                                    }
                                }
                                char c9 = this.ch;
                                if (c9 == 'E' || c9 == 'e') {
                                    next();
                                    char c10 = this.ch;
                                    if (c10 == '-' || c10 == '+') {
                                        next();
                                    }
                                    while (true) {
                                        char c11 = this.ch;
                                        if (c11 < '0' || c11 > '9') {
                                            break;
                                        }
                                        next();
                                    }
                                }
                                if (this.ch != ',') {
                                    skipWhitespace();
                                }
                                if (this.ch == ',') {
                                    next();
                                }
                            } else {
                                char c12 = this.ch;
                                if (c12 == '\"') {
                                    skipString();
                                    char c13 = this.ch;
                                    if (!(c13 == ',' || c13 == '}')) {
                                        skipWhitespace();
                                    }
                                    if (this.ch == ',') {
                                        next();
                                    }
                                } else if (c12 == 't') {
                                    next();
                                    if (this.ch == 'r') {
                                        next();
                                        if (this.ch == 'u') {
                                            next();
                                            if (this.ch == 'e') {
                                                next();
                                            }
                                        }
                                    }
                                    char c14 = this.ch;
                                    if (!(c14 == ',' || c14 == '}')) {
                                        skipWhitespace();
                                    }
                                    if (this.ch == ',') {
                                        next();
                                    }
                                } else if (c12 == 'n') {
                                    next();
                                    if (this.ch == 'u') {
                                        next();
                                        if (this.ch == 'l') {
                                            next();
                                            if (this.ch == 'l') {
                                                next();
                                            }
                                        }
                                    }
                                    char c15 = this.ch;
                                    if (!(c15 == ',' || c15 == '}')) {
                                        skipWhitespace();
                                    }
                                    if (this.ch == ',') {
                                        next();
                                    }
                                } else if (c12 == 'f') {
                                    next();
                                    if (this.ch == 'a') {
                                        next();
                                        if (this.ch == 'l') {
                                            next();
                                            if (this.ch == 's') {
                                                next();
                                                if (this.ch == 'e') {
                                                    next();
                                                }
                                            }
                                        }
                                    }
                                    char c16 = this.ch;
                                    if (!(c16 == ',' || c16 == '}')) {
                                        skipWhitespace();
                                    }
                                    if (this.ch == ',') {
                                        next();
                                    }
                                } else if (c12 == '{') {
                                    int i9 = this.bp + 1;
                                    this.bp = i9;
                                    if (i9 < this.text.length()) {
                                        c3 = this.text.charAt(i9);
                                    }
                                    this.ch = c3;
                                    if (z) {
                                        this.token = 12;
                                        return 1;
                                    }
                                    skipObject(false);
                                    if (this.token == 13) {
                                        return -1;
                                    }
                                } else if (c12 == '[') {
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
            throw new UnsupportedOperationException(JSONToken.name(i2));
        }
    }

    public void setTime(char c2, char c3, char c4, char c5, char c6, char c7) {
        this.calendar.set(11, ((c2 - '0') * 10) + (c3 - '0'));
        this.calendar.set(12, ((c4 - '0') * 10) + (c5 - '0'));
        this.calendar.set(13, ((c6 - '0') * 10) + (c7 - '0'));
    }

    public void setTimeZone(char c2, char c3, char c4) {
        setTimeZone(c2, c3, c4, '0', '0');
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
        if (this.ch == '\"') {
            int i2 = this.bp;
            while (true) {
                i2++;
                if (i2 < this.text.length()) {
                    char charAt = this.text.charAt(i2);
                    if (charAt == '\\') {
                        if (i2 < this.len - 1) {
                            i2++;
                        }
                    } else if (charAt == '\"') {
                        String str = this.text;
                        int i3 = i2 + 1;
                        this.bp = i3;
                        this.ch = str.charAt(i3);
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
            return subString(this.np + 1, this.sp);
        }
        return new String(this.sbuf, 0, this.sp);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final String subString(int i2, int i3) {
        if (!ASMUtils.IS_ANDROID) {
            return this.text.substring(i2, i3 + i2);
        }
        char[] cArr = this.sbuf;
        if (i3 < cArr.length) {
            this.text.getChars(i2, i2 + i3, cArr, 0);
            return new String(this.sbuf, 0, i3);
        }
        char[] cArr2 = new char[i3];
        this.text.getChars(i2, i3 + i2, cArr2, 0);
        return new String(cArr2);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final char[] sub_chars(int i2, int i3) {
        if (ASMUtils.IS_ANDROID) {
            char[] cArr = this.sbuf;
            if (i3 < cArr.length) {
                this.text.getChars(i2, i3 + i2, cArr, 0);
                return this.sbuf;
            }
        }
        char[] cArr2 = new char[i3];
        this.text.getChars(i2, i3 + i2, cArr2, 0);
        return cArr2;
    }

    public JSONScanner(String str, int i2) {
        super(i2);
        this.text = str;
        this.len = this.text.length();
        this.bp = -1;
        next();
        if (this.ch == 65279) {
            next();
        }
    }

    public boolean scanISO8601DateIfMatch(boolean z) {
        return scanISO8601DateIfMatch(z, this.len - this.bp);
    }

    public void setTimeZone(char c2, char c3, char c4, char c5, char c6) {
        int i2 = ((((c3 - '0') * 10) + (c4 - '0')) * TimeUtils.SECONDS_PER_HOUR * 1000) + ((((c5 - '0') * 10) + (c6 - '0')) * 60 * 1000);
        if (c2 == '-') {
            i2 = -i2;
        }
        if (this.calendar.getTimeZone().getRawOffset() != i2) {
            this.calendar.setTimeZone(new SimpleTimeZone(i2, Integer.toString(i2)));
        }
    }

    public final void skipArray(boolean z) {
        int i2 = this.bp;
        boolean z2 = false;
        int i3 = 0;
        while (i2 < this.text.length()) {
            char charAt = this.text.charAt(i2);
            if (charAt == '\\') {
                if (i2 < this.len - 1) {
                    i2++;
                } else {
                    this.ch = charAt;
                    this.bp = i2;
                    throw new JSONException("illegal str, " + info());
                }
            } else if (charAt == '\"') {
                z2 = !z2;
            } else if (charAt != '[') {
                char c2 = JSONLexer.EOI;
                if (charAt == '{' && z) {
                    int i4 = this.bp + 1;
                    this.bp = i4;
                    if (i4 < this.text.length()) {
                        c2 = this.text.charAt(i4);
                    }
                    this.ch = c2;
                    skipObject(z);
                } else if (charAt == ']' && !z2 && i3 - 1 == -1) {
                    this.bp = i2 + 1;
                    if (this.bp == this.text.length()) {
                        this.ch = JSONLexer.EOI;
                        this.token = 20;
                        return;
                    }
                    this.ch = this.text.charAt(this.bp);
                    nextToken(16);
                    return;
                }
            } else if (!z2) {
                i3++;
            }
            i2++;
        }
        if (i2 == this.text.length()) {
            throw new JSONException("illegal str, " + info());
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final void skipObject(boolean z) {
        int i2 = this.bp;
        boolean z2 = false;
        int i3 = 0;
        while (i2 < this.text.length()) {
            char charAt = this.text.charAt(i2);
            if (charAt == '\\') {
                if (i2 < this.len - 1) {
                    i2++;
                } else {
                    this.ch = charAt;
                    this.bp = i2;
                    throw new JSONException("illegal str, " + info());
                }
            } else if (charAt == '\"') {
                z2 = !z2;
            } else if (charAt == '{') {
                if (!z2) {
                    i3++;
                }
            } else if (charAt == '}' && !z2 && i3 - 1 == -1) {
                this.bp = i2 + 1;
                int i4 = this.bp;
                int length = this.text.length();
                char c2 = JSONLexer.EOI;
                if (i4 == length) {
                    this.ch = JSONLexer.EOI;
                    this.token = 20;
                    return;
                }
                this.ch = this.text.charAt(this.bp);
                char c3 = this.ch;
                if (c3 == ',') {
                    this.token = 16;
                    int i5 = this.bp + 1;
                    this.bp = i5;
                    if (i5 < this.text.length()) {
                        c2 = this.text.charAt(i5);
                    }
                    this.ch = c2;
                    return;
                } else if (c3 == '}') {
                    this.token = 13;
                    next();
                    return;
                } else if (c3 == ']') {
                    this.token = 15;
                    next();
                    return;
                } else {
                    nextToken(16);
                    return;
                }
            }
            i2++;
        }
        for (int i6 = 0; i6 < this.bp; i6++) {
            if (i6 < this.text.length() && this.text.charAt(i6) == ' ') {
                i2++;
            }
        }
        if (i2 == this.text.length()) {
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
        return charArrayCompare(this.text, this.bp, cArr);
    }

    public JSONScanner(char[] cArr, int i2) {
        this(cArr, i2, JSON.DEFAULT_PARSER_FEATURE);
    }

    public JSONScanner(char[] cArr, int i2, int i3) {
        this(new String(cArr, 0, i2), i3);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public String[] scanFieldStringArray(char[] cArr, int i2, SymbolTable symbolTable) {
        char c2;
        int i3;
        int i4 = this.bp;
        char c3 = this.ch;
        while (JSONLexerBase.isWhitespace(this.ch)) {
            next();
        }
        if (cArr != null) {
            this.matchStat = 0;
            if (!charArrayCompare(cArr)) {
                this.matchStat = -2;
                return null;
            }
            int length = this.bp + cArr.length;
            int i5 = length + 1;
            char charAt = this.text.charAt(length);
            while (JSONLexerBase.isWhitespace(charAt)) {
                i5++;
                charAt = this.text.charAt(i5);
            }
            if (charAt == ':') {
                i3 = i5 + 1;
                c2 = this.text.charAt(i5);
                while (JSONLexerBase.isWhitespace(c2)) {
                    i3++;
                    c2 = this.text.charAt(i3);
                }
            } else {
                this.matchStat = -1;
                return null;
            }
        } else {
            i3 = this.bp + 1;
            c2 = this.ch;
        }
        if (c2 == '[') {
            this.bp = i3;
            this.ch = this.text.charAt(this.bp);
            String[] strArr = i2 >= 0 ? new String[i2] : new String[4];
            int i6 = 0;
            while (true) {
                if (JSONLexerBase.isWhitespace(this.ch)) {
                    next();
                } else if (this.ch != '\"') {
                    this.bp = i4;
                    this.ch = c3;
                    this.matchStat = -1;
                    return null;
                } else {
                    String scanSymbol = scanSymbol(symbolTable, '\"');
                    if (i6 == strArr.length) {
                        String[] strArr2 = new String[strArr.length + (strArr.length >> 1) + 1];
                        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
                        strArr = strArr2;
                    }
                    int i7 = i6 + 1;
                    strArr[i6] = scanSymbol;
                    while (JSONLexerBase.isWhitespace(this.ch)) {
                        next();
                    }
                    if (this.ch == ',') {
                        next();
                        i6 = i7;
                    } else {
                        if (strArr.length != i7) {
                            String[] strArr3 = new String[i7];
                            System.arraycopy(strArr, 0, strArr3, 0, i7);
                            strArr = strArr3;
                        }
                        while (JSONLexerBase.isWhitespace(this.ch)) {
                            next();
                        }
                        if (this.ch == ']') {
                            next();
                            return strArr;
                        }
                        this.bp = i4;
                        this.ch = c3;
                        this.matchStat = -1;
                        return null;
                    }
                }
            }
        } else if (c2 != 'n' || !this.text.startsWith("ull", this.bp + 1)) {
            this.matchStat = -1;
            return null;
        } else {
            this.bp += 4;
            this.ch = this.text.charAt(this.bp);
            return null;
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public int seekObjectToField(long[] jArr) {
        int i2 = this.token;
        if (i2 == 12 || i2 == 16) {
            while (true) {
                char c2 = this.ch;
                if (c2 == '}') {
                    next();
                    nextToken();
                    this.matchStat = -1;
                    return -1;
                }
                char c3 = JSONLexer.EOI;
                if (c2 == 26) {
                    this.matchStat = -1;
                    return -1;
                }
                if (c2 != '\"') {
                    skipWhitespace();
                }
                if (this.ch == '\"') {
                    long j = -3750763034362895579L;
                    int i3 = this.bp;
                    while (true) {
                        i3++;
                        if (i3 >= this.text.length()) {
                            break;
                        }
                        char charAt = this.text.charAt(i3);
                        if (charAt == '\\') {
                            i3++;
                            if (i3 != this.text.length()) {
                                charAt = this.text.charAt(i3);
                            } else {
                                throw new JSONException("unclosed str, " + info());
                            }
                        }
                        if (charAt == '\"') {
                            this.bp = i3 + 1;
                            this.ch = this.bp >= this.text.length() ? JSONLexer.EOI : this.text.charAt(this.bp);
                        } else {
                            j = (j ^ charAt) * 1099511628211L;
                        }
                    }
                    int i4 = 0;
                    while (true) {
                        if (i4 >= jArr.length) {
                            i4 = -1;
                            break;
                        } else if (j == jArr[i4]) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    if (i4 != -1) {
                        if (this.ch != ':') {
                            skipWhitespace();
                        }
                        if (this.ch == ':') {
                            int i5 = this.bp + 1;
                            this.bp = i5;
                            this.ch = i5 >= this.text.length() ? JSONLexer.EOI : this.text.charAt(i5);
                            char c4 = this.ch;
                            if (c4 == ',') {
                                int i6 = this.bp + 1;
                                this.bp = i6;
                                if (i6 < this.text.length()) {
                                    c3 = this.text.charAt(i6);
                                }
                                this.ch = c3;
                                this.token = 16;
                            } else if (c4 == ']') {
                                int i7 = this.bp + 1;
                                this.bp = i7;
                                if (i7 < this.text.length()) {
                                    c3 = this.text.charAt(i7);
                                }
                                this.ch = c3;
                                this.token = 15;
                            } else if (c4 == '}') {
                                int i8 = this.bp + 1;
                                this.bp = i8;
                                if (i8 < this.text.length()) {
                                    c3 = this.text.charAt(i8);
                                }
                                this.ch = c3;
                                this.token = 13;
                            } else if (c4 < '0' || c4 > '9') {
                                nextToken(2);
                            } else {
                                this.sp = 0;
                                this.pos = this.bp;
                                scanNumber();
                            }
                        }
                        this.matchStat = 3;
                        return i4;
                    }
                    if (this.ch != ':') {
                        skipWhitespace();
                    }
                    if (this.ch == ':') {
                        int i9 = this.bp + 1;
                        this.bp = i9;
                        this.ch = i9 >= this.text.length() ? JSONLexer.EOI : this.text.charAt(i9);
                        char c5 = this.ch;
                        if (!(c5 == '\"' || c5 == '\'' || c5 == '{' || c5 == '[' || c5 == '0' || c5 == '1' || c5 == '2' || c5 == '3' || c5 == '4' || c5 == '5' || c5 == '6' || c5 == '7' || c5 == '8' || c5 == '9' || c5 == '+' || c5 == '-')) {
                            skipWhitespace();
                        }
                        char c6 = this.ch;
                        if (c6 == '-' || c6 == '+' || (c6 >= '0' && c6 <= '9')) {
                            next();
                            while (true) {
                                char c7 = this.ch;
                                if (c7 < '0' || c7 > '9') {
                                    break;
                                }
                                next();
                            }
                            if (this.ch == '.') {
                                next();
                                while (true) {
                                    char c8 = this.ch;
                                    if (c8 < '0' || c8 > '9') {
                                        break;
                                    }
                                    next();
                                }
                            }
                            char c9 = this.ch;
                            if (c9 == 'E' || c9 == 'e') {
                                next();
                                char c10 = this.ch;
                                if (c10 == '-' || c10 == '+') {
                                    next();
                                }
                                while (true) {
                                    char c11 = this.ch;
                                    if (c11 < '0' || c11 > '9') {
                                        break;
                                    }
                                    next();
                                }
                            }
                            if (this.ch != ',') {
                                skipWhitespace();
                            }
                            if (this.ch == ',') {
                                next();
                            }
                        } else {
                            char c12 = this.ch;
                            if (c12 == '\"') {
                                skipString();
                                char c13 = this.ch;
                                if (!(c13 == ',' || c13 == '}')) {
                                    skipWhitespace();
                                }
                                if (this.ch == ',') {
                                    next();
                                }
                            } else if (c12 == '{') {
                                int i10 = this.bp + 1;
                                this.bp = i10;
                                if (i10 < this.text.length()) {
                                    c3 = this.text.charAt(i10);
                                }
                                this.ch = c3;
                                skipObject(false);
                            } else if (c12 == '[') {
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
