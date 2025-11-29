package b.b.b.y;

import b.b.b.w.p;
import com.junge.algorithmAide.db.DaoMaster;
import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;

/* loaded from: classes.dex */
public class a implements Closeable {
    public static final char[] q = ")]}'\n".toCharArray();

    /* renamed from: b  reason: collision with root package name */
    public final Reader f2547b;
    public long j;
    public int k;
    public String l;
    public int[] m;
    public int n;

    /* renamed from: c  reason: collision with root package name */
    public boolean f2548c = false;

    /* renamed from: d  reason: collision with root package name */
    public final char[] f2549d = new char[1024];

    /* renamed from: e  reason: collision with root package name */
    public int f2550e = 0;

    /* renamed from: f  reason: collision with root package name */
    public int f2551f = 0;

    /* renamed from: g  reason: collision with root package name */
    public int f2552g = 0;
    public int h = 0;
    public int i = 0;
    public String[] o = new String[32];
    public int[] p = new int[32];

    /* renamed from: b.b.b.y.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0053a extends p {
    }

    static {
        p.f2458a = new C0053a();
    }

    public a(Reader reader) {
        int[] iArr = new int[32];
        this.m = iArr;
        this.n = 0;
        this.n = 0 + 1;
        iArr[0] = 6;
        if (reader != null) {
            this.f2547b = reader;
            return;
        }
        throw new NullPointerException("in == null");
    }

    public final void A() {
        if (!this.f2548c) {
            Z("Use JsonReader.setLenient(true) to accept malformed JSON");
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:147:0x0205, code lost:
        if (I(r6) != false) goto L_0x018a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0207, code lost:
        if (r9 != 2) goto L_0x0223;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0209, code lost:
        if (r15 == false) goto L_0x0223;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x020f, code lost:
        if (r10 != Long.MIN_VALUE) goto L_0x0213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0211, code lost:
        if (r16 == false) goto L_0x0223;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0213, code lost:
        if (r16 == false) goto L_0x0216;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0216, code lost:
        r10 = -r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0217, code lost:
        r19.j = r10;
        r19.f2550e += r13;
        r6 = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0223, code lost:
        if (r9 == 2) goto L_0x022b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0226, code lost:
        if (r9 == 4) goto L_0x022b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0229, code lost:
        if (r9 != 7) goto L_0x018a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x022b, code lost:
        r19.k = r13;
        r6 = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0231, code lost:
        r19.i = r6;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0174 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0258 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0259  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int B() {
        /*
            Method dump skipped, instructions count: 772
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b.b.b.y.a.B():int");
    }

    public void C() {
        int i = this.i;
        if (i == 0) {
            i = B();
        }
        if (i == 4) {
            int i2 = this.n - 1;
            this.n = i2;
            int[] iArr = this.p;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
            this.i = 0;
            return;
        }
        StringBuilder i4 = b.a.a.a.a.i("Expected END_ARRAY but was ");
        i4.append(T());
        i4.append(" at line ");
        i4.append(this.f2552g + 1);
        i4.append(" column ");
        i4.append(F());
        i4.append(" path ");
        i4.append(G());
        throw new IllegalStateException(i4.toString());
    }

    public void D() {
        int i = this.i;
        if (i == 0) {
            i = B();
        }
        if (i == 2) {
            int i2 = this.n - 1;
            this.n = i2;
            this.o[i2] = null;
            int[] iArr = this.p;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
            this.i = 0;
            return;
        }
        StringBuilder i4 = b.a.a.a.a.i("Expected END_OBJECT but was ");
        i4.append(T());
        i4.append(" at line ");
        i4.append(this.f2552g + 1);
        i4.append(" column ");
        i4.append(F());
        i4.append(" path ");
        i4.append(G());
        throw new IllegalStateException(i4.toString());
    }

    public final boolean E(int i) {
        int i2;
        int i3;
        char[] cArr = this.f2549d;
        int i4 = this.h;
        int i5 = this.f2550e;
        this.h = i4 - i5;
        int i6 = this.f2551f;
        if (i6 != i5) {
            int i7 = i6 - i5;
            this.f2551f = i7;
            System.arraycopy(cArr, i5, cArr, 0, i7);
        } else {
            this.f2551f = 0;
        }
        this.f2550e = 0;
        do {
            Reader reader = this.f2547b;
            int i8 = this.f2551f;
            int read = reader.read(cArr, i8, cArr.length - i8);
            if (read == -1) {
                return false;
            }
            i2 = this.f2551f + read;
            this.f2551f = i2;
            if (this.f2552g == 0 && (i3 = this.h) == 0 && i2 > 0 && cArr[0] == 65279) {
                this.f2550e++;
                this.h = i3 + 1;
                i++;
                continue;
            }
        } while (i2 < i);
        return true;
    }

    public int F() {
        return (this.f2550e - this.h) + 1;
    }

    public String G() {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i = this.n;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.m[i2];
            if (i3 == 1 || i3 == 2) {
                sb.append('[');
                sb.append(this.p[i2]);
                sb.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append('.');
                String[] strArr = this.o;
                if (strArr[i2] != null) {
                    sb.append(strArr[i2]);
                }
            }
        }
        return sb.toString();
    }

    public boolean H() {
        int i = this.i;
        if (i == 0) {
            i = B();
        }
        return (i == 2 || i == 4) ? false : true;
    }

    public final boolean I(char c2) {
        if (c2 == '\t' || c2 == '\n' || c2 == '\f' || c2 == '\r' || c2 == ' ') {
            return false;
        }
        if (c2 != '#') {
            if (c2 == ',') {
                return false;
            }
            if (!(c2 == '/' || c2 == '=')) {
                if (c2 == '{' || c2 == '}' || c2 == ':') {
                    return false;
                }
                if (c2 != ';') {
                    switch (c2) {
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
        A();
        return false;
    }

    public boolean J() {
        int i = this.i;
        if (i == 0) {
            i = B();
        }
        if (i == 5) {
            this.i = 0;
            int[] iArr = this.p;
            int i2 = this.n - 1;
            iArr[i2] = iArr[i2] + 1;
            return true;
        } else if (i == 6) {
            this.i = 0;
            int[] iArr2 = this.p;
            int i3 = this.n - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return false;
        } else {
            StringBuilder i4 = b.a.a.a.a.i("Expected a boolean but was ");
            i4.append(T());
            i4.append(" at line ");
            i4.append(this.f2552g + 1);
            i4.append(" column ");
            i4.append(F());
            i4.append(" path ");
            i4.append(G());
            throw new IllegalStateException(i4.toString());
        }
    }

    public double K() {
        String str;
        int i = this.i;
        if (i == 0) {
            i = B();
        }
        if (i == 15) {
            this.i = 0;
            int[] iArr = this.p;
            int i2 = this.n - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.j;
        }
        if (i == 16) {
            this.l = new String(this.f2549d, this.f2550e, this.k);
            this.f2550e += this.k;
        } else {
            if (i == 8 || i == 9) {
                str = Q(i == 8 ? '\'' : '\"');
            } else if (i == 10) {
                str = S();
            } else if (i != 11) {
                StringBuilder i3 = b.a.a.a.a.i("Expected a double but was ");
                i3.append(T());
                i3.append(" at line ");
                i3.append(this.f2552g + 1);
                i3.append(" column ");
                i3.append(F());
                i3.append(" path ");
                i3.append(G());
                throw new IllegalStateException(i3.toString());
            }
            this.l = str;
        }
        this.i = 11;
        double parseDouble = Double.parseDouble(this.l);
        if (this.f2548c || (!Double.isNaN(parseDouble) && !Double.isInfinite(parseDouble))) {
            this.l = null;
            this.i = 0;
            int[] iArr2 = this.p;
            int i4 = this.n - 1;
            iArr2[i4] = iArr2[i4] + 1;
            return parseDouble;
        }
        throw new d("JSON forbids NaN and infinities: " + parseDouble + " at line " + (this.f2552g + 1) + " column " + F() + " path " + G());
    }

    public int L() {
        int i = this.i;
        if (i == 0) {
            i = B();
        }
        if (i == 15) {
            long j = this.j;
            int i2 = (int) j;
            if (j == i2) {
                this.i = 0;
                int[] iArr = this.p;
                int i3 = this.n - 1;
                iArr[i3] = iArr[i3] + 1;
                return i2;
            }
            StringBuilder i4 = b.a.a.a.a.i("Expected an int but was ");
            i4.append(this.j);
            i4.append(" at line ");
            i4.append(this.f2552g + 1);
            i4.append(" column ");
            i4.append(F());
            i4.append(" path ");
            i4.append(G());
            throw new NumberFormatException(i4.toString());
        }
        if (i == 16) {
            this.l = new String(this.f2549d, this.f2550e, this.k);
            this.f2550e += this.k;
        } else if (i == 8 || i == 9) {
            String Q = Q(i == 8 ? '\'' : '\"');
            this.l = Q;
            try {
                int parseInt = Integer.parseInt(Q);
                this.i = 0;
                int[] iArr2 = this.p;
                int i5 = this.n - 1;
                iArr2[i5] = iArr2[i5] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        } else {
            StringBuilder i6 = b.a.a.a.a.i("Expected an int but was ");
            i6.append(T());
            i6.append(" at line ");
            i6.append(this.f2552g + 1);
            i6.append(" column ");
            i6.append(F());
            i6.append(" path ");
            i6.append(G());
            throw new IllegalStateException(i6.toString());
        }
        this.i = 11;
        double parseDouble = Double.parseDouble(this.l);
        int i7 = (int) parseDouble;
        if (i7 == parseDouble) {
            this.l = null;
            this.i = 0;
            int[] iArr3 = this.p;
            int i8 = this.n - 1;
            iArr3[i8] = iArr3[i8] + 1;
            return i7;
        }
        StringBuilder i9 = b.a.a.a.a.i("Expected an int but was ");
        i9.append(this.l);
        i9.append(" at line ");
        i9.append(this.f2552g + 1);
        i9.append(" column ");
        i9.append(F());
        i9.append(" path ");
        i9.append(G());
        throw new NumberFormatException(i9.toString());
    }

    public long M() {
        int i = this.i;
        if (i == 0) {
            i = B();
        }
        if (i == 15) {
            this.i = 0;
            int[] iArr = this.p;
            int i2 = this.n - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.j;
        }
        if (i == 16) {
            this.l = new String(this.f2549d, this.f2550e, this.k);
            this.f2550e += this.k;
        } else if (i == 8 || i == 9) {
            String Q = Q(i == 8 ? '\'' : '\"');
            this.l = Q;
            try {
                long parseLong = Long.parseLong(Q);
                this.i = 0;
                int[] iArr2 = this.p;
                int i3 = this.n - 1;
                iArr2[i3] = iArr2[i3] + 1;
                return parseLong;
            } catch (NumberFormatException unused) {
            }
        } else {
            StringBuilder i4 = b.a.a.a.a.i("Expected a long but was ");
            i4.append(T());
            i4.append(" at line ");
            i4.append(this.f2552g + 1);
            i4.append(" column ");
            i4.append(F());
            i4.append(" path ");
            i4.append(G());
            throw new IllegalStateException(i4.toString());
        }
        this.i = 11;
        double parseDouble = Double.parseDouble(this.l);
        long j = (long) parseDouble;
        if (j == parseDouble) {
            this.l = null;
            this.i = 0;
            int[] iArr3 = this.p;
            int i5 = this.n - 1;
            iArr3[i5] = iArr3[i5] + 1;
            return j;
        }
        StringBuilder i6 = b.a.a.a.a.i("Expected a long but was ");
        i6.append(this.l);
        i6.append(" at line ");
        i6.append(this.f2552g + 1);
        i6.append(" column ");
        i6.append(F());
        i6.append(" path ");
        i6.append(G());
        throw new NumberFormatException(i6.toString());
    }

    public String N() {
        String str;
        char c2;
        int i = this.i;
        if (i == 0) {
            i = B();
        }
        if (i == 14) {
            str = S();
        } else {
            if (i == 12) {
                c2 = '\'';
            } else if (i == 13) {
                c2 = '\"';
            } else {
                StringBuilder i2 = b.a.a.a.a.i("Expected a name but was ");
                i2.append(T());
                i2.append(" at line ");
                i2.append(this.f2552g + 1);
                i2.append(" column ");
                i2.append(F());
                i2.append(" path ");
                i2.append(G());
                throw new IllegalStateException(i2.toString());
            }
            str = Q(c2);
        }
        this.i = 0;
        this.o[this.n - 1] = str;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005c, code lost:
        if (r1 != '/') goto L_0x00d5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005e, code lost:
        r9.f2550e = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0061, code lost:
        if (r4 != r2) goto L_0x0073;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0063, code lost:
        r9.f2550e = r4 - 1;
        r2 = E(2);
        r9.f2550e++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0070, code lost:
        if (r2 != false) goto L_0x0073;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0072, code lost:
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0073, code lost:
        A();
        r2 = r9.f2550e;
        r4 = r0[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007c, code lost:
        if (r4 == '*') goto L_0x0086;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007e, code lost:
        if (r4 == '/') goto L_0x0081;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0080, code lost:
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0081, code lost:
        r9.f2550e = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0086, code lost:
        r9.f2550e = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008a, code lost:
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0090, code lost:
        if ((r9.f2550e + 2) <= r9.f2551f) goto L_0x009b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0096, code lost:
        if (E(2) == false) goto L_0x0099;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0099, code lost:
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009b, code lost:
        r1 = r9.f2549d;
        r2 = r9.f2550e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a1, code lost:
        if (r1[r2] != '\n') goto L_0x00ad;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a3, code lost:
        r9.f2552g++;
        r9.h = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ad, code lost:
        if (r4 >= 2) goto L_0x00c7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00bc, code lost:
        if (r9.f2549d[r9.f2550e + r4] == "*\/".charAt(r4)) goto L_0x00c4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00be, code lost:
        r9.f2550e++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c4, code lost:
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c7, code lost:
        if (r3 == false) goto L_0x00ce;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ce, code lost:
        Z("Unterminated comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d4, code lost:
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00d5, code lost:
        r9.f2550e = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d9, code lost:
        if (r1 != '#') goto L_0x00e3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00db, code lost:
        A();
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e3, code lost:
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int O(boolean r10) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b.b.b.y.a.O(boolean):int");
    }

    public void P() {
        int i = this.i;
        if (i == 0) {
            i = B();
        }
        if (i == 7) {
            this.i = 0;
            int[] iArr = this.p;
            int i2 = this.n - 1;
            iArr[i2] = iArr[i2] + 1;
            return;
        }
        StringBuilder i3 = b.a.a.a.a.i("Expected null but was ");
        i3.append(T());
        i3.append(" at line ");
        i3.append(this.f2552g + 1);
        i3.append(" column ");
        i3.append(F());
        i3.append(" path ");
        i3.append(G());
        throw new IllegalStateException(i3.toString());
    }

    public final String Q(char c2) {
        char[] cArr = this.f2549d;
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i = this.f2550e;
            int i2 = this.f2551f;
            while (true) {
                if (i < i2) {
                    int i3 = i + 1;
                    char c3 = cArr[i];
                    if (c3 == c2) {
                        this.f2550e = i3;
                        sb.append(cArr, i, (i3 - i) - 1);
                        return sb.toString();
                    } else if (c3 == '\\') {
                        this.f2550e = i3;
                        sb.append(cArr, i, (i3 - i) - 1);
                        sb.append(V());
                        break;
                    } else {
                        if (c3 == '\n') {
                            this.f2552g++;
                            this.h = i3;
                        }
                        i = i3;
                    }
                } else {
                    sb.append(cArr, i, i - i);
                    this.f2550e = i;
                    if (!E(1)) {
                        Z("Unterminated string");
                        throw null;
                    }
                }
            }
        }
    }

    public String R() {
        String str;
        char c2;
        int i = this.i;
        if (i == 0) {
            i = B();
        }
        if (i == 10) {
            str = S();
        } else {
            if (i == 8) {
                c2 = '\'';
            } else if (i == 9) {
                c2 = '\"';
            } else if (i == 11) {
                str = this.l;
                this.l = null;
            } else if (i == 15) {
                str = Long.toString(this.j);
            } else if (i == 16) {
                str = new String(this.f2549d, this.f2550e, this.k);
                this.f2550e += this.k;
            } else {
                StringBuilder i2 = b.a.a.a.a.i("Expected a string but was ");
                i2.append(T());
                i2.append(" at line ");
                i2.append(this.f2552g + 1);
                i2.append(" column ");
                i2.append(F());
                i2.append(" path ");
                i2.append(G());
                throw new IllegalStateException(i2.toString());
            }
            str = Q(c2);
        }
        this.i = 0;
        int[] iArr = this.p;
        int i3 = this.n - 1;
        iArr[i3] = iArr[i3] + 1;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x004a, code lost:
        A();
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String S() {
        /*
            r6 = this;
            r0 = 0
            r1 = 0
        L_0x0002:
            r2 = 0
        L_0x0003:
            int r3 = r6.f2550e
            int r4 = r3 + r2
            int r5 = r6.f2551f
            if (r4 >= r5) goto L_0x004e
            char[] r4 = r6.f2549d
            int r3 = r3 + r2
            char r3 = r4[r3]
            r4 = 9
            if (r3 == r4) goto L_0x005c
            r4 = 10
            if (r3 == r4) goto L_0x005c
            r4 = 12
            if (r3 == r4) goto L_0x005c
            r4 = 13
            if (r3 == r4) goto L_0x005c
            r4 = 32
            if (r3 == r4) goto L_0x005c
            r4 = 35
            if (r3 == r4) goto L_0x004a
            r4 = 44
            if (r3 == r4) goto L_0x005c
            r4 = 47
            if (r3 == r4) goto L_0x004a
            r4 = 61
            if (r3 == r4) goto L_0x004a
            r4 = 123(0x7b, float:1.72E-43)
            if (r3 == r4) goto L_0x005c
            r4 = 125(0x7d, float:1.75E-43)
            if (r3 == r4) goto L_0x005c
            r4 = 58
            if (r3 == r4) goto L_0x005c
            r4 = 59
            if (r3 == r4) goto L_0x004a
            switch(r3) {
                case 91: goto L_0x005c;
                case 92: goto L_0x004a;
                case 93: goto L_0x005c;
                default: goto L_0x0047;
            }
        L_0x0047:
            int r2 = r2 + 1
            goto L_0x0003
        L_0x004a:
            r6.A()
            goto L_0x005c
        L_0x004e:
            char[] r3 = r6.f2549d
            int r3 = r3.length
            if (r2 >= r3) goto L_0x005e
            int r3 = r2 + 1
            boolean r3 = r6.E(r3)
            if (r3 == 0) goto L_0x005c
            goto L_0x0003
        L_0x005c:
            r0 = r2
            goto L_0x0078
        L_0x005e:
            if (r1 != 0) goto L_0x0065
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
        L_0x0065:
            char[] r3 = r6.f2549d
            int r4 = r6.f2550e
            r1.append(r3, r4, r2)
            int r3 = r6.f2550e
            int r3 = r3 + r2
            r6.f2550e = r3
            r2 = 1
            boolean r2 = r6.E(r2)
            if (r2 != 0) goto L_0x0002
        L_0x0078:
            if (r1 != 0) goto L_0x0084
            java.lang.String r1 = new java.lang.String
            char[] r2 = r6.f2549d
            int r3 = r6.f2550e
            r1.<init>(r2, r3, r0)
            goto L_0x008f
        L_0x0084:
            char[] r2 = r6.f2549d
            int r3 = r6.f2550e
            r1.append(r2, r3, r0)
            java.lang.String r1 = r1.toString()
        L_0x008f:
            int r2 = r6.f2550e
            int r2 = r2 + r0
            r6.f2550e = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: b.b.b.y.a.S():java.lang.String");
    }

    public b T() {
        int i = this.i;
        if (i == 0) {
            i = B();
        }
        switch (i) {
            case DaoMaster.SCHEMA_VERSION /* 1 */:
                return b.BEGIN_OBJECT;
            case 2:
                return b.END_OBJECT;
            case 3:
                return b.BEGIN_ARRAY;
            case 4:
                return b.END_ARRAY;
            case 5:
            case 6:
                return b.BOOLEAN;
            case 7:
                return b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return b.STRING;
            case 12:
            case 13:
            case 14:
                return b.NAME;
            case 15:
            case 16:
                return b.NUMBER;
            case 17:
                return b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public final void U(int i) {
        int i2 = this.n;
        int[] iArr = this.m;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[i2 * 2];
            int[] iArr3 = new int[i2 * 2];
            String[] strArr = new String[i2 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            System.arraycopy(this.p, 0, iArr3, 0, this.n);
            System.arraycopy(this.o, 0, strArr, 0, this.n);
            this.m = iArr2;
            this.p = iArr3;
            this.o = strArr;
        }
        int[] iArr4 = this.m;
        int i3 = this.n;
        this.n = i3 + 1;
        iArr4[i3] = i;
    }

    public final char V() {
        int i;
        int i2;
        if (this.f2550e != this.f2551f || E(1)) {
            char[] cArr = this.f2549d;
            int i3 = this.f2550e;
            int i4 = i3 + 1;
            this.f2550e = i4;
            char c2 = cArr[i3];
            if (c2 == '\n') {
                this.f2552g++;
                this.h = i4;
            } else if (c2 == 'b') {
                return '\b';
            } else {
                if (c2 == 'f') {
                    return '\f';
                }
                if (c2 == 'n') {
                    return '\n';
                }
                if (c2 == 'r') {
                    return '\r';
                }
                if (c2 == 't') {
                    return '\t';
                }
                if (c2 == 'u') {
                    if (i4 + 4 <= this.f2551f || E(4)) {
                        char c3 = 0;
                        int i5 = this.f2550e;
                        int i6 = i5 + 4;
                        while (i5 < i6) {
                            char c4 = this.f2549d[i5];
                            char c5 = (char) (c3 << 4);
                            if (c4 < '0' || c4 > '9') {
                                if (c4 >= 'a' && c4 <= 'f') {
                                    i2 = c4 - 'a';
                                } else if (c4 < 'A' || c4 > 'F') {
                                    StringBuilder i7 = b.a.a.a.a.i("\\u");
                                    i7.append(new String(this.f2549d, this.f2550e, 4));
                                    throw new NumberFormatException(i7.toString());
                                } else {
                                    i2 = c4 - 'A';
                                }
                                i = i2 + 10;
                            } else {
                                i = c4 - '0';
                            }
                            c3 = (char) (i + c5);
                            i5++;
                        }
                        this.f2550e += 4;
                        return c3;
                    }
                    Z("Unterminated escape sequence");
                    throw null;
                }
            }
            return c2;
        }
        Z("Unterminated escape sequence");
        throw null;
    }

    public final void W(char c2) {
        char[] cArr = this.f2549d;
        while (true) {
            int i = this.f2550e;
            int i2 = this.f2551f;
            while (true) {
                if (i < i2) {
                    int i3 = i + 1;
                    char c3 = cArr[i];
                    if (c3 == c2) {
                        this.f2550e = i3;
                        return;
                    } else if (c3 == '\\') {
                        this.f2550e = i3;
                        V();
                        break;
                    } else {
                        if (c3 == '\n') {
                            this.f2552g++;
                            this.h = i3;
                        }
                        i = i3;
                    }
                } else {
                    this.f2550e = i;
                    if (!E(1)) {
                        Z("Unterminated string");
                        throw null;
                    }
                }
            }
        }
    }

    public final void X() {
        char c2;
        do {
            if (this.f2550e < this.f2551f || E(1)) {
                char[] cArr = this.f2549d;
                int i = this.f2550e;
                int i2 = i + 1;
                this.f2550e = i2;
                c2 = cArr[i];
                if (c2 == '\n') {
                    this.f2552g++;
                    this.h = i2;
                    return;
                }
            } else {
                return;
            }
        } while (c2 != '\r');
    }

    public void Y() {
        char c2;
        int i = 0;
        do {
            int i2 = this.i;
            if (i2 == 0) {
                i2 = B();
            }
            if (i2 == 3) {
                U(1);
            } else if (i2 == 1) {
                U(3);
            } else {
                if (i2 == 4 || i2 == 2) {
                    this.n--;
                    i--;
                } else if (i2 == 14 || i2 == 10) {
                    do {
                        int i3 = 0;
                        while (true) {
                            int i4 = this.f2550e + i3;
                            if (i4 < this.f2551f) {
                                char c3 = this.f2549d[i4];
                                if (!(c3 == '\t' || c3 == '\n' || c3 == '\f' || c3 == '\r' || c3 == ' ')) {
                                    if (c3 != '#') {
                                        if (c3 != ',') {
                                            if (!(c3 == '/' || c3 == '=')) {
                                                if (!(c3 == '{' || c3 == '}' || c3 == ':')) {
                                                    if (c3 != ';') {
                                                        switch (c3) {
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
                                this.f2550e = i4;
                            }
                        }
                        A();
                        this.f2550e += i3;
                    } while (E(1));
                } else {
                    if (i2 == 8 || i2 == 12) {
                        c2 = '\'';
                    } else if (i2 == 9 || i2 == 13) {
                        c2 = '\"';
                    } else if (i2 == 16) {
                        this.f2550e += this.k;
                    }
                    W(c2);
                }
                this.i = 0;
            }
            i++;
            this.i = 0;
        } while (i != 0);
        int[] iArr = this.p;
        int i5 = this.n;
        int i6 = i5 - 1;
        iArr[i6] = iArr[i6] + 1;
        this.o[i5 - 1] = "null";
    }

    public final IOException Z(String str) {
        throw new d(str + " at line " + (this.f2552g + 1) + " column " + F() + " path " + G());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.i = 0;
        this.m[0] = 8;
        this.n = 1;
        this.f2547b.close();
    }

    public String toString() {
        return getClass().getSimpleName() + " at line " + (this.f2552g + 1) + " column " + F();
    }

    public void y() {
        int i = this.i;
        if (i == 0) {
            i = B();
        }
        if (i == 3) {
            U(1);
            this.p[this.n - 1] = 0;
            this.i = 0;
            return;
        }
        StringBuilder i2 = b.a.a.a.a.i("Expected BEGIN_ARRAY but was ");
        i2.append(T());
        i2.append(" at line ");
        i2.append(this.f2552g + 1);
        i2.append(" column ");
        i2.append(F());
        i2.append(" path ");
        i2.append(G());
        throw new IllegalStateException(i2.toString());
    }

    public void z() {
        int i = this.i;
        if (i == 0) {
            i = B();
        }
        if (i == 1) {
            U(3);
            this.i = 0;
            return;
        }
        StringBuilder i2 = b.a.a.a.a.i("Expected BEGIN_OBJECT but was ");
        i2.append(T());
        i2.append(" at line ");
        i2.append(this.f2552g + 1);
        i2.append(" column ");
        i2.append(F());
        i2.append(" path ");
        i2.append(G());
        throw new IllegalStateException(i2.toString());
    }
}
