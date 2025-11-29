package net.minidev.json.parser;

import com.amazonaws.services.s3.internal.Constants;
import com.youdao.sdk.app.other.t;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import kotlin.text.Typography;
import net.minidev.json.writer.JsonReader;
import net.minidev.json.writer.JsonReaderI;

/* access modifiers changed from: package-private */
public abstract class JSONParserBase {
    public static final byte EOI = 26;
    protected static final char MAX_STOP = '~';
    protected static boolean[] stopAll = new boolean[126];
    protected static boolean[] stopArray = new boolean[126];
    protected static boolean[] stopKey = new boolean[126];
    protected static boolean[] stopValue = new boolean[126];
    protected static boolean[] stopX = new boolean[126];
    protected final boolean acceptLeadinZero;
    protected final boolean acceptNaN;
    protected final boolean acceptNonQuote;
    protected final boolean acceptSimpleQuote;
    protected final boolean acceptUselessComma;
    JsonReader base;
    protected char c;
    protected final boolean checkTaillingData;
    protected final boolean checkTaillingSpace;
    protected final boolean ignoreControlChar;
    private String lastKey;
    protected int pos;
    protected final boolean reject127;
    protected final MSB sb = new MSB(15);
    protected final boolean useHiPrecisionFloat;
    protected final boolean useIntegerStorage;
    protected Object xo;
    protected String xs;

    /* access modifiers changed from: protected */
    public abstract void read() throws IOException;

    /* access modifiers changed from: protected */
    public abstract void readNQString(boolean[] zArr) throws IOException;

    /* access modifiers changed from: protected */
    public abstract void readNoEnd() throws ParseException, IOException;

    /* access modifiers changed from: protected */
    public abstract Object readNumber(boolean[] zArr) throws ParseException, IOException;

    /* access modifiers changed from: package-private */
    public abstract void readS() throws IOException;

    /* access modifiers changed from: protected */
    public abstract void readString() throws ParseException, IOException;

    static {
        boolean[] zArr = stopKey;
        zArr[26] = true;
        zArr[58] = true;
        boolean[] zArr2 = stopValue;
        zArr2[26] = true;
        zArr2[125] = true;
        zArr2[44] = true;
        boolean[] zArr3 = stopArray;
        zArr3[26] = true;
        zArr3[93] = true;
        zArr3[44] = true;
        stopX[26] = true;
        boolean[] zArr4 = stopAll;
        zArr4[58] = true;
        zArr4[44] = true;
        zArr4[26] = true;
        zArr4[125] = true;
        zArr4[93] = true;
    }

    public JSONParserBase(int i) {
        boolean z = false;
        this.acceptNaN = (i & 4) > 0;
        this.acceptNonQuote = (i & 2) > 0;
        this.acceptSimpleQuote = (i & 1) > 0;
        this.ignoreControlChar = (i & 8) > 0;
        this.useIntegerStorage = (i & 16) > 0;
        this.acceptLeadinZero = (i & 32) > 0;
        this.acceptUselessComma = (i & 64) > 0;
        this.useHiPrecisionFloat = (i & 128) > 0;
        this.checkTaillingData = (i & 768) != 768;
        this.checkTaillingSpace = (i & 512) == 0;
        this.reject127 = (i & 1024) > 0 ? true : z;
    }

    public void checkControleChar() throws ParseException {
        if (!this.ignoreControlChar) {
            int length = this.xs.length();
            for (int i = 0; i < length; i++) {
                char charAt = this.xs.charAt(i);
                if (charAt >= 0) {
                    if (charAt <= 31) {
                        throw new ParseException(this.pos + i, 0, Character.valueOf(charAt));
                    } else if (charAt == 127 && this.reject127) {
                        throw new ParseException(this.pos + i, 0, Character.valueOf(charAt));
                    }
                }
            }
        }
    }

    public void checkLeadinZero() throws ParseException {
        int length = this.xs.length();
        if (length != 1) {
            if (length != 2) {
                char charAt = this.xs.charAt(0);
                char charAt2 = this.xs.charAt(1);
                if (charAt == '-') {
                    char charAt3 = this.xs.charAt(2);
                    if (charAt2 == '0' && charAt3 >= '0' && charAt3 <= '9') {
                        throw new ParseException(this.pos, 6, this.xs);
                    }
                } else if (charAt == '0' && charAt2 >= '0' && charAt2 <= '9') {
                    throw new ParseException(this.pos, 6, this.xs);
                }
            } else if (this.xs.equals(t.MCC_CMCC)) {
                throw new ParseException(this.pos, 6, this.xs);
            }
        }
    }

    /* access modifiers changed from: protected */
    public Number extractFloat() throws ParseException {
        if (!this.acceptLeadinZero) {
            checkLeadinZero();
        }
        if (!this.useHiPrecisionFloat) {
            return Float.valueOf(Float.parseFloat(this.xs));
        }
        if (this.xs.length() > 18) {
            return new BigDecimal(this.xs);
        }
        return Double.valueOf(Double.parseDouble(this.xs));
    }

    /* access modifiers changed from: protected */
    public <T> T parse(JsonReaderI<T> jsonReaderI) throws ParseException {
        this.pos = -1;
        try {
            read();
            T t = (T) readFirst(jsonReaderI);
            if (this.checkTaillingData) {
                if (!this.checkTaillingSpace) {
                    skipSpace();
                }
                if (this.c != 26) {
                    throw new ParseException(this.pos - 1, 1, Character.valueOf(this.c));
                }
            }
            this.xs = null;
            this.xo = null;
            return t;
        } catch (IOException e) {
            throw new ParseException(this.pos, e);
        }
    }

    /* access modifiers changed from: protected */
    public Number parseNumber(String str) throws ParseException {
        boolean z;
        int i;
        int i2;
        boolean z2;
        int length = str.length();
        boolean z3 = false;
        if (str.charAt(0) == '-') {
            i2 = 20;
            if (this.acceptLeadinZero || length < 3 || str.charAt(1) != '0') {
                i = 1;
                z = true;
            } else {
                throw new ParseException(this.pos, 6, str);
            }
        } else if (this.acceptLeadinZero || length < 2 || str.charAt(0) != '0') {
            i2 = 19;
            i = 0;
            z = false;
        } else {
            throw new ParseException(this.pos, 6, str);
        }
        if (length < i2) {
            z2 = false;
        } else if (length > i2) {
            return new BigInteger(str, 10);
        } else {
            length--;
            z2 = true;
        }
        long j = 0;
        while (i < length) {
            j = (j * 10) + ((long) ('0' - str.charAt(i)));
            i++;
        }
        if (z2) {
            if (j <= -922337203685477580L) {
                if (j >= -922337203685477580L) {
                    if (z) {
                    }
                }
                z3 = true;
            }
            if (z3) {
                return new BigInteger(str, 10);
            }
            j = (j * 10) + ((long) ('0' - str.charAt(i)));
        }
        if (!z) {
            long j2 = -j;
            if (!this.useIntegerStorage || j2 > 2147483647L) {
                return Long.valueOf(j2);
            }
            return Integer.valueOf((int) j2);
        } else if (!this.useIntegerStorage || j < -2147483648L) {
            return Long.valueOf(j);
        } else {
            return Integer.valueOf((int) j);
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0041, code lost:
        if (r5 == ':') goto L_0x0070;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0045, code lost:
        if (r5 == ']') goto L_0x0055;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0049, code lost:
        if (r5 == '}') goto L_0x0070;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0055, code lost:
        if (r4 == false) goto L_0x0068;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0059, code lost:
        if (r7.acceptUselessComma == false) goto L_0x005c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0067, code lost:
        throw new net.minidev.json.parser.ParseException(r7.pos, 0, java.lang.Character.valueOf(r5));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0068, code lost:
        read();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x006f, code lost:
        return r8.convert(r0);
     */
    public <T> T readArray(JsonReaderI<T> jsonReaderI) throws ParseException, IOException {
        Object createArray = jsonReaderI.createArray();
        if (this.c == '[') {
            read();
            char c2 = this.c;
            if (c2 != ',' || this.acceptUselessComma) {
                while (true) {
                    boolean z = false;
                    while (true) {
                        char c3 = this.c;
                        if (!(c3 == '\t' || c3 == '\n' || c3 == '\r')) {
                            if (c3 == 26) {
                                throw new ParseException(this.pos - 1, 3, "EOF");
                            } else if (c3 != ' ') {
                                if (c3 != ',') {
                                    break;
                                } else if (!z || this.acceptUselessComma) {
                                    read();
                                    z = true;
                                } else {
                                    throw new ParseException(this.pos, 0, Character.valueOf(c3));
                                }
                            }
                        }
                        read();
                    }
                    jsonReaderI.addValue(createArray, readMain(jsonReaderI, stopArray));
                }
                throw new ParseException(this.pos, 0, Character.valueOf(this.c));
            }
            throw new ParseException(this.pos, 0, Character.valueOf(c2));
        }
        throw new RuntimeException("Internal Error");
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00ba, code lost:
        throw new net.minidev.json.parser.ParseException(r3.pos, 0, java.lang.Character.valueOf(r3.c));
     */
    public <T> T readFirst(JsonReaderI<T> jsonReaderI) throws ParseException, IOException {
        while (true) {
            char c2 = this.c;
            if (!(c2 == '\t' || c2 == '\n')) {
                switch (c2) {
                    case '\r':
                    case ' ':
                        break;
                    case '\"':
                    case '\'':
                        readString();
                        return jsonReaderI.convert(this.xs);
                    case '-':
                        break;
                    case 'N':
                        readNQString(stopX);
                        if (!this.acceptNaN) {
                            throw new ParseException(this.pos, 1, this.xs);
                        } else if ("NaN".equals(this.xs)) {
                            return jsonReaderI.convert(Float.valueOf(Float.NaN));
                        } else {
                            if (this.acceptNonQuote) {
                                return jsonReaderI.convert(this.xs);
                            }
                            throw new ParseException(this.pos, 1, this.xs);
                        }
                    case '[':
                        return (T) readArray(jsonReaderI);
                    case ']':
                    case '}':
                        break;
                    case 'f':
                        readNQString(stopX);
                        if ("false".equals(this.xs)) {
                            return jsonReaderI.convert(Boolean.FALSE);
                        }
                        if (this.acceptNonQuote) {
                            return jsonReaderI.convert(this.xs);
                        }
                        throw new ParseException(this.pos, 1, this.xs);
                    case 'n':
                        readNQString(stopX);
                        if (Constants.NULL_VERSION_ID.equals(this.xs)) {
                            return null;
                        }
                        if (this.acceptNonQuote) {
                            return jsonReaderI.convert(this.xs);
                        }
                        throw new ParseException(this.pos, 1, this.xs);
                    case 't':
                        readNQString(stopX);
                        if ("true".equals(this.xs)) {
                            return jsonReaderI.convert(Boolean.TRUE);
                        }
                        if (this.acceptNonQuote) {
                            return jsonReaderI.convert(this.xs);
                        }
                        throw new ParseException(this.pos, 1, this.xs);
                    case '{':
                        return (T) readObject(jsonReaderI);
                    default:
                        switch (c2) {
                            case '0':
                            case '1':
                            case '2':
                            case '3':
                            case '4':
                            case '5':
                            case '6':
                            case '7':
                            case '8':
                            case '9':
                                break;
                            case ':':
                                break;
                            default:
                                readNQString(stopX);
                                if (this.acceptNonQuote) {
                                    return jsonReaderI.convert(this.xs);
                                }
                                throw new ParseException(this.pos, 1, this.xs);
                        }
                }
            }
            read();
        }
        this.xo = readNumber(stopX);
        return jsonReaderI.convert(this.xo);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00a0, code lost:
        throw new net.minidev.json.parser.ParseException(r2.pos, 0, java.lang.Character.valueOf(r2.c));
     */
    public Object readMain(JsonReaderI<?> jsonReaderI, boolean[] zArr) throws ParseException, IOException {
        while (true) {
            char c2 = this.c;
            if (!(c2 == '\t' || c2 == '\n')) {
                switch (c2) {
                    case '\r':
                    case ' ':
                        break;
                    case '\"':
                    case '\'':
                        readString();
                        return this.xs;
                    case '-':
                        break;
                    case 'N':
                        readNQString(zArr);
                        if (!this.acceptNaN) {
                            throw new ParseException(this.pos, 1, this.xs);
                        } else if ("NaN".equals(this.xs)) {
                            return Float.valueOf(Float.NaN);
                        } else {
                            if (this.acceptNonQuote) {
                                return this.xs;
                            }
                            throw new ParseException(this.pos, 1, this.xs);
                        }
                    case '[':
                        return readArray(jsonReaderI.startArray(this.lastKey));
                    case ']':
                    case '}':
                        break;
                    case 'f':
                        readNQString(zArr);
                        if ("false".equals(this.xs)) {
                            return Boolean.FALSE;
                        }
                        if (this.acceptNonQuote) {
                            return this.xs;
                        }
                        throw new ParseException(this.pos, 1, this.xs);
                    case 'n':
                        readNQString(zArr);
                        if (Constants.NULL_VERSION_ID.equals(this.xs)) {
                            return null;
                        }
                        if (this.acceptNonQuote) {
                            return this.xs;
                        }
                        throw new ParseException(this.pos, 1, this.xs);
                    case 't':
                        readNQString(zArr);
                        if ("true".equals(this.xs)) {
                            return Boolean.TRUE;
                        }
                        if (this.acceptNonQuote) {
                            return this.xs;
                        }
                        throw new ParseException(this.pos, 1, this.xs);
                    case '{':
                        return readObject(jsonReaderI.startObject(this.lastKey));
                    default:
                        switch (c2) {
                            case '0':
                            case '1':
                            case '2':
                            case '3':
                            case '4':
                            case '5':
                            case '6':
                            case '7':
                            case '8':
                            case '9':
                                break;
                            case ':':
                                break;
                            default:
                                readNQString(zArr);
                                if (this.acceptNonQuote) {
                                    return this.xs;
                                }
                                throw new ParseException(this.pos, 1, this.xs);
                        }
                }
            }
            read();
        }
        return readNumber(zArr);
    }

    /* access modifiers changed from: protected */
    public <T> T readObject(JsonReaderI<T> jsonReaderI) throws ParseException, IOException {
        if (this.c == '{') {
            Object createObject = jsonReaderI.createObject();
            boolean z = false;
            while (true) {
                read();
                char c2 = this.c;
                if (!(c2 == '\t' || c2 == '\n' || c2 == '\r' || c2 == ' ')) {
                    if (c2 != ',') {
                        if (c2 != ':' && c2 != '[' && c2 != ']' && c2 != '{') {
                            if (c2 != '}') {
                                if (c2 == '\"' || c2 == '\'') {
                                    readString();
                                } else {
                                    readNQString(stopKey);
                                    if (!this.acceptNonQuote) {
                                        throw new ParseException(this.pos, 1, this.xs);
                                    }
                                }
                                String str = this.xs;
                                skipSpace();
                                char c3 = this.c;
                                if (c3 == ':') {
                                    readNoEnd();
                                    this.lastKey = str;
                                    jsonReaderI.setValue(createObject, str, readMain(jsonReaderI, stopValue));
                                    this.lastKey = null;
                                    skipSpace();
                                    char c4 = this.c;
                                    if (c4 == '}') {
                                        read();
                                        return jsonReaderI.convert(createObject);
                                    } else if (c4 == 26) {
                                        throw new ParseException(this.pos - 1, 3, null);
                                    } else if (c4 != ',') {
                                        throw new ParseException(this.pos - 1, 1, Character.valueOf(c4));
                                    }
                                } else if (c3 == 26) {
                                    throw new ParseException(this.pos - 1, 3, null);
                                } else {
                                    throw new ParseException(this.pos - 1, 0, Character.valueOf(c3));
                                }
                            } else if (!z || this.acceptUselessComma) {
                                read();
                                return jsonReaderI.convert(createObject);
                            } else {
                                throw new ParseException(this.pos, 0, Character.valueOf(c2));
                            }
                        }
                    } else if (z && !this.acceptUselessComma) {
                        throw new ParseException(this.pos, 0, Character.valueOf(c2));
                    }
                    z = true;
                }
            }
            throw new ParseException(this.pos, 0, Character.valueOf(this.c));
        }
        throw new RuntimeException("Internal Error");
    }

    /* access modifiers changed from: protected */
    public void readString2() throws ParseException, IOException {
        char c2 = this.c;
        while (true) {
            read();
            char c3 = this.c;
            if (c3 == '\"' || c3 == '\'') {
                char c4 = this.c;
                if (c2 == c4) {
                    read();
                    this.xs = this.sb.toString();
                    return;
                }
                this.sb.append(c4);
            } else if (c3 != '\\') {
                if (c3 != 127) {
                    switch (c3) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case '\b':
                        case '\t':
                        case '\n':
                        case 11:
                        case '\f':
                        case '\r':
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                            if (this.ignoreControlChar) {
                                break;
                            } else {
                                throw new ParseException(this.pos, 0, Character.valueOf(c3));
                            }
                        case 26:
                            throw new ParseException(this.pos - 1, 3, null);
                    }
                } else if (this.ignoreControlChar) {
                    continue;
                } else if (this.reject127) {
                    throw new ParseException(this.pos, 0, Character.valueOf(c3));
                }
                this.sb.append(this.c);
            } else {
                read();
                char c5 = this.c;
                if (c5 == '\"') {
                    this.sb.append(Typography.quote);
                } else if (c5 == '\'') {
                    this.sb.append('\'');
                } else if (c5 == '/') {
                    this.sb.append('/');
                } else if (c5 == '\\') {
                    this.sb.append('\\');
                } else if (c5 == 'b') {
                    this.sb.append('\b');
                } else if (c5 == 'f') {
                    this.sb.append('\f');
                } else if (c5 == 'n') {
                    this.sb.append('\n');
                } else if (c5 == 'r') {
                    this.sb.append('\r');
                } else if (c5 == 'x') {
                    this.sb.append(readUnicode(2));
                } else if (c5 == 't') {
                    this.sb.append('\t');
                } else if (c5 == 'u') {
                    this.sb.append(readUnicode(4));
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public char readUnicode(int i) throws ParseException, IOException {
        int i2;
        int i3;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            int i6 = i4 * 16;
            read();
            char c2 = this.c;
            if (c2 > '9' || c2 < '0') {
                char c3 = this.c;
                if (c3 > 'F' || c3 < 'A') {
                    char c4 = this.c;
                    if (c4 < 'a' || c4 > 'f') {
                        char c5 = this.c;
                        if (c5 == 26) {
                            throw new ParseException(this.pos, 3, "EOF");
                        }
                        throw new ParseException(this.pos, 4, Character.valueOf(c5));
                    }
                    i2 = c4 - 'a';
                } else {
                    i2 = c3 - 'A';
                }
                i3 = i2 + 10;
            } else {
                i3 = c2 - '0';
            }
            i4 = i6 + i3;
        }
        return (char) i4;
    }

    /* access modifiers changed from: protected */
    public void skipDigits() throws IOException {
        while (true) {
            char c2 = this.c;
            if (c2 >= '0' && c2 <= '9') {
                readS();
            } else {
                return;
            }
        }
    }

    /* access modifiers changed from: protected */
    public void skipNQString(boolean[] zArr) throws IOException {
        while (true) {
            char c2 = this.c;
            if (c2 == 26) {
                return;
            }
            if (c2 < 0 || c2 >= '~' || !zArr[c2]) {
                readS();
            } else {
                return;
            }
        }
    }

    /* access modifiers changed from: protected */
    public void skipSpace() throws IOException {
        while (true) {
            char c2 = this.c;
            if (c2 <= ' ' && c2 != 26) {
                readS();
            } else {
                return;
            }
        }
    }

    public static class MSB {
        char[] b;
        int p = -1;

        public MSB(int i) {
            this.b = new char[i];
        }

        public void append(char c) {
            this.p++;
            char[] cArr = this.b;
            if (cArr.length <= this.p) {
                char[] cArr2 = new char[((cArr.length * 2) + 1)];
                System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
                this.b = cArr2;
            }
            this.b[this.p] = c;
        }

        public void append(int i) {
            this.p++;
            char[] cArr = this.b;
            if (cArr.length <= this.p) {
                char[] cArr2 = new char[((cArr.length * 2) + 1)];
                System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
                this.b = cArr2;
            }
            this.b[this.p] = (char) i;
        }

        public String toString() {
            return new String(this.b, 0, this.p + 1);
        }

        public void clear() {
            this.p = -1;
        }
    }
}
