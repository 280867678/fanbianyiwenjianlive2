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

    /* renamed from: bp */
    public int f237bp;

    /* renamed from: ch */
    public char f238ch;
    public int eofPos;
    public int features;
    public boolean hasSpecial;

    /* renamed from: np */
    public int f239np;
    public int pos;
    public char[] sbuf;

    /* renamed from: sp */
    public int f240sp;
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
        for (int i = 48; i <= 57; i++) {
            digits[i] = i - 48;
        }
        for (int i2 = 97; i2 <= 102; i2++) {
            digits[i2] = (i2 - 97) + 10;
        }
        for (int i3 = 65; i3 <= 70; i3++) {
            digits[i3] = (i3 - 65) + 10;
        }
    }

    public JSONLexerBase(int i) {
        this.stringDefaultValue = null;
        this.features = i;
        if ((i & Feature.InitStringFieldAsEmpty.mask) != 0) {
            this.stringDefaultValue = "";
        }
        this.sbuf = SBUF_LOCAL.get();
        if (this.sbuf == null) {
            this.sbuf = new char[512];
        }
    }

    public static boolean isWhitespace(char c) {
        return c <= ' ' && (c == ' ' || c == '\n' || c == '\r' || c == '\t' || c == '\f' || c == '\b');
    }

    public static String readString(char[] cArr, int i) {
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
                if (c2 == '\"') {
                    i3++;
                    cArr2[i3] = '\"';
                } else if (c2 != '\'') {
                    if (c2 != 'F') {
                        if (c2 == '\\') {
                            i3++;
                            cArr2[i3] = IOUtils.DIR_SEPARATOR_WINDOWS;
                        } else if (c2 == 'b') {
                            i3++;
                            cArr2[i3] = '\b';
                        } else if (c2 != 'f') {
                            if (c2 == 'n') {
                                i3++;
                                cArr2[i3] = '\n';
                            } else if (c2 == 'r') {
                                i3++;
                                cArr2[i3] = '\r';
                            } else if (c2 != 'x') {
                                switch (c2) {
                                    case '/':
                                        i3++;
                                        cArr2[i3] = IOUtils.DIR_SEPARATOR_UNIX;
                                        break;
                                    case '0':
                                        i3++;
                                        cArr2[i3] = 0;
                                        break;
                                    case '1':
                                        i3++;
                                        cArr2[i3] = 1;
                                        break;
                                    case '2':
                                        i3++;
                                        cArr2[i3] = 2;
                                        break;
                                    case '3':
                                        i3++;
                                        cArr2[i3] = 3;
                                        break;
                                    case '4':
                                        i3++;
                                        cArr2[i3] = 4;
                                        break;
                                    case '5':
                                        i3++;
                                        cArr2[i3] = 5;
                                        break;
                                    case '6':
                                        i3++;
                                        cArr2[i3] = 6;
                                        break;
                                    case '7':
                                        i3++;
                                        cArr2[i3] = 7;
                                        break;
                                    default:
                                        switch (c2) {
                                            case 't':
                                                i3++;
                                                cArr2[i3] = '\t';
                                                break;
                                            case 'u':
                                                i3++;
                                                int i4 = i2 + 1;
                                                int i5 = i4 + 1;
                                                int i6 = i5 + 1;
                                                i2 = i6 + 1;
                                                cArr2[i3] = (char) Integer.parseInt(new String(new char[]{cArr[i4], cArr[i5], cArr[i6], cArr[i2]}), 16);
                                                break;
                                            case 'v':
                                                i3++;
                                                cArr2[i3] = 11;
                                                break;
                                            default:
                                                throw new JSONException("unclosed.str.lit");
                                        }
                                }
                            } else {
                                i3++;
                                int[] iArr = digits;
                                int i7 = i2 + 1;
                                i2 = i7 + 1;
                                cArr2[i3] = (char) ((iArr[cArr[i7]] * 16) + iArr[cArr[i2]]);
                            }
                        }
                    }
                    i3++;
                    cArr2[i3] = '\f';
                } else {
                    i3++;
                    cArr2[i3] = '\'';
                }
            }
            i2++;
        }
        return new String(cArr2, 0, i3);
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

    public abstract String addSymbol(int i, int i2, int i3, SymbolTable symbolTable);

    public abstract void arrayCopy(int i, char[] cArr, int i2, int i3);

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public abstract byte[] bytesValue();

    public abstract boolean charArrayCompare(char[] cArr);

    public abstract char charAt(int i);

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

    public abstract void copyTo(int i, int i2, char[] cArr);

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final Number decimalValue(boolean z) {
        char charAt = charAt((this.f239np + this.f240sp) - 1);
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
        } catch (NumberFormatException e) {
            throw new JSONException(e.getMessage() + ", " + info());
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
        return this.f238ch;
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

    public abstract int indexOf(char c, int i);

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public String info() {
        return "";
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final int intValue() {
        int i;
        boolean z;
        int i2 = 0;
        if (this.f239np == -1) {
            this.f239np = 0;
        }
        int i3 = this.f239np;
        int i4 = this.f240sp + i3;
        if (charAt(i3) == '-') {
            i3++;
            z = true;
            i = Integer.MIN_VALUE;
        } else {
            z = false;
            i = -2147483647;
        }
        if (i3 < i4) {
            i3++;
            i2 = -(charAt(i3) - '0');
        }
        while (i3 < i4) {
            int i5 = i3 + 1;
            char charAt = charAt(i3);
            if (charAt == 'L' || charAt == 'S' || charAt == 'B') {
                i3 = i5;
                break;
            }
            int i6 = charAt - '0';
            if (i2 >= -214748364) {
                int i7 = i2 * 10;
                if (i7 >= i + i6) {
                    i2 = i7 - i6;
                    i3 = i5;
                } else {
                    throw new NumberFormatException(numberString());
                }
            } else {
                throw new NumberFormatException(numberString());
            }
        }
        if (!z) {
            return -i2;
        }
        if (i3 > this.f239np + 1) {
            return i2;
        }
        throw new NumberFormatException(numberString());
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final Number integerValue() throws NumberFormatException {
        long j;
        long j2;
        boolean z = false;
        if (this.f239np == -1) {
            this.f239np = 0;
        }
        int i = this.f239np;
        int i2 = this.f240sp + i;
        char c = ' ';
        char charAt = charAt(i2 - 1);
        if (charAt == 'B') {
            i2--;
            c = 'B';
        } else if (charAt == 'L') {
            i2--;
            c = 'L';
        } else if (charAt == 'S') {
            i2--;
            c = 'S';
        }
        if (charAt(this.f239np) == '-') {
            j = Long.MIN_VALUE;
            i++;
            z = true;
        } else {
            j = -9223372036854775807L;
        }
        long j3 = -922337203685477580L;
        if (i < i2) {
            i++;
            j2 = -(charAt(i) - '0');
        } else {
            j2 = 0;
        }
        while (i < i2) {
            i++;
            int charAt2 = charAt(i) - '0';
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
        } else if (i <= this.f239np + 1) {
            throw new NumberFormatException(numberString());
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

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public boolean isBlankInput() {
        int i = 0;
        while (true) {
            char charAt = charAt(i);
            if (charAt == 26) {
                this.token = 20;
                return true;
            } else if (!isWhitespace(charAt)) {
                return false;
            } else {
                i++;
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
        return this.f240sp == 4 && charAt(this.f239np + 1) == '$' && charAt(this.f239np + 2) == 'r' && charAt(this.f239np + 3) == 'e' && charAt(this.f239np + 4) == 'f';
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
            int r0 = r15.f239np
            r1 = 0
            r2 = -1
            if (r0 != r2) goto L_0x0008
            r15.f239np = r1
        L_0x0008:
            int r0 = r15.f239np
            int r2 = r15.f240sp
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
            int r1 = r15.f239np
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
            if (!isWhitespace(this.f238ch)) {
                return false;
            }
            next();
        }
        this.f237bp += cArr.length;
        this.f238ch = charAt(this.f237bp);
        char c = this.f238ch;
        if (c == '{') {
            next();
            this.token = 12;
        } else if (c == '[') {
            next();
            this.token = 14;
        } else if (c == 'S' && charAt(this.f237bp + 1) == 'e' && charAt(this.f237bp + 2) == 't' && charAt(this.f237bp + 3) == '[') {
            this.f237bp += 3;
            this.f238ch = charAt(this.f237bp);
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
        } catch (Exception e) {
            throw new JSONException(e.getMessage(), e);
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public abstract char next();

    public final void nextIdent() {
        while (isWhitespace(this.f238ch)) {
            next();
        }
        char c = this.f238ch;
        if (c == '_' || c == '$' || Character.isLetter(c)) {
            scanIdent();
        } else {
            nextToken();
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final void nextToken() {
        this.f240sp = 0;
        while (true) {
            this.pos = this.f237bp;
            char c = this.f238ch;
            if (c == '/') {
                skipComment();
            } else if (c == '\"') {
                scanString();
                return;
            } else if (c == ',') {
                next();
                this.token = 16;
                return;
            } else if (c < '0' || c > '9') {
                char c2 = this.f238ch;
                if (c2 == '-') {
                    scanNumber();
                    return;
                }
                switch (c2) {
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
                            char c3 = this.f238ch;
                            if (c3 <= 31 || c3 == 127) {
                                next();
                                continue;
                            } else {
                                lexError("illegal.char", String.valueOf((int) c3));
                                next();
                                return;
                            }
                        } else if (this.token != 20) {
                            this.token = 20;
                            int i = this.f237bp;
                            this.pos = i;
                            this.eofPos = i;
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

    public final void nextTokenWithChar(char c) {
        this.f240sp = 0;
        while (true) {
            char c2 = this.f238ch;
            if (c2 == c) {
                next();
                nextToken();
                return;
            } else if (c2 == ' ' || c2 == '\n' || c2 == '\r' || c2 == '\t' || c2 == '\f' || c2 == '\b') {
                next();
            } else {
                throw new JSONException("not match " + c + " - " + this.f238ch + ", info : " + info());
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

    public final void putChar(char c) {
        int i = this.f240sp;
        char[] cArr = this.sbuf;
        if (i == cArr.length) {
            char[] cArr2 = new char[cArr.length * 2];
            System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
            this.sbuf = cArr2;
        }
        char[] cArr3 = this.sbuf;
        int i2 = this.f240sp;
        this.f240sp = i2 + 1;
        cArr3[i2] = c;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final void resetStringPosition() {
        this.f240sp = 0;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public boolean scanBoolean(char c) {
        boolean z = false;
        this.matchStat = 0;
        char charAt = charAt(this.f237bp + 0);
        int i = 2;
        if (charAt == 't') {
            if (charAt(this.f237bp + 1) == 'r' && charAt(this.f237bp + 1 + 1) == 'u' && charAt(this.f237bp + 1 + 2) == 'e') {
                charAt = charAt(this.f237bp + 4);
                z = true;
                i = 5;
            } else {
                this.matchStat = -1;
                return false;
            }
        } else if (charAt == 'f') {
            if (charAt(this.f237bp + 1) == 'a' && charAt(this.f237bp + 1 + 1) == 'l' && charAt(this.f237bp + 1 + 2) == 's' && charAt(this.f237bp + 1 + 3) == 'e') {
                charAt = charAt(this.f237bp + 5);
                i = 6;
            } else {
                this.matchStat = -1;
                return false;
            }
        } else if (charAt == '1') {
            charAt = charAt(this.f237bp + 1);
            z = true;
        } else if (charAt == '0') {
            charAt = charAt(this.f237bp + 1);
        } else {
            i = 1;
        }
        while (charAt != c) {
            if (isWhitespace(charAt)) {
                i++;
                charAt = charAt(this.f237bp + i);
            } else {
                this.matchStat = -1;
                return z;
            }
        }
        this.f237bp += i;
        this.f238ch = charAt(this.f237bp);
        this.matchStat = 3;
        return z;
    }

    public Date scanDate(char c) {
        int i;
        Date date;
        long j;
        boolean z = false;
        this.matchStat = 0;
        char charAt = charAt(this.f237bp + 0);
        if (charAt == '\"') {
            int indexOf = indexOf('\"', this.f237bp + 1);
            if (indexOf != -1) {
                int i2 = this.f237bp + 1;
                String subString = subString(i2, indexOf - i2);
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
                    int i5 = this.f237bp;
                    int i6 = indexOf - (i5 + 1);
                    subString = readString(sub_chars(i5 + 1, i6), i6);
                }
                int i7 = this.f237bp;
                int i8 = (indexOf - (i7 + 1)) + 1 + 1;
                i = i8 + 1;
                charAt = charAt(i7 + i8);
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
            char c2 = '9';
            int i9 = 2;
            if (charAt == '-' || (charAt >= '0' && charAt <= '9')) {
                if (charAt == '-') {
                    charAt = charAt(this.f237bp + 1);
                    z = true;
                } else {
                    i9 = 1;
                }
                if (charAt >= '0' && charAt <= '9') {
                    j = charAt - '0';
                    while (true) {
                        i = i9 + 1;
                        charAt = charAt(this.f237bp + i9);
                        if (charAt < '0' || charAt > c2) {
                            break;
                        }
                        j = (j * 10) + (charAt - '0');
                        i9 = i;
                        c2 = '9';
                    }
                } else {
                    j = 0;
                    i = i9;
                }
                if (j < 0) {
                    this.matchStat = -1;
                    return null;
                }
                if (z) {
                    j = -j;
                }
                date = new Date(j);
            } else if (charAt == 'n' && charAt(this.f237bp + 1) == 'u' && charAt(this.f237bp + 1 + 1) == 'l' && charAt(this.f237bp + 1 + 2) == 'l') {
                this.matchStat = 5;
                charAt = charAt(this.f237bp + 4);
                date = null;
                i = 5;
            } else {
                this.matchStat = -1;
                return null;
            }
        }
        if (charAt == ',') {
            this.f237bp += i;
            this.f238ch = charAt(this.f237bp);
            this.matchStat = 3;
            this.token = 16;
            return date;
        } else if (charAt == ']') {
            int i10 = i + 1;
            char charAt2 = charAt(this.f237bp + i);
            if (charAt2 == ',') {
                this.token = 16;
                this.f237bp += i10;
                this.f238ch = charAt(this.f237bp);
            } else if (charAt2 == ']') {
                this.token = 15;
                this.f237bp += i10;
                this.f238ch = charAt(this.f237bp);
            } else if (charAt2 == '}') {
                this.token = 13;
                this.f237bp += i10;
                this.f238ch = charAt(this.f237bp);
            } else if (charAt2 == 26) {
                this.token = 20;
                this.f237bp += i10 - 1;
                this.f238ch = JSONLexer.EOI;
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
    public Enum<?> scanEnum(Class<?> cls, SymbolTable symbolTable, char c) {
        String scanSymbolWithSeperator = scanSymbolWithSeperator(symbolTable, c);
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
        int i = length + 1;
        if (charAt(this.f237bp + length) != '\"') {
            this.matchStat = -1;
            return 0L;
        }
        long j = -3750763034362895579L;
        while (true) {
            int i2 = i + 1;
            char charAt = charAt(this.f237bp + i);
            if (charAt == '\"') {
                int i3 = i2 + 1;
                char charAt2 = charAt(this.f237bp + i2);
                if (charAt2 == ',') {
                    this.f237bp += i3;
                    this.f238ch = charAt(this.f237bp);
                    this.matchStat = 3;
                    return j;
                } else if (charAt2 == '}') {
                    int i4 = i3 + 1;
                    char charAt3 = charAt(this.f237bp + i3);
                    if (charAt3 == ',') {
                        this.token = 16;
                        this.f237bp += i4;
                        this.f238ch = charAt(this.f237bp);
                    } else if (charAt3 == ']') {
                        this.token = 15;
                        this.f237bp += i4;
                        this.f238ch = charAt(this.f237bp);
                    } else if (charAt3 == '}') {
                        this.token = 13;
                        this.f237bp += i4;
                        this.f238ch = charAt(this.f237bp);
                    } else if (charAt3 == 26) {
                        this.token = 20;
                        this.f237bp += i4 - 1;
                        this.f238ch = JSONLexer.EOI;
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
                i = i2;
            }
        }
    }

    public final void scanFalse() {
        if (this.f238ch == 'f') {
            next();
            if (this.f238ch == 'a') {
                next();
                if (this.f238ch == 'l') {
                    next();
                    if (this.f238ch == 's') {
                        next();
                        if (this.f238ch == 'e') {
                            next();
                            char c = this.f238ch;
                            if (c == ' ' || c == ',' || c == '}' || c == ']' || c == '\n' || c == '\r' || c == '\t' || c == 26 || c == '\f' || c == '\b' || c == ':' || c == '/') {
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
        int i;
        char charAt;
        boolean z;
        int i2;
        char c;
        int i3;
        BigInteger bigInteger;
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return null;
        }
        int length = cArr.length;
        int i4 = length + 1;
        char charAt2 = charAt(this.f237bp + length);
        boolean z2 = charAt2 == '\"';
        if (z2) {
            i4++;
            charAt2 = charAt(this.f237bp + i4);
        }
        boolean z3 = charAt2 == '-';
        if (z3) {
            i4++;
            charAt2 = charAt(this.f237bp + i4);
        }
        char c2 = '0';
        if (charAt2 >= '0' && charAt2 <= '9') {
            long j = charAt2 - '0';
            while (true) {
                i = i4 + 1;
                charAt = charAt(this.f237bp + i4);
                if (charAt < c2 || charAt > '9') {
                    break;
                }
                long j2 = (10 * j) + (charAt - '0');
                if (j2 < j) {
                    z = true;
                    break;
                }
                j = j2;
                i4 = i;
                c2 = '0';
            }
            z = false;
            if (!z2) {
                int i5 = this.f237bp;
                i3 = cArr.length + i5;
                i2 = ((i5 + i) - i3) - 1;
                c = charAt;
            } else if (charAt != '\"') {
                this.matchStat = -1;
                return null;
            } else {
                int i6 = i + 1;
                c = charAt(this.f237bp + i);
                int i7 = this.f237bp;
                i3 = cArr.length + i7 + 1;
                i2 = ((i7 + i6) - i3) - 2;
                i = i6;
            }
            if (!z && (i2 < 20 || (z3 && i2 < 21))) {
                if (z3) {
                    j = -j;
                }
                bigInteger = BigInteger.valueOf(j);
            } else if (i2 <= 65535) {
                bigInteger = new BigInteger(subString(i3, i2), 10);
            } else {
                throw new JSONException("scanInteger overflow");
            }
            if (c == ',') {
                this.f237bp += i;
                this.f238ch = charAt(this.f237bp);
                this.matchStat = 3;
                this.token = 16;
                return bigInteger;
            } else if (c == '}') {
                int i8 = i + 1;
                char charAt3 = charAt(this.f237bp + i);
                if (charAt3 == ',') {
                    this.token = 16;
                    this.f237bp += i8;
                    this.f238ch = charAt(this.f237bp);
                } else if (charAt3 == ']') {
                    this.token = 15;
                    this.f237bp += i8;
                    this.f238ch = charAt(this.f237bp);
                } else if (charAt3 == '}') {
                    this.token = 13;
                    this.f237bp += i8;
                    this.f238ch = charAt(this.f237bp);
                } else if (charAt3 == 26) {
                    this.token = 20;
                    this.f237bp += i8 - 1;
                    this.f238ch = JSONLexer.EOI;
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
        } else if (charAt2 == 'n' && charAt(this.f237bp + i4) == 'u' && charAt(this.f237bp + i4 + 1) == 'l' && charAt(this.f237bp + i4 + 2) == 'l') {
            this.matchStat = 5;
            int i9 = i4 + 3;
            int i10 = i9 + 1;
            char charAt4 = charAt(this.f237bp + i9);
            if (z2 && charAt4 == '\"') {
                i10++;
                charAt4 = charAt(this.f237bp + i10);
            }
            while (charAt4 != ',') {
                if (charAt4 == '}') {
                    this.f237bp += i10;
                    this.f238ch = charAt(this.f237bp);
                    this.matchStat = 5;
                    this.token = 13;
                    return null;
                } else if (isWhitespace(charAt4)) {
                    i10++;
                    charAt4 = charAt(this.f237bp + i10);
                } else {
                    this.matchStat = -1;
                    return null;
                }
            }
            this.f237bp += i10;
            this.f238ch = charAt(this.f237bp);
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
        int i;
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return false;
        }
        int length = cArr.length;
        int i2 = length + 1;
        char charAt = charAt(this.f237bp + length);
        if (charAt == 't') {
            int i3 = i2 + 1;
            if (charAt(this.f237bp + i2) != 'r') {
                this.matchStat = -1;
                return false;
            }
            int i4 = i3 + 1;
            if (charAt(this.f237bp + i3) != 'u') {
                this.matchStat = -1;
                return false;
            }
            i = i4 + 1;
            if (charAt(this.f237bp + i4) != 'e') {
                this.matchStat = -1;
                return false;
            }
            z = true;
        } else if (charAt == 'f') {
            int i5 = i2 + 1;
            if (charAt(this.f237bp + i2) != 'a') {
                this.matchStat = -1;
                return false;
            }
            int i6 = i5 + 1;
            if (charAt(this.f237bp + i5) != 'l') {
                this.matchStat = -1;
                return false;
            }
            int i7 = i6 + 1;
            if (charAt(this.f237bp + i6) != 's') {
                this.matchStat = -1;
                return false;
            }
            i = i7 + 1;
            if (charAt(this.f237bp + i7) != 'e') {
                this.matchStat = -1;
                return false;
            }
            z = false;
        } else {
            this.matchStat = -1;
            return false;
        }
        int i8 = i + 1;
        char charAt2 = charAt(this.f237bp + i);
        if (charAt2 == ',') {
            this.f237bp += i8;
            this.f238ch = charAt(this.f237bp);
            this.matchStat = 3;
            this.token = 16;
            return z;
        } else if (charAt2 == '}') {
            int i9 = i8 + 1;
            char charAt3 = charAt(this.f237bp + i8);
            if (charAt3 == ',') {
                this.token = 16;
                this.f237bp += i9;
                this.f238ch = charAt(this.f237bp);
            } else if (charAt3 == ']') {
                this.token = 15;
                this.f237bp += i9;
                this.f238ch = charAt(this.f237bp);
            } else if (charAt3 == '}') {
                this.token = 13;
                this.f237bp += i9;
                this.f238ch = charAt(this.f237bp);
            } else if (charAt3 == 26) {
                this.token = 20;
                this.f237bp += i9 - 1;
                this.f238ch = JSONLexer.EOI;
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
        int i;
        long j;
        int i2;
        char charAt;
        boolean z = false;
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return null;
        }
        int length = cArr.length;
        int i3 = length + 1;
        char charAt2 = charAt(this.f237bp + length);
        if (charAt2 == '\"') {
            int indexOf = indexOf('\"', this.f237bp + cArr.length + 1);
            if (indexOf != -1) {
                int length2 = this.f237bp + cArr.length + 1;
                String subString = subString(length2, indexOf - length2);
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
                    int i6 = this.f237bp;
                    int length3 = indexOf - ((cArr.length + i6) + 1);
                    subString = readString(sub_chars(i6 + cArr.length + 1, length3), length3);
                }
                int i7 = this.f237bp;
                int length4 = i3 + (indexOf - ((cArr.length + i7) + 1)) + 1;
                i = length4 + 1;
                charAt2 = charAt(i7 + length4);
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
                i3++;
                charAt2 = charAt(this.f237bp + i3);
                z = true;
            }
            if (charAt2 < '0' || charAt2 > '9') {
                i = i3;
                j = 0;
            } else {
                j = charAt2 - '0';
                while (true) {
                    i2 = i3 + 1;
                    charAt = charAt(this.f237bp + i3);
                    if (charAt < '0' || charAt > '9') {
                        break;
                    }
                    j = (j * 10) + (charAt - '0');
                    i3 = i2;
                }
                charAt2 = charAt;
                i = i2;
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
            this.f237bp += i;
            this.f238ch = charAt(this.f237bp);
            this.matchStat = 3;
            return date;
        } else if (charAt2 == '}') {
            int i8 = i + 1;
            char charAt3 = charAt(this.f237bp + i);
            if (charAt3 == ',') {
                this.token = 16;
                this.f237bp += i8;
                this.f238ch = charAt(this.f237bp);
            } else if (charAt3 == ']') {
                this.token = 15;
                this.f237bp += i8;
                this.f238ch = charAt(this.f237bp);
            } else if (charAt3 == '}') {
                this.token = 13;
                this.f237bp += i8;
                this.f238ch = charAt(this.f237bp);
            } else if (charAt3 == 26) {
                this.token = 20;
                this.f237bp += i8 - 1;
                this.f238ch = JSONLexer.EOI;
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
        int i;
        char charAt;
        boolean z;
        long j;
        int i2;
        char c;
        int i3;
        float f;
        int i4;
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return 0.0f;
        }
        int length = cArr.length;
        int i5 = length + 1;
        char charAt2 = charAt(this.f237bp + length);
        boolean z2 = charAt2 == '\"';
        if (z2) {
            i5++;
            charAt2 = charAt(this.f237bp + i5);
        }
        boolean z3 = charAt2 == '-';
        if (z3) {
            i5++;
            charAt2 = charAt(this.f237bp + i5);
        }
        if (charAt2 >= '0') {
            char c2 = '9';
            if (charAt2 <= '9') {
                long j2 = charAt2 - '0';
                while (true) {
                    i = i5 + 1;
                    charAt = charAt(this.f237bp + i5);
                    if (charAt < '0' || charAt > '9') {
                        break;
                    }
                    j2 = (j2 * 10) + (charAt - '0');
                    i5 = i;
                }
                if (charAt == '.') {
                    int i6 = i + 1;
                    char charAt3 = charAt(this.f237bp + i);
                    if (charAt3 < '0' || charAt3 > '9') {
                        this.matchStat = -1;
                        return 0.0f;
                    }
                    z = z2;
                    j2 = (j2 * 10) + (charAt3 - '0');
                    j = 10;
                    while (true) {
                        i4 = i6 + 1;
                        charAt = charAt(this.f237bp + i6);
                        if (charAt < '0' || charAt > c2) {
                            break;
                        }
                        j2 = (j2 * 10) + (charAt - '0');
                        j *= 10;
                        i6 = i4;
                        c2 = '9';
                    }
                    i = i4;
                } else {
                    z = z2;
                    j = 1;
                }
                boolean z4 = charAt == 'e' || charAt == 'E';
                if (z4) {
                    int i7 = i + 1;
                    char charAt4 = charAt(this.f237bp + i);
                    if (charAt4 == '+' || charAt4 == '-') {
                        i = i7 + 1;
                        charAt = charAt(this.f237bp + i7);
                    } else {
                        i = i7;
                        charAt = charAt4;
                    }
                    while (charAt >= '0' && charAt <= '9') {
                        i++;
                        charAt = charAt(this.f237bp + i);
                    }
                }
                if (!z) {
                    int i8 = this.f237bp;
                    i3 = cArr.length + i8;
                    i2 = ((i8 + i) - i3) - 1;
                    c = charAt;
                } else if (charAt != '\"') {
                    this.matchStat = -1;
                    return 0.0f;
                } else {
                    int i9 = i + 1;
                    c = charAt(this.f237bp + i);
                    int i10 = this.f237bp;
                    i3 = cArr.length + i10 + 1;
                    i2 = ((i10 + i9) - i3) - 2;
                    i = i9;
                }
                if (z4 || i2 >= 17) {
                    f = Float.parseFloat(subString(i3, i2));
                } else {
                    double d = j2;
                    double d2 = j;
                    Double.isNaN(d);
                    Double.isNaN(d2);
                    f = (float) (d / d2);
                    if (z3) {
                        f = -f;
                    }
                }
                if (c == ',') {
                    this.f237bp += i;
                    this.f238ch = charAt(this.f237bp);
                    this.matchStat = 3;
                    this.token = 16;
                    return f;
                } else if (c == '}') {
                    int i11 = i + 1;
                    char charAt5 = charAt(this.f237bp + i);
                    if (charAt5 == ',') {
                        this.token = 16;
                        this.f237bp += i11;
                        this.f238ch = charAt(this.f237bp);
                    } else if (charAt5 == ']') {
                        this.token = 15;
                        this.f237bp += i11;
                        this.f238ch = charAt(this.f237bp);
                    } else if (charAt5 == '}') {
                        this.token = 13;
                        this.f237bp += i11;
                        this.f238ch = charAt(this.f237bp);
                    } else if (charAt5 == 26) {
                        this.f237bp += i11 - 1;
                        this.token = 20;
                        this.f238ch = JSONLexer.EOI;
                    } else {
                        this.matchStat = -1;
                        return 0.0f;
                    }
                    this.matchStat = 4;
                    return f;
                } else {
                    this.matchStat = -1;
                    return 0.0f;
                }
            }
        }
        if (charAt2 == 'n' && charAt(this.f237bp + i5) == 'u' && charAt(this.f237bp + i5 + 1) == 'l' && charAt(this.f237bp + i5 + 2) == 'l') {
            this.matchStat = 5;
            int i12 = i5 + 3;
            int i13 = i12 + 1;
            char charAt6 = charAt(this.f237bp + i12);
            if (z2 && charAt6 == '\"') {
                i13++;
                charAt6 = charAt(this.f237bp + i13);
            }
            while (charAt6 != ',') {
                if (charAt6 == '}') {
                    this.f237bp += i13;
                    this.f238ch = charAt(this.f237bp);
                    this.matchStat = 5;
                    this.token = 13;
                    return 0.0f;
                } else if (isWhitespace(charAt6)) {
                    i13++;
                    charAt6 = charAt(this.f237bp + i13);
                } else {
                    this.matchStat = -1;
                    return 0.0f;
                }
            }
            this.f237bp += i13;
            this.f238ch = charAt(this.f237bp);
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
        r1 = charAt(r21.f237bp + r18);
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
        r1 = charAt(r21.f237bp + r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x016e, code lost:
        if (r1 != ']') goto L_0x017a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0170, code lost:
        r3 = r2 + 1;
        r2 = charAt(r21.f237bp + r2);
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
        int i;
        char charAt;
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return 0;
        }
        int length = cArr.length;
        int i2 = length + 1;
        char charAt2 = charAt(this.f237bp + length);
        boolean z = charAt2 == '-';
        if (z) {
            i2++;
            charAt2 = charAt(this.f237bp + i2);
        }
        if (charAt2 < '0' || charAt2 > '9') {
            this.matchStat = -1;
            return 0;
        }
        int i3 = charAt2 - '0';
        while (true) {
            i = i2 + 1;
            charAt = charAt(this.f237bp + i2);
            if (charAt < '0' || charAt > '9') {
                break;
            }
            i3 = (i3 * 10) + (charAt - '0');
            i2 = i;
        }
        if (charAt == '.') {
            this.matchStat = -1;
            return 0;
        } else if ((i3 < 0 || i > cArr.length + 14) && !(i3 == Integer.MIN_VALUE && i == 17 && z)) {
            this.matchStat = -1;
            return 0;
        } else if (charAt == ',') {
            this.f237bp += i;
            this.f238ch = charAt(this.f237bp);
            this.matchStat = 3;
            this.token = 16;
            return z ? -i3 : i3;
        } else if (charAt == '}') {
            int i4 = i + 1;
            char charAt3 = charAt(this.f237bp + i);
            if (charAt3 == ',') {
                this.token = 16;
                this.f237bp += i4;
                this.f238ch = charAt(this.f237bp);
            } else if (charAt3 == ']') {
                this.token = 15;
                this.f237bp += i4;
                this.f238ch = charAt(this.f237bp);
            } else if (charAt3 == '}') {
                this.token = 13;
                this.f237bp += i4;
                this.f238ch = charAt(this.f237bp);
            } else if (charAt3 == 26) {
                this.token = 20;
                this.f237bp += i4 - 1;
                this.f238ch = JSONLexer.EOI;
            } else {
                this.matchStat = -1;
                return 0;
            }
            this.matchStat = 4;
            return z ? -i3 : i3;
        } else {
            this.matchStat = -1;
            return 0;
        }
    }

    public final int[] scanFieldIntArray(char[] cArr) {
        int i;
        int i2;
        char c;
        int[] iArr;
        boolean z;
        int i3;
        char charAt;
        this.matchStat = 0;
        int[] iArr2 = null;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return null;
        }
        int length = cArr.length;
        int i4 = length + 1;
        if (charAt(this.f237bp + length) != '[') {
            this.matchStat = -2;
            return null;
        }
        int i5 = i4 + 1;
        char charAt2 = charAt(this.f237bp + i4);
        int[] iArr3 = new int[16];
        if (charAt2 == ']') {
            i = i5 + 1;
            c = charAt(this.f237bp + i5);
            i2 = 0;
        } else {
            int i6 = 0;
            while (true) {
                if (charAt2 == '-') {
                    i5++;
                    charAt2 = charAt(this.f237bp + i5);
                    z = true;
                } else {
                    z = false;
                }
                if (charAt2 < '0' || charAt2 > '9') {
                    break;
                }
                int i7 = charAt2 - '0';
                while (true) {
                    i3 = i5 + 1;
                    charAt = charAt(this.f237bp + i5);
                    if (charAt < '0' || charAt > '9') {
                        break;
                    }
                    i7 = (i7 * 10) + (charAt - '0');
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
                if (charAt == ',') {
                    i5 = i3 + 1;
                    charAt2 = charAt(this.f237bp + i3);
                    iArr2 = null;
                } else if (charAt == ']') {
                    i = i3 + 1;
                    c = charAt(this.f237bp + i3);
                    break;
                } else {
                    iArr2 = null;
                    charAt2 = charAt;
                    i5 = i3;
                }
                i6 = i2;
            }
            this.matchStat = -1;
            return iArr2;
        }
        if (i2 != iArr3.length) {
            iArr = new int[i2];
            System.arraycopy(iArr3, 0, iArr, 0, i2);
        } else {
            iArr = iArr3;
        }
        if (c == ',') {
            this.f237bp += i - 1;
            next();
            this.matchStat = 3;
            this.token = 16;
            return iArr;
        } else if (c == '}') {
            int i8 = i + 1;
            char charAt3 = charAt(this.f237bp + i);
            if (charAt3 == ',') {
                this.token = 16;
                this.f237bp += i8 - 1;
                next();
            } else if (charAt3 == ']') {
                this.token = 15;
                this.f237bp += i8 - 1;
                next();
            } else if (charAt3 == '}') {
                this.token = 13;
                this.f237bp += i8 - 1;
                next();
            } else if (charAt3 == 26) {
                this.f237bp += i8 - 1;
                this.token = 20;
                this.f238ch = JSONLexer.EOI;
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
        int i;
        int i2;
        char charAt;
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return 0L;
        }
        int length = cArr.length;
        int i3 = length + 1;
        char charAt2 = charAt(this.f237bp + length);
        if (charAt2 == '-') {
            i = i3 + 1;
            charAt2 = charAt(this.f237bp + i3);
            z = true;
        } else {
            i = i3;
            z = false;
        }
        if (charAt2 < '0' || charAt2 > '9') {
            this.matchStat = -1;
            return 0L;
        }
        long j = charAt2 - '0';
        while (true) {
            i2 = i + 1;
            charAt = charAt(this.f237bp + i);
            if (charAt < '0' || charAt > '9') {
                break;
            }
            j = (j * 10) + (charAt - '0');
            i = i2;
        }
        if (charAt == '.') {
            this.matchStat = -1;
            return 0L;
        }
        if (!(i2 - cArr.length < 21 && (j >= 0 || (j == Long.MIN_VALUE && z)))) {
            this.matchStat = -1;
            return 0L;
        } else if (charAt == ',') {
            this.f237bp += i2;
            this.f238ch = charAt(this.f237bp);
            this.matchStat = 3;
            this.token = 16;
            return z ? -j : j;
        } else if (charAt == '}') {
            int i4 = i2 + 1;
            char charAt3 = charAt(this.f237bp + i2);
            if (charAt3 == ',') {
                this.token = 16;
                this.f237bp += i4;
                this.f238ch = charAt(this.f237bp);
            } else if (charAt3 == ']') {
                this.token = 15;
                this.f237bp += i4;
                this.f238ch = charAt(this.f237bp);
            } else if (charAt3 == '}') {
                this.token = 13;
                this.f237bp += i4;
                this.f238ch = charAt(this.f237bp);
            } else if (charAt3 == 26) {
                this.token = 20;
                this.f237bp += i4 - 1;
                this.f238ch = JSONLexer.EOI;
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
        int i = length + 1;
        if (charAt(this.f237bp + length) != '\"') {
            this.matchStat = -1;
            return stringDefaultValue();
        }
        int indexOf = indexOf('\"', this.f237bp + cArr.length + 1);
        if (indexOf != -1) {
            int length2 = this.f237bp + cArr.length + 1;
            String subString = subString(length2, indexOf - length2);
            if (subString.indexOf(92) != -1) {
                while (true) {
                    int i2 = 0;
                    for (int i3 = indexOf - 1; i3 >= 0 && charAt(i3) == '\\'; i3--) {
                        i2++;
                    }
                    if (i2 % 2 == 0) {
                        break;
                    }
                    indexOf = indexOf('\"', indexOf + 1);
                }
                int i4 = this.f237bp;
                int length3 = indexOf - ((cArr.length + i4) + 1);
                subString = readString(sub_chars(i4 + cArr.length + 1, length3), length3);
            }
            int i5 = this.f237bp;
            int length4 = i + (indexOf - ((cArr.length + i5) + 1)) + 1;
            int i6 = length4 + 1;
            char charAt = charAt(i5 + length4);
            if (charAt == ',') {
                this.f237bp += i6;
                this.f238ch = charAt(this.f237bp);
                this.matchStat = 3;
                return subString;
            } else if (charAt == '}') {
                int i7 = i6 + 1;
                char charAt2 = charAt(this.f237bp + i6);
                if (charAt2 == ',') {
                    this.token = 16;
                    this.f237bp += i7;
                    this.f238ch = charAt(this.f237bp);
                } else if (charAt2 == ']') {
                    this.token = 15;
                    this.f237bp += i7;
                    this.f238ch = charAt(this.f237bp);
                } else if (charAt2 == '}') {
                    this.token = 13;
                    this.f237bp += i7;
                    this.f238ch = charAt(this.f237bp);
                } else if (charAt2 == 26) {
                    this.token = 20;
                    this.f237bp += i7 - 1;
                    this.f238ch = JSONLexer.EOI;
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
        r12 = charAt(r11.f237bp + r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00fa, code lost:
        if (r12 != ',') goto L_0x010d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00fc, code lost:
        r11.f237bp += r0;
        r11.f238ch = charAt(r11.f237bp);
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
        r12 = charAt(r11.f237bp + r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x011a, code lost:
        if (r12 != ',') goto L_0x012e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x011c, code lost:
        r11.token = 16;
        r11.f237bp += r6;
        r11.f238ch = charAt(r11.f237bp);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x012e, code lost:
        if (r12 != ']') goto L_0x0142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0130, code lost:
        r11.token = 15;
        r11.f237bp += r6;
        r11.f238ch = charAt(r11.f237bp);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0142, code lost:
        if (r12 != '}') goto L_0x0156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0144, code lost:
        r11.token = 13;
        r11.f237bp += r6;
        r11.f238ch = charAt(r11.f237bp);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0158, code lost:
        if (r12 != 26) goto L_0x016b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x015a, code lost:
        r11.f237bp += r6 - 1;
        r11.token = 20;
        r11.f238ch = com.alibaba.fastjson.parser.JSONLexer.EOI;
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
        int i = length + 1;
        if (charAt(this.f237bp + length) != '\"') {
            this.matchStat = -1;
            return 0L;
        }
        long j = -3750763034362895579L;
        while (true) {
            int i2 = i + 1;
            char charAt = charAt(this.f237bp + i);
            if (charAt == '\"') {
                int i3 = i2 + 1;
                char charAt2 = charAt(this.f237bp + i2);
                if (charAt2 == ',') {
                    this.f237bp += i3;
                    this.f238ch = charAt(this.f237bp);
                    this.matchStat = 3;
                    return j;
                } else if (charAt2 == '}') {
                    int i4 = i3 + 1;
                    char charAt3 = charAt(this.f237bp + i3);
                    if (charAt3 == ',') {
                        this.token = 16;
                        this.f237bp += i4;
                        this.f238ch = charAt(this.f237bp);
                    } else if (charAt3 == ']') {
                        this.token = 15;
                        this.f237bp += i4;
                        this.f238ch = charAt(this.f237bp);
                    } else if (charAt3 == '}') {
                        this.token = 13;
                        this.f237bp += i4;
                        this.f238ch = charAt(this.f237bp);
                    } else if (charAt3 == 26) {
                        this.token = 20;
                        this.f237bp += i4 - 1;
                        this.f238ch = JSONLexer.EOI;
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
                i = i2;
            }
        }
    }

    public UUID scanFieldUUID(char[] cArr) {
        int i;
        UUID uuid;
        char c;
        int i2;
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
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return null;
        }
        int length = cArr.length;
        int i15 = length + 1;
        char charAt = charAt(this.f237bp + length);
        char c2 = 4;
        if (charAt == '\"') {
            int indexOf = indexOf('\"', this.f237bp + cArr.length + 1);
            if (indexOf != -1) {
                int length2 = this.f237bp + cArr.length + 1;
                int i16 = indexOf - length2;
                char c3 = 'F';
                char c4 = 'f';
                char c5 = 'A';
                char c6 = 'a';
                char c7 = '0';
                if (i16 == 36) {
                    int i17 = 0;
                    long j = 0;
                    while (i17 < 8) {
                        char charAt2 = charAt(length2 + i17);
                        if (charAt2 < '0' || charAt2 > '9') {
                            if (charAt2 >= 'a' && charAt2 <= 'f') {
                                i14 = charAt2 - 'a';
                            } else if (charAt2 < c5 || charAt2 > c3) {
                                this.matchStat = -2;
                                return null;
                            } else {
                                i14 = charAt2 - 'A';
                            }
                            i13 = i14 + 10;
                        } else {
                            i13 = charAt2 - '0';
                        }
                        j = (j << 4) | i13;
                        i17++;
                        c5 = 'A';
                        c3 = 'F';
                    }
                    int i18 = 9;
                    while (i18 < 13) {
                        char charAt3 = charAt(length2 + i18);
                        if (charAt3 < '0' || charAt3 > '9') {
                            if (charAt3 >= 'a' && charAt3 <= c4) {
                                i12 = charAt3 - 'a';
                            } else if (charAt3 < 'A' || charAt3 > 'F') {
                                this.matchStat = -2;
                                return null;
                            } else {
                                i12 = charAt3 - 'A';
                            }
                            i11 = i12 + 10;
                        } else {
                            i11 = charAt3 - '0';
                        }
                        j = (j << 4) | i11;
                        i18++;
                        indexOf = indexOf;
                        c4 = 'f';
                    }
                    long j2 = j;
                    for (int i19 = 14; i19 < 18; i19++) {
                        char charAt4 = charAt(length2 + i19);
                        if (charAt4 < '0' || charAt4 > '9') {
                            if (charAt4 >= 'a' && charAt4 <= 'f') {
                                i10 = charAt4 - 'a';
                            } else if (charAt4 < 'A' || charAt4 > 'F') {
                                this.matchStat = -2;
                                return null;
                            } else {
                                i10 = charAt4 - 'A';
                            }
                            i9 = i10 + 10;
                        } else {
                            i9 = charAt4 - '0';
                        }
                        j2 = (j2 << 4) | i9;
                    }
                    int i20 = 19;
                    long j3 = 0;
                    while (i20 < 23) {
                        char charAt5 = charAt(length2 + i20);
                        if (charAt5 < '0' || charAt5 > '9') {
                            if (charAt5 >= 'a' && charAt5 <= 'f') {
                                i8 = charAt5 - 'a';
                            } else if (charAt5 < 'A' || charAt5 > 'F') {
                                this.matchStat = -2;
                                return null;
                            } else {
                                i8 = charAt5 - 'A';
                            }
                            i7 = i8 + 10;
                        } else {
                            i7 = charAt5 - '0';
                        }
                        j3 = (j3 << c2) | i7;
                        i20++;
                        j2 = j2;
                        c2 = 4;
                    }
                    long j4 = j3;
                    for (int i21 = 24; i21 < 36; i21++) {
                        char charAt6 = charAt(length2 + i21);
                        if (charAt6 < '0' || charAt6 > '9') {
                            if (charAt6 >= 'a' && charAt6 <= 'f') {
                                i5 = charAt6 - 'a';
                            } else if (charAt6 < 'A' || charAt6 > 'F') {
                                this.matchStat = -2;
                                return null;
                            } else {
                                i5 = charAt6 - 'A';
                            }
                            i6 = i5 + 10;
                        } else {
                            i6 = charAt6 - '0';
                        }
                        j4 = (j4 << 4) | i6;
                    }
                    uuid = new UUID(j2, j4);
                    int i22 = this.f237bp;
                    int length3 = i15 + (indexOf - ((cArr.length + i22) + 1)) + 1;
                    i = length3 + 1;
                    c = charAt(i22 + length3);
                } else if (i16 == 32) {
                    int i23 = 0;
                    long j5 = 0;
                    for (int i24 = 16; i23 < i24; i24 = 16) {
                        char charAt7 = charAt(length2 + i23);
                        if (charAt7 < '0' || charAt7 > '9') {
                            if (charAt7 >= 'a' && charAt7 <= 'f') {
                                i3 = charAt7 - 'a';
                            } else if (charAt7 < 'A' || charAt7 > 'F') {
                                this.matchStat = -2;
                                return null;
                            } else {
                                i3 = charAt7 - 'A';
                            }
                            i4 = i3 + 10;
                        } else {
                            i4 = charAt7 - '0';
                        }
                        j5 = (j5 << 4) | i4;
                        i23++;
                    }
                    int i25 = 16;
                    long j6 = 0;
                    while (i25 < 32) {
                        char charAt8 = charAt(length2 + i25);
                        if (charAt8 >= c7 && charAt8 <= '9') {
                            i2 = charAt8 - '0';
                        } else if (charAt8 >= c6 && charAt8 <= 'f') {
                            i2 = (charAt8 - 'a') + 10;
                        } else if (charAt8 < 'A' || charAt8 > 'F') {
                            this.matchStat = -2;
                            return null;
                        } else {
                            i2 = (charAt8 - 'A') + 10;
                        }
                        j6 = (j6 << 4) | i2;
                        i25++;
                        c7 = '0';
                        c6 = 'a';
                    }
                    uuid = new UUID(j5, j6);
                    int i26 = this.f237bp;
                    int length4 = i15 + (indexOf - ((cArr.length + i26) + 1)) + 1;
                    i = length4 + 1;
                    c = charAt(i26 + length4);
                } else {
                    this.matchStat = -1;
                    return null;
                }
            } else {
                throw new JSONException("unclosed str");
            }
        } else {
            if (charAt == 'n') {
                int i27 = i15 + 1;
                if (charAt(this.f237bp + i15) == 'u') {
                    int i28 = i27 + 1;
                    if (charAt(this.f237bp + i27) == 'l') {
                        int i29 = i28 + 1;
                        if (charAt(this.f237bp + i28) == 'l') {
                            i = i29 + 1;
                            c = charAt(this.f237bp + i29);
                            uuid = null;
                        }
                    }
                }
            }
            this.matchStat = -1;
            return null;
        }
        if (c == ',') {
            this.f237bp += i;
            this.f238ch = charAt(this.f237bp);
            this.matchStat = 3;
            return uuid;
        } else if (c == '}') {
            int i30 = i + 1;
            char charAt9 = charAt(this.f237bp + i);
            if (charAt9 == ',') {
                this.token = 16;
                this.f237bp += i30;
                this.f238ch = charAt(this.f237bp);
            } else if (charAt9 == ']') {
                this.token = 15;
                this.f237bp += i30;
                this.f238ch = charAt(this.f237bp);
            } else if (charAt9 == '}') {
                this.token = 13;
                this.f237bp += i30;
                this.f238ch = charAt(this.f237bp);
            } else if (charAt9 == 26) {
                this.token = 20;
                this.f237bp += i30 - 1;
                this.f238ch = JSONLexer.EOI;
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
        if (this.f238ch == 'x') {
            next();
            if (this.f238ch == '\'') {
                this.f239np = this.f237bp;
                next();
                if (this.f238ch == '\'') {
                    next();
                    this.token = 26;
                    return;
                }
                while (true) {
                    next = next();
                    if ((next < '0' || next > '9') && (next < 'A' || next > 'F')) {
                        break;
                    }
                    this.f240sp++;
                }
                if (next == '\'') {
                    this.f240sp++;
                    next();
                    this.token = 26;
                    return;
                }
                throw new JSONException("illegal state. " + next);
            }
            throw new JSONException("illegal state. " + this.f238ch);
        }
        throw new JSONException("illegal state. " + this.f238ch);
    }

    public final void scanIdent() {
        this.f239np = this.f237bp - 1;
        this.hasSpecial = false;
        do {
            this.f240sp++;
            next();
        } while (Character.isLetterOrDigit(this.f238ch));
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
        r16.f237bp += r3;
        r16.f238ch = charAt(r16.f237bp);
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
        char c = this.f238ch;
        if (c == '\"') {
            return scanSymbol(symbolTable, '\"');
        }
        if (c == '\'') {
            if (isEnabled(Feature.AllowSingleQuotes)) {
                return scanSymbol(symbolTable, '\'');
            }
            throw new JSONException("syntax error");
        } else if (c == '}') {
            next();
            this.token = 13;
            return null;
        } else if (c == ',') {
            next();
            this.token = 16;
            return null;
        } else if (c == 26) {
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
        if (this.token == 1 && this.pos == 0 && this.f237bp == 1) {
            this.f237bp = 0;
        }
        boolean[] zArr = com.alibaba.fastjson.util.IOUtils.firstIdentifierFlags;
        int i = this.f238ch;
        if (i >= zArr.length || zArr[i]) {
            z = true;
        }
        if (z) {
            boolean[] zArr2 = com.alibaba.fastjson.util.IOUtils.identifierFlags;
            this.f239np = this.f237bp;
            this.f240sp = 1;
            while (true) {
                char next = next();
                if (next < zArr2.length && !zArr2[next]) {
                    break;
                }
                i = (i * 31) + next;
                this.f240sp++;
            }
            this.f238ch = charAt(this.f237bp);
            this.token = 18;
            if (this.f240sp == 4 && i == 3392903 && charAt(this.f239np) == 'n' && charAt(this.f239np + 1) == 'u' && charAt(this.f239np + 2) == 'l' && charAt(this.f239np + 3) == 'l') {
                return null;
            }
            if (symbolTable == null) {
                return subString(this.f239np, this.f240sp);
            }
            return addSymbol(this.f239np, this.f240sp, i, symbolTable);
        }
        throw new JSONException("illegal identifier : " + this.f238ch + info());
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public String scanSymbolWithSeperator(SymbolTable symbolTable, char c) {
        this.matchStat = 0;
        char charAt = charAt(this.f237bp + 0);
        if (charAt == 'n') {
            if (charAt(this.f237bp + 1) != 'u' || charAt(this.f237bp + 1 + 1) != 'l' || charAt(this.f237bp + 1 + 2) != 'l') {
                this.matchStat = -1;
                return null;
            } else if (charAt(this.f237bp + 4) == c) {
                this.f237bp += 5;
                this.f238ch = charAt(this.f237bp);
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
            int i = 1;
            int i2 = 0;
            while (true) {
                int i3 = i + 1;
                char charAt2 = charAt(this.f237bp + i);
                if (charAt2 == '\"') {
                    int i4 = this.f237bp;
                    int i5 = i4 + 0 + 1;
                    String addSymbol = addSymbol(i5, ((i4 + i3) - i5) - 1, i2, symbolTable);
                    int i6 = i3 + 1;
                    char charAt3 = charAt(this.f237bp + i3);
                    while (charAt3 != c) {
                        if (isWhitespace(charAt3)) {
                            i6++;
                            charAt3 = charAt(this.f237bp + i6);
                        } else {
                            this.matchStat = -1;
                            return addSymbol;
                        }
                    }
                    this.f237bp += i6;
                    this.f238ch = charAt(this.f237bp);
                    this.matchStat = 3;
                    return addSymbol;
                }
                i2 = (i2 * 31) + charAt2;
                if (charAt2 == '\\') {
                    this.matchStat = -1;
                    return null;
                }
                i = i3;
            }
        }
    }

    public final void scanTrue() {
        if (this.f238ch == 't') {
            next();
            if (this.f238ch == 'r') {
                next();
                if (this.f238ch == 'u') {
                    next();
                    if (this.f238ch == 'e') {
                        next();
                        char c = this.f238ch;
                        if (c == ' ' || c == ',' || c == '}' || c == ']' || c == '\n' || c == '\r' || c == '\t' || c == 26 || c == '\f' || c == '\b' || c == ':' || c == '/') {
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
        int length = this.f237bp + typeFieldName.length;
        int length2 = str.length();
        for (int i = 0; i < length2; i++) {
            if (str.charAt(i) != charAt(length + i)) {
                return -1;
            }
        }
        int i2 = length + length2;
        if (charAt(i2) != '\"') {
            return -1;
        }
        int i3 = i2 + 1;
        this.f238ch = charAt(i3);
        char c = this.f238ch;
        if (c == ',') {
            int i4 = i3 + 1;
            this.f238ch = charAt(i4);
            this.f237bp = i4;
            this.token = 16;
            return 3;
        }
        if (c == '}') {
            i3++;
            this.f238ch = charAt(i3);
            char c2 = this.f238ch;
            if (c2 == ',') {
                this.token = 16;
                i3++;
                this.f238ch = charAt(i3);
            } else if (c2 == ']') {
                this.token = 15;
                i3++;
                this.f238ch = charAt(i3);
            } else if (c2 == '}') {
                this.token = 13;
                i3++;
                this.f238ch = charAt(i3);
            } else if (c2 != 26) {
                return -1;
            } else {
                this.token = 20;
            }
            this.matchStat = 4;
        }
        this.f237bp = i3;
        return this.matchStat;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public String scanTypeName(SymbolTable symbolTable) {
        return null;
    }

    public UUID scanUUID(char c) {
        int i;
        char c2;
        UUID uuid;
        int i2;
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
        this.matchStat = 0;
        char charAt = charAt(this.f237bp + 0);
        if (charAt == '\"') {
            int indexOf = indexOf('\"', this.f237bp + 1);
            if (indexOf != -1) {
                int i15 = this.f237bp + 1;
                int i16 = indexOf - i15;
                char c3 = '9';
                char c4 = 'A';
                char c5 = 'a';
                char c6 = '0';
                if (i16 == 36) {
                    int i17 = 0;
                    long j = 0;
                    while (i17 < 8) {
                        char charAt2 = charAt(i15 + i17);
                        if (charAt2 < '0' || charAt2 > '9') {
                            if (charAt2 >= c5 && charAt2 <= 'f') {
                                i14 = charAt2 - 'a';
                            } else if (charAt2 < c4 || charAt2 > 'F') {
                                this.matchStat = -2;
                                return null;
                            } else {
                                i14 = charAt2 - 'A';
                            }
                            i13 = i14 + 10;
                        } else {
                            i13 = charAt2 - '0';
                        }
                        j = (j << 4) | i13;
                        i17++;
                        c4 = 'A';
                        c5 = 'a';
                    }
                    int i18 = 9;
                    while (i18 < 13) {
                        char charAt3 = charAt(i15 + i18);
                        if (charAt3 < '0' || charAt3 > c3) {
                            if (charAt3 >= 'a' && charAt3 <= 'f') {
                                i12 = charAt3 - 'a';
                            } else if (charAt3 < 'A' || charAt3 > 'F') {
                                this.matchStat = -2;
                                return null;
                            } else {
                                i12 = charAt3 - 'A';
                            }
                            i11 = i12 + 10;
                        } else {
                            i11 = charAt3 - '0';
                        }
                        j = (j << 4) | i11;
                        i18++;
                        indexOf = indexOf;
                        c3 = '9';
                    }
                    long j2 = j;
                    for (int i19 = 14; i19 < 18; i19++) {
                        char charAt4 = charAt(i15 + i19);
                        if (charAt4 < '0' || charAt4 > '9') {
                            if (charAt4 >= 'a' && charAt4 <= 'f') {
                                i10 = charAt4 - 'a';
                            } else if (charAt4 < 'A' || charAt4 > 'F') {
                                this.matchStat = -2;
                                return null;
                            } else {
                                i10 = charAt4 - 'A';
                            }
                            i9 = i10 + 10;
                        } else {
                            i9 = charAt4 - '0';
                        }
                        j2 = (j2 << 4) | i9;
                    }
                    int i20 = 19;
                    long j3 = 0;
                    while (i20 < 23) {
                        char charAt5 = charAt(i15 + i20);
                        if (charAt5 < c6 || charAt5 > '9') {
                            if (charAt5 >= 'a' && charAt5 <= 'f') {
                                i8 = charAt5 - 'a';
                            } else if (charAt5 < 'A' || charAt5 > 'F') {
                                this.matchStat = -2;
                                return null;
                            } else {
                                i8 = charAt5 - 'A';
                            }
                            i7 = i8 + 10;
                        } else {
                            i7 = charAt5 - '0';
                        }
                        j3 = (j3 << 4) | i7;
                        i20++;
                        c6 = '0';
                    }
                    long j4 = j3;
                    for (int i21 = 24; i21 < 36; i21++) {
                        char charAt6 = charAt(i15 + i21);
                        if (charAt6 < '0' || charAt6 > '9') {
                            if (charAt6 >= 'a' && charAt6 <= 'f') {
                                i6 = charAt6 - 'a';
                            } else if (charAt6 < 'A' || charAt6 > 'F') {
                                this.matchStat = -2;
                                return null;
                            } else {
                                i6 = charAt6 - 'A';
                            }
                            i5 = i6 + 10;
                        } else {
                            i5 = charAt6 - '0';
                        }
                        j4 = (j4 << 4) | i5;
                    }
                    uuid = new UUID(j2, j4);
                    int i22 = this.f237bp;
                    int i23 = (indexOf - (i22 + 1)) + 1 + 1;
                    i = i23 + 1;
                    c2 = charAt(i22 + i23);
                } else if (i16 == 32) {
                    long j5 = 0;
                    for (int i24 = 0; i24 < 16; i24++) {
                        char charAt7 = charAt(i15 + i24);
                        if (charAt7 < '0' || charAt7 > '9') {
                            if (charAt7 >= 'a' && charAt7 <= 'f') {
                                i4 = charAt7 - 'a';
                            } else if (charAt7 < 'A' || charAt7 > 'F') {
                                this.matchStat = -2;
                                return null;
                            } else {
                                i4 = charAt7 - 'A';
                            }
                            i3 = i4 + 10;
                        } else {
                            i3 = charAt7 - '0';
                        }
                        j5 = (j5 << 4) | i3;
                    }
                    long j6 = 0;
                    for (int i25 = 16; i25 < 32; i25++) {
                        char charAt8 = charAt(i15 + i25);
                        if (charAt8 >= '0' && charAt8 <= '9') {
                            i2 = charAt8 - '0';
                        } else if (charAt8 >= 'a' && charAt8 <= 'f') {
                            i2 = (charAt8 - 'a') + 10;
                        } else if (charAt8 < 'A' || charAt8 > 'F') {
                            this.matchStat = -2;
                            return null;
                        } else {
                            i2 = (charAt8 - 'A') + 10;
                            j6 = (j6 << 4) | i2;
                        }
                        j6 = (j6 << 4) | i2;
                    }
                    uuid = new UUID(j5, j6);
                    int i26 = this.f237bp;
                    int i27 = (indexOf - (i26 + 1)) + 1 + 1;
                    i = i27 + 1;
                    c2 = charAt(i26 + i27);
                } else {
                    this.matchStat = -1;
                    return null;
                }
            } else {
                throw new JSONException("unclosed str");
            }
        } else if (charAt == 'n' && charAt(this.f237bp + 1) == 'u' && charAt(this.f237bp + 2) == 'l' && charAt(this.f237bp + 3) == 'l') {
            i = 5;
            c2 = charAt(this.f237bp + 4);
            uuid = null;
        } else {
            this.matchStat = -1;
            return null;
        }
        if (c2 == ',') {
            this.f237bp += i;
            this.f238ch = charAt(this.f237bp);
            this.matchStat = 3;
            return uuid;
        } else if (c2 == ']') {
            int i28 = i + 1;
            char charAt9 = charAt(this.f237bp + i);
            if (charAt9 == ',') {
                this.token = 16;
                this.f237bp += i28;
                this.f238ch = charAt(this.f237bp);
            } else if (charAt9 == ']') {
                this.token = 15;
                this.f237bp += i28;
                this.f238ch = charAt(this.f237bp);
            } else if (charAt9 == '}') {
                this.token = 13;
                this.f237bp += i28;
                this.f238ch = charAt(this.f237bp);
            } else if (charAt9 == 26) {
                this.token = 20;
                this.f237bp += i28 - 1;
                this.f238ch = JSONLexer.EOI;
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

    public boolean seekArrayToItem(int i) {
        throw new UnsupportedOperationException();
    }

    public int seekObjectToField(long j, boolean z) {
        throw new UnsupportedOperationException();
    }

    public int seekObjectToFieldDeepScan(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public void setFeatures(int i) {
        this.features = i;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public void setLocale(Locale locale) {
        this.locale = locale;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public void setTimeZone(TimeZone timeZone) {
        this.timeZone = timeZone;
    }

    public void setToken(int i) {
        this.token = i;
    }

    public void skipArray() {
        throw new UnsupportedOperationException();
    }

    public void skipComment() {
        char c;
        next();
        char c2 = this.f238ch;
        if (c2 == '/') {
            do {
                next();
                c = this.f238ch;
                if (c == '\n') {
                    next();
                    return;
                }
            } while (c != 26);
        } else if (c2 == '*') {
            next();
            while (true) {
                char c3 = this.f238ch;
                if (c3 == 26) {
                    return;
                }
                if (c3 == '*') {
                    next();
                    if (this.f238ch == '/') {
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
            char c = this.f238ch;
            if (c > '/') {
                return;
            }
            if (c == ' ' || c == '\r' || c == '\n' || c == '\t' || c == '\f' || c == '\b') {
                next();
            } else if (c == '/') {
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

    public abstract String subString(int i, int i2);

    public abstract char[] sub_chars(int i, int i2);

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final int token() {
        return this.token;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final String tokenName() {
        return JSONToken.name(this.token);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final boolean isEnabled(int i) {
        return (i & this.features) != 0;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final void nextTokenWithColon(int i) {
        nextTokenWithChar(':');
    }

    public final void scanNullOrNew(boolean z) {
        char c;
        if (this.f238ch == 'n') {
            next();
            char c2 = this.f238ch;
            if (c2 == 'u') {
                next();
                if (this.f238ch == 'l') {
                    next();
                    if (this.f238ch == 'l') {
                        next();
                        char c3 = this.f238ch;
                        if (c3 == ' ' || c3 == ',' || c3 == '}' || c3 == ']' || c3 == '\n' || c3 == '\r' || c3 == '\t' || c3 == 26 || ((c3 == ':' && z) || (c = this.f238ch) == '\f' || c == '\b')) {
                            this.token = 8;
                            return;
                        }
                        throw new JSONException("scan null error");
                    }
                    throw new JSONException("error parse null");
                }
                throw new JSONException("error parse null");
            } else if (c2 == 'e') {
                next();
                if (this.f238ch == 'w') {
                    next();
                    char c4 = this.f238ch;
                    if (c4 == ' ' || c4 == ',' || c4 == '}' || c4 == ']' || c4 == '\n' || c4 == '\r' || c4 == '\t' || c4 == 26 || c4 == '\f' || c4 == '\b') {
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

    public final boolean isEnabled(int i, int i2) {
        return ((this.features & i2) == 0 && (i & i2) == 0) ? false : true;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final String scanSymbol(SymbolTable symbolTable, char c) {
        String str;
        this.f239np = this.f237bp;
        this.f240sp = 0;
        boolean z = false;
        int i = 0;
        while (true) {
            char next = next();
            if (next == c) {
                this.token = 4;
                if (!z) {
                    int i2 = this.f239np;
                    str = addSymbol(i2 == -1 ? 0 : i2 + 1, this.f240sp, i, symbolTable);
                } else {
                    str = symbolTable.addSymbol(this.sbuf, 0, this.f240sp, i);
                }
                this.f240sp = 0;
                next();
                return str;
            } else if (next == 26) {
                throw new JSONException("unclosed.str");
            } else if (next == '\\') {
                if (!z) {
                    int i3 = this.f240sp;
                    char[] cArr = this.sbuf;
                    if (i3 >= cArr.length) {
                        int length = cArr.length * 2;
                        if (i3 <= length) {
                            i3 = length;
                        }
                        char[] cArr2 = new char[i3];
                        char[] cArr3 = this.sbuf;
                        System.arraycopy(cArr3, 0, cArr2, 0, cArr3.length);
                        this.sbuf = cArr2;
                    }
                    arrayCopy(this.f239np + 1, this.sbuf, 0, this.f240sp);
                    z = true;
                }
                char next2 = next();
                if (next2 == '\"') {
                    i = (i * 31) + 34;
                    putChar('\"');
                } else if (next2 != '\'') {
                    if (next2 != 'F') {
                        if (next2 == '\\') {
                            i = (i * 31) + 92;
                            putChar(IOUtils.DIR_SEPARATOR_WINDOWS);
                        } else if (next2 == 'b') {
                            i = (i * 31) + 8;
                            putChar('\b');
                        } else if (next2 != 'f') {
                            if (next2 == 'n') {
                                i = (i * 31) + 10;
                                putChar('\n');
                            } else if (next2 == 'r') {
                                i = (i * 31) + 13;
                                putChar('\r');
                            } else if (next2 != 'x') {
                                switch (next2) {
                                    case '/':
                                        i = (i * 31) + 47;
                                        putChar(IOUtils.DIR_SEPARATOR_UNIX);
                                        continue;
                                    case '0':
                                        i = (i * 31) + next2;
                                        putChar((char) 0);
                                        continue;
                                    case '1':
                                        i = (i * 31) + next2;
                                        putChar((char) 1);
                                        continue;
                                    case '2':
                                        i = (i * 31) + next2;
                                        putChar((char) 2);
                                        continue;
                                    case '3':
                                        i = (i * 31) + next2;
                                        putChar((char) 3);
                                        continue;
                                    case '4':
                                        i = (i * 31) + next2;
                                        putChar((char) 4);
                                        continue;
                                    case '5':
                                        i = (i * 31) + next2;
                                        putChar((char) 5);
                                        continue;
                                    case '6':
                                        i = (i * 31) + next2;
                                        putChar((char) 6);
                                        continue;
                                    case '7':
                                        i = (i * 31) + next2;
                                        putChar((char) 7);
                                        continue;
                                    default:
                                        switch (next2) {
                                            case 't':
                                                i = (i * 31) + 9;
                                                putChar('\t');
                                                continue;
                                            case 'u':
                                                int parseInt = Integer.parseInt(new String(new char[]{next(), next(), next(), next()}), 16);
                                                i = (i * 31) + parseInt;
                                                putChar((char) parseInt);
                                                continue;
                                            case 'v':
                                                i = (i * 31) + 11;
                                                putChar((char) 11);
                                                continue;
                                                continue;
                                            default:
                                                this.f238ch = next2;
                                                throw new JSONException("unclosed.str.lit");
                                        }
                                }
                            } else {
                                char next3 = next();
                                this.f238ch = next3;
                                char next4 = next();
                                this.f238ch = next4;
                                int[] iArr = digits;
                                char c2 = (char) ((iArr[next3] * 16) + iArr[next4]);
                                i = (i * 31) + c2;
                                putChar(c2);
                            }
                        }
                    }
                    i = (i * 31) + 12;
                    putChar('\f');
                } else {
                    i = (i * 31) + 39;
                    putChar('\'');
                }
            } else {
                i = (i * 31) + next;
                if (!z) {
                    this.f240sp++;
                } else {
                    int i4 = this.f240sp;
                    char[] cArr4 = this.sbuf;
                    if (i4 == cArr4.length) {
                        putChar(next);
                    } else {
                        this.f240sp = i4 + 1;
                        cArr4[i4] = next;
                    }
                }
            }
        }
    }

    public int matchField(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final void nextToken(int i) {
        this.f240sp = 0;
        while (true) {
            if (i == 2) {
                char c = this.f238ch;
                if (c < '0' || c > '9') {
                    char c2 = this.f238ch;
                    if (c2 == '\"') {
                        this.pos = this.f237bp;
                        scanString();
                        return;
                    } else if (c2 == '[') {
                        this.token = 14;
                        next();
                        return;
                    } else if (c2 == '{') {
                        this.token = 12;
                        next();
                        return;
                    }
                } else {
                    this.pos = this.f237bp;
                    scanNumber();
                    return;
                }
            } else if (i == 4) {
                char c3 = this.f238ch;
                if (c3 == '\"') {
                    this.pos = this.f237bp;
                    scanString();
                    return;
                } else if (c3 < '0' || c3 > '9') {
                    char c4 = this.f238ch;
                    if (c4 == '[') {
                        this.token = 14;
                        next();
                        return;
                    } else if (c4 == '{') {
                        this.token = 12;
                        next();
                        return;
                    }
                } else {
                    this.pos = this.f237bp;
                    scanNumber();
                    return;
                }
            } else if (i == 12) {
                char c5 = this.f238ch;
                if (c5 == '{') {
                    this.token = 12;
                    next();
                    return;
                } else if (c5 == '[') {
                    this.token = 14;
                    next();
                    return;
                }
            } else if (i != 18) {
                if (i != 20) {
                    switch (i) {
                        case 14:
                            char c6 = this.f238ch;
                            if (c6 == '[') {
                                this.token = 14;
                                next();
                                return;
                            } else if (c6 == '{') {
                                this.token = 12;
                                next();
                                return;
                            }
                            break;
                        case 15:
                            if (this.f238ch == ']') {
                                this.token = 15;
                                next();
                                return;
                            }
                            break;
                        case 16:
                            char c7 = this.f238ch;
                            if (c7 == ',') {
                                this.token = 16;
                                next();
                                return;
                            } else if (c7 == '}') {
                                this.token = 13;
                                next();
                                return;
                            } else if (c7 == ']') {
                                this.token = 15;
                                next();
                                return;
                            } else if (c7 == 26) {
                                this.token = 20;
                                return;
                            } else if (c7 == 'n') {
                                scanNullOrNew(false);
                                return;
                            }
                            break;
                    }
                }
                if (this.f238ch == 26) {
                    this.token = 20;
                    return;
                }
            } else {
                nextIdent();
                return;
            }
            char c8 = this.f238ch;
            if (c8 == ' ' || c8 == '\n' || c8 == '\r' || c8 == '\t' || c8 == '\f' || c8 == '\b') {
                next();
            } else {
                nextToken();
                return;
            }
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public String scanString(char c) {
        this.matchStat = 0;
        char charAt = charAt(this.f237bp + 0);
        if (charAt != 'n') {
            int i = 1;
            while (charAt != '\"') {
                if (isWhitespace(charAt)) {
                    i++;
                    charAt = charAt(this.f237bp + i);
                } else {
                    this.matchStat = -1;
                    return stringDefaultValue();
                }
            }
            int i2 = this.f237bp + i;
            int indexOf = indexOf('\"', i2);
            if (indexOf != -1) {
                String subString = subString(this.f237bp + i, indexOf - i2);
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
                    int i5 = indexOf - i2;
                    subString = readString(sub_chars(this.f237bp + 1, i5), i5);
                }
                int i6 = i + (indexOf - i2) + 1;
                int i7 = i6 + 1;
                char charAt2 = charAt(this.f237bp + i6);
                while (charAt2 != c) {
                    if (isWhitespace(charAt2)) {
                        i7++;
                        charAt2 = charAt(this.f237bp + i7);
                    } else {
                        if (charAt2 == ']') {
                            this.f237bp += i7;
                            this.f238ch = charAt(this.f237bp);
                            this.matchStat = -1;
                        }
                        return subString;
                    }
                }
                this.f237bp += i7;
                this.f238ch = charAt(this.f237bp);
                this.matchStat = 3;
                this.token = 16;
                return subString;
            }
            throw new JSONException("unclosed str");
        } else if (charAt(this.f237bp + 1) != 'u' || charAt(this.f237bp + 1 + 1) != 'l' || charAt(this.f237bp + 1 + 2) != 'l') {
            this.matchStat = -1;
            return null;
        } else if (charAt(this.f237bp + 4) == c) {
            this.f237bp += 5;
            this.f238ch = charAt(this.f237bp);
            this.matchStat = 3;
            return null;
        } else {
            this.matchStat = -1;
            return null;
        }
    }

    public String[] scanFieldStringArray(char[] cArr, int i, SymbolTable symbolTable) {
        throw new UnsupportedOperationException();
    }
}
