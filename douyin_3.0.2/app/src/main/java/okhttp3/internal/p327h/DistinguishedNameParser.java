package okhttp3.internal.p327h;

import com.google.android.exoplayer2.extractor.p168ts.PsExtractor;
import javax.security.auth.x500.X500Principal;

/* renamed from: okhttp3.internal.h.d */
/* loaded from: classes2.dex */
final class DistinguishedNameParser {

    /* renamed from: a */
    private final String f33404a;

    /* renamed from: b */
    private final int f33405b;

    /* renamed from: c */
    private int f33406c;

    /* renamed from: d */
    private int f33407d;

    /* renamed from: e */
    private int f33408e;

    /* renamed from: f */
    private int f33409f;

    /* renamed from: g */
    private char[] f33410g;

    DistinguishedNameParser(X500Principal x500Principal) {
        this.f33404a = x500Principal.getName("RFC2253");
        this.f33405b = this.f33404a.length();
    }

    /* renamed from: a */
    private String m1438a() {
        while (true) {
            int i = this.f33406c;
            if (i >= this.f33405b || this.f33410g[i] != ' ') {
                break;
            }
            this.f33406c = i + 1;
        }
        int i2 = this.f33406c;
        if (i2 == this.f33405b) {
            return null;
        }
        this.f33407d = i2;
        this.f33406c = i2 + 1;
        while (true) {
            int i3 = this.f33406c;
            if (i3 >= this.f33405b) {
                break;
            }
            char[] cArr = this.f33410g;
            if (cArr[i3] == '=' || cArr[i3] == ' ') {
                break;
            }
            this.f33406c = i3 + 1;
        }
        int i4 = this.f33406c;
        if (i4 < this.f33405b) {
            this.f33408e = i4;
            if (this.f33410g[i4] == ' ') {
                while (true) {
                    int i5 = this.f33406c;
                    if (i5 >= this.f33405b) {
                        break;
                    }
                    char[] cArr2 = this.f33410g;
                    if (cArr2[i5] == '=' || cArr2[i5] != ' ') {
                        break;
                    }
                    this.f33406c = i5 + 1;
                }
                char[] cArr3 = this.f33410g;
                int i6 = this.f33406c;
                if (cArr3[i6] != '=' || i6 == this.f33405b) {
                    throw new IllegalStateException("Unexpected end of DN: " + this.f33404a);
                }
            }
            this.f33406c++;
            while (true) {
                int i7 = this.f33406c;
                if (i7 >= this.f33405b || this.f33410g[i7] != ' ') {
                    break;
                }
                this.f33406c = i7 + 1;
            }
            int i8 = this.f33408e;
            int i9 = this.f33407d;
            if (i8 - i9 > 4) {
                char[] cArr4 = this.f33410g;
                if (cArr4[i9 + 3] == '.' && (cArr4[i9] == 'O' || cArr4[i9] == 'o')) {
                    char[] cArr5 = this.f33410g;
                    int i10 = this.f33407d;
                    if (cArr5[i10 + 1] == 'I' || cArr5[i10 + 1] == 'i') {
                        char[] cArr6 = this.f33410g;
                        int i11 = this.f33407d;
                        if (cArr6[i11 + 2] == 'D' || cArr6[i11 + 2] == 'd') {
                            this.f33407d += 4;
                        }
                    }
                }
            }
            char[] cArr7 = this.f33410g;
            int i12 = this.f33407d;
            return new String(cArr7, i12, this.f33408e - i12);
        }
        throw new IllegalStateException("Unexpected end of DN: " + this.f33404a);
    }

    /* renamed from: b */
    private String m1435b() {
        this.f33406c++;
        this.f33407d = this.f33406c;
        this.f33408e = this.f33407d;
        while (true) {
            int i = this.f33406c;
            if (i != this.f33405b) {
                char[] cArr = this.f33410g;
                if (cArr[i] == '\"') {
                    this.f33406c = i + 1;
                    while (true) {
                        int i2 = this.f33406c;
                        if (i2 >= this.f33405b || this.f33410g[i2] != ' ') {
                            break;
                        }
                        this.f33406c = i2 + 1;
                    }
                    char[] cArr2 = this.f33410g;
                    int i3 = this.f33407d;
                    return new String(cArr2, i3, this.f33408e - i3);
                }
                if (cArr[i] == '\\') {
                    cArr[this.f33408e] = m1432e();
                } else {
                    cArr[this.f33408e] = cArr[i];
                }
                this.f33406c++;
                this.f33408e++;
            } else {
                throw new IllegalStateException("Unexpected end of DN: " + this.f33404a);
            }
        }
    }

    /* renamed from: c */
    private String m1434c() {
        int i = this.f33406c;
        if (i + 4 < this.f33405b) {
            this.f33407d = i;
            this.f33406c = i + 1;
            while (true) {
                int i2 = this.f33406c;
                if (i2 == this.f33405b) {
                    break;
                }
                char[] cArr = this.f33410g;
                if (cArr[i2] == '+' || cArr[i2] == ',' || cArr[i2] == ';') {
                    break;
                } else if (cArr[i2] == ' ') {
                    this.f33408e = i2;
                    this.f33406c = i2 + 1;
                    while (true) {
                        int i3 = this.f33406c;
                        if (i3 >= this.f33405b || this.f33410g[i3] != ' ') {
                            break;
                        }
                        this.f33406c = i3 + 1;
                    }
                } else {
                    if (cArr[i2] >= 'A' && cArr[i2] <= 'F') {
                        cArr[i2] = (char) (cArr[i2] + ' ');
                    }
                    this.f33406c++;
                }
            }
            this.f33408e = this.f33406c;
            int i4 = this.f33408e;
            int i5 = this.f33407d;
            int i6 = i4 - i5;
            if (i6 < 5 || (i6 & 1) == 0) {
                throw new IllegalStateException("Unexpected end of DN: " + this.f33404a);
            }
            byte[] bArr = new byte[i6 / 2];
            int i7 = i5 + 1;
            for (int i8 = 0; i8 < bArr.length; i8++) {
                bArr[i8] = (byte) m1437a(i7);
                i7 += 2;
            }
            return new String(this.f33410g, this.f33407d, i6);
        }
        throw new IllegalStateException("Unexpected end of DN: " + this.f33404a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a6, code lost:
        return new java.lang.String(r1, r2, r6.f33409f - r2);
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String m1433d() {
        /*
            r6 = this;
            int r0 = r6.f33406c
            r6.f33407d = r0
            r6.f33408e = r0
        L_0x0006:
            int r0 = r6.f33406c
            int r1 = r6.f33405b
            if (r0 < r1) goto L_0x0019
            java.lang.String r0 = new java.lang.String
            char[] r1 = r6.f33410g
            int r2 = r6.f33407d
            int r3 = r6.f33408e
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        L_0x0019:
            char[] r1 = r6.f33410g
            char r2 = r1[r0]
            r3 = 59
            r4 = 32
            if (r2 == r4) goto L_0x005b
            if (r2 == r3) goto L_0x004e
            r3 = 92
            if (r2 == r3) goto L_0x003b
            switch(r2) {
                case 43: goto L_0x004e;
                case 44: goto L_0x004e;
                default: goto L_0x002c;
            }
        L_0x002c:
            int r2 = r6.f33408e
            int r3 = r2 + 1
            r6.f33408e = r3
            char r3 = r1[r0]
            r1[r2] = r3
            int r0 = r0 + 1
            r6.f33406c = r0
            goto L_0x0006
        L_0x003b:
            int r0 = r6.f33408e
            int r2 = r0 + 1
            r6.f33408e = r2
            char r2 = r6.m1432e()
            r1[r0] = r2
            int r0 = r6.f33406c
            int r0 = r0 + 1
            r6.f33406c = r0
            goto L_0x0006
        L_0x004e:
            java.lang.String r0 = new java.lang.String
            char[] r1 = r6.f33410g
            int r2 = r6.f33407d
            int r3 = r6.f33408e
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        L_0x005b:
            int r2 = r6.f33408e
            r6.f33409f = r2
            int r0 = r0 + 1
            r6.f33406c = r0
            int r0 = r2 + 1
            r6.f33408e = r0
            r1[r2] = r4
        L_0x0069:
            int r0 = r6.f33406c
            int r1 = r6.f33405b
            if (r0 >= r1) goto L_0x0082
            char[] r1 = r6.f33410g
            char r2 = r1[r0]
            if (r2 != r4) goto L_0x0082
            int r2 = r6.f33408e
            int r5 = r2 + 1
            r6.f33408e = r5
            r1[r2] = r4
            int r0 = r0 + 1
            r6.f33406c = r0
            goto L_0x0069
        L_0x0082:
            int r0 = r6.f33406c
            int r1 = r6.f33405b
            if (r0 == r1) goto L_0x009a
            char[] r1 = r6.f33410g
            char r2 = r1[r0]
            r4 = 44
            if (r2 == r4) goto L_0x009a
            char r2 = r1[r0]
            r4 = 43
            if (r2 == r4) goto L_0x009a
            char r0 = r1[r0]
            if (r0 != r3) goto L_0x0006
        L_0x009a:
            java.lang.String r0 = new java.lang.String
            char[] r1 = r6.f33410g
            int r2 = r6.f33407d
            int r3 = r6.f33409f
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.p327h.DistinguishedNameParser.m1433d():java.lang.String");
    }

    /* renamed from: e */
    private char m1432e() {
        this.f33406c++;
        int i = this.f33406c;
        if (i != this.f33405b) {
            char c = this.f33410g[i];
            if (!(c == ' ' || c == '%' || c == '\\' || c == '_')) {
                switch (c) {
                    case '\"':
                    case '#':
                        break;
                    default:
                        switch (c) {
                            case '*':
                            case '+':
                            case ',':
                                break;
                            default:
                                switch (c) {
                                    case ';':
                                    case '<':
                                    case '=':
                                    case '>':
                                        break;
                                    default:
                                        return m1431f();
                                }
                        }
                }
            }
            return this.f33410g[this.f33406c];
        }
        throw new IllegalStateException("Unexpected end of DN: " + this.f33404a);
    }

    /* renamed from: f */
    private char m1431f() {
        int i;
        int i2;
        int a = m1437a(this.f33406c);
        this.f33406c++;
        if (a < 128) {
            return (char) a;
        }
        if (a < 192 || a > 247) {
            return '?';
        }
        if (a <= 223) {
            i2 = a & 31;
            i = 1;
        } else if (a <= 239) {
            i = 2;
            i2 = a & 15;
        } else {
            i = 3;
            i2 = a & 7;
        }
        for (int i3 = 0; i3 < i; i3++) {
            this.f33406c++;
            int i4 = this.f33406c;
            if (i4 == this.f33405b || this.f33410g[i4] != '\\') {
                return '?';
            }
            this.f33406c = i4 + 1;
            int a2 = m1437a(this.f33406c);
            this.f33406c++;
            if ((a2 & PsExtractor.f15100f) != 128) {
                return '?';
            }
            i2 = (i2 << 6) + (a2 & 63);
        }
        return (char) i2;
    }

    /* renamed from: a */
    private int m1437a(int i) {
        int i2;
        int i3;
        int i4 = i + 1;
        if (i4 < this.f33405b) {
            char c = this.f33410g[i];
            if (c >= '0' && c <= '9') {
                i2 = c - '0';
            } else if (c >= 'a' && c <= 'f') {
                i2 = c - 'W';
            } else if (c < 'A' || c > 'F') {
                throw new IllegalStateException("Malformed DN: " + this.f33404a);
            } else {
                i2 = c - '7';
            }
            char c2 = this.f33410g[i4];
            if (c2 >= '0' && c2 <= '9') {
                i3 = c2 - '0';
            } else if (c2 >= 'a' && c2 <= 'f') {
                i3 = c2 - 'W';
            } else if (c2 < 'A' || c2 > 'F') {
                throw new IllegalStateException("Malformed DN: " + this.f33404a);
            } else {
                i3 = c2 - '7';
            }
            return (i2 << 4) + i3;
        }
        throw new IllegalStateException("Malformed DN: " + this.f33404a);
    }

    /* renamed from: a */
    public String m1436a(String str) {
        this.f33406c = 0;
        this.f33407d = 0;
        this.f33408e = 0;
        this.f33409f = 0;
        this.f33410g = this.f33404a.toCharArray();
        String a = m1438a();
        if (a == null) {
            return null;
        }
        do {
            String str2 = "";
            int i = this.f33406c;
            if (i == this.f33405b) {
                return null;
            }
            switch (this.f33410g[i]) {
                case '\"':
                    str2 = m1435b();
                    break;
                case '#':
                    str2 = m1434c();
                    break;
                case '+':
                case ',':
                case ';':
                    break;
                default:
                    str2 = m1433d();
                    break;
            }
            if (str.equalsIgnoreCase(a)) {
                return str2;
            }
            int i2 = this.f33406c;
            if (i2 >= this.f33405b) {
                return null;
            }
            char[] cArr = this.f33410g;
            if (cArr[i2] == ',' || cArr[i2] == ';' || cArr[i2] == '+') {
                this.f33406c++;
                a = m1438a();
            } else {
                throw new IllegalStateException("Malformed DN: " + this.f33404a);
            }
        } while (a != null);
        throw new IllegalStateException("Malformed DN: " + this.f33404a);
    }
}
