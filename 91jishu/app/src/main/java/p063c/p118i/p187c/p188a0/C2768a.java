package p063c.p118i.p187c.p188a0;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Objects;
import p063c.p118i.p187c.p190y.AbstractC2838f;
import p063c.p118i.p187c.p190y.p191n.C2866e;

/* renamed from: c.i.c.a0.a */
/* loaded from: classes.dex */
public class C2768a implements Closeable {

    /* renamed from: a */
    private static final char[] f12160a = ")]}'\n".toCharArray();

    /* renamed from: b */
    private final Reader f12161b;

    /* renamed from: j */
    private long f12169j;

    /* renamed from: k */
    private int f12170k;

    /* renamed from: l */
    private String f12171l;

    /* renamed from: m */
    private int[] f12172m;

    /* renamed from: n */
    private int f12173n;

    /* renamed from: c */
    private boolean f12162c = false;

    /* renamed from: d */
    private final char[] f12163d = new char[1024];

    /* renamed from: e */
    private int f12164e = 0;

    /* renamed from: f */
    private int f12165f = 0;

    /* renamed from: g */
    private int f12166g = 0;

    /* renamed from: h */
    private int f12167h = 0;

    /* renamed from: i */
    int f12168i = 0;

    /* renamed from: o */
    private String[] f12174o = new String[32];

    /* renamed from: p */
    private int[] f12175p = new int[32];

    /* renamed from: c.i.c.a0.a$a */
    /* loaded from: classes.dex */
    static class C2769a extends AbstractC2838f {
        C2769a() {
        }

        @Override // p063c.p118i.p187c.p190y.AbstractC2838f
        /* renamed from: a */
        public void mo15937a(C2768a c2768a) {
            int i;
            if (c2768a instanceof C2866e) {
                ((C2866e) c2768a).m15883k0();
                return;
            }
            int i2 = c2768a.f12168i;
            if (i2 == 0) {
                i2 = c2768a.m16089C();
            }
            if (i2 == 13) {
                i = 9;
            } else if (i2 == 12) {
                i = 8;
            } else if (i2 != 14) {
                throw new IllegalStateException("Expected a name but was " + c2768a.mo15890V() + c2768a.m16085K());
            } else {
                i = 10;
            }
            c2768a.f12168i = i;
        }
    }

    static {
        AbstractC2838f.f12283a = new C2769a();
    }

    public C2768a(Reader reader) {
        int[] iArr = new int[32];
        this.f12172m = iArr;
        this.f12173n = 0;
        this.f12173n = 0 + 1;
        iArr[0] = 6;
        Objects.requireNonNull(reader, "in == null");
        this.f12161b = reader;
    }

    /* renamed from: B */
    private void m16090B() {
        m16084Q(true);
        int i = this.f12164e - 1;
        this.f12164e = i;
        char[] cArr = f12160a;
        if (i + cArr.length <= this.f12165f || m16088F(cArr.length)) {
            int i2 = 0;
            while (true) {
                char[] cArr2 = f12160a;
                if (i2 >= cArr2.length) {
                    this.f12164e += cArr2.length;
                    return;
                } else if (this.f12163d[this.f12164e + i2] != cArr2[i2]) {
                    return;
                } else {
                    i2++;
                }
            }
        }
    }

    /* renamed from: F */
    private boolean m16088F(int i) {
        int i2;
        int i3;
        char[] cArr = this.f12163d;
        int i4 = this.f12167h;
        int i5 = this.f12164e;
        this.f12167h = i4 - i5;
        int i6 = this.f12165f;
        if (i6 != i5) {
            int i7 = i6 - i5;
            this.f12165f = i7;
            System.arraycopy(cArr, i5, cArr, 0, i7);
        } else {
            this.f12165f = 0;
        }
        this.f12164e = 0;
        do {
            Reader reader = this.f12161b;
            int i8 = this.f12165f;
            int read = reader.read(cArr, i8, cArr.length - i8);
            if (read == -1) {
                return false;
            }
            i2 = this.f12165f + read;
            this.f12165f = i2;
            if (this.f12166g == 0 && (i3 = this.f12167h) == 0 && i2 > 0 && cArr[0] == 65279) {
                this.f12164e++;
                this.f12167h = i3 + 1;
                i++;
                continue;
            }
        } while (i2 < i);
        return true;
    }

    /* renamed from: J */
    private boolean m16086J(char c) {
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
        m16071l();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0053, code lost:
        if (r1 != '/') goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0055, code lost:
        r7.f12164e = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0058, code lost:
        if (r4 != r2) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005a, code lost:
        r7.f12164e = r4 - 1;
        r2 = m16088F(2);
        r7.f12164e++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0067, code lost:
        if (r2 != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0069, code lost:
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006a, code lost:
        m16071l();
        r2 = r7.f12164e;
        r3 = r0[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0073, code lost:
        if (r3 == '*') goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0080, code lost:
        r7.f12164e = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008a, code lost:
        if (m16075c0("*\/") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0097, code lost:
        throw m16072g0("Unterminated comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0075, code lost:
        if (r3 == '/') goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0078, code lost:
        r7.f12164e = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0077, code lost:
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0098, code lost:
        r7.f12164e = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x009c, code lost:
        if (r1 != '#') goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x009e, code lost:
        m16071l();
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00a2, code lost:
        return r1;
     */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int m16084Q(boolean z) {
        char[] cArr = this.f12163d;
        while (true) {
            int i = this.f12164e;
            while (true) {
                int i2 = this.f12165f;
                while (true) {
                    if (i == i2) {
                        this.f12164e = i;
                        if (!m16088F(1)) {
                            if (!z) {
                                return -1;
                            }
                            throw new EOFException("End of input" + m16085K());
                        }
                        i = this.f12164e;
                        i2 = this.f12165f;
                    }
                    int i3 = i + 1;
                    char c = cArr[i];
                    if (c != '\n') {
                        if (c != ' ' && c != '\r' && c != '\t') {
                            break;
                        }
                    } else {
                        this.f12166g++;
                        this.f12167h = i3;
                    }
                    i = i3;
                }
                i = this.f12164e + 2;
            }
            m16074d0();
        }
    }

    /* renamed from: S */
    private String m16083S(char c) {
        char[] cArr = this.f12163d;
        StringBuilder sb = null;
        while (true) {
            int i = this.f12164e;
            int i2 = this.f12165f;
            while (true) {
                if (i < i2) {
                    int i3 = i + 1;
                    char c2 = cArr[i];
                    if (c2 == c) {
                        this.f12164e = i3;
                        int i4 = (i3 - i) - 1;
                        if (sb == null) {
                            return new String(cArr, i, i4);
                        }
                        sb.append(cArr, i, i4);
                        return sb.toString();
                    } else if (c2 == '\\') {
                        this.f12164e = i3;
                        int i5 = (i3 - i) - 1;
                        if (sb == null) {
                            sb = new StringBuilder(Math.max((i5 + 1) * 2, 16));
                        }
                        sb.append(cArr, i, i5);
                        sb.append(m16078Z());
                    } else {
                        if (c2 == '\n') {
                            this.f12166g++;
                            this.f12167h = i3;
                        }
                        i = i3;
                    }
                } else {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max((i - i) * 2, 16));
                    }
                    sb.append(cArr, i, i - i);
                    this.f12164e = i;
                    if (!m16088F(1)) {
                        throw m16072g0("Unterminated string");
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x004a, code lost:
        m16071l();
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008a  */
    /* renamed from: U */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m16082U() {
        String sb;
        int i = 0;
        StringBuilder sb2 = null;
        do {
            int i2 = 0;
            while (true) {
                int i3 = this.f12164e;
                if (i3 + i2 < this.f12165f) {
                    char c = this.f12163d[i3 + i2];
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
                } else if (i2 >= this.f12163d.length) {
                    if (sb2 == null) {
                        sb2 = new StringBuilder(Math.max(i2, 16));
                    }
                    sb2.append(this.f12163d, this.f12164e, i2);
                    this.f12164e += i2;
                } else if (m16088F(i2 + 1)) {
                }
            }
            i = i2;
            if (sb2 != null) {
                sb = new String(this.f12163d, this.f12164e, i);
            } else {
                sb2.append(this.f12163d, this.f12164e, i);
                sb = sb2.toString();
            }
            this.f12164e += i;
            return sb;
        } while (m16088F(1));
        if (sb2 != null) {
        }
        this.f12164e += i;
        return sb;
    }

    /* renamed from: W */
    private int m16081W() {
        int i;
        String str;
        String str2;
        char c = this.f12163d[this.f12164e];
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
            if (this.f12164e + i2 >= this.f12165f && !m16088F(i2 + 1)) {
                return 0;
            }
            char c2 = this.f12163d[this.f12164e + i2];
            if (c2 != str.charAt(i2) && c2 != str2.charAt(i2)) {
                return 0;
            }
        }
        if ((this.f12164e + length < this.f12165f || m16088F(length + 1)) && m16086J(this.f12163d[this.f12164e + length])) {
            return 0;
        }
        this.f12164e += length;
        this.f12168i = i;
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
        r18.f12169j = r11;
        r18.f12164e += r8;
        r1 = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b8, code lost:
        r18.f12168i = r1;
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
        r18.f12170k = r8;
        r1 = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0095, code lost:
        if (m16086J(r14) != false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00cb, code lost:
        return 0;
     */
    /* renamed from: X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int m16080X() {
        char[] cArr = this.f12163d;
        int i = this.f12164e;
        int i2 = this.f12165f;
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
                if (!m16088F(i4 + 1)) {
                    break;
                }
                i = this.f12164e;
                i2 = this.f12165f;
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

    /* renamed from: Y */
    private void m16079Y(int i) {
        int i2 = this.f12173n;
        int[] iArr = this.f12172m;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[i2 * 2];
            int[] iArr3 = new int[i2 * 2];
            String[] strArr = new String[i2 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            System.arraycopy(this.f12175p, 0, iArr3, 0, this.f12173n);
            System.arraycopy(this.f12174o, 0, strArr, 0, this.f12173n);
            this.f12172m = iArr2;
            this.f12175p = iArr3;
            this.f12174o = strArr;
        }
        int[] iArr4 = this.f12172m;
        int i3 = this.f12173n;
        this.f12173n = i3 + 1;
        iArr4[i3] = i;
    }

    /* renamed from: Z */
    private char m16078Z() {
        int i;
        int i2;
        if (this.f12164e != this.f12165f || m16088F(1)) {
            char[] cArr = this.f12163d;
            int i3 = this.f12164e;
            int i4 = i3 + 1;
            this.f12164e = i4;
            char c = cArr[i3];
            if (c == '\n') {
                this.f12166g++;
                this.f12167h = i4;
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
                    throw m16072g0("Invalid escape sequence");
                }
                if (i4 + 4 > this.f12165f && !m16088F(4)) {
                    throw m16072g0("Unterminated escape sequence");
                }
                char c2 = 0;
                int i5 = this.f12164e;
                int i6 = i5 + 4;
                while (i5 < i6) {
                    char c3 = this.f12163d[i5];
                    char c4 = (char) (c2 << 4);
                    if (c3 < '0' || c3 > '9') {
                        if (c3 >= 'a' && c3 <= 'f') {
                            i = c3 - 'a';
                        } else if (c3 < 'A' || c3 > 'F') {
                            throw new NumberFormatException("\\u" + new String(this.f12163d, this.f12164e, 4));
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
                this.f12164e += 4;
                return c2;
            }
            return c;
        }
        throw m16072g0("Unterminated escape sequence");
    }

    /* renamed from: b0 */
    private void m16076b0(char c) {
        char[] cArr = this.f12163d;
        while (true) {
            int i = this.f12164e;
            int i2 = this.f12165f;
            while (true) {
                if (i < i2) {
                    int i3 = i + 1;
                    char c2 = cArr[i];
                    if (c2 == c) {
                        this.f12164e = i3;
                        return;
                    } else if (c2 == '\\') {
                        this.f12164e = i3;
                        m16078Z();
                        break;
                    } else {
                        if (c2 == '\n') {
                            this.f12166g++;
                            this.f12167h = i3;
                        }
                        i = i3;
                    }
                } else {
                    this.f12164e = i;
                    if (!m16088F(1)) {
                        throw m16072g0("Unterminated string");
                    }
                }
            }
        }
    }

    /* renamed from: c0 */
    private boolean m16075c0(String str) {
        int length = str.length();
        while (true) {
            if (this.f12164e + length <= this.f12165f || m16088F(length)) {
                char[] cArr = this.f12163d;
                int i = this.f12164e;
                if (cArr[i] != '\n') {
                    for (int i2 = 0; i2 < length; i2++) {
                        if (this.f12163d[this.f12164e + i2] != str.charAt(i2)) {
                            break;
                        }
                    }
                    return true;
                }
                this.f12166g++;
                this.f12167h = i + 1;
                this.f12164e++;
            } else {
                return false;
            }
        }
    }

    /* renamed from: d0 */
    private void m16074d0() {
        char c;
        do {
            if (this.f12164e >= this.f12165f && !m16088F(1)) {
                return;
            }
            char[] cArr = this.f12163d;
            int i = this.f12164e;
            int i2 = i + 1;
            this.f12164e = i2;
            c = cArr[i];
            if (c == '\n') {
                this.f12166g++;
                this.f12167h = i2;
                return;
            }
        } while (c != '\r');
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0048, code lost:
        m16071l();
     */
    /* renamed from: e0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m16073e0() {
        do {
            int i = 0;
            while (true) {
                int i2 = this.f12164e;
                if (i2 + i < this.f12165f) {
                    char c = this.f12163d[i2 + i];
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
                    this.f12164e = i2 + i;
                }
            }
            this.f12164e += i;
            return;
        } while (m16088F(1));
    }

    /* renamed from: g0 */
    private IOException m16072g0(String str) {
        throw new C2772d(str + m16085K());
    }

    /* renamed from: l */
    private void m16071l() {
        if (this.f12162c) {
            return;
        }
        throw m16072g0("Use JsonReader.setLenient(true) to accept malformed JSON");
    }

    /* renamed from: C */
    int m16089C() {
        int i;
        int m16084Q;
        int[] iArr = this.f12172m;
        int i2 = this.f12173n;
        int i3 = iArr[i2 - 1];
        if (i3 == 1) {
            iArr[i2 - 1] = 2;
        } else if (i3 != 2) {
            if (i3 == 3 || i3 == 5) {
                iArr[i2 - 1] = 4;
                if (i3 == 5 && (m16084Q = m16084Q(true)) != 44) {
                    if (m16084Q != 59) {
                        if (m16084Q != 125) {
                            throw m16072g0("Unterminated object");
                        }
                        this.f12168i = 2;
                        return 2;
                    }
                    m16071l();
                }
                int m16084Q2 = m16084Q(true);
                if (m16084Q2 == 34) {
                    i = 13;
                } else if (m16084Q2 == 39) {
                    m16071l();
                    i = 12;
                } else if (m16084Q2 == 125) {
                    if (i3 == 5) {
                        throw m16072g0("Expected name");
                    }
                    this.f12168i = 2;
                    return 2;
                } else {
                    m16071l();
                    this.f12164e--;
                    if (!m16086J((char) m16084Q2)) {
                        throw m16072g0("Expected name");
                    }
                    i = 14;
                }
            } else if (i3 == 4) {
                iArr[i2 - 1] = 5;
                int m16084Q3 = m16084Q(true);
                if (m16084Q3 != 58) {
                    if (m16084Q3 != 61) {
                        throw m16072g0("Expected ':'");
                    }
                    m16071l();
                    if (this.f12164e < this.f12165f || m16088F(1)) {
                        char[] cArr = this.f12163d;
                        int i4 = this.f12164e;
                        if (cArr[i4] == '>') {
                            this.f12164e = i4 + 1;
                        }
                    }
                }
            } else if (i3 == 6) {
                if (this.f12162c) {
                    m16090B();
                }
                this.f12172m[this.f12173n - 1] = 7;
            } else if (i3 == 7) {
                if (m16084Q(false) == -1) {
                    i = 17;
                } else {
                    m16071l();
                    this.f12164e--;
                }
            } else if (i3 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
            this.f12168i = i;
            return i;
        } else {
            int m16084Q4 = m16084Q(true);
            if (m16084Q4 != 44) {
                if (m16084Q4 != 59) {
                    if (m16084Q4 != 93) {
                        throw m16072g0("Unterminated array");
                    }
                    this.f12168i = 4;
                    return 4;
                }
                m16071l();
            }
        }
        int m16084Q5 = m16084Q(true);
        if (m16084Q5 != 34) {
            if (m16084Q5 == 39) {
                m16071l();
                this.f12168i = 8;
                return 8;
            }
            if (m16084Q5 != 44 && m16084Q5 != 59) {
                if (m16084Q5 == 91) {
                    this.f12168i = 3;
                    return 3;
                } else if (m16084Q5 != 93) {
                    if (m16084Q5 == 123) {
                        this.f12168i = 1;
                        return 1;
                    }
                    this.f12164e--;
                    int m16081W = m16081W();
                    if (m16081W != 0) {
                        return m16081W;
                    }
                    int m16080X = m16080X();
                    if (m16080X != 0) {
                        return m16080X;
                    }
                    if (!m16086J(this.f12163d[this.f12164e])) {
                        throw m16072g0("Expected value");
                    }
                    m16071l();
                    i = 10;
                } else if (i3 == 1) {
                    this.f12168i = 4;
                    return 4;
                }
            }
            if (i3 != 1 && i3 != 2) {
                throw m16072g0("Unexpected value");
            }
            m16071l();
            this.f12164e--;
            this.f12168i = 7;
            return 7;
        }
        i = 9;
        this.f12168i = i;
        return i;
    }

    /* renamed from: D */
    public void mo15902D() {
        int i = this.f12168i;
        if (i == 0) {
            i = m16089C();
        }
        if (i != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + mo15890V() + m16085K());
        }
        int i2 = this.f12173n - 1;
        this.f12173n = i2;
        int[] iArr = this.f12175p;
        int i3 = i2 - 1;
        iArr[i3] = iArr[i3] + 1;
        this.f12168i = 0;
    }

    /* renamed from: E */
    public void mo15901E() {
        int i = this.f12168i;
        if (i == 0) {
            i = m16089C();
        }
        if (i != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + mo15890V() + m16085K());
        }
        int i2 = this.f12173n - 1;
        this.f12173n = i2;
        this.f12174o[i2] = null;
        int[] iArr = this.f12175p;
        int i3 = i2 - 1;
        iArr[i3] = iArr[i3] + 1;
        this.f12168i = 0;
    }

    /* renamed from: G */
    public String mo15900G() {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i = this.f12173n;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.f12172m[i2];
            if (i3 == 1 || i3 == 2) {
                sb.append('[');
                sb.append(this.f12175p[i2]);
                sb.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append('.');
                String[] strArr = this.f12174o;
                if (strArr[i2] != null) {
                    sb.append(strArr[i2]);
                }
            }
        }
        return sb.toString();
    }

    /* renamed from: H */
    public boolean mo15899H() {
        int i = this.f12168i;
        if (i == 0) {
            i = m16089C();
        }
        return (i == 2 || i == 4) ? false : true;
    }

    /* renamed from: I */
    public final boolean m16087I() {
        return this.f12162c;
    }

    /* renamed from: K */
    String m16085K() {
        return " at line " + (this.f12166g + 1) + " column " + ((this.f12164e - this.f12167h) + 1) + " path " + mo15900G();
    }

    /* renamed from: L */
    public boolean mo15897L() {
        int i = this.f12168i;
        if (i == 0) {
            i = m16089C();
        }
        if (i == 5) {
            this.f12168i = 0;
            int[] iArr = this.f12175p;
            int i2 = this.f12173n - 1;
            iArr[i2] = iArr[i2] + 1;
            return true;
        } else if (i == 6) {
            this.f12168i = 0;
            int[] iArr2 = this.f12175p;
            int i3 = this.f12173n - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return false;
        } else {
            throw new IllegalStateException("Expected a boolean but was " + mo15890V() + m16085K());
        }
    }

    /* renamed from: M */
    public double mo15896M() {
        String m16083S;
        int i = this.f12168i;
        if (i == 0) {
            i = m16089C();
        }
        if (i == 15) {
            this.f12168i = 0;
            int[] iArr = this.f12175p;
            int i2 = this.f12173n - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.f12169j;
        }
        if (i == 16) {
            this.f12171l = new String(this.f12163d, this.f12164e, this.f12170k);
            this.f12164e += this.f12170k;
        } else {
            if (i == 8 || i == 9) {
                m16083S = m16083S(i == 8 ? '\'' : '\"');
            } else if (i == 10) {
                m16083S = m16082U();
            } else if (i != 11) {
                throw new IllegalStateException("Expected a double but was " + mo15890V() + m16085K());
            }
            this.f12171l = m16083S;
        }
        this.f12168i = 11;
        double parseDouble = Double.parseDouble(this.f12171l);
        if (!this.f12162c && (Double.isNaN(parseDouble) || Double.isInfinite(parseDouble))) {
            throw new C2772d("JSON forbids NaN and infinities: " + parseDouble + m16085K());
        }
        this.f12171l = null;
        this.f12168i = 0;
        int[] iArr2 = this.f12175p;
        int i3 = this.f12173n - 1;
        iArr2[i3] = iArr2[i3] + 1;
        return parseDouble;
    }

    /* renamed from: N */
    public int mo15895N() {
        String m16083S;
        int i = this.f12168i;
        if (i == 0) {
            i = m16089C();
        }
        if (i == 15) {
            long j = this.f12169j;
            int i2 = (int) j;
            if (j == i2) {
                this.f12168i = 0;
                int[] iArr = this.f12175p;
                int i3 = this.f12173n - 1;
                iArr[i3] = iArr[i3] + 1;
                return i2;
            }
            throw new NumberFormatException("Expected an int but was " + this.f12169j + m16085K());
        }
        if (i == 16) {
            this.f12171l = new String(this.f12163d, this.f12164e, this.f12170k);
            this.f12164e += this.f12170k;
        } else if (i != 8 && i != 9 && i != 10) {
            throw new IllegalStateException("Expected an int but was " + mo15890V() + m16085K());
        } else {
            if (i == 10) {
                m16083S = m16082U();
            } else {
                m16083S = m16083S(i == 8 ? '\'' : '\"');
            }
            this.f12171l = m16083S;
            try {
                int parseInt = Integer.parseInt(this.f12171l);
                this.f12168i = 0;
                int[] iArr2 = this.f12175p;
                int i4 = this.f12173n - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        }
        this.f12168i = 11;
        double parseDouble = Double.parseDouble(this.f12171l);
        int i5 = (int) parseDouble;
        if (i5 != parseDouble) {
            throw new NumberFormatException("Expected an int but was " + this.f12171l + m16085K());
        }
        this.f12171l = null;
        this.f12168i = 0;
        int[] iArr3 = this.f12175p;
        int i6 = this.f12173n - 1;
        iArr3[i6] = iArr3[i6] + 1;
        return i5;
    }

    /* renamed from: O */
    public long mo15894O() {
        String m16083S;
        int i = this.f12168i;
        if (i == 0) {
            i = m16089C();
        }
        if (i == 15) {
            this.f12168i = 0;
            int[] iArr = this.f12175p;
            int i2 = this.f12173n - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.f12169j;
        }
        if (i == 16) {
            this.f12171l = new String(this.f12163d, this.f12164e, this.f12170k);
            this.f12164e += this.f12170k;
        } else if (i != 8 && i != 9 && i != 10) {
            throw new IllegalStateException("Expected a long but was " + mo15890V() + m16085K());
        } else {
            if (i == 10) {
                m16083S = m16082U();
            } else {
                m16083S = m16083S(i == 8 ? '\'' : '\"');
            }
            this.f12171l = m16083S;
            try {
                long parseLong = Long.parseLong(this.f12171l);
                this.f12168i = 0;
                int[] iArr2 = this.f12175p;
                int i3 = this.f12173n - 1;
                iArr2[i3] = iArr2[i3] + 1;
                return parseLong;
            } catch (NumberFormatException unused) {
            }
        }
        this.f12168i = 11;
        double parseDouble = Double.parseDouble(this.f12171l);
        long j = (long) parseDouble;
        if (j != parseDouble) {
            throw new NumberFormatException("Expected a long but was " + this.f12171l + m16085K());
        }
        this.f12171l = null;
        this.f12168i = 0;
        int[] iArr3 = this.f12175p;
        int i4 = this.f12173n - 1;
        iArr3[i4] = iArr3[i4] + 1;
        return j;
    }

    /* renamed from: P */
    public String mo15893P() {
        char c;
        String m16083S;
        int i = this.f12168i;
        if (i == 0) {
            i = m16089C();
        }
        if (i == 14) {
            m16083S = m16082U();
        } else {
            if (i == 12) {
                c = '\'';
            } else if (i != 13) {
                throw new IllegalStateException("Expected a name but was " + mo15890V() + m16085K());
            } else {
                c = '\"';
            }
            m16083S = m16083S(c);
        }
        this.f12168i = 0;
        this.f12174o[this.f12173n - 1] = m16083S;
        return m16083S;
    }

    /* renamed from: R */
    public void mo15892R() {
        int i = this.f12168i;
        if (i == 0) {
            i = m16089C();
        }
        if (i == 7) {
            this.f12168i = 0;
            int[] iArr = this.f12175p;
            int i2 = this.f12173n - 1;
            iArr[i2] = iArr[i2] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + mo15890V() + m16085K());
    }

    /* renamed from: T */
    public String mo15891T() {
        String str;
        char c;
        int i = this.f12168i;
        if (i == 0) {
            i = m16089C();
        }
        if (i == 10) {
            str = m16082U();
        } else {
            if (i == 8) {
                c = '\'';
            } else if (i == 9) {
                c = '\"';
            } else if (i == 11) {
                str = this.f12171l;
                this.f12171l = null;
            } else if (i == 15) {
                str = Long.toString(this.f12169j);
            } else if (i != 16) {
                throw new IllegalStateException("Expected a string but was " + mo15890V() + m16085K());
            } else {
                str = new String(this.f12163d, this.f12164e, this.f12170k);
                this.f12164e += this.f12170k;
            }
            str = m16083S(c);
        }
        this.f12168i = 0;
        int[] iArr = this.f12175p;
        int i2 = this.f12173n - 1;
        iArr[i2] = iArr[i2] + 1;
        return str;
    }

    /* renamed from: V */
    public EnumC2770b mo15890V() {
        int i = this.f12168i;
        if (i == 0) {
            i = m16089C();
        }
        switch (i) {
            case 1:
                return EnumC2770b.BEGIN_OBJECT;
            case 2:
                return EnumC2770b.END_OBJECT;
            case 3:
                return EnumC2770b.BEGIN_ARRAY;
            case 4:
                return EnumC2770b.END_ARRAY;
            case 5:
            case 6:
                return EnumC2770b.BOOLEAN;
            case 7:
                return EnumC2770b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return EnumC2770b.STRING;
            case 12:
            case 13:
            case 14:
                return EnumC2770b.NAME;
            case 15:
            case 16:
                return EnumC2770b.NUMBER;
            case 17:
                return EnumC2770b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    /* renamed from: a0 */
    public final void m16077a0(boolean z) {
        this.f12162c = z;
    }

    /* renamed from: b */
    public void mo15889b() {
        int i = this.f12168i;
        if (i == 0) {
            i = m16089C();
        }
        if (i == 3) {
            m16079Y(1);
            this.f12175p[this.f12173n - 1] = 0;
            this.f12168i = 0;
            return;
        }
        throw new IllegalStateException("Expected BEGIN_ARRAY but was " + mo15890V() + m16085K());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f12168i = 0;
        this.f12172m[0] = 8;
        this.f12173n = 1;
        this.f12161b.close();
    }

    /* renamed from: d */
    public void mo15888d() {
        int i = this.f12168i;
        if (i == 0) {
            i = m16089C();
        }
        if (i == 1) {
            m16079Y(3);
            this.f12168i = 0;
            return;
        }
        throw new IllegalStateException("Expected BEGIN_OBJECT but was " + mo15890V() + m16085K());
    }

    /* renamed from: f0 */
    public void mo15887f0() {
        char c;
        int i = 0;
        do {
            int i2 = this.f12168i;
            if (i2 == 0) {
                i2 = m16089C();
            }
            if (i2 == 3) {
                m16079Y(1);
            } else if (i2 == 1) {
                m16079Y(3);
            } else {
                if (i2 == 4 || i2 == 2) {
                    this.f12173n--;
                    i--;
                } else if (i2 == 14 || i2 == 10) {
                    m16073e0();
                } else {
                    if (i2 == 8 || i2 == 12) {
                        c = '\'';
                    } else if (i2 == 9 || i2 == 13) {
                        c = '\"';
                    } else if (i2 == 16) {
                        this.f12164e += this.f12170k;
                    }
                    m16076b0(c);
                }
                this.f12168i = 0;
            }
            i++;
            this.f12168i = 0;
        } while (i != 0);
        int[] iArr = this.f12175p;
        int i3 = this.f12173n;
        int i4 = i3 - 1;
        iArr[i4] = iArr[i4] + 1;
        this.f12174o[i3 - 1] = "null";
    }

    public String toString() {
        return getClass().getSimpleName() + m16085K();
    }
}
