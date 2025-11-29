package okhttp3.internal.p534i;

import javax.security.auth.x500.X500Principal;

/* renamed from: okhttp3.internal.i.d */
/* loaded from: classes.dex */
final class C20116d {

    /* renamed from: a */
    private final String f62080a;

    /* renamed from: b */
    private final int f62081b;

    /* renamed from: c */
    private int f62082c;

    /* renamed from: d */
    private int f62083d;

    /* renamed from: e */
    private int f62084e;

    /* renamed from: f */
    private int f62085f;

    /* renamed from: g */
    private char[] f62086g;

    C20116d(X500Principal x500Principal) {
        this.f62080a = x500Principal.getName("RFC2253");
        this.f62081b = this.f62080a.length();
    }

    /* renamed from: a */
    private String m7941a() {
        while (true) {
            int i = this.f62082c;
            if (i >= this.f62081b || this.f62086g[i] != ' ') {
                break;
            }
            this.f62082c = i + 1;
        }
        int i2 = this.f62082c;
        if (i2 == this.f62081b) {
            return null;
        }
        this.f62083d = i2;
        this.f62082c = i2 + 1;
        while (true) {
            int i3 = this.f62082c;
            if (i3 >= this.f62081b) {
                break;
            }
            char[] cArr = this.f62086g;
            if (cArr[i3] == '=' || cArr[i3] == ' ') {
                break;
            }
            this.f62082c = i3 + 1;
        }
        int i4 = this.f62082c;
        if (i4 < this.f62081b) {
            this.f62084e = i4;
            if (this.f62086g[i4] == ' ') {
                while (true) {
                    int i5 = this.f62082c;
                    if (i5 >= this.f62081b) {
                        break;
                    }
                    char[] cArr2 = this.f62086g;
                    if (cArr2[i5] == '=' || cArr2[i5] != ' ') {
                        break;
                    }
                    this.f62082c = i5 + 1;
                }
                char[] cArr3 = this.f62086g;
                int i6 = this.f62082c;
                if (cArr3[i6] != '=' || i6 == this.f62081b) {
                    throw new IllegalStateException("Unexpected end of DN: " + this.f62080a);
                }
            }
            this.f62082c++;
            while (true) {
                int i7 = this.f62082c;
                if (i7 >= this.f62081b || this.f62086g[i7] != ' ') {
                    break;
                }
                this.f62082c = i7 + 1;
            }
            int i8 = this.f62084e;
            int i9 = this.f62083d;
            if (i8 - i9 > 4) {
                char[] cArr4 = this.f62086g;
                if (cArr4[i9 + 3] == '.' && (cArr4[i9] == 'O' || cArr4[i9] == 'o')) {
                    char[] cArr5 = this.f62086g;
                    int i10 = this.f62083d;
                    if (cArr5[i10 + 1] == 'I' || cArr5[i10 + 1] == 'i') {
                        char[] cArr6 = this.f62086g;
                        int i11 = this.f62083d;
                        if (cArr6[i11 + 2] == 'D' || cArr6[i11 + 2] == 'd') {
                            this.f62083d += 4;
                        }
                    }
                }
            }
            char[] cArr7 = this.f62086g;
            int i12 = this.f62083d;
            return new String(cArr7, i12, this.f62084e - i12);
        }
        throw new IllegalStateException("Unexpected end of DN: " + this.f62080a);
    }

    /* renamed from: b */
    private String m7938b() {
        this.f62082c++;
        this.f62083d = this.f62082c;
        this.f62084e = this.f62083d;
        while (true) {
            int i = this.f62082c;
            if (i != this.f62081b) {
                char[] cArr = this.f62086g;
                if (cArr[i] == '\"') {
                    this.f62082c = i + 1;
                    while (true) {
                        int i2 = this.f62082c;
                        if (i2 >= this.f62081b || this.f62086g[i2] != ' ') {
                            break;
                        }
                        this.f62082c = i2 + 1;
                    }
                    char[] cArr2 = this.f62086g;
                    int i3 = this.f62083d;
                    return new String(cArr2, i3, this.f62084e - i3);
                }
                if (cArr[i] == '\\') {
                    cArr[this.f62084e] = m7935e();
                } else {
                    cArr[this.f62084e] = cArr[i];
                }
                this.f62082c++;
                this.f62084e++;
            } else {
                throw new IllegalStateException("Unexpected end of DN: " + this.f62080a);
            }
        }
    }

    /* renamed from: c */
    private String m7937c() {
        int i = this.f62082c;
        if (i + 4 < this.f62081b) {
            this.f62083d = i;
            this.f62082c = i + 1;
            while (true) {
                int i2 = this.f62082c;
                if (i2 == this.f62081b) {
                    break;
                }
                char[] cArr = this.f62086g;
                if (cArr[i2] == '+' || cArr[i2] == ',' || cArr[i2] == ';') {
                    break;
                } else if (cArr[i2] == ' ') {
                    this.f62084e = i2;
                    this.f62082c = i2 + 1;
                    while (true) {
                        int i3 = this.f62082c;
                        if (i3 >= this.f62081b || this.f62086g[i3] != ' ') {
                            break;
                        }
                        this.f62082c = i3 + 1;
                    }
                } else {
                    if (cArr[i2] >= 'A' && cArr[i2] <= 'F') {
                        cArr[i2] = (char) (cArr[i2] + ' ');
                    }
                    this.f62082c++;
                }
            }
            this.f62084e = this.f62082c;
            int i4 = this.f62084e;
            int i5 = this.f62083d;
            int i6 = i4 - i5;
            if (i6 < 5 || (i6 & 1) == 0) {
                throw new IllegalStateException("Unexpected end of DN: " + this.f62080a);
            }
            byte[] bArr = new byte[i6 / 2];
            int i7 = i5 + 1;
            for (int i8 = 0; i8 < bArr.length; i8++) {
                bArr[i8] = (byte) m7940a(i7);
                i7 += 2;
            }
            return new String(this.f62086g, this.f62083d, i6);
        }
        throw new IllegalStateException("Unexpected end of DN: " + this.f62080a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
        return new java.lang.String(r1, r2, r8.f62085f - r2);
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String m7936d() {
        /*
            r8 = this;
            int r0 = r8.f62082c
            r8.f62083d = r0
            r8.f62084e = r0
        L6:
            int r0 = r8.f62082c
            int r1 = r8.f62081b
            if (r0 < r1) goto L19
            java.lang.String r0 = new java.lang.String
            char[] r1 = r8.f62086g
            int r2 = r8.f62083d
            int r3 = r8.f62084e
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        L19:
            char[] r1 = r8.f62086g
            char r2 = r1[r0]
            r3 = 44
            r4 = 43
            r5 = 59
            r6 = 32
            if (r2 == r6) goto L60
            if (r2 == r5) goto L53
            r5 = 92
            if (r2 == r5) goto L40
            if (r2 == r4) goto L53
            if (r2 == r3) goto L53
            int r2 = r8.f62084e
            int r3 = r2 + 1
            r8.f62084e = r3
            char r3 = r1[r0]
            r1[r2] = r3
            int r0 = r0 + 1
            r8.f62082c = r0
            goto L6
        L40:
            int r0 = r8.f62084e
            int r2 = r0 + 1
            r8.f62084e = r2
            char r2 = r8.m7935e()
            r1[r0] = r2
            int r0 = r8.f62082c
            int r0 = r0 + 1
            r8.f62082c = r0
            goto L6
        L53:
            java.lang.String r0 = new java.lang.String
            char[] r1 = r8.f62086g
            int r2 = r8.f62083d
            int r3 = r8.f62084e
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        L60:
            int r2 = r8.f62084e
            r8.f62085f = r2
            int r0 = r0 + 1
            r8.f62082c = r0
            int r0 = r2 + 1
            r8.f62084e = r0
            r1[r2] = r6
        L6e:
            int r0 = r8.f62082c
            int r1 = r8.f62081b
            if (r0 >= r1) goto L87
            char[] r1 = r8.f62086g
            char r2 = r1[r0]
            if (r2 != r6) goto L87
            int r2 = r8.f62084e
            int r7 = r2 + 1
            r8.f62084e = r7
            r1[r2] = r6
            int r0 = r0 + 1
            r8.f62082c = r0
            goto L6e
        L87:
            int r0 = r8.f62082c
            int r1 = r8.f62081b
            if (r0 == r1) goto L9b
            char[] r1 = r8.f62086g
            char r2 = r1[r0]
            if (r2 == r3) goto L9b
            char r2 = r1[r0]
            if (r2 == r4) goto L9b
            char r0 = r1[r0]
            if (r0 != r5) goto L6
        L9b:
            java.lang.String r0 = new java.lang.String
            char[] r1 = r8.f62086g
            int r2 = r8.f62083d
            int r3 = r8.f62085f
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.p534i.C20116d.m7936d():java.lang.String");
    }

    /* renamed from: e */
    private char m7935e() {
        this.f62082c++;
        int i = this.f62082c;
        if (i != this.f62081b) {
            char c = this.f62086g[i];
            if (!(c == ' ' || c == '%' || c == '\\' || c == '_' || c == '\"' || c == '#')) {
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
                                return m7934f();
                        }
                }
            }
            return this.f62086g[this.f62082c];
        }
        throw new IllegalStateException("Unexpected end of DN: " + this.f62080a);
    }

    /* renamed from: f */
    private char m7934f() {
        int i;
        int i2;
        int a = m7940a(this.f62082c);
        this.f62082c++;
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
            this.f62082c++;
            int i4 = this.f62082c;
            if (i4 == this.f62081b || this.f62086g[i4] != '\\') {
                return '?';
            }
            this.f62082c = i4 + 1;
            int a2 = m7940a(this.f62082c);
            this.f62082c++;
            if ((a2 & 192) != 128) {
                return '?';
            }
            i2 = (i2 << 6) + (a2 & 63);
        }
        return (char) i2;
    }

    /* renamed from: a */
    private int m7940a(int i) {
        int i2;
        int i3;
        int i4 = i + 1;
        if (i4 < this.f62081b) {
            char c = this.f62086g[i];
            if (c >= '0' && c <= '9') {
                i2 = c - '0';
            } else if (c >= 'a' && c <= 'f') {
                i2 = c - 'W';
            } else if (c < 'A' || c > 'F') {
                throw new IllegalStateException("Malformed DN: " + this.f62080a);
            } else {
                i2 = c - '7';
            }
            char c2 = this.f62086g[i4];
            if (c2 >= '0' && c2 <= '9') {
                i3 = c2 - '0';
            } else if (c2 >= 'a' && c2 <= 'f') {
                i3 = c2 - 'W';
            } else if (c2 < 'A' || c2 > 'F') {
                throw new IllegalStateException("Malformed DN: " + this.f62080a);
            } else {
                i3 = c2 - '7';
            }
            return (i2 << 4) + i3;
        }
        throw new IllegalStateException("Malformed DN: " + this.f62080a);
    }

    /* renamed from: a */
    public String m7939a(String str) {
        String str2;
        this.f62082c = 0;
        this.f62083d = 0;
        this.f62084e = 0;
        this.f62085f = 0;
        this.f62086g = this.f62080a.toCharArray();
        String a = m7941a();
        if (a == null) {
            return null;
        }
        do {
            int i = this.f62082c;
            if (i == this.f62081b) {
                return null;
            }
            char c = this.f62086g[i];
            if (c == '\"') {
                str2 = m7938b();
            } else if (c != '#') {
                str2 = (c == '+' || c == ',' || c == ';') ? "" : m7936d();
            } else {
                str2 = m7937c();
            }
            if (str.equalsIgnoreCase(a)) {
                return str2;
            }
            int i2 = this.f62082c;
            if (i2 >= this.f62081b) {
                return null;
            }
            char[] cArr = this.f62086g;
            if (cArr[i2] == ',' || cArr[i2] == ';' || cArr[i2] == '+') {
                this.f62082c++;
                a = m7941a();
            } else {
                throw new IllegalStateException("Malformed DN: " + this.f62080a);
            }
        } while (a != null);
        throw new IllegalStateException("Malformed DN: " + this.f62080a);
    }
}
