package p054c.p055a.p064i;

import javax.security.auth.x500.X500Principal;

/* renamed from: c.a.i.c */
/* loaded from: classes.dex */
final class DistinguishedNameParser {

    /* renamed from: a */
    private final String f4794a;

    /* renamed from: b */
    private final int f4795b;

    /* renamed from: c */
    private int f4796c;

    /* renamed from: d */
    private int f4797d;

    /* renamed from: e */
    private int f4798e;

    /* renamed from: f */
    private int f4799f;

    /* renamed from: g */
    private char[] f4800g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DistinguishedNameParser(X500Principal x500Principal) {
        this.f4794a = x500Principal.getName("RFC2253");
        this.f4795b = this.f4794a.length();
    }

    /* renamed from: a */
    private String m21213a() {
        while (true) {
            int i = this.f4796c;
            if (i >= this.f4795b || this.f4800g[i] != ' ') {
                break;
            }
            this.f4796c = i + 1;
        }
        int i2 = this.f4796c;
        if (i2 == this.f4795b) {
            return null;
        }
        this.f4797d = i2;
        this.f4796c = i2 + 1;
        while (true) {
            int i3 = this.f4796c;
            if (i3 >= this.f4795b) {
                break;
            }
            char[] cArr = this.f4800g;
            if (cArr[i3] == '=' || cArr[i3] == ' ') {
                break;
            }
            this.f4796c = i3 + 1;
        }
        int i4 = this.f4796c;
        if (i4 < this.f4795b) {
            this.f4798e = i4;
            if (this.f4800g[i4] == ' ') {
                while (true) {
                    int i5 = this.f4796c;
                    if (i5 >= this.f4795b) {
                        break;
                    }
                    char[] cArr2 = this.f4800g;
                    if (cArr2[i5] == '=' || cArr2[i5] != ' ') {
                        break;
                    }
                    this.f4796c = i5 + 1;
                }
                char[] cArr3 = this.f4800g;
                int i6 = this.f4796c;
                if (cArr3[i6] != '=' || i6 == this.f4795b) {
                    throw new IllegalStateException("Unexpected end of DN: " + this.f4794a);
                }
            }
            this.f4796c++;
            while (true) {
                int i7 = this.f4796c;
                if (i7 >= this.f4795b || this.f4800g[i7] != ' ') {
                    break;
                }
                this.f4796c = i7 + 1;
            }
            int i8 = this.f4798e;
            int i9 = this.f4797d;
            if (i8 - i9 > 4) {
                char[] cArr4 = this.f4800g;
                if (cArr4[i9 + 3] == '.' && (cArr4[i9] == 'O' || cArr4[i9] == 'o')) {
                    char[] cArr5 = this.f4800g;
                    int i10 = this.f4797d;
                    if (cArr5[i10 + 1] == 'I' || cArr5[i10 + 1] == 'i') {
                        char[] cArr6 = this.f4800g;
                        int i11 = this.f4797d;
                        if (cArr6[i11 + 2] == 'D' || cArr6[i11 + 2] == 'd') {
                            this.f4797d += 4;
                        }
                    }
                }
            }
            char[] cArr7 = this.f4800g;
            int i12 = this.f4797d;
            return new String(cArr7, i12, this.f4798e - i12);
        }
        throw new IllegalStateException("Unexpected end of DN: " + this.f4794a);
    }

    /* renamed from: b */
    private String m21210b() {
        this.f4796c++;
        this.f4797d = this.f4796c;
        this.f4798e = this.f4797d;
        while (true) {
            int i = this.f4796c;
            if (i != this.f4795b) {
                char[] cArr = this.f4800g;
                if (cArr[i] == '\"') {
                    this.f4796c = i + 1;
                    while (true) {
                        int i2 = this.f4796c;
                        if (i2 >= this.f4795b || this.f4800g[i2] != ' ') {
                            break;
                        }
                        this.f4796c = i2 + 1;
                    }
                    char[] cArr2 = this.f4800g;
                    int i3 = this.f4797d;
                    return new String(cArr2, i3, this.f4798e - i3);
                }
                if (cArr[i] == '\\') {
                    cArr[this.f4798e] = m21207e();
                } else {
                    cArr[this.f4798e] = cArr[i];
                }
                this.f4796c++;
                this.f4798e++;
            } else {
                throw new IllegalStateException("Unexpected end of DN: " + this.f4794a);
            }
        }
    }

    /* renamed from: c */
    private String m21209c() {
        int i = this.f4796c;
        if (i + 4 < this.f4795b) {
            this.f4797d = i;
            this.f4796c = i + 1;
            while (true) {
                int i2 = this.f4796c;
                if (i2 == this.f4795b) {
                    break;
                }
                char[] cArr = this.f4800g;
                if (cArr[i2] == '+' || cArr[i2] == ',' || cArr[i2] == ';') {
                    break;
                } else if (cArr[i2] == ' ') {
                    this.f4798e = i2;
                    this.f4796c = i2 + 1;
                    while (true) {
                        int i3 = this.f4796c;
                        if (i3 >= this.f4795b || this.f4800g[i3] != ' ') {
                            break;
                        }
                        this.f4796c = i3 + 1;
                    }
                } else {
                    if (cArr[i2] >= 'A' && cArr[i2] <= 'F') {
                        cArr[i2] = (char) (cArr[i2] + ' ');
                    }
                    this.f4796c++;
                }
            }
            this.f4798e = this.f4796c;
            int i4 = this.f4798e;
            int i5 = this.f4797d;
            int i6 = i4 - i5;
            if (i6 < 5 || (i6 & 1) == 0) {
                throw new IllegalStateException("Unexpected end of DN: " + this.f4794a);
            }
            byte[] bArr = new byte[i6 / 2];
            int i7 = i5 + 1;
            for (int i8 = 0; i8 < bArr.length; i8++) {
                bArr[i8] = (byte) m21212a(i7);
                i7 += 2;
            }
            return new String(this.f4800g, this.f4797d, i6);
        }
        throw new IllegalStateException("Unexpected end of DN: " + this.f4794a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a6, code lost:
        return new java.lang.String(r1, r2, r6.f4799f - r2);
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String m21208d() {
        /*
            r6 = this;
            int r0 = r6.f4796c
            r6.f4797d = r0
            r6.f4798e = r0
        L_0x0006:
            int r0 = r6.f4796c
            int r1 = r6.f4795b
            if (r0 < r1) goto L_0x0019
            java.lang.String r0 = new java.lang.String
            char[] r1 = r6.f4800g
            int r2 = r6.f4797d
            int r3 = r6.f4798e
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        L_0x0019:
            char[] r1 = r6.f4800g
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
            int r2 = r6.f4798e
            int r3 = r2 + 1
            r6.f4798e = r3
            char r3 = r1[r0]
            r1[r2] = r3
            int r0 = r0 + 1
            r6.f4796c = r0
            goto L_0x0006
        L_0x003b:
            int r0 = r6.f4798e
            int r2 = r0 + 1
            r6.f4798e = r2
            char r2 = r6.m21207e()
            r1[r0] = r2
            int r0 = r6.f4796c
            int r0 = r0 + 1
            r6.f4796c = r0
            goto L_0x0006
        L_0x004e:
            java.lang.String r0 = new java.lang.String
            char[] r1 = r6.f4800g
            int r2 = r6.f4797d
            int r3 = r6.f4798e
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        L_0x005b:
            int r2 = r6.f4798e
            r6.f4799f = r2
            int r0 = r0 + 1
            r6.f4796c = r0
            int r0 = r2 + 1
            r6.f4798e = r0
            r1[r2] = r4
        L_0x0069:
            int r0 = r6.f4796c
            int r1 = r6.f4795b
            if (r0 >= r1) goto L_0x0082
            char[] r1 = r6.f4800g
            char r2 = r1[r0]
            if (r2 != r4) goto L_0x0082
            int r2 = r6.f4798e
            int r5 = r2 + 1
            r6.f4798e = r5
            r1[r2] = r4
            int r0 = r0 + 1
            r6.f4796c = r0
            goto L_0x0069
        L_0x0082:
            int r0 = r6.f4796c
            int r1 = r6.f4795b
            if (r0 == r1) goto L_0x009a
            char[] r1 = r6.f4800g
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
            char[] r1 = r6.f4800g
            int r2 = r6.f4797d
            int r3 = r6.f4799f
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p054c.p055a.p064i.DistinguishedNameParser.m21208d():java.lang.String");
    }

    /* renamed from: e */
    private char m21207e() {
        this.f4796c++;
        int i = this.f4796c;
        if (i != this.f4795b) {
            char c = this.f4800g[i];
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
                                        return m21206f();
                                }
                        }
                }
            }
            return this.f4800g[this.f4796c];
        }
        throw new IllegalStateException("Unexpected end of DN: " + this.f4794a);
    }

    /* renamed from: f */
    private char m21206f() {
        int i;
        int i2;
        int a = m21212a(this.f4796c);
        this.f4796c++;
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
            this.f4796c++;
            int i4 = this.f4796c;
            if (i4 == this.f4795b || this.f4800g[i4] != '\\') {
                return '?';
            }
            this.f4796c = i4 + 1;
            int a2 = m21212a(this.f4796c);
            this.f4796c++;
            if ((a2 & 192) != 128) {
                return '?';
            }
            i2 = (i2 << 6) + (a2 & 63);
        }
        return (char) i2;
    }

    /* renamed from: a */
    private int m21212a(int i) {
        int i2;
        int i3;
        int i4 = i + 1;
        if (i4 < this.f4795b) {
            char c = this.f4800g[i];
            if (c >= '0' && c <= '9') {
                i2 = c - '0';
            } else if (c >= 'a' && c <= 'f') {
                i2 = c - 'W';
            } else if (c < 'A' || c > 'F') {
                throw new IllegalStateException("Malformed DN: " + this.f4794a);
            } else {
                i2 = c - '7';
            }
            char c2 = this.f4800g[i4];
            if (c2 >= '0' && c2 <= '9') {
                i3 = c2 - '0';
            } else if (c2 >= 'a' && c2 <= 'f') {
                i3 = c2 - 'W';
            } else if (c2 < 'A' || c2 > 'F') {
                throw new IllegalStateException("Malformed DN: " + this.f4794a);
            } else {
                i3 = c2 - '7';
            }
            return (i2 << 4) + i3;
        }
        throw new IllegalStateException("Malformed DN: " + this.f4794a);
    }

    /* renamed from: a */
    public String m21211a(String str) {
        this.f4796c = 0;
        this.f4797d = 0;
        this.f4798e = 0;
        this.f4799f = 0;
        this.f4800g = this.f4794a.toCharArray();
        String a = m21213a();
        if (a == null) {
            return null;
        }
        do {
            String str2 = "";
            int i = this.f4796c;
            if (i == this.f4795b) {
                return null;
            }
            switch (this.f4800g[i]) {
                case '\"':
                    str2 = m21210b();
                    break;
                case '#':
                    str2 = m21209c();
                    break;
                case '+':
                case ',':
                case ';':
                    break;
                default:
                    str2 = m21208d();
                    break;
            }
            if (str.equalsIgnoreCase(a)) {
                return str2;
            }
            int i2 = this.f4796c;
            if (i2 >= this.f4795b) {
                return null;
            }
            char[] cArr = this.f4800g;
            if (cArr[i2] == ',' || cArr[i2] == ';' || cArr[i2] == '+') {
                this.f4796c++;
                a = m21213a();
            } else {
                throw new IllegalStateException("Malformed DN: " + this.f4794a);
            }
        } while (a != null);
        throw new IllegalStateException("Malformed DN: " + this.f4794a);
    }
}
