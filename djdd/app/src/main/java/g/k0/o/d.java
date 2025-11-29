package g.k0.o;

import javax.security.auth.x500.X500Principal;

/* compiled from: DistinguishedNameParser.java */
/* loaded from: classes.dex */
final class d {

    /* renamed from: a  reason: collision with root package name */
    private final String f12268a;

    /* renamed from: b  reason: collision with root package name */
    private final int f12269b;

    /* renamed from: c  reason: collision with root package name */
    private int f12270c;

    /* renamed from: d  reason: collision with root package name */
    private int f12271d;

    /* renamed from: e  reason: collision with root package name */
    private int f12272e;

    /* renamed from: f  reason: collision with root package name */
    private int f12273f;

    /* renamed from: g  reason: collision with root package name */
    private char[] f12274g;

    d(X500Principal x500Principal) {
        this.f12268a = x500Principal.getName("RFC2253");
        this.f12269b = this.f12268a.length();
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
        return new java.lang.String(r1, r2, r8.f12273f - r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String a() {
        /*
            r8 = this;
            int r0 = r8.f12270c
            r8.f12271d = r0
            r8.f12272e = r0
        L_0x0006:
            int r0 = r8.f12270c
            int r1 = r8.f12269b
            if (r0 < r1) goto L_0x0019
            java.lang.String r0 = new java.lang.String
            char[] r1 = r8.f12274g
            int r2 = r8.f12271d
            int r3 = r8.f12272e
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        L_0x0019:
            char[] r1 = r8.f12274g
            char r2 = r1[r0]
            r3 = 44
            r4 = 43
            r5 = 59
            r6 = 32
            if (r2 == r6) goto L_0x0060
            if (r2 == r5) goto L_0x0053
            r5 = 92
            if (r2 == r5) goto L_0x0040
            if (r2 == r4) goto L_0x0053
            if (r2 == r3) goto L_0x0053
            int r2 = r8.f12272e
            int r3 = r2 + 1
            r8.f12272e = r3
            char r3 = r1[r0]
            r1[r2] = r3
            int r0 = r0 + 1
            r8.f12270c = r0
            goto L_0x0006
        L_0x0040:
            int r0 = r8.f12272e
            int r2 = r0 + 1
            r8.f12272e = r2
            char r2 = r8.b()
            r1[r0] = r2
            int r0 = r8.f12270c
            int r0 = r0 + 1
            r8.f12270c = r0
            goto L_0x0006
        L_0x0053:
            java.lang.String r0 = new java.lang.String
            char[] r1 = r8.f12274g
            int r2 = r8.f12271d
            int r3 = r8.f12272e
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        L_0x0060:
            int r2 = r8.f12272e
            r8.f12273f = r2
            int r0 = r0 + 1
            r8.f12270c = r0
            int r0 = r2 + 1
            r8.f12272e = r0
            r1[r2] = r6
        L_0x006e:
            int r0 = r8.f12270c
            int r1 = r8.f12269b
            if (r0 >= r1) goto L_0x0087
            char[] r1 = r8.f12274g
            char r2 = r1[r0]
            if (r2 != r6) goto L_0x0087
            int r2 = r8.f12272e
            int r7 = r2 + 1
            r8.f12272e = r7
            r1[r2] = r6
            int r0 = r0 + 1
            r8.f12270c = r0
            goto L_0x006e
        L_0x0087:
            int r0 = r8.f12270c
            int r1 = r8.f12269b
            if (r0 == r1) goto L_0x009b
            char[] r1 = r8.f12274g
            char r2 = r1[r0]
            if (r2 == r3) goto L_0x009b
            char r2 = r1[r0]
            if (r2 == r4) goto L_0x009b
            char r0 = r1[r0]
            if (r0 != r5) goto L_0x0006
        L_0x009b:
            java.lang.String r0 = new java.lang.String
            char[] r1 = r8.f12274g
            int r2 = r8.f12271d
            int r3 = r8.f12273f
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g.k0.o.d.a():java.lang.String");
    }

    private char b() {
        this.f12270c++;
        int i2 = this.f12270c;
        if (i2 != this.f12269b) {
            char c2 = this.f12274g[i2];
            if (!(c2 == ' ' || c2 == '%' || c2 == '\\' || c2 == '_' || c2 == '\"' || c2 == '#')) {
                switch (c2) {
                    case '*':
                    case '+':
                    case ',':
                        break;
                    default:
                        switch (c2) {
                            case ';':
                            case '<':
                            case '=':
                            case '>':
                                break;
                            default:
                                return c();
                        }
                }
            }
            return this.f12274g[this.f12270c];
        }
        throw new IllegalStateException("Unexpected end of DN: " + this.f12268a);
    }

    private char c() {
        int i2;
        int i3;
        int a2 = a(this.f12270c);
        this.f12270c++;
        if (a2 < 128) {
            return (char) a2;
        }
        if (a2 < 192 || a2 > 247) {
            return '?';
        }
        if (a2 <= 223) {
            i3 = a2 & 31;
            i2 = 1;
        } else if (a2 <= 239) {
            i2 = 2;
            i3 = a2 & 15;
        } else {
            i2 = 3;
            i3 = a2 & 7;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            this.f12270c++;
            int i5 = this.f12270c;
            if (i5 == this.f12269b || this.f12274g[i5] != '\\') {
                return '?';
            }
            this.f12270c = i5 + 1;
            int a3 = a(this.f12270c);
            this.f12270c++;
            if ((a3 & 192) != 128) {
                return '?';
            }
            i3 = (i3 << 6) + (a3 & 63);
        }
        return (char) i3;
    }

    private String d() {
        int i2 = this.f12270c;
        if (i2 + 4 < this.f12269b) {
            this.f12271d = i2;
            this.f12270c = i2 + 1;
            while (true) {
                int i3 = this.f12270c;
                if (i3 == this.f12269b) {
                    break;
                }
                char[] cArr = this.f12274g;
                if (cArr[i3] == '+' || cArr[i3] == ',' || cArr[i3] == ';') {
                    break;
                } else if (cArr[i3] == ' ') {
                    this.f12272e = i3;
                    this.f12270c = i3 + 1;
                    while (true) {
                        int i4 = this.f12270c;
                        if (i4 >= this.f12269b || this.f12274g[i4] != ' ') {
                            break;
                        }
                        this.f12270c = i4 + 1;
                    }
                } else {
                    if (cArr[i3] >= 'A' && cArr[i3] <= 'F') {
                        cArr[i3] = (char) (cArr[i3] + ' ');
                    }
                    this.f12270c++;
                }
            }
            this.f12272e = this.f12270c;
            int i5 = this.f12272e;
            int i6 = this.f12271d;
            int i7 = i5 - i6;
            if (i7 < 5 || (i7 & 1) == 0) {
                throw new IllegalStateException("Unexpected end of DN: " + this.f12268a);
            }
            byte[] bArr = new byte[i7 / 2];
            int i8 = i6 + 1;
            for (int i9 = 0; i9 < bArr.length; i9++) {
                bArr[i9] = (byte) a(i8);
                i8 += 2;
            }
            return new String(this.f12274g, this.f12271d, i7);
        }
        throw new IllegalStateException("Unexpected end of DN: " + this.f12268a);
    }

    private String e() {
        while (true) {
            int i2 = this.f12270c;
            if (i2 >= this.f12269b || this.f12274g[i2] != ' ') {
                break;
            }
            this.f12270c = i2 + 1;
        }
        int i3 = this.f12270c;
        if (i3 == this.f12269b) {
            return null;
        }
        this.f12271d = i3;
        this.f12270c = i3 + 1;
        while (true) {
            int i4 = this.f12270c;
            if (i4 >= this.f12269b) {
                break;
            }
            char[] cArr = this.f12274g;
            if (cArr[i4] == '=' || cArr[i4] == ' ') {
                break;
            }
            this.f12270c = i4 + 1;
        }
        int i5 = this.f12270c;
        if (i5 < this.f12269b) {
            this.f12272e = i5;
            if (this.f12274g[i5] == ' ') {
                while (true) {
                    int i6 = this.f12270c;
                    if (i6 >= this.f12269b) {
                        break;
                    }
                    char[] cArr2 = this.f12274g;
                    if (cArr2[i6] == '=' || cArr2[i6] != ' ') {
                        break;
                    }
                    this.f12270c = i6 + 1;
                }
                char[] cArr3 = this.f12274g;
                int i7 = this.f12270c;
                if (cArr3[i7] != '=' || i7 == this.f12269b) {
                    throw new IllegalStateException("Unexpected end of DN: " + this.f12268a);
                }
            }
            this.f12270c++;
            while (true) {
                int i8 = this.f12270c;
                if (i8 >= this.f12269b || this.f12274g[i8] != ' ') {
                    break;
                }
                this.f12270c = i8 + 1;
            }
            int i9 = this.f12272e;
            int i10 = this.f12271d;
            if (i9 - i10 > 4) {
                char[] cArr4 = this.f12274g;
                if (cArr4[i10 + 3] == '.' && (cArr4[i10] == 'O' || cArr4[i10] == 'o')) {
                    char[] cArr5 = this.f12274g;
                    int i11 = this.f12271d;
                    if (cArr5[i11 + 1] == 'I' || cArr5[i11 + 1] == 'i') {
                        char[] cArr6 = this.f12274g;
                        int i12 = this.f12271d;
                        if (cArr6[i12 + 2] == 'D' || cArr6[i12 + 2] == 'd') {
                            this.f12271d += 4;
                        }
                    }
                }
            }
            char[] cArr7 = this.f12274g;
            int i13 = this.f12271d;
            return new String(cArr7, i13, this.f12272e - i13);
        }
        throw new IllegalStateException("Unexpected end of DN: " + this.f12268a);
    }

    private String f() {
        this.f12270c++;
        this.f12271d = this.f12270c;
        this.f12272e = this.f12271d;
        while (true) {
            int i2 = this.f12270c;
            if (i2 != this.f12269b) {
                char[] cArr = this.f12274g;
                if (cArr[i2] == '\"') {
                    this.f12270c = i2 + 1;
                    while (true) {
                        int i3 = this.f12270c;
                        if (i3 >= this.f12269b || this.f12274g[i3] != ' ') {
                            break;
                        }
                        this.f12270c = i3 + 1;
                    }
                    char[] cArr2 = this.f12274g;
                    int i4 = this.f12271d;
                    return new String(cArr2, i4, this.f12272e - i4);
                }
                if (cArr[i2] == '\\') {
                    cArr[this.f12272e] = b();
                } else {
                    cArr[this.f12272e] = cArr[i2];
                }
                this.f12270c++;
                this.f12272e++;
            } else {
                throw new IllegalStateException("Unexpected end of DN: " + this.f12268a);
            }
        }
    }

    private int a(int i2) {
        int i3;
        int i4;
        int i5 = i2 + 1;
        if (i5 < this.f12269b) {
            char c2 = this.f12274g[i2];
            if (c2 >= '0' && c2 <= '9') {
                i3 = c2 - '0';
            } else if (c2 >= 'a' && c2 <= 'f') {
                i3 = c2 - 'W';
            } else if (c2 < 'A' || c2 > 'F') {
                throw new IllegalStateException("Malformed DN: " + this.f12268a);
            } else {
                i3 = c2 - '7';
            }
            char c3 = this.f12274g[i5];
            if (c3 >= '0' && c3 <= '9') {
                i4 = c3 - '0';
            } else if (c3 >= 'a' && c3 <= 'f') {
                i4 = c3 - 'W';
            } else if (c3 < 'A' || c3 > 'F') {
                throw new IllegalStateException("Malformed DN: " + this.f12268a);
            } else {
                i4 = c3 - '7';
            }
            return (i3 << 4) + i4;
        }
        throw new IllegalStateException("Malformed DN: " + this.f12268a);
    }

    public String a(String str) {
        String str2;
        this.f12270c = 0;
        this.f12271d = 0;
        this.f12272e = 0;
        this.f12273f = 0;
        this.f12274g = this.f12268a.toCharArray();
        String e2 = e();
        if (e2 == null) {
            return null;
        }
        do {
            int i2 = this.f12270c;
            if (i2 == this.f12269b) {
                return null;
            }
            char c2 = this.f12274g[i2];
            if (c2 == '\"') {
                str2 = f();
            } else if (c2 != '#') {
                str2 = (c2 == '+' || c2 == ',' || c2 == ';') ? "" : a();
            } else {
                str2 = d();
            }
            if (str.equalsIgnoreCase(e2)) {
                return str2;
            }
            int i3 = this.f12270c;
            if (i3 >= this.f12269b) {
                return null;
            }
            char[] cArr = this.f12274g;
            if (cArr[i3] == ',' || cArr[i3] == ';' || cArr[i3] == '+') {
                this.f12270c++;
                e2 = e();
            } else {
                throw new IllegalStateException("Malformed DN: " + this.f12268a);
            }
        } while (e2 != null);
        throw new IllegalStateException("Malformed DN: " + this.f12268a);
    }
}
