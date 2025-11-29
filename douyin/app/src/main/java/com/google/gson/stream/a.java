package com.google.gson.stream;

import com.google.gson.internal.g;
import com.google.gson.internal.m.e;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import kotlin.text.Typography;

/* compiled from: JsonReader.java */
/* loaded from: classes.dex */
public class a implements Closeable {
    private static final char[] D0 = ")]}'\n".toCharArray();
    private static final long E0 = -922337203685477580L;
    private static final int F0 = 0;
    private static final int G0 = 1;
    private static final int H0 = 2;
    private static final int I0 = 3;
    private static final int J0 = 4;
    private static final int K0 = 5;
    private static final int L0 = 6;
    private static final int M0 = 7;
    private static final int N0 = 8;
    private static final int O0 = 9;
    private static final int P0 = 10;
    private static final int Q0 = 11;
    private static final int R0 = 12;
    private static final int S0 = 13;
    private static final int T0 = 14;
    private static final int U0 = 15;
    private static final int V0 = 16;
    private static final int W0 = 17;
    private static final int X0 = 0;
    private static final int Y0 = 1;
    private static final int Z0 = 2;
    private static final int a1 = 3;
    private static final int b1 = 4;
    private static final int c1 = 5;
    private static final int d1 = 6;
    private static final int e1 = 7;
    private int A0;
    private final Reader o0;
    private long w0;
    private int x0;
    private String y0;
    private boolean p0 = false;
    private final char[] q0 = new char[1024];
    private int r0 = 0;
    private int s0 = 0;
    private int t0 = 0;
    private int u0 = 0;
    int v0 = 0;
    private int[] z0 = new int[32];
    private String[] B0 = new String[32];
    private int[] C0 = new int[32];

    /* compiled from: JsonReader.java */
    /* renamed from: com.google.gson.stream.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0249a extends g {
        C0249a() {
        }

        @Override // com.google.gson.internal.g
        public void a(a aVar) throws IOException {
            if (aVar instanceof e) {
                ((e) aVar).h0();
                return;
            }
            int i = aVar.v0;
            if (i == 0) {
                i = aVar.S();
            }
            if (i == 13) {
                aVar.v0 = 9;
            } else if (i == 12) {
                aVar.v0 = 8;
            } else if (i == 14) {
                aVar.v0 = 10;
            } else {
                throw new IllegalStateException("Expected a name but was " + aVar.f0() + aVar.X());
            }
        }
    }

    static {
        g.f7232a = new C0249a();
    }

    public a(Reader reader) {
        this.A0 = 0;
        int[] iArr = this.z0;
        int i = this.A0;
        this.A0 = i + 1;
        iArr[i] = 6;
        if (reader != null) {
            this.o0 = reader;
            return;
        }
        throw new NullPointerException("in == null");
    }

    private boolean a(char c2) throws IOException {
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
        h0();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005b, code lost:
        if (r1 != null) goto L_0x006b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005d, code lost:
        r1 = new java.lang.StringBuilder(java.lang.Math.max((r2 - r2) * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006b, code lost:
        r1.append(r0, r2, r2 - r2);
        r9.r0 = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String b(char r10) throws java.io.IOException {
        /*
            r9 = this;
            char[] r0 = r9.q0
            r1 = 0
        L_0x0003:
            int r2 = r9.r0
            int r3 = r9.s0
        L_0x0007:
            r4 = r2
        L_0x0008:
            r5 = 16
            r6 = 1
            if (r2 >= r3) goto L_0x005b
            int r7 = r2 + 1
            char r2 = r0[r2]
            if (r2 != r10) goto L_0x0027
            r9.r0 = r7
            int r7 = r7 - r4
            int r7 = r7 - r6
            if (r1 != 0) goto L_0x001f
            java.lang.String r10 = new java.lang.String
            r10.<init>(r0, r4, r7)
            return r10
        L_0x001f:
            r1.append(r0, r4, r7)
            java.lang.String r10 = r1.toString()
            return r10
        L_0x0027:
            r8 = 92
            if (r2 != r8) goto L_0x004e
            r9.r0 = r7
            int r7 = r7 - r4
            int r7 = r7 - r6
            if (r1 != 0) goto L_0x003f
            int r1 = r7 + 1
            int r1 = r1 * 2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            int r1 = java.lang.Math.max(r1, r5)
            r2.<init>(r1)
            r1 = r2
        L_0x003f:
            r1.append(r0, r4, r7)
            char r2 = r9.m0()
            r1.append(r2)
            int r2 = r9.r0
            int r3 = r9.s0
            goto L_0x0007
        L_0x004e:
            r5 = 10
            if (r2 != r5) goto L_0x0059
            int r2 = r9.t0
            int r2 = r2 + r6
            r9.t0 = r2
            r9.u0 = r7
        L_0x0059:
            r2 = r7
            goto L_0x0008
        L_0x005b:
            if (r1 != 0) goto L_0x006b
            int r1 = r2 - r4
            int r1 = r1 * 2
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            int r1 = java.lang.Math.max(r1, r5)
            r3.<init>(r1)
            r1 = r3
        L_0x006b:
            int r3 = r2 - r4
            r1.append(r0, r4, r3)
            r9.r0 = r2
            boolean r2 = r9.h(r6)
            if (r2 == 0) goto L_0x0079
            goto L_0x0003
        L_0x0079:
            java.lang.String r10 = "Unterminated string"
            java.io.IOException r10 = r9.f(r10)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.a.b(char):java.lang.String");
    }

    private int d(boolean z) throws IOException {
        char[] cArr = this.q0;
        int i = this.r0;
        int i2 = this.s0;
        while (true) {
            if (i == i2) {
                this.r0 = i;
                if (h(1)) {
                    i = this.r0;
                    i2 = this.s0;
                } else if (!z) {
                    return -1;
                } else {
                    throw new EOFException("End of input" + X());
                }
            }
            int i3 = i + 1;
            char c2 = cArr[i];
            if (c2 == '\n') {
                this.t0++;
                this.u0 = i3;
            } else if (!(c2 == ' ' || c2 == '\r' || c2 == '\t')) {
                if (c2 == '/') {
                    this.r0 = i3;
                    if (i3 == i2) {
                        this.r0--;
                        boolean h = h(2);
                        this.r0++;
                        if (!h) {
                            return c2;
                        }
                    }
                    h0();
                    int i4 = this.r0;
                    char c3 = cArr[i4];
                    if (c3 == '*') {
                        this.r0 = i4 + 1;
                        if (e("*/")) {
                            i = this.r0 + 2;
                            i2 = this.s0;
                        } else {
                            throw f("Unterminated comment");
                        }
                    } else if (c3 != '/') {
                        return c2;
                    } else {
                        this.r0 = i4 + 1;
                        n0();
                        i = this.r0;
                        i2 = this.s0;
                    }
                } else if (c2 == '#') {
                    this.r0 = i3;
                    h0();
                    n0();
                    i = this.r0;
                    i2 = this.s0;
                } else {
                    this.r0 = i3;
                    return c2;
                }
            }
            i = i3;
        }
    }

    private boolean e(String str) throws IOException {
        int length = str.length();
        while (true) {
            if (this.r0 + length > this.s0 && !h(length)) {
                return false;
            }
            char[] cArr = this.q0;
            int i = this.r0;
            if (cArr[i] == '\n') {
                this.t0++;
                this.u0 = i + 1;
            } else {
                for (int i2 = 0; i2 < length; i2++) {
                    if (this.q0[this.r0 + i2] != str.charAt(i2)) {
                        break;
                    }
                }
                return true;
            }
            this.r0++;
        }
    }

    private IOException f(String str) throws IOException {
        throw new MalformedJsonException(str + X());
    }

    private boolean h(int i) throws IOException {
        int i2;
        char[] cArr = this.q0;
        int i3 = this.u0;
        int i4 = this.r0;
        this.u0 = i3 - i4;
        int i5 = this.s0;
        if (i5 != i4) {
            this.s0 = i5 - i4;
            System.arraycopy(cArr, i4, cArr, 0, this.s0);
        } else {
            this.s0 = 0;
        }
        this.r0 = 0;
        do {
            Reader reader = this.o0;
            int i6 = this.s0;
            int read = reader.read(cArr, i6, cArr.length - i6);
            if (read == -1) {
                return false;
            }
            this.s0 += read;
            if (this.t0 == 0 && (i2 = this.u0) == 0 && this.s0 > 0 && cArr[0] == 65279) {
                this.r0++;
                this.u0 = i2 + 1;
                i++;
            }
        } while (this.s0 < i);
        return true;
    }

    private void h0() throws IOException {
        if (!this.p0) {
            throw f("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private void i(int i) {
        int i2 = this.A0;
        int[] iArr = this.z0;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[i2 * 2];
            int[] iArr3 = new int[i2 * 2];
            String[] strArr = new String[i2 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            System.arraycopy(this.C0, 0, iArr3, 0, this.A0);
            System.arraycopy(this.B0, 0, strArr, 0, this.A0);
            this.z0 = iArr2;
            this.C0 = iArr3;
            this.B0 = strArr;
        }
        int[] iArr4 = this.z0;
        int i3 = this.A0;
        this.A0 = i3 + 1;
        iArr4[i3] = i;
    }

    private void i0() throws IOException {
        d(true);
        this.r0--;
        int i = this.r0;
        char[] cArr = D0;
        if (i + cArr.length <= this.s0 || h(cArr.length)) {
            int i2 = 0;
            while (true) {
                char[] cArr2 = D0;
                if (i2 >= cArr2.length) {
                    this.r0 += cArr2.length;
                    return;
                } else if (this.q0[this.r0 + i2] == cArr2[i2]) {
                    i2++;
                } else {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x004b, code lost:
        h0();
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String j0() throws java.io.IOException {
        /*
            r6 = this;
            r0 = 0
            r1 = 0
            r2 = r1
        L_0x0003:
            r1 = 0
        L_0x0004:
            int r3 = r6.r0
            int r4 = r3 + r1
            int r5 = r6.s0
            if (r4 >= r5) goto L_0x004f
            char[] r4 = r6.q0
            int r3 = r3 + r1
            char r3 = r4[r3]
            r4 = 9
            if (r3 == r4) goto L_0x005d
            r4 = 10
            if (r3 == r4) goto L_0x005d
            r4 = 12
            if (r3 == r4) goto L_0x005d
            r4 = 13
            if (r3 == r4) goto L_0x005d
            r4 = 32
            if (r3 == r4) goto L_0x005d
            r4 = 35
            if (r3 == r4) goto L_0x004b
            r4 = 44
            if (r3 == r4) goto L_0x005d
            r4 = 47
            if (r3 == r4) goto L_0x004b
            r4 = 61
            if (r3 == r4) goto L_0x004b
            r4 = 123(0x7b, float:1.72E-43)
            if (r3 == r4) goto L_0x005d
            r4 = 125(0x7d, float:1.75E-43)
            if (r3 == r4) goto L_0x005d
            r4 = 58
            if (r3 == r4) goto L_0x005d
            r4 = 59
            if (r3 == r4) goto L_0x004b
            switch(r3) {
                case 91: goto L_0x005d;
                case 92: goto L_0x004b;
                case 93: goto L_0x005d;
                default: goto L_0x0048;
            }
        L_0x0048:
            int r1 = r1 + 1
            goto L_0x0004
        L_0x004b:
            r6.h0()
            goto L_0x005d
        L_0x004f:
            char[] r3 = r6.q0
            int r3 = r3.length
            if (r1 >= r3) goto L_0x005f
            int r3 = r1 + 1
            boolean r3 = r6.h(r3)
            if (r3 == 0) goto L_0x005d
            goto L_0x0004
        L_0x005d:
            r0 = r1
            goto L_0x007f
        L_0x005f:
            if (r2 != 0) goto L_0x006c
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r3 = 16
            int r3 = java.lang.Math.max(r1, r3)
            r2.<init>(r3)
        L_0x006c:
            char[] r3 = r6.q0
            int r4 = r6.r0
            r2.append(r3, r4, r1)
            int r3 = r6.r0
            int r3 = r3 + r1
            r6.r0 = r3
            r1 = 1
            boolean r1 = r6.h(r1)
            if (r1 != 0) goto L_0x0003
        L_0x007f:
            if (r2 != 0) goto L_0x008b
            java.lang.String r1 = new java.lang.String
            char[] r2 = r6.q0
            int r3 = r6.r0
            r1.<init>(r2, r3, r0)
            goto L_0x0096
        L_0x008b:
            char[] r1 = r6.q0
            int r3 = r6.r0
            r2.append(r1, r3, r0)
            java.lang.String r1 = r2.toString()
        L_0x0096:
            int r2 = r6.r0
            int r2 = r2 + r0
            r6.r0 = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.a.j0():java.lang.String");
    }

    private int k0() throws IOException {
        String str;
        String str2;
        int i;
        char c2 = this.q0[this.r0];
        if (c2 == 't' || c2 == 'T') {
            i = 5;
            str2 = "true";
            str = "TRUE";
        } else if (c2 == 'f' || c2 == 'F') {
            i = 6;
            str2 = "false";
            str = "FALSE";
        } else if (c2 != 'n' && c2 != 'N') {
            return 0;
        } else {
            i = 7;
            str2 = "null";
            str = "NULL";
        }
        int length = str2.length();
        for (int i2 = 1; i2 < length; i2++) {
            if (this.r0 + i2 >= this.s0 && !h(i2 + 1)) {
                return 0;
            }
            char c3 = this.q0[this.r0 + i2];
            if (!(c3 == str2.charAt(i2) || c3 == str.charAt(i2))) {
                return 0;
            }
        }
        if ((this.r0 + length < this.s0 || h(length + 1)) && a(this.q0[this.r0 + length])) {
            return 0;
        }
        this.r0 += length;
        this.v0 = i;
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0098, code lost:
        if (a(r14) != false) goto L_0x00d0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x009a, code lost:
        if (r9 != 2) goto L_0x00be;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x009c, code lost:
        if (r10 == false) goto L_0x00be;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00a2, code lost:
        if (r11 != Long.MIN_VALUE) goto L_0x00a6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00a4, code lost:
        if (r13 == false) goto L_0x00be;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00aa, code lost:
        if (r11 != 0) goto L_0x00ae;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ac, code lost:
        if (r13 != false) goto L_0x00be;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ae, code lost:
        if (r13 == false) goto L_0x00b1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00b1, code lost:
        r11 = -r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00b2, code lost:
        r18.w0 = r11;
        r18.r0 += r3;
        r18.v0 = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00bd, code lost:
        return 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00be, code lost:
        if (r9 == 2) goto L_0x00c9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00c1, code lost:
        if (r9 == 4) goto L_0x00c9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00c4, code lost:
        if (r9 != 7) goto L_0x00c7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00c7, code lost:
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00c9, code lost:
        r18.x0 = r3;
        r18.v0 = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00cf, code lost:
        return 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00d0, code lost:
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int l0() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.a.l0():int");
    }

    private char m0() throws IOException {
        int i;
        int i2;
        if (this.r0 != this.s0 || h(1)) {
            char[] cArr = this.q0;
            int i3 = this.r0;
            this.r0 = i3 + 1;
            char c2 = cArr[i3];
            if (c2 == '\n') {
                this.t0++;
                this.u0 = this.r0;
            } else if (!(c2 == '\"' || c2 == '\'' || c2 == '/' || c2 == '\\')) {
                if (c2 == 'b') {
                    return '\b';
                }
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
                if (c2 != 'u') {
                    throw f("Invalid escape sequence");
                } else if (this.r0 + 4 <= this.s0 || h(4)) {
                    char c3 = 0;
                    int i4 = this.r0;
                    int i5 = i4 + 4;
                    while (i4 < i5) {
                        char c4 = this.q0[i4];
                        char c5 = (char) (c3 << 4);
                        if (c4 < '0' || c4 > '9') {
                            if (c4 >= 'a' && c4 <= 'f') {
                                i = c4 - 'a';
                            } else if (c4 < 'A' || c4 > 'F') {
                                throw new NumberFormatException("\\u" + new String(this.q0, this.r0, 4));
                            } else {
                                i = c4 - 'A';
                            }
                            i2 = i + 10;
                        } else {
                            i2 = c4 - '0';
                        }
                        c3 = (char) (c5 + i2);
                        i4++;
                    }
                    this.r0 += 4;
                    return c3;
                } else {
                    throw f("Unterminated escape sequence");
                }
            }
            return c2;
        }
        throw f("Unterminated escape sequence");
    }

    private void n0() throws IOException {
        char c2;
        do {
            if (this.r0 < this.s0 || h(1)) {
                char[] cArr = this.q0;
                int i = this.r0;
                this.r0 = i + 1;
                c2 = cArr[i];
                if (c2 == '\n') {
                    this.t0++;
                    this.u0 = this.r0;
                    return;
                }
            } else {
                return;
            }
        } while (c2 != '\r');
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0048, code lost:
        h0();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void o0() throws java.io.IOException {
        /*
            r4 = this;
        L_0x0000:
            r0 = 0
        L_0x0001:
            int r1 = r4.r0
            int r2 = r1 + r0
            int r3 = r4.s0
            if (r2 >= r3) goto L_0x0051
            char[] r2 = r4.q0
            int r1 = r1 + r0
            char r1 = r2[r1]
            r2 = 9
            if (r1 == r2) goto L_0x004b
            r2 = 10
            if (r1 == r2) goto L_0x004b
            r2 = 12
            if (r1 == r2) goto L_0x004b
            r2 = 13
            if (r1 == r2) goto L_0x004b
            r2 = 32
            if (r1 == r2) goto L_0x004b
            r2 = 35
            if (r1 == r2) goto L_0x0048
            r2 = 44
            if (r1 == r2) goto L_0x004b
            r2 = 47
            if (r1 == r2) goto L_0x0048
            r2 = 61
            if (r1 == r2) goto L_0x0048
            r2 = 123(0x7b, float:1.72E-43)
            if (r1 == r2) goto L_0x004b
            r2 = 125(0x7d, float:1.75E-43)
            if (r1 == r2) goto L_0x004b
            r2 = 58
            if (r1 == r2) goto L_0x004b
            r2 = 59
            if (r1 == r2) goto L_0x0048
            switch(r1) {
                case 91: goto L_0x004b;
                case 92: goto L_0x0048;
                case 93: goto L_0x004b;
                default: goto L_0x0045;
            }
        L_0x0045:
            int r0 = r0 + 1
            goto L_0x0001
        L_0x0048:
            r4.h0()
        L_0x004b:
            int r1 = r4.r0
            int r1 = r1 + r0
            r4.r0 = r1
            return
        L_0x0051:
            int r1 = r1 + r0
            r4.r0 = r1
            r0 = 1
            boolean r0 = r4.h(r0)
            if (r0 != 0) goto L_0x0000
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.a.o0():void");
    }

    public void Q() throws IOException {
        int i = this.v0;
        if (i == 0) {
            i = S();
        }
        if (i == 3) {
            i(1);
            this.C0[this.A0 - 1] = 0;
            this.v0 = 0;
            return;
        }
        throw new IllegalStateException("Expected BEGIN_ARRAY but was " + f0() + X());
    }

    public void R() throws IOException {
        int i = this.v0;
        if (i == 0) {
            i = S();
        }
        if (i == 1) {
            i(3);
            this.v0 = 0;
            return;
        }
        throw new IllegalStateException("Expected BEGIN_OBJECT but was " + f0() + X());
    }

    int S() throws IOException {
        int d2;
        int[] iArr = this.z0;
        int i = this.A0;
        int i2 = iArr[i - 1];
        if (i2 == 1) {
            iArr[i - 1] = 2;
        } else if (i2 == 2) {
            int d3 = d(true);
            if (d3 != 44) {
                if (d3 == 59) {
                    h0();
                } else if (d3 == 93) {
                    this.v0 = 4;
                    return 4;
                } else {
                    throw f("Unterminated array");
                }
            }
        } else if (i2 == 3 || i2 == 5) {
            this.z0[this.A0 - 1] = 4;
            if (i2 == 5 && (d2 = d(true)) != 44) {
                if (d2 == 59) {
                    h0();
                } else if (d2 == 125) {
                    this.v0 = 2;
                    return 2;
                } else {
                    throw f("Unterminated object");
                }
            }
            int d4 = d(true);
            if (d4 == 34) {
                this.v0 = 13;
                return 13;
            } else if (d4 == 39) {
                h0();
                this.v0 = 12;
                return 12;
            } else if (d4 != 125) {
                h0();
                this.r0--;
                if (a((char) d4)) {
                    this.v0 = 14;
                    return 14;
                }
                throw f("Expected name");
            } else if (i2 != 5) {
                this.v0 = 2;
                return 2;
            } else {
                throw f("Expected name");
            }
        } else if (i2 == 4) {
            iArr[i - 1] = 5;
            int d5 = d(true);
            if (d5 != 58) {
                if (d5 == 61) {
                    h0();
                    if (this.r0 < this.s0 || h(1)) {
                        char[] cArr = this.q0;
                        int i3 = this.r0;
                        if (cArr[i3] == '>') {
                            this.r0 = i3 + 1;
                        }
                    }
                } else {
                    throw f("Expected ':'");
                }
            }
        } else if (i2 == 6) {
            if (this.p0) {
                i0();
            }
            this.z0[this.A0 - 1] = 7;
        } else if (i2 == 7) {
            if (d(false) == -1) {
                this.v0 = 17;
                return 17;
            }
            h0();
            this.r0--;
        } else if (i2 == 8) {
            throw new IllegalStateException("JsonReader is closed");
        }
        int d6 = d(true);
        if (d6 == 34) {
            this.v0 = 9;
            return 9;
        } else if (d6 != 39) {
            if (!(d6 == 44 || d6 == 59)) {
                if (d6 == 91) {
                    this.v0 = 3;
                    return 3;
                } else if (d6 != 93) {
                    if (d6 != 123) {
                        this.r0--;
                        int k0 = k0();
                        if (k0 != 0) {
                            return k0;
                        }
                        int l0 = l0();
                        if (l0 != 0) {
                            return l0;
                        }
                        if (a(this.q0[this.r0])) {
                            h0();
                            this.v0 = 10;
                            return 10;
                        }
                        throw f("Expected value");
                    }
                    this.v0 = 1;
                    return 1;
                } else if (i2 == 1) {
                    this.v0 = 4;
                    return 4;
                }
            }
            if (i2 == 1 || i2 == 2) {
                h0();
                this.r0--;
                this.v0 = 7;
                return 7;
            }
            throw f("Unexpected value");
        } else {
            h0();
            this.v0 = 8;
            return 8;
        }
    }

    public void T() throws IOException {
        int i = this.v0;
        if (i == 0) {
            i = S();
        }
        if (i == 4) {
            this.A0--;
            int[] iArr = this.C0;
            int i2 = this.A0 - 1;
            iArr[i2] = iArr[i2] + 1;
            this.v0 = 0;
            return;
        }
        throw new IllegalStateException("Expected END_ARRAY but was " + f0() + X());
    }

    public void U() throws IOException {
        int i = this.v0;
        if (i == 0) {
            i = S();
        }
        if (i == 2) {
            this.A0--;
            String[] strArr = this.B0;
            int i2 = this.A0;
            strArr[i2] = null;
            int[] iArr = this.C0;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
            this.v0 = 0;
            return;
        }
        throw new IllegalStateException("Expected END_OBJECT but was " + f0() + X());
    }

    public boolean V() throws IOException {
        int i = this.v0;
        if (i == 0) {
            i = S();
        }
        return (i == 2 || i == 4) ? false : true;
    }

    public final boolean W() {
        return this.p0;
    }

    String X() {
        return " at line " + (this.t0 + 1) + " column " + ((this.r0 - this.u0) + 1) + " path " + t();
    }

    public boolean Y() throws IOException {
        int i = this.v0;
        if (i == 0) {
            i = S();
        }
        if (i == 5) {
            this.v0 = 0;
            int[] iArr = this.C0;
            int i2 = this.A0 - 1;
            iArr[i2] = iArr[i2] + 1;
            return true;
        } else if (i == 6) {
            this.v0 = 0;
            int[] iArr2 = this.C0;
            int i3 = this.A0 - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return false;
        } else {
            throw new IllegalStateException("Expected a boolean but was " + f0() + X());
        }
    }

    public double Z() throws IOException {
        int i = this.v0;
        if (i == 0) {
            i = S();
        }
        if (i == 15) {
            this.v0 = 0;
            int[] iArr = this.C0;
            int i2 = this.A0 - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.w0;
        }
        if (i == 16) {
            this.y0 = new String(this.q0, this.r0, this.x0);
            this.r0 += this.x0;
        } else if (i == 8 || i == 9) {
            this.y0 = b(i == 8 ? '\'' : Typography.quote);
        } else if (i == 10) {
            this.y0 = j0();
        } else if (i != 11) {
            throw new IllegalStateException("Expected a double but was " + f0() + X());
        }
        this.v0 = 11;
        double parseDouble = Double.parseDouble(this.y0);
        if (this.p0 || (!Double.isNaN(parseDouble) && !Double.isInfinite(parseDouble))) {
            this.y0 = null;
            this.v0 = 0;
            int[] iArr2 = this.C0;
            int i3 = this.A0 - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return parseDouble;
        }
        throw new MalformedJsonException("JSON forbids NaN and infinities: " + parseDouble + X());
    }

    public int a0() throws IOException {
        int i = this.v0;
        if (i == 0) {
            i = S();
        }
        if (i == 15) {
            long j = this.w0;
            int i2 = (int) j;
            if (j == i2) {
                this.v0 = 0;
                int[] iArr = this.C0;
                int i3 = this.A0 - 1;
                iArr[i3] = iArr[i3] + 1;
                return i2;
            }
            throw new NumberFormatException("Expected an int but was " + this.w0 + X());
        }
        if (i == 16) {
            this.y0 = new String(this.q0, this.r0, this.x0);
            this.r0 += this.x0;
        } else if (i == 8 || i == 9 || i == 10) {
            if (i == 10) {
                this.y0 = j0();
            } else {
                this.y0 = b(i == 8 ? '\'' : Typography.quote);
            }
            try {
                int parseInt = Integer.parseInt(this.y0);
                this.v0 = 0;
                int[] iArr2 = this.C0;
                int i4 = this.A0 - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        } else {
            throw new IllegalStateException("Expected an int but was " + f0() + X());
        }
        this.v0 = 11;
        double parseDouble = Double.parseDouble(this.y0);
        int i5 = (int) parseDouble;
        if (i5 == parseDouble) {
            this.y0 = null;
            this.v0 = 0;
            int[] iArr3 = this.C0;
            int i6 = this.A0 - 1;
            iArr3[i6] = iArr3[i6] + 1;
            return i5;
        }
        throw new NumberFormatException("Expected an int but was " + this.y0 + X());
    }

    public long b0() throws IOException {
        int i = this.v0;
        if (i == 0) {
            i = S();
        }
        if (i == 15) {
            this.v0 = 0;
            int[] iArr = this.C0;
            int i2 = this.A0 - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.w0;
        }
        if (i == 16) {
            this.y0 = new String(this.q0, this.r0, this.x0);
            this.r0 += this.x0;
        } else if (i == 8 || i == 9 || i == 10) {
            if (i == 10) {
                this.y0 = j0();
            } else {
                this.y0 = b(i == 8 ? '\'' : Typography.quote);
            }
            try {
                long parseLong = Long.parseLong(this.y0);
                this.v0 = 0;
                int[] iArr2 = this.C0;
                int i3 = this.A0 - 1;
                iArr2[i3] = iArr2[i3] + 1;
                return parseLong;
            } catch (NumberFormatException unused) {
            }
        } else {
            throw new IllegalStateException("Expected a long but was " + f0() + X());
        }
        this.v0 = 11;
        double parseDouble = Double.parseDouble(this.y0);
        long j = (long) parseDouble;
        if (j == parseDouble) {
            this.y0 = null;
            this.v0 = 0;
            int[] iArr3 = this.C0;
            int i4 = this.A0 - 1;
            iArr3[i4] = iArr3[i4] + 1;
            return j;
        }
        throw new NumberFormatException("Expected a long but was " + this.y0 + X());
    }

    public final void c(boolean z) {
        this.p0 = z;
    }

    public String c0() throws IOException {
        String str;
        int i = this.v0;
        if (i == 0) {
            i = S();
        }
        if (i == 14) {
            str = j0();
        } else if (i == 12) {
            str = b('\'');
        } else if (i == 13) {
            str = b(Typography.quote);
        } else {
            throw new IllegalStateException("Expected a name but was " + f0() + X());
        }
        this.v0 = 0;
        this.B0[this.A0 - 1] = str;
        return str;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.v0 = 0;
        this.z0[0] = 8;
        this.A0 = 1;
        this.o0.close();
    }

    public void d0() throws IOException {
        int i = this.v0;
        if (i == 0) {
            i = S();
        }
        if (i == 7) {
            this.v0 = 0;
            int[] iArr = this.C0;
            int i2 = this.A0 - 1;
            iArr[i2] = iArr[i2] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + f0() + X());
    }

    public String e0() throws IOException {
        String str;
        int i = this.v0;
        if (i == 0) {
            i = S();
        }
        if (i == 10) {
            str = j0();
        } else if (i == 8) {
            str = b('\'');
        } else if (i == 9) {
            str = b(Typography.quote);
        } else if (i == 11) {
            str = this.y0;
            this.y0 = null;
        } else if (i == 15) {
            str = Long.toString(this.w0);
        } else if (i == 16) {
            str = new String(this.q0, this.r0, this.x0);
            this.r0 += this.x0;
        } else {
            throw new IllegalStateException("Expected a string but was " + f0() + X());
        }
        this.v0 = 0;
        int[] iArr = this.C0;
        int i2 = this.A0 - 1;
        iArr[i2] = iArr[i2] + 1;
        return str;
    }

    public JsonToken f0() throws IOException {
        int i = this.v0;
        if (i == 0) {
            i = S();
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

    public void g0() throws IOException {
        int i = 0;
        do {
            int i2 = this.v0;
            if (i2 == 0) {
                i2 = S();
            }
            if (i2 == 3) {
                i(1);
            } else if (i2 == 1) {
                i(3);
            } else {
                if (i2 == 4) {
                    this.A0--;
                } else if (i2 == 2) {
                    this.A0--;
                } else {
                    if (i2 == 14 || i2 == 10) {
                        o0();
                    } else if (i2 == 8 || i2 == 12) {
                        c('\'');
                    } else if (i2 == 9 || i2 == 13) {
                        c(Typography.quote);
                    } else if (i2 == 16) {
                        this.r0 += this.x0;
                    }
                    this.v0 = 0;
                }
                i--;
                this.v0 = 0;
            }
            i++;
            this.v0 = 0;
        } while (i != 0);
        int[] iArr = this.C0;
        int i3 = this.A0;
        int i4 = i3 - 1;
        iArr[i4] = iArr[i4] + 1;
        this.B0[i3 - 1] = "null";
    }

    public String t() {
        StringBuilder sb = new StringBuilder();
        sb.append(Typography.dollar);
        int i = this.A0;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.z0[i2];
            if (i3 == 1 || i3 == 2) {
                sb.append('[');
                sb.append(this.C0[i2]);
                sb.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append('.');
                String[] strArr = this.B0;
                if (strArr[i2] != null) {
                    sb.append(strArr[i2]);
                }
            }
        }
        return sb.toString();
    }

    public String toString() {
        return getClass().getSimpleName() + X();
    }

    private void c(char c2) throws IOException {
        char[] cArr = this.q0;
        do {
            int i = this.r0;
            int i2 = this.s0;
            while (i < i2) {
                int i3 = i + 1;
                char c3 = cArr[i];
                if (c3 == c2) {
                    this.r0 = i3;
                    return;
                } else if (c3 == '\\') {
                    this.r0 = i3;
                    m0();
                    i = this.r0;
                    i2 = this.s0;
                } else {
                    if (c3 == '\n') {
                        this.t0++;
                        this.u0 = i3;
                    }
                    i = i3;
                }
            }
            this.r0 = i;
        } while (h(1));
        throw f("Unterminated string");
    }
}
