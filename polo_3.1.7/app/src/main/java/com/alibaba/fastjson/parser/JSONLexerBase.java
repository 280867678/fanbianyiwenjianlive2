package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.tencent.qcloud.core.util.IOUtils;
import java.io.Closeable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;

/* loaded from: classes.dex */
public abstract class JSONLexerBase implements JSONLexer, Closeable {
    public static final int INT_MULTMIN_RADIX_TEN = -214748364;
    public static final long MULTMIN_RADIX_TEN = -922337203685477580L;
    public int bp;
    public char ch;
    public int eofPos;
    public int features;
    public boolean hasSpecial;
    public int np;
    public int pos;
    public char[] sbuf;
    public int sp;
    public String stringDefaultValue;
    public int token;
    public static final ThreadLocal<char[]> SBUF_LOCAL = new ThreadLocal<>();
    public static final char[] typeFieldName = ("\"" + JSON.DEFAULT_TYPE_KEY + "\":\"").toCharArray();
    public static final int[] digits = new int[103];
    public Calendar calendar = null;
    public TimeZone timeZone = JSON.defaultTimeZone;
    public Locale locale = JSON.defaultLocale;
    public int matchStat = 0;
    public int nanos = 0;

    static {
        for (int i2 = 48; i2 <= 57; i2++) {
            digits[i2] = i2 - 48;
        }
        for (int i3 = 97; i3 <= 102; i3++) {
            digits[i3] = (i3 - 97) + 10;
        }
        for (int i4 = 65; i4 <= 70; i4++) {
            digits[i4] = (i4 - 65) + 10;
        }
    }

    public JSONLexerBase(int i2) {
        this.stringDefaultValue = null;
        this.features = i2;
        if ((i2 & Feature.InitStringFieldAsEmpty.mask) != 0) {
            this.stringDefaultValue = "";
        }
        this.sbuf = SBUF_LOCAL.get();
        if (this.sbuf == null) {
            this.sbuf = new char[512];
        }
    }

    public static boolean isWhitespace(char c2) {
        return c2 <= ' ' && (c2 == ' ' || c2 == '\n' || c2 == '\r' || c2 == '\t' || c2 == '\f' || c2 == '\b');
    }

    public static String readString(char[] cArr, int i2) {
        char[] cArr2 = new char[i2];
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            char c2 = cArr[i3];
            if (c2 != '\\') {
                i4++;
                cArr2[i4] = c2;
            } else {
                i3++;
                char c3 = cArr[i3];
                if (c3 == '\"') {
                    i4++;
                    cArr2[i4] = '\"';
                } else if (c3 != '\'') {
                    if (c3 != 'F') {
                        if (c3 == '\\') {
                            i4++;
                            cArr2[i4] = IOUtils.DIR_SEPARATOR_WINDOWS;
                        } else if (c3 == 'b') {
                            i4++;
                            cArr2[i4] = '\b';
                        } else if (c3 != 'f') {
                            if (c3 == 'n') {
                                i4++;
                                cArr2[i4] = '\n';
                            } else if (c3 == 'r') {
                                i4++;
                                cArr2[i4] = '\r';
                            } else if (c3 != 'x') {
                                switch (c3) {
                                    case '/':
                                        i4++;
                                        cArr2[i4] = IOUtils.DIR_SEPARATOR_UNIX;
                                        break;
                                    case '0':
                                        i4++;
                                        cArr2[i4] = 0;
                                        break;
                                    case '1':
                                        i4++;
                                        cArr2[i4] = 1;
                                        break;
                                    case '2':
                                        i4++;
                                        cArr2[i4] = 2;
                                        break;
                                    case '3':
                                        i4++;
                                        cArr2[i4] = 3;
                                        break;
                                    case '4':
                                        i4++;
                                        cArr2[i4] = 4;
                                        break;
                                    case '5':
                                        i4++;
                                        cArr2[i4] = 5;
                                        break;
                                    case '6':
                                        i4++;
                                        cArr2[i4] = 6;
                                        break;
                                    case '7':
                                        i4++;
                                        cArr2[i4] = 7;
                                        break;
                                    default:
                                        switch (c3) {
                                            case 't':
                                                i4++;
                                                cArr2[i4] = '\t';
                                                break;
                                            case 'u':
                                                i4++;
                                                int i5 = i3 + 1;
                                                int i6 = i5 + 1;
                                                int i7 = i6 + 1;
                                                i3 = i7 + 1;
                                                cArr2[i4] = (char) Integer.parseInt(new String(new char[]{cArr[i5], cArr[i6], cArr[i7], cArr[i3]}), 16);
                                                break;
                                            case 'v':
                                                i4++;
                                                cArr2[i4] = 11;
                                                break;
                                            default:
                                                throw new JSONException("unclosed.str.lit");
                                        }
                                }
                            } else {
                                i4++;
                                int[] iArr = digits;
                                int i8 = i3 + 1;
                                i3 = i8 + 1;
                                cArr2[i4] = (char) ((iArr[cArr[i8]] * 16) + iArr[cArr[i3]]);
                            }
                        }
                    }
                    i4++;
                    cArr2[i4] = '\f';
                } else {
                    i4++;
                    cArr2[i4] = '\'';
                }
            }
            i3++;
        }
        return new String(cArr2, 0, i4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x014e, code lost:
        throw new com.alibaba.fastjson.JSONException("invalid escape character \\x" + r1 + r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void scanStringSingleQuote() {
        /*
            Method dump skipped, instructions count: 442
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexerBase.scanStringSingleQuote():void");
    }

    public abstract String addSymbol(int i2, int i3, int i4, SymbolTable symbolTable);

    public abstract void arrayCopy(int i2, char[] cArr, int i3, int i4);

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public abstract byte[] bytesValue();

    public abstract boolean charArrayCompare(char[] cArr);

    public abstract char charAt(int i2);

    @Override // com.alibaba.fastjson.parser.JSONLexer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        char[] cArr = this.sbuf;
        if (cArr.length <= 8192) {
            SBUF_LOCAL.set(cArr);
        }
        this.sbuf = null;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public void config(Feature feature, boolean z) {
        this.features = Feature.config(this.features, feature, z);
        if ((this.features & Feature.InitStringFieldAsEmpty.mask) != 0) {
            this.stringDefaultValue = "";
        }
    }

    public abstract void copyTo(int i2, int i3, char[] cArr);

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final Number decimalValue(boolean z) {
        char charAt = charAt((this.np + this.sp) - 1);
        try {
            if (charAt == 'F') {
                return Float.valueOf(Float.parseFloat(numberString()));
            }
            if (charAt == 'D') {
                return Double.valueOf(Double.parseDouble(numberString()));
            }
            if (z) {
                return decimalValue();
            }
            return Double.valueOf(doubleValue());
        } catch (NumberFormatException e2) {
            throw new JSONException(e2.getMessage() + ", " + info());
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public abstract BigDecimal decimalValue();

    public double doubleValue() {
        return Double.parseDouble(numberString());
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public float floatValue() {
        char charAt;
        String numberString = numberString();
        float parseFloat = Float.parseFloat(numberString);
        if ((parseFloat != 0.0f && parseFloat != Float.POSITIVE_INFINITY) || (charAt = numberString.charAt(0)) <= '0' || charAt > '9') {
            return parseFloat;
        }
        throw new JSONException("float overflow : " + numberString);
    }

    public Calendar getCalendar() {
        return this.calendar;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final char getCurrent() {
        return this.ch;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public int getFeatures() {
        return this.features;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public Locale getLocale() {
        return this.locale;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public TimeZone getTimeZone() {
        return this.timeZone;
    }

    public abstract int indexOf(char c2, int i2);

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public String info() {
        return "";
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final int intValue() {
        int i2;
        boolean z;
        int i3 = 0;
        if (this.np == -1) {
            this.np = 0;
        }
        int i4 = this.np;
        int i5 = this.sp + i4;
        if (charAt(i4) == '-') {
            i4++;
            z = true;
            i2 = Integer.MIN_VALUE;
        } else {
            z = false;
            i2 = -2147483647;
        }
        if (i4 < i5) {
            i4++;
            i3 = -(charAt(i4) - '0');
        }
        while (i4 < i5) {
            int i6 = i4 + 1;
            char charAt = charAt(i4);
            if (charAt == 'L' || charAt == 'S' || charAt == 'B') {
                i4 = i6;
                break;
            }
            int i7 = charAt - '0';
            if (i3 >= -214748364) {
                int i8 = i3 * 10;
                if (i8 >= i2 + i7) {
                    i3 = i8 - i7;
                    i4 = i6;
                } else {
                    throw new NumberFormatException(numberString());
                }
            } else {
                throw new NumberFormatException(numberString());
            }
        }
        if (!z) {
            return -i3;
        }
        if (i4 > this.np + 1) {
            return i3;
        }
        throw new NumberFormatException(numberString());
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final Number integerValue() throws NumberFormatException {
        long j;
        long j2;
        boolean z = false;
        if (this.np == -1) {
            this.np = 0;
        }
        int i2 = this.np;
        int i3 = this.sp + i2;
        char c2 = ' ';
        char charAt = charAt(i3 - 1);
        if (charAt == 'B') {
            i3--;
            c2 = 'B';
        } else if (charAt == 'L') {
            i3--;
            c2 = 'L';
        } else if (charAt == 'S') {
            i3--;
            c2 = 'S';
        }
        if (charAt(this.np) == '-') {
            j = Long.MIN_VALUE;
            i2++;
            z = true;
        } else {
            j = -9223372036854775807L;
        }
        long j3 = -922337203685477580L;
        if (i2 < i3) {
            i2++;
            j2 = -(charAt(i2) - '0');
        } else {
            j2 = 0;
        }
        while (i2 < i3) {
            i2++;
            int charAt2 = charAt(i2) - '0';
            if (j2 < j3) {
                return new BigInteger(numberString(), 10);
            }
            long j4 = j2 * 10;
            long j5 = charAt2;
            if (j4 < j + j5) {
                return new BigInteger(numberString(), 10);
            }
            j2 = j4 - j5;
            j3 = -922337203685477580L;
        }
        if (!z) {
            long j6 = -j2;
            if (j6 > 2147483647L || c2 == 'L') {
                return Long.valueOf(j6);
            }
            if (c2 == 'S') {
                return Short.valueOf((short) j6);
            }
            if (c2 == 'B') {
                return Byte.valueOf((byte) j6);
            }
            return Integer.valueOf((int) j6);
        } else if (i2 <= this.np + 1) {
            throw new NumberFormatException(numberString());
        } else if (j2 < -2147483648L || c2 == 'L') {
            return Long.valueOf(j2);
        } else {
            if (c2 == 'S') {
                return Short.valueOf((short) j2);
            }
            if (c2 == 'B') {
                return Byte.valueOf((byte) j2);
            }
            return Integer.valueOf((int) j2);
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public boolean isBlankInput() {
        int i2 = 0;
        while (true) {
            char charAt = charAt(i2);
            if (charAt == 26) {
                this.token = 20;
                return true;
            } else if (!isWhitespace(charAt)) {
                return false;
            } else {
                i2++;
            }
        }
    }

    public abstract boolean isEOF();

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final boolean isEnabled(Feature feature) {
        return isEnabled(feature.mask);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final boolean isRef() {
        return this.sp == 4 && charAt(this.np + 1) == '$' && charAt(this.np + 2) == 'r' && charAt(this.np + 3) == 'e' && charAt(this.np + 4) == 'f';
    }

    public void lexError(String str, Object... objArr) {
        this.token = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0085  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x005c -> B:12:0x0032). Please submit an issue!!! */
    @Override // com.alibaba.fastjson.parser.JSONLexer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long longValue() throws java.lang.NumberFormatException {
        /*
            r15 = this;
            int r0 = r15.np
            r1 = 0
            r2 = -1
            if (r0 != r2) goto L_0x0008
            r15.np = r1
        L_0x0008:
            int r0 = r15.np
            int r2 = r15.sp
            int r2 = r2 + r0
            char r3 = r15.charAt(r0)
            r4 = 45
            r5 = 1
            if (r3 != r4) goto L_0x001c
            r3 = -9223372036854775808
            int r0 = r0 + 1
            r1 = 1
            goto L_0x0021
        L_0x001c:
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L_0x0021:
            r6 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            if (r0 >= r2) goto L_0x0034
            int r8 = r0 + 1
            char r0 = r15.charAt(r0)
            int r0 = r0 + (-48)
            int r0 = -r0
            long r9 = (long) r0
        L_0x0032:
            r0 = r8
            goto L_0x0036
        L_0x0034:
            r9 = 0
        L_0x0036:
            if (r0 >= r2) goto L_0x0073
            int r8 = r0 + 1
            char r0 = r15.charAt(r0)
            r11 = 76
            if (r0 == r11) goto L_0x0072
            r11 = 83
            if (r0 == r11) goto L_0x0072
            r11 = 66
            if (r0 != r11) goto L_0x004b
            goto L_0x0072
        L_0x004b:
            int r0 = r0 + (-48)
            int r11 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r11 < 0) goto L_0x0068
            r11 = 10
            long r9 = r9 * r11
            long r11 = (long) r0
            long r13 = r3 + r11
            int r0 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r0 < 0) goto L_0x005e
            long r9 = r9 - r11
            goto L_0x0032
        L_0x005e:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.String r1 = r15.numberString()
            r0.<init>(r1)
            throw r0
        L_0x0068:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.String r1 = r15.numberString()
            r0.<init>(r1)
            throw r0
        L_0x0072:
            r0 = r8
        L_0x0073:
            if (r1 == 0) goto L_0x0085
            int r1 = r15.np
            int r1 = r1 + r5
            if (r0 <= r1) goto L_0x007b
            return r9
        L_0x007b:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.String r1 = r15.numberString()
            r0.<init>(r1)
            throw r0
        L_0x0085:
            long r0 = -r9
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexerBase.longValue():long");
    }

    public final boolean matchField(char[] cArr) {
        while (!charArrayCompare(cArr)) {
            if (!isWhitespace(this.ch)) {
                return false;
            }
            next();
        }
        this.bp += cArr.length;
        this.ch = charAt(this.bp);
        char c2 = this.ch;
        if (c2 == '{') {
            next();
            this.token = 12;
        } else if (c2 == '[') {
            next();
            this.token = 14;
        } else if (c2 == 'S' && charAt(this.bp + 1) == 'e' && charAt(this.bp + 2) == 't' && charAt(this.bp + 3) == '[') {
            this.bp += 3;
            this.ch = charAt(this.bp);
            this.token = 21;
        } else {
            nextToken();
        }
        return true;
    }

    public boolean matchField2(char[] cArr) {
        throw new UnsupportedOperationException();
    }

    public final int matchStat() {
        return this.matchStat;
    }

    public Collection<String> newCollectionByType(Class<?> cls) {
        if (cls.isAssignableFrom(HashSet.class)) {
            return new HashSet();
        }
        if (cls.isAssignableFrom(ArrayList.class)) {
            return new ArrayList();
        }
        if (cls.isAssignableFrom(LinkedList.class)) {
            return new LinkedList();
        }
        try {
            return (Collection) cls.newInstance();
        } catch (Exception e2) {
            throw new JSONException(e2.getMessage(), e2);
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public abstract char next();

    public final void nextIdent() {
        while (isWhitespace(this.ch)) {
            next();
        }
        char c2 = this.ch;
        if (c2 == '_' || c2 == '$' || Character.isLetter(c2)) {
            scanIdent();
        } else {
            nextToken();
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final void nextToken() {
        this.sp = 0;
        while (true) {
            this.pos = this.bp;
            char c2 = this.ch;
            if (c2 == '/') {
                skipComment();
            } else if (c2 == '\"') {
                scanString();
                return;
            } else if (c2 == ',') {
                next();
                this.token = 16;
                return;
            } else if (c2 < '0' || c2 > '9') {
                char c3 = this.ch;
                if (c3 == '-') {
                    scanNumber();
                    return;
                }
                switch (c3) {
                    case '\b':
                    case '\t':
                    case '\n':
                    case '\f':
                    case '\r':
                    case ' ':
                        next();
                        continue;
                    case '\'':
                        if (isEnabled(Feature.AllowSingleQuotes)) {
                            scanStringSingleQuote();
                            return;
                        }
                        throw new JSONException("Feature.AllowSingleQuotes is false");
                    case '(':
                        next();
                        this.token = 10;
                        return;
                    case ')':
                        next();
                        this.token = 11;
                        return;
                    case '+':
                        next();
                        scanNumber();
                        return;
                    case '.':
                        next();
                        this.token = 25;
                        return;
                    case ':':
                        next();
                        this.token = 17;
                        return;
                    case ';':
                        next();
                        this.token = 24;
                        return;
                    case 'N':
                    case 'S':
                    case 'T':
                    case 'u':
                        scanIdent();
                        return;
                    case '[':
                        next();
                        this.token = 14;
                        return;
                    case ']':
                        next();
                        this.token = 15;
                        return;
                    case 'f':
                        scanFalse();
                        return;
                    case 'n':
                        scanNullOrNew();
                        return;
                    case 't':
                        scanTrue();
                        return;
                    case 'x':
                        scanHex();
                        return;
                    case '{':
                        next();
                        this.token = 12;
                        return;
                    case '}':
                        next();
                        this.token = 13;
                        return;
                    default:
                        if (!isEOF()) {
                            char c4 = this.ch;
                            if (c4 <= 31 || c4 == 127) {
                                next();
                                continue;
                            } else {
                                lexError("illegal.char", String.valueOf((int) c4));
                                next();
                                return;
                            }
                        } else if (this.token != 20) {
                            this.token = 20;
                            int i2 = this.bp;
                            this.pos = i2;
                            this.eofPos = i2;
                            return;
                        } else {
                            throw new JSONException("EOF error");
                        }
                }
            } else {
                scanNumber();
                return;
            }
        }
    }

    public final void nextTokenWithChar(char c2) {
        this.sp = 0;
        while (true) {
            char c3 = this.ch;
            if (c3 == c2) {
                next();
                nextToken();
                return;
            } else if (c3 == ' ' || c3 == '\n' || c3 == '\r' || c3 == '\t' || c3 == '\f' || c3 == '\b') {
                next();
            } else {
                throw new JSONException("not match " + c2 + " - " + this.ch + ", info : " + info());
            }
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final void nextTokenWithColon() {
        nextTokenWithChar(':');
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public abstract String numberString();

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final int pos() {
        return this.pos;
    }

    public final void putChar(char c2) {
        int i2 = this.sp;
        char[] cArr = this.sbuf;
        if (i2 == cArr.length) {
            char[] cArr2 = new char[cArr.length * 2];
            System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
            this.sbuf = cArr2;
        }
        char[] cArr3 = this.sbuf;
        int i3 = this.sp;
        this.sp = i3 + 1;
        cArr3[i3] = c2;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final void resetStringPosition() {
        this.sp = 0;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public boolean scanBoolean(char c2) {
        boolean z = false;
        this.matchStat = 0;
        char charAt = charAt(this.bp + 0);
        int i2 = 2;
        if (charAt == 't') {
            if (charAt(this.bp + 1) == 'r' && charAt(this.bp + 1 + 1) == 'u' && charAt(this.bp + 1 + 2) == 'e') {
                charAt = charAt(this.bp + 4);
                z = true;
                i2 = 5;
            } else {
                this.matchStat = -1;
                return false;
            }
        } else if (charAt == 'f') {
            if (charAt(this.bp + 1) == 'a' && charAt(this.bp + 1 + 1) == 'l' && charAt(this.bp + 1 + 2) == 's' && charAt(this.bp + 1 + 3) == 'e') {
                charAt = charAt(this.bp + 5);
                i2 = 6;
            } else {
                this.matchStat = -1;
                return false;
            }
        } else if (charAt == '1') {
            charAt = charAt(this.bp + 1);
            z = true;
        } else if (charAt == '0') {
            charAt = charAt(this.bp + 1);
        } else {
            i2 = 1;
        }
        while (charAt != c2) {
            if (isWhitespace(charAt)) {
                i2++;
                charAt = charAt(this.bp + i2);
            } else {
                this.matchStat = -1;
                return z;
            }
        }
        this.bp += i2;
        this.ch = charAt(this.bp);
        this.matchStat = 3;
        return z;
    }

    public Date scanDate(char c2) {
        int i2;
        Date date;
        long j;
        boolean z = false;
        this.matchStat = 0;
        char charAt = charAt(this.bp + 0);
        if (charAt == '\"') {
            int indexOf = indexOf('\"', this.bp + 1);
            if (indexOf != -1) {
                int i3 = this.bp + 1;
                String subString = subString(i3, indexOf - i3);
                if (subString.indexOf(92) != -1) {
                    while (true) {
                        int i4 = 0;
                        for (int i5 = indexOf - 1; i5 >= 0 && charAt(i5) == '\\'; i5--) {
                            i4++;
                        }
                        if (i4 % 2 == 0) {
                            break;
                        }
                        indexOf = indexOf('\"', indexOf + 1);
                    }
                    int i6 = this.bp;
                    int i7 = indexOf - (i6 + 1);
                    subString = readString(sub_chars(i6 + 1, i7), i7);
                }
                int i8 = this.bp;
                int i9 = (indexOf - (i8 + 1)) + 1 + 1;
                i2 = i9 + 1;
                charAt = charAt(i8 + i9);
                JSONScanner jSONScanner = new JSONScanner(subString);
                try {
                    if (jSONScanner.scanISO8601DateIfMatch(false)) {
                        date = jSONScanner.getCalendar().getTime();
                    } else {
                        this.matchStat = -1;
                        return null;
                    }
                } finally {
                    jSONScanner.close();
                }
            } else {
                throw new JSONException("unclosed str");
            }
        } else {
            char c3 = '9';
            int i10 = 2;
            if (charAt == '-' || (charAt >= '0' && charAt <= '9')) {
                if (charAt == '-') {
                    charAt = charAt(this.bp + 1);
                    z = true;
                } else {
                    i10 = 1;
                }
                if (charAt >= '0' && charAt <= '9') {
                    j = charAt - '0';
                    while (true) {
                        i2 = i10 + 1;
                        charAt = charAt(this.bp + i10);
                        if (charAt < '0' || charAt > c3) {
                            break;
                        }
                        j = (j * 10) + (charAt - '0');
                        i10 = i2;
                        c3 = '9';
                    }
                } else {
                    j = 0;
                    i2 = i10;
                }
                if (j < 0) {
                    this.matchStat = -1;
                    return null;
                }
                if (z) {
                    j = -j;
                }
                date = new Date(j);
            } else if (charAt == 'n' && charAt(this.bp + 1) == 'u' && charAt(this.bp + 1 + 1) == 'l' && charAt(this.bp + 1 + 2) == 'l') {
                this.matchStat = 5;
                charAt = charAt(this.bp + 4);
                date = null;
                i2 = 5;
            } else {
                this.matchStat = -1;
                return null;
            }
        }
        if (charAt == ',') {
            this.bp += i2;
            this.ch = charAt(this.bp);
            this.matchStat = 3;
            this.token = 16;
            return date;
        } else if (charAt == ']') {
            int i11 = i2 + 1;
            char charAt2 = charAt(this.bp + i2);
            if (charAt2 == ',') {
                this.token = 16;
                this.bp += i11;
                this.ch = charAt(this.bp);
            } else if (charAt2 == ']') {
                this.token = 15;
                this.bp += i11;
                this.ch = charAt(this.bp);
            } else if (charAt2 == '}') {
                this.token = 13;
                this.bp += i11;
                this.ch = charAt(this.bp);
            } else if (charAt2 == 26) {
                this.token = 20;
                this.bp += i11 - 1;
                this.ch = JSONLexer.EOI;
            } else {
                this.matchStat = -1;
                return null;
            }
            this.matchStat = 4;
            return date;
        } else {
            this.matchStat = -1;
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00aa A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x00ac -> B:48:0x009a). Please submit an issue!!! */
    @Override // com.alibaba.fastjson.parser.JSONLexer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.math.BigDecimal scanDecimal(char r18) {
        /*
            Method dump skipped, instructions count: 507
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexerBase.scanDecimal(char):java.math.BigDecimal");
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x00d3 -> B:55:0x00d5). Please submit an issue!!! */
    @Override // com.alibaba.fastjson.parser.JSONLexer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public double scanDouble(char r24) {
        /*
            Method dump skipped, instructions count: 464
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexerBase.scanDouble(char):double");
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public Enum<?> scanEnum(Class<?> cls, SymbolTable symbolTable, char c2) {
        String scanSymbolWithSeperator = scanSymbolWithSeperator(symbolTable, c2);
        if (scanSymbolWithSeperator == null) {
            return null;
        }
        return Enum.valueOf(cls, scanSymbolWithSeperator);
    }

    public long scanEnumSymbol(char[] cArr) {
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return 0L;
        }
        int length = cArr.length;
        int i2 = length + 1;
        if (charAt(this.bp + length) != '\"') {
            this.matchStat = -1;
            return 0L;
        }
        long j = -3750763034362895579L;
        while (true) {
            int i3 = i2 + 1;
            char charAt = charAt(this.bp + i2);
            if (charAt == '\"') {
                int i4 = i3 + 1;
                char charAt2 = charAt(this.bp + i3);
                if (charAt2 == ',') {
                    this.bp += i4;
                    this.ch = charAt(this.bp);
                    this.matchStat = 3;
                    return j;
                } else if (charAt2 == '}') {
                    int i5 = i4 + 1;
                    char charAt3 = charAt(this.bp + i4);
                    if (charAt3 == ',') {
                        this.token = 16;
                        this.bp += i5;
                        this.ch = charAt(this.bp);
                    } else if (charAt3 == ']') {
                        this.token = 15;
                        this.bp += i5;
                        this.ch = charAt(this.bp);
                    } else if (charAt3 == '}') {
                        this.token = 13;
                        this.bp += i5;
                        this.ch = charAt(this.bp);
                    } else if (charAt3 == 26) {
                        this.token = 20;
                        this.bp += i5 - 1;
                        this.ch = JSONLexer.EOI;
                    } else {
                        this.matchStat = -1;
                        return 0L;
                    }
                    this.matchStat = 4;
                    return j;
                } else {
                    this.matchStat = -1;
                    return 0L;
                }
            } else {
                j = (j ^ ((charAt < 'A' || charAt > 'Z') ? charAt : charAt + ' ')) * 1099511628211L;
                if (charAt == '\\') {
                    this.matchStat = -1;
                    return 0L;
                }
                i2 = i3;
            }
        }
    }

    public final void scanFalse() {
        if (this.ch == 'f') {
            next();
            if (this.ch == 'a') {
                next();
                if (this.ch == 'l') {
                    next();
                    if (this.ch == 's') {
                        next();
                        if (this.ch == 'e') {
                            next();
                            char c2 = this.ch;
                            if (c2 == ' ' || c2 == ',' || c2 == '}' || c2 == ']' || c2 == '\n' || c2 == '\r' || c2 == '\t' || c2 == 26 || c2 == '\f' || c2 == '\b' || c2 == ':' || c2 == '/') {
                                this.token = 7;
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

    public BigInteger scanFieldBigInteger(char[] cArr) {
        int i2;
        char charAt;
        boolean z;
        int i3;
        char c2;
        int i4;
        BigInteger bigInteger;
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return null;
        }
        int length = cArr.length;
        int i5 = length + 1;
        char charAt2 = charAt(this.bp + length);
        boolean z2 = charAt2 == '\"';
        if (z2) {
            i5++;
            charAt2 = charAt(this.bp + i5);
        }
        boolean z3 = charAt2 == '-';
        if (z3) {
            i5++;
            charAt2 = charAt(this.bp + i5);
        }
        char c3 = '0';
        if (charAt2 >= '0' && charAt2 <= '9') {
            long j = charAt2 - '0';
            while (true) {
                i2 = i5 + 1;
                charAt = charAt(this.bp + i5);
                if (charAt < c3 || charAt > '9') {
                    break;
                }
                long j2 = (10 * j) + (charAt - '0');
                if (j2 < j) {
                    z = true;
                    break;
                }
                j = j2;
                i5 = i2;
                c3 = '0';
            }
            z = false;
            if (!z2) {
                int i6 = this.bp;
                i4 = cArr.length + i6;
                i3 = ((i6 + i2) - i4) - 1;
                c2 = charAt;
            } else if (charAt != '\"') {
                this.matchStat = -1;
                return null;
            } else {
                int i7 = i2 + 1;
                c2 = charAt(this.bp + i2);
                int i8 = this.bp;
                i4 = cArr.length + i8 + 1;
                i3 = ((i8 + i7) - i4) - 2;
                i2 = i7;
            }
            if (!z && (i3 < 20 || (z3 && i3 < 21))) {
                if (z3) {
                    j = -j;
                }
                bigInteger = BigInteger.valueOf(j);
            } else if (i3 <= 65535) {
                bigInteger = new BigInteger(subString(i4, i3), 10);
            } else {
                throw new JSONException("scanInteger overflow");
            }
            if (c2 == ',') {
                this.bp += i2;
                this.ch = charAt(this.bp);
                this.matchStat = 3;
                this.token = 16;
                return bigInteger;
            } else if (c2 == '}') {
                int i9 = i2 + 1;
                char charAt3 = charAt(this.bp + i2);
                if (charAt3 == ',') {
                    this.token = 16;
                    this.bp += i9;
                    this.ch = charAt(this.bp);
                } else if (charAt3 == ']') {
                    this.token = 15;
                    this.bp += i9;
                    this.ch = charAt(this.bp);
                } else if (charAt3 == '}') {
                    this.token = 13;
                    this.bp += i9;
                    this.ch = charAt(this.bp);
                } else if (charAt3 == 26) {
                    this.token = 20;
                    this.bp += i9 - 1;
                    this.ch = JSONLexer.EOI;
                } else {
                    this.matchStat = -1;
                    return null;
                }
                this.matchStat = 4;
                return bigInteger;
            } else {
                this.matchStat = -1;
                return null;
            }
        } else if (charAt2 == 'n' && charAt(this.bp + i5) == 'u' && charAt(this.bp + i5 + 1) == 'l' && charAt(this.bp + i5 + 2) == 'l') {
            this.matchStat = 5;
            int i10 = i5 + 3;
            int i11 = i10 + 1;
            char charAt4 = charAt(this.bp + i10);
            if (z2 && charAt4 == '\"') {
                i11++;
                charAt4 = charAt(this.bp + i11);
            }
            while (charAt4 != ',') {
                if (charAt4 == '}') {
                    this.bp += i11;
                    this.ch = charAt(this.bp);
                    this.matchStat = 5;
                    this.token = 13;
                    return null;
                } else if (isWhitespace(charAt4)) {
                    i11++;
                    charAt4 = charAt(this.bp + i11);
                } else {
                    this.matchStat = -1;
                    return null;
                }
            }
            this.bp += i11;
            this.ch = charAt(this.bp);
            this.matchStat = 5;
            this.token = 16;
            return null;
        } else {
            this.matchStat = -1;
            return null;
        }
    }

    public boolean scanFieldBoolean(char[] cArr) {
        boolean z;
        int i2;
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return false;
        }
        int length = cArr.length;
        int i3 = length + 1;
        char charAt = charAt(this.bp + length);
        if (charAt == 't') {
            int i4 = i3 + 1;
            if (charAt(this.bp + i3) != 'r') {
                this.matchStat = -1;
                return false;
            }
            int i5 = i4 + 1;
            if (charAt(this.bp + i4) != 'u') {
                this.matchStat = -1;
                return false;
            }
            i2 = i5 + 1;
            if (charAt(this.bp + i5) != 'e') {
                this.matchStat = -1;
                return false;
            }
            z = true;
        } else if (charAt == 'f') {
            int i6 = i3 + 1;
            if (charAt(this.bp + i3) != 'a') {
                this.matchStat = -1;
                return false;
            }
            int i7 = i6 + 1;
            if (charAt(this.bp + i6) != 'l') {
                this.matchStat = -1;
                return false;
            }
            int i8 = i7 + 1;
            if (charAt(this.bp + i7) != 's') {
                this.matchStat = -1;
                return false;
            }
            i2 = i8 + 1;
            if (charAt(this.bp + i8) != 'e') {
                this.matchStat = -1;
                return false;
            }
            z = false;
        } else {
            this.matchStat = -1;
            return false;
        }
        int i9 = i2 + 1;
        char charAt2 = charAt(this.bp + i2);
        if (charAt2 == ',') {
            this.bp += i9;
            this.ch = charAt(this.bp);
            this.matchStat = 3;
            this.token = 16;
            return z;
        } else if (charAt2 == '}') {
            int i10 = i9 + 1;
            char charAt3 = charAt(this.bp + i9);
            if (charAt3 == ',') {
                this.token = 16;
                this.bp += i10;
                this.ch = charAt(this.bp);
            } else if (charAt3 == ']') {
                this.token = 15;
                this.bp += i10;
                this.ch = charAt(this.bp);
            } else if (charAt3 == '}') {
                this.token = 13;
                this.bp += i10;
                this.ch = charAt(this.bp);
            } else if (charAt3 == 26) {
                this.token = 20;
                this.bp += i10 - 1;
                this.ch = JSONLexer.EOI;
            } else {
                this.matchStat = -1;
                return false;
            }
            this.matchStat = 4;
            return z;
        } else {
            this.matchStat = -1;
            return false;
        }
    }

    public Date scanFieldDate(char[] cArr) {
        Date date;
        int i2;
        long j;
        int i3;
        char charAt;
        boolean z = false;
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return null;
        }
        int length = cArr.length;
        int i4 = length + 1;
        char charAt2 = charAt(this.bp + length);
        if (charAt2 == '\"') {
            int indexOf = indexOf('\"', this.bp + cArr.length + 1);
            if (indexOf != -1) {
                int length2 = this.bp + cArr.length + 1;
                String subString = subString(length2, indexOf - length2);
                if (subString.indexOf(92) != -1) {
                    while (true) {
                        int i5 = 0;
                        for (int i6 = indexOf - 1; i6 >= 0 && charAt(i6) == '\\'; i6--) {
                            i5++;
                        }
                        if (i5 % 2 == 0) {
                            break;
                        }
                        indexOf = indexOf('\"', indexOf + 1);
                    }
                    int i7 = this.bp;
                    int length3 = indexOf - ((cArr.length + i7) + 1);
                    subString = readString(sub_chars(i7 + cArr.length + 1, length3), length3);
                }
                int i8 = this.bp;
                int length4 = i4 + (indexOf - ((cArr.length + i8) + 1)) + 1;
                i2 = length4 + 1;
                charAt2 = charAt(i8 + length4);
                JSONScanner jSONScanner = new JSONScanner(subString);
                try {
                    if (jSONScanner.scanISO8601DateIfMatch(false)) {
                        date = jSONScanner.getCalendar().getTime();
                    } else {
                        this.matchStat = -1;
                        return null;
                    }
                } finally {
                    jSONScanner.close();
                }
            } else {
                throw new JSONException("unclosed str");
            }
        } else if (charAt2 == '-' || (charAt2 >= '0' && charAt2 <= '9')) {
            if (charAt2 == '-') {
                i4++;
                charAt2 = charAt(this.bp + i4);
                z = true;
            }
            if (charAt2 < '0' || charAt2 > '9') {
                i2 = i4;
                j = 0;
            } else {
                j = charAt2 - '0';
                while (true) {
                    i3 = i4 + 1;
                    charAt = charAt(this.bp + i4);
                    if (charAt < '0' || charAt > '9') {
                        break;
                    }
                    j = (j * 10) + (charAt - '0');
                    i4 = i3;
                }
                charAt2 = charAt;
                i2 = i3;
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
        if (charAt2 == ',') {
            this.bp += i2;
            this.ch = charAt(this.bp);
            this.matchStat = 3;
            return date;
        } else if (charAt2 == '}') {
            int i9 = i2 + 1;
            char charAt3 = charAt(this.bp + i2);
            if (charAt3 == ',') {
                this.token = 16;
                this.bp += i9;
                this.ch = charAt(this.bp);
            } else if (charAt3 == ']') {
                this.token = 15;
                this.bp += i9;
                this.ch = charAt(this.bp);
            } else if (charAt3 == '}') {
                this.token = 13;
                this.bp += i9;
                this.ch = charAt(this.bp);
            } else if (charAt3 == 26) {
                this.token = 20;
                this.bp += i9 - 1;
                this.ch = JSONLexer.EOI;
            } else {
                this.matchStat = -1;
                return null;
            }
            this.matchStat = 4;
            return date;
        } else {
            this.matchStat = -1;
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x00ba -> B:50:0x00a8). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.math.BigDecimal scanFieldDecimal(char[] r18) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexerBase.scanFieldDecimal(char[]):java.math.BigDecimal");
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00e7  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x00eb -> B:54:0x00d7). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final double scanFieldDouble(char[] r24) {
        /*
            Method dump skipped, instructions count: 594
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexerBase.scanFieldDouble(char[]):double");
    }

    public final float scanFieldFloat(char[] cArr) {
        int i2;
        char charAt;
        boolean z;
        long j;
        int i3;
        char c2;
        int i4;
        float f2;
        int i5;
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return 0.0f;
        }
        int length = cArr.length;
        int i6 = length + 1;
        char charAt2 = charAt(this.bp + length);
        boolean z2 = charAt2 == '\"';
        if (z2) {
            i6++;
            charAt2 = charAt(this.bp + i6);
        }
        boolean z3 = charAt2 == '-';
        if (z3) {
            i6++;
            charAt2 = charAt(this.bp + i6);
        }
        if (charAt2 >= '0') {
            char c3 = '9';
            if (charAt2 <= '9') {
                long j2 = charAt2 - '0';
                while (true) {
                    i2 = i6 + 1;
                    charAt = charAt(this.bp + i6);
                    if (charAt < '0' || charAt > '9') {
                        break;
                    }
                    j2 = (j2 * 10) + (charAt - '0');
                    i6 = i2;
                }
                if (charAt == '.') {
                    int i7 = i2 + 1;
                    char charAt3 = charAt(this.bp + i2);
                    if (charAt3 < '0' || charAt3 > '9') {
                        this.matchStat = -1;
                        return 0.0f;
                    }
                    z = z2;
                    j2 = (j2 * 10) + (charAt3 - '0');
                    j = 10;
                    while (true) {
                        i5 = i7 + 1;
                        charAt = charAt(this.bp + i7);
                        if (charAt < '0' || charAt > c3) {
                            break;
                        }
                        j2 = (j2 * 10) + (charAt - '0');
                        j *= 10;
                        i7 = i5;
                        c3 = '9';
                    }
                    i2 = i5;
                } else {
                    z = z2;
                    j = 1;
                }
                boolean z4 = charAt == 'e' || charAt == 'E';
                if (z4) {
                    int i8 = i2 + 1;
                    char charAt4 = charAt(this.bp + i2);
                    if (charAt4 == '+' || charAt4 == '-') {
                        i2 = i8 + 1;
                        charAt = charAt(this.bp + i8);
                    } else {
                        i2 = i8;
                        charAt = charAt4;
                    }
                    while (charAt >= '0' && charAt <= '9') {
                        i2++;
                        charAt = charAt(this.bp + i2);
                    }
                }
                if (!z) {
                    int i9 = this.bp;
                    i4 = cArr.length + i9;
                    i3 = ((i9 + i2) - i4) - 1;
                    c2 = charAt;
                } else if (charAt != '\"') {
                    this.matchStat = -1;
                    return 0.0f;
                } else {
                    int i10 = i2 + 1;
                    c2 = charAt(this.bp + i2);
                    int i11 = this.bp;
                    i4 = cArr.length + i11 + 1;
                    i3 = ((i11 + i10) - i4) - 2;
                    i2 = i10;
                }
                if (z4 || i3 >= 17) {
                    f2 = Float.parseFloat(subString(i4, i3));
                } else {
                    double d2 = j2;
                    double d3 = j;
                    Double.isNaN(d2);
                    Double.isNaN(d3);
                    f2 = (float) (d2 / d3);
                    if (z3) {
                        f2 = -f2;
                    }
                }
                if (c2 == ',') {
                    this.bp += i2;
                    this.ch = charAt(this.bp);
                    this.matchStat = 3;
                    this.token = 16;
                    return f2;
                } else if (c2 == '}') {
                    int i12 = i2 + 1;
                    char charAt5 = charAt(this.bp + i2);
                    if (charAt5 == ',') {
                        this.token = 16;
                        this.bp += i12;
                        this.ch = charAt(this.bp);
                    } else if (charAt5 == ']') {
                        this.token = 15;
                        this.bp += i12;
                        this.ch = charAt(this.bp);
                    } else if (charAt5 == '}') {
                        this.token = 13;
                        this.bp += i12;
                        this.ch = charAt(this.bp);
                    } else if (charAt5 == 26) {
                        this.bp += i12 - 1;
                        this.token = 20;
                        this.ch = JSONLexer.EOI;
                    } else {
                        this.matchStat = -1;
                        return 0.0f;
                    }
                    this.matchStat = 4;
                    return f2;
                } else {
                    this.matchStat = -1;
                    return 0.0f;
                }
            }
        }
        if (charAt2 == 'n' && charAt(this.bp + i6) == 'u' && charAt(this.bp + i6 + 1) == 'l' && charAt(this.bp + i6 + 2) == 'l') {
            this.matchStat = 5;
            int i13 = i6 + 3;
            int i14 = i13 + 1;
            char charAt6 = charAt(this.bp + i13);
            if (z2 && charAt6 == '\"') {
                i14++;
                charAt6 = charAt(this.bp + i14);
            }
            while (charAt6 != ',') {
                if (charAt6 == '}') {
                    this.bp += i14;
                    this.ch = charAt(this.bp);
                    this.matchStat = 5;
                    this.token = 13;
                    return 0.0f;
                } else if (isWhitespace(charAt6)) {
                    i14++;
                    charAt6 = charAt(this.bp + i14);
                } else {
                    this.matchStat = -1;
                    return 0.0f;
                }
            }
            this.bp += i14;
            this.ch = charAt(this.bp);
            this.matchStat = 5;
            this.token = 16;
            return 0.0f;
        }
        this.matchStat = -1;
        return 0.0f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01b6, code lost:
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01b3, code lost:
        r18.matchStat = -1;
     */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x00d2 -> B:56:0x00d4). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float[] scanFieldFloatArray(char[] r19) {
        /*
            Method dump skipped, instructions count: 439
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexerBase.scanFieldFloatArray(char[]):float[]");
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b0, code lost:
        r21.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b2, code lost:
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0135, code lost:
        r2 = r18 + 1;
        r1 = charAt(r21.bp + r18);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0140, code lost:
        if (r4 == r3.length) goto L_0x014a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0142, code lost:
        r5 = new float[r4];
        r6 = 0;
        java.lang.System.arraycopy(r3, 0, r5, 0, r4);
        r3 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x014a, code lost:
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x014c, code lost:
        if (r8 < r7.length) goto L_0x015a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x014e, code lost:
        r5 = new float[(r7.length * 3) / 2];
        java.lang.System.arraycopy(r3, r6, r5, r6, r4);
        r7 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x015a, code lost:
        r4 = r8 + 1;
        r7[r8] = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0160, code lost:
        if (r1 != ',') goto L_0x016c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0162, code lost:
        r3 = r2 + 1;
        r1 = charAt(r21.bp + r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x016e, code lost:
        if (r1 != ']') goto L_0x017a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0170, code lost:
        r3 = r2 + 1;
        r2 = charAt(r21.bp + r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x017a, code lost:
        r3 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x018f, code lost:
        r21.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0192, code lost:
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e4 A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x00e0 -> B:56:0x00e2). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float[][] scanFieldFloatArray2(char[] r22) {
        /*
            Method dump skipped, instructions count: 531
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexerBase.scanFieldFloatArray2(char[]):float[][]");
    }

    public int scanFieldInt(char[] cArr) {
        int i2;
        char charAt;
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return 0;
        }
        int length = cArr.length;
        int i3 = length + 1;
        char charAt2 = charAt(this.bp + length);
        boolean z = charAt2 == '-';
        if (z) {
            i3++;
            charAt2 = charAt(this.bp + i3);
        }
        if (charAt2 < '0' || charAt2 > '9') {
            this.matchStat = -1;
            return 0;
        }
        int i4 = charAt2 - '0';
        while (true) {
            i2 = i3 + 1;
            charAt = charAt(this.bp + i3);
            if (charAt < '0' || charAt > '9') {
                break;
            }
            i4 = (i4 * 10) + (charAt - '0');
            i3 = i2;
        }
        if (charAt == '.') {
            this.matchStat = -1;
            return 0;
        } else if ((i4 < 0 || i2 > cArr.length + 14) && !(i4 == Integer.MIN_VALUE && i2 == 17 && z)) {
            this.matchStat = -1;
            return 0;
        } else if (charAt == ',') {
            this.bp += i2;
            this.ch = charAt(this.bp);
            this.matchStat = 3;
            this.token = 16;
            return z ? -i4 : i4;
        } else if (charAt == '}') {
            int i5 = i2 + 1;
            char charAt3 = charAt(this.bp + i2);
            if (charAt3 == ',') {
                this.token = 16;
                this.bp += i5;
                this.ch = charAt(this.bp);
            } else if (charAt3 == ']') {
                this.token = 15;
                this.bp += i5;
                this.ch = charAt(this.bp);
            } else if (charAt3 == '}') {
                this.token = 13;
                this.bp += i5;
                this.ch = charAt(this.bp);
            } else if (charAt3 == 26) {
                this.token = 20;
                this.bp += i5 - 1;
                this.ch = JSONLexer.EOI;
            } else {
                this.matchStat = -1;
                return 0;
            }
            this.matchStat = 4;
            return z ? -i4 : i4;
        } else {
            this.matchStat = -1;
            return 0;
        }
    }

    public final int[] scanFieldIntArray(char[] cArr) {
        int i2;
        int i3;
        char c2;
        int[] iArr;
        boolean z;
        int i4;
        char charAt;
        this.matchStat = 0;
        int[] iArr2 = null;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return null;
        }
        int length = cArr.length;
        int i5 = length + 1;
        if (charAt(this.bp + length) != '[') {
            this.matchStat = -2;
            return null;
        }
        int i6 = i5 + 1;
        char charAt2 = charAt(this.bp + i5);
        int[] iArr3 = new int[16];
        if (charAt2 == ']') {
            i2 = i6 + 1;
            c2 = charAt(this.bp + i6);
            i3 = 0;
        } else {
            int i7 = 0;
            while (true) {
                if (charAt2 == '-') {
                    i6++;
                    charAt2 = charAt(this.bp + i6);
                    z = true;
                } else {
                    z = false;
                }
                if (charAt2 < '0' || charAt2 > '9') {
                    break;
                }
                int i8 = charAt2 - '0';
                while (true) {
                    i4 = i6 + 1;
                    charAt = charAt(this.bp + i6);
                    if (charAt < '0' || charAt > '9') {
                        break;
                    }
                    i8 = (i8 * 10) + (charAt - '0');
                    i6 = i4;
                }
                if (i7 >= iArr3.length) {
                    int[] iArr4 = new int[(iArr3.length * 3) / 2];
                    System.arraycopy(iArr3, 0, iArr4, 0, i7);
                    iArr3 = iArr4;
                }
                i3 = i7 + 1;
                if (z) {
                    i8 = -i8;
                }
                iArr3[i7] = i8;
                if (charAt == ',') {
                    i6 = i4 + 1;
                    charAt2 = charAt(this.bp + i4);
                    iArr2 = null;
                } else if (charAt == ']') {
                    i2 = i4 + 1;
                    c2 = charAt(this.bp + i4);
                    break;
                } else {
                    iArr2 = null;
                    charAt2 = charAt;
                    i6 = i4;
                }
                i7 = i3;
            }
            this.matchStat = -1;
            return iArr2;
        }
        if (i3 != iArr3.length) {
            iArr = new int[i3];
            System.arraycopy(iArr3, 0, iArr, 0, i3);
        } else {
            iArr = iArr3;
        }
        if (c2 == ',') {
            this.bp += i2 - 1;
            next();
            this.matchStat = 3;
            this.token = 16;
            return iArr;
        } else if (c2 == '}') {
            int i9 = i2 + 1;
            char charAt3 = charAt(this.bp + i2);
            if (charAt3 == ',') {
                this.token = 16;
                this.bp += i9 - 1;
                next();
            } else if (charAt3 == ']') {
                this.token = 15;
                this.bp += i9 - 1;
                next();
            } else if (charAt3 == '}') {
                this.token = 13;
                this.bp += i9 - 1;
                next();
            } else if (charAt3 == 26) {
                this.bp += i9 - 1;
                this.token = 20;
                this.ch = JSONLexer.EOI;
            } else {
                this.matchStat = -1;
                return null;
            }
            this.matchStat = 4;
            return iArr;
        } else {
            this.matchStat = -1;
            return null;
        }
    }

    public long scanFieldLong(char[] cArr) {
        boolean z;
        int i2;
        int i3;
        char charAt;
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return 0L;
        }
        int length = cArr.length;
        int i4 = length + 1;
        char charAt2 = charAt(this.bp + length);
        if (charAt2 == '-') {
            i2 = i4 + 1;
            charAt2 = charAt(this.bp + i4);
            z = true;
        } else {
            i2 = i4;
            z = false;
        }
        if (charAt2 < '0' || charAt2 > '9') {
            this.matchStat = -1;
            return 0L;
        }
        long j = charAt2 - '0';
        while (true) {
            i3 = i2 + 1;
            charAt = charAt(this.bp + i2);
            if (charAt < '0' || charAt > '9') {
                break;
            }
            j = (j * 10) + (charAt - '0');
            i2 = i3;
        }
        if (charAt == '.') {
            this.matchStat = -1;
            return 0L;
        }
        if (!(i3 - cArr.length < 21 && (j >= 0 || (j == Long.MIN_VALUE && z)))) {
            this.matchStat = -1;
            return 0L;
        } else if (charAt == ',') {
            this.bp += i3;
            this.ch = charAt(this.bp);
            this.matchStat = 3;
            this.token = 16;
            return z ? -j : j;
        } else if (charAt == '}') {
            int i5 = i3 + 1;
            char charAt3 = charAt(this.bp + i3);
            if (charAt3 == ',') {
                this.token = 16;
                this.bp += i5;
                this.ch = charAt(this.bp);
            } else if (charAt3 == ']') {
                this.token = 15;
                this.bp += i5;
                this.ch = charAt(this.bp);
            } else if (charAt3 == '}') {
                this.token = 13;
                this.bp += i5;
                this.ch = charAt(this.bp);
            } else if (charAt3 == 26) {
                this.token = 20;
                this.bp += i5 - 1;
                this.ch = JSONLexer.EOI;
            } else {
                this.matchStat = -1;
                return 0L;
            }
            this.matchStat = 4;
            return z ? -j : j;
        } else {
            this.matchStat = -1;
            return 0L;
        }
    }

    public String scanFieldString(char[] cArr) {
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return stringDefaultValue();
        }
        int length = cArr.length;
        int i2 = length + 1;
        if (charAt(this.bp + length) != '\"') {
            this.matchStat = -1;
            return stringDefaultValue();
        }
        int indexOf = indexOf('\"', this.bp + cArr.length + 1);
        if (indexOf != -1) {
            int length2 = this.bp + cArr.length + 1;
            String subString = subString(length2, indexOf - length2);
            if (subString.indexOf(92) != -1) {
                while (true) {
                    int i3 = 0;
                    for (int i4 = indexOf - 1; i4 >= 0 && charAt(i4) == '\\'; i4--) {
                        i3++;
                    }
                    if (i3 % 2 == 0) {
                        break;
                    }
                    indexOf = indexOf('\"', indexOf + 1);
                }
                int i5 = this.bp;
                int length3 = indexOf - ((cArr.length + i5) + 1);
                subString = readString(sub_chars(i5 + cArr.length + 1, length3), length3);
            }
            int i6 = this.bp;
            int length4 = i2 + (indexOf - ((cArr.length + i6) + 1)) + 1;
            int i7 = length4 + 1;
            char charAt = charAt(i6 + length4);
            if (charAt == ',') {
                this.bp += i7;
                this.ch = charAt(this.bp);
                this.matchStat = 3;
                return subString;
            } else if (charAt == '}') {
                int i8 = i7 + 1;
                char charAt2 = charAt(this.bp + i7);
                if (charAt2 == ',') {
                    this.token = 16;
                    this.bp += i8;
                    this.ch = charAt(this.bp);
                } else if (charAt2 == ']') {
                    this.token = 15;
                    this.bp += i8;
                    this.ch = charAt(this.bp);
                } else if (charAt2 == '}') {
                    this.token = 13;
                    this.bp += i8;
                    this.ch = charAt(this.bp);
                } else if (charAt2 == 26) {
                    this.token = 20;
                    this.bp += i8 - 1;
                    this.ch = JSONLexer.EOI;
                } else {
                    this.matchStat = -1;
                    return stringDefaultValue();
                }
                this.matchStat = 4;
                return subString;
            } else {
                this.matchStat = -1;
                return stringDefaultValue();
            }
        } else {
            throw new JSONException("unclosed str");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ef, code lost:
        if (r13.size() != 0) goto L_0x0171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f1, code lost:
        r0 = r1 + 1;
        r12 = charAt(r11.bp + r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00fa, code lost:
        if (r12 != ',') goto L_0x010d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00fc, code lost:
        r11.bp += r0;
        r11.ch = charAt(r11.bp);
        r11.matchStat = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x010c, code lost:
        return r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x010f, code lost:
        if (r12 != '}') goto L_0x016e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0111, code lost:
        r6 = r0 + 1;
        r12 = charAt(r11.bp + r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x011a, code lost:
        if (r12 != ',') goto L_0x012e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x011c, code lost:
        r11.token = 16;
        r11.bp += r6;
        r11.ch = charAt(r11.bp);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x012e, code lost:
        if (r12 != ']') goto L_0x0142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0130, code lost:
        r11.token = 15;
        r11.bp += r6;
        r11.ch = charAt(r11.bp);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0142, code lost:
        if (r12 != '}') goto L_0x0156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0144, code lost:
        r11.token = 13;
        r11.bp += r6;
        r11.ch = charAt(r11.bp);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0158, code lost:
        if (r12 != 26) goto L_0x016b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x015a, code lost:
        r11.bp += r6 - 1;
        r11.token = 20;
        r11.ch = com.alibaba.fastjson.parser.JSONLexer.EOI;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0167, code lost:
        r11.matchStat = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x016a, code lost:
        return r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x016b, code lost:
        r11.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x016d, code lost:
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x016e, code lost:
        r11.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0170, code lost:
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0179, code lost:
        throw new com.alibaba.fastjson.JSONException("illega str");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.Collection<java.lang.String> scanFieldStringArray(char[] r12, java.lang.Class<?> r13) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexerBase.scanFieldStringArray(char[], java.lang.Class):java.util.Collection");
    }

    public long scanFieldSymbol(char[] cArr) {
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return 0L;
        }
        int length = cArr.length;
        int i2 = length + 1;
        if (charAt(this.bp + length) != '\"') {
            this.matchStat = -1;
            return 0L;
        }
        long j = -3750763034362895579L;
        while (true) {
            int i3 = i2 + 1;
            char charAt = charAt(this.bp + i2);
            if (charAt == '\"') {
                int i4 = i3 + 1;
                char charAt2 = charAt(this.bp + i3);
                if (charAt2 == ',') {
                    this.bp += i4;
                    this.ch = charAt(this.bp);
                    this.matchStat = 3;
                    return j;
                } else if (charAt2 == '}') {
                    int i5 = i4 + 1;
                    char charAt3 = charAt(this.bp + i4);
                    if (charAt3 == ',') {
                        this.token = 16;
                        this.bp += i5;
                        this.ch = charAt(this.bp);
                    } else if (charAt3 == ']') {
                        this.token = 15;
                        this.bp += i5;
                        this.ch = charAt(this.bp);
                    } else if (charAt3 == '}') {
                        this.token = 13;
                        this.bp += i5;
                        this.ch = charAt(this.bp);
                    } else if (charAt3 == 26) {
                        this.token = 20;
                        this.bp += i5 - 1;
                        this.ch = JSONLexer.EOI;
                    } else {
                        this.matchStat = -1;
                        return 0L;
                    }
                    this.matchStat = 4;
                    return j;
                } else {
                    this.matchStat = -1;
                    return 0L;
                }
            } else {
                j = (j ^ charAt) * 1099511628211L;
                if (charAt == '\\') {
                    this.matchStat = -1;
                    return 0L;
                }
                i2 = i3;
            }
        }
    }

    public UUID scanFieldUUID(char[] cArr) {
        int i2;
        UUID uuid;
        char c2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return null;
        }
        int length = cArr.length;
        int i16 = length + 1;
        char charAt = charAt(this.bp + length);
        char c3 = 4;
        if (charAt == '\"') {
            int indexOf = indexOf('\"', this.bp + cArr.length + 1);
            if (indexOf != -1) {
                int length2 = this.bp + cArr.length + 1;
                int i17 = indexOf - length2;
                char c4 = 'F';
                char c5 = 'f';
                char c6 = 'A';
                char c7 = 'a';
                char c8 = '0';
                if (i17 == 36) {
                    int i18 = 0;
                    long j = 0;
                    while (i18 < 8) {
                        char charAt2 = charAt(length2 + i18);
                        if (charAt2 < '0' || charAt2 > '9') {
                            if (charAt2 >= 'a' && charAt2 <= 'f') {
                                i15 = charAt2 - 'a';
                            } else if (charAt2 < c6 || charAt2 > c4) {
                                this.matchStat = -2;
                                return null;
                            } else {
                                i15 = charAt2 - 'A';
                            }
                            i14 = i15 + 10;
                        } else {
                            i14 = charAt2 - '0';
                        }
                        j = (j << 4) | i14;
                        i18++;
                        c6 = 'A';
                        c4 = 'F';
                    }
                    int i19 = 9;
                    while (i19 < 13) {
                        char charAt3 = charAt(length2 + i19);
                        if (charAt3 < '0' || charAt3 > '9') {
                            if (charAt3 >= 'a' && charAt3 <= c5) {
                                i13 = charAt3 - 'a';
                            } else if (charAt3 < 'A' || charAt3 > 'F') {
                                this.matchStat = -2;
                                return null;
                            } else {
                                i13 = charAt3 - 'A';
                            }
                            i12 = i13 + 10;
                        } else {
                            i12 = charAt3 - '0';
                        }
                        j = (j << 4) | i12;
                        i19++;
                        indexOf = indexOf;
                        c5 = 'f';
                    }
                    long j2 = j;
                    for (int i20 = 14; i20 < 18; i20++) {
                        char charAt4 = charAt(length2 + i20);
                        if (charAt4 < '0' || charAt4 > '9') {
                            if (charAt4 >= 'a' && charAt4 <= 'f') {
                                i11 = charAt4 - 'a';
                            } else if (charAt4 < 'A' || charAt4 > 'F') {
                                this.matchStat = -2;
                                return null;
                            } else {
                                i11 = charAt4 - 'A';
                            }
                            i10 = i11 + 10;
                        } else {
                            i10 = charAt4 - '0';
                        }
                        j2 = (j2 << 4) | i10;
                    }
                    int i21 = 19;
                    long j3 = 0;
                    while (i21 < 23) {
                        char charAt5 = charAt(length2 + i21);
                        if (charAt5 < '0' || charAt5 > '9') {
                            if (charAt5 >= 'a' && charAt5 <= 'f') {
                                i9 = charAt5 - 'a';
                            } else if (charAt5 < 'A' || charAt5 > 'F') {
                                this.matchStat = -2;
                                return null;
                            } else {
                                i9 = charAt5 - 'A';
                            }
                            i8 = i9 + 10;
                        } else {
                            i8 = charAt5 - '0';
                        }
                        j3 = (j3 << c3) | i8;
                        i21++;
                        j2 = j2;
                        c3 = 4;
                    }
                    long j4 = j3;
                    for (int i22 = 24; i22 < 36; i22++) {
                        char charAt6 = charAt(length2 + i22);
                        if (charAt6 < '0' || charAt6 > '9') {
                            if (charAt6 >= 'a' && charAt6 <= 'f') {
                                i6 = charAt6 - 'a';
                            } else if (charAt6 < 'A' || charAt6 > 'F') {
                                this.matchStat = -2;
                                return null;
                            } else {
                                i6 = charAt6 - 'A';
                            }
                            i7 = i6 + 10;
                        } else {
                            i7 = charAt6 - '0';
                        }
                        j4 = (j4 << 4) | i7;
                    }
                    uuid = new UUID(j2, j4);
                    int i23 = this.bp;
                    int length3 = i16 + (indexOf - ((cArr.length + i23) + 1)) + 1;
                    i2 = length3 + 1;
                    c2 = charAt(i23 + length3);
                } else if (i17 == 32) {
                    int i24 = 0;
                    long j5 = 0;
                    for (int i25 = 16; i24 < i25; i25 = 16) {
                        char charAt7 = charAt(length2 + i24);
                        if (charAt7 < '0' || charAt7 > '9') {
                            if (charAt7 >= 'a' && charAt7 <= 'f') {
                                i4 = charAt7 - 'a';
                            } else if (charAt7 < 'A' || charAt7 > 'F') {
                                this.matchStat = -2;
                                return null;
                            } else {
                                i4 = charAt7 - 'A';
                            }
                            i5 = i4 + 10;
                        } else {
                            i5 = charAt7 - '0';
                        }
                        j5 = (j5 << 4) | i5;
                        i24++;
                    }
                    int i26 = 16;
                    long j6 = 0;
                    while (i26 < 32) {
                        char charAt8 = charAt(length2 + i26);
                        if (charAt8 >= c8 && charAt8 <= '9') {
                            i3 = charAt8 - '0';
                        } else if (charAt8 >= c7 && charAt8 <= 'f') {
                            i3 = (charAt8 - 'a') + 10;
                        } else if (charAt8 < 'A' || charAt8 > 'F') {
                            this.matchStat = -2;
                            return null;
                        } else {
                            i3 = (charAt8 - 'A') + 10;
                        }
                        j6 = (j6 << 4) | i3;
                        i26++;
                        c8 = '0';
                        c7 = 'a';
                    }
                    uuid = new UUID(j5, j6);
                    int i27 = this.bp;
                    int length4 = i16 + (indexOf - ((cArr.length + i27) + 1)) + 1;
                    i2 = length4 + 1;
                    c2 = charAt(i27 + length4);
                } else {
                    this.matchStat = -1;
                    return null;
                }
            } else {
                throw new JSONException("unclosed str");
            }
        } else {
            if (charAt == 'n') {
                int i28 = i16 + 1;
                if (charAt(this.bp + i16) == 'u') {
                    int i29 = i28 + 1;
                    if (charAt(this.bp + i28) == 'l') {
                        int i30 = i29 + 1;
                        if (charAt(this.bp + i29) == 'l') {
                            i2 = i30 + 1;
                            c2 = charAt(this.bp + i30);
                            uuid = null;
                        }
                    }
                }
            }
            this.matchStat = -1;
            return null;
        }
        if (c2 == ',') {
            this.bp += i2;
            this.ch = charAt(this.bp);
            this.matchStat = 3;
            return uuid;
        } else if (c2 == '}') {
            int i31 = i2 + 1;
            char charAt9 = charAt(this.bp + i2);
            if (charAt9 == ',') {
                this.token = 16;
                this.bp += i31;
                this.ch = charAt(this.bp);
            } else if (charAt9 == ']') {
                this.token = 15;
                this.bp += i31;
                this.ch = charAt(this.bp);
            } else if (charAt9 == '}') {
                this.token = 13;
                this.bp += i31;
                this.ch = charAt(this.bp);
            } else if (charAt9 == 26) {
                this.token = 20;
                this.bp += i31 - 1;
                this.ch = JSONLexer.EOI;
            } else {
                this.matchStat = -1;
                return null;
            }
            this.matchStat = 4;
            return uuid;
        } else {
            this.matchStat = -1;
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00c9 A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x00c5 -> B:53:0x00c7). Please submit an issue!!! */
    @Override // com.alibaba.fastjson.parser.JSONLexer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float scanFloat(char r23) {
        /*
            Method dump skipped, instructions count: 447
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexerBase.scanFloat(char):float");
    }

    public final void scanHex() {
        char next;
        if (this.ch == 'x') {
            next();
            if (this.ch == '\'') {
                this.np = this.bp;
                next();
                if (this.ch == '\'') {
                    next();
                    this.token = 26;
                    return;
                }
                while (true) {
                    next = next();
                    if ((next < '0' || next > '9') && (next < 'A' || next > 'F')) {
                        break;
                    }
                    this.sp++;
                }
                if (next == '\'') {
                    this.sp++;
                    next();
                    this.token = 26;
                    return;
                }
                throw new JSONException("illegal state. " + next);
            }
            throw new JSONException("illegal state. " + this.ch);
        }
        throw new JSONException("illegal state. " + this.ch);
    }

    public final void scanIdent() {
        this.np = this.bp - 1;
        this.hasSpecial = false;
        do {
            this.sp++;
            next();
        } while (Character.isLetterOrDigit(this.ch));
        String stringVal = stringVal();
        if ("null".equalsIgnoreCase(stringVal)) {
            this.token = 8;
        } else if ("new".equals(stringVal)) {
            this.token = 9;
        } else if ("true".equals(stringVal)) {
            this.token = 6;
        } else if ("false".equals(stringVal)) {
            this.token = 7;
        } else if ("undefined".equals(stringVal)) {
            this.token = 23;
        } else if ("Set".equals(stringVal)) {
            this.token = 21;
        } else if ("TreeSet".equals(stringVal)) {
            this.token = 22;
        } else {
            this.token = 18;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x00ce -> B:57:0x00cf). Please submit an issue!!! */
    @Override // com.alibaba.fastjson.parser.JSONLexer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int scanInt(char r14) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexerBase.scanInt(char):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0122  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x010b -> B:68:0x010c). Please submit an issue!!! */
    @Override // com.alibaba.fastjson.parser.JSONLexer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long scanLong(char r21) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexerBase.scanLong(char):long");
    }

    public final void scanNullOrNew() {
        scanNullOrNew(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cb  */
    @Override // com.alibaba.fastjson.parser.JSONLexer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void scanNumber() {
        /*
            Method dump skipped, instructions count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexerBase.scanNumber():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x0176, code lost:
        throw new com.alibaba.fastjson.JSONException("invalid escape character \\x" + r1 + r2);
     */
    @Override // com.alibaba.fastjson.parser.JSONLexer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void scanString() {
        /*
            Method dump skipped, instructions count: 482
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexerBase.scanString():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x012d, code lost:
        if (r1 != r18) goto L_0x013f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x012f, code lost:
        r16.bp += r3;
        r16.ch = charAt(r16.bp);
        r16.matchStat = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x013e, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x013f, code lost:
        r16.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0141, code lost:
        return;
     */
    @Override // com.alibaba.fastjson.parser.JSONLexer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void scanStringArray(java.util.Collection<java.lang.String> r17, char r18) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexerBase.scanStringArray(java.util.Collection, char):void");
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final String scanSymbol(SymbolTable symbolTable) {
        skipWhitespace();
        char c2 = this.ch;
        if (c2 == '\"') {
            return scanSymbol(symbolTable, '\"');
        }
        if (c2 == '\'') {
            if (isEnabled(Feature.AllowSingleQuotes)) {
                return scanSymbol(symbolTable, '\'');
            }
            throw new JSONException("syntax error");
        } else if (c2 == '}') {
            next();
            this.token = 13;
            return null;
        } else if (c2 == ',') {
            next();
            this.token = 16;
            return null;
        } else if (c2 == 26) {
            this.token = 20;
            return null;
        } else if (isEnabled(Feature.AllowUnQuotedFieldNames)) {
            return scanSymbolUnQuoted(symbolTable);
        } else {
            throw new JSONException("syntax error");
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final String scanSymbolUnQuoted(SymbolTable symbolTable) {
        boolean z = false;
        if (this.token == 1 && this.pos == 0 && this.bp == 1) {
            this.bp = 0;
        }
        boolean[] zArr = com.alibaba.fastjson.util.IOUtils.firstIdentifierFlags;
        int i2 = this.ch;
        if (i2 >= zArr.length || zArr[i2]) {
            z = true;
        }
        if (z) {
            boolean[] zArr2 = com.alibaba.fastjson.util.IOUtils.identifierFlags;
            this.np = this.bp;
            this.sp = 1;
            while (true) {
                char next = next();
                if (next < zArr2.length && !zArr2[next]) {
                    break;
                }
                i2 = (i2 * 31) + next;
                this.sp++;
            }
            this.ch = charAt(this.bp);
            this.token = 18;
            if (this.sp == 4 && i2 == 3392903 && charAt(this.np) == 'n' && charAt(this.np + 1) == 'u' && charAt(this.np + 2) == 'l' && charAt(this.np + 3) == 'l') {
                return null;
            }
            if (symbolTable == null) {
                return subString(this.np, this.sp);
            }
            return addSymbol(this.np, this.sp, i2, symbolTable);
        }
        throw new JSONException("illegal identifier : " + this.ch + info());
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public String scanSymbolWithSeperator(SymbolTable symbolTable, char c2) {
        this.matchStat = 0;
        char charAt = charAt(this.bp + 0);
        if (charAt == 'n') {
            if (charAt(this.bp + 1) != 'u' || charAt(this.bp + 1 + 1) != 'l' || charAt(this.bp + 1 + 2) != 'l') {
                this.matchStat = -1;
                return null;
            } else if (charAt(this.bp + 4) == c2) {
                this.bp += 5;
                this.ch = charAt(this.bp);
                this.matchStat = 3;
                return null;
            } else {
                this.matchStat = -1;
                return null;
            }
        } else if (charAt != '\"') {
            this.matchStat = -1;
            return null;
        } else {
            int i2 = 1;
            int i3 = 0;
            while (true) {
                int i4 = i2 + 1;
                char charAt2 = charAt(this.bp + i2);
                if (charAt2 == '\"') {
                    int i5 = this.bp;
                    int i6 = i5 + 0 + 1;
                    String addSymbol = addSymbol(i6, ((i5 + i4) - i6) - 1, i3, symbolTable);
                    int i7 = i4 + 1;
                    char charAt3 = charAt(this.bp + i4);
                    while (charAt3 != c2) {
                        if (isWhitespace(charAt3)) {
                            i7++;
                            charAt3 = charAt(this.bp + i7);
                        } else {
                            this.matchStat = -1;
                            return addSymbol;
                        }
                    }
                    this.bp += i7;
                    this.ch = charAt(this.bp);
                    this.matchStat = 3;
                    return addSymbol;
                }
                i3 = (i3 * 31) + charAt2;
                if (charAt2 == '\\') {
                    this.matchStat = -1;
                    return null;
                }
                i2 = i4;
            }
        }
    }

    public final void scanTrue() {
        if (this.ch == 't') {
            next();
            if (this.ch == 'r') {
                next();
                if (this.ch == 'u') {
                    next();
                    if (this.ch == 'e') {
                        next();
                        char c2 = this.ch;
                        if (c2 == ' ' || c2 == ',' || c2 == '}' || c2 == ']' || c2 == '\n' || c2 == '\r' || c2 == '\t' || c2 == 26 || c2 == '\f' || c2 == '\b' || c2 == ':' || c2 == '/') {
                            this.token = 6;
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

    public final int scanType(String str) {
        this.matchStat = 0;
        if (!charArrayCompare(typeFieldName)) {
            return -2;
        }
        int length = this.bp + typeFieldName.length;
        int length2 = str.length();
        for (int i2 = 0; i2 < length2; i2++) {
            if (str.charAt(i2) != charAt(length + i2)) {
                return -1;
            }
        }
        int i3 = length + length2;
        if (charAt(i3) != '\"') {
            return -1;
        }
        int i4 = i3 + 1;
        this.ch = charAt(i4);
        char c2 = this.ch;
        if (c2 == ',') {
            int i5 = i4 + 1;
            this.ch = charAt(i5);
            this.bp = i5;
            this.token = 16;
            return 3;
        }
        if (c2 == '}') {
            i4++;
            this.ch = charAt(i4);
            char c3 = this.ch;
            if (c3 == ',') {
                this.token = 16;
                i4++;
                this.ch = charAt(i4);
            } else if (c3 == ']') {
                this.token = 15;
                i4++;
                this.ch = charAt(i4);
            } else if (c3 == '}') {
                this.token = 13;
                i4++;
                this.ch = charAt(i4);
            } else if (c3 != 26) {
                return -1;
            } else {
                this.token = 20;
            }
            this.matchStat = 4;
        }
        this.bp = i4;
        return this.matchStat;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public String scanTypeName(SymbolTable symbolTable) {
        return null;
    }

    public UUID scanUUID(char c2) {
        int i2;
        char c3;
        UUID uuid;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        this.matchStat = 0;
        char charAt = charAt(this.bp + 0);
        if (charAt == '\"') {
            int indexOf = indexOf('\"', this.bp + 1);
            if (indexOf != -1) {
                int i16 = this.bp + 1;
                int i17 = indexOf - i16;
                char c4 = '9';
                char c5 = 'A';
                char c6 = 'a';
                char c7 = '0';
                if (i17 == 36) {
                    int i18 = 0;
                    long j = 0;
                    while (i18 < 8) {
                        char charAt2 = charAt(i16 + i18);
                        if (charAt2 < '0' || charAt2 > '9') {
                            if (charAt2 >= c6 && charAt2 <= 'f') {
                                i15 = charAt2 - 'a';
                            } else if (charAt2 < c5 || charAt2 > 'F') {
                                this.matchStat = -2;
                                return null;
                            } else {
                                i15 = charAt2 - 'A';
                            }
                            i14 = i15 + 10;
                        } else {
                            i14 = charAt2 - '0';
                        }
                        j = (j << 4) | i14;
                        i18++;
                        c5 = 'A';
                        c6 = 'a';
                    }
                    int i19 = 9;
                    while (i19 < 13) {
                        char charAt3 = charAt(i16 + i19);
                        if (charAt3 < '0' || charAt3 > c4) {
                            if (charAt3 >= 'a' && charAt3 <= 'f') {
                                i13 = charAt3 - 'a';
                            } else if (charAt3 < 'A' || charAt3 > 'F') {
                                this.matchStat = -2;
                                return null;
                            } else {
                                i13 = charAt3 - 'A';
                            }
                            i12 = i13 + 10;
                        } else {
                            i12 = charAt3 - '0';
                        }
                        j = (j << 4) | i12;
                        i19++;
                        indexOf = indexOf;
                        c4 = '9';
                    }
                    long j2 = j;
                    for (int i20 = 14; i20 < 18; i20++) {
                        char charAt4 = charAt(i16 + i20);
                        if (charAt4 < '0' || charAt4 > '9') {
                            if (charAt4 >= 'a' && charAt4 <= 'f') {
                                i11 = charAt4 - 'a';
                            } else if (charAt4 < 'A' || charAt4 > 'F') {
                                this.matchStat = -2;
                                return null;
                            } else {
                                i11 = charAt4 - 'A';
                            }
                            i10 = i11 + 10;
                        } else {
                            i10 = charAt4 - '0';
                        }
                        j2 = (j2 << 4) | i10;
                    }
                    int i21 = 19;
                    long j3 = 0;
                    while (i21 < 23) {
                        char charAt5 = charAt(i16 + i21);
                        if (charAt5 < c7 || charAt5 > '9') {
                            if (charAt5 >= 'a' && charAt5 <= 'f') {
                                i9 = charAt5 - 'a';
                            } else if (charAt5 < 'A' || charAt5 > 'F') {
                                this.matchStat = -2;
                                return null;
                            } else {
                                i9 = charAt5 - 'A';
                            }
                            i8 = i9 + 10;
                        } else {
                            i8 = charAt5 - '0';
                        }
                        j3 = (j3 << 4) | i8;
                        i21++;
                        c7 = '0';
                    }
                    long j4 = j3;
                    for (int i22 = 24; i22 < 36; i22++) {
                        char charAt6 = charAt(i16 + i22);
                        if (charAt6 < '0' || charAt6 > '9') {
                            if (charAt6 >= 'a' && charAt6 <= 'f') {
                                i7 = charAt6 - 'a';
                            } else if (charAt6 < 'A' || charAt6 > 'F') {
                                this.matchStat = -2;
                                return null;
                            } else {
                                i7 = charAt6 - 'A';
                            }
                            i6 = i7 + 10;
                        } else {
                            i6 = charAt6 - '0';
                        }
                        j4 = (j4 << 4) | i6;
                    }
                    uuid = new UUID(j2, j4);
                    int i23 = this.bp;
                    int i24 = (indexOf - (i23 + 1)) + 1 + 1;
                    i2 = i24 + 1;
                    c3 = charAt(i23 + i24);
                } else if (i17 == 32) {
                    long j5 = 0;
                    for (int i25 = 0; i25 < 16; i25++) {
                        char charAt7 = charAt(i16 + i25);
                        if (charAt7 < '0' || charAt7 > '9') {
                            if (charAt7 >= 'a' && charAt7 <= 'f') {
                                i5 = charAt7 - 'a';
                            } else if (charAt7 < 'A' || charAt7 > 'F') {
                                this.matchStat = -2;
                                return null;
                            } else {
                                i5 = charAt7 - 'A';
                            }
                            i4 = i5 + 10;
                        } else {
                            i4 = charAt7 - '0';
                        }
                        j5 = (j5 << 4) | i4;
                    }
                    long j6 = 0;
                    for (int i26 = 16; i26 < 32; i26++) {
                        char charAt8 = charAt(i16 + i26);
                        if (charAt8 >= '0' && charAt8 <= '9') {
                            i3 = charAt8 - '0';
                        } else if (charAt8 >= 'a' && charAt8 <= 'f') {
                            i3 = (charAt8 - 'a') + 10;
                        } else if (charAt8 < 'A' || charAt8 > 'F') {
                            this.matchStat = -2;
                            return null;
                        } else {
                            i3 = (charAt8 - 'A') + 10;
                            j6 = (j6 << 4) | i3;
                        }
                        j6 = (j6 << 4) | i3;
                    }
                    uuid = new UUID(j5, j6);
                    int i27 = this.bp;
                    int i28 = (indexOf - (i27 + 1)) + 1 + 1;
                    i2 = i28 + 1;
                    c3 = charAt(i27 + i28);
                } else {
                    this.matchStat = -1;
                    return null;
                }
            } else {
                throw new JSONException("unclosed str");
            }
        } else if (charAt == 'n' && charAt(this.bp + 1) == 'u' && charAt(this.bp + 2) == 'l' && charAt(this.bp + 3) == 'l') {
            i2 = 5;
            c3 = charAt(this.bp + 4);
            uuid = null;
        } else {
            this.matchStat = -1;
            return null;
        }
        if (c3 == ',') {
            this.bp += i2;
            this.ch = charAt(this.bp);
            this.matchStat = 3;
            return uuid;
        } else if (c3 == ']') {
            int i29 = i2 + 1;
            char charAt9 = charAt(this.bp + i2);
            if (charAt9 == ',') {
                this.token = 16;
                this.bp += i29;
                this.ch = charAt(this.bp);
            } else if (charAt9 == ']') {
                this.token = 15;
                this.bp += i29;
                this.ch = charAt(this.bp);
            } else if (charAt9 == '}') {
                this.token = 13;
                this.bp += i29;
                this.ch = charAt(this.bp);
            } else if (charAt9 == 26) {
                this.token = 20;
                this.bp += i29 - 1;
                this.ch = JSONLexer.EOI;
            } else {
                this.matchStat = -1;
                return null;
            }
            this.matchStat = 4;
            return uuid;
        } else {
            this.matchStat = -1;
            return null;
        }
    }

    public boolean seekArrayToItem(int i2) {
        throw new UnsupportedOperationException();
    }

    public int seekObjectToField(long j, boolean z) {
        throw new UnsupportedOperationException();
    }

    public int seekObjectToFieldDeepScan(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public void setFeatures(int i2) {
        this.features = i2;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public void setLocale(Locale locale) {
        this.locale = locale;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public void setTimeZone(TimeZone timeZone) {
        this.timeZone = timeZone;
    }

    public void setToken(int i2) {
        this.token = i2;
    }

    public void skipArray() {
        throw new UnsupportedOperationException();
    }

    public void skipComment() {
        char c2;
        next();
        char c3 = this.ch;
        if (c3 == '/') {
            do {
                next();
                c2 = this.ch;
                if (c2 == '\n') {
                    next();
                    return;
                }
            } while (c2 != 26);
        } else if (c3 == '*') {
            next();
            while (true) {
                char c4 = this.ch;
                if (c4 == 26) {
                    return;
                }
                if (c4 == '*') {
                    next();
                    if (this.ch == '/') {
                        next();
                        return;
                    }
                } else {
                    next();
                }
            }
        } else {
            throw new JSONException("invalid comment");
        }
    }

    public void skipObject() {
        throw new UnsupportedOperationException();
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final void skipWhitespace() {
        while (true) {
            char c2 = this.ch;
            if (c2 > '/') {
                return;
            }
            if (c2 == ' ' || c2 == '\r' || c2 == '\n' || c2 == '\t' || c2 == '\f' || c2 == '\b') {
                next();
            } else if (c2 == '/') {
                skipComment();
            } else {
                return;
            }
        }
    }

    public final String stringDefaultValue() {
        return this.stringDefaultValue;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public abstract String stringVal();

    public abstract String subString(int i2, int i3);

    public abstract char[] sub_chars(int i2, int i3);

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final int token() {
        return this.token;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final String tokenName() {
        return JSONToken.name(this.token);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final boolean isEnabled(int i2) {
        return (i2 & this.features) != 0;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final void nextTokenWithColon(int i2) {
        nextTokenWithChar(':');
    }

    public final void scanNullOrNew(boolean z) {
        char c2;
        if (this.ch == 'n') {
            next();
            char c3 = this.ch;
            if (c3 == 'u') {
                next();
                if (this.ch == 'l') {
                    next();
                    if (this.ch == 'l') {
                        next();
                        char c4 = this.ch;
                        if (c4 == ' ' || c4 == ',' || c4 == '}' || c4 == ']' || c4 == '\n' || c4 == '\r' || c4 == '\t' || c4 == 26 || ((c4 == ':' && z) || (c2 = this.ch) == '\f' || c2 == '\b')) {
                            this.token = 8;
                            return;
                        }
                        throw new JSONException("scan null error");
                    }
                    throw new JSONException("error parse null");
                }
                throw new JSONException("error parse null");
            } else if (c3 == 'e') {
                next();
                if (this.ch == 'w') {
                    next();
                    char c5 = this.ch;
                    if (c5 == ' ' || c5 == ',' || c5 == '}' || c5 == ']' || c5 == '\n' || c5 == '\r' || c5 == '\t' || c5 == 26 || c5 == '\f' || c5 == '\b') {
                        this.token = 9;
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

    public int seekObjectToField(long[] jArr) {
        throw new UnsupportedOperationException();
    }

    public void skipObject(boolean z) {
        throw new UnsupportedOperationException();
    }

    public final boolean isEnabled(int i2, int i3) {
        return ((this.features & i3) == 0 && (i2 & i3) == 0) ? false : true;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final String scanSymbol(SymbolTable symbolTable, char c2) {
        String str;
        this.np = this.bp;
        this.sp = 0;
        boolean z = false;
        int i2 = 0;
        while (true) {
            char next = next();
            if (next == c2) {
                this.token = 4;
                if (!z) {
                    int i3 = this.np;
                    str = addSymbol(i3 == -1 ? 0 : i3 + 1, this.sp, i2, symbolTable);
                } else {
                    str = symbolTable.addSymbol(this.sbuf, 0, this.sp, i2);
                }
                this.sp = 0;
                next();
                return str;
            } else if (next == 26) {
                throw new JSONException("unclosed.str");
            } else if (next == '\\') {
                if (!z) {
                    int i4 = this.sp;
                    char[] cArr = this.sbuf;
                    if (i4 >= cArr.length) {
                        int length = cArr.length * 2;
                        if (i4 <= length) {
                            i4 = length;
                        }
                        char[] cArr2 = new char[i4];
                        char[] cArr3 = this.sbuf;
                        System.arraycopy(cArr3, 0, cArr2, 0, cArr3.length);
                        this.sbuf = cArr2;
                    }
                    arrayCopy(this.np + 1, this.sbuf, 0, this.sp);
                    z = true;
                }
                char next2 = next();
                if (next2 == '\"') {
                    i2 = (i2 * 31) + 34;
                    putChar('\"');
                } else if (next2 != '\'') {
                    if (next2 != 'F') {
                        if (next2 == '\\') {
                            i2 = (i2 * 31) + 92;
                            putChar(IOUtils.DIR_SEPARATOR_WINDOWS);
                        } else if (next2 == 'b') {
                            i2 = (i2 * 31) + 8;
                            putChar('\b');
                        } else if (next2 != 'f') {
                            if (next2 == 'n') {
                                i2 = (i2 * 31) + 10;
                                putChar('\n');
                            } else if (next2 == 'r') {
                                i2 = (i2 * 31) + 13;
                                putChar('\r');
                            } else if (next2 != 'x') {
                                switch (next2) {
                                    case '/':
                                        i2 = (i2 * 31) + 47;
                                        putChar(IOUtils.DIR_SEPARATOR_UNIX);
                                        continue;
                                    case '0':
                                        i2 = (i2 * 31) + next2;
                                        putChar((char) 0);
                                        continue;
                                    case '1':
                                        i2 = (i2 * 31) + next2;
                                        putChar((char) 1);
                                        continue;
                                    case '2':
                                        i2 = (i2 * 31) + next2;
                                        putChar((char) 2);
                                        continue;
                                    case '3':
                                        i2 = (i2 * 31) + next2;
                                        putChar((char) 3);
                                        continue;
                                    case '4':
                                        i2 = (i2 * 31) + next2;
                                        putChar((char) 4);
                                        continue;
                                    case '5':
                                        i2 = (i2 * 31) + next2;
                                        putChar((char) 5);
                                        continue;
                                    case '6':
                                        i2 = (i2 * 31) + next2;
                                        putChar((char) 6);
                                        continue;
                                    case '7':
                                        i2 = (i2 * 31) + next2;
                                        putChar((char) 7);
                                        continue;
                                    default:
                                        switch (next2) {
                                            case 't':
                                                i2 = (i2 * 31) + 9;
                                                putChar('\t');
                                                continue;
                                            case 'u':
                                                int parseInt = Integer.parseInt(new String(new char[]{next(), next(), next(), next()}), 16);
                                                i2 = (i2 * 31) + parseInt;
                                                putChar((char) parseInt);
                                                continue;
                                            case 'v':
                                                i2 = (i2 * 31) + 11;
                                                putChar((char) 11);
                                                continue;
                                                continue;
                                            default:
                                                this.ch = next2;
                                                throw new JSONException("unclosed.str.lit");
                                        }
                                }
                            } else {
                                char next3 = next();
                                this.ch = next3;
                                char next4 = next();
                                this.ch = next4;
                                int[] iArr = digits;
                                char c3 = (char) ((iArr[next3] * 16) + iArr[next4]);
                                i2 = (i2 * 31) + c3;
                                putChar(c3);
                            }
                        }
                    }
                    i2 = (i2 * 31) + 12;
                    putChar('\f');
                } else {
                    i2 = (i2 * 31) + 39;
                    putChar('\'');
                }
            } else {
                i2 = (i2 * 31) + next;
                if (!z) {
                    this.sp++;
                } else {
                    int i5 = this.sp;
                    char[] cArr4 = this.sbuf;
                    if (i5 == cArr4.length) {
                        putChar(next);
                    } else {
                        this.sp = i5 + 1;
                        cArr4[i5] = next;
                    }
                }
            }
        }
    }

    public int matchField(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final void nextToken(int i2) {
        this.sp = 0;
        while (true) {
            if (i2 == 2) {
                char c2 = this.ch;
                if (c2 < '0' || c2 > '9') {
                    char c3 = this.ch;
                    if (c3 == '\"') {
                        this.pos = this.bp;
                        scanString();
                        return;
                    } else if (c3 == '[') {
                        this.token = 14;
                        next();
                        return;
                    } else if (c3 == '{') {
                        this.token = 12;
                        next();
                        return;
                    }
                } else {
                    this.pos = this.bp;
                    scanNumber();
                    return;
                }
            } else if (i2 == 4) {
                char c4 = this.ch;
                if (c4 == '\"') {
                    this.pos = this.bp;
                    scanString();
                    return;
                } else if (c4 < '0' || c4 > '9') {
                    char c5 = this.ch;
                    if (c5 == '[') {
                        this.token = 14;
                        next();
                        return;
                    } else if (c5 == '{') {
                        this.token = 12;
                        next();
                        return;
                    }
                } else {
                    this.pos = this.bp;
                    scanNumber();
                    return;
                }
            } else if (i2 == 12) {
                char c6 = this.ch;
                if (c6 == '{') {
                    this.token = 12;
                    next();
                    return;
                } else if (c6 == '[') {
                    this.token = 14;
                    next();
                    return;
                }
            } else if (i2 != 18) {
                if (i2 != 20) {
                    switch (i2) {
                        case 14:
                            char c7 = this.ch;
                            if (c7 == '[') {
                                this.token = 14;
                                next();
                                return;
                            } else if (c7 == '{') {
                                this.token = 12;
                                next();
                                return;
                            }
                            break;
                        case 15:
                            if (this.ch == ']') {
                                this.token = 15;
                                next();
                                return;
                            }
                            break;
                        case 16:
                            char c8 = this.ch;
                            if (c8 == ',') {
                                this.token = 16;
                                next();
                                return;
                            } else if (c8 == '}') {
                                this.token = 13;
                                next();
                                return;
                            } else if (c8 == ']') {
                                this.token = 15;
                                next();
                                return;
                            } else if (c8 == 26) {
                                this.token = 20;
                                return;
                            } else if (c8 == 'n') {
                                scanNullOrNew(false);
                                return;
                            }
                            break;
                    }
                }
                if (this.ch == 26) {
                    this.token = 20;
                    return;
                }
            } else {
                nextIdent();
                return;
            }
            char c9 = this.ch;
            if (c9 == ' ' || c9 == '\n' || c9 == '\r' || c9 == '\t' || c9 == '\f' || c9 == '\b') {
                next();
            } else {
                nextToken();
                return;
            }
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public String scanString(char c2) {
        this.matchStat = 0;
        char charAt = charAt(this.bp + 0);
        if (charAt != 'n') {
            int i2 = 1;
            while (charAt != '\"') {
                if (isWhitespace(charAt)) {
                    i2++;
                    charAt = charAt(this.bp + i2);
                } else {
                    this.matchStat = -1;
                    return stringDefaultValue();
                }
            }
            int i3 = this.bp + i2;
            int indexOf = indexOf('\"', i3);
            if (indexOf != -1) {
                String subString = subString(this.bp + i2, indexOf - i3);
                if (subString.indexOf(92) != -1) {
                    while (true) {
                        int i4 = 0;
                        for (int i5 = indexOf - 1; i5 >= 0 && charAt(i5) == '\\'; i5--) {
                            i4++;
                        }
                        if (i4 % 2 == 0) {
                            break;
                        }
                        indexOf = indexOf('\"', indexOf + 1);
                    }
                    int i6 = indexOf - i3;
                    subString = readString(sub_chars(this.bp + 1, i6), i6);
                }
                int i7 = i2 + (indexOf - i3) + 1;
                int i8 = i7 + 1;
                char charAt2 = charAt(this.bp + i7);
                while (charAt2 != c2) {
                    if (isWhitespace(charAt2)) {
                        i8++;
                        charAt2 = charAt(this.bp + i8);
                    } else {
                        if (charAt2 == ']') {
                            this.bp += i8;
                            this.ch = charAt(this.bp);
                            this.matchStat = -1;
                        }
                        return subString;
                    }
                }
                this.bp += i8;
                this.ch = charAt(this.bp);
                this.matchStat = 3;
                this.token = 16;
                return subString;
            }
            throw new JSONException("unclosed str");
        } else if (charAt(this.bp + 1) != 'u' || charAt(this.bp + 1 + 1) != 'l' || charAt(this.bp + 1 + 2) != 'l') {
            this.matchStat = -1;
            return null;
        } else if (charAt(this.bp + 4) == c2) {
            this.bp += 5;
            this.ch = charAt(this.bp);
            this.matchStat = 3;
            return null;
        } else {
            this.matchStat = -1;
            return null;
        }
    }

    public String[] scanFieldStringArray(char[] cArr, int i2, SymbolTable symbolTable) {
        throw new UnsupportedOperationException();
    }
}
