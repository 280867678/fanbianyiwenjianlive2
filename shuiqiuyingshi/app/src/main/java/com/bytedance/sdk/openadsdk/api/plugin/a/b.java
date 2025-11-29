package com.bytedance.sdk.openadsdk.api.plugin.a;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import javax.security.auth.x500.X500Principal;

/* compiled from: DistinguishedNameParser.java */
/* loaded from: classes7.dex */
final class b {

    /* renamed from: a  reason: collision with root package name */
    private final String f1086a;

    /* renamed from: b  reason: collision with root package name */
    private final int f1087b;
    private int c;
    private int d;
    private int e;
    private int f;
    private char[] g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.f1086a = name;
        this.f1087b = name.length();
    }

    private String a() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        while (true) {
            i = this.c;
            i2 = this.f1087b;
            if (i >= i2 || this.g[i] != ' ') {
                break;
            }
            this.c = i + 1;
        }
        if (i == i2) {
            return null;
        }
        this.d = i;
        this.c = i + 1;
        while (true) {
            i3 = this.c;
            i4 = this.f1087b;
            if (i3 >= i4) {
                break;
            }
            char[] cArr = this.g;
            if (cArr[i3] == '=' || cArr[i3] == ' ') {
                break;
            }
            this.c = i3 + 1;
        }
        if (i3 >= i4) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f1086a);
        }
        this.e = i3;
        if (this.g[i3] == ' ') {
            while (true) {
                i5 = this.c;
                i6 = this.f1087b;
                if (i5 >= i6) {
                    break;
                }
                char[] cArr2 = this.g;
                if (cArr2[i5] == '=' || cArr2[i5] != ' ') {
                    break;
                }
                this.c = i5 + 1;
            }
            if (this.g[i5] != '=' || i5 == i6) {
                throw new IllegalStateException("Unexpected end of DN: " + this.f1086a);
            }
        }
        this.c++;
        while (true) {
            int i7 = this.c;
            if (i7 >= this.f1087b || this.g[i7] != ' ') {
                break;
            }
            this.c = i7 + 1;
        }
        int i8 = this.e;
        int i9 = this.d;
        if (i8 - i9 > 4) {
            char[] cArr3 = this.g;
            if (cArr3[i9 + 3] == '.' && ((cArr3[i9] == 'O' || cArr3[i9] == 'o') && ((cArr3[i9 + 1] == 'I' || cArr3[i9 + 1] == 'i') && (cArr3[i9 + 2] == 'D' || cArr3[i9 + 2] == 'd')))) {
                this.d = i9 + 4;
            }
        }
        char[] cArr4 = this.g;
        int i10 = this.d;
        return new String(cArr4, i10, this.e - i10);
    }

    private String b() {
        int i = this.c + 1;
        this.c = i;
        this.d = i;
        this.e = i;
        while (true) {
            int i2 = this.c;
            if (i2 == this.f1087b) {
                throw new IllegalStateException("Unexpected end of DN: " + this.f1086a);
            }
            char[] cArr = this.g;
            if (cArr[i2] == '\"') {
                this.c = i2 + 1;
                while (true) {
                    int i3 = this.c;
                    if (i3 >= this.f1087b || this.g[i3] != ' ') {
                        break;
                    }
                    this.c = i3 + 1;
                }
                char[] cArr2 = this.g;
                int i4 = this.d;
                return new String(cArr2, i4, this.e - i4);
            }
            if (cArr[i2] == '\\') {
                cArr[this.e] = e();
            } else {
                cArr[this.e] = cArr[i2];
            }
            this.c++;
            this.e++;
        }
    }

    private String c() {
        int i;
        int i2 = this.c;
        if (i2 + 4 >= this.f1087b) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f1086a);
        }
        this.d = i2;
        this.c = i2 + 1;
        while (true) {
            i = this.c;
            if (i == this.f1087b) {
                break;
            }
            char[] cArr = this.g;
            if (cArr[i] == '+' || cArr[i] == ',' || cArr[i] == ';') {
                break;
            } else if (cArr[i] == ' ') {
                this.e = i;
                this.c = i + 1;
                while (true) {
                    int i3 = this.c;
                    if (i3 >= this.f1087b || this.g[i3] != ' ') {
                        break;
                    }
                    this.c = i3 + 1;
                }
            } else {
                if (cArr[i] >= 'A' && cArr[i] <= 'F') {
                    cArr[i] = (char) (cArr[i] + ' ');
                }
                this.c = i + 1;
            }
        }
        this.e = i;
        int i4 = this.e;
        int i5 = this.d;
        int i6 = i4 - i5;
        if (i6 < 5 || (i6 & 1) == 0) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f1086a);
        }
        int i7 = i6 / 2;
        byte[] bArr = new byte[i7];
        int i8 = i5 + 1;
        for (int i9 = 0; i9 < i7; i9++) {
            bArr[i9] = (byte) a(i8);
            i8 += 2;
        }
        return new String(this.g, this.d, i6);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a3, code lost:
        return new java.lang.String(r1, r2, r8.f - r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String d() {
        int i;
        int i2;
        int i3 = this.c;
        this.d = i3;
        this.e = i3;
        while (true) {
            int i4 = this.c;
            if (i4 >= this.f1087b) {
                char[] cArr = this.g;
                int i5 = this.d;
                return new String(cArr, i5, this.e - i5);
            }
            char[] cArr2 = this.g;
            char c = cArr2[i4];
            if (c == ' ') {
                int i6 = this.e;
                this.f = i6;
                this.c = i4 + 1;
                this.e = i6 + 1;
                cArr2[i6] = ' ';
                while (true) {
                    i = this.c;
                    i2 = this.f1087b;
                    if (i >= i2) {
                        break;
                    }
                    char[] cArr3 = this.g;
                    if (cArr3[i] != ' ') {
                        break;
                    }
                    int i7 = this.e;
                    this.e = i7 + 1;
                    cArr3[i7] = ' ';
                    this.c = i + 1;
                }
                if (i == i2) {
                    break;
                }
                char[] cArr4 = this.g;
                if (cArr4[i] == ',' || cArr4[i] == '+' || cArr4[i] == ';') {
                    break;
                }
            } else if (c == ';') {
                break;
            } else if (c == '\\') {
                int i8 = this.e;
                this.e = i8 + 1;
                cArr2[i8] = e();
                this.c++;
            } else if (c == '+' || c == ',') {
                break;
            } else {
                int i9 = this.e;
                this.e = i9 + 1;
                cArr2[i9] = cArr2[i4];
                this.c = i4 + 1;
            }
        }
        char[] cArr5 = this.g;
        int i10 = this.d;
        return new String(cArr5, i10, this.e - i10);
    }

    private char e() {
        int i = this.c + 1;
        this.c = i;
        if (i == this.f1087b) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f1086a);
        }
        char[] cArr = this.g;
        char c = cArr[i];
        if (c != ' ' && c != '%' && c != '\\' && c != '_' && c != '\"' && c != '#') {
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
                            return f();
                    }
            }
        }
        return cArr[i];
    }

    private char f() {
        int i;
        int i2;
        int a2 = a(this.c);
        this.c++;
        if (a2 < 128) {
            return (char) a2;
        }
        if (a2 < 192 || a2 > 247) {
            return '?';
        }
        if (a2 <= 223) {
            i2 = a2 & 31;
            i = 1;
        } else if (a2 <= 239) {
            i = 2;
            i2 = a2 & 15;
        } else {
            i = 3;
            i2 = a2 & 7;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = this.c + 1;
            this.c = i4;
            if (i4 == this.f1087b || this.g[i4] != '\\') {
                return '?';
            }
            int i5 = i4 + 1;
            this.c = i5;
            int a3 = a(i5);
            this.c++;
            if ((a3 & PsExtractor.AUDIO_STREAM) != 128) {
                return '?';
            }
            i2 = (i2 << 6) + (a3 & 63);
        }
        return (char) i2;
    }

    private int a(int i) {
        int i2;
        int i3;
        int i4 = i + 1;
        if (i4 >= this.f1087b) {
            throw new IllegalStateException("Malformed DN: " + this.f1086a);
        }
        char[] cArr = this.g;
        char c = cArr[i];
        if (c >= '0' && c <= '9') {
            i2 = c - '0';
        } else if (c >= 'a' && c <= 'f') {
            i2 = c - 'W';
        } else if (c < 'A' || c > 'F') {
            throw new IllegalStateException("Malformed DN: " + this.f1086a);
        } else {
            i2 = c - '7';
        }
        char c2 = cArr[i4];
        if (c2 >= '0' && c2 <= '9') {
            i3 = c2 - '0';
        } else if (c2 >= 'a' && c2 <= 'f') {
            i3 = c2 - 'W';
        } else if (c2 < 'A' || c2 > 'F') {
            throw new IllegalStateException("Malformed DN: " + this.f1086a);
        } else {
            i3 = c2 - '7';
        }
        return (i2 << 4) + i3;
    }

    public String a(String str) {
        String b2;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.g = this.f1086a.toCharArray();
        String a2 = a();
        if (a2 == null) {
            return null;
        }
        do {
            int i = this.c;
            if (i == this.f1087b) {
                return null;
            }
            char c = this.g[i];
            if (c == '\"') {
                b2 = b();
            } else if (c == '#') {
                b2 = c();
            } else {
                b2 = (c == '+' || c == ',' || c == ';') ? "" : d();
            }
            if (str.equalsIgnoreCase(a2)) {
                return b2;
            }
            int i2 = this.c;
            if (i2 >= this.f1087b) {
                return null;
            }
            char[] cArr = this.g;
            if (cArr[i2] != ',' && cArr[i2] != ';' && cArr[i2] != '+') {
                throw new IllegalStateException("Malformed DN: " + this.f1086a);
            }
            this.c = i2 + 1;
            a2 = a();
        } while (a2 != null);
        throw new IllegalStateException("Malformed DN: " + this.f1086a);
    }
}
