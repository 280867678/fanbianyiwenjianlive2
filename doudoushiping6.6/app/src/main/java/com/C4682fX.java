package com;

import com.amazonaws.services.p092s3.internal.Constants;
import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import kotlin.text.C19749ac;

/* compiled from: ۢۢۢۢۖۢۢۖۖۖۖۢۢۢۢۢۖۢۖۖۢۖۖۖۢۢۖۢۖۖ */
/* renamed from: com.fX */
/* loaded from: classes6.dex */
public class C4682fX implements Closeable {

    /* renamed from: p */
    public static final char[] f13626p = ")]}'\n".toCharArray();

    /* renamed from: a */
    public final Reader f13627a;

    /* renamed from: i */
    public long f13635i;

    /* renamed from: j */
    public int f13636j;

    /* renamed from: k */
    public String f13637k;

    /* renamed from: l */
    public int[] f13638l;

    /* renamed from: m */
    public int f13639m;

    /* renamed from: b */
    public boolean f13628b = false;

    /* renamed from: c */
    public final char[] f13629c = new char[1024];

    /* renamed from: d */
    public int f13630d = 0;

    /* renamed from: e */
    public int f13631e = 0;

    /* renamed from: f */
    public int f13632f = 0;

    /* renamed from: g */
    public int f13633g = 0;

    /* renamed from: h */
    public int f13634h = 0;

    /* renamed from: n */
    public String[] f13640n = new String[32];

    /* renamed from: o */
    public int[] f13641o = new int[32];

    static {
        AbstractC2408ab.f4533a = new C4681fW();
    }

    public C4682fX(Reader reader) {
        int[] iArr = new int[32];
        this.f13638l = iArr;
        this.f13639m = 0;
        this.f13639m = 0 + 1;
        iArr[0] = 6;
        if (reader != null) {
            this.f13627a = reader;
            return;
        }
        throw new NullPointerException("in == null");
    }

    /* renamed from: A */
    public EnumC5175gF mo43601A() {
        int i = this.f13634h;
        if (i == 0) {
            i = m55119m();
        }
        switch (i) {
            case 1:
                return EnumC5175gF.BEGIN_OBJECT;
            case 2:
                return EnumC5175gF.END_OBJECT;
            case 3:
                return EnumC5175gF.BEGIN_ARRAY;
            case 4:
                return EnumC5175gF.END_ARRAY;
            case 5:
            case 6:
                return EnumC5175gF.BOOLEAN;
            case 7:
                return EnumC5175gF.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return EnumC5175gF.STRING;
            case 12:
            case 13:
            case 14:
                return EnumC5175gF.NAME;
            case 15:
            case 16:
                return EnumC5175gF.NUMBER;
            case 17:
                return EnumC5175gF.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    /* renamed from: B */
    public final char m55129B() {
        int i;
        int i2;
        if (this.f13630d != this.f13631e || m55126a(1)) {
            char[] cArr = this.f13629c;
            int i3 = this.f13630d;
            int i4 = i3 + 1;
            this.f13630d = i4;
            char c = cArr[i3];
            if (c == '\n') {
                this.f13632f++;
                this.f13633g = i4;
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
                    m55122b("Invalid escape sequence");
                    throw null;
                } else if (i4 + 4 <= this.f13631e || m55126a(4)) {
                    char c2 = 0;
                    int i5 = this.f13630d;
                    int i6 = i5 + 4;
                    while (i5 < i6) {
                        char c3 = this.f13629c[i5];
                        char c4 = (char) (c2 << 4);
                        if (c3 < '0' || c3 > '9') {
                            if (c3 >= 'a' && c3 <= 'f') {
                                i2 = c3 - 'a';
                            } else if (c3 < 'A' || c3 > 'F') {
                                StringBuilder a = C7565hQ.m44562a("\\u");
                                a.append(new String(this.f13629c, this.f13630d, 4));
                                throw new NumberFormatException(a.toString());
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
                    this.f13630d += 4;
                    return c2;
                } else {
                    m55122b("Unterminated escape sequence");
                    throw null;
                }
            }
            return c;
        }
        m55122b("Unterminated escape sequence");
        throw null;
    }

    /* renamed from: C */
    public final void m55128C() {
        char c;
        do {
            if (this.f13630d < this.f13631e || m55126a(1)) {
                char[] cArr = this.f13629c;
                int i = this.f13630d;
                int i2 = i + 1;
                this.f13630d = i2;
                c = cArr[i];
                if (c == '\n') {
                    this.f13632f++;
                    this.f13633g = i2;
                    return;
                }
            } else {
                return;
            }
        } while (c != '\r');
    }

    /* renamed from: D */
    public void mo43600D() {
        char c;
        int i = 0;
        do {
            int i2 = this.f13634h;
            if (i2 == 0) {
                i2 = m55119m();
            }
            if (i2 == 3) {
                m55123b(1);
            } else if (i2 == 1) {
                m55123b(3);
            } else {
                if (i2 == 4 || i2 == 2) {
                    this.f13639m--;
                    i--;
                } else if (i2 == 14 || i2 == 10) {
                    do {
                        int i3 = 0;
                        while (true) {
                            int i4 = this.f13630d + i3;
                            if (i4 < this.f13631e) {
                                char c2 = this.f13629c[i4];
                                if (!(c2 == '\t' || c2 == '\n' || c2 == '\f' || c2 == '\r' || c2 == ' ')) {
                                    if (c2 != '#') {
                                        if (c2 != ',') {
                                            if (!(c2 == '/' || c2 == '=')) {
                                                if (!(c2 == '{' || c2 == '}' || c2 == ':')) {
                                                    if (c2 != ';') {
                                                        switch (c2) {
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
                                this.f13630d = i4;
                            }
                        }
                        m55120l();
                        this.f13630d += i3;
                    } while (m55126a(1));
                } else {
                    if (i2 == 8 || i2 == 12) {
                        c = '\'';
                    } else if (i2 == 9 || i2 == 13) {
                        c = C19749ac.f60351a;
                    } else if (i2 == 16) {
                        this.f13630d += this.f13636j;
                    }
                    m55121c(c);
                }
                this.f13634h = 0;
            }
            i++;
            this.f13634h = 0;
        } while (i != 0);
        int[] iArr = this.f13641o;
        int i5 = this.f13639m;
        int i6 = i5 - 1;
        iArr[i6] = iArr[i6] + 1;
        this.f13640n[i5 - 1] = Constants.f8361n;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0051, code lost:
        if (r1 != '/') goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0053, code lost:
        r9.f13630d = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0056, code lost:
        if (r4 != r2) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0058, code lost:
        r9.f13630d = r4 - 1;
        r2 = m55126a(2);
        r9.f13630d++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0065, code lost:
        if (r2 != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0067, code lost:
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0068, code lost:
        m55120l();
        r2 = r9.f13630d;
        r4 = r0[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0071, code lost:
        if (r4 == '*') goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0073, code lost:
        if (r4 == '/') goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0075, code lost:
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0076, code lost:
        r9.f13630d = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007b, code lost:
        r9.f13630d = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007f, code lost:
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0085, code lost:
        if ((r9.f13630d + 2) <= r9.f13631e) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008b, code lost:
        if (m55126a(2) == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008e, code lost:
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0090, code lost:
        r1 = r9.f13629c;
        r2 = r9.f13630d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0096, code lost:
        if (r1[r2] != '\n') goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0098, code lost:
        r9.f13632f++;
        r9.f13633g = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a2, code lost:
        if (r4 >= 2) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b1, code lost:
        if (r9.f13629c[r9.f13630d + r4] == "*\/".charAt(r4)) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b3, code lost:
        r9.f13630d++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b9, code lost:
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00bc, code lost:
        if (r3 == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c3, code lost:
        m55122b("Unterminated comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00c9, code lost:
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ca, code lost:
        r9.f13630d = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ce, code lost:
        if (r1 != '#') goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00d0, code lost:
        m55120l();
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00d8, code lost:
        return r1;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m55125a(boolean r10) {
        /*
            Method dump skipped, instructions count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C4682fX.m55125a(boolean):int");
    }

    /* renamed from: a */
    public final boolean m55127a(char c) {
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
        m55120l();
        return false;
    }

    /* renamed from: a */
    public final boolean m55126a(int i) {
        int i2;
        char[] cArr = this.f13629c;
        int i3 = this.f13633g;
        int i4 = this.f13630d;
        this.f13633g = i3 - i4;
        int i5 = this.f13631e;
        if (i5 != i4) {
            int i6 = i5 - i4;
            this.f13631e = i6;
            System.arraycopy(cArr, i4, cArr, 0, i6);
        } else {
            this.f13631e = 0;
        }
        this.f13630d = 0;
        do {
            Reader reader = this.f13627a;
            int i7 = this.f13631e;
            int read = reader.read(cArr, i7, cArr.length - i7);
            if (read == -1) {
                return false;
            }
            int i8 = this.f13631e + read;
            this.f13631e = i8;
            if (this.f13632f == 0 && (i2 = this.f13633g) == 0 && i8 > 0 && cArr[0] == 65279) {
                this.f13630d++;
                this.f13633g = i2 + 1;
                i++;
            }
        } while (this.f13631e < i);
        return true;
    }

    /* renamed from: b */
    public final IOException m55122b(String str) {
        StringBuilder a = C7565hQ.m44562a(str);
        a.append(m55118r());
        throw new C7695io(a.toString());
    }

    /* renamed from: b */
    public final String m55124b(char c) {
        char[] cArr = this.f13629c;
        StringBuilder sb = null;
        while (true) {
            int i = this.f13630d;
            int i2 = this.f13631e;
            while (true) {
                if (i < i2) {
                    int i3 = i + 1;
                    char c2 = cArr[i];
                    if (c2 == c) {
                        this.f13630d = i3;
                        int i4 = (i3 - i) - 1;
                        if (sb == null) {
                            return new String(cArr, i, i4);
                        }
                        sb.append(cArr, i, i4);
                        return sb.toString();
                    } else if (c2 == '\\') {
                        this.f13630d = i3;
                        int i5 = (i3 - i) - 1;
                        if (sb == null) {
                            sb = new StringBuilder(Math.max((i5 + 1) * 2, 16));
                        }
                        sb.append(cArr, i, i5);
                        sb.append(m55129B());
                    } else {
                        if (c2 == '\n') {
                            this.f13632f++;
                            this.f13633g = i3;
                        }
                        i = i3;
                    }
                } else {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max((i - i) * 2, 16));
                    }
                    sb.append(cArr, i, i - i);
                    this.f13630d = i;
                    if (!m55126a(1)) {
                        m55122b("Unterminated string");
                        throw null;
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public final void m55123b(int i) {
        int i2 = this.f13639m;
        int[] iArr = this.f13638l;
        if (i2 == iArr.length) {
            int i3 = i2 * 2;
            this.f13638l = Arrays.copyOf(iArr, i3);
            this.f13641o = Arrays.copyOf(this.f13641o, i3);
            this.f13640n = (String[]) Arrays.copyOf(this.f13640n, i3);
        }
        int[] iArr2 = this.f13638l;
        int i4 = this.f13639m;
        this.f13639m = i4 + 1;
        iArr2[i4] = i;
    }

    /* renamed from: c */
    public final void m55121c(char c) {
        char[] cArr = this.f13629c;
        while (true) {
            int i = this.f13630d;
            int i2 = this.f13631e;
            while (true) {
                if (i < i2) {
                    int i3 = i + 1;
                    char c2 = cArr[i];
                    if (c2 == c) {
                        this.f13630d = i3;
                        return;
                    } else if (c2 == '\\') {
                        this.f13630d = i3;
                        m55129B();
                        break;
                    } else {
                        if (c2 == '\n') {
                            this.f13632f++;
                            this.f13633g = i3;
                        }
                        i = i3;
                    }
                } else {
                    this.f13630d = i;
                    if (!m55126a(1)) {
                        m55122b("Unterminated string");
                        throw null;
                    }
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f13634h = 0;
        this.f13638l[0] = 8;
        this.f13639m = 1;
        this.f13627a.close();
    }

    /* renamed from: j */
    public void mo43595j() {
        int i = this.f13634h;
        if (i == 0) {
            i = m55119m();
        }
        if (i == 3) {
            m55123b(1);
            this.f13641o[this.f13639m - 1] = 0;
            this.f13634h = 0;
            return;
        }
        StringBuilder a = C7565hQ.m44562a("Expected BEGIN_ARRAY but was ");
        a.append(mo43601A());
        a.append(m55118r());
        throw new IllegalStateException(a.toString());
    }

    /* renamed from: k */
    public void mo43594k() {
        int i = this.f13634h;
        if (i == 0) {
            i = m55119m();
        }
        if (i == 1) {
            m55123b(3);
            this.f13634h = 0;
            return;
        }
        StringBuilder a = C7565hQ.m44562a("Expected BEGIN_OBJECT but was ");
        a.append(mo43601A());
        a.append(m55118r());
        throw new IllegalStateException(a.toString());
    }

    /* renamed from: l */
    public final void m55120l() {
        if (!this.f13628b) {
            m55122b("Use JsonReader.setLenient(true) to accept malformed JSON");
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:148:0x0205, code lost:
        if (m55127a(r6) != false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0207, code lost:
        if (r13 != 2) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0209, code lost:
        if (r15 == false) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x020f, code lost:
        if (r10 != Long.MIN_VALUE) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0211, code lost:
        if (r16 == false) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0217, code lost:
        if (r10 != 0) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0219, code lost:
        if (r16 != false) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x021b, code lost:
        if (r16 == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x021e, code lost:
        r10 = -r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x021f, code lost:
        r19.f13635i = r10;
        r19.f13630d += r9;
        r6 = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x022b, code lost:
        if (r13 == 2) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x022e, code lost:
        if (r13 == 4) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0231, code lost:
        if (r13 != 7) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0233, code lost:
        r19.f13636j = r9;
        r6 = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0239, code lost:
        r19.f13634h = r6;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0174 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0268 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0269  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m55119m() {
        /*
            Method dump skipped, instructions count: 792
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C4682fX.m55119m():int");
    }

    /* renamed from: n */
    public void mo43593n() {
        int i = this.f13634h;
        if (i == 0) {
            i = m55119m();
        }
        if (i == 4) {
            int i2 = this.f13639m - 1;
            this.f13639m = i2;
            int[] iArr = this.f13641o;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
            this.f13634h = 0;
            return;
        }
        StringBuilder a = C7565hQ.m44562a("Expected END_ARRAY but was ");
        a.append(mo43601A());
        a.append(m55118r());
        throw new IllegalStateException(a.toString());
    }

    /* renamed from: o */
    public void mo43592o() {
        int i = this.f13634h;
        if (i == 0) {
            i = m55119m();
        }
        if (i == 2) {
            int i2 = this.f13639m - 1;
            this.f13639m = i2;
            this.f13640n[i2] = null;
            int[] iArr = this.f13641o;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
            this.f13634h = 0;
            return;
        }
        StringBuilder a = C7565hQ.m44562a("Expected END_OBJECT but was ");
        a.append(mo43601A());
        a.append(m55118r());
        throw new IllegalStateException(a.toString());
    }

    /* renamed from: p */
    public String mo43591p() {
        StringBuilder sb = new StringBuilder();
        sb.append(C19749ac.f60352b);
        int i = this.f13639m;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.f13638l[i2];
            if (i3 == 1 || i3 == 2) {
                sb.append('[');
                sb.append(this.f13641o[i2]);
                sb.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append('.');
                String[] strArr = this.f13640n;
                if (strArr[i2] != null) {
                    sb.append(strArr[i2]);
                }
            }
        }
        return sb.toString();
    }

    /* renamed from: q */
    public boolean mo43590q() {
        int i = this.f13634h;
        if (i == 0) {
            i = m55119m();
        }
        return (i == 2 || i == 4) ? false : true;
    }

    /* renamed from: r */
    public String m55118r() {
        return " at line " + (this.f13632f + 1) + " column " + ((this.f13630d - this.f13633g) + 1) + " path " + mo43591p();
    }

    /* renamed from: s */
    public boolean mo43588s() {
        int i = this.f13634h;
        if (i == 0) {
            i = m55119m();
        }
        if (i == 5) {
            this.f13634h = 0;
            int[] iArr = this.f13641o;
            int i2 = this.f13639m - 1;
            iArr[i2] = iArr[i2] + 1;
            return true;
        } else if (i == 6) {
            this.f13634h = 0;
            int[] iArr2 = this.f13641o;
            int i3 = this.f13639m - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return false;
        } else {
            StringBuilder a = C7565hQ.m44562a("Expected a boolean but was ");
            a.append(mo43601A());
            a.append(m55118r());
            throw new IllegalStateException(a.toString());
        }
    }

    /* renamed from: t */
    public double mo43587t() {
        String str;
        int i = this.f13634h;
        if (i == 0) {
            i = m55119m();
        }
        if (i == 15) {
            this.f13634h = 0;
            int[] iArr = this.f13641o;
            int i2 = this.f13639m - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.f13635i;
        }
        if (i == 16) {
            this.f13637k = new String(this.f13629c, this.f13630d, this.f13636j);
            this.f13630d += this.f13636j;
        } else {
            if (i == 8 || i == 9) {
                str = m55124b(i == 8 ? '\'' : C19749ac.f60351a);
            } else if (i == 10) {
                str = m55117z();
            } else if (i != 11) {
                StringBuilder a = C7565hQ.m44562a("Expected a double but was ");
                a.append(mo43601A());
                a.append(m55118r());
                throw new IllegalStateException(a.toString());
            }
            this.f13637k = str;
        }
        this.f13634h = 11;
        double parseDouble = Double.parseDouble(this.f13637k);
        if (this.f13628b || (!Double.isNaN(parseDouble) && !Double.isInfinite(parseDouble))) {
            this.f13637k = null;
            this.f13634h = 0;
            int[] iArr2 = this.f13641o;
            int i3 = this.f13639m - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return parseDouble;
        }
        throw new C7695io("JSON forbids NaN and infinities: " + parseDouble + m55118r());
    }

    public String toString() {
        return getClass().getSimpleName() + m55118r();
    }

    /* renamed from: u */
    public int mo43586u() {
        String str;
        int i = this.f13634h;
        if (i == 0) {
            i = m55119m();
        }
        if (i == 15) {
            long j = this.f13635i;
            int i2 = (int) j;
            if (j == i2) {
                this.f13634h = 0;
                int[] iArr = this.f13641o;
                int i3 = this.f13639m - 1;
                iArr[i3] = iArr[i3] + 1;
                return i2;
            }
            StringBuilder a = C7565hQ.m44562a("Expected an int but was ");
            a.append(this.f13635i);
            a.append(m55118r());
            throw new NumberFormatException(a.toString());
        }
        if (i == 16) {
            this.f13637k = new String(this.f13629c, this.f13630d, this.f13636j);
            this.f13630d += this.f13636j;
        } else if (i == 8 || i == 9 || i == 10) {
            if (i == 10) {
                str = m55117z();
            } else {
                str = m55124b(i == 8 ? '\'' : C19749ac.f60351a);
            }
            this.f13637k = str;
            try {
                int parseInt = Integer.parseInt(this.f13637k);
                this.f13634h = 0;
                int[] iArr2 = this.f13641o;
                int i4 = this.f13639m - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        } else {
            StringBuilder a2 = C7565hQ.m44562a("Expected an int but was ");
            a2.append(mo43601A());
            a2.append(m55118r());
            throw new IllegalStateException(a2.toString());
        }
        this.f13634h = 11;
        double parseDouble = Double.parseDouble(this.f13637k);
        int i5 = (int) parseDouble;
        if (i5 == parseDouble) {
            this.f13637k = null;
            this.f13634h = 0;
            int[] iArr3 = this.f13641o;
            int i6 = this.f13639m - 1;
            iArr3[i6] = iArr3[i6] + 1;
            return i5;
        }
        StringBuilder a3 = C7565hQ.m44562a("Expected an int but was ");
        a3.append(this.f13637k);
        a3.append(m55118r());
        throw new NumberFormatException(a3.toString());
    }

    /* renamed from: v */
    public long mo43585v() {
        String str;
        int i = this.f13634h;
        if (i == 0) {
            i = m55119m();
        }
        if (i == 15) {
            this.f13634h = 0;
            int[] iArr = this.f13641o;
            int i2 = this.f13639m - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.f13635i;
        }
        if (i == 16) {
            this.f13637k = new String(this.f13629c, this.f13630d, this.f13636j);
            this.f13630d += this.f13636j;
        } else if (i == 8 || i == 9 || i == 10) {
            if (i == 10) {
                str = m55117z();
            } else {
                str = m55124b(i == 8 ? '\'' : C19749ac.f60351a);
            }
            this.f13637k = str;
            try {
                long parseLong = Long.parseLong(this.f13637k);
                this.f13634h = 0;
                int[] iArr2 = this.f13641o;
                int i3 = this.f13639m - 1;
                iArr2[i3] = iArr2[i3] + 1;
                return parseLong;
            } catch (NumberFormatException unused) {
            }
        } else {
            StringBuilder a = C7565hQ.m44562a("Expected a long but was ");
            a.append(mo43601A());
            a.append(m55118r());
            throw new IllegalStateException(a.toString());
        }
        this.f13634h = 11;
        double parseDouble = Double.parseDouble(this.f13637k);
        long j = (long) parseDouble;
        if (j == parseDouble) {
            this.f13637k = null;
            this.f13634h = 0;
            int[] iArr3 = this.f13641o;
            int i4 = this.f13639m - 1;
            iArr3[i4] = iArr3[i4] + 1;
            return j;
        }
        StringBuilder a2 = C7565hQ.m44562a("Expected a long but was ");
        a2.append(this.f13637k);
        a2.append(m55118r());
        throw new NumberFormatException(a2.toString());
    }

    /* renamed from: w */
    public String mo43584w() {
        String str;
        char c;
        int i = this.f13634h;
        if (i == 0) {
            i = m55119m();
        }
        if (i == 14) {
            str = m55117z();
        } else {
            if (i == 12) {
                c = '\'';
            } else if (i == 13) {
                c = C19749ac.f60351a;
            } else {
                StringBuilder a = C7565hQ.m44562a("Expected a name but was ");
                a.append(mo43601A());
                a.append(m55118r());
                throw new IllegalStateException(a.toString());
            }
            str = m55124b(c);
        }
        this.f13634h = 0;
        this.f13640n[this.f13639m - 1] = str;
        return str;
    }

    /* renamed from: x */
    public void mo43583x() {
        int i = this.f13634h;
        if (i == 0) {
            i = m55119m();
        }
        if (i == 7) {
            this.f13634h = 0;
            int[] iArr = this.f13641o;
            int i2 = this.f13639m - 1;
            iArr[i2] = iArr[i2] + 1;
            return;
        }
        StringBuilder a = C7565hQ.m44562a("Expected null but was ");
        a.append(mo43601A());
        a.append(m55118r());
        throw new IllegalStateException(a.toString());
    }

    /* renamed from: y */
    public String mo43582y() {
        String str;
        char c;
        int i = this.f13634h;
        if (i == 0) {
            i = m55119m();
        }
        if (i == 10) {
            str = m55117z();
        } else {
            if (i == 8) {
                c = '\'';
            } else if (i == 9) {
                c = C19749ac.f60351a;
            } else if (i == 11) {
                str = this.f13637k;
                this.f13637k = null;
            } else if (i == 15) {
                str = Long.toString(this.f13635i);
            } else if (i == 16) {
                str = new String(this.f13629c, this.f13630d, this.f13636j);
                this.f13630d += this.f13636j;
            } else {
                StringBuilder a = C7565hQ.m44562a("Expected a string but was ");
                a.append(mo43601A());
                a.append(m55118r());
                throw new IllegalStateException(a.toString());
            }
            str = m55124b(c);
        }
        this.f13634h = 0;
        int[] iArr = this.f13641o;
        int i2 = this.f13639m - 1;
        iArr[i2] = iArr[i2] + 1;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x004a, code lost:
        m55120l();
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008a  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m55117z() {
        /*
            r6 = this;
            r0 = 0
            r1 = 0
        L2:
            r2 = 0
        L3:
            int r3 = r6.f13630d
            int r4 = r3 + r2
            int r5 = r6.f13631e
            if (r4 >= r5) goto L4e
            char[] r4 = r6.f13629c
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
            r6.m55120l()
            goto L5c
        L4e:
            char[] r3 = r6.f13629c
            int r3 = r3.length
            if (r2 >= r3) goto L5e
            int r3 = r2 + 1
            boolean r3 = r6.m55126a(r3)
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
            char[] r3 = r6.f13629c
            int r4 = r6.f13630d
            r1.append(r3, r4, r2)
            int r3 = r6.f13630d
            int r3 = r3 + r2
            r6.f13630d = r3
            r2 = 1
            boolean r2 = r6.m55126a(r2)
            if (r2 != 0) goto L2
        L7e:
            if (r1 != 0) goto L8a
            java.lang.String r1 = new java.lang.String
            char[] r2 = r6.f13629c
            int r3 = r6.f13630d
            r1.<init>(r2, r3, r0)
            goto L95
        L8a:
            char[] r2 = r6.f13629c
            int r3 = r6.f13630d
            r1.append(r2, r3, r0)
            java.lang.String r1 = r1.toString()
        L95:
            int r2 = r6.f13630d
            int r2 = r2 + r0
            r6.f13630d = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C4682fX.m55117z():java.lang.String");
    }
}
