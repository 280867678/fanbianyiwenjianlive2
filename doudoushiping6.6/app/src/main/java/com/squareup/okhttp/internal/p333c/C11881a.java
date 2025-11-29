package com.squareup.okhttp.internal.p333c;

import javax.security.auth.x500.X500Principal;

/* renamed from: com.squareup.okhttp.internal.c.a */
/* loaded from: classes5.dex */
final class C11881a {

    /* renamed from: a */
    private final String f40370a;

    /* renamed from: b */
    private final int f40371b;

    /* renamed from: c */
    private int f40372c;

    /* renamed from: d */
    private int f40373d;

    /* renamed from: e */
    private int f40374e;

    /* renamed from: f */
    private int f40375f;

    /* renamed from: g */
    private char[] f40376g;

    public C11881a(X500Principal x500Principal) {
        this.f40370a = x500Principal.getName("RFC2253");
        this.f40371b = this.f40370a.length();
    }

    /* renamed from: a */
    private String m32406a() {
        while (true) {
            int i = this.f40372c;
            if (i >= this.f40371b || this.f40376g[i] != ' ') {
                break;
            }
            this.f40372c = i + 1;
        }
        int i2 = this.f40372c;
        if (i2 == this.f40371b) {
            return null;
        }
        this.f40373d = i2;
        this.f40372c = i2 + 1;
        while (true) {
            int i3 = this.f40372c;
            if (i3 >= this.f40371b) {
                break;
            }
            char[] cArr = this.f40376g;
            if (cArr[i3] == '=' || cArr[i3] == ' ') {
                break;
            }
            this.f40372c = i3 + 1;
        }
        int i4 = this.f40372c;
        if (i4 < this.f40371b) {
            this.f40374e = i4;
            if (this.f40376g[i4] == ' ') {
                while (true) {
                    int i5 = this.f40372c;
                    if (i5 >= this.f40371b) {
                        break;
                    }
                    char[] cArr2 = this.f40376g;
                    if (cArr2[i5] == '=' || cArr2[i5] != ' ') {
                        break;
                    }
                    this.f40372c = i5 + 1;
                }
                char[] cArr3 = this.f40376g;
                int i6 = this.f40372c;
                if (cArr3[i6] != '=' || i6 == this.f40371b) {
                    throw new IllegalStateException("Unexpected end of DN: " + this.f40370a);
                }
            }
            this.f40372c++;
            while (true) {
                int i7 = this.f40372c;
                if (i7 >= this.f40371b || this.f40376g[i7] != ' ') {
                    break;
                }
                this.f40372c = i7 + 1;
            }
            int i8 = this.f40374e;
            int i9 = this.f40373d;
            if (i8 - i9 > 4) {
                char[] cArr4 = this.f40376g;
                if (cArr4[i9 + 3] == '.' && (cArr4[i9] == 'O' || cArr4[i9] == 'o')) {
                    char[] cArr5 = this.f40376g;
                    int i10 = this.f40373d;
                    if (cArr5[i10 + 1] == 'I' || cArr5[i10 + 1] == 'i') {
                        char[] cArr6 = this.f40376g;
                        int i11 = this.f40373d;
                        if (cArr6[i11 + 2] == 'D' || cArr6[i11 + 2] == 'd') {
                            this.f40373d += 4;
                        }
                    }
                }
            }
            char[] cArr7 = this.f40376g;
            int i12 = this.f40373d;
            return new String(cArr7, i12, this.f40374e - i12);
        }
        throw new IllegalStateException("Unexpected end of DN: " + this.f40370a);
    }

    /* renamed from: b */
    private String m32403b() {
        this.f40372c++;
        this.f40373d = this.f40372c;
        this.f40374e = this.f40373d;
        while (true) {
            int i = this.f40372c;
            if (i != this.f40371b) {
                char[] cArr = this.f40376g;
                if (cArr[i] == '\"') {
                    this.f40372c = i + 1;
                    while (true) {
                        int i2 = this.f40372c;
                        if (i2 >= this.f40371b || this.f40376g[i2] != ' ') {
                            break;
                        }
                        this.f40372c = i2 + 1;
                    }
                    char[] cArr2 = this.f40376g;
                    int i3 = this.f40373d;
                    return new String(cArr2, i3, this.f40374e - i3);
                }
                if (cArr[i] == '\\') {
                    cArr[this.f40374e] = m32400e();
                } else {
                    cArr[this.f40374e] = cArr[i];
                }
                this.f40372c++;
                this.f40374e++;
            } else {
                throw new IllegalStateException("Unexpected end of DN: " + this.f40370a);
            }
        }
    }

    /* renamed from: c */
    private String m32402c() {
        int i = this.f40372c;
        if (i + 4 < this.f40371b) {
            this.f40373d = i;
            this.f40372c = i + 1;
            while (true) {
                int i2 = this.f40372c;
                if (i2 == this.f40371b) {
                    break;
                }
                char[] cArr = this.f40376g;
                if (cArr[i2] == '+' || cArr[i2] == ',' || cArr[i2] == ';') {
                    break;
                } else if (cArr[i2] == ' ') {
                    this.f40374e = i2;
                    this.f40372c = i2 + 1;
                    while (true) {
                        int i3 = this.f40372c;
                        if (i3 >= this.f40371b || this.f40376g[i3] != ' ') {
                            break;
                        }
                        this.f40372c = i3 + 1;
                    }
                } else {
                    if (cArr[i2] >= 'A' && cArr[i2] <= 'F') {
                        cArr[i2] = (char) (cArr[i2] + ' ');
                    }
                    this.f40372c++;
                }
            }
            this.f40374e = this.f40372c;
            int i4 = this.f40374e;
            int i5 = this.f40373d;
            int i6 = i4 - i5;
            if (i6 < 5 || (i6 & 1) == 0) {
                throw new IllegalStateException("Unexpected end of DN: " + this.f40370a);
            }
            byte[] bArr = new byte[i6 / 2];
            int i7 = i5 + 1;
            for (int i8 = 0; i8 < bArr.length; i8++) {
                bArr[i8] = (byte) m32405a(i7);
                i7 += 2;
            }
            return new String(this.f40376g, this.f40373d, i6);
        }
        throw new IllegalStateException("Unexpected end of DN: " + this.f40370a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
        return new java.lang.String(r1, r2, r8.f40375f - r2);
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String m32401d() {
        /*
            r8 = this;
            int r0 = r8.f40372c
            r8.f40373d = r0
            r8.f40374e = r0
        L6:
            int r0 = r8.f40372c
            int r1 = r8.f40371b
            if (r0 < r1) goto L19
            java.lang.String r0 = new java.lang.String
            char[] r1 = r8.f40376g
            int r2 = r8.f40373d
            int r3 = r8.f40374e
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        L19:
            char[] r1 = r8.f40376g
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
            int r2 = r8.f40374e
            int r3 = r2 + 1
            r8.f40374e = r3
            char r3 = r1[r0]
            r1[r2] = r3
            int r0 = r0 + 1
            r8.f40372c = r0
            goto L6
        L40:
            int r0 = r8.f40374e
            int r2 = r0 + 1
            r8.f40374e = r2
            char r2 = r8.m32400e()
            r1[r0] = r2
            int r0 = r8.f40372c
            int r0 = r0 + 1
            r8.f40372c = r0
            goto L6
        L53:
            java.lang.String r0 = new java.lang.String
            char[] r1 = r8.f40376g
            int r2 = r8.f40373d
            int r3 = r8.f40374e
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        L60:
            int r2 = r8.f40374e
            r8.f40375f = r2
            int r0 = r0 + 1
            r8.f40372c = r0
            int r0 = r2 + 1
            r8.f40374e = r0
            r1[r2] = r6
        L6e:
            int r0 = r8.f40372c
            int r1 = r8.f40371b
            if (r0 >= r1) goto L87
            char[] r1 = r8.f40376g
            char r2 = r1[r0]
            if (r2 != r6) goto L87
            int r2 = r8.f40374e
            int r7 = r2 + 1
            r8.f40374e = r7
            r1[r2] = r6
            int r0 = r0 + 1
            r8.f40372c = r0
            goto L6e
        L87:
            int r0 = r8.f40372c
            int r1 = r8.f40371b
            if (r0 == r1) goto L9b
            char[] r1 = r8.f40376g
            char r2 = r1[r0]
            if (r2 == r3) goto L9b
            char r2 = r1[r0]
            if (r2 == r4) goto L9b
            char r0 = r1[r0]
            if (r0 != r5) goto L6
        L9b:
            java.lang.String r0 = new java.lang.String
            char[] r1 = r8.f40376g
            int r2 = r8.f40373d
            int r3 = r8.f40375f
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.p333c.C11881a.m32401d():java.lang.String");
    }

    /* renamed from: e */
    private char m32400e() {
        this.f40372c++;
        int i = this.f40372c;
        if (i != this.f40371b) {
            char c = this.f40376g[i];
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
                                return m32399f();
                        }
                }
            }
            return this.f40376g[this.f40372c];
        }
        throw new IllegalStateException("Unexpected end of DN: " + this.f40370a);
    }

    /* renamed from: f */
    private char m32399f() {
        int i;
        int i2;
        int a = m32405a(this.f40372c);
        this.f40372c++;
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
            this.f40372c++;
            int i4 = this.f40372c;
            if (i4 == this.f40371b || this.f40376g[i4] != '\\') {
                return '?';
            }
            this.f40372c = i4 + 1;
            int a2 = m32405a(this.f40372c);
            this.f40372c++;
            if ((a2 & 192) != 128) {
                return '?';
            }
            i2 = (i2 << 6) + (a2 & 63);
        }
        return (char) i2;
    }

    /* renamed from: a */
    private int m32405a(int i) {
        int i2;
        int i3;
        int i4 = i + 1;
        if (i4 < this.f40371b) {
            char c = this.f40376g[i];
            if (c >= '0' && c <= '9') {
                i2 = c - '0';
            } else if (c >= 'a' && c <= 'f') {
                i2 = c - 'W';
            } else if (c < 'A' || c > 'F') {
                throw new IllegalStateException("Malformed DN: " + this.f40370a);
            } else {
                i2 = c - '7';
            }
            char c2 = this.f40376g[i4];
            if (c2 >= '0' && c2 <= '9') {
                i3 = c2 - '0';
            } else if (c2 >= 'a' && c2 <= 'f') {
                i3 = c2 - 'W';
            } else if (c2 < 'A' || c2 > 'F') {
                throw new IllegalStateException("Malformed DN: " + this.f40370a);
            } else {
                i3 = c2 - '7';
            }
            return (i2 << 4) + i3;
        }
        throw new IllegalStateException("Malformed DN: " + this.f40370a);
    }

    /* renamed from: a */
    public String m32404a(String str) {
        String str2;
        this.f40372c = 0;
        this.f40373d = 0;
        this.f40374e = 0;
        this.f40375f = 0;
        this.f40376g = this.f40370a.toCharArray();
        String a = m32406a();
        if (a == null) {
            return null;
        }
        do {
            int i = this.f40372c;
            if (i == this.f40371b) {
                return null;
            }
            char c = this.f40376g[i];
            if (c == '\"') {
                str2 = m32403b();
            } else if (c != '#') {
                str2 = (c == '+' || c == ',' || c == ';') ? "" : m32401d();
            } else {
                str2 = m32402c();
            }
            if (str.equalsIgnoreCase(a)) {
                return str2;
            }
            int i2 = this.f40372c;
            if (i2 >= this.f40371b) {
                return null;
            }
            char[] cArr = this.f40376g;
            if (cArr[i2] == ',' || cArr[i2] == ';' || cArr[i2] == '+') {
                this.f40372c++;
                a = m32406a();
            } else {
                throw new IllegalStateException("Malformed DN: " + this.f40370a);
            }
        } while (a != null);
        throw new IllegalStateException("Malformed DN: " + this.f40370a);
    }
}
