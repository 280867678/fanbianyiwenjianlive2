package com.alibaba.fastjson;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;

/* loaded from: classes.dex */
public abstract class JSONValidator implements Cloneable, Closeable {

    /* renamed from: ch */
    public char f232ch;
    public boolean eof;
    public Type type;
    public int pos = -1;
    public int count = 0;
    public boolean supportMultiValue = true;

    /* loaded from: classes.dex */
    public static class ReaderValidator extends JSONValidator {
        public static final ThreadLocal<char[]> bufLocal = new ThreadLocal<>();
        public char[] buf;

        /* renamed from: r */
        public final Reader f233r;
        public int end = -1;
        public int readCount = 0;

        public ReaderValidator(Reader reader) {
            this.f233r = reader;
            this.buf = bufLocal.get();
            if (this.buf != null) {
                bufLocal.set(null);
            } else {
                this.buf = new char[8192];
            }
            next();
            skipWhiteSpace();
        }

        @Override // com.alibaba.fastjson.JSONValidator, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            bufLocal.set(this.buf);
            this.f233r.close();
        }

        @Override // com.alibaba.fastjson.JSONValidator
        public void next() {
            int i = this.pos;
            if (i < this.end) {
                char[] cArr = this.buf;
                int i2 = i + 1;
                this.pos = i2;
                this.f232ch = cArr[i2];
            } else if (!this.eof) {
                try {
                    int read = this.f233r.read(this.buf, 0, this.buf.length);
                    this.readCount++;
                    if (read > 0) {
                        this.f232ch = this.buf[0];
                        this.pos = 0;
                        this.end = read - 1;
                    } else if (read == -1) {
                        this.pos = 0;
                        this.end = 0;
                        this.buf = null;
                        this.f232ch = (char) 0;
                        this.eof = true;
                    } else {
                        this.pos = 0;
                        this.end = 0;
                        this.buf = null;
                        this.f232ch = (char) 0;
                        this.eof = true;
                        throw new JSONException("read error");
                    }
                } catch (IOException unused) {
                    throw new JSONException("read error");
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public enum Type {
        Object,
        Array,
        Value
    }

    /* loaded from: classes.dex */
    public static class UTF16Validator extends JSONValidator {
        public final String str;

        public UTF16Validator(String str) {
            this.str = str;
            next();
            skipWhiteSpace();
        }

        @Override // com.alibaba.fastjson.JSONValidator
        public final void fieldName() {
            char charAt;
            int i = this.pos;
            do {
                i++;
                if (i >= this.str.length() || (charAt = this.str.charAt(i)) == '\\') {
                    next();
                    while (true) {
                        char c = this.f232ch;
                        if (c == '\\') {
                            next();
                            if (this.f232ch == 'u') {
                                next();
                                next();
                                next();
                                next();
                                next();
                            } else {
                                next();
                            }
                        } else if (c == '\"') {
                            next();
                            return;
                        } else {
                            next();
                        }
                    }
                }
            } while (charAt != '\"');
            int i2 = i + 1;
            this.f232ch = this.str.charAt(i2);
            this.pos = i2;
        }

        @Override // com.alibaba.fastjson.JSONValidator
        public void next() {
            this.pos++;
            if (this.pos >= this.str.length()) {
                this.f232ch = (char) 0;
                this.eof = true;
                return;
            }
            this.f232ch = this.str.charAt(this.pos);
        }

        @Override // com.alibaba.fastjson.JSONValidator
        public final void skipWhiteSpace() {
            if (this.f232ch <= '\r') {
                while (JSONValidator.isWhiteSpace(this.f232ch)) {
                    next();
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static class UTF8InputStreamValidator extends JSONValidator {
        public static final ThreadLocal<byte[]> bufLocal = new ThreadLocal<>();
        public byte[] buf;

        /* renamed from: is */
        public final InputStream f234is;
        public int end = -1;
        public int readCount = 0;

        public UTF8InputStreamValidator(InputStream inputStream) {
            this.f234is = inputStream;
            this.buf = bufLocal.get();
            if (this.buf != null) {
                bufLocal.set(null);
            } else {
                this.buf = new byte[8192];
            }
            next();
            skipWhiteSpace();
        }

        @Override // com.alibaba.fastjson.JSONValidator, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            bufLocal.set(this.buf);
            this.f234is.close();
        }

        @Override // com.alibaba.fastjson.JSONValidator
        public void next() {
            int i = this.pos;
            if (i < this.end) {
                byte[] bArr = this.buf;
                int i2 = i + 1;
                this.pos = i2;
                this.f232ch = (char) bArr[i2];
            } else if (!this.eof) {
                try {
                    int read = this.f234is.read(this.buf, 0, this.buf.length);
                    this.readCount++;
                    if (read > 0) {
                        this.f232ch = (char) this.buf[0];
                        this.pos = 0;
                        this.end = read - 1;
                    } else if (read == -1) {
                        this.pos = 0;
                        this.end = 0;
                        this.buf = null;
                        this.f232ch = (char) 0;
                        this.eof = true;
                    } else {
                        this.pos = 0;
                        this.end = 0;
                        this.buf = null;
                        this.f232ch = (char) 0;
                        this.eof = true;
                        throw new JSONException("read error");
                    }
                } catch (IOException unused) {
                    throw new JSONException("read error");
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static class UTF8Validator extends JSONValidator {
        public final byte[] bytes;

        public UTF8Validator(byte[] bArr) {
            this.bytes = bArr;
            next();
            skipWhiteSpace();
        }

        @Override // com.alibaba.fastjson.JSONValidator
        public void next() {
            this.pos++;
            int i = this.pos;
            byte[] bArr = this.bytes;
            if (i >= bArr.length) {
                this.f232ch = (char) 0;
                this.eof = true;
                return;
            }
            this.f232ch = (char) bArr[i];
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:120:0x0175, code lost:
        if (r0 <= '9') goto L_0x0178;
     */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0187  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean any() {
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        char c6;
        char c7;
        char c8;
        char c9 = this.f232ch;
        if (c9 != '\"') {
            if (!(c9 == '+' || c9 == '-')) {
                if (c9 == '[') {
                    next();
                    skipWhiteSpace();
                    if (this.f232ch == ']') {
                        next();
                        this.type = Type.Array;
                        return true;
                    }
                    while (any()) {
                        skipWhiteSpace();
                        char c10 = this.f232ch;
                        if (c10 == ',') {
                            next();
                            skipWhiteSpace();
                        } else if (c10 != ']') {
                            return false;
                        } else {
                            next();
                            this.type = Type.Array;
                            return true;
                        }
                    }
                    return false;
                } else if (c9 == 'f') {
                    next();
                    if (this.f232ch != 'a') {
                        return false;
                    }
                    next();
                    if (this.f232ch != 'l') {
                        return false;
                    }
                    next();
                    if (this.f232ch != 's') {
                        return false;
                    }
                    next();
                    if (this.f232ch != 'e') {
                        return false;
                    }
                    next();
                    if (!isWhiteSpace(this.f232ch) && (c6 = this.f232ch) != ',' && c6 != ']' && c6 != '}' && c6 != 0) {
                        return false;
                    }
                    this.type = Type.Value;
                    return true;
                } else if (c9 == 'n') {
                    next();
                    if (this.f232ch != 'u') {
                        return false;
                    }
                    next();
                    if (this.f232ch != 'l') {
                        return false;
                    }
                    next();
                    if (this.f232ch != 'l') {
                        return false;
                    }
                    next();
                    if (!isWhiteSpace(this.f232ch) && (c7 = this.f232ch) != ',' && c7 != ']' && c7 != '}' && c7 != 0) {
                        return false;
                    }
                    this.type = Type.Value;
                    return true;
                } else if (c9 == 't') {
                    next();
                    if (this.f232ch != 'r') {
                        return false;
                    }
                    next();
                    if (this.f232ch != 'u') {
                        return false;
                    }
                    next();
                    if (this.f232ch != 'e') {
                        return false;
                    }
                    next();
                    if (!isWhiteSpace(this.f232ch) && (c8 = this.f232ch) != ',' && c8 != ']' && c8 != '}' && c8 != 0) {
                        return false;
                    }
                    this.type = Type.Value;
                    return true;
                } else if (c9 != '{') {
                    switch (c9) {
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
                        default:
                            return false;
                    }
                } else {
                    next();
                    while (isWhiteSpace(this.f232ch)) {
                        next();
                    }
                    if (this.f232ch == '}') {
                        next();
                        this.type = Type.Object;
                        return true;
                    }
                    while (this.f232ch == '\"') {
                        fieldName();
                        skipWhiteSpace();
                        if (this.f232ch != ':') {
                            break;
                        }
                        next();
                        skipWhiteSpace();
                        if (!any()) {
                            return false;
                        }
                        skipWhiteSpace();
                        char c11 = this.f232ch;
                        if (c11 == ',') {
                            next();
                            skipWhiteSpace();
                        } else if (c11 == '}') {
                            next();
                            this.type = Type.Object;
                            return true;
                        }
                    }
                    return false;
                }
            }
            char c12 = this.f232ch;
            if (c12 == '-' || c12 == '+') {
                next();
                skipWhiteSpace();
                char c13 = this.f232ch;
                if (c13 >= '0') {
                }
                return false;
            }
            do {
                next();
                c = this.f232ch;
                if (c >= '0') {
                }
                if (this.f232ch == '.') {
                    next();
                    char c14 = this.f232ch;
                    if (c14 < '0' || c14 > '9') {
                        return false;
                    }
                    while (true) {
                        char c15 = this.f232ch;
                        if (c15 >= '0' && c15 <= '9') {
                            next();
                        }
                    }
                }
                c2 = this.f232ch;
                if (c2 != 'e' || c2 == 'E') {
                    next();
                    c3 = this.f232ch;
                    if (c3 != '-' || c3 == '+') {
                        next();
                    }
                    c4 = this.f232ch;
                    if (c4 >= '0' && c4 <= '9') {
                        next();
                        while (true) {
                            c5 = this.f232ch;
                            if (c5 >= '0' && c5 <= '9') {
                                next();
                            }
                        }
                    }
                    return false;
                }
                this.type = Type.Value;
                return true;
            } while (c <= '9');
            if (this.f232ch == '.') {
            }
            c2 = this.f232ch;
            if (c2 != 'e') {
            }
            next();
            c3 = this.f232ch;
            if (c3 != '-') {
            }
            next();
            c4 = this.f232ch;
            if (c4 >= '0') {
                next();
                while (true) {
                    c5 = this.f232ch;
                    if (c5 >= '0') {
                        next();
                    }
                }
                this.type = Type.Value;
                return true;
            }
            return false;
        }
        next();
        while (!this.eof) {
            char c16 = this.f232ch;
            if (c16 == '\\') {
                next();
                if (this.f232ch == 'u') {
                    next();
                    next();
                    next();
                    next();
                    next();
                } else {
                    next();
                }
            } else if (c16 == '\"') {
                next();
                this.type = Type.Value;
                return true;
            } else {
                next();
            }
        }
        return false;
    }

    public static JSONValidator from(String str) {
        return new UTF16Validator(str);
    }

    public static JSONValidator fromUtf8(byte[] bArr) {
        return new UTF8Validator(bArr);
    }

    public static final boolean isWhiteSpace(char c) {
        return c == ' ' || c == '\t' || c == '\r' || c == '\n' || c == '\f' || c == '\b';
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }

    public void fieldName() {
        next();
        while (true) {
            char c = this.f232ch;
            if (c == '\\') {
                next();
                if (this.f232ch == 'u') {
                    next();
                    next();
                    next();
                    next();
                    next();
                } else {
                    next();
                }
            } else if (c == '\"') {
                next();
                return;
            } else {
                next();
            }
        }
    }

    public Type getType() {
        if (this.type == null) {
            validate();
        }
        return this.type;
    }

    public boolean isSupportMultiValue() {
        return this.supportMultiValue;
    }

    public abstract void next();

    public void setSupportMultiValue(boolean z) {
        this.supportMultiValue = z;
    }

    public void skipWhiteSpace() {
        while (isWhiteSpace(this.f232ch)) {
            next();
        }
    }

    public boolean string() {
        next();
        while (!this.eof) {
            char c = this.f232ch;
            if (c == '\\') {
                next();
                if (this.f232ch == 'u') {
                    next();
                    next();
                    next();
                    next();
                    next();
                } else {
                    next();
                }
            } else if (c == '\"') {
                next();
                return true;
            } else {
                next();
            }
        }
        return false;
    }

    public boolean validate() {
        while (any()) {
            this.count++;
            if (this.eof) {
                return true;
            }
            if (!this.supportMultiValue) {
                return false;
            }
            skipWhiteSpace();
            if (this.eof) {
                return true;
            }
        }
        return false;
    }

    public static JSONValidator from(Reader reader) {
        return new ReaderValidator(reader);
    }

    public static JSONValidator fromUtf8(InputStream inputStream) {
        return new UTF8InputStreamValidator(inputStream);
    }
}
