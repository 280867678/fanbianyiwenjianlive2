package com.google.gson.stream;

import com.google.gson.internal.JsonReaderInternalAccess;
import com.google.gson.internal.p240a.JsonTreeReader;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import kotlin.text.Typography;

/* renamed from: com.google.gson.stream.a */
/* loaded from: classes2.dex */
public class JsonReader implements Closeable {

    /* renamed from: A */
    private static final int f25592A = 5;

    /* renamed from: B */
    private static final int f25593B = 6;

    /* renamed from: C */
    private static final int f25594C = 7;

    /* renamed from: b */
    private static final char[] f25595b = ")]}'\n".toCharArray();

    /* renamed from: c */
    private static final long f25596c = -922337203685477580L;

    /* renamed from: d */
    private static final int f25597d = 0;

    /* renamed from: e */
    private static final int f25598e = 1;

    /* renamed from: f */
    private static final int f25599f = 2;

    /* renamed from: g */
    private static final int f25600g = 3;

    /* renamed from: h */
    private static final int f25601h = 4;

    /* renamed from: i */
    private static final int f25602i = 5;

    /* renamed from: j */
    private static final int f25603j = 6;

    /* renamed from: k */
    private static final int f25604k = 7;

    /* renamed from: l */
    private static final int f25605l = 8;

    /* renamed from: m */
    private static final int f25606m = 9;

    /* renamed from: n */
    private static final int f25607n = 10;

    /* renamed from: o */
    private static final int f25608o = 11;

    /* renamed from: p */
    private static final int f25609p = 12;

    /* renamed from: q */
    private static final int f25610q = 13;

    /* renamed from: r */
    private static final int f25611r = 14;

    /* renamed from: s */
    private static final int f25612s = 15;

    /* renamed from: t */
    private static final int f25613t = 16;

    /* renamed from: u */
    private static final int f25614u = 17;

    /* renamed from: v */
    private static final int f25615v = 0;

    /* renamed from: w */
    private static final int f25616w = 1;

    /* renamed from: x */
    private static final int f25617x = 2;

    /* renamed from: y */
    private static final int f25618y = 3;

    /* renamed from: z */
    private static final int f25619z = 4;

    /* renamed from: D */
    private final Reader f25620D;

    /* renamed from: K */
    private long f25627K;

    /* renamed from: L */
    private int f25628L;

    /* renamed from: M */
    private String f25629M;

    /* renamed from: O */
    private int f25631O;

    /* renamed from: E */
    private boolean f25621E = false;

    /* renamed from: F */
    private final char[] f25622F = new char[1024];

    /* renamed from: G */
    private int f25623G = 0;

    /* renamed from: H */
    private int f25624H = 0;

    /* renamed from: I */
    private int f25625I = 0;

    /* renamed from: J */
    private int f25626J = 0;

    /* renamed from: a */
    int f25634a = 0;

    /* renamed from: N */
    private int[] f25630N = new int[32];

    /* renamed from: P */
    private String[] f25632P = new String[32];

    /* renamed from: Q */
    private int[] f25633Q = new int[32];

    static {
        JsonReaderInternalAccess.f25573a = new JsonReaderInternalAccess() { // from class: com.google.gson.stream.a.1
            @Override // com.google.gson.internal.JsonReaderInternalAccess
            /* renamed from: a */
            public void mo16037a(JsonReader aVar) throws IOException {
                if (aVar instanceof JsonTreeReader) {
                    ((JsonTreeReader) aVar).m16297o();
                    return;
                }
                int i = aVar.f25634a;
                if (i == 0) {
                    i = aVar.m16046r();
                }
                if (i == 13) {
                    aVar.f25634a = 9;
                } else if (i == 12) {
                    aVar.f25634a = 8;
                } else if (i == 14) {
                    aVar.f25634a = 10;
                } else {
                    throw new IllegalStateException("Expected a name but was " + aVar.mo16058f() + aVar.m16045s());
                }
            }
        };
    }

    public JsonReader(Reader reader) {
        this.f25631O = 0;
        int[] iArr = this.f25630N;
        int i = this.f25631O;
        this.f25631O = i + 1;
        iArr[i] = 6;
        if (reader != null) {
            this.f25620D = reader;
            return;
        }
        throw new NullPointerException("in == null");
    }

    /* renamed from: a */
    public final void m16068a(boolean z) {
        this.f25621E = z;
    }

    /* renamed from: q */
    public final boolean m16047q() {
        return this.f25621E;
    }

    /* renamed from: a */
    public void mo16072a() throws IOException {
        int i = this.f25634a;
        if (i == 0) {
            i = m16046r();
        }
        if (i == 3) {
            m16070a(1);
            this.f25633Q[this.f25631O - 1] = 0;
            this.f25634a = 0;
            return;
        }
        throw new IllegalStateException("Expected BEGIN_ARRAY but was " + mo16058f() + m16045s());
    }

    /* renamed from: b */
    public void mo16067b() throws IOException {
        int i = this.f25634a;
        if (i == 0) {
            i = m16046r();
        }
        if (i == 4) {
            this.f25631O--;
            int[] iArr = this.f25633Q;
            int i2 = this.f25631O - 1;
            iArr[i2] = iArr[i2] + 1;
            this.f25634a = 0;
            return;
        }
        throw new IllegalStateException("Expected END_ARRAY but was " + mo16058f() + m16045s());
    }

    /* renamed from: c */
    public void mo16062c() throws IOException {
        int i = this.f25634a;
        if (i == 0) {
            i = m16046r();
        }
        if (i == 1) {
            m16070a(3);
            this.f25634a = 0;
            return;
        }
        throw new IllegalStateException("Expected BEGIN_OBJECT but was " + mo16058f() + m16045s());
    }

    /* renamed from: d */
    public void mo16060d() throws IOException {
        int i = this.f25634a;
        if (i == 0) {
            i = m16046r();
        }
        if (i == 2) {
            this.f25631O--;
            String[] strArr = this.f25632P;
            int i2 = this.f25631O;
            strArr[i2] = null;
            int[] iArr = this.f25633Q;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
            this.f25634a = 0;
            return;
        }
        throw new IllegalStateException("Expected END_OBJECT but was " + mo16058f() + m16045s());
    }

    /* renamed from: e */
    public boolean mo16059e() throws IOException {
        int i = this.f25634a;
        if (i == 0) {
            i = m16046r();
        }
        return (i == 2 || i == 4) ? false : true;
    }

    /* renamed from: f */
    public JsonToken mo16058f() throws IOException {
        int i = this.f25634a;
        if (i == 0) {
            i = m16046r();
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

    /* renamed from: r */
    int m16046r() throws IOException {
        int b;
        int[] iArr = this.f25630N;
        int i = this.f25631O;
        int i2 = iArr[i - 1];
        if (i2 == 1) {
            iArr[i - 1] = 2;
        } else if (i2 == 2) {
            int b2 = m16063b(true);
            if (b2 != 44) {
                if (b2 == 59) {
                    m16041w();
                } else if (b2 == 93) {
                    this.f25634a = 4;
                    return 4;
                } else {
                    throw m16064b("Unterminated array");
                }
            }
        } else if (i2 == 3 || i2 == 5) {
            this.f25630N[this.f25631O - 1] = 4;
            if (i2 == 5 && (b = m16063b(true)) != 44) {
                if (b == 59) {
                    m16041w();
                } else if (b == 125) {
                    this.f25634a = 2;
                    return 2;
                } else {
                    throw m16064b("Unterminated object");
                }
            }
            int b3 = m16063b(true);
            if (b3 == 34) {
                this.f25634a = 13;
                return 13;
            } else if (b3 == 39) {
                m16041w();
                this.f25634a = 12;
                return 12;
            } else if (b3 != 125) {
                m16041w();
                this.f25623G--;
                if (m16071a((char) b3)) {
                    this.f25634a = 14;
                    return 14;
                }
                throw m16064b("Expected name");
            } else if (i2 != 5) {
                this.f25634a = 2;
                return 2;
            } else {
                throw m16064b("Expected name");
            }
        } else if (i2 == 4) {
            iArr[i - 1] = 5;
            int b4 = m16063b(true);
            if (b4 != 58) {
                if (b4 == 61) {
                    m16041w();
                    if (this.f25623G < this.f25624H || m16065b(1)) {
                        char[] cArr = this.f25622F;
                        int i3 = this.f25623G;
                        if (cArr[i3] == '>') {
                            this.f25623G = i3 + 1;
                        }
                    }
                } else {
                    throw m16064b("Expected ':'");
                }
            }
        } else if (i2 == 6) {
            if (this.f25621E) {
                m16038z();
            }
            this.f25630N[this.f25631O - 1] = 7;
        } else if (i2 == 7) {
            if (m16063b(false) == -1) {
                this.f25634a = 17;
                return 17;
            }
            m16041w();
            this.f25623G--;
        } else if (i2 == 8) {
            throw new IllegalStateException("JsonReader is closed");
        }
        int b5 = m16063b(true);
        if (b5 == 34) {
            this.f25634a = 9;
            return 9;
        } else if (b5 != 39) {
            if (!(b5 == 44 || b5 == 59)) {
                if (b5 == 91) {
                    this.f25634a = 3;
                    return 3;
                } else if (b5 != 93) {
                    if (b5 != 123) {
                        this.f25623G--;
                        int o = m16049o();
                        if (o != 0) {
                            return o;
                        }
                        int t = m16044t();
                        if (t != 0) {
                            return t;
                        }
                        if (m16071a(this.f25622F[this.f25623G])) {
                            m16041w();
                            this.f25634a = 10;
                            return 10;
                        }
                        throw m16064b("Expected value");
                    }
                    this.f25634a = 1;
                    return 1;
                } else if (i2 == 1) {
                    this.f25634a = 4;
                    return 4;
                }
            }
            if (i2 == 1 || i2 == 2) {
                m16041w();
                this.f25623G--;
                this.f25634a = 7;
                return 7;
            }
            throw m16064b("Unexpected value");
        } else {
            m16041w();
            this.f25634a = 8;
            return 8;
        }
    }

    /* renamed from: o */
    private int m16049o() throws IOException {
        int i;
        String str;
        String str2;
        char c = this.f25622F[this.f25623G];
        if (c == 't' || c == 'T') {
            str2 = "true";
            str = "TRUE";
            i = 5;
        } else if (c == 'f' || c == 'F') {
            str2 = "false";
            str = "FALSE";
            i = 6;
        } else if (c != 'n' && c != 'N') {
            return 0;
        } else {
            str2 = "null";
            str = "NULL";
            i = 7;
        }
        int length = str2.length();
        for (int i2 = 1; i2 < length; i2++) {
            if (this.f25623G + i2 >= this.f25624H && !m16065b(i2 + 1)) {
                return 0;
            }
            char c2 = this.f25622F[this.f25623G + i2];
            if (!(c2 == str2.charAt(i2) || c2 == str.charAt(i2))) {
                return 0;
            }
        }
        if ((this.f25623G + length < this.f25624H || m16065b(length + 1)) && m16071a(this.f25622F[this.f25623G + length])) {
            return 0;
        }
        this.f25623G += length;
        this.f25634a = i;
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a0, code lost:
        if (m16071a(r14) != false) goto L_0x00d8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a2, code lost:
        if (r9 != 2) goto L_0x00c6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a4, code lost:
        if (r10 == false) goto L_0x00c6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00aa, code lost:
        if (r11 != Long.MIN_VALUE) goto L_0x00ae;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ac, code lost:
        if (r13 == false) goto L_0x00c6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b2, code lost:
        if (r11 != 0) goto L_0x00b6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b4, code lost:
        if (r13 != false) goto L_0x00c6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00b6, code lost:
        if (r13 == false) goto L_0x00b9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00b9, code lost:
        r11 = -r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ba, code lost:
        r18.f25627K = r11;
        r18.f25623G += r3;
        r18.f25634a = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00c5, code lost:
        return 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00c6, code lost:
        if (r9 == 2) goto L_0x00d1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00c9, code lost:
        if (r9 == 4) goto L_0x00d1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00cc, code lost:
        if (r9 != 7) goto L_0x00cf;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00cf, code lost:
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00d1, code lost:
        r18.f25628L = r3;
        r18.f25634a = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00d7, code lost:
        return 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00d8, code lost:
        return 0;
     */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int m16044t() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.JsonReader.m16044t():int");
    }

    /* renamed from: a */
    private boolean m16071a(char c) throws IOException {
        switch (c) {
            case '\t':
            case '\n':
            case '\f':
            case '\r':
            case ' ':
            case ',':
            case ':':
            case '[':
            case ']':
            case '{':
            case '}':
                return false;
            case '#':
            case '/':
            case ';':
            case '=':
            case '\\':
                m16041w();
                return false;
            default:
                return true;
        }
    }

    /* renamed from: g */
    public String mo16057g() throws IOException {
        String str;
        int i = this.f25634a;
        if (i == 0) {
            i = m16046r();
        }
        if (i == 14) {
            str = m16043u();
        } else if (i == 12) {
            str = m16066b('\'');
        } else if (i == 13) {
            str = m16066b(Typography.quote);
        } else {
            throw new IllegalStateException("Expected a name but was " + mo16058f() + m16045s());
        }
        this.f25634a = 0;
        this.f25632P[this.f25631O - 1] = str;
        return str;
    }

    /* renamed from: h */
    public String mo16056h() throws IOException {
        String str;
        int i = this.f25634a;
        if (i == 0) {
            i = m16046r();
        }
        if (i == 10) {
            str = m16043u();
        } else if (i == 8) {
            str = m16066b('\'');
        } else if (i == 9) {
            str = m16066b(Typography.quote);
        } else if (i == 11) {
            str = this.f25629M;
            this.f25629M = null;
        } else if (i == 15) {
            str = Long.toString(this.f25627K);
        } else if (i == 16) {
            str = new String(this.f25622F, this.f25623G, this.f25628L);
            this.f25623G += this.f25628L;
        } else {
            throw new IllegalStateException("Expected a string but was " + mo16058f() + m16045s());
        }
        this.f25634a = 0;
        int[] iArr = this.f25633Q;
        int i2 = this.f25631O - 1;
        iArr[i2] = iArr[i2] + 1;
        return str;
    }

    /* renamed from: i */
    public boolean mo16055i() throws IOException {
        int i = this.f25634a;
        if (i == 0) {
            i = m16046r();
        }
        if (i == 5) {
            this.f25634a = 0;
            int[] iArr = this.f25633Q;
            int i2 = this.f25631O - 1;
            iArr[i2] = iArr[i2] + 1;
            return true;
        } else if (i == 6) {
            this.f25634a = 0;
            int[] iArr2 = this.f25633Q;
            int i3 = this.f25631O - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return false;
        } else {
            throw new IllegalStateException("Expected a boolean but was " + mo16058f() + m16045s());
        }
    }

    /* renamed from: j */
    public void mo16054j() throws IOException {
        int i = this.f25634a;
        if (i == 0) {
            i = m16046r();
        }
        if (i == 7) {
            this.f25634a = 0;
            int[] iArr = this.f25633Q;
            int i2 = this.f25631O - 1;
            iArr[i2] = iArr[i2] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + mo16058f() + m16045s());
    }

    /* renamed from: k */
    public double mo16053k() throws IOException {
        int i = this.f25634a;
        if (i == 0) {
            i = m16046r();
        }
        if (i == 15) {
            this.f25634a = 0;
            int[] iArr = this.f25633Q;
            int i2 = this.f25631O - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.f25627K;
        }
        if (i == 16) {
            this.f25629M = new String(this.f25622F, this.f25623G, this.f25628L);
            this.f25623G += this.f25628L;
        } else if (i == 8 || i == 9) {
            this.f25629M = m16066b(i == 8 ? '\'' : Typography.quote);
        } else if (i == 10) {
            this.f25629M = m16043u();
        } else if (i != 11) {
            throw new IllegalStateException("Expected a double but was " + mo16058f() + m16045s());
        }
        this.f25634a = 11;
        double parseDouble = Double.parseDouble(this.f25629M);
        if (this.f25621E || (!Double.isNaN(parseDouble) && !Double.isInfinite(parseDouble))) {
            this.f25629M = null;
            this.f25634a = 0;
            int[] iArr2 = this.f25633Q;
            int i3 = this.f25631O - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return parseDouble;
        }
        throw new MalformedJsonException("JSON forbids NaN and infinities: " + parseDouble + m16045s());
    }

    /* renamed from: l */
    public long mo16052l() throws IOException {
        int i = this.f25634a;
        if (i == 0) {
            i = m16046r();
        }
        if (i == 15) {
            this.f25634a = 0;
            int[] iArr = this.f25633Q;
            int i2 = this.f25631O - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.f25627K;
        }
        if (i == 16) {
            this.f25629M = new String(this.f25622F, this.f25623G, this.f25628L);
            this.f25623G += this.f25628L;
        } else if (i == 8 || i == 9 || i == 10) {
            if (i == 10) {
                this.f25629M = m16043u();
            } else {
                this.f25629M = m16066b(i == 8 ? '\'' : Typography.quote);
            }
            try {
                long parseLong = Long.parseLong(this.f25629M);
                this.f25634a = 0;
                int[] iArr2 = this.f25633Q;
                int i3 = this.f25631O - 1;
                iArr2[i3] = iArr2[i3] + 1;
                return parseLong;
            } catch (NumberFormatException unused) {
            }
        } else {
            throw new IllegalStateException("Expected a long but was " + mo16058f() + m16045s());
        }
        this.f25634a = 11;
        double parseDouble = Double.parseDouble(this.f25629M);
        long j = (long) parseDouble;
        if (j == parseDouble) {
            this.f25629M = null;
            this.f25634a = 0;
            int[] iArr3 = this.f25633Q;
            int i4 = this.f25631O - 1;
            iArr3[i4] = iArr3[i4] + 1;
            return j;
        }
        throw new NumberFormatException("Expected a long but was " + this.f25629M + m16045s());
    }

    /* renamed from: b */
    private String m16066b(char c) throws IOException {
        char[] cArr = this.f25622F;
        StringBuilder sb = null;
        do {
            int i = this.f25623G;
            int i2 = this.f25624H;
            int i3 = i;
            while (i < i2) {
                int i4 = i + 1;
                char c2 = cArr[i];
                if (c2 == c) {
                    this.f25623G = i4;
                    int i5 = (i4 - i3) - 1;
                    if (sb == null) {
                        return new String(cArr, i3, i5);
                    }
                    sb.append(cArr, i3, i5);
                    return sb.toString();
                } else if (c2 == '\\') {
                    this.f25623G = i4;
                    int i6 = (i4 - i3) - 1;
                    if (sb == null) {
                        sb = new StringBuilder(Math.max((i6 + 1) * 2, 16));
                    }
                    sb.append(cArr, i3, i6);
                    sb.append(m16039y());
                    i = this.f25623G;
                    i2 = this.f25624H;
                    i3 = i;
                } else {
                    if (c2 == '\n') {
                        this.f25625I++;
                        this.f25626J = i4;
                    }
                    i = i4;
                }
            }
            if (sb == null) {
                sb = new StringBuilder(Math.max((i - i3) * 2, 16));
            }
            sb.append(cArr, i3, i - i3);
            this.f25623G = i;
        } while (m16065b(1));
        throw m16064b("Unterminated string");
    }

    /* renamed from: u */
    private String m16043u() throws IOException {
        String str;
        int i = 0;
        StringBuilder sb = null;
        int i2 = 0;
        while (true) {
            int i3 = this.f25623G;
            if (i3 + i2 < this.f25624H) {
                switch (this.f25622F[i3 + i2]) {
                    case '\t':
                    case '\n':
                    case '\f':
                    case '\r':
                    case ' ':
                    case ',':
                    case ':':
                    case '[':
                    case ']':
                    case '{':
                    case '}':
                        break;
                    case '#':
                    case '/':
                    case ';':
                    case '=':
                    case '\\':
                        m16041w();
                        break;
                    default:
                        i2++;
                }
            } else if (i2 >= this.f25622F.length) {
                if (sb == null) {
                    sb = new StringBuilder(Math.max(i2, 16));
                }
                sb.append(this.f25622F, this.f25623G, i2);
                this.f25623G += i2;
                if (m16065b(1)) {
                    i2 = 0;
                }
            } else if (m16065b(i2 + 1)) {
            }
        }
        i = i2;
        if (sb == null) {
            str = new String(this.f25622F, this.f25623G, i);
        } else {
            sb.append(this.f25622F, this.f25623G, i);
            str = sb.toString();
        }
        this.f25623G += i;
        return str;
    }

    /* renamed from: c */
    private void m16061c(char c) throws IOException {
        char[] cArr = this.f25622F;
        do {
            int i = this.f25623G;
            int i2 = this.f25624H;
            while (i < i2) {
                int i3 = i + 1;
                char c2 = cArr[i];
                if (c2 == c) {
                    this.f25623G = i3;
                    return;
                } else if (c2 == '\\') {
                    this.f25623G = i3;
                    m16039y();
                    i = this.f25623G;
                    i2 = this.f25624H;
                } else {
                    if (c2 == '\n') {
                        this.f25625I++;
                        this.f25626J = i3;
                    }
                    i = i3;
                }
            }
            this.f25623G = i;
        } while (m16065b(1));
        throw m16064b("Unterminated string");
    }

    /* renamed from: v */
    private void m16042v() throws IOException {
        do {
            int i = 0;
            while (true) {
                int i2 = this.f25623G;
                if (i2 + i < this.f25624H) {
                    switch (this.f25622F[i2 + i]) {
                        case '\t':
                        case '\n':
                        case '\f':
                        case '\r':
                        case ' ':
                        case ',':
                        case ':':
                        case '[':
                        case ']':
                        case '{':
                        case '}':
                            break;
                        case '#':
                        case '/':
                        case ';':
                        case '=':
                        case '\\':
                            m16041w();
                            break;
                        default:
                            i++;
                    }
                } else {
                    this.f25623G = i2 + i;
                }
            }
            this.f25623G += i;
            return;
        } while (m16065b(1));
    }

    /* renamed from: m */
    public int mo16051m() throws IOException {
        int i = this.f25634a;
        if (i == 0) {
            i = m16046r();
        }
        if (i == 15) {
            long j = this.f25627K;
            int i2 = (int) j;
            if (j == i2) {
                this.f25634a = 0;
                int[] iArr = this.f25633Q;
                int i3 = this.f25631O - 1;
                iArr[i3] = iArr[i3] + 1;
                return i2;
            }
            throw new NumberFormatException("Expected an int but was " + this.f25627K + m16045s());
        }
        if (i == 16) {
            this.f25629M = new String(this.f25622F, this.f25623G, this.f25628L);
            this.f25623G += this.f25628L;
        } else if (i == 8 || i == 9 || i == 10) {
            if (i == 10) {
                this.f25629M = m16043u();
            } else {
                this.f25629M = m16066b(i == 8 ? '\'' : Typography.quote);
            }
            try {
                int parseInt = Integer.parseInt(this.f25629M);
                this.f25634a = 0;
                int[] iArr2 = this.f25633Q;
                int i4 = this.f25631O - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        } else {
            throw new IllegalStateException("Expected an int but was " + mo16058f() + m16045s());
        }
        this.f25634a = 11;
        double parseDouble = Double.parseDouble(this.f25629M);
        int i5 = (int) parseDouble;
        if (i5 == parseDouble) {
            this.f25629M = null;
            this.f25634a = 0;
            int[] iArr3 = this.f25633Q;
            int i6 = this.f25631O - 1;
            iArr3[i6] = iArr3[i6] + 1;
            return i5;
        }
        throw new NumberFormatException("Expected an int but was " + this.f25629M + m16045s());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f25634a = 0;
        this.f25630N[0] = 8;
        this.f25631O = 1;
        this.f25620D.close();
    }

    /* renamed from: n */
    public void mo16050n() throws IOException {
        int i = 0;
        do {
            int i2 = this.f25634a;
            if (i2 == 0) {
                i2 = m16046r();
            }
            if (i2 == 3) {
                m16070a(1);
                i++;
            } else if (i2 == 1) {
                m16070a(3);
                i++;
            } else if (i2 == 4) {
                this.f25631O--;
                i--;
            } else if (i2 == 2) {
                this.f25631O--;
                i--;
            } else if (i2 == 14 || i2 == 10) {
                m16042v();
            } else if (i2 == 8 || i2 == 12) {
                m16061c('\'');
            } else if (i2 == 9 || i2 == 13) {
                m16061c(Typography.quote);
            } else if (i2 == 16) {
                this.f25623G += this.f25628L;
            }
            this.f25634a = 0;
        } while (i != 0);
        int[] iArr = this.f25633Q;
        int i3 = this.f25631O;
        int i4 = i3 - 1;
        iArr[i4] = iArr[i4] + 1;
        this.f25632P[i3 - 1] = "null";
    }

    /* renamed from: a */
    private void m16070a(int i) {
        int i2 = this.f25631O;
        int[] iArr = this.f25630N;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[i2 * 2];
            int[] iArr3 = new int[i2 * 2];
            String[] strArr = new String[i2 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            System.arraycopy(this.f25633Q, 0, iArr3, 0, this.f25631O);
            System.arraycopy(this.f25632P, 0, strArr, 0, this.f25631O);
            this.f25630N = iArr2;
            this.f25633Q = iArr3;
            this.f25632P = strArr;
        }
        int[] iArr4 = this.f25630N;
        int i3 = this.f25631O;
        this.f25631O = i3 + 1;
        iArr4[i3] = i;
    }

    /* renamed from: b */
    private boolean m16065b(int i) throws IOException {
        int i2;
        char[] cArr = this.f25622F;
        int i3 = this.f25626J;
        int i4 = this.f25623G;
        this.f25626J = i3 - i4;
        int i5 = this.f25624H;
        if (i5 != i4) {
            this.f25624H = i5 - i4;
            System.arraycopy(cArr, i4, cArr, 0, this.f25624H);
        } else {
            this.f25624H = 0;
        }
        this.f25623G = 0;
        do {
            Reader reader = this.f25620D;
            int i6 = this.f25624H;
            int read = reader.read(cArr, i6, cArr.length - i6);
            if (read == -1) {
                return false;
            }
            this.f25624H += read;
            if (this.f25625I == 0 && (i2 = this.f25626J) == 0 && this.f25624H > 0 && cArr[0] == 65279) {
                this.f25623G++;
                this.f25626J = i2 + 1;
                i++;
            }
        } while (this.f25624H < i);
        return true;
    }

    /* renamed from: b */
    private int m16063b(boolean z) throws IOException {
        char[] cArr = this.f25622F;
        int i = this.f25623G;
        int i2 = this.f25624H;
        while (true) {
            if (i == i2) {
                this.f25623G = i;
                if (m16065b(1)) {
                    i = this.f25623G;
                    i2 = this.f25624H;
                } else if (!z) {
                    return -1;
                } else {
                    throw new EOFException("End of input" + m16045s());
                }
            }
            int i3 = i + 1;
            char c = cArr[i];
            if (c == '\n') {
                this.f25625I++;
                this.f25626J = i3;
            } else if (!(c == ' ' || c == '\r' || c == '\t')) {
                if (c == '/') {
                    this.f25623G = i3;
                    if (i3 == i2) {
                        this.f25623G--;
                        boolean b = m16065b(2);
                        this.f25623G++;
                        if (!b) {
                            return c;
                        }
                    }
                    m16041w();
                    int i4 = this.f25623G;
                    char c2 = cArr[i4];
                    if (c2 == '*') {
                        this.f25623G = i4 + 1;
                        if (m16069a("*/")) {
                            i = this.f25623G + 2;
                            i2 = this.f25624H;
                        } else {
                            throw m16064b("Unterminated comment");
                        }
                    } else if (c2 != '/') {
                        return c;
                    } else {
                        this.f25623G = i4 + 1;
                        m16040x();
                        i = this.f25623G;
                        i2 = this.f25624H;
                    }
                } else if (c == '#') {
                    this.f25623G = i3;
                    m16041w();
                    m16040x();
                    i = this.f25623G;
                    i2 = this.f25624H;
                } else {
                    this.f25623G = i3;
                    return c;
                }
            }
            i = i3;
        }
    }

    /* renamed from: w */
    private void m16041w() throws IOException {
        if (!this.f25621E) {
            throw m16064b("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    /* renamed from: x */
    private void m16040x() throws IOException {
        char c;
        do {
            if (this.f25623G < this.f25624H || m16065b(1)) {
                char[] cArr = this.f25622F;
                int i = this.f25623G;
                this.f25623G = i + 1;
                c = cArr[i];
                if (c == '\n') {
                    this.f25625I++;
                    this.f25626J = this.f25623G;
                    return;
                }
            } else {
                return;
            }
        } while (c != '\r');
    }

    /* renamed from: a */
    private boolean m16069a(String str) throws IOException {
        int length = str.length();
        while (true) {
            if (this.f25623G + length > this.f25624H && !m16065b(length)) {
                return false;
            }
            char[] cArr = this.f25622F;
            int i = this.f25623G;
            if (cArr[i] == '\n') {
                this.f25625I++;
                this.f25626J = i + 1;
            } else {
                for (int i2 = 0; i2 < length; i2++) {
                    if (this.f25622F[this.f25623G + i2] != str.charAt(i2)) {
                        break;
                    }
                }
                return true;
            }
            this.f25623G++;
        }
    }

    public String toString() {
        return getClass().getSimpleName() + m16045s();
    }

    /* renamed from: s */
    String m16045s() {
        return " at line " + (this.f25625I + 1) + " column " + ((this.f25623G - this.f25626J) + 1) + " path " + mo16048p();
    }

    /* renamed from: p */
    public String mo16048p() {
        StringBuilder sb = new StringBuilder();
        sb.append(Typography.dollar);
        int i = this.f25631O;
        for (int i2 = 0; i2 < i; i2++) {
            switch (this.f25630N[i2]) {
                case 1:
                case 2:
                    sb.append('[');
                    sb.append(this.f25633Q[i2]);
                    sb.append(']');
                    break;
                case 3:
                case 4:
                case 5:
                    sb.append('.');
                    String[] strArr = this.f25632P;
                    if (strArr[i2] != null) {
                        sb.append(strArr[i2]);
                        break;
                    } else {
                        break;
                    }
            }
        }
        return sb.toString();
    }

    /* renamed from: y */
    private char m16039y() throws IOException {
        int i;
        if (this.f25623G != this.f25624H || m16065b(1)) {
            char[] cArr = this.f25622F;
            int i2 = this.f25623G;
            this.f25623G = i2 + 1;
            char c = cArr[i2];
            if (c == '\n') {
                this.f25625I++;
                this.f25626J = this.f25623G;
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
                switch (c) {
                    case 't':
                        return '\t';
                    case 'u':
                        if (this.f25623G + 4 <= this.f25624H || m16065b(4)) {
                            char c2 = 0;
                            int i3 = this.f25623G;
                            int i4 = i3 + 4;
                            while (i3 < i4) {
                                char c3 = this.f25622F[i3];
                                char c4 = (char) (c2 << 4);
                                if (c3 >= '0' && c3 <= '9') {
                                    i = c3 - '0';
                                } else if (c3 >= 'a' && c3 <= 'f') {
                                    i = (c3 - 'a') + 10;
                                } else if (c3 < 'A' || c3 > 'F') {
                                    throw new NumberFormatException("\\u" + new String(this.f25622F, this.f25623G, 4));
                                } else {
                                    i = (c3 - 'A') + 10;
                                }
                                c2 = (char) (c4 + i);
                                i3++;
                            }
                            this.f25623G += 4;
                            return c2;
                        }
                        throw m16064b("Unterminated escape sequence");
                    default:
                        throw m16064b("Invalid escape sequence");
                }
            }
            return c;
        }
        throw m16064b("Unterminated escape sequence");
    }

    /* renamed from: b */
    private IOException m16064b(String str) throws IOException {
        throw new MalformedJsonException(str + m16045s());
    }

    /* renamed from: z */
    private void m16038z() throws IOException {
        m16063b(true);
        this.f25623G--;
        int i = this.f25623G;
        char[] cArr = f25595b;
        if (i + cArr.length <= this.f25624H || m16065b(cArr.length)) {
            int i2 = 0;
            while (true) {
                char[] cArr2 = f25595b;
                if (i2 >= cArr2.length) {
                    this.f25623G += cArr2.length;
                    return;
                } else if (this.f25622F[this.f25623G + i2] == cArr2[i2]) {
                    i2++;
                } else {
                    return;
                }
            }
        }
    }
}
