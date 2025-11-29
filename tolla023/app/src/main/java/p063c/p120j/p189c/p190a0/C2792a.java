package p063c.p120j.p189c.p190a0;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Objects;
import p063c.p120j.p189c.p192y.AbstractC2862f;
import p063c.p120j.p189c.p192y.p193n.C2890e;

/* renamed from: c.j.c.a0.a */
/* loaded from: classes.dex */
public class C2792a implements Closeable {

    /* renamed from: a */
    private static final char[] f12188a = ")]}'\n".toCharArray();

    /* renamed from: b */
    private final Reader f12189b;

    /* renamed from: j */
    private long f12197j;

    /* renamed from: k */
    private int f12198k;

    /* renamed from: l */
    private String f12199l;

    /* renamed from: m */
    private int[] f12200m;

    /* renamed from: n */
    private int f12201n;

    /* renamed from: c */
    private boolean f12190c = false;

    /* renamed from: d */
    private final char[] f12191d = new char[1024];

    /* renamed from: e */
    private int f12192e = 0;

    /* renamed from: f */
    private int f12193f = 0;

    /* renamed from: g */
    private int f12194g = 0;

    /* renamed from: h */
    private int f12195h = 0;

    /* renamed from: i */
    int f12196i = 0;

    /* renamed from: o */
    private String[] f12202o = new String[32];

    /* renamed from: p */
    private int[] f12203p = new int[32];

    /* renamed from: c.j.c.a0.a$a */
    /* loaded from: classes.dex */
    static class C2793a extends AbstractC2862f {
        C2793a() {
        }

        @Override // p063c.p120j.p189c.p192y.AbstractC2862f
        /* renamed from: a */
        public void mo16944a(C2792a c2792a) {
            int i;
            if (c2792a instanceof C2890e) {
                ((C2890e) c2792a).m16890m0();
                return;
            }
            int i2 = c2792a.f12196i;
            if (i2 == 0) {
                i2 = c2792a.m17096E();
            }
            if (i2 == 13) {
                i = 9;
            } else if (i2 == 12) {
                i = 8;
            } else if (i2 != 14) {
                throw new IllegalStateException("Expected a name but was " + c2792a.mo16897X() + c2792a.m17092M());
            } else {
                i = 10;
            }
            c2792a.f12196i = i;
        }
    }

    static {
        AbstractC2862f.f12311a = new C2793a();
    }

    public C2792a(Reader reader) {
        int[] iArr = new int[32];
        this.f12200m = iArr;
        this.f12201n = 0;
        this.f12201n = 0 + 1;
        iArr[0] = 6;
        Objects.requireNonNull(reader, "in == null");
        this.f12189b = reader;
    }

    /* renamed from: D */
    private void m17097D() {
        m17091S(true);
        int i = this.f12192e - 1;
        this.f12192e = i;
        char[] cArr = f12188a;
        if (i + cArr.length <= this.f12193f || m17095H(cArr.length)) {
            int i2 = 0;
            while (true) {
                char[] cArr2 = f12188a;
                if (i2 >= cArr2.length) {
                    this.f12192e += cArr2.length;
                    return;
                } else if (this.f12191d[this.f12192e + i2] != cArr2[i2]) {
                    return;
                } else {
                    i2++;
                }
            }
        }
    }

    /* renamed from: H */
    private boolean m17095H(int i) {
        int i2;
        int i3;
        char[] cArr = this.f12191d;
        int i4 = this.f12195h;
        int i5 = this.f12192e;
        this.f12195h = i4 - i5;
        int i6 = this.f12193f;
        if (i6 != i5) {
            int i7 = i6 - i5;
            this.f12193f = i7;
            System.arraycopy(cArr, i5, cArr, 0, i7);
        } else {
            this.f12193f = 0;
        }
        this.f12192e = 0;
        do {
            Reader reader = this.f12189b;
            int i8 = this.f12193f;
            int read = reader.read(cArr, i8, cArr.length - i8);
            if (read == -1) {
                return false;
            }
            i2 = this.f12193f + read;
            this.f12193f = i2;
            if (this.f12194g == 0 && (i3 = this.f12195h) == 0 && i2 > 0 && cArr[0] == 65279) {
                this.f12192e++;
                this.f12195h = i3 + 1;
                i++;
                continue;
            }
        } while (i2 < i);
        return true;
    }

    /* renamed from: L */
    private boolean m17093L(char c) {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (c != '/' && c != '=') {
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
        m17078n();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0053, code lost:
        if (r1 != '/') goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0055, code lost:
        r7.f12192e = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0058, code lost:
        if (r4 != r2) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005a, code lost:
        r7.f12192e = r4 - 1;
        r2 = m17095H(2);
        r7.f12192e++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0067, code lost:
        if (r2 != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0069, code lost:
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006a, code lost:
        m17078n();
        r2 = r7.f12192e;
        r3 = r0[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0073, code lost:
        if (r3 == '*') goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0080, code lost:
        r7.f12192e = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008a, code lost:
        if (m17082e0("*\/") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0097, code lost:
        throw m17079i0("Unterminated comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0075, code lost:
        if (r3 == '/') goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0078, code lost:
        r7.f12192e = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0077, code lost:
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0098, code lost:
        r7.f12192e = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x009c, code lost:
        if (r1 != '#') goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x009e, code lost:
        m17078n();
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00a2, code lost:
        return r1;
     */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int m17091S(boolean z) {
        char[] cArr = this.f12191d;
        while (true) {
            int i = this.f12192e;
            while (true) {
                int i2 = this.f12193f;
                while (true) {
                    if (i == i2) {
                        this.f12192e = i;
                        if (!m17095H(1)) {
                            if (!z) {
                                return -1;
                            }
                            throw new EOFException("End of input" + m17092M());
                        }
                        i = this.f12192e;
                        i2 = this.f12193f;
                    }
                    int i3 = i + 1;
                    char c = cArr[i];
                    if (c != '\n') {
                        if (c != ' ' && c != '\r' && c != '\t') {
                            break;
                        }
                    } else {
                        this.f12194g++;
                        this.f12195h = i3;
                    }
                    i = i3;
                }
                i = this.f12192e + 2;
            }
            m17081f0();
        }
    }

    /* renamed from: U */
    private String m17090U(char c) {
        char[] cArr = this.f12191d;
        StringBuilder sb = null;
        while (true) {
            int i = this.f12192e;
            int i2 = this.f12193f;
            while (true) {
                if (i < i2) {
                    int i3 = i + 1;
                    char c2 = cArr[i];
                    if (c2 == c) {
                        this.f12192e = i3;
                        int i4 = (i3 - i) - 1;
                        if (sb == null) {
                            return new String(cArr, i, i4);
                        }
                        sb.append(cArr, i, i4);
                        return sb.toString();
                    } else if (c2 == '\\') {
                        this.f12192e = i3;
                        int i5 = (i3 - i) - 1;
                        if (sb == null) {
                            sb = new StringBuilder(Math.max((i5 + 1) * 2, 16));
                        }
                        sb.append(cArr, i, i5);
                        sb.append(m17085b0());
                    } else {
                        if (c2 == '\n') {
                            this.f12194g++;
                            this.f12195h = i3;
                        }
                        i = i3;
                    }
                } else {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max((i - i) * 2, 16));
                    }
                    sb.append(cArr, i, i - i);
                    this.f12192e = i;
                    if (!m17095H(1)) {
                        throw m17079i0("Unterminated string");
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x004a, code lost:
        m17078n();
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008a  */
    /* renamed from: W */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m17089W() {
        String sb;
        int i = 0;
        StringBuilder sb2 = null;
        do {
            int i2 = 0;
            while (true) {
                int i3 = this.f12192e;
                if (i3 + i2 < this.f12193f) {
                    char c = this.f12191d[i3 + i2];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i2++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (i2 >= this.f12191d.length) {
                    if (sb2 == null) {
                        sb2 = new StringBuilder(Math.max(i2, 16));
                    }
                    sb2.append(this.f12191d, this.f12192e, i2);
                    this.f12192e += i2;
                } else if (m17095H(i2 + 1)) {
                }
            }
            i = i2;
            if (sb2 != null) {
                sb = new String(this.f12191d, this.f12192e, i);
            } else {
                sb2.append(this.f12191d, this.f12192e, i);
                sb = sb2.toString();
            }
            this.f12192e += i;
            return sb;
        } while (m17095H(1));
        if (sb2 != null) {
        }
        this.f12192e += i;
        return sb;
    }

    /* renamed from: Y */
    private int m17088Y() {
        int i;
        String str;
        String str2;
        char c = this.f12191d[this.f12192e];
        if (c == 't' || c == 'T') {
            i = 5;
            str = "true";
            str2 = "TRUE";
        } else if (c == 'f' || c == 'F') {
            i = 6;
            str = "false";
            str2 = "FALSE";
        } else if (c != 'n' && c != 'N') {
            return 0;
        } else {
            i = 7;
            str = "null";
            str2 = "NULL";
        }
        int length = str.length();
        for (int i2 = 1; i2 < length; i2++) {
            if (this.f12192e + i2 >= this.f12193f && !m17095H(i2 + 1)) {
                return 0;
            }
            char c2 = this.f12191d[this.f12192e + i2];
            if (c2 != str.charAt(i2) && c2 != str2.charAt(i2)) {
                return 0;
            }
        }
        if ((this.f12192e + length < this.f12193f || m17095H(length + 1)) && m17093L(this.f12191d[this.f12192e + length])) {
            return 0;
        }
        this.f12192e += length;
        this.f12196i = i;
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0097, code lost:
        if (r9 != 2) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0099, code lost:
        if (r10 == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x009f, code lost:
        if (r11 != Long.MIN_VALUE) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x00a1, code lost:
        if (r13 == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00a7, code lost:
        if (r11 != 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00a9, code lost:
        if (r13 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00ab, code lost:
        if (r13 == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00ae, code lost:
        r11 = -r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00af, code lost:
        r18.f12197j = r11;
        r18.f12192e += r8;
        r1 = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b8, code lost:
        r18.f12196i = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00ba, code lost:
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00bb, code lost:
        if (r9 == 2) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00be, code lost:
        if (r9 == 4) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c1, code lost:
        if (r9 != 7) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c4, code lost:
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c6, code lost:
        r18.f12198k = r8;
        r1 = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0095, code lost:
        if (m17093L(r14) != false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00cb, code lost:
        return 0;
     */
    /* renamed from: Z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int m17087Z() {
        char[] cArr = this.f12191d;
        int i = this.f12192e;
        int i2 = this.f12193f;
        int i3 = 0;
        int i4 = 0;
        char c = 0;
        boolean z = true;
        long j = 0;
        boolean z2 = false;
        while (true) {
            if (i + i4 == i2) {
                if (i4 == cArr.length) {
                    return i3;
                }
                if (!m17095H(i4 + 1)) {
                    break;
                }
                i = this.f12192e;
                i2 = this.f12193f;
            }
            char c2 = cArr[i + i4];
            if (c2 != '+') {
                if (c2 == 'E' || c2 == 'e') {
                    i3 = 0;
                    if (c != 2 && c != 4) {
                        return 0;
                    }
                    c = 5;
                } else if (c2 == '-') {
                    i3 = 0;
                    if (c == 0) {
                        c = 1;
                        z2 = true;
                    } else if (c != 5) {
                        return 0;
                    }
                } else if (c2 == '.') {
                    i3 = 0;
                    if (c != 2) {
                        return 0;
                    }
                    c = 3;
                } else if (c2 < '0' || c2 > '9') {
                    break;
                } else if (c == 1 || c == 0) {
                    j = -(c2 - '0');
                    i3 = 0;
                    c = 2;
                } else {
                    if (c == 2) {
                        if (j == 0) {
                            return 0;
                        }
                        long j2 = (10 * j) - (c2 - '0');
                        int i5 = (j > (-922337203685477580L) ? 1 : (j == (-922337203685477580L) ? 0 : -1));
                        z &= i5 > 0 || (i5 == 0 && j2 < j);
                        j = j2;
                    } else if (c == 3) {
                        i3 = 0;
                        c = 4;
                    } else if (c == 5 || c == 6) {
                        i3 = 0;
                        c = 7;
                    }
                    i3 = 0;
                }
                i4++;
            } else {
                i3 = 0;
                if (c != 5) {
                    return 0;
                }
            }
            c = 6;
            i4++;
        }
    }

    /* renamed from: a0 */
    private void m17086a0(int i) {
        int i2 = this.f12201n;
        int[] iArr = this.f12200m;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[i2 * 2];
            int[] iArr3 = new int[i2 * 2];
            String[] strArr = new String[i2 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            System.arraycopy(this.f12203p, 0, iArr3, 0, this.f12201n);
            System.arraycopy(this.f12202o, 0, strArr, 0, this.f12201n);
            this.f12200m = iArr2;
            this.f12203p = iArr3;
            this.f12202o = strArr;
        }
        int[] iArr4 = this.f12200m;
        int i3 = this.f12201n;
        this.f12201n = i3 + 1;
        iArr4[i3] = i;
    }

    /* renamed from: b0 */
    private char m17085b0() {
        int i;
        int i2;
        if (this.f12192e != this.f12193f || m17095H(1)) {
            char[] cArr = this.f12191d;
            int i3 = this.f12192e;
            int i4 = i3 + 1;
            this.f12192e = i4;
            char c = cArr[i3];
            if (c == '\n') {
                this.f12194g++;
                this.f12195h = i4;
            } else if (c != '\"' && c != '\'' && c != '/' && c != '\\') {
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
                    throw m17079i0("Invalid escape sequence");
                }
                if (i4 + 4 > this.f12193f && !m17095H(4)) {
                    throw m17079i0("Unterminated escape sequence");
                }
                char c2 = 0;
                int i5 = this.f12192e;
                int i6 = i5 + 4;
                while (i5 < i6) {
                    char c3 = this.f12191d[i5];
                    char c4 = (char) (c2 << 4);
                    if (c3 < '0' || c3 > '9') {
                        if (c3 >= 'a' && c3 <= 'f') {
                            i = c3 - 'a';
                        } else if (c3 < 'A' || c3 > 'F') {
                            throw new NumberFormatException("\\u" + new String(this.f12191d, this.f12192e, 4));
                        } else {
                            i = c3 - 'A';
                        }
                        i2 = i + 10;
                    } else {
                        i2 = c3 - '0';
                    }
                    c2 = (char) (c4 + i2);
                    i5++;
                }
                this.f12192e += 4;
                return c2;
            }
            return c;
        }
        throw m17079i0("Unterminated escape sequence");
    }

    /* renamed from: d0 */
    private void m17083d0(char c) {
        char[] cArr = this.f12191d;
        while (true) {
            int i = this.f12192e;
            int i2 = this.f12193f;
            while (true) {
                if (i < i2) {
                    int i3 = i + 1;
                    char c2 = cArr[i];
                    if (c2 == c) {
                        this.f12192e = i3;
                        return;
                    } else if (c2 == '\\') {
                        this.f12192e = i3;
                        m17085b0();
                        break;
                    } else {
                        if (c2 == '\n') {
                            this.f12194g++;
                            this.f12195h = i3;
                        }
                        i = i3;
                    }
                } else {
                    this.f12192e = i;
                    if (!m17095H(1)) {
                        throw m17079i0("Unterminated string");
                    }
                }
            }
        }
    }

    /* renamed from: e0 */
    private boolean m17082e0(String str) {
        int length = str.length();
        while (true) {
            if (this.f12192e + length <= this.f12193f || m17095H(length)) {
                char[] cArr = this.f12191d;
                int i = this.f12192e;
                if (cArr[i] != '\n') {
                    for (int i2 = 0; i2 < length; i2++) {
                        if (this.f12191d[this.f12192e + i2] != str.charAt(i2)) {
                            break;
                        }
                    }
                    return true;
                }
                this.f12194g++;
                this.f12195h = i + 1;
                this.f12192e++;
            } else {
                return false;
            }
        }
    }

    /* renamed from: f0 */
    private void m17081f0() {
        char c;
        do {
            if (this.f12192e >= this.f12193f && !m17095H(1)) {
                return;
            }
            char[] cArr = this.f12191d;
            int i = this.f12192e;
            int i2 = i + 1;
            this.f12192e = i2;
            c = cArr[i];
            if (c == '\n') {
                this.f12194g++;
                this.f12195h = i2;
                return;
            }
        } while (c != '\r');
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0048, code lost:
        m17078n();
     */
    /* renamed from: g0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m17080g0() {
        do {
            int i = 0;
            while (true) {
                int i2 = this.f12192e;
                if (i2 + i < this.f12193f) {
                    char c = this.f12191d[i2 + i];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    this.f12192e = i2 + i;
                }
            }
            this.f12192e += i;
            return;
        } while (m17095H(1));
    }

    /* renamed from: i0 */
    private IOException m17079i0(String str) {
        throw new C2796d(str + m17092M());
    }

    /* renamed from: n */
    private void m17078n() {
        if (this.f12190c) {
            return;
        }
        throw m17079i0("Use JsonReader.setLenient(true) to accept malformed JSON");
    }

    /* renamed from: E */
    int m17096E() {
        int i;
        int m17091S;
        int[] iArr = this.f12200m;
        int i2 = this.f12201n;
        int i3 = iArr[i2 - 1];
        if (i3 == 1) {
            iArr[i2 - 1] = 2;
        } else if (i3 != 2) {
            if (i3 == 3 || i3 == 5) {
                iArr[i2 - 1] = 4;
                if (i3 == 5 && (m17091S = m17091S(true)) != 44) {
                    if (m17091S != 59) {
                        if (m17091S != 125) {
                            throw m17079i0("Unterminated object");
                        }
                        this.f12196i = 2;
                        return 2;
                    }
                    m17078n();
                }
                int m17091S2 = m17091S(true);
                if (m17091S2 == 34) {
                    i = 13;
                } else if (m17091S2 == 39) {
                    m17078n();
                    i = 12;
                } else if (m17091S2 == 125) {
                    if (i3 == 5) {
                        throw m17079i0("Expected name");
                    }
                    this.f12196i = 2;
                    return 2;
                } else {
                    m17078n();
                    this.f12192e--;
                    if (!m17093L((char) m17091S2)) {
                        throw m17079i0("Expected name");
                    }
                    i = 14;
                }
            } else if (i3 == 4) {
                iArr[i2 - 1] = 5;
                int m17091S3 = m17091S(true);
                if (m17091S3 != 58) {
                    if (m17091S3 != 61) {
                        throw m17079i0("Expected ':'");
                    }
                    m17078n();
                    if (this.f12192e < this.f12193f || m17095H(1)) {
                        char[] cArr = this.f12191d;
                        int i4 = this.f12192e;
                        if (cArr[i4] == '>') {
                            this.f12192e = i4 + 1;
                        }
                    }
                }
            } else if (i3 == 6) {
                if (this.f12190c) {
                    m17097D();
                }
                this.f12200m[this.f12201n - 1] = 7;
            } else if (i3 == 7) {
                if (m17091S(false) == -1) {
                    i = 17;
                } else {
                    m17078n();
                    this.f12192e--;
                }
            } else if (i3 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
            this.f12196i = i;
            return i;
        } else {
            int m17091S4 = m17091S(true);
            if (m17091S4 != 44) {
                if (m17091S4 != 59) {
                    if (m17091S4 != 93) {
                        throw m17079i0("Unterminated array");
                    }
                    this.f12196i = 4;
                    return 4;
                }
                m17078n();
            }
        }
        int m17091S5 = m17091S(true);
        if (m17091S5 != 34) {
            if (m17091S5 == 39) {
                m17078n();
                this.f12196i = 8;
                return 8;
            }
            if (m17091S5 != 44 && m17091S5 != 59) {
                if (m17091S5 == 91) {
                    this.f12196i = 3;
                    return 3;
                } else if (m17091S5 != 93) {
                    if (m17091S5 == 123) {
                        this.f12196i = 1;
                        return 1;
                    }
                    this.f12192e--;
                    int m17088Y = m17088Y();
                    if (m17088Y != 0) {
                        return m17088Y;
                    }
                    int m17087Z = m17087Z();
                    if (m17087Z != 0) {
                        return m17087Z;
                    }
                    if (!m17093L(this.f12191d[this.f12192e])) {
                        throw m17079i0("Expected value");
                    }
                    m17078n();
                    i = 10;
                } else if (i3 == 1) {
                    this.f12196i = 4;
                    return 4;
                }
            }
            if (i3 != 1 && i3 != 2) {
                throw m17079i0("Unexpected value");
            }
            m17078n();
            this.f12192e--;
            this.f12196i = 7;
            return 7;
        }
        i = 9;
        this.f12196i = i;
        return i;
    }

    /* renamed from: F */
    public void mo16909F() {
        int i = this.f12196i;
        if (i == 0) {
            i = m17096E();
        }
        if (i != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + mo16897X() + m17092M());
        }
        int i2 = this.f12201n - 1;
        this.f12201n = i2;
        int[] iArr = this.f12203p;
        int i3 = i2 - 1;
        iArr[i3] = iArr[i3] + 1;
        this.f12196i = 0;
    }

    /* renamed from: G */
    public void mo16908G() {
        int i = this.f12196i;
        if (i == 0) {
            i = m17096E();
        }
        if (i != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + mo16897X() + m17092M());
        }
        int i2 = this.f12201n - 1;
        this.f12201n = i2;
        this.f12202o[i2] = null;
        int[] iArr = this.f12203p;
        int i3 = i2 - 1;
        iArr[i3] = iArr[i3] + 1;
        this.f12196i = 0;
    }

    /* renamed from: I */
    public String mo16907I() {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i = this.f12201n;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.f12200m[i2];
            if (i3 == 1 || i3 == 2) {
                sb.append('[');
                sb.append(this.f12203p[i2]);
                sb.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append('.');
                String[] strArr = this.f12202o;
                if (strArr[i2] != null) {
                    sb.append(strArr[i2]);
                }
            }
        }
        return sb.toString();
    }

    /* renamed from: J */
    public boolean mo16906J() {
        int i = this.f12196i;
        if (i == 0) {
            i = m17096E();
        }
        return (i == 2 || i == 4) ? false : true;
    }

    /* renamed from: K */
    public final boolean m17094K() {
        return this.f12190c;
    }

    /* renamed from: M */
    String m17092M() {
        return " at line " + (this.f12194g + 1) + " column " + ((this.f12192e - this.f12195h) + 1) + " path " + mo16907I();
    }

    /* renamed from: N */
    public boolean mo16904N() {
        int i = this.f12196i;
        if (i == 0) {
            i = m17096E();
        }
        if (i == 5) {
            this.f12196i = 0;
            int[] iArr = this.f12203p;
            int i2 = this.f12201n - 1;
            iArr[i2] = iArr[i2] + 1;
            return true;
        } else if (i == 6) {
            this.f12196i = 0;
            int[] iArr2 = this.f12203p;
            int i3 = this.f12201n - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return false;
        } else {
            throw new IllegalStateException("Expected a boolean but was " + mo16897X() + m17092M());
        }
    }

    /* renamed from: O */
    public double mo16903O() {
        String m17090U;
        int i = this.f12196i;
        if (i == 0) {
            i = m17096E();
        }
        if (i == 15) {
            this.f12196i = 0;
            int[] iArr = this.f12203p;
            int i2 = this.f12201n - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.f12197j;
        }
        if (i == 16) {
            this.f12199l = new String(this.f12191d, this.f12192e, this.f12198k);
            this.f12192e += this.f12198k;
        } else {
            if (i == 8 || i == 9) {
                m17090U = m17090U(i == 8 ? '\'' : '\"');
            } else if (i == 10) {
                m17090U = m17089W();
            } else if (i != 11) {
                throw new IllegalStateException("Expected a double but was " + mo16897X() + m17092M());
            }
            this.f12199l = m17090U;
        }
        this.f12196i = 11;
        double parseDouble = Double.parseDouble(this.f12199l);
        if (!this.f12190c && (Double.isNaN(parseDouble) || Double.isInfinite(parseDouble))) {
            throw new C2796d("JSON forbids NaN and infinities: " + parseDouble + m17092M());
        }
        this.f12199l = null;
        this.f12196i = 0;
        int[] iArr2 = this.f12203p;
        int i3 = this.f12201n - 1;
        iArr2[i3] = iArr2[i3] + 1;
        return parseDouble;
    }

    /* renamed from: P */
    public int mo16902P() {
        String m17090U;
        int i = this.f12196i;
        if (i == 0) {
            i = m17096E();
        }
        if (i == 15) {
            long j = this.f12197j;
            int i2 = (int) j;
            if (j == i2) {
                this.f12196i = 0;
                int[] iArr = this.f12203p;
                int i3 = this.f12201n - 1;
                iArr[i3] = iArr[i3] + 1;
                return i2;
            }
            throw new NumberFormatException("Expected an int but was " + this.f12197j + m17092M());
        }
        if (i == 16) {
            this.f12199l = new String(this.f12191d, this.f12192e, this.f12198k);
            this.f12192e += this.f12198k;
        } else if (i != 8 && i != 9 && i != 10) {
            throw new IllegalStateException("Expected an int but was " + mo16897X() + m17092M());
        } else {
            if (i == 10) {
                m17090U = m17089W();
            } else {
                m17090U = m17090U(i == 8 ? '\'' : '\"');
            }
            this.f12199l = m17090U;
            try {
                int parseInt = Integer.parseInt(this.f12199l);
                this.f12196i = 0;
                int[] iArr2 = this.f12203p;
                int i4 = this.f12201n - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        }
        this.f12196i = 11;
        double parseDouble = Double.parseDouble(this.f12199l);
        int i5 = (int) parseDouble;
        if (i5 != parseDouble) {
            throw new NumberFormatException("Expected an int but was " + this.f12199l + m17092M());
        }
        this.f12199l = null;
        this.f12196i = 0;
        int[] iArr3 = this.f12203p;
        int i6 = this.f12201n - 1;
        iArr3[i6] = iArr3[i6] + 1;
        return i5;
    }

    /* renamed from: Q */
    public long mo16901Q() {
        String m17090U;
        int i = this.f12196i;
        if (i == 0) {
            i = m17096E();
        }
        if (i == 15) {
            this.f12196i = 0;
            int[] iArr = this.f12203p;
            int i2 = this.f12201n - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.f12197j;
        }
        if (i == 16) {
            this.f12199l = new String(this.f12191d, this.f12192e, this.f12198k);
            this.f12192e += this.f12198k;
        } else if (i != 8 && i != 9 && i != 10) {
            throw new IllegalStateException("Expected a long but was " + mo16897X() + m17092M());
        } else {
            if (i == 10) {
                m17090U = m17089W();
            } else {
                m17090U = m17090U(i == 8 ? '\'' : '\"');
            }
            this.f12199l = m17090U;
            try {
                long parseLong = Long.parseLong(this.f12199l);
                this.f12196i = 0;
                int[] iArr2 = this.f12203p;
                int i3 = this.f12201n - 1;
                iArr2[i3] = iArr2[i3] + 1;
                return parseLong;
            } catch (NumberFormatException unused) {
            }
        }
        this.f12196i = 11;
        double parseDouble = Double.parseDouble(this.f12199l);
        long j = (long) parseDouble;
        if (j != parseDouble) {
            throw new NumberFormatException("Expected a long but was " + this.f12199l + m17092M());
        }
        this.f12199l = null;
        this.f12196i = 0;
        int[] iArr3 = this.f12203p;
        int i4 = this.f12201n - 1;
        iArr3[i4] = iArr3[i4] + 1;
        return j;
    }

    /* renamed from: R */
    public String mo16900R() {
        char c;
        String m17090U;
        int i = this.f12196i;
        if (i == 0) {
            i = m17096E();
        }
        if (i == 14) {
            m17090U = m17089W();
        } else {
            if (i == 12) {
                c = '\'';
            } else if (i != 13) {
                throw new IllegalStateException("Expected a name but was " + mo16897X() + m17092M());
            } else {
                c = '\"';
            }
            m17090U = m17090U(c);
        }
        this.f12196i = 0;
        this.f12202o[this.f12201n - 1] = m17090U;
        return m17090U;
    }

    /* renamed from: T */
    public void mo16899T() {
        int i = this.f12196i;
        if (i == 0) {
            i = m17096E();
        }
        if (i == 7) {
            this.f12196i = 0;
            int[] iArr = this.f12203p;
            int i2 = this.f12201n - 1;
            iArr[i2] = iArr[i2] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + mo16897X() + m17092M());
    }

    /* renamed from: V */
    public String mo16898V() {
        String str;
        char c;
        int i = this.f12196i;
        if (i == 0) {
            i = m17096E();
        }
        if (i == 10) {
            str = m17089W();
        } else {
            if (i == 8) {
                c = '\'';
            } else if (i == 9) {
                c = '\"';
            } else if (i == 11) {
                str = this.f12199l;
                this.f12199l = null;
            } else if (i == 15) {
                str = Long.toString(this.f12197j);
            } else if (i != 16) {
                throw new IllegalStateException("Expected a string but was " + mo16897X() + m17092M());
            } else {
                str = new String(this.f12191d, this.f12192e, this.f12198k);
                this.f12192e += this.f12198k;
            }
            str = m17090U(c);
        }
        this.f12196i = 0;
        int[] iArr = this.f12203p;
        int i2 = this.f12201n - 1;
        iArr[i2] = iArr[i2] + 1;
        return str;
    }

    /* renamed from: X */
    public EnumC2794b mo16897X() {
        int i = this.f12196i;
        if (i == 0) {
            i = m17096E();
        }
        switch (i) {
            case 1:
                return EnumC2794b.BEGIN_OBJECT;
            case 2:
                return EnumC2794b.END_OBJECT;
            case 3:
                return EnumC2794b.BEGIN_ARRAY;
            case 4:
                return EnumC2794b.END_ARRAY;
            case 5:
            case 6:
                return EnumC2794b.BOOLEAN;
            case 7:
                return EnumC2794b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return EnumC2794b.STRING;
            case 12:
            case 13:
            case 14:
                return EnumC2794b.NAME;
            case 15:
            case 16:
                return EnumC2794b.NUMBER;
            case 17:
                return EnumC2794b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    /* renamed from: b */
    public void mo16896b() {
        int i = this.f12196i;
        if (i == 0) {
            i = m17096E();
        }
        if (i == 3) {
            m17086a0(1);
            this.f12203p[this.f12201n - 1] = 0;
            this.f12196i = 0;
            return;
        }
        throw new IllegalStateException("Expected BEGIN_ARRAY but was " + mo16897X() + m17092M());
    }

    /* renamed from: c0 */
    public final void m17084c0(boolean z) {
        this.f12190c = z;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f12196i = 0;
        this.f12200m[0] = 8;
        this.f12201n = 1;
        this.f12189b.close();
    }

    /* renamed from: d */
    public void mo16895d() {
        int i = this.f12196i;
        if (i == 0) {
            i = m17096E();
        }
        if (i == 1) {
            m17086a0(3);
            this.f12196i = 0;
            return;
        }
        throw new IllegalStateException("Expected BEGIN_OBJECT but was " + mo16897X() + m17092M());
    }

    /* renamed from: h0 */
    public void mo16894h0() {
        char c;
        int i = 0;
        do {
            int i2 = this.f12196i;
            if (i2 == 0) {
                i2 = m17096E();
            }
            if (i2 == 3) {
                m17086a0(1);
            } else if (i2 == 1) {
                m17086a0(3);
            } else {
                if (i2 == 4 || i2 == 2) {
                    this.f12201n--;
                    i--;
                } else if (i2 == 14 || i2 == 10) {
                    m17080g0();
                } else {
                    if (i2 == 8 || i2 == 12) {
                        c = '\'';
                    } else if (i2 == 9 || i2 == 13) {
                        c = '\"';
                    } else if (i2 == 16) {
                        this.f12192e += this.f12198k;
                    }
                    m17083d0(c);
                }
                this.f12196i = 0;
            }
            i++;
            this.f12196i = 0;
        } while (i != 0);
        int[] iArr = this.f12203p;
        int i3 = this.f12201n;
        int i4 = i3 - 1;
        iArr[i4] = iArr[i4] + 1;
        this.f12202o[i3 - 1] = "null";
    }

    public String toString() {
        return getClass().getSimpleName() + m17092M();
    }
}
