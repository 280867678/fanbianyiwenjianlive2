package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.a;
import com.google.android.exoplayer2.C;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.text.Typography;

/* compiled from: JSONLexer.java */
/* loaded from: classes.dex */
public final class d {
    public static final int A = 4;
    private static boolean B = false;
    private static final ThreadLocal<char[]> C;
    protected static final int[] D;
    public static final char[] E;
    static final int[] F;
    public static final boolean[] G;
    public static final boolean[] H;
    public static final char v = 26;
    public static final int w = -1;
    public static final int x = -2;
    public static final int y = 0;
    public static final int z = 3;

    /* renamed from: a  reason: collision with root package name */
    protected int f2948a;

    /* renamed from: b  reason: collision with root package name */
    protected int f2949b;

    /* renamed from: c  reason: collision with root package name */
    public int f2950c;

    /* renamed from: d  reason: collision with root package name */
    protected char f2951d;
    protected int e;
    protected int f;
    protected char[] g;
    protected int h;
    protected boolean i;
    protected boolean j;
    protected int k;
    protected boolean l;
    public TimeZone m;
    public Locale n;
    public Calendar o;
    public int p;
    protected final String q;
    protected final int r;
    protected String s;
    public boolean t;
    protected long u;

    static {
        int i;
        try {
            i = Class.forName("android.os.Build$VERSION").getField("SDK_INT").getInt(null);
        } catch (Exception unused) {
            i = -1;
        }
        char c2 = 0;
        B = i >= 23;
        C = new ThreadLocal<>();
        D = new int[103];
        for (int i2 = 48; i2 <= 57; i2++) {
            D[i2] = i2 - 48;
        }
        for (int i3 = 97; i3 <= 102; i3++) {
            D[i3] = (i3 - 97) + 10;
        }
        for (int i4 = 65; i4 <= 70; i4++) {
            D[i4] = (i4 - 65) + 10;
        }
        E = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
        F = new int[256];
        Arrays.fill(F, -1);
        int length = E.length;
        for (int i5 = 0; i5 < length; i5++) {
            F[E[i5]] = i5;
        }
        F[61] = 0;
        G = new boolean[256];
        char c3 = 0;
        while (true) {
            boolean[] zArr = G;
            if (c3 >= zArr.length) {
                break;
            }
            if (c3 >= 'A' && c3 <= 'Z') {
                zArr[c3] = true;
            } else if (c3 >= 'a' && c3 <= 'z') {
                G[c3] = true;
            } else if (c3 == '_') {
                G[c3] = true;
            }
            c3 = (char) (c3 + 1);
        }
        H = new boolean[256];
        while (true) {
            boolean[] zArr2 = H;
            if (c2 < zArr2.length) {
                if (c2 >= 'A' && c2 <= 'Z') {
                    zArr2[c2] = true;
                } else if (c2 >= 'a' && c2 <= 'z') {
                    H[c2] = true;
                } else if (c2 == '_') {
                    H[c2] = true;
                } else if (c2 >= '0' && c2 <= '9') {
                    H[c2] = true;
                }
                c2 = (char) (c2 + 1);
            } else {
                return;
            }
        }
    }

    public d(String str) {
        this(str, a.DEFAULT_PARSER_FEATURE);
    }

    static boolean a(char c2, char c3, char c4, char c5, char c6, char c7, int i, int i2) {
        if (c2 >= '1' && c2 <= '3' && c3 >= '0' && c3 <= '9' && c4 >= '0' && c4 <= '9' && c5 >= '0' && c5 <= '9') {
            if (c6 == '0') {
                if (c7 < '1' || c7 > '9') {
                    return false;
                }
            } else if (!(c6 == '1' && (c7 == '0' || c7 == '1' || c7 == '2'))) {
                return false;
            }
            if (i == 48) {
                return i2 >= 49 && i2 <= 57;
            }
            if (i != 49 && i != 50) {
                return i == 51 && (i2 == 48 || i2 == 49);
            }
            if (i2 >= 48 && i2 <= 57) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x001d, code lost:
        if (r5 <= '4') goto L_0x0020;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static boolean b(char r4, char r5, char r6, char r7, char r8, char r9) {
        /*
            r0 = 57
            r1 = 0
            r2 = 48
            if (r4 != r2) goto L_0x000c
            if (r5 < r2) goto L_0x000b
            if (r5 <= r0) goto L_0x0020
        L_0x000b:
            return r1
        L_0x000c:
            r3 = 49
            if (r4 != r3) goto L_0x0015
            if (r5 < r2) goto L_0x0014
            if (r5 <= r0) goto L_0x0020
        L_0x0014:
            return r1
        L_0x0015:
            r3 = 50
            if (r4 != r3) goto L_0x0042
            if (r5 < r2) goto L_0x0042
            r4 = 52
            if (r5 <= r4) goto L_0x0020
            goto L_0x0042
        L_0x0020:
            r4 = 53
            r5 = 54
            if (r6 < r2) goto L_0x002d
            if (r6 > r4) goto L_0x002d
            if (r7 < r2) goto L_0x002c
            if (r7 <= r0) goto L_0x0032
        L_0x002c:
            return r1
        L_0x002d:
            if (r6 != r5) goto L_0x0042
            if (r7 == r2) goto L_0x0032
            return r1
        L_0x0032:
            if (r8 < r2) goto L_0x003b
            if (r8 > r4) goto L_0x003b
            if (r9 < r2) goto L_0x003a
            if (r9 <= r0) goto L_0x0040
        L_0x003a:
            return r1
        L_0x003b:
            if (r8 != r5) goto L_0x0042
            if (r9 == r2) goto L_0x0040
            return r1
        L_0x0040:
            r4 = 1
            return r4
        L_0x0042:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.d.b(char, char, char, char, char, char):boolean");
    }

    private void v() {
        this.k = this.e - 1;
        this.l = false;
        do {
            this.h++;
            i();
        } while (Character.isLetterOrDigit(this.f2951d));
        String t = t();
        if (t.equals("null")) {
            this.f2948a = 8;
        } else if (t.equals("true")) {
            this.f2948a = 6;
        } else if (t.equals("false")) {
            this.f2948a = 7;
        } else if (t.equals("new")) {
            this.f2948a = 9;
        } else if (t.equals("undefined")) {
            this.f2948a = 23;
        } else if (t.equals("Set")) {
            this.f2948a = 21;
        } else if (t.equals("TreeSet")) {
            this.f2948a = 22;
        } else {
            this.f2948a = 18;
        }
    }

    public final void a(Feature feature, boolean z2) {
        if (z2) {
            this.f2950c |= feature.mask;
        } else {
            this.f2950c &= ~feature.mask;
        }
        if (feature == Feature.InitStringFieldAsEmpty) {
            this.s = z2 ? "" : null;
        }
        this.t = (this.f2950c & Feature.DisableCircularReferenceDetect.mask) != 0;
    }

    public void b() {
        char[] cArr = this.g;
        if (cArr.length <= 8196) {
            C.set(cArr);
        }
        this.g = null;
    }

    public final BigDecimal c() {
        char charAt = this.q.charAt((this.k + this.h) - 1);
        int i = this.h;
        if (charAt == 'L' || charAt == 'S' || charAt == 'B' || charAt == 'F' || charAt == 'D') {
            i--;
        }
        int i2 = this.k;
        char[] cArr = this.g;
        if (i < cArr.length) {
            this.q.getChars(i2, i2 + i, cArr, 0);
            return new BigDecimal(this.g, 0, i);
        }
        char[] cArr2 = new char[i];
        this.q.getChars(i2, i + i2, cArr2, 0);
        return new BigDecimal(cArr2);
    }

    public String d() {
        StringBuilder sb = new StringBuilder();
        sb.append("pos ");
        sb.append(this.e);
        sb.append(", json : ");
        sb.append(this.r < 65536 ? this.q : this.q.substring(0, 65536));
        return sb.toString();
    }

    public final int e() {
        boolean z2;
        int i;
        int i2 = this.k;
        int i3 = this.h + i2;
        int i4 = 0;
        if ((i2 >= this.r ? v : this.q.charAt(i2)) == '-') {
            i = Integer.MIN_VALUE;
            i2++;
            z2 = true;
        } else {
            i = -2147483647;
            z2 = false;
        }
        if (i2 < i3) {
            i2++;
            i4 = -((i2 >= this.r ? v : this.q.charAt(i2)) - '0');
        }
        while (i2 < i3) {
            int i5 = i2 + 1;
            char charAt = i2 >= this.r ? v : this.q.charAt(i2);
            if (charAt == 'L' || charAt == 'S' || charAt == 'B') {
                i2 = i5;
                break;
            }
            int i6 = charAt - '0';
            if (i4 >= -214748364) {
                int i7 = i4 * 10;
                if (i7 >= i + i6) {
                    i4 = i7 - i6;
                    i2 = i5;
                } else {
                    throw new NumberFormatException(l());
                }
            } else {
                throw new NumberFormatException(l());
            }
        }
        if (!z2) {
            return -i4;
        }
        if (i2 > this.k + 1) {
            return i4;
        }
        throw new NumberFormatException(l());
    }

    public final Number f() throws NumberFormatException {
        char c2;
        boolean z2;
        long j;
        long j2;
        int i = this.k;
        int i2 = this.h + i;
        int i3 = i2 - 1;
        char charAt = i3 >= this.r ? v : this.q.charAt(i3);
        if (charAt == 'B') {
            i2--;
            c2 = 'B';
        } else if (charAt == 'L') {
            i2--;
            c2 = 'L';
        } else if (charAt != 'S') {
            c2 = ' ';
        } else {
            i2--;
            c2 = 'S';
        }
        int i4 = this.k;
        if ((i4 >= this.r ? v : this.q.charAt(i4)) == '-') {
            j = Long.MIN_VALUE;
            i++;
            z2 = true;
        } else {
            j = C.f4435b;
            z2 = false;
        }
        if (i < i2) {
            i++;
            j2 = -((i >= this.r ? v : this.q.charAt(i)) - '0');
        } else {
            j2 = 0;
        }
        while (i < i2) {
            i++;
            int charAt2 = (i >= this.r ? v : this.q.charAt(i)) - '0';
            if (j2 < -922337203685477580L) {
                return new BigInteger(l());
            }
            long j3 = j2 * 10;
            long j4 = charAt2;
            if (j3 < j + j4) {
                return new BigInteger(l());
            }
            j2 = j3 - j4;
        }
        if (!z2) {
            long j5 = -j2;
            if (j5 > 2147483647L || c2 == 'L') {
                return Long.valueOf(j5);
            }
            if (c2 == 'S') {
                return Short.valueOf((short) j5);
            }
            if (c2 == 'B') {
                return Byte.valueOf((byte) j5);
            }
            return Integer.valueOf((int) j5);
        } else if (i <= this.k + 1) {
            throw new NumberFormatException(l());
        } else if (j2 < -2147483648L || c2 == 'L') {
            return Long.valueOf(j2);
        } else {
            if (c2 == 'S') {
                return Short.valueOf((short) j2);
            }
            if (c2 == 'B') {
                return Byte.valueOf((byte) j2);
            }
            return Integer.valueOf((int) j2);
        }
    }

    public final boolean g() {
        int i = 0;
        while (true) {
            char a2 = a(i);
            boolean z2 = true;
            if (a2 == 26) {
                return true;
            }
            if (a2 > ' ' || !(a2 == ' ' || a2 == '\n' || a2 == '\r' || a2 == '\t' || a2 == '\f' || a2 == '\b')) {
                z2 = false;
            }
            if (!z2) {
                return false;
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0087  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x005e -> B:8:0x0026). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long h() throws java.lang.NumberFormatException {
        /*
            r13 = this;
            int r0 = r13.k
            int r1 = r13.h
            int r1 = r1 + r0
            char r2 = r13.a(r0)
            r3 = 1
            r4 = 45
            if (r2 != r4) goto L_0x0014
            r4 = -9223372036854775808
            int r0 = r0 + 1
            r2 = 1
            goto L_0x001a
        L_0x0014:
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2 = 0
        L_0x001a:
            if (r0 >= r1) goto L_0x0028
            int r6 = r0 + 1
            char r0 = r13.a(r0)
            int r0 = r0 + (-48)
            int r0 = -r0
            long r7 = (long) r0
        L_0x0026:
            r0 = r6
            goto L_0x002a
        L_0x0028:
            r7 = 0
        L_0x002a:
            if (r0 >= r1) goto L_0x0075
            int r6 = r0 + 1
            int r9 = r13.r
            if (r0 < r9) goto L_0x0035
            r0 = 26
            goto L_0x003b
        L_0x0035:
            java.lang.String r9 = r13.q
            char r0 = r9.charAt(r0)
        L_0x003b:
            r9 = 76
            if (r0 == r9) goto L_0x0074
            r9 = 83
            if (r0 == r9) goto L_0x0074
            r9 = 66
            if (r0 != r9) goto L_0x0048
            goto L_0x0074
        L_0x0048:
            int r0 = r0 + (-48)
            r9 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            int r11 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r11 < 0) goto L_0x006a
            r9 = 10
            long r7 = r7 * r9
            long r9 = (long) r0
            long r11 = r4 + r9
            int r0 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r0 < 0) goto L_0x0060
            long r7 = r7 - r9
            goto L_0x0026
        L_0x0060:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.String r1 = r13.l()
            r0.<init>(r1)
            throw r0
        L_0x006a:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.String r1 = r13.l()
            r0.<init>(r1)
            throw r0
        L_0x0074:
            r0 = r6
        L_0x0075:
            if (r2 == 0) goto L_0x0087
            int r1 = r13.k
            int r1 = r1 + r3
            if (r0 <= r1) goto L_0x007d
            return r7
        L_0x007d:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.String r1 = r13.l()
            r0.<init>(r1)
            throw r0
        L_0x0087:
            long r0 = -r7
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.d.h():long");
    }

    public char i() {
        int i = this.e + 1;
        this.e = i;
        char charAt = i >= this.r ? v : this.q.charAt(i);
        this.f2951d = charAt;
        return charAt;
    }

    public final void j() {
        while (true) {
            char c2 = this.f2951d;
            if (!(c2 <= ' ' && (c2 == ' ' || c2 == '\n' || c2 == '\r' || c2 == '\t' || c2 == '\f' || c2 == '\b'))) {
                break;
            }
            i();
        }
        char c3 = this.f2951d;
        if (c3 == '_' || Character.isLetter(c3)) {
            v();
        } else {
            k();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0027, code lost:
        o();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002a, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x010d, code lost:
        v();
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0110, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k() {
        /*
            Method dump skipped, instructions count: 526
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.d.k():void");
    }

    public final String l() {
        char charAt = this.q.charAt((this.k + this.h) - 1);
        int i = this.h;
        if (charAt == 'L' || charAt == 'S' || charAt == 'B' || charAt == 'F' || charAt == 'D') {
            i--;
        }
        return b(this.k, i);
    }

    public boolean m() {
        boolean z2 = false;
        int i = 1;
        if (this.q.startsWith("false", this.e)) {
            i = 5;
        } else if (this.q.startsWith("true", this.e)) {
            z2 = true;
            i = 4;
        } else {
            char c2 = this.f2951d;
            if (c2 == '1') {
                z2 = true;
            } else if (c2 != '0') {
                this.p = -1;
                return false;
            }
        }
        this.e += i;
        this.f2951d = a(this.e);
        return z2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c5, code lost:
        if (r3 != false) goto L_?;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c8, code lost:
        return -r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:?, code lost:
        return r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long n() {
        /*
            r13 = this;
            r0 = 0
            r13.k = r0
            char r1 = r13.f2951d
            r2 = 1
            r3 = 45
            if (r1 != r3) goto L_0x003f
            r0 = -9223372036854775808
            int r3 = r13.k
            int r3 = r3 + r2
            r13.k = r3
            int r3 = r13.e
            int r3 = r3 + r2
            r13.e = r3
            int r4 = r13.r
            if (r3 >= r4) goto L_0x0024
            java.lang.String r4 = r13.q
            char r3 = r4.charAt(r3)
            r13.f2951d = r3
            r3 = 1
            goto L_0x0046
        L_0x0024:
            com.alibaba.fastjson.JSONException r0 = new com.alibaba.fastjson.JSONException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "syntax error, "
            r1.append(r2)
            java.lang.String r2 = r13.d()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x003f:
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0 = r3
            r3 = 0
        L_0x0046:
            r4 = 0
        L_0x0048:
            char r6 = r13.f2951d
            r7 = 48
            if (r6 < r7) goto L_0x00c5
            r7 = 57
            if (r6 > r7) goto L_0x00c5
            int r6 = r6 + (-48)
            r7 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            java.lang.String r9 = ", "
            java.lang.String r10 = "error long value, "
            int r11 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r11 < 0) goto L_0x00a6
            r7 = 10
            long r4 = r4 * r7
            long r6 = (long) r6
            long r11 = r0 + r6
            int r8 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r8 < 0) goto L_0x0087
            long r4 = r4 - r6
            int r6 = r13.k
            int r6 = r6 + r2
            r13.k = r6
            int r6 = r13.e
            int r6 = r6 + r2
            r13.e = r6
            int r7 = r13.r
            if (r6 < r7) goto L_0x007e
            r6 = 26
            goto L_0x0084
        L_0x007e:
            java.lang.String r7 = r13.q
            char r6 = r7.charAt(r6)
        L_0x0084:
            r13.f2951d = r6
            goto L_0x0048
        L_0x0087:
            com.alibaba.fastjson.JSONException r0 = new com.alibaba.fastjson.JSONException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r10)
            r1.append(r4)
            r1.append(r9)
            java.lang.String r2 = r13.d()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x00a6:
            com.alibaba.fastjson.JSONException r0 = new com.alibaba.fastjson.JSONException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r10)
            r1.append(r4)
            r1.append(r9)
            java.lang.String r2 = r13.d()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x00c5:
            if (r3 != 0) goto L_0x00c8
            long r4 = -r4
        L_0x00c8:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.d.n():long");
    }

    public final void o() {
        int i = this.e;
        this.k = i;
        this.i = false;
        if (this.f2951d == '-') {
            this.h++;
            int i2 = i + 1;
            this.e = i2;
            this.f2951d = i2 >= this.r ? v : this.q.charAt(i2);
        }
        while (true) {
            char c2 = this.f2951d;
            if (c2 < '0' || c2 > '9') {
                break;
            }
            this.h++;
            int i3 = this.e + 1;
            this.e = i3;
            this.f2951d = i3 >= this.r ? v : this.q.charAt(i3);
        }
        this.j = false;
        if (this.f2951d == '.') {
            this.h++;
            int i4 = this.e + 1;
            this.e = i4;
            this.f2951d = i4 >= this.r ? v : this.q.charAt(i4);
            this.j = true;
            while (true) {
                char c3 = this.f2951d;
                if (c3 < '0' || c3 > '9') {
                    break;
                }
                this.h++;
                int i5 = this.e + 1;
                this.e = i5;
                this.f2951d = i5 >= this.r ? v : this.q.charAt(i5);
            }
        }
        char c4 = this.f2951d;
        if (c4 == 'L') {
            this.h++;
            i();
        } else if (c4 == 'S') {
            this.h++;
            i();
        } else if (c4 == 'B') {
            this.h++;
            i();
        } else if (c4 == 'F') {
            this.h++;
            i();
            this.j = true;
        } else if (c4 == 'D') {
            this.h++;
            i();
            this.j = true;
        } else if (c4 == 'e' || c4 == 'E') {
            this.h++;
            int i6 = this.e + 1;
            this.e = i6;
            this.f2951d = i6 >= this.r ? v : this.q.charAt(i6);
            char c5 = this.f2951d;
            if (c5 == '+' || c5 == '-') {
                this.h++;
                int i7 = this.e + 1;
                this.e = i7;
                this.f2951d = i7 >= this.r ? v : this.q.charAt(i7);
            }
            while (true) {
                char c6 = this.f2951d;
                if (c6 < '0' || c6 > '9') {
                    break;
                }
                this.h++;
                int i8 = this.e + 1;
                this.e = i8;
                this.f2951d = i8 >= this.r ? v : this.q.charAt(i8);
            }
            char c7 = this.f2951d;
            if (c7 == 'D' || c7 == 'F') {
                this.h++;
                i();
            }
            this.i = true;
            this.j = true;
        }
        if (this.j) {
            this.f2948a = 3;
        } else {
            this.f2948a = 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0215 A[Catch: NumberFormatException -> 0x025d, TryCatch #0 {NumberFormatException -> 0x025d, blocks: (B:116:0x0203, B:121:0x020c, B:122:0x0211, B:124:0x0215, B:127:0x021d, B:129:0x0224, B:130:0x0226, B:133:0x022d, B:136:0x0233, B:138:0x0238, B:141:0x023e, B:143:0x0243, B:145:0x024d, B:147:0x0253), top: B:152:0x01ff }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x022d A[Catch: NumberFormatException -> 0x025d, TryCatch #0 {NumberFormatException -> 0x025d, blocks: (B:116:0x0203, B:121:0x020c, B:122:0x0211, B:124:0x0215, B:127:0x021d, B:129:0x0224, B:130:0x0226, B:133:0x022d, B:136:0x0233, B:138:0x0238, B:141:0x023e, B:143:0x0243, B:145:0x024d, B:147:0x0253), top: B:152:0x01ff }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0238 A[Catch: NumberFormatException -> 0x025d, TryCatch #0 {NumberFormatException -> 0x025d, blocks: (B:116:0x0203, B:121:0x020c, B:122:0x0211, B:124:0x0215, B:127:0x021d, B:129:0x0224, B:130:0x0226, B:133:0x022d, B:136:0x0233, B:138:0x0238, B:141:0x023e, B:143:0x0243, B:145:0x024d, B:147:0x0253), top: B:152:0x01ff }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Number p() {
        /*
            Method dump skipped, instructions count: 640
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.d.p():java.lang.Number");
    }

    public final void q() {
        char c2 = this.f2951d;
        int i = this.e + 1;
        int indexOf = this.q.indexOf(c2, i);
        if (indexOf != -1) {
            int i2 = indexOf - i;
            char[] a2 = a(this.e + 1, i2);
            boolean z2 = false;
            while (i2 > 0 && a2[i2 - 1] == '\\') {
                int i3 = 1;
                for (int i4 = i2 - 2; i4 >= 0 && a2[i4] == '\\'; i4--) {
                    i3++;
                }
                if (i3 % 2 == 0) {
                    break;
                }
                int indexOf2 = this.q.indexOf(c2, indexOf + 1);
                int i5 = (indexOf2 - indexOf) + i2;
                if (i5 >= a2.length) {
                    int length = (a2.length * 3) / 2;
                    if (length < i5) {
                        length = i5;
                    }
                    char[] cArr = new char[length];
                    System.arraycopy(a2, 0, cArr, 0, a2.length);
                    a2 = cArr;
                }
                this.q.getChars(indexOf, indexOf2, a2, i2);
                indexOf = indexOf2;
                i2 = i5;
                z2 = true;
            }
            if (!z2) {
                for (int i6 = 0; i6 < i2; i6++) {
                    if (a2[i6] == '\\') {
                        z2 = true;
                    }
                }
            }
            this.g = a2;
            this.h = i2;
            this.k = this.e;
            this.l = z2;
            this.e = indexOf + 1;
            int i7 = this.e;
            this.f2951d = i7 >= this.r ? v : this.q.charAt(i7);
            this.f2948a = 4;
            return;
        }
        throw new JSONException("unclosed str, " + d());
    }

    protected void r() {
        i();
        char c2 = this.f2951d;
        if (c2 == '/') {
            do {
                i();
            } while (this.f2951d != '\n');
            i();
        } else if (c2 == '*') {
            i();
            while (true) {
                char c3 = this.f2951d;
                if (c3 == 26) {
                    return;
                }
                if (c3 == '*') {
                    i();
                    if (this.f2951d == '/') {
                        i();
                        return;
                    }
                } else {
                    i();
                }
            }
        } else {
            throw new JSONException("invalid comment");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void s() {
        while (true) {
            char c2 = this.f2951d;
            if (c2 > '/') {
                return;
            }
            if (c2 == ' ' || c2 == '\r' || c2 == '\n' || c2 == '\t' || c2 == '\f' || c2 == '\b') {
                i();
            } else if (c2 == '/') {
                r();
            } else {
                return;
            }
        }
    }

    public final String t() {
        if (this.l) {
            return a(this.g, this.h);
        }
        return b(this.k + 1, this.h);
    }

    public final int u() {
        return this.f2948a;
    }

    public d(char[] cArr, int i) {
        this(cArr, i, a.DEFAULT_PARSER_FEATURE);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00b4 A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x00b1 -> B:50:0x00b2). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float g(long r18) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.d.g(long):float");
    }

    public d(char[] cArr, int i, int i2) {
        this(new String(cArr, 0, i), i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00ba A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00b7 -> B:51:0x00b8). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final double d(long r18) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.d.d(long):double");
    }

    public d(String str, int i) {
        this.f2950c = a.DEFAULT_PARSER_FEATURE;
        boolean z2 = false;
        this.i = false;
        this.j = false;
        this.m = a.defaultTimeZone;
        this.n = a.defaultLocale;
        String str2 = null;
        this.o = null;
        this.p = 0;
        this.g = C.get();
        if (this.g == null) {
            this.g = new char[512];
        }
        this.f2950c = i;
        this.q = str;
        this.r = this.q.length();
        this.e = -1;
        int i2 = this.e + 1;
        this.e = i2;
        this.f2951d = i2 >= this.r ? v : this.q.charAt(i2);
        if (this.f2951d == 65279) {
            i();
        }
        this.s = (Feature.InitStringFieldAsEmpty.mask & i) != 0 ? "" : str2;
        this.t = (Feature.DisableCircularReferenceDetect.mask & i) != 0 ? true : z2;
    }

    public final void b(int i) {
        this.h = 0;
        while (true) {
            if (i != 2) {
                char c2 = v;
                if (i == 4) {
                    char c3 = this.f2951d;
                    if (c3 == '\"') {
                        this.f2949b = this.e;
                        q();
                        return;
                    } else if (c3 >= '0' && c3 <= '9') {
                        this.f2949b = this.e;
                        o();
                        return;
                    } else if (this.f2951d == '{') {
                        this.f2948a = 12;
                        int i2 = this.e + 1;
                        this.e = i2;
                        if (i2 < this.r) {
                            c2 = this.q.charAt(i2);
                        }
                        this.f2951d = c2;
                        return;
                    }
                } else if (i == 12) {
                    char c4 = this.f2951d;
                    if (c4 == '{') {
                        this.f2948a = 12;
                        int i3 = this.e + 1;
                        this.e = i3;
                        if (i3 < this.r) {
                            c2 = this.q.charAt(i3);
                        }
                        this.f2951d = c2;
                        return;
                    } else if (c4 == '[') {
                        this.f2948a = 14;
                        int i4 = this.e + 1;
                        this.e = i4;
                        if (i4 < this.r) {
                            c2 = this.q.charAt(i4);
                        }
                        this.f2951d = c2;
                        return;
                    }
                } else if (i != 18) {
                    if (i != 20) {
                        switch (i) {
                            case 14:
                                char c5 = this.f2951d;
                                if (c5 == '[') {
                                    this.f2948a = 14;
                                    i();
                                    return;
                                } else if (c5 == '{') {
                                    this.f2948a = 12;
                                    i();
                                    return;
                                }
                                break;
                            case 15:
                                if (this.f2951d == ']') {
                                    this.f2948a = 15;
                                    i();
                                    return;
                                }
                                break;
                            case 16:
                                char c6 = this.f2951d;
                                if (c6 == ',') {
                                    this.f2948a = 16;
                                    int i5 = this.e + 1;
                                    this.e = i5;
                                    if (i5 < this.r) {
                                        c2 = this.q.charAt(i5);
                                    }
                                    this.f2951d = c2;
                                    return;
                                } else if (c6 == '}') {
                                    this.f2948a = 13;
                                    int i6 = this.e + 1;
                                    this.e = i6;
                                    if (i6 < this.r) {
                                        c2 = this.q.charAt(i6);
                                    }
                                    this.f2951d = c2;
                                    return;
                                } else if (c6 == ']') {
                                    this.f2948a = 15;
                                    int i7 = this.e + 1;
                                    this.e = i7;
                                    if (i7 < this.r) {
                                        c2 = this.q.charAt(i7);
                                    }
                                    this.f2951d = c2;
                                    return;
                                } else if (c6 == 26) {
                                    this.f2948a = 20;
                                    return;
                                }
                                break;
                        }
                    }
                    if (this.f2951d == 26) {
                        this.f2948a = 20;
                        return;
                    }
                } else {
                    j();
                    return;
                }
            } else {
                char c7 = this.f2951d;
                if (c7 < '0' || c7 > '9') {
                    char c8 = this.f2951d;
                    if (c8 == '\"') {
                        this.f2949b = this.e;
                        q();
                        return;
                    } else if (c8 == '[') {
                        this.f2948a = 14;
                        i();
                        return;
                    } else if (c8 == '{') {
                        this.f2948a = 12;
                        i();
                        return;
                    }
                } else {
                    this.f2949b = this.e;
                    o();
                    return;
                }
            }
            char c9 = this.f2951d;
            if (c9 == ' ' || c9 == '\n' || c9 == '\r' || c9 == '\t' || c9 == '\f' || c9 == '\b') {
                i();
            } else {
                k();
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:163:0x0295, code lost:
        r20.p = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0298, code lost:
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e8, code lost:
        r20.p = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00ea, code lost:
        return r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:86:0x012f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x013c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x012a -> B:85:0x012d). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float[][] i(long r21) {
        /*
            Method dump skipped, instructions count: 665
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.d.i(long):float[][]");
    }

    public long l(long j) {
        int i;
        char charAt;
        boolean z2 = false;
        this.p = 0;
        int o = o(j);
        if (o == 0) {
            return 0L;
        }
        int i2 = o + 1;
        int i3 = this.e + o;
        char charAt2 = i3 >= this.r ? v : this.q.charAt(i3);
        boolean z3 = charAt2 == '\"';
        if (z3) {
            i2++;
            int i4 = this.e + i2;
            charAt2 = i4 >= this.r ? v : this.q.charAt(i4);
        }
        if (charAt2 == '-') {
            z2 = true;
        }
        if (z2) {
            i2++;
            int i5 = this.e + i2;
            charAt2 = i5 >= this.r ? v : this.q.charAt(i5);
        }
        if (charAt2 < '0' || charAt2 > '9') {
            this.p = -1;
            return 0L;
        }
        long j2 = charAt2 - '0';
        while (true) {
            i = i2 + 1;
            int i6 = this.e + i2;
            charAt = i6 >= this.r ? v : this.q.charAt(i6);
            if (charAt < '0' || charAt > '9') {
                break;
            }
            j2 = (j2 * 10) + (charAt - '0');
            i2 = i;
        }
        if (charAt == '.') {
            this.p = -1;
            return 0L;
        }
        if (charAt == '\"') {
            if (!z3) {
                this.p = -1;
                return 0L;
            }
            i++;
            int i7 = this.e + i;
            charAt = i7 >= this.r ? v : this.q.charAt(i7);
        }
        if (j2 < 0) {
            this.p = -1;
            return 0L;
        } else if (charAt == ',') {
            this.e += i - 1;
            int i8 = this.e + 1;
            this.e = i8;
            this.f2951d = i8 >= this.r ? v : this.q.charAt(i8);
            this.p = 3;
            this.f2948a = 16;
            return z2 ? -j2 : j2;
        } else if (charAt == '}') {
            int i9 = i + 1;
            char a2 = a(this.e + i);
            if (a2 == ',') {
                this.f2948a = 16;
                this.e += i9 - 1;
                int i10 = this.e + 1;
                this.e = i10;
                this.f2951d = i10 >= this.r ? v : this.q.charAt(i10);
            } else if (a2 == ']') {
                this.f2948a = 15;
                this.e += i9 - 1;
                int i11 = this.e + 1;
                this.e = i11;
                this.f2951d = i11 >= this.r ? v : this.q.charAt(i11);
            } else if (a2 == '}') {
                this.f2948a = 13;
                this.e += i9 - 1;
                int i12 = this.e + 1;
                this.e = i12;
                this.f2951d = i12 >= this.r ? v : this.q.charAt(i12);
            } else if (a2 == 26) {
                this.f2948a = 20;
                this.e += i9 - 1;
                this.f2951d = v;
            } else {
                this.p = -1;
                return 0L;
            }
            this.p = 4;
            return z2 ? -j2 : j2;
        } else {
            this.p = -1;
            return 0L;
        }
    }

    public final boolean a(Feature feature) {
        return (feature.mask & this.f2950c) != 0;
    }

    public final void a(char c2) {
        this.h = 0;
        while (true) {
            char c3 = this.f2951d;
            if (c3 == c2) {
                int i = this.e + 1;
                this.e = i;
                this.f2951d = i >= this.r ? v : this.q.charAt(i);
                k();
                return;
            } else if (c3 == ' ' || c3 == '\n' || c3 == '\r' || c3 == '\t' || c3 == '\f' || c3 == '\b') {
                i();
            } else {
                throw new JSONException("not match " + c2 + " - " + this.f2951d);
            }
        }
    }

    public int j(long j) {
        int i;
        char charAt;
        char c2;
        int i2;
        this.p = 0;
        int o = o(j);
        if (o == 0) {
            return 0;
        }
        int i3 = o + 1;
        int i4 = this.e + o;
        int i5 = this.r;
        char c3 = v;
        char charAt2 = i4 >= i5 ? v : this.q.charAt(i4);
        boolean z2 = charAt2 == '\"';
        if (z2) {
            i3++;
            int i6 = this.e + i3;
            charAt2 = i6 >= this.r ? v : this.q.charAt(i6);
            z2 = true;
        }
        boolean z3 = charAt2 == '-';
        if (z3) {
            i3++;
            int i7 = this.e + i3;
            charAt2 = i7 >= this.r ? v : this.q.charAt(i7);
        }
        if (charAt2 < '0' || charAt2 > '9') {
            this.p = -1;
            return 0;
        }
        int i8 = charAt2 - '0';
        while (true) {
            i = i3 + 1;
            int i9 = this.e + i3;
            charAt = i9 >= this.r ? v : this.q.charAt(i9);
            if (charAt < '0' || charAt > '9') {
                break;
            }
            i8 = (i8 * 10) + (charAt - '0');
            i3 = i;
        }
        if (charAt == '.') {
            this.p = -1;
            return 0;
        }
        if (charAt != '\"') {
            c2 = charAt;
            i2 = i;
        } else if (!z2) {
            this.p = -1;
            return 0;
        } else {
            i2 = i + 1;
            int i10 = this.e + i;
            c2 = i10 >= this.r ? v : this.q.charAt(i10);
        }
        if (i8 < 0) {
            this.p = -1;
            return 0;
        }
        while (c2 != ',') {
            if (c2 <= ' ' && (c2 == ' ' || c2 == '\n' || c2 == '\r' || c2 == '\t' || c2 == '\f' || c2 == '\b')) {
                i2++;
                int i11 = this.e + i2;
                c2 = i11 >= this.r ? v : this.q.charAt(i11);
            } else if (c2 == '}') {
                int i12 = i2 + 1;
                char a2 = a(this.e + i2);
                if (a2 == ',') {
                    this.f2948a = 16;
                    this.e += i12 - 1;
                    int i13 = this.e + 1;
                    this.e = i13;
                    if (i13 < this.r) {
                        c3 = this.q.charAt(i13);
                    }
                    this.f2951d = c3;
                } else if (a2 == ']') {
                    this.f2948a = 15;
                    this.e += i12 - 1;
                    int i14 = this.e + 1;
                    this.e = i14;
                    if (i14 < this.r) {
                        c3 = this.q.charAt(i14);
                    }
                    this.f2951d = c3;
                } else if (a2 == '}') {
                    this.f2948a = 13;
                    this.e += i12 - 1;
                    int i15 = this.e + 1;
                    this.e = i15;
                    if (i15 < this.r) {
                        c3 = this.q.charAt(i15);
                    }
                    this.f2951d = c3;
                } else if (a2 == 26) {
                    this.f2948a = 20;
                    this.e += i12 - 1;
                    this.f2951d = v;
                } else {
                    this.p = -1;
                    return 0;
                }
                this.p = 4;
                return z3 ? -i8 : i8;
            } else {
                this.p = -1;
                return 0;
            }
        }
        this.e += i2 - 1;
        int i16 = this.e + 1;
        this.e = i16;
        if (i16 < this.r) {
            c3 = this.q.charAt(i16);
        }
        this.f2951d = c3;
        this.p = 3;
        this.f2948a = 16;
        return z3 ? -i8 : i8;
    }

    public String m(long j) {
        String str;
        this.p = 0;
        int o = o(j);
        if (o == 0) {
            return null;
        }
        int i = o + 1;
        int i2 = this.e + o;
        if (i2 >= this.r) {
            throw new JSONException("unclosed str, " + d());
        } else if (this.q.charAt(i2) != '\"') {
            this.p = -1;
            return this.s;
        } else {
            int i3 = this.e + i;
            int indexOf = this.q.indexOf(34, i3);
            if (indexOf != -1) {
                if (B) {
                    str = this.q.substring(i3, indexOf);
                } else {
                    int i4 = indexOf - i3;
                    str = new String(a(this.e + i, i4), 0, i4);
                }
                if (str.indexOf(92) != -1) {
                    boolean z2 = false;
                    while (true) {
                        int i5 = indexOf - 1;
                        int i6 = 0;
                        while (i5 >= 0 && this.q.charAt(i5) == '\\') {
                            i6++;
                            i5--;
                            z2 = true;
                        }
                        if (i6 % 2 == 0) {
                            break;
                        }
                        indexOf = this.q.indexOf(34, indexOf + 1);
                        z2 = z2;
                    }
                    int i7 = indexOf - i3;
                    char[] a2 = a(this.e + i, i7);
                    if (z2) {
                        str = a(a2, i7);
                    } else {
                        str = new String(a2, 0, i7);
                        if (str.indexOf(92) != -1) {
                            str = a(a2, i7);
                        }
                    }
                }
                int i8 = indexOf + 1;
                int i9 = this.r;
                char c2 = v;
                char charAt = i8 >= i9 ? v : this.q.charAt(i8);
                if (charAt == ',') {
                    this.e = i8;
                    int i10 = this.e + 1;
                    this.e = i10;
                    if (i10 < this.r) {
                        c2 = this.q.charAt(i10);
                    }
                    this.f2951d = c2;
                    this.p = 3;
                    this.f2948a = 16;
                    return str;
                } else if (charAt == '}') {
                    int i11 = i8 + 1;
                    char charAt2 = i11 >= this.r ? v : this.q.charAt(i11);
                    if (charAt2 == ',') {
                        this.f2948a = 16;
                        this.e = i11;
                        i();
                    } else if (charAt2 == ']') {
                        this.f2948a = 15;
                        this.e = i11;
                        i();
                    } else if (charAt2 == '}') {
                        this.f2948a = 13;
                        this.e = i11;
                        i();
                    } else if (charAt2 == 26) {
                        this.f2948a = 20;
                        this.e = i11;
                        this.f2951d = v;
                    } else {
                        this.p = -1;
                        return this.s;
                    }
                    this.p = 4;
                    return str;
                } else {
                    this.p = -1;
                    return this.s;
                }
            } else {
                throw new JSONException("unclosed str, " + d());
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x0219, code lost:
        r18.p = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x021c, code lost:
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00d1, code lost:
        r18.p = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00d3, code lost:
        return r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0118 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0125  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x0113 -> B:83:0x0116). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float[] h(long r19) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.d.h(long):float[]");
    }

    public Date c(long j) {
        int i;
        char c2;
        Date date;
        int i2;
        char charAt;
        this.p = 0;
        int o = o(j);
        if (o == 0) {
            return null;
        }
        int i3 = this.e;
        char c3 = this.f2951d;
        int i4 = o + 1;
        int i5 = o + i3;
        int i6 = this.r;
        char c4 = v;
        char charAt2 = i5 >= i6 ? v : this.q.charAt(i5);
        if (charAt2 == '\"') {
            int i7 = this.e;
            int i8 = i7 + i4;
            int i9 = i4 + 1;
            int i10 = i7 + i4;
            if (i10 < this.r) {
                this.q.charAt(i10);
            }
            int indexOf = this.q.indexOf(34, this.e + i9);
            if (indexOf != -1) {
                int i11 = indexOf - i8;
                this.e = i8;
                if (a(false, i11)) {
                    date = this.o.getTime();
                    int i12 = i9 + i11;
                    i = i12 + 1;
                    c2 = a(i12 + i3);
                    this.e = i3;
                } else {
                    this.e = i3;
                    this.p = -1;
                    return null;
                }
            } else {
                throw new JSONException("unclosed str");
            }
        } else if (charAt2 < '0' || charAt2 > '9') {
            this.p = -1;
            return null;
        } else {
            long j2 = charAt2 - '0';
            while (true) {
                i2 = i4 + 1;
                int i13 = this.e + i4;
                charAt = i13 >= this.r ? v : this.q.charAt(i13);
                if (charAt < '0' || charAt > '9') {
                    break;
                }
                j2 = (j2 * 10) + (charAt - '0');
                i4 = i2;
            }
            if (charAt == '.') {
                this.p = -1;
                return null;
            }
            if (charAt == '\"') {
                i = i2 + 1;
                int i14 = this.e + i2;
                c2 = i14 >= this.r ? v : this.q.charAt(i14);
            } else {
                c2 = charAt;
                i = i2;
            }
            if (j2 < 0) {
                this.p = -1;
                return null;
            }
            date = new Date(j2);
        }
        if (c2 == ',') {
            this.e += i - 1;
            int i15 = this.e + 1;
            this.e = i15;
            if (i15 < this.r) {
                c4 = this.q.charAt(i15);
            }
            this.f2951d = c4;
            this.p = 3;
            this.f2948a = 16;
            return date;
        } else if (c2 == '}') {
            int i16 = i + 1;
            char a2 = a(this.e + i);
            if (a2 == ',') {
                this.f2948a = 16;
                this.e += i16 - 1;
                int i17 = this.e + 1;
                this.e = i17;
                if (i17 < this.r) {
                    c4 = this.q.charAt(i17);
                }
                this.f2951d = c4;
            } else if (a2 == ']') {
                this.f2948a = 15;
                this.e += i16 - 1;
                int i18 = this.e + 1;
                this.e = i18;
                if (i18 < this.r) {
                    c4 = this.q.charAt(i18);
                }
                this.f2951d = c4;
            } else if (a2 == '}') {
                this.f2948a = 13;
                this.e += i16 - 1;
                int i19 = this.e + 1;
                this.e = i19;
                if (i19 < this.r) {
                    c4 = this.q.charAt(i19);
                }
                this.f2951d = c4;
            } else if (a2 == 26) {
                this.f2948a = 20;
                this.e += i16 - 1;
                this.f2951d = v;
            } else {
                this.e = i3;
                this.f2951d = c3;
                this.p = -1;
                return null;
            }
            this.p = 4;
            return date;
        } else {
            this.e = i3;
            this.f2951d = c3;
            this.p = -1;
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x0219, code lost:
        r18.p = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x021c, code lost:
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00d1, code lost:
        r18.p = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00d3, code lost:
        return r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0118 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0125  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x0113 -> B:83:0x0116). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final double[] e(long r19) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.d.e(long):double[]");
    }

    protected char a(int i) {
        return i >= this.r ? v : this.q.charAt(i);
    }

    public long n(long j) {
        this.p = 0;
        int o = o(j);
        if (o == 0) {
            return 0L;
        }
        int i = o + 1;
        int i2 = this.e + o;
        int i3 = this.r;
        char c2 = v;
        if ((i2 >= i3 ? v : this.q.charAt(i2)) != '\"') {
            this.p = -1;
            return 0L;
        }
        long j2 = -3750763034362895579L;
        while (true) {
            int i4 = i + 1;
            int i5 = this.e + i;
            char charAt = i5 >= this.r ? v : this.q.charAt(i5);
            if (charAt == '\"') {
                int i6 = i4 + 1;
                int i7 = this.e + i4;
                char charAt2 = i7 >= this.r ? v : this.q.charAt(i7);
                if (charAt2 == ',') {
                    this.e += i6 - 1;
                    int i8 = this.e + 1;
                    this.e = i8;
                    if (i8 < this.r) {
                        c2 = this.q.charAt(i8);
                    }
                    this.f2951d = c2;
                    this.p = 3;
                    return j2;
                } else if (charAt2 == '}') {
                    int i9 = i6 + 1;
                    int i10 = this.e + i6;
                    char charAt3 = i10 >= this.r ? v : this.q.charAt(i10);
                    if (charAt3 == ',') {
                        this.f2948a = 16;
                        this.e += i9 - 1;
                        i();
                    } else if (charAt3 == ']') {
                        this.f2948a = 15;
                        this.e += i9 - 1;
                        i();
                    } else if (charAt3 == '}') {
                        this.f2948a = 13;
                        this.e += i9 - 1;
                        i();
                    } else if (charAt3 == 26) {
                        this.f2948a = 20;
                        this.e += i9 - 1;
                        this.f2951d = v;
                    } else {
                        this.p = -1;
                        return 0L;
                    }
                    this.p = 4;
                    return j2;
                } else {
                    this.p = -1;
                    return 0L;
                }
            } else {
                j2 = (j2 ^ charAt) * 1099511628211L;
                if (charAt == '\\') {
                    this.p = -1;
                    return 0L;
                }
                i = i4;
            }
        }
    }

    public final String a(n nVar) {
        char c2;
        while (true) {
            c2 = this.f2951d;
            if (c2 != ' ' && c2 != '\n' && c2 != '\r' && c2 != '\t' && c2 != '\f' && c2 != '\b') {
                break;
            }
            i();
        }
        if (c2 == '\"') {
            return a(nVar, Typography.quote);
        }
        if (c2 == '\'') {
            return a(nVar, '\'');
        }
        if (c2 == '}') {
            i();
            this.f2948a = 13;
            return null;
        } else if (c2 == ',') {
            i();
            this.f2948a = 16;
            return null;
        } else if (c2 != 26) {
            return b(nVar);
        } else {
            this.f2948a = 20;
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:163:0x0294, code lost:
        r20.p = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0297, code lost:
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e7, code lost:
        r20.p = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00e9, code lost:
        return r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:86:0x012e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x013b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x0129 -> B:85:0x012c). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final double[][] f(long r21) {
        /*
            Method dump skipped, instructions count: 667
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.d.f(long):double[][]");
    }

    public String a(n nVar, char c2) {
        String str;
        int i = this.e + 1;
        int indexOf = this.q.indexOf(c2, i);
        if (indexOf != -1) {
            int i2 = indexOf - i;
            char[] a2 = a(this.e + 1, i2);
            int i3 = indexOf;
            boolean z2 = false;
            while (i2 > 0 && a2[i2 - 1] == '\\') {
                int i4 = 1;
                for (int i5 = i2 - 2; i5 >= 0 && a2[i5] == '\\'; i5--) {
                    i4++;
                }
                if (i4 % 2 == 0) {
                    break;
                }
                int indexOf2 = this.q.indexOf(c2, i3 + 1);
                int i6 = (indexOf2 - i3) + i2;
                if (i6 >= a2.length) {
                    int length = (a2.length * 3) / 2;
                    if (length < i6) {
                        length = i6;
                    }
                    char[] cArr = new char[length];
                    System.arraycopy(a2, 0, cArr, 0, a2.length);
                    a2 = cArr;
                }
                this.q.getChars(i3, indexOf2, a2, i2);
                i3 = indexOf2;
                i2 = i6;
                z2 = true;
            }
            if (!z2) {
                int i7 = 0;
                for (int i8 = 0; i8 < i2; i8++) {
                    char c3 = a2[i8];
                    i7 = (i7 * 31) + c3;
                    if (c3 == '\\') {
                        z2 = true;
                    }
                }
                if (z2) {
                    str = a(a2, i2);
                } else {
                    str = i2 < 20 ? nVar.a(a2, 0, i2, i7) : new String(a2, 0, i2);
                }
            } else {
                str = a(a2, i2);
            }
            this.e = i3 + 1;
            int i9 = this.e;
            this.f2951d = i9 >= this.r ? v : this.q.charAt(i9);
            return str;
        }
        throw new JSONException("unclosed str, " + d());
    }

    private static String a(char[] cArr, int i) {
        char[] cArr2 = new char[i];
        int i2 = 0;
        int i3 = 0;
        while (i2 < i) {
            char c2 = cArr[i2];
            if (c2 != '\\') {
                i3++;
                cArr2[i3] = c2;
            } else {
                i2++;
                char c3 = cArr[i2];
                if (c3 == '\"') {
                    i3++;
                    cArr2[i3] = Typography.quote;
                } else if (c3 != '\'') {
                    if (c3 != 'F') {
                        if (c3 == '\\') {
                            i3++;
                            cArr2[i3] = '\\';
                        } else if (c3 == 'b') {
                            i3++;
                            cArr2[i3] = '\b';
                        } else if (c3 != 'f') {
                            if (c3 == 'n') {
                                i3++;
                                cArr2[i3] = '\n';
                            } else if (c3 == 'r') {
                                i3++;
                                cArr2[i3] = '\r';
                            } else if (c3 != 'x') {
                                switch (c3) {
                                    case '/':
                                        i3++;
                                        cArr2[i3] = '/';
                                        break;
                                    case '0':
                                        i3++;
                                        cArr2[i3] = 0;
                                        break;
                                    case '1':
                                        i3++;
                                        cArr2[i3] = 1;
                                        break;
                                    case '2':
                                        i3++;
                                        cArr2[i3] = 2;
                                        break;
                                    case '3':
                                        i3++;
                                        cArr2[i3] = 3;
                                        break;
                                    case '4':
                                        i3++;
                                        cArr2[i3] = 4;
                                        break;
                                    case '5':
                                        i3++;
                                        cArr2[i3] = 5;
                                        break;
                                    case '6':
                                        i3++;
                                        cArr2[i3] = 6;
                                        break;
                                    case '7':
                                        i3++;
                                        cArr2[i3] = 7;
                                        break;
                                    default:
                                        switch (c3) {
                                            case 't':
                                                i3++;
                                                cArr2[i3] = '\t';
                                                break;
                                            case 'u':
                                                i3++;
                                                int i4 = i2 + 1;
                                                int i5 = i4 + 1;
                                                int i6 = i5 + 1;
                                                i2 = i6 + 1;
                                                cArr2[i3] = (char) Integer.parseInt(new String(new char[]{cArr[i4], cArr[i5], cArr[i6], cArr[i2]}), 16);
                                                break;
                                            case 'v':
                                                i3++;
                                                cArr2[i3] = 11;
                                                break;
                                            default:
                                                throw new JSONException("unclosed.str.lit");
                                        }
                                }
                            } else {
                                i3++;
                                int[] iArr = D;
                                int i7 = i2 + 1;
                                i2 = i7 + 1;
                                cArr2[i3] = (char) ((iArr[cArr[i7]] * 16) + iArr[cArr[i2]]);
                            }
                        }
                    }
                    i3++;
                    cArr2[i3] = '\f';
                } else {
                    i3++;
                    cArr2[i3] = '\'';
                }
            }
            i2++;
        }
        return new String(cArr2, 0, i3);
    }

    private int o(long j) {
        char c2 = this.f2951d;
        int i = 1;
        while (c2 != '\"' && c2 != '\'') {
            if (c2 == ' ' || c2 == '\n' || c2 == '\r' || c2 == '\t' || c2 == '\f' || c2 == '\b') {
                i++;
                int i2 = this.e + i;
                c2 = i2 >= this.r ? v : this.q.charAt(i2);
            } else {
                this.u = 0L;
                this.p = -2;
                return 0;
            }
        }
        long j2 = -3750763034362895579L;
        int i3 = this.e + i;
        while (true) {
            if (i3 >= this.r) {
                break;
            }
            char charAt = this.q.charAt(i3);
            if (charAt == c2) {
                i += (i3 - this.e) - i;
                break;
            }
            j2 = 1099511628211L * (charAt ^ j2);
            i3++;
        }
        if (j2 != j) {
            this.u = j2;
            this.p = -2;
            return 0;
        }
        int i4 = i + 1;
        int i5 = this.e + i4;
        char charAt2 = i5 >= this.r ? v : this.q.charAt(i5);
        while (charAt2 != ':') {
            if (charAt2 > ' ' || !(charAt2 == ' ' || charAt2 == '\n' || charAt2 == '\r' || charAt2 == '\t' || charAt2 == '\f' || charAt2 == '\b')) {
                throw new JSONException("match feild error expect ':'");
            }
            i4++;
            int i6 = this.e + i4;
            charAt2 = i6 >= this.r ? v : this.q.charAt(i6);
        }
        return i4 + 1;
    }

    public final String b(n nVar) {
        int i = this.f2951d;
        boolean[] zArr = G;
        if (i >= zArr.length || zArr[i]) {
            this.k = this.e;
            this.h = 1;
            while (true) {
                char i2 = i();
                boolean[] zArr2 = H;
                if (i2 < zArr2.length && !zArr2[i2]) {
                    break;
                }
                i = (i * 31) + i2;
                this.h++;
            }
            this.f2951d = a(this.e);
            this.f2948a = 18;
            if (this.h != 4 || !this.q.startsWith("null", this.k)) {
                return nVar.a(this.q, this.k, this.h, i);
            }
            return null;
        }
        throw new JSONException("illegal identifier : " + this.f2951d + ", " + d());
    }

    public final int[] k(long j) {
        int[] iArr;
        int i;
        int i2;
        char c2;
        int i3;
        boolean z2;
        int i4;
        this.p = 0;
        int o = o(j);
        int[] iArr2 = null;
        if (o == 0) {
            return null;
        }
        int i5 = o + 1;
        int i6 = this.e + o;
        if ((i6 >= this.r ? v : this.q.charAt(i6)) != '[') {
            this.p = -1;
            return null;
        }
        int i7 = i5 + 1;
        int i8 = this.e + i5;
        char charAt = i8 >= this.r ? v : this.q.charAt(i8);
        int[] iArr3 = new int[16];
        if (charAt == ']') {
            i = i7 + 1;
            int i9 = this.e + i7;
            c2 = i9 >= this.r ? v : this.q.charAt(i9);
            i2 = 0;
            iArr = iArr3;
        } else {
            iArr = iArr3;
            int i10 = 0;
            while (true) {
                if (charAt == '-') {
                    i3 = i7 + 1;
                    int i11 = this.e + i7;
                    charAt = i11 >= this.r ? v : this.q.charAt(i11);
                    z2 = true;
                } else {
                    i3 = i7;
                    z2 = false;
                }
                if (charAt >= '0') {
                    if (charAt > '9') {
                        i4 = -1;
                        iArr2 = null;
                        break;
                    }
                    int i12 = charAt - '0';
                    while (true) {
                        i7 = i3 + 1;
                        int i13 = this.e + i3;
                        charAt = i13 >= this.r ? v : this.q.charAt(i13);
                        if (charAt < '0' || charAt > '9') {
                            break;
                        }
                        i12 = (i12 * 10) + (charAt - '0');
                        i3 = i7;
                    }
                    if (i10 >= iArr.length) {
                        int[] iArr4 = new int[(iArr.length * 3) / 2];
                        System.arraycopy(iArr, 0, iArr4, 0, i10);
                        iArr = iArr4;
                    }
                    i2 = i10 + 1;
                    if (z2) {
                        i12 = -i12;
                    }
                    iArr[i10] = i12;
                    if (charAt == ',') {
                        i7++;
                        int i14 = this.e + i7;
                        charAt = i14 >= this.r ? v : this.q.charAt(i14);
                    } else if (charAt == ']') {
                        i = i7 + 1;
                        int i15 = this.e + i7;
                        c2 = i15 >= this.r ? v : this.q.charAt(i15);
                    }
                    iArr2 = null;
                    i10 = i2;
                } else {
                    i4 = -1;
                    break;
                }
            }
            this.p = i4;
            return iArr2;
        }
        if (i2 != iArr.length) {
            int[] iArr5 = new int[i2];
            System.arraycopy(iArr, 0, iArr5, 0, i2);
            iArr = iArr5;
        }
        if (c2 == ',') {
            this.e += i - 1;
            i();
            this.p = 3;
            this.f2948a = 16;
            return iArr;
        } else if (c2 == '}') {
            int i16 = i + 1;
            char a2 = a(this.e + i);
            if (a2 == ',') {
                this.f2948a = 16;
                this.e += i16 - 1;
                i();
            } else if (a2 == ']') {
                this.f2948a = 15;
                this.e += i16 - 1;
                i();
            } else if (a2 == '}') {
                this.f2948a = 13;
                this.e += i16 - 1;
                i();
            } else if (a2 == 26) {
                this.e += i16 - 1;
                this.f2948a = 20;
                this.f2951d = v;
            } else {
                this.p = -1;
                return null;
            }
            this.p = 4;
            return iArr;
        } else {
            this.p = -1;
            return null;
        }
    }

    public byte[] a() {
        return a(this.q, this.k + 1, this.h);
    }

    final char[] a(int i, int i2) {
        char[] cArr = this.g;
        if (i2 < cArr.length) {
            this.q.getChars(i, i2 + i, cArr, 0);
            return this.g;
        }
        char[] cArr2 = new char[i2];
        this.g = cArr2;
        this.q.getChars(i, i2 + i, cArr2, 0);
        return cArr2;
    }

    public String b(char c2) {
        String str;
        int i = this.e + 1;
        int indexOf = this.q.indexOf(c2, i);
        if (indexOf != -1) {
            if (B) {
                str = this.q.substring(i, indexOf);
            } else {
                int i2 = indexOf - i;
                str = new String(a(this.e + 1, i2), 0, i2);
            }
            if (str.indexOf(92) != -1) {
                while (true) {
                    int i3 = 0;
                    for (int i4 = indexOf - 1; i4 >= 0 && this.q.charAt(i4) == '\\'; i4--) {
                        i3++;
                    }
                    if (i3 % 2 == 0) {
                        break;
                    }
                    indexOf = this.q.indexOf(c2, indexOf + 1);
                }
                int i5 = indexOf - i;
                str = a(a(this.e + 1, i5), i5);
            }
            this.e = indexOf + 1;
            int i6 = this.e;
            this.f2951d = i6 >= this.r ? v : this.q.charAt(i6);
            return str;
        }
        throw new JSONException("unclosed str, " + d());
    }

    public final Number a(boolean z2) {
        char[] cArr;
        boolean z3;
        int i = (this.k + this.h) - 1;
        char charAt = i >= this.r ? v : this.q.charAt(i);
        try {
            if (charAt == 'F') {
                return Float.valueOf(Float.parseFloat(l()));
            }
            if (charAt == 'D') {
                return Double.valueOf(Double.parseDouble(l()));
            }
            if (z2) {
                return c();
            }
            char charAt2 = this.q.charAt((this.k + this.h) - 1);
            int i2 = this.h;
            if (charAt2 == 'L' || charAt2 == 'S' || charAt2 == 'B' || charAt2 == 'F' || charAt2 == 'D') {
                i2--;
            }
            int i3 = this.k;
            int i4 = 0;
            if (i2 < this.g.length) {
                this.q.getChars(i3, i3 + i2, this.g, 0);
                cArr = this.g;
            } else {
                char[] cArr2 = new char[i2];
                this.q.getChars(i3, i3 + i2, cArr2, 0);
                cArr = cArr2;
            }
            if (i2 > 9 || this.i) {
                return Double.valueOf(Double.parseDouble(new String(cArr, 0, i2)));
            }
            char c2 = cArr[0];
            int i5 = 2;
            if (c2 == '-') {
                c2 = cArr[1];
                z3 = true;
            } else if (c2 == '+') {
                c2 = cArr[1];
                z3 = false;
            } else {
                z3 = false;
                i5 = 1;
            }
            int i6 = c2 - '0';
            while (i5 < i2) {
                char c3 = cArr[i5];
                if (c3 == '.') {
                    i4 = 1;
                } else {
                    i6 = (i6 * 10) + (c3 - '0');
                    if (i4 != 0) {
                        i4 *= 10;
                    }
                }
                i5++;
            }
            double d2 = i6 / i4;
            if (z3) {
                d2 = -d2;
            }
            return Double.valueOf(d2);
        } catch (NumberFormatException e) {
            throw new JSONException(e.getMessage() + ", " + d());
        }
    }

    private final String b(int i, int i2) {
        char[] cArr = this.g;
        if (i2 < cArr.length) {
            this.q.getChars(i, i + i2, cArr, 0);
            return new String(this.g, 0, i2);
        }
        char[] cArr2 = new char[i2];
        this.q.getChars(i, i2 + i, cArr2, 0);
        return new String(cArr2);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(long r13) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.d.b(long):boolean");
    }

    public boolean a(long j) {
        char c2 = this.f2951d;
        int i = this.e + 1;
        int i2 = 1;
        while (c2 != '\"' && c2 != '\'') {
            if (c2 > ' ' || !(c2 == ' ' || c2 == '\n' || c2 == '\r' || c2 == '\t' || c2 == '\f' || c2 == '\b')) {
                this.u = 0L;
                this.p = -2;
                return false;
            }
            i2++;
            int i3 = this.e + i2;
            c2 = i3 >= this.r ? v : this.q.charAt(i3);
        }
        long j2 = -3750763034362895579L;
        int i4 = i;
        while (true) {
            if (i4 >= this.r) {
                break;
            }
            char charAt = this.q.charAt(i4);
            if (charAt == c2) {
                i2 += (i4 - i) + 1;
                break;
            }
            j2 = 1099511628211L * (j2 ^ charAt);
            i4++;
        }
        if (j2 != j) {
            this.p = -2;
            this.u = j2;
            return false;
        }
        int i5 = i2 + 1;
        int i6 = this.e + i2;
        char charAt2 = i6 >= this.r ? v : this.q.charAt(i6);
        while (charAt2 != ':') {
            if (charAt2 > ' ' || !(charAt2 == ' ' || charAt2 == '\n' || charAt2 == '\r' || charAt2 == '\t' || charAt2 == '\f' || charAt2 == '\b')) {
                throw new JSONException("match feild error expect ':'");
            }
            i5++;
            int i7 = this.e + i5;
            charAt2 = i7 >= this.r ? v : this.q.charAt(i7);
        }
        int i8 = this.e + i5;
        char charAt3 = i8 >= this.r ? v : this.q.charAt(i8);
        if (charAt3 == '{') {
            this.e = i8 + 1;
            int i9 = this.e;
            this.f2951d = i9 >= this.r ? v : this.q.charAt(i9);
            this.f2948a = 12;
        } else if (charAt3 == '[') {
            this.e = i8 + 1;
            int i10 = this.e;
            this.f2951d = i10 >= this.r ? v : this.q.charAt(i10);
            this.f2948a = 14;
        } else {
            this.e = i8;
            int i11 = this.e;
            this.f2951d = i11 >= this.r ? v : this.q.charAt(i11);
            k();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0225 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0226  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(boolean r36, int r37) {
        /*
            Method dump skipped, instructions count: 1655
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.d.a(boolean, int):boolean");
    }

    public boolean b(boolean z2) {
        return a(z2, this.r - this.e);
    }

    protected void a(char c2, char c3, char c4, char c5, char c6, char c7) {
        this.o.set(11, ((c2 - '0') * 10) + (c3 - '0'));
        this.o.set(12, ((c4 - '0') * 10) + (c5 - '0'));
        this.o.set(13, ((c6 - '0') * 10) + (c7 - '0'));
    }

    protected void a(char c2, char c3, char c4) {
        int i = (((c3 - '0') * 10) + (c4 - '0')) * com.blankj.utilcode.constant.a.f3447c * 1000;
        if (c2 == '-') {
            i = -i;
        }
        if (this.o.getTimeZone().getRawOffset() != i) {
            String[] availableIDs = TimeZone.getAvailableIDs(i);
            if (availableIDs.length > 0) {
                this.o.setTimeZone(TimeZone.getTimeZone(availableIDs[0]));
            }
        }
    }

    private void a(char c2, char c3, char c4, char c5, char c6, char c7, char c8, char c9) {
        this.o = Calendar.getInstance(this.m, this.n);
        this.o.set(1, ((c2 - '0') * 1000) + ((c3 - '0') * 100) + ((c4 - '0') * 10) + (c5 - '0'));
        this.o.set(2, (((c6 - '0') * 10) + (c7 - '0')) - 1);
        this.o.set(5, ((c8 - '0') * 10) + (c9 - '0'));
    }

    public static final byte[] a(String str, int i, int i2) {
        int i3;
        int i4 = 0;
        if (i2 == 0) {
            return new byte[0];
        }
        int i5 = (i + i2) - 1;
        while (i < i5 && F[str.charAt(i)] < 0) {
            i++;
        }
        while (i5 > 0 && F[str.charAt(i5)] < 0) {
            i5--;
        }
        int i6 = str.charAt(i5) == '=' ? str.charAt(i5 + (-1)) == '=' ? 2 : 1 : 0;
        int i7 = (i5 - i) + 1;
        if (i2 > 76) {
            i3 = (str.charAt(76) == '\r' ? i7 / 78 : 0) << 1;
        } else {
            i3 = 0;
        }
        int i8 = (((i7 - i3) * 6) >> 3) - i6;
        byte[] bArr = new byte[i8];
        int i9 = (i8 / 3) * 3;
        int i10 = i;
        int i11 = 0;
        int i12 = 0;
        while (i11 < i9) {
            int i13 = i10 + 1;
            int i14 = i13 + 1;
            int i15 = i14 + 1;
            int i16 = i15 + 1;
            int i17 = (F[str.charAt(i10)] << 18) | (F[str.charAt(i13)] << 12) | (F[str.charAt(i14)] << 6) | F[str.charAt(i15)];
            int i18 = i11 + 1;
            bArr[i11] = (byte) (i17 >> 16);
            int i19 = i18 + 1;
            bArr[i18] = (byte) (i17 >> 8);
            i11 = i19 + 1;
            bArr[i19] = (byte) i17;
            if (i3 <= 0 || (i12 = i12 + 1) != 19) {
                i10 = i16;
            } else {
                i10 = i16 + 2;
                i12 = 0;
            }
        }
        if (i11 < i8) {
            int i20 = 0;
            while (i10 <= i5 - i6) {
                i10++;
                i4 |= F[str.charAt(i10)] << (18 - (i20 * 6));
                i20++;
            }
            int i21 = 16;
            while (i11 < i8) {
                i11++;
                bArr[i11] = (byte) (i4 >> i21);
                i21 -= 8;
            }
        }
        return bArr;
    }
}
