package com.google.gson.stream;

import com.google.gson.internal.JsonReaderInternalAccess;
import com.google.gson.internal.p220a.JsonTreeReader;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import kotlin.text.Typography;

/* renamed from: com.google.gson.stream.a */
/* loaded from: classes.dex */
public class JsonReader implements Closeable {

    /* renamed from: A */
    private static final int f23566A = 5;

    /* renamed from: B */
    private static final int f23567B = 6;

    /* renamed from: C */
    private static final int f23568C = 7;

    /* renamed from: b */
    private static final char[] f23569b = ")]}'\n".toCharArray();

    /* renamed from: c */
    private static final long f23570c = -922337203685477580L;

    /* renamed from: d */
    private static final int f23571d = 0;

    /* renamed from: e */
    private static final int f23572e = 1;

    /* renamed from: f */
    private static final int f23573f = 2;

    /* renamed from: g */
    private static final int f23574g = 3;

    /* renamed from: h */
    private static final int f23575h = 4;

    /* renamed from: i */
    private static final int f23576i = 5;

    /* renamed from: j */
    private static final int f23577j = 6;

    /* renamed from: k */
    private static final int f23578k = 7;

    /* renamed from: l */
    private static final int f23579l = 8;

    /* renamed from: m */
    private static final int f23580m = 9;

    /* renamed from: n */
    private static final int f23581n = 10;

    /* renamed from: o */
    private static final int f23582o = 11;

    /* renamed from: p */
    private static final int f23583p = 12;

    /* renamed from: q */
    private static final int f23584q = 13;

    /* renamed from: r */
    private static final int f23585r = 14;

    /* renamed from: s */
    private static final int f23586s = 15;

    /* renamed from: t */
    private static final int f23587t = 16;

    /* renamed from: u */
    private static final int f23588u = 17;

    /* renamed from: v */
    private static final int f23589v = 0;

    /* renamed from: w */
    private static final int f23590w = 1;

    /* renamed from: x */
    private static final int f23591x = 2;

    /* renamed from: y */
    private static final int f23592y = 3;

    /* renamed from: z */
    private static final int f23593z = 4;

    /* renamed from: D */
    private final Reader f23594D;

    /* renamed from: K */
    private long f23601K;

    /* renamed from: L */
    private int f23602L;

    /* renamed from: M */
    private String f23603M;

    /* renamed from: O */
    private int f23605O;

    /* renamed from: E */
    private boolean f23595E = false;

    /* renamed from: F */
    private final char[] f23596F = new char[1024];

    /* renamed from: G */
    private int f23597G = 0;

    /* renamed from: H */
    private int f23598H = 0;

    /* renamed from: I */
    private int f23599I = 0;

    /* renamed from: J */
    private int f23600J = 0;

    /* renamed from: a */
    int f23608a = 0;

    /* renamed from: N */
    private int[] f23604N = new int[32];

    /* renamed from: P */
    private String[] f23606P = new String[32];

    /* renamed from: Q */
    private int[] f23607Q = new int[32];

    static {
        JsonReaderInternalAccess.f23547a = new JsonReaderInternalAccess() { // from class: com.google.gson.stream.a.1
            @Override // com.google.gson.internal.JsonReaderInternalAccess
            /* renamed from: a */
            public void mo13452a(JsonReader aVar) throws IOException {
                if (aVar instanceof JsonTreeReader) {
                    ((JsonTreeReader) aVar).m13712o();
                    return;
                }
                int i = aVar.f23608a;
                if (i == 0) {
                    i = aVar.m13461r();
                }
                if (i == 13) {
                    aVar.f23608a = 9;
                } else if (i == 12) {
                    aVar.f23608a = 8;
                } else if (i == 14) {
                    aVar.f23608a = 10;
                } else {
                    throw new IllegalStateException("Expected a name but was " + aVar.mo13473f() + aVar.m13460s());
                }
            }
        };
    }

    public JsonReader(Reader reader) {
        this.f23605O = 0;
        int[] iArr = this.f23604N;
        int i = this.f23605O;
        this.f23605O = i + 1;
        iArr[i] = 6;
        if (reader != null) {
            this.f23594D = reader;
            return;
        }
        throw new NullPointerException("in == null");
    }

    /* renamed from: a */
    public final void m13483a(boolean z) {
        this.f23595E = z;
    }

    /* renamed from: q */
    public final boolean m13462q() {
        return this.f23595E;
    }

    /* renamed from: a */
    public void mo13487a() throws IOException {
        int i = this.f23608a;
        if (i == 0) {
            i = m13461r();
        }
        if (i == 3) {
            m13485a(1);
            this.f23607Q[this.f23605O - 1] = 0;
            this.f23608a = 0;
            return;
        }
        throw new IllegalStateException("Expected BEGIN_ARRAY but was " + mo13473f() + m13460s());
    }

    /* renamed from: b */
    public void mo13482b() throws IOException {
        int i = this.f23608a;
        if (i == 0) {
            i = m13461r();
        }
        if (i == 4) {
            this.f23605O--;
            int[] iArr = this.f23607Q;
            int i2 = this.f23605O - 1;
            iArr[i2] = iArr[i2] + 1;
            this.f23608a = 0;
            return;
        }
        throw new IllegalStateException("Expected END_ARRAY but was " + mo13473f() + m13460s());
    }

    /* renamed from: c */
    public void mo13477c() throws IOException {
        int i = this.f23608a;
        if (i == 0) {
            i = m13461r();
        }
        if (i == 1) {
            m13485a(3);
            this.f23608a = 0;
            return;
        }
        throw new IllegalStateException("Expected BEGIN_OBJECT but was " + mo13473f() + m13460s());
    }

    /* renamed from: d */
    public void mo13475d() throws IOException {
        int i = this.f23608a;
        if (i == 0) {
            i = m13461r();
        }
        if (i == 2) {
            this.f23605O--;
            String[] strArr = this.f23606P;
            int i2 = this.f23605O;
            strArr[i2] = null;
            int[] iArr = this.f23607Q;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
            this.f23608a = 0;
            return;
        }
        throw new IllegalStateException("Expected END_OBJECT but was " + mo13473f() + m13460s());
    }

    /* renamed from: e */
    public boolean mo13474e() throws IOException {
        int i = this.f23608a;
        if (i == 0) {
            i = m13461r();
        }
        return (i == 2 || i == 4) ? false : true;
    }

    /* renamed from: f */
    public JsonToken mo13473f() throws IOException {
        int i = this.f23608a;
        if (i == 0) {
            i = m13461r();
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
    int m13461r() throws IOException {
        int b;
        int[] iArr = this.f23604N;
        int i = this.f23605O;
        int i2 = iArr[i - 1];
        if (i2 == 1) {
            iArr[i - 1] = 2;
        } else if (i2 == 2) {
            int b2 = m13478b(true);
            if (b2 != 44) {
                if (b2 == 59) {
                    m13456w();
                } else if (b2 == 93) {
                    this.f23608a = 4;
                    return 4;
                } else {
                    throw m13479b("Unterminated array");
                }
            }
        } else if (i2 == 3 || i2 == 5) {
            this.f23604N[this.f23605O - 1] = 4;
            if (i2 == 5 && (b = m13478b(true)) != 44) {
                if (b == 59) {
                    m13456w();
                } else if (b == 125) {
                    this.f23608a = 2;
                    return 2;
                } else {
                    throw m13479b("Unterminated object");
                }
            }
            int b3 = m13478b(true);
            if (b3 == 34) {
                this.f23608a = 13;
                return 13;
            } else if (b3 == 39) {
                m13456w();
                this.f23608a = 12;
                return 12;
            } else if (b3 != 125) {
                m13456w();
                this.f23597G--;
                if (m13486a((char) b3)) {
                    this.f23608a = 14;
                    return 14;
                }
                throw m13479b("Expected name");
            } else if (i2 != 5) {
                this.f23608a = 2;
                return 2;
            } else {
                throw m13479b("Expected name");
            }
        } else if (i2 == 4) {
            iArr[i - 1] = 5;
            int b4 = m13478b(true);
            if (b4 != 58) {
                if (b4 == 61) {
                    m13456w();
                    if (this.f23597G < this.f23598H || m13480b(1)) {
                        char[] cArr = this.f23596F;
                        int i3 = this.f23597G;
                        if (cArr[i3] == '>') {
                            this.f23597G = i3 + 1;
                        }
                    }
                } else {
                    throw m13479b("Expected ':'");
                }
            }
        } else if (i2 == 6) {
            if (this.f23595E) {
                m13453z();
            }
            this.f23604N[this.f23605O - 1] = 7;
        } else if (i2 == 7) {
            if (m13478b(false) == -1) {
                this.f23608a = 17;
                return 17;
            }
            m13456w();
            this.f23597G--;
        } else if (i2 == 8) {
            throw new IllegalStateException("JsonReader is closed");
        }
        int b5 = m13478b(true);
        if (b5 == 34) {
            this.f23608a = 9;
            return 9;
        } else if (b5 != 39) {
            if (!(b5 == 44 || b5 == 59)) {
                if (b5 == 91) {
                    this.f23608a = 3;
                    return 3;
                } else if (b5 != 93) {
                    if (b5 != 123) {
                        this.f23597G--;
                        int o = m13464o();
                        if (o != 0) {
                            return o;
                        }
                        int t = m13459t();
                        if (t != 0) {
                            return t;
                        }
                        if (m13486a(this.f23596F[this.f23597G])) {
                            m13456w();
                            this.f23608a = 10;
                            return 10;
                        }
                        throw m13479b("Expected value");
                    }
                    this.f23608a = 1;
                    return 1;
                } else if (i2 == 1) {
                    this.f23608a = 4;
                    return 4;
                }
            }
            if (i2 == 1 || i2 == 2) {
                m13456w();
                this.f23597G--;
                this.f23608a = 7;
                return 7;
            }
            throw m13479b("Unexpected value");
        } else {
            m13456w();
            this.f23608a = 8;
            return 8;
        }
    }

    /* renamed from: o */
    private int m13464o() throws IOException {
        int i;
        String str;
        String str2;
        char c = this.f23596F[this.f23597G];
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
            if (this.f23597G + i2 >= this.f23598H && !m13480b(i2 + 1)) {
                return 0;
            }
            char c2 = this.f23596F[this.f23597G + i2];
            if (!(c2 == str2.charAt(i2) || c2 == str.charAt(i2))) {
                return 0;
            }
        }
        if ((this.f23597G + length < this.f23598H || m13480b(length + 1)) && m13486a(this.f23596F[this.f23597G + length])) {
            return 0;
        }
        this.f23597G += length;
        this.f23608a = i;
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a0, code lost:
        if (m13486a(r14) != false) goto L_0x00d8;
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
        r18.f23601K = r11;
        r18.f23597G += r3;
        r18.f23608a = 15;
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
        r18.f23602L = r3;
        r18.f23608a = 16;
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
    private int m13459t() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.JsonReader.m13459t():int");
    }

    /* renamed from: a */
    private boolean m13486a(char c) throws IOException {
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
                m13456w();
                return false;
            default:
                return true;
        }
    }

    /* renamed from: g */
    public String mo13472g() throws IOException {
        String str;
        int i = this.f23608a;
        if (i == 0) {
            i = m13461r();
        }
        if (i == 14) {
            str = m13458u();
        } else if (i == 12) {
            str = m13481b('\'');
        } else if (i == 13) {
            str = m13481b(Typography.quote);
        } else {
            throw new IllegalStateException("Expected a name but was " + mo13473f() + m13460s());
        }
        this.f23608a = 0;
        this.f23606P[this.f23605O - 1] = str;
        return str;
    }

    /* renamed from: h */
    public String mo13471h() throws IOException {
        String str;
        int i = this.f23608a;
        if (i == 0) {
            i = m13461r();
        }
        if (i == 10) {
            str = m13458u();
        } else if (i == 8) {
            str = m13481b('\'');
        } else if (i == 9) {
            str = m13481b(Typography.quote);
        } else if (i == 11) {
            str = this.f23603M;
            this.f23603M = null;
        } else if (i == 15) {
            str = Long.toString(this.f23601K);
        } else if (i == 16) {
            str = new String(this.f23596F, this.f23597G, this.f23602L);
            this.f23597G += this.f23602L;
        } else {
            throw new IllegalStateException("Expected a string but was " + mo13473f() + m13460s());
        }
        this.f23608a = 0;
        int[] iArr = this.f23607Q;
        int i2 = this.f23605O - 1;
        iArr[i2] = iArr[i2] + 1;
        return str;
    }

    /* renamed from: i */
    public boolean mo13470i() throws IOException {
        int i = this.f23608a;
        if (i == 0) {
            i = m13461r();
        }
        if (i == 5) {
            this.f23608a = 0;
            int[] iArr = this.f23607Q;
            int i2 = this.f23605O - 1;
            iArr[i2] = iArr[i2] + 1;
            return true;
        } else if (i == 6) {
            this.f23608a = 0;
            int[] iArr2 = this.f23607Q;
            int i3 = this.f23605O - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return false;
        } else {
            throw new IllegalStateException("Expected a boolean but was " + mo13473f() + m13460s());
        }
    }

    /* renamed from: j */
    public void mo13469j() throws IOException {
        int i = this.f23608a;
        if (i == 0) {
            i = m13461r();
        }
        if (i == 7) {
            this.f23608a = 0;
            int[] iArr = this.f23607Q;
            int i2 = this.f23605O - 1;
            iArr[i2] = iArr[i2] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + mo13473f() + m13460s());
    }

    /* renamed from: k */
    public double mo13468k() throws IOException {
        int i = this.f23608a;
        if (i == 0) {
            i = m13461r();
        }
        if (i == 15) {
            this.f23608a = 0;
            int[] iArr = this.f23607Q;
            int i2 = this.f23605O - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.f23601K;
        }
        if (i == 16) {
            this.f23603M = new String(this.f23596F, this.f23597G, this.f23602L);
            this.f23597G += this.f23602L;
        } else if (i == 8 || i == 9) {
            this.f23603M = m13481b(i == 8 ? '\'' : Typography.quote);
        } else if (i == 10) {
            this.f23603M = m13458u();
        } else if (i != 11) {
            throw new IllegalStateException("Expected a double but was " + mo13473f() + m13460s());
        }
        this.f23608a = 11;
        double parseDouble = Double.parseDouble(this.f23603M);
        if (this.f23595E || (!Double.isNaN(parseDouble) && !Double.isInfinite(parseDouble))) {
            this.f23603M = null;
            this.f23608a = 0;
            int[] iArr2 = this.f23607Q;
            int i3 = this.f23605O - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return parseDouble;
        }
        throw new MalformedJsonException("JSON forbids NaN and infinities: " + parseDouble + m13460s());
    }

    /* renamed from: l */
    public long mo13467l() throws IOException {
        int i = this.f23608a;
        if (i == 0) {
            i = m13461r();
        }
        if (i == 15) {
            this.f23608a = 0;
            int[] iArr = this.f23607Q;
            int i2 = this.f23605O - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.f23601K;
        }
        if (i == 16) {
            this.f23603M = new String(this.f23596F, this.f23597G, this.f23602L);
            this.f23597G += this.f23602L;
        } else if (i == 8 || i == 9 || i == 10) {
            if (i == 10) {
                this.f23603M = m13458u();
            } else {
                this.f23603M = m13481b(i == 8 ? '\'' : Typography.quote);
            }
            try {
                long parseLong = Long.parseLong(this.f23603M);
                this.f23608a = 0;
                int[] iArr2 = this.f23607Q;
                int i3 = this.f23605O - 1;
                iArr2[i3] = iArr2[i3] + 1;
                return parseLong;
            } catch (NumberFormatException unused) {
            }
        } else {
            throw new IllegalStateException("Expected a long but was " + mo13473f() + m13460s());
        }
        this.f23608a = 11;
        double parseDouble = Double.parseDouble(this.f23603M);
        long j = (long) parseDouble;
        if (j == parseDouble) {
            this.f23603M = null;
            this.f23608a = 0;
            int[] iArr3 = this.f23607Q;
            int i4 = this.f23605O - 1;
            iArr3[i4] = iArr3[i4] + 1;
            return j;
        }
        throw new NumberFormatException("Expected a long but was " + this.f23603M + m13460s());
    }

    /* renamed from: b */
    private String m13481b(char c) throws IOException {
        char[] cArr = this.f23596F;
        StringBuilder sb = null;
        do {
            int i = this.f23597G;
            int i2 = this.f23598H;
            int i3 = i;
            while (i < i2) {
                int i4 = i + 1;
                char c2 = cArr[i];
                if (c2 == c) {
                    this.f23597G = i4;
                    int i5 = (i4 - i3) - 1;
                    if (sb == null) {
                        return new String(cArr, i3, i5);
                    }
                    sb.append(cArr, i3, i5);
                    return sb.toString();
                } else if (c2 == '\\') {
                    this.f23597G = i4;
                    int i6 = (i4 - i3) - 1;
                    if (sb == null) {
                        sb = new StringBuilder(Math.max((i6 + 1) * 2, 16));
                    }
                    sb.append(cArr, i3, i6);
                    sb.append(m13454y());
                    i = this.f23597G;
                    i2 = this.f23598H;
                    i3 = i;
                } else {
                    if (c2 == '\n') {
                        this.f23599I++;
                        this.f23600J = i4;
                    }
                    i = i4;
                }
            }
            if (sb == null) {
                sb = new StringBuilder(Math.max((i - i3) * 2, 16));
            }
            sb.append(cArr, i3, i - i3);
            this.f23597G = i;
        } while (m13480b(1));
        throw m13479b("Unterminated string");
    }

    /* renamed from: u */
    private String m13458u() throws IOException {
        String str;
        int i = 0;
        StringBuilder sb = null;
        int i2 = 0;
        while (true) {
            int i3 = this.f23597G;
            if (i3 + i2 < this.f23598H) {
                switch (this.f23596F[i3 + i2]) {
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
                        m13456w();
                        break;
                    default:
                        i2++;
                }
            } else if (i2 >= this.f23596F.length) {
                if (sb == null) {
                    sb = new StringBuilder(Math.max(i2, 16));
                }
                sb.append(this.f23596F, this.f23597G, i2);
                this.f23597G += i2;
                if (m13480b(1)) {
                    i2 = 0;
                }
            } else if (m13480b(i2 + 1)) {
            }
        }
        i = i2;
        if (sb == null) {
            str = new String(this.f23596F, this.f23597G, i);
        } else {
            sb.append(this.f23596F, this.f23597G, i);
            str = sb.toString();
        }
        this.f23597G += i;
        return str;
    }

    /* renamed from: c */
    private void m13476c(char c) throws IOException {
        char[] cArr = this.f23596F;
        do {
            int i = this.f23597G;
            int i2 = this.f23598H;
            while (i < i2) {
                int i3 = i + 1;
                char c2 = cArr[i];
                if (c2 == c) {
                    this.f23597G = i3;
                    return;
                } else if (c2 == '\\') {
                    this.f23597G = i3;
                    m13454y();
                    i = this.f23597G;
                    i2 = this.f23598H;
                } else {
                    if (c2 == '\n') {
                        this.f23599I++;
                        this.f23600J = i3;
                    }
                    i = i3;
                }
            }
            this.f23597G = i;
        } while (m13480b(1));
        throw m13479b("Unterminated string");
    }

    /* renamed from: v */
    private void m13457v() throws IOException {
        do {
            int i = 0;
            while (true) {
                int i2 = this.f23597G;
                if (i2 + i < this.f23598H) {
                    switch (this.f23596F[i2 + i]) {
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
                            m13456w();
                            break;
                        default:
                            i++;
                    }
                } else {
                    this.f23597G = i2 + i;
                }
            }
            this.f23597G += i;
            return;
        } while (m13480b(1));
    }

    /* renamed from: m */
    public int mo13466m() throws IOException {
        int i = this.f23608a;
        if (i == 0) {
            i = m13461r();
        }
        if (i == 15) {
            long j = this.f23601K;
            int i2 = (int) j;
            if (j == i2) {
                this.f23608a = 0;
                int[] iArr = this.f23607Q;
                int i3 = this.f23605O - 1;
                iArr[i3] = iArr[i3] + 1;
                return i2;
            }
            throw new NumberFormatException("Expected an int but was " + this.f23601K + m13460s());
        }
        if (i == 16) {
            this.f23603M = new String(this.f23596F, this.f23597G, this.f23602L);
            this.f23597G += this.f23602L;
        } else if (i == 8 || i == 9 || i == 10) {
            if (i == 10) {
                this.f23603M = m13458u();
            } else {
                this.f23603M = m13481b(i == 8 ? '\'' : Typography.quote);
            }
            try {
                int parseInt = Integer.parseInt(this.f23603M);
                this.f23608a = 0;
                int[] iArr2 = this.f23607Q;
                int i4 = this.f23605O - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        } else {
            throw new IllegalStateException("Expected an int but was " + mo13473f() + m13460s());
        }
        this.f23608a = 11;
        double parseDouble = Double.parseDouble(this.f23603M);
        int i5 = (int) parseDouble;
        if (i5 == parseDouble) {
            this.f23603M = null;
            this.f23608a = 0;
            int[] iArr3 = this.f23607Q;
            int i6 = this.f23605O - 1;
            iArr3[i6] = iArr3[i6] + 1;
            return i5;
        }
        throw new NumberFormatException("Expected an int but was " + this.f23603M + m13460s());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f23608a = 0;
        this.f23604N[0] = 8;
        this.f23605O = 1;
        this.f23594D.close();
    }

    /* renamed from: n */
    public void mo13465n() throws IOException {
        int i = 0;
        do {
            int i2 = this.f23608a;
            if (i2 == 0) {
                i2 = m13461r();
            }
            if (i2 == 3) {
                m13485a(1);
                i++;
            } else if (i2 == 1) {
                m13485a(3);
                i++;
            } else if (i2 == 4) {
                this.f23605O--;
                i--;
            } else if (i2 == 2) {
                this.f23605O--;
                i--;
            } else if (i2 == 14 || i2 == 10) {
                m13457v();
            } else if (i2 == 8 || i2 == 12) {
                m13476c('\'');
            } else if (i2 == 9 || i2 == 13) {
                m13476c(Typography.quote);
            } else if (i2 == 16) {
                this.f23597G += this.f23602L;
            }
            this.f23608a = 0;
        } while (i != 0);
        int[] iArr = this.f23607Q;
        int i3 = this.f23605O;
        int i4 = i3 - 1;
        iArr[i4] = iArr[i4] + 1;
        this.f23606P[i3 - 1] = "null";
    }

    /* renamed from: a */
    private void m13485a(int i) {
        int i2 = this.f23605O;
        int[] iArr = this.f23604N;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[i2 * 2];
            int[] iArr3 = new int[i2 * 2];
            String[] strArr = new String[i2 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            System.arraycopy(this.f23607Q, 0, iArr3, 0, this.f23605O);
            System.arraycopy(this.f23606P, 0, strArr, 0, this.f23605O);
            this.f23604N = iArr2;
            this.f23607Q = iArr3;
            this.f23606P = strArr;
        }
        int[] iArr4 = this.f23604N;
        int i3 = this.f23605O;
        this.f23605O = i3 + 1;
        iArr4[i3] = i;
    }

    /* renamed from: b */
    private boolean m13480b(int i) throws IOException {
        int i2;
        char[] cArr = this.f23596F;
        int i3 = this.f23600J;
        int i4 = this.f23597G;
        this.f23600J = i3 - i4;
        int i5 = this.f23598H;
        if (i5 != i4) {
            this.f23598H = i5 - i4;
            System.arraycopy(cArr, i4, cArr, 0, this.f23598H);
        } else {
            this.f23598H = 0;
        }
        this.f23597G = 0;
        do {
            Reader reader = this.f23594D;
            int i6 = this.f23598H;
            int read = reader.read(cArr, i6, cArr.length - i6);
            if (read == -1) {
                return false;
            }
            this.f23598H += read;
            if (this.f23599I == 0 && (i2 = this.f23600J) == 0 && this.f23598H > 0 && cArr[0] == 65279) {
                this.f23597G++;
                this.f23600J = i2 + 1;
                i++;
            }
        } while (this.f23598H < i);
        return true;
    }

    /* renamed from: b */
    private int m13478b(boolean z) throws IOException {
        char[] cArr = this.f23596F;
        int i = this.f23597G;
        int i2 = this.f23598H;
        while (true) {
            if (i == i2) {
                this.f23597G = i;
                if (m13480b(1)) {
                    i = this.f23597G;
                    i2 = this.f23598H;
                } else if (!z) {
                    return -1;
                } else {
                    throw new EOFException("End of input" + m13460s());
                }
            }
            int i3 = i + 1;
            char c = cArr[i];
            if (c == '\n') {
                this.f23599I++;
                this.f23600J = i3;
            } else if (!(c == ' ' || c == '\r' || c == '\t')) {
                if (c == '/') {
                    this.f23597G = i3;
                    if (i3 == i2) {
                        this.f23597G--;
                        boolean b = m13480b(2);
                        this.f23597G++;
                        if (!b) {
                            return c;
                        }
                    }
                    m13456w();
                    int i4 = this.f23597G;
                    char c2 = cArr[i4];
                    if (c2 == '*') {
                        this.f23597G = i4 + 1;
                        if (m13484a("*/")) {
                            i = this.f23597G + 2;
                            i2 = this.f23598H;
                        } else {
                            throw m13479b("Unterminated comment");
                        }
                    } else if (c2 != '/') {
                        return c;
                    } else {
                        this.f23597G = i4 + 1;
                        m13455x();
                        i = this.f23597G;
                        i2 = this.f23598H;
                    }
                } else if (c == '#') {
                    this.f23597G = i3;
                    m13456w();
                    m13455x();
                    i = this.f23597G;
                    i2 = this.f23598H;
                } else {
                    this.f23597G = i3;
                    return c;
                }
            }
            i = i3;
        }
    }

    /* renamed from: w */
    private void m13456w() throws IOException {
        if (!this.f23595E) {
            throw m13479b("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    /* renamed from: x */
    private void m13455x() throws IOException {
        char c;
        do {
            if (this.f23597G < this.f23598H || m13480b(1)) {
                char[] cArr = this.f23596F;
                int i = this.f23597G;
                this.f23597G = i + 1;
                c = cArr[i];
                if (c == '\n') {
                    this.f23599I++;
                    this.f23600J = this.f23597G;
                    return;
                }
            } else {
                return;
            }
        } while (c != '\r');
    }

    /* renamed from: a */
    private boolean m13484a(String str) throws IOException {
        int length = str.length();
        while (true) {
            if (this.f23597G + length > this.f23598H && !m13480b(length)) {
                return false;
            }
            char[] cArr = this.f23596F;
            int i = this.f23597G;
            if (cArr[i] == '\n') {
                this.f23599I++;
                this.f23600J = i + 1;
            } else {
                for (int i2 = 0; i2 < length; i2++) {
                    if (this.f23596F[this.f23597G + i2] != str.charAt(i2)) {
                        break;
                    }
                }
                return true;
            }
            this.f23597G++;
        }
    }

    public String toString() {
        return getClass().getSimpleName() + m13460s();
    }

    /* renamed from: s */
    String m13460s() {
        return " at line " + (this.f23599I + 1) + " column " + ((this.f23597G - this.f23600J) + 1) + " path " + mo13463p();
    }

    /* renamed from: p */
    public String mo13463p() {
        StringBuilder sb = new StringBuilder();
        sb.append(Typography.dollar);
        int i = this.f23605O;
        for (int i2 = 0; i2 < i; i2++) {
            switch (this.f23604N[i2]) {
                case 1:
                case 2:
                    sb.append('[');
                    sb.append(this.f23607Q[i2]);
                    sb.append(']');
                    break;
                case 3:
                case 4:
                case 5:
                    sb.append('.');
                    String[] strArr = this.f23606P;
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
    private char m13454y() throws IOException {
        int i;
        if (this.f23597G != this.f23598H || m13480b(1)) {
            char[] cArr = this.f23596F;
            int i2 = this.f23597G;
            this.f23597G = i2 + 1;
            char c = cArr[i2];
            if (c == '\n') {
                this.f23599I++;
                this.f23600J = this.f23597G;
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
                        if (this.f23597G + 4 <= this.f23598H || m13480b(4)) {
                            char c2 = 0;
                            int i3 = this.f23597G;
                            int i4 = i3 + 4;
                            while (i3 < i4) {
                                char c3 = this.f23596F[i3];
                                char c4 = (char) (c2 << 4);
                                if (c3 >= '0' && c3 <= '9') {
                                    i = c3 - '0';
                                } else if (c3 >= 'a' && c3 <= 'f') {
                                    i = (c3 - 'a') + 10;
                                } else if (c3 < 'A' || c3 > 'F') {
                                    throw new NumberFormatException("\\u" + new String(this.f23596F, this.f23597G, 4));
                                } else {
                                    i = (c3 - 'A') + 10;
                                }
                                c2 = (char) (c4 + i);
                                i3++;
                            }
                            this.f23597G += 4;
                            return c2;
                        }
                        throw m13479b("Unterminated escape sequence");
                    default:
                        throw m13479b("Invalid escape sequence");
                }
            }
            return c;
        }
        throw m13479b("Unterminated escape sequence");
    }

    /* renamed from: b */
    private IOException m13479b(String str) throws IOException {
        throw new MalformedJsonException(str + m13460s());
    }

    /* renamed from: z */
    private void m13453z() throws IOException {
        m13478b(true);
        this.f23597G--;
        int i = this.f23597G;
        char[] cArr = f23569b;
        if (i + cArr.length <= this.f23598H || m13480b(cArr.length)) {
            int i2 = 0;
            while (true) {
                char[] cArr2 = f23569b;
                if (i2 >= cArr2.length) {
                    this.f23597G += cArr2.length;
                    return;
                } else if (this.f23596F[this.f23597G + i2] == cArr2[i2]) {
                    i2++;
                } else {
                    return;
                }
            }
        }
    }
}
