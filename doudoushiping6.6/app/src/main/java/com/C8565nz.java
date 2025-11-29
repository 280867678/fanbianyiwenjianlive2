package com;

import javax.security.auth.x500.X500Principal;

/* compiled from: ۖۢۢۖۢۢۢۖۖۢۢۢۖۢۢۖۖۖۢۢۖۖۢۢۖۢۖۢۢۢ */
/* renamed from: com.nz */
/* loaded from: classes6.dex */
public final class C8565nz {

    /* renamed from: a */
    public final String f27631a;

    /* renamed from: b */
    public final int f27632b;

    /* renamed from: c */
    public int f27633c;

    /* renamed from: d */
    public int f27634d;

    /* renamed from: e */
    public int f27635e;

    /* renamed from: f */
    public int f27636f;

    /* renamed from: g */
    public char[] f27637g;

    public C8565nz(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.f27631a = name;
        this.f27632b = name.length();
    }

    /* renamed from: a */
    public final char m42138a() {
        int i;
        int i2 = this.f27633c + 1;
        this.f27633c = i2;
        if (i2 != this.f27632b) {
            char c = this.f27637g[i2];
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
                                int a = m42137a(i2);
                                this.f27633c++;
                                if (a >= 128) {
                                    if (a < 192 || a > 247) {
                                        return '?';
                                    }
                                    if (a <= 223) {
                                        a &= 31;
                                        i = 1;
                                    } else if (a <= 239) {
                                        i = 2;
                                        a &= 15;
                                    } else {
                                        i = 3;
                                        a &= 7;
                                    }
                                    for (int i3 = 0; i3 < i; i3++) {
                                        int i4 = this.f27633c + 1;
                                        this.f27633c = i4;
                                        if (i4 == this.f27632b || this.f27637g[i4] != '\\') {
                                            return '?';
                                        }
                                        int i5 = i4 + 1;
                                        this.f27633c = i5;
                                        int a2 = m42137a(i5);
                                        this.f27633c++;
                                        if ((a2 & 192) != 128) {
                                            return '?';
                                        }
                                        a = (a << 6) + (a2 & 63);
                                    }
                                }
                                return (char) a;
                        }
                }
            }
            return this.f27637g[this.f27633c];
        }
        StringBuilder a3 = C7565hQ.m44562a("Unexpected end of DN: ");
        a3.append(this.f27631a);
        throw new IllegalStateException(a3.toString());
    }

    /* renamed from: a */
    public final int m42137a(int i) {
        int i2;
        int i3;
        int i4 = i + 1;
        if (i4 < this.f27632b) {
            char c = this.f27637g[i];
            if (c >= '0' && c <= '9') {
                i2 = c - '0';
            } else if (c >= 'a' && c <= 'f') {
                i2 = c - 'W';
            } else if (c < 'A' || c > 'F') {
                StringBuilder a = C7565hQ.m44562a("Malformed DN: ");
                a.append(this.f27631a);
                throw new IllegalStateException(a.toString());
            } else {
                i2 = c - '7';
            }
            char c2 = this.f27637g[i4];
            if (c2 >= '0' && c2 <= '9') {
                i3 = c2 - '0';
            } else if (c2 >= 'a' && c2 <= 'f') {
                i3 = c2 - 'W';
            } else if (c2 < 'A' || c2 > 'F') {
                StringBuilder a2 = C7565hQ.m44562a("Malformed DN: ");
                a2.append(this.f27631a);
                throw new IllegalStateException(a2.toString());
            } else {
                i3 = c2 - '7';
            }
            return (i2 << 4) + i3;
        }
        StringBuilder a3 = C7565hQ.m44562a("Malformed DN: ");
        a3.append(this.f27631a);
        throw new IllegalStateException(a3.toString());
    }

    /* renamed from: b */
    public final String m42136b() {
        char[] cArr;
        while (true) {
            int i = this.f27633c;
            if (i >= this.f27632b || this.f27637g[i] != ' ') {
                break;
            }
            this.f27633c = i + 1;
        }
        int i2 = this.f27633c;
        if (i2 == this.f27632b) {
            return null;
        }
        this.f27634d = i2;
        do {
            this.f27633c = i2 + 1;
            i2 = this.f27633c;
            if (i2 >= this.f27632b) {
                break;
            }
            cArr = this.f27637g;
            if (cArr[i2] == '=') {
                break;
            }
        } while (cArr[i2] != ' ');
        int i3 = this.f27633c;
        if (i3 < this.f27632b) {
            this.f27635e = i3;
            if (this.f27637g[i3] == ' ') {
                while (true) {
                    int i4 = this.f27633c;
                    if (i4 >= this.f27632b) {
                        break;
                    }
                    char[] cArr2 = this.f27637g;
                    if (cArr2[i4] == '=' || cArr2[i4] != ' ') {
                        break;
                    }
                    this.f27633c = i4 + 1;
                }
                char[] cArr3 = this.f27637g;
                int i5 = this.f27633c;
                if (cArr3[i5] != '=' || i5 == this.f27632b) {
                    StringBuilder a = C7565hQ.m44562a("Unexpected end of DN: ");
                    a.append(this.f27631a);
                    throw new IllegalStateException(a.toString());
                }
            }
            int i6 = this.f27633c;
            do {
                this.f27633c = i6 + 1;
                i6 = this.f27633c;
                if (i6 >= this.f27632b) {
                    break;
                }
            } while (this.f27637g[i6] == ' ');
            int i7 = this.f27635e;
            int i8 = this.f27634d;
            if (i7 - i8 > 4) {
                char[] cArr4 = this.f27637g;
                if (cArr4[i8 + 3] == '.' && (cArr4[i8] == 'O' || cArr4[i8] == 'o')) {
                    char[] cArr5 = this.f27637g;
                    int i9 = this.f27634d;
                    if (cArr5[i9 + 1] == 'I' || cArr5[i9 + 1] == 'i') {
                        char[] cArr6 = this.f27637g;
                        int i10 = this.f27634d;
                        if (cArr6[i10 + 2] == 'D' || cArr6[i10 + 2] == 'd') {
                            this.f27634d += 4;
                        }
                    }
                }
            }
            char[] cArr7 = this.f27637g;
            int i11 = this.f27634d;
            return new String(cArr7, i11, this.f27635e - i11);
        }
        StringBuilder a2 = C7565hQ.m44562a("Unexpected end of DN: ");
        a2.append(this.f27631a);
        throw new IllegalStateException(a2.toString());
    }
}
