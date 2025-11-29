package com.google.gson.stream;

import com.google.gson.internal.JsonReaderInternalAccess;
import com.google.gson.internal.bind.JsonTreeReader;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class JsonReader implements Closeable {

    /* renamed from: a */
    public static final char[] f27903a = ")]}'\n".toCharArray();

    /* renamed from: b */
    public final Reader f27904b;

    /* renamed from: j */
    public long f27912j;

    /* renamed from: k */
    public int f27913k;

    /* renamed from: l */
    public String f27914l;

    /* renamed from: n */
    public int f27916n;

    /* renamed from: c */
    public boolean f27905c = false;

    /* renamed from: d */
    public final char[] f27906d = new char[1024];

    /* renamed from: e */
    public int f27907e = 0;

    /* renamed from: f */
    public int f27908f = 0;

    /* renamed from: g */
    public int f27909g = 0;

    /* renamed from: h */
    public int f27910h = 0;

    /* renamed from: i */
    public int f27911i = 0;

    /* renamed from: m */
    public int[] f27915m = new int[32];

    /* renamed from: o */
    public String[] f27917o = new String[32];

    /* renamed from: p */
    public int[] f27918p = new int[32];

    static {
        JsonReaderInternalAccess.f27711a = new JsonReaderInternalAccess() { // from class: com.google.gson.stream.JsonReader.1
            @Override // com.google.gson.internal.JsonReaderInternalAccess
            /* renamed from: a */
            public void mo15188a(JsonReader jsonReader) throws IOException {
                if (jsonReader instanceof JsonTreeReader) {
                    ((JsonTreeReader) jsonReader).m15289ja();
                    return;
                }
                int i = jsonReader.f27911i;
                if (i == 0) {
                    i = jsonReader.m15199e();
                }
                if (i == 13) {
                    jsonReader.f27911i = 9;
                } else if (i == 12) {
                    jsonReader.f27911i = 8;
                } else if (i == 14) {
                    jsonReader.f27911i = 10;
                } else {
                    throw new IllegalStateException("Expected a name but was " + jsonReader.mo15209aa() + jsonReader.m15189j());
                }
            }
        };
    }

    public JsonReader(Reader reader) {
        this.f27916n = 0;
        int[] iArr = this.f27915m;
        int i = this.f27916n;
        this.f27916n = i + 1;
        iArr[i] = 6;
        if (reader != null) {
            this.f27904b = reader;
            return;
        }
        throw new NullPointerException("in == null");
    }

    /* renamed from: F */
    public String mo15223F() {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i = this.f27916n;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.f27915m[i2];
            if (i3 == 1 || i3 == 2) {
                sb.append('[');
                sb.append(this.f27918p[i2]);
                sb.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append('.');
                String[] strArr = this.f27917o;
                if (strArr[i2] != null) {
                    sb.append(strArr[i2]);
                }
            }
        }
        return sb.toString();
    }

    /* renamed from: S */
    public boolean mo15222S() throws IOException {
        int i = this.f27911i;
        if (i == 0) {
            i = m15199e();
        }
        if (i == 5) {
            this.f27911i = 0;
            int[] iArr = this.f27918p;
            int i2 = this.f27916n - 1;
            iArr[i2] = iArr[i2] + 1;
            return true;
        } else if (i == 6) {
            this.f27911i = 0;
            int[] iArr2 = this.f27918p;
            int i3 = this.f27916n - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return false;
        } else {
            throw new IllegalStateException("Expected a boolean but was " + mo15209aa() + m15189j());
        }
    }

    /* renamed from: T */
    public double mo15221T() throws IOException {
        int i = this.f27911i;
        if (i == 0) {
            i = m15199e();
        }
        if (i == 15) {
            this.f27911i = 0;
            int[] iArr = this.f27918p;
            int i2 = this.f27916n - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.f27912j;
        }
        if (i == 16) {
            this.f27914l = new String(this.f27906d, this.f27907e, this.f27913k);
            this.f27907e += this.f27913k;
        } else if (i == 8 || i == 9) {
            this.f27914l = m15207b(i == 8 ? '\'' : '\"');
        } else if (i == 10) {
            this.f27914l = m15215Z();
        } else if (i != 11) {
            throw new IllegalStateException("Expected a double but was " + mo15209aa() + m15189j());
        }
        this.f27911i = 11;
        double parseDouble = Double.parseDouble(this.f27914l);
        if (this.f27905c || (!Double.isNaN(parseDouble) && !Double.isInfinite(parseDouble))) {
            this.f27914l = null;
            this.f27911i = 0;
            int[] iArr2 = this.f27918p;
            int i3 = this.f27916n - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return parseDouble;
        }
        throw new MalformedJsonException("JSON forbids NaN and infinities: " + parseDouble + m15189j());
    }

    /* renamed from: U */
    public int mo15220U() throws IOException {
        int i = this.f27911i;
        if (i == 0) {
            i = m15199e();
        }
        if (i == 15) {
            long j = this.f27912j;
            int i2 = (int) j;
            if (j == i2) {
                this.f27911i = 0;
                int[] iArr = this.f27918p;
                int i3 = this.f27916n - 1;
                iArr[i3] = iArr[i3] + 1;
                return i2;
            }
            throw new NumberFormatException("Expected an int but was " + this.f27912j + m15189j());
        }
        if (i == 16) {
            this.f27914l = new String(this.f27906d, this.f27907e, this.f27913k);
            this.f27907e += this.f27913k;
        } else if (i == 8 || i == 9 || i == 10) {
            if (i == 10) {
                this.f27914l = m15215Z();
            } else {
                this.f27914l = m15207b(i == 8 ? '\'' : '\"');
            }
            try {
                int parseInt = Integer.parseInt(this.f27914l);
                this.f27911i = 0;
                int[] iArr2 = this.f27918p;
                int i4 = this.f27916n - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        } else {
            throw new IllegalStateException("Expected an int but was " + mo15209aa() + m15189j());
        }
        this.f27911i = 11;
        double parseDouble = Double.parseDouble(this.f27914l);
        int i5 = (int) parseDouble;
        if (i5 == parseDouble) {
            this.f27914l = null;
            this.f27911i = 0;
            int[] iArr3 = this.f27918p;
            int i6 = this.f27916n - 1;
            iArr3[i6] = iArr3[i6] + 1;
            return i5;
        }
        throw new NumberFormatException("Expected an int but was " + this.f27914l + m15189j());
    }

    /* renamed from: V */
    public long mo15219V() throws IOException {
        int i = this.f27911i;
        if (i == 0) {
            i = m15199e();
        }
        if (i == 15) {
            this.f27911i = 0;
            int[] iArr = this.f27918p;
            int i2 = this.f27916n - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.f27912j;
        }
        if (i == 16) {
            this.f27914l = new String(this.f27906d, this.f27907e, this.f27913k);
            this.f27907e += this.f27913k;
        } else if (i == 8 || i == 9 || i == 10) {
            if (i == 10) {
                this.f27914l = m15215Z();
            } else {
                this.f27914l = m15207b(i == 8 ? '\'' : '\"');
            }
            try {
                long parseLong = Long.parseLong(this.f27914l);
                this.f27911i = 0;
                int[] iArr2 = this.f27918p;
                int i3 = this.f27916n - 1;
                iArr2[i3] = iArr2[i3] + 1;
                return parseLong;
            } catch (NumberFormatException unused) {
            }
        } else {
            throw new IllegalStateException("Expected a long but was " + mo15209aa() + m15189j());
        }
        this.f27911i = 11;
        double parseDouble = Double.parseDouble(this.f27914l);
        long j = (long) parseDouble;
        if (j == parseDouble) {
            this.f27914l = null;
            this.f27911i = 0;
            int[] iArr3 = this.f27918p;
            int i4 = this.f27916n - 1;
            iArr3[i4] = iArr3[i4] + 1;
            return j;
        }
        throw new NumberFormatException("Expected a long but was " + this.f27914l + m15189j());
    }

    /* renamed from: W */
    public String mo15218W() throws IOException {
        String str;
        int i = this.f27911i;
        if (i == 0) {
            i = m15199e();
        }
        if (i == 14) {
            str = m15215Z();
        } else if (i == 12) {
            str = m15207b('\'');
        } else if (i == 13) {
            str = m15207b('\"');
        } else {
            throw new IllegalStateException("Expected a name but was " + mo15209aa() + m15189j());
        }
        this.f27911i = 0;
        this.f27917o[this.f27916n - 1] = str;
        return str;
    }

    /* renamed from: X */
    public void mo15217X() throws IOException {
        int i = this.f27911i;
        if (i == 0) {
            i = m15199e();
        }
        if (i == 7) {
            this.f27911i = 0;
            int[] iArr = this.f27918p;
            int i2 = this.f27916n - 1;
            iArr[i2] = iArr[i2] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + mo15209aa() + m15189j());
    }

    /* renamed from: Y */
    public String mo15216Y() throws IOException {
        String str;
        int i = this.f27911i;
        if (i == 0) {
            i = m15199e();
        }
        if (i == 10) {
            str = m15215Z();
        } else if (i == 8) {
            str = m15207b('\'');
        } else if (i == 9) {
            str = m15207b('\"');
        } else if (i == 11) {
            str = this.f27914l;
            this.f27914l = null;
        } else if (i == 15) {
            str = Long.toString(this.f27912j);
        } else if (i == 16) {
            str = new String(this.f27906d, this.f27907e, this.f27913k);
            this.f27907e += this.f27913k;
        } else {
            throw new IllegalStateException("Expected a string but was " + mo15209aa() + m15189j());
        }
        this.f27911i = 0;
        int[] iArr = this.f27918p;
        int i2 = this.f27916n - 1;
        iArr[i2] = iArr[i2] + 1;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x004b, code lost:
        m15204c();
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008b  */
    /* renamed from: Z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m15215Z() throws java.io.IOException {
        /*
            r6 = this;
            r0 = 0
            r1 = 0
            r2 = r1
        L3:
            r1 = 0
        L4:
            int r3 = r6.f27907e
            int r4 = r3 + r1
            int r5 = r6.f27908f
            if (r4 >= r5) goto L4f
            char[] r4 = r6.f27906d
            int r3 = r3 + r1
            char r3 = r4[r3]
            r4 = 9
            if (r3 == r4) goto L5d
            r4 = 10
            if (r3 == r4) goto L5d
            r4 = 12
            if (r3 == r4) goto L5d
            r4 = 13
            if (r3 == r4) goto L5d
            r4 = 32
            if (r3 == r4) goto L5d
            r4 = 35
            if (r3 == r4) goto L4b
            r4 = 44
            if (r3 == r4) goto L5d
            r4 = 47
            if (r3 == r4) goto L4b
            r4 = 61
            if (r3 == r4) goto L4b
            r4 = 123(0x7b, float:1.72E-43)
            if (r3 == r4) goto L5d
            r4 = 125(0x7d, float:1.75E-43)
            if (r3 == r4) goto L5d
            r4 = 58
            if (r3 == r4) goto L5d
            r4 = 59
            if (r3 == r4) goto L4b
            switch(r3) {
                case 91: goto L5d;
                case 92: goto L4b;
                case 93: goto L5d;
                default: goto L48;
            }
        L48:
            int r1 = r1 + 1
            goto L4
        L4b:
            r6.m15204c()
            goto L5d
        L4f:
            char[] r3 = r6.f27906d
            int r3 = r3.length
            if (r1 >= r3) goto L5f
            int r3 = r1 + 1
            boolean r3 = r6.m15212a(r3)
            if (r3 == 0) goto L5d
            goto L4
        L5d:
            r0 = r1
            goto L7f
        L5f:
            if (r2 != 0) goto L6c
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r3 = 16
            int r3 = java.lang.Math.max(r1, r3)
            r2.<init>(r3)
        L6c:
            char[] r3 = r6.f27906d
            int r4 = r6.f27907e
            r2.append(r3, r4, r1)
            int r3 = r6.f27907e
            int r3 = r3 + r1
            r6.f27907e = r3
            r1 = 1
            boolean r1 = r6.m15212a(r1)
            if (r1 != 0) goto L3
        L7f:
            if (r2 != 0) goto L8b
            java.lang.String r1 = new java.lang.String
            char[] r2 = r6.f27906d
            int r3 = r6.f27907e
            r1.<init>(r2, r3, r0)
            goto L96
        L8b:
            char[] r1 = r6.f27906d
            int r3 = r6.f27907e
            r2.append(r1, r3, r0)
            java.lang.String r1 = r2.toString()
        L96:
            int r2 = r6.f27907e
            int r2 = r2 + r0
            r6.f27907e = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.JsonReader.m15215Z():java.lang.String");
    }

    /* renamed from: a */
    public void mo15214a() throws IOException {
        int i = this.f27911i;
        if (i == 0) {
            i = m15199e();
        }
        if (i == 3) {
            m15198e(1);
            this.f27918p[this.f27916n - 1] = 0;
            this.f27911i = 0;
            return;
        }
        throw new IllegalStateException("Expected BEGIN_ARRAY but was " + mo15209aa() + m15189j());
    }

    /* renamed from: aa */
    public JsonToken mo15209aa() throws IOException {
        int i = this.f27911i;
        if (i == 0) {
            i = m15199e();
        }
        switch (i) {
            case 1:
                return JsonToken.BEGIN_OBJECT;
            case 2:
                return JsonToken.END_OBJECT;
            case 3:
                return JsonToken.BEGIN_ARRAY;
            case 4:
                return JsonToken.END_ARRAY;
            case 5:
            case 6:
                return JsonToken.BOOLEAN;
            case 7:
                return JsonToken.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonToken.STRING;
            case 12:
            case 13:
            case 14:
                return JsonToken.NAME;
            case 15:
            case 16:
                return JsonToken.NUMBER;
            case 17:
                return JsonToken.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    /* renamed from: b */
    public final void m15206b(boolean z) {
        this.f27905c = z;
    }

    /* renamed from: ba */
    public final int m15205ba() throws IOException {
        String str;
        String str2;
        int i;
        char c = this.f27906d[this.f27907e];
        if (c == 't' || c == 'T') {
            i = 5;
            str2 = "true";
            str = "TRUE";
        } else if (c == 'f' || c == 'F') {
            i = 6;
            str2 = "false";
            str = "FALSE";
        } else if (c != 'n' && c != 'N') {
            return 0;
        } else {
            i = 7;
            str2 = "null";
            str = "NULL";
        }
        int length = str2.length();
        for (int i2 = 1; i2 < length; i2++) {
            if (this.f27907e + i2 >= this.f27908f && !m15212a(i2 + 1)) {
                return 0;
            }
            char c2 = this.f27906d[this.f27907e + i2];
            if (!(c2 == str2.charAt(i2) || c2 == str.charAt(i2))) {
                return 0;
            }
        }
        if ((this.f27907e + length < this.f27908f || m15212a(length + 1)) && m15213a(this.f27906d[this.f27907e + length])) {
            return 0;
        }
        this.f27907e += length;
        this.f27911i = i;
        return i;
    }

    /* renamed from: c */
    public final void m15203c(char c) throws IOException {
        char[] cArr = this.f27906d;
        do {
            int i = this.f27907e;
            int i2 = this.f27908f;
            while (i < i2) {
                int i3 = i + 1;
                char c2 = cArr[i];
                if (c2 == c) {
                    this.f27907e = i3;
                    return;
                } else if (c2 == '\\') {
                    this.f27907e = i3;
                    m15200da();
                    i = this.f27907e;
                    i2 = this.f27908f;
                } else {
                    if (c2 == '\n') {
                        this.f27909g++;
                        this.f27910h = i3;
                    }
                    i = i3;
                }
            }
            this.f27907e = i;
        } while (m15212a(1));
        m15197e("Unterminated string");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0098, code lost:
        if (m15213a(r14) != false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x009a, code lost:
        if (r9 != 2) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x009c, code lost:
        if (r10 == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00a2, code lost:
        if (r11 != Long.MIN_VALUE) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00a4, code lost:
        if (r13 == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00aa, code lost:
        if (r11 != 0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ac, code lost:
        if (r13 != false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ae, code lost:
        if (r13 == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00b1, code lost:
        r11 = -r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00b2, code lost:
        r18.f27912j = r11;
        r18.f27907e += r3;
        r18.f27911i = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00bd, code lost:
        return 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00be, code lost:
        if (r9 == 2) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00c1, code lost:
        if (r9 == 4) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00c4, code lost:
        if (r9 != 7) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00c7, code lost:
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00c9, code lost:
        r18.f27913k = r3;
        r18.f27911i = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00cf, code lost:
        return 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00d0, code lost:
        return 0;
     */
    /* renamed from: ca */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m15202ca() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.JsonReader.m15202ca():int");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f27911i = 0;
        this.f27915m[0] = 8;
        this.f27916n = 1;
        this.f27904b.close();
    }

    /* renamed from: d */
    public final void m15201d() throws IOException {
        m15210a(true);
        this.f27907e--;
        int i = this.f27907e;
        char[] cArr = f27903a;
        if (i + cArr.length <= this.f27908f || m15212a(cArr.length)) {
            int i2 = 0;
            while (true) {
                char[] cArr2 = f27903a;
                if (i2 >= cArr2.length) {
                    this.f27907e += cArr2.length;
                    return;
                } else if (this.f27906d[this.f27907e + i2] == cArr2[i2]) {
                    i2++;
                } else {
                    return;
                }
            }
        }
    }

    /* renamed from: da */
    public final char m15200da() throws IOException {
        int i;
        int i2;
        if (this.f27907e != this.f27908f || m15212a(1)) {
            char[] cArr = this.f27906d;
            int i3 = this.f27907e;
            this.f27907e = i3 + 1;
            char c = cArr[i3];
            if (c == '\n') {
                this.f27909g++;
                this.f27910h = this.f27907e;
            } else if (!(c == '\"' || c == '\'' || c == '/' || c == '\\')) {
                if (c == 'b') {
                    return '\b';
                }
                if (c == 'f') {
                    return '\f';
                }
                if (c == 'n') {
                    return '\n';
                }
                if (c == 'r') {
                    return '\r';
                }
                if (c == 't') {
                    return '\t';
                }
                if (c != 'u') {
                    m15197e("Invalid escape sequence");
                    throw null;
                } else if (this.f27907e + 4 <= this.f27908f || m15212a(4)) {
                    char c2 = 0;
                    int i4 = this.f27907e;
                    int i5 = i4 + 4;
                    while (i4 < i5) {
                        char c3 = this.f27906d[i4];
                        char c4 = (char) (c2 << 4);
                        if (c3 < '0' || c3 > '9') {
                            if (c3 >= 'a' && c3 <= 'f') {
                                i = c3 - 'a';
                            } else if (c3 < 'A' || c3 > 'F') {
                                throw new NumberFormatException("\\u" + new String(this.f27906d, this.f27907e, 4));
                            } else {
                                i = c3 - 'A';
                            }
                            i2 = i + 10;
                        } else {
                            i2 = c3 - '0';
                        }
                        c2 = (char) (c4 + i2);
                        i4++;
                    }
                    this.f27907e += 4;
                    return c2;
                } else {
                    m15197e("Unterminated escape sequence");
                    throw null;
                }
            }
            return c;
        }
        m15197e("Unterminated escape sequence");
        throw null;
    }

    /* renamed from: e */
    public int m15199e() throws IOException {
        int a;
        int[] iArr = this.f27915m;
        int i = this.f27916n;
        int i2 = iArr[i - 1];
        if (i2 == 1) {
            iArr[i - 1] = 2;
        } else if (i2 == 2) {
            int a2 = m15210a(true);
            if (a2 != 44) {
                if (a2 == 59) {
                    m15204c();
                } else if (a2 == 93) {
                    this.f27911i = 4;
                    return 4;
                } else {
                    m15197e("Unterminated array");
                    throw null;
                }
            }
        } else if (i2 == 3 || i2 == 5) {
            this.f27915m[this.f27916n - 1] = 4;
            if (i2 == 5 && (a = m15210a(true)) != 44) {
                if (a == 59) {
                    m15204c();
                } else if (a == 125) {
                    this.f27911i = 2;
                    return 2;
                } else {
                    m15197e("Unterminated object");
                    throw null;
                }
            }
            int a3 = m15210a(true);
            if (a3 == 34) {
                this.f27911i = 13;
                return 13;
            } else if (a3 == 39) {
                m15204c();
                this.f27911i = 12;
                return 12;
            } else if (a3 != 125) {
                m15204c();
                this.f27907e--;
                if (m15213a((char) a3)) {
                    this.f27911i = 14;
                    return 14;
                }
                m15197e("Expected name");
                throw null;
            } else if (i2 != 5) {
                this.f27911i = 2;
                return 2;
            } else {
                m15197e("Expected name");
                throw null;
            }
        } else if (i2 == 4) {
            iArr[i - 1] = 5;
            int a4 = m15210a(true);
            if (a4 != 58) {
                if (a4 == 61) {
                    m15204c();
                    if (this.f27907e < this.f27908f || m15212a(1)) {
                        char[] cArr = this.f27906d;
                        int i3 = this.f27907e;
                        if (cArr[i3] == '>') {
                            this.f27907e = i3 + 1;
                        }
                    }
                } else {
                    m15197e("Expected ':'");
                    throw null;
                }
            }
        } else if (i2 == 6) {
            if (this.f27905c) {
                m15201d();
            }
            this.f27915m[this.f27916n - 1] = 7;
        } else if (i2 == 7) {
            if (m15210a(false) == -1) {
                this.f27911i = 17;
                return 17;
            }
            m15204c();
            this.f27907e--;
        } else if (i2 == 8) {
            throw new IllegalStateException("JsonReader is closed");
        }
        int a5 = m15210a(true);
        if (a5 == 34) {
            this.f27911i = 9;
            return 9;
        } else if (a5 != 39) {
            if (!(a5 == 44 || a5 == 59)) {
                if (a5 == 91) {
                    this.f27911i = 3;
                    return 3;
                } else if (a5 != 93) {
                    if (a5 != 123) {
                        this.f27907e--;
                        int ba = m15205ba();
                        if (ba != 0) {
                            return ba;
                        }
                        int ca = m15202ca();
                        if (ca != 0) {
                            return ca;
                        }
                        if (m15213a(this.f27906d[this.f27907e])) {
                            m15204c();
                            this.f27911i = 10;
                            return 10;
                        }
                        m15197e("Expected value");
                        throw null;
                    }
                    this.f27911i = 1;
                    return 1;
                } else if (i2 == 1) {
                    this.f27911i = 4;
                    return 4;
                }
            }
            if (i2 == 1 || i2 == 2) {
                m15204c();
                this.f27907e--;
                this.f27911i = 7;
                return 7;
            }
            m15197e("Unexpected value");
            throw null;
        } else {
            m15204c();
            this.f27911i = 8;
            return 8;
        }
    }

    /* renamed from: ea */
    public final void m15196ea() throws IOException {
        char c;
        do {
            if (this.f27907e < this.f27908f || m15212a(1)) {
                char[] cArr = this.f27906d;
                int i = this.f27907e;
                this.f27907e = i + 1;
                c = cArr[i];
                if (c == '\n') {
                    this.f27909g++;
                    this.f27910h = this.f27907e;
                    return;
                }
            } else {
                return;
            }
        } while (c != '\r');
    }

    /* renamed from: f */
    public void mo15195f() throws IOException {
        int i = this.f27911i;
        if (i == 0) {
            i = m15199e();
        }
        if (i == 4) {
            this.f27916n--;
            int[] iArr = this.f27918p;
            int i2 = this.f27916n - 1;
            iArr[i2] = iArr[i2] + 1;
            this.f27911i = 0;
            return;
        }
        throw new IllegalStateException("Expected END_ARRAY but was " + mo15209aa() + m15189j());
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0048, code lost:
        m15204c();
     */
    /* renamed from: fa */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m15194fa() throws java.io.IOException {
        /*
            r4 = this;
        L0:
            r0 = 0
        L1:
            int r1 = r4.f27907e
            int r2 = r1 + r0
            int r3 = r4.f27908f
            if (r2 >= r3) goto L51
            char[] r2 = r4.f27906d
            int r1 = r1 + r0
            char r1 = r2[r1]
            r2 = 9
            if (r1 == r2) goto L4b
            r2 = 10
            if (r1 == r2) goto L4b
            r2 = 12
            if (r1 == r2) goto L4b
            r2 = 13
            if (r1 == r2) goto L4b
            r2 = 32
            if (r1 == r2) goto L4b
            r2 = 35
            if (r1 == r2) goto L48
            r2 = 44
            if (r1 == r2) goto L4b
            r2 = 47
            if (r1 == r2) goto L48
            r2 = 61
            if (r1 == r2) goto L48
            r2 = 123(0x7b, float:1.72E-43)
            if (r1 == r2) goto L4b
            r2 = 125(0x7d, float:1.75E-43)
            if (r1 == r2) goto L4b
            r2 = 58
            if (r1 == r2) goto L4b
            r2 = 59
            if (r1 == r2) goto L48
            switch(r1) {
                case 91: goto L4b;
                case 92: goto L48;
                case 93: goto L4b;
                default: goto L45;
            }
        L45:
            int r0 = r0 + 1
            goto L1
        L48:
            r4.m15204c()
        L4b:
            int r1 = r4.f27907e
            int r1 = r1 + r0
            r4.f27907e = r1
            return
        L51:
            int r1 = r1 + r0
            r4.f27907e = r1
            r0 = 1
            boolean r0 = r4.m15212a(r0)
            if (r0 != 0) goto L0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.JsonReader.m15194fa():void");
    }

    /* renamed from: g */
    public void mo15193g() throws IOException {
        int i = this.f27911i;
        if (i == 0) {
            i = m15199e();
        }
        if (i == 2) {
            this.f27916n--;
            String[] strArr = this.f27917o;
            int i2 = this.f27916n;
            strArr[i2] = null;
            int[] iArr = this.f27918p;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
            this.f27911i = 0;
            return;
        }
        throw new IllegalStateException("Expected END_OBJECT but was " + mo15209aa() + m15189j());
    }

    /* renamed from: ga */
    public void mo15192ga() throws IOException {
        int i = 0;
        do {
            int i2 = this.f27911i;
            if (i2 == 0) {
                i2 = m15199e();
            }
            if (i2 == 3) {
                m15198e(1);
            } else if (i2 == 1) {
                m15198e(3);
            } else {
                if (i2 == 4) {
                    this.f27916n--;
                } else if (i2 == 2) {
                    this.f27916n--;
                } else {
                    if (i2 == 14 || i2 == 10) {
                        m15194fa();
                    } else if (i2 == 8 || i2 == 12) {
                        m15203c('\'');
                    } else if (i2 == 9 || i2 == 13) {
                        m15203c('\"');
                    } else if (i2 == 16) {
                        this.f27907e += this.f27913k;
                    }
                    this.f27911i = 0;
                }
                i--;
                this.f27911i = 0;
            }
            i++;
            this.f27911i = 0;
        } while (i != 0);
        int[] iArr = this.f27918p;
        int i3 = this.f27916n;
        int i4 = i3 - 1;
        iArr[i4] = iArr[i4] + 1;
        this.f27917o[i3 - 1] = "null";
    }

    /* renamed from: h */
    public boolean mo15191h() throws IOException {
        int i = this.f27911i;
        if (i == 0) {
            i = m15199e();
        }
        return (i == 2 || i == 4) ? false : true;
    }

    /* renamed from: i */
    public final boolean m15190i() {
        return this.f27905c;
    }

    /* renamed from: j */
    public String m15189j() {
        return " at line " + (this.f27909g + 1) + " column " + ((this.f27907e - this.f27910h) + 1) + " path " + mo15223F();
    }

    public String toString() {
        return getClass().getSimpleName() + m15189j();
    }

    /* renamed from: b */
    public void mo15208b() throws IOException {
        int i = this.f27911i;
        if (i == 0) {
            i = m15199e();
        }
        if (i == 1) {
            m15198e(3);
            this.f27911i = 0;
            return;
        }
        throw new IllegalStateException("Expected BEGIN_OBJECT but was " + mo15209aa() + m15189j());
    }

    /* renamed from: a */
    public final boolean m15213a(char c) throws IOException {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (!(c == '/' || c == '=')) {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        m15204c();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005c, code lost:
        if (r2 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
        r2 = new java.lang.StringBuilder(java.lang.Math.max((r3 - r5) * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006c, code lost:
        r2.append(r0, r5, r3 - r5);
        r10.f27907e = r3;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m15207b(char r11) throws java.io.IOException {
        /*
            r10 = this;
            char[] r0 = r10.f27906d
            r1 = 0
            r2 = r1
        L4:
            int r3 = r10.f27907e
            int r4 = r10.f27908f
        L8:
            r5 = r3
        L9:
            r6 = 16
            r7 = 1
            if (r3 >= r4) goto L5c
            int r8 = r3 + 1
            char r3 = r0[r3]
            if (r3 != r11) goto L28
            r10.f27907e = r8
            int r8 = r8 - r5
            int r8 = r8 - r7
            if (r2 != 0) goto L20
            java.lang.String r11 = new java.lang.String
            r11.<init>(r0, r5, r8)
            return r11
        L20:
            r2.append(r0, r5, r8)
            java.lang.String r11 = r2.toString()
            return r11
        L28:
            r9 = 92
            if (r3 != r9) goto L4f
            r10.f27907e = r8
            int r8 = r8 - r5
            int r8 = r8 - r7
            if (r2 != 0) goto L40
            int r2 = r8 + 1
            int r2 = r2 * 2
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            int r2 = java.lang.Math.max(r2, r6)
            r3.<init>(r2)
            r2 = r3
        L40:
            r2.append(r0, r5, r8)
            char r3 = r10.m15200da()
            r2.append(r3)
            int r3 = r10.f27907e
            int r4 = r10.f27908f
            goto L8
        L4f:
            r6 = 10
            if (r3 != r6) goto L5a
            int r3 = r10.f27909g
            int r3 = r3 + r7
            r10.f27909g = r3
            r10.f27910h = r8
        L5a:
            r3 = r8
            goto L9
        L5c:
            if (r2 != 0) goto L6c
            int r2 = r3 - r5
            int r2 = r2 * 2
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            int r2 = java.lang.Math.max(r2, r6)
            r4.<init>(r2)
            r2 = r4
        L6c:
            int r4 = r3 - r5
            r2.append(r0, r5, r4)
            r10.f27907e = r3
            boolean r3 = r10.m15212a(r7)
            if (r3 == 0) goto L7a
            goto L4
        L7a:
            java.lang.String r11 = "Unterminated string"
            r10.m15197e(r11)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.JsonReader.m15207b(char):java.lang.String");
    }

    /* renamed from: a */
    public final boolean m15212a(int i) throws IOException {
        int i2;
        char[] cArr = this.f27906d;
        int i3 = this.f27910h;
        int i4 = this.f27907e;
        this.f27910h = i3 - i4;
        int i5 = this.f27908f;
        if (i5 != i4) {
            this.f27908f = i5 - i4;
            System.arraycopy(cArr, i4, cArr, 0, this.f27908f);
        } else {
            this.f27908f = 0;
        }
        this.f27907e = 0;
        do {
            Reader reader = this.f27904b;
            int i6 = this.f27908f;
            int read = reader.read(cArr, i6, cArr.length - i6);
            if (read == -1) {
                return false;
            }
            this.f27908f += read;
            if (this.f27909g == 0 && (i2 = this.f27910h) == 0 && this.f27908f > 0 && cArr[0] == 65279) {
                this.f27907e++;
                this.f27910h = i2 + 1;
                i++;
            }
        } while (this.f27908f < i);
        return true;
    }

    /* renamed from: c */
    public final void m15204c() throws IOException {
        if (!this.f27905c) {
            m15197e("Use JsonReader.setLenient(true) to accept malformed JSON");
            throw null;
        }
    }

    /* renamed from: a */
    public final int m15210a(boolean z) throws IOException {
        char[] cArr = this.f27906d;
        int i = this.f27907e;
        int i2 = this.f27908f;
        while (true) {
            if (i == i2) {
                this.f27907e = i;
                if (m15212a(1)) {
                    i = this.f27907e;
                    i2 = this.f27908f;
                } else if (!z) {
                    return -1;
                } else {
                    throw new EOFException("End of input" + m15189j());
                }
            }
            int i3 = i + 1;
            char c = cArr[i];
            if (c == '\n') {
                this.f27909g++;
                this.f27910h = i3;
            } else if (!(c == ' ' || c == '\r' || c == '\t')) {
                if (c == '/') {
                    this.f27907e = i3;
                    if (i3 == i2) {
                        this.f27907e--;
                        boolean a = m15212a(2);
                        this.f27907e++;
                        if (!a) {
                            return c;
                        }
                    }
                    m15204c();
                    int i4 = this.f27907e;
                    char c2 = cArr[i4];
                    if (c2 == '*') {
                        this.f27907e = i4 + 1;
                        if (m15211a("*/")) {
                            i = this.f27907e + 2;
                            i2 = this.f27908f;
                        } else {
                            m15197e("Unterminated comment");
                            throw null;
                        }
                    } else if (c2 != '/') {
                        return c;
                    } else {
                        this.f27907e = i4 + 1;
                        m15196ea();
                        i = this.f27907e;
                        i2 = this.f27908f;
                    }
                } else if (c == '#') {
                    this.f27907e = i3;
                    m15204c();
                    m15196ea();
                    i = this.f27907e;
                    i2 = this.f27908f;
                } else {
                    this.f27907e = i3;
                    return c;
                }
            }
            i = i3;
        }
    }

    /* renamed from: a */
    public final boolean m15211a(String str) throws IOException {
        int length = str.length();
        while (true) {
            if (this.f27907e + length > this.f27908f && !m15212a(length)) {
                return false;
            }
            char[] cArr = this.f27906d;
            int i = this.f27907e;
            if (cArr[i] == '\n') {
                this.f27909g++;
                this.f27910h = i + 1;
            } else {
                for (int i2 = 0; i2 < length; i2++) {
                    if (this.f27906d[this.f27907e + i2] != str.charAt(i2)) {
                        break;
                    }
                }
                return true;
            }
            this.f27907e++;
        }
    }

    /* renamed from: e */
    public final void m15198e(int i) {
        int i2 = this.f27916n;
        int[] iArr = this.f27915m;
        if (i2 == iArr.length) {
            int i3 = i2 * 2;
            this.f27915m = Arrays.copyOf(iArr, i3);
            this.f27918p = Arrays.copyOf(this.f27918p, i3);
            this.f27917o = (String[]) Arrays.copyOf(this.f27917o, i3);
        }
        int[] iArr2 = this.f27915m;
        int i4 = this.f27916n;
        this.f27916n = i4 + 1;
        iArr2[i4] = i;
    }

    /* renamed from: e */
    public final IOException m15197e(String str) throws IOException {
        throw new MalformedJsonException(str + m15189j());
    }
}
