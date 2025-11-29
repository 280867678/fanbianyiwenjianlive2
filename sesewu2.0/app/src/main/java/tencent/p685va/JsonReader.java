package tencent.p685va;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;
import tencent.p530qa.JsonReaderInternalAccess;
import tencent.p583s1.outline;

/* renamed from: tencent.va.a */
/* loaded from: classes.dex */
public class JsonReader implements Closeable {

    /* renamed from: p */
    public static final char[] f22516p = ")]}'\n".toCharArray();

    /* renamed from: a */
    public final Reader f22517a;

    /* renamed from: i */
    public long f22525i;

    /* renamed from: j */
    public int f22526j;

    /* renamed from: k */
    public String f22527k;

    /* renamed from: l */
    public int[] f22528l;

    /* renamed from: m */
    public int f22529m;

    /* renamed from: b */
    public boolean f22518b = false;

    /* renamed from: c */
    public final char[] f22519c = new char[1024];

    /* renamed from: d */
    public int f22520d = 0;

    /* renamed from: e */
    public int f22521e = 0;

    /* renamed from: f */
    public int f22522f = 0;

    /* renamed from: g */
    public int f22523g = 0;

    /* renamed from: h */
    public int f22524h = 0;

    /* renamed from: n */
    public String[] f22530n = new String[32];

    /* renamed from: o */
    public int[] f22531o = new int[32];

    /* compiled from: JsonReader.java */
    /* renamed from: tencent.va.a$a */
    /* loaded from: classes.dex */
    public class C5854a extends JsonReaderInternalAccess {
    }

    static {
        JsonReaderInternalAccess.f18082a = new C5854a();
    }

    public JsonReader(Reader reader) {
        int[] iArr = new int[32];
        this.f22528l = iArr;
        this.f22529m = 0;
        this.f22529m = 0 + 1;
        iArr[0] = 6;
        Objects.requireNonNull(reader, "in == null");
        this.f22517a = reader;
    }

    /* renamed from: A0 */
    public final void m2281A0() {
        char c;
        do {
            if (this.f22520d < this.f22521e || m2275W(1)) {
                char[] cArr = this.f22519c;
                int i = this.f22520d;
                int i2 = i + 1;
                this.f22520d = i2;
                c = cArr[i];
                if (c == '\n') {
                    this.f22522f++;
                    this.f22523g = i2;
                    return;
                }
            } else {
                return;
            }
        } while (c != '\r');
    }

    /* renamed from: B0 */
    public void mo2280B0() {
        int i = 0;
        do {
            int i2 = this.f22524h;
            if (i2 == 0) {
                i2 = m2278Q();
            }
            if (i2 == 3) {
                m2256x0(1);
            } else if (i2 == 1) {
                m2256x0(3);
            } else {
                if (i2 == 4) {
                    this.f22529m--;
                } else if (i2 == 2) {
                    this.f22529m--;
                } else {
                    if (i2 == 14 || i2 == 10) {
                        do {
                            int i3 = 0;
                            while (true) {
                                int i4 = this.f22520d + i3;
                                if (i4 < this.f22521e) {
                                    char c = this.f22519c[i4];
                                    if (!(c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ')) {
                                        if (c != '#') {
                                            if (c != ',') {
                                                if (!(c == '/' || c == '=')) {
                                                    if (!(c == '{' || c == '}' || c == ':')) {
                                                        if (c != ';') {
                                                            switch (c) {
                                                                case '[':
                                                                case ']':
                                                                    break;
                                                                case '\\':
                                                                    break;
                                                                default:
                                                                    i3++;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    this.f22520d = i4;
                                }
                            }
                            m2262s();
                            this.f22520d += i3;
                        } while (m2275W(1));
                    } else if (i2 == 8 || i2 == 12) {
                        m2254z0('\'');
                    } else if (i2 == 9 || i2 == 13) {
                        m2254z0('\"');
                    } else if (i2 == 16) {
                        this.f22520d += this.f22526j;
                    }
                    this.f22524h = 0;
                }
                i--;
                this.f22524h = 0;
            }
            i++;
            this.f22524h = 0;
        } while (i != 0);
        int[] iArr = this.f22531o;
        int i5 = this.f22529m;
        int i6 = i5 - 1;
        iArr[i6] = iArr[i6] + 1;
        this.f22530n[i5 - 1] = "null";
    }

    /* renamed from: C0 */
    public final IOException m2279C0(String str) {
        StringBuilder T = outline.m3646T(str);
        T.append(m2270l0());
        throw new MalformedJsonException(T.toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:144:0x01f8, code lost:
        if (r9 != 6) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x020a, code lost:
        r19 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0210, code lost:
        if (m2271k0(r6) != false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0212, code lost:
        if (r9 != 2) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0214, code lost:
        if (r15 == false) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x021a, code lost:
        if (r11 != Long.MIN_VALUE) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x021c, code lost:
        if (r16 == false) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0220, code lost:
        if (r11 != 0) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0222, code lost:
        if (r16 != false) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0224, code lost:
        if (r16 == false) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0227, code lost:
        r11 = -r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0228, code lost:
        r20.f22525i = r11;
        r20.f22520d += r19;
        r6 = 15;
        r20.f22524h = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0235, code lost:
        if (r9 == 2) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0238, code lost:
        if (r9 == 4) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x023b, code lost:
        if (r9 != 7) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x023d, code lost:
        r20.f22526j = r19;
        r6 = 16;
        r20.f22524h = 16;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0174 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0270 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0271  */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m2278Q() {
        /*
            Method dump skipped, instructions count: 812
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p685va.JsonReader.m2278Q():int");
    }

    /* renamed from: S */
    public void mo2277S() {
        int i = this.f22524h;
        if (i == 0) {
            i = m2278Q();
        }
        if (i == 4) {
            int i2 = this.f22529m - 1;
            this.f22529m = i2;
            int[] iArr = this.f22531o;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
            this.f22524h = 0;
            return;
        }
        StringBuilder T = outline.m3646T("Expected END_ARRAY but was ");
        T.append(mo2257w0());
        T.append(m2270l0());
        throw new IllegalStateException(T.toString());
    }

    /* renamed from: T */
    public void mo2276T() {
        int i = this.f22524h;
        if (i == 0) {
            i = m2278Q();
        }
        if (i == 2) {
            int i2 = this.f22529m - 1;
            this.f22529m = i2;
            this.f22530n[i2] = null;
            int[] iArr = this.f22531o;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
            this.f22524h = 0;
            return;
        }
        StringBuilder T = outline.m3646T("Expected END_OBJECT but was ");
        T.append(mo2257w0());
        T.append(m2270l0());
        throw new IllegalStateException(T.toString());
    }

    /* renamed from: W */
    public final boolean m2275W(int i) {
        int i2;
        int i3;
        char[] cArr = this.f22519c;
        int i4 = this.f22523g;
        int i5 = this.f22520d;
        this.f22523g = i4 - i5;
        int i6 = this.f22521e;
        if (i6 != i5) {
            int i7 = i6 - i5;
            this.f22521e = i7;
            System.arraycopy(cArr, i5, cArr, 0, i7);
        } else {
            this.f22521e = 0;
        }
        this.f22520d = 0;
        do {
            Reader reader = this.f22517a;
            int i8 = this.f22521e;
            int read = reader.read(cArr, i8, cArr.length - i8);
            if (read == -1) {
                return false;
            }
            i2 = this.f22521e + read;
            this.f22521e = i2;
            if (this.f22522f == 0 && (i3 = this.f22523g) == 0 && i2 > 0 && cArr[0] == 65279) {
                this.f22520d++;
                this.f22523g = i3 + 1;
                i++;
                continue;
            }
        } while (i2 < i);
        return true;
    }

    /* renamed from: a0 */
    public String mo2274a0() {
        StringBuilder P = outline.m3650P('$');
        int i = this.f22529m;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.f22528l[i2];
            if (i3 == 1 || i3 == 2) {
                P.append('[');
                P.append(this.f22531o[i2]);
                P.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                P.append('.');
                String[] strArr = this.f22530n;
                if (strArr[i2] != null) {
                    P.append(strArr[i2]);
                }
            }
        }
        return P.toString();
    }

    /* renamed from: b */
    public void mo2273b() {
        int i = this.f22524h;
        if (i == 0) {
            i = m2278Q();
        }
        if (i == 3) {
            m2256x0(1);
            this.f22531o[this.f22529m - 1] = 0;
            this.f22524h = 0;
            return;
        }
        StringBuilder T = outline.m3646T("Expected BEGIN_ARRAY but was ");
        T.append(mo2257w0());
        T.append(m2270l0());
        throw new IllegalStateException(T.toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f22524h = 0;
        this.f22528l[0] = 8;
        this.f22529m = 1;
        this.f22517a.close();
    }

    /* renamed from: d0 */
    public boolean mo2272d0() {
        int i = this.f22524h;
        if (i == 0) {
            i = m2278Q();
        }
        return (i == 2 || i == 4) ? false : true;
    }

    /* renamed from: k0 */
    public final boolean m2271k0(char c) {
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
        m2262s();
        return false;
    }

    /* renamed from: l0 */
    public String m2270l0() {
        return " at line " + (this.f22522f + 1) + " column " + ((this.f22520d - this.f22523g) + 1) + " path " + mo2274a0();
    }

    /* renamed from: m0 */
    public boolean mo2269m0() {
        int i = this.f22524h;
        if (i == 0) {
            i = m2278Q();
        }
        if (i == 5) {
            this.f22524h = 0;
            int[] iArr = this.f22531o;
            int i2 = this.f22529m - 1;
            iArr[i2] = iArr[i2] + 1;
            return true;
        } else if (i == 6) {
            this.f22524h = 0;
            int[] iArr2 = this.f22531o;
            int i3 = this.f22529m - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return false;
        } else {
            StringBuilder T = outline.m3646T("Expected a boolean but was ");
            T.append(mo2257w0());
            T.append(m2270l0());
            throw new IllegalStateException(T.toString());
        }
    }

    /* renamed from: n0 */
    public double mo2268n0() {
        int i = this.f22524h;
        if (i == 0) {
            i = m2278Q();
        }
        if (i == 15) {
            this.f22524h = 0;
            int[] iArr = this.f22531o;
            int i2 = this.f22529m - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.f22525i;
        }
        if (i == 16) {
            this.f22527k = new String(this.f22519c, this.f22520d, this.f22526j);
            this.f22520d += this.f22526j;
        } else if (i == 8 || i == 9) {
            this.f22527k = m2260t0(i == 8 ? '\'' : '\"');
        } else if (i == 10) {
            this.f22527k = m2258v0();
        } else if (i != 11) {
            StringBuilder T = outline.m3646T("Expected a double but was ");
            T.append(mo2257w0());
            T.append(m2270l0());
            throw new IllegalStateException(T.toString());
        }
        this.f22524h = 11;
        double parseDouble = Double.parseDouble(this.f22527k);
        if (this.f22518b || (!Double.isNaN(parseDouble) && !Double.isInfinite(parseDouble))) {
            this.f22527k = null;
            this.f22524h = 0;
            int[] iArr2 = this.f22531o;
            int i3 = this.f22529m - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return parseDouble;
        }
        throw new MalformedJsonException("JSON forbids NaN and infinities: " + parseDouble + m2270l0());
    }

    /* renamed from: o0 */
    public int mo2267o0() {
        int i = this.f22524h;
        if (i == 0) {
            i = m2278Q();
        }
        if (i == 15) {
            long j = this.f22525i;
            int i2 = (int) j;
            if (j == i2) {
                this.f22524h = 0;
                int[] iArr = this.f22531o;
                int i3 = this.f22529m - 1;
                iArr[i3] = iArr[i3] + 1;
                return i2;
            }
            StringBuilder T = outline.m3646T("Expected an int but was ");
            T.append(this.f22525i);
            T.append(m2270l0());
            throw new NumberFormatException(T.toString());
        }
        if (i == 16) {
            this.f22527k = new String(this.f22519c, this.f22520d, this.f22526j);
            this.f22520d += this.f22526j;
        } else if (i == 8 || i == 9 || i == 10) {
            if (i == 10) {
                this.f22527k = m2258v0();
            } else {
                this.f22527k = m2260t0(i == 8 ? '\'' : '\"');
            }
            try {
                int parseInt = Integer.parseInt(this.f22527k);
                this.f22524h = 0;
                int[] iArr2 = this.f22531o;
                int i4 = this.f22529m - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        } else {
            StringBuilder T2 = outline.m3646T("Expected an int but was ");
            T2.append(mo2257w0());
            T2.append(m2270l0());
            throw new IllegalStateException(T2.toString());
        }
        this.f22524h = 11;
        double parseDouble = Double.parseDouble(this.f22527k);
        int i5 = (int) parseDouble;
        if (i5 == parseDouble) {
            this.f22527k = null;
            this.f22524h = 0;
            int[] iArr3 = this.f22531o;
            int i6 = this.f22529m - 1;
            iArr3[i6] = iArr3[i6] + 1;
            return i5;
        }
        StringBuilder T3 = outline.m3646T("Expected an int but was ");
        T3.append(this.f22527k);
        T3.append(m2270l0());
        throw new NumberFormatException(T3.toString());
    }

    /* renamed from: p0 */
    public long mo2266p0() {
        int i = this.f22524h;
        if (i == 0) {
            i = m2278Q();
        }
        if (i == 15) {
            this.f22524h = 0;
            int[] iArr = this.f22531o;
            int i2 = this.f22529m - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.f22525i;
        }
        if (i == 16) {
            this.f22527k = new String(this.f22519c, this.f22520d, this.f22526j);
            this.f22520d += this.f22526j;
        } else if (i == 8 || i == 9 || i == 10) {
            if (i == 10) {
                this.f22527k = m2258v0();
            } else {
                this.f22527k = m2260t0(i == 8 ? '\'' : '\"');
            }
            try {
                long parseLong = Long.parseLong(this.f22527k);
                this.f22524h = 0;
                int[] iArr2 = this.f22531o;
                int i3 = this.f22529m - 1;
                iArr2[i3] = iArr2[i3] + 1;
                return parseLong;
            } catch (NumberFormatException unused) {
            }
        } else {
            StringBuilder T = outline.m3646T("Expected a long but was ");
            T.append(mo2257w0());
            T.append(m2270l0());
            throw new IllegalStateException(T.toString());
        }
        this.f22524h = 11;
        double parseDouble = Double.parseDouble(this.f22527k);
        long j = (long) parseDouble;
        if (j == parseDouble) {
            this.f22527k = null;
            this.f22524h = 0;
            int[] iArr3 = this.f22531o;
            int i4 = this.f22529m - 1;
            iArr3[i4] = iArr3[i4] + 1;
            return j;
        }
        StringBuilder T2 = outline.m3646T("Expected a long but was ");
        T2.append(this.f22527k);
        T2.append(m2270l0());
        throw new NumberFormatException(T2.toString());
    }

    /* renamed from: q */
    public void mo2265q() {
        int i = this.f22524h;
        if (i == 0) {
            i = m2278Q();
        }
        if (i == 1) {
            m2256x0(3);
            this.f22524h = 0;
            return;
        }
        StringBuilder T = outline.m3646T("Expected BEGIN_OBJECT but was ");
        T.append(mo2257w0());
        T.append(m2270l0());
        throw new IllegalStateException(T.toString());
    }

    /* renamed from: q0 */
    public String mo2264q0() {
        String str;
        int i = this.f22524h;
        if (i == 0) {
            i = m2278Q();
        }
        if (i == 14) {
            str = m2258v0();
        } else if (i == 12) {
            str = m2260t0('\'');
        } else if (i == 13) {
            str = m2260t0('\"');
        } else {
            StringBuilder T = outline.m3646T("Expected a name but was ");
            T.append(mo2257w0());
            T.append(m2270l0());
            throw new IllegalStateException(T.toString());
        }
        this.f22524h = 0;
        this.f22530n[this.f22529m - 1] = str;
        return str;
    }

    /* renamed from: r0 */
    public final int m2263r0(boolean z) {
        char[] cArr = this.f22519c;
        int i = this.f22520d;
        int i2 = this.f22521e;
        while (true) {
            boolean z2 = true;
            if (i == i2) {
                this.f22520d = i;
                if (m2275W(1)) {
                    i = this.f22520d;
                    i2 = this.f22521e;
                } else if (!z) {
                    return -1;
                } else {
                    StringBuilder T = outline.m3646T("End of input");
                    T.append(m2270l0());
                    throw new EOFException(T.toString());
                }
            }
            int i3 = i + 1;
            char c = cArr[i];
            if (c == '\n') {
                this.f22522f++;
                this.f22523g = i3;
            } else if (!(c == ' ' || c == '\r' || c == '\t')) {
                if (c == '/') {
                    this.f22520d = i3;
                    if (i3 == i2) {
                        this.f22520d = i3 - 1;
                        boolean W = m2275W(2);
                        this.f22520d++;
                        if (!W) {
                            return c;
                        }
                    }
                    m2262s();
                    int i4 = this.f22520d;
                    char c2 = cArr[i4];
                    if (c2 == '*') {
                        this.f22520d = i4 + 1;
                        while (true) {
                            if (this.f22520d + 2 > this.f22521e && !m2275W(2)) {
                                z2 = false;
                                break;
                            }
                            char[] cArr2 = this.f22519c;
                            int i5 = this.f22520d;
                            if (cArr2[i5] != '\n') {
                                for (int i6 = 0; i6 < 2; i6++) {
                                    if (this.f22519c[this.f22520d + i6] != "*/".charAt(i6)) {
                                        break;
                                    }
                                }
                                break;
                            }
                            this.f22522f++;
                            this.f22523g = i5 + 1;
                            this.f22520d++;
                        }
                        if (z2) {
                            i = this.f22520d + 2;
                            i2 = this.f22521e;
                        } else {
                            m2279C0("Unterminated comment");
                            throw null;
                        }
                    } else if (c2 != '/') {
                        return c;
                    } else {
                        this.f22520d = i4 + 1;
                        m2281A0();
                        i = this.f22520d;
                        i2 = this.f22521e;
                    }
                } else if (c == '#') {
                    this.f22520d = i3;
                    m2262s();
                    m2281A0();
                    i = this.f22520d;
                    i2 = this.f22521e;
                } else {
                    this.f22520d = i3;
                    return c;
                }
            }
            i = i3;
        }
    }

    /* renamed from: s */
    public final void m2262s() {
        if (!this.f22518b) {
            m2279C0("Use JsonReader.setLenient(true) to accept malformed JSON");
            throw null;
        }
    }

    /* renamed from: s0 */
    public void mo2261s0() {
        int i = this.f22524h;
        if (i == 0) {
            i = m2278Q();
        }
        if (i == 7) {
            this.f22524h = 0;
            int[] iArr = this.f22531o;
            int i2 = this.f22529m - 1;
            iArr[i2] = iArr[i2] + 1;
            return;
        }
        StringBuilder T = outline.m3646T("Expected null but was ");
        T.append(mo2257w0());
        T.append(m2270l0());
        throw new IllegalStateException(T.toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
        if (r2 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005f, code lost:
        r2 = new java.lang.StringBuilder(java.lang.Math.max((r3 - r4) * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006d, code lost:
        r2.append(r0, r4, r3 - r4);
        r10.f22520d = r3;
     */
    /* renamed from: t0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m2260t0(char r11) {
        /*
            r10 = this;
            char[] r0 = r10.f22519c
            r1 = 0
            r2 = r1
        L4:
            int r3 = r10.f22520d
            int r4 = r10.f22521e
        L8:
            r5 = r4
            r4 = r3
        La:
            r6 = 16
            r7 = 1
            if (r3 >= r5) goto L5d
            int r8 = r3 + 1
            char r3 = r0[r3]
            if (r3 != r11) goto L29
            r10.f22520d = r8
            int r8 = r8 - r4
            int r8 = r8 - r7
            if (r2 != 0) goto L21
            java.lang.String r11 = new java.lang.String
            r11.<init>(r0, r4, r8)
            return r11
        L21:
            r2.append(r0, r4, r8)
            java.lang.String r11 = r2.toString()
            return r11
        L29:
            r9 = 92
            if (r3 != r9) goto L50
            r10.f22520d = r8
            int r8 = r8 - r4
            int r8 = r8 - r7
            if (r2 != 0) goto L41
            int r2 = r8 + 1
            int r2 = r2 * 2
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            int r2 = java.lang.Math.max(r2, r6)
            r3.<init>(r2)
            r2 = r3
        L41:
            r2.append(r0, r4, r8)
            char r3 = r10.m2255y0()
            r2.append(r3)
            int r3 = r10.f22520d
            int r4 = r10.f22521e
            goto L8
        L50:
            r6 = 10
            if (r3 != r6) goto L5b
            int r3 = r10.f22522f
            int r3 = r3 + r7
            r10.f22522f = r3
            r10.f22523g = r8
        L5b:
            r3 = r8
            goto La
        L5d:
            if (r2 != 0) goto L6d
            int r2 = r3 - r4
            int r2 = r2 * 2
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            int r2 = java.lang.Math.max(r2, r6)
            r5.<init>(r2)
            r2 = r5
        L6d:
            int r5 = r3 - r4
            r2.append(r0, r4, r5)
            r10.f22520d = r3
            boolean r3 = r10.m2275W(r7)
            if (r3 == 0) goto L7b
            goto L4
        L7b:
            java.lang.String r11 = "Unterminated string"
            r10.m2279C0(r11)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p685va.JsonReader.m2260t0(char):java.lang.String");
    }

    public String toString() {
        return getClass().getSimpleName() + m2270l0();
    }

    /* renamed from: u0 */
    public String mo2259u0() {
        String str;
        int i = this.f22524h;
        if (i == 0) {
            i = m2278Q();
        }
        if (i == 10) {
            str = m2258v0();
        } else if (i == 8) {
            str = m2260t0('\'');
        } else if (i == 9) {
            str = m2260t0('\"');
        } else if (i == 11) {
            str = this.f22527k;
            this.f22527k = null;
        } else if (i == 15) {
            str = Long.toString(this.f22525i);
        } else if (i == 16) {
            str = new String(this.f22519c, this.f22520d, this.f22526j);
            this.f22520d += this.f22526j;
        } else {
            StringBuilder T = outline.m3646T("Expected a string but was ");
            T.append(mo2257w0());
            T.append(m2270l0());
            throw new IllegalStateException(T.toString());
        }
        this.f22524h = 0;
        int[] iArr = this.f22531o;
        int i2 = this.f22529m - 1;
        iArr[i2] = iArr[i2] + 1;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x004a, code lost:
        m2262s();
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008a  */
    /* renamed from: v0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m2258v0() {
        /*
            r6 = this;
            r0 = 0
            r1 = 0
        L2:
            r2 = r0
        L3:
            int r3 = r6.f22520d
            int r4 = r3 + r2
            int r5 = r6.f22521e
            if (r4 >= r5) goto L4e
            char[] r4 = r6.f22519c
            int r3 = r3 + r2
            char r3 = r4[r3]
            r4 = 9
            if (r3 == r4) goto L5c
            r4 = 10
            if (r3 == r4) goto L5c
            r4 = 12
            if (r3 == r4) goto L5c
            r4 = 13
            if (r3 == r4) goto L5c
            r4 = 32
            if (r3 == r4) goto L5c
            r4 = 35
            if (r3 == r4) goto L4a
            r4 = 44
            if (r3 == r4) goto L5c
            r4 = 47
            if (r3 == r4) goto L4a
            r4 = 61
            if (r3 == r4) goto L4a
            r4 = 123(0x7b, float:1.72E-43)
            if (r3 == r4) goto L5c
            r4 = 125(0x7d, float:1.75E-43)
            if (r3 == r4) goto L5c
            r4 = 58
            if (r3 == r4) goto L5c
            r4 = 59
            if (r3 == r4) goto L4a
            switch(r3) {
                case 91: goto L5c;
                case 92: goto L4a;
                case 93: goto L5c;
                default: goto L47;
            }
        L47:
            int r2 = r2 + 1
            goto L3
        L4a:
            r6.m2262s()
            goto L5c
        L4e:
            char[] r3 = r6.f22519c
            int r3 = r3.length
            if (r2 >= r3) goto L5e
            int r3 = r2 + 1
            boolean r3 = r6.m2275W(r3)
            if (r3 == 0) goto L5c
            goto L3
        L5c:
            r0 = r2
            goto L7e
        L5e:
            if (r1 != 0) goto L6b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r3 = 16
            int r3 = java.lang.Math.max(r2, r3)
            r1.<init>(r3)
        L6b:
            char[] r3 = r6.f22519c
            int r4 = r6.f22520d
            r1.append(r3, r4, r2)
            int r3 = r6.f22520d
            int r3 = r3 + r2
            r6.f22520d = r3
            r2 = 1
            boolean r2 = r6.m2275W(r2)
            if (r2 != 0) goto L2
        L7e:
            if (r1 != 0) goto L8a
            java.lang.String r1 = new java.lang.String
            char[] r2 = r6.f22519c
            int r3 = r6.f22520d
            r1.<init>(r2, r3, r0)
            goto L95
        L8a:
            char[] r2 = r6.f22519c
            int r3 = r6.f22520d
            r1.append(r2, r3, r0)
            java.lang.String r1 = r1.toString()
        L95:
            int r2 = r6.f22520d
            int r2 = r2 + r0
            r6.f22520d = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p685va.JsonReader.m2258v0():java.lang.String");
    }

    /* renamed from: w0 */
    public JsonToken mo2257w0() {
        int i = this.f22524h;
        if (i == 0) {
            i = m2278Q();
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

    /* renamed from: x0 */
    public final void m2256x0(int i) {
        int i2 = this.f22529m;
        int[] iArr = this.f22528l;
        if (i2 == iArr.length) {
            int i3 = i2 * 2;
            this.f22528l = Arrays.copyOf(iArr, i3);
            this.f22531o = Arrays.copyOf(this.f22531o, i3);
            this.f22530n = (String[]) Arrays.copyOf(this.f22530n, i3);
        }
        int[] iArr2 = this.f22528l;
        int i4 = this.f22529m;
        this.f22529m = i4 + 1;
        iArr2[i4] = i;
    }

    /* renamed from: y0 */
    public final char m2255y0() {
        int i;
        int i2;
        if (this.f22520d != this.f22521e || m2275W(1)) {
            char[] cArr = this.f22519c;
            int i3 = this.f22520d;
            int i4 = i3 + 1;
            this.f22520d = i4;
            char c = cArr[i3];
            if (c == '\n') {
                this.f22522f++;
                this.f22523g = i4;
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
                    m2279C0("Invalid escape sequence");
                    throw null;
                } else if (i4 + 4 <= this.f22521e || m2275W(4)) {
                    char c2 = 0;
                    int i5 = this.f22520d;
                    int i6 = i5 + 4;
                    while (i5 < i6) {
                        char c3 = this.f22519c[i5];
                        char c4 = (char) (c2 << 4);
                        if (c3 < '0' || c3 > '9') {
                            if (c3 >= 'a' && c3 <= 'f') {
                                i2 = c3 - 'a';
                            } else if (c3 < 'A' || c3 > 'F') {
                                StringBuilder T = outline.m3646T("\\u");
                                T.append(new String(this.f22519c, this.f22520d, 4));
                                throw new NumberFormatException(T.toString());
                            } else {
                                i2 = c3 - 'A';
                            }
                            i = i2 + 10;
                        } else {
                            i = c3 - '0';
                        }
                        c2 = (char) (i + c4);
                        i5++;
                    }
                    this.f22520d += 4;
                    return c2;
                } else {
                    m2279C0("Unterminated escape sequence");
                    throw null;
                }
            }
            return c;
        }
        m2279C0("Unterminated escape sequence");
        throw null;
    }

    /* renamed from: z0 */
    public final void m2254z0(char c) {
        char[] cArr = this.f22519c;
        do {
            int i = this.f22520d;
            int i2 = this.f22521e;
            while (i < i2) {
                int i3 = i + 1;
                char c2 = cArr[i];
                if (c2 == c) {
                    this.f22520d = i3;
                    return;
                } else if (c2 == '\\') {
                    this.f22520d = i3;
                    m2255y0();
                    i = this.f22520d;
                    i2 = this.f22521e;
                } else {
                    if (c2 == '\n') {
                        this.f22522f++;
                        this.f22523g = i3;
                    }
                    i = i3;
                }
            }
            this.f22520d = i;
        } while (m2275W(1));
        m2279C0("Unterminated string");
        throw null;
    }
}
