package cn.jiguang.d.c;

import com.amazonaws.services.s3.model.InstructionFileId;
import java.io.Serializable;
import java.text.DecimalFormat;

/* loaded from: classes.dex */
public final class j implements Serializable, Comparable {
    public static final j a;
    public static final j b;
    private static final byte[] f = {0};
    private static final byte[] g = {1, 42};
    private static final DecimalFormat h = new DecimalFormat();
    private static final byte[] i = new byte[256];
    private static final j j;
    private byte[] c;
    private long d;
    private int e;

    static {
        h.setMinimumIntegerDigits(3);
        int i2 = 0;
        while (true) {
            byte[] bArr = i;
            if (i2 < bArr.length) {
                if (i2 < 65 || i2 > 90) {
                    i[i2] = (byte) i2;
                } else {
                    bArr[i2] = (byte) ((i2 - 65) + 97);
                }
                i2++;
            } else {
                j jVar = new j();
                a = jVar;
                jVar.b(f, 0, 1);
                j jVar2 = new j();
                b = jVar2;
                jVar2.c = new byte[0];
                j jVar3 = new j();
                j = jVar3;
                jVar3.b(g, 0, 1);
                return;
            }
        }
    }

    private j() {
    }

    public j(d dVar) {
        byte[] bArr = new byte[64];
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            int f2 = dVar.f();
            int i2 = f2 & 192;
            if (i2 != 0) {
                if (i2 == 192) {
                    int f3 = dVar.f() + ((f2 & (-193)) << 8);
                    if (f3 < dVar.a() - 2) {
                        if (!z2) {
                            dVar.d();
                            z2 = true;
                        }
                        dVar.b(f3);
                    } else {
                        throw new t("bad compression");
                    }
                } else {
                    throw new t("bad label type");
                }
            } else if (c() >= 128) {
                throw new t("too many labels");
            } else if (f2 == 0) {
                a(f, 0, 1);
                z = true;
            } else {
                bArr[0] = (byte) f2;
                dVar.a(bArr, 1, f2);
                a(bArr, 0, 1);
            }
        }
        if (z2) {
            dVar.e();
        }
    }

    private j(j jVar, int i2) {
        int c = jVar.c();
        if (i2 <= c) {
            this.c = jVar.c;
            int i3 = c - i2;
            b(i3);
            for (int i4 = 0; i4 < 7 && i4 < i3; i4++) {
                a(i4, jVar.a(i4 + i2));
            }
            return;
        }
        throw new IllegalArgumentException("attempted to remove too many labels");
    }

    private j(String str, j jVar) {
        int i2;
        boolean z;
        int i3;
        j jVar2;
        if (!str.equals("")) {
            if (str.equals("@")) {
                if (jVar == null) {
                    jVar2 = b;
                } else {
                    b(jVar, this);
                    return;
                }
            } else if (str.equals(InstructionFileId.DOT)) {
                jVar2 = a;
            } else {
                byte[] bArr = new byte[64];
                int i4 = 0;
                boolean z2 = false;
                int i5 = -1;
                int i6 = 1;
                int i7 = 0;
                for (int i8 = 0; i8 < str.length(); i8++) {
                    byte charAt = (byte) str.charAt(i8);
                    if (z2) {
                        if (charAt >= 48 && charAt <= 57 && i4 < 3) {
                            i4++;
                            i7 = (i7 * 10) + (charAt - 48);
                            if (i7 > 255) {
                                throw a(str, "bad escape");
                            } else if (i4 >= 3) {
                                charAt = (byte) i7;
                            } else {
                                continue;
                            }
                        } else if (i4 > 0 && i4 < 3) {
                            throw a(str, "bad escape");
                        }
                        if (i6 <= 63) {
                            i3 = i6 + 1;
                            bArr[i6] = charAt;
                            i5 = i6;
                            z2 = false;
                            i6 = i3;
                        } else {
                            throw a(str, "label too long");
                        }
                    } else {
                        if (charAt == 92) {
                            i4 = 0;
                            z2 = true;
                            i7 = 0;
                        } else if (charAt != 46) {
                            i5 = i5 == -1 ? i8 : i5;
                            if (i6 <= 63) {
                                i3 = i6 + 1;
                                bArr[i6] = charAt;
                                i6 = i3;
                            } else {
                                throw a(str, "label too long");
                            }
                        } else if (i5 != -1) {
                            bArr[0] = (byte) (i6 - 1);
                            a(str, bArr, 0, 1);
                            i5 = -1;
                            i6 = 1;
                        } else {
                            throw a(str, "invalid empty label");
                        }
                    }
                }
                if (i4 > 0 && i4 < 3) {
                    throw a(str, "bad escape");
                } else if (!z2) {
                    if (i5 == -1) {
                        z = true;
                        i2 = 0;
                        a(str, f, 0, 1);
                    } else {
                        i2 = 0;
                        bArr[0] = (byte) (i6 - 1);
                        a(str, bArr, 0, 1);
                        z = false;
                    }
                    if (!(jVar == null || z)) {
                        a(str, jVar.c, jVar.a(i2), jVar.c());
                        return;
                    }
                    return;
                } else {
                    throw a(str, "bad escape");
                }
            }
            b(jVar2, this);
            return;
        }
        throw a(str, "empty name");
    }

    private final int a(int i2) {
        if (i2 == 0 && c() == 0) {
            return 0;
        }
        if (i2 < 0 || i2 >= c()) {
            throw new IllegalArgumentException("label out of range");
        } else if (i2 < 7) {
            return ((int) (this.d >>> ((7 - i2) * 8))) & 255;
        } else {
            int a2 = a(6);
            for (int i3 = 6; i3 < i2; i3++) {
                a2 += this.c[a2] + 1;
            }
            return a2;
        }
    }

    public static j a(j jVar, j jVar2) {
        if (jVar.a()) {
            return jVar;
        }
        j jVar3 = new j();
        b(jVar, jVar3);
        jVar3.a(jVar2.c, jVar2.a(0), jVar2.c());
        return jVar3;
    }

    public static j a(String str) {
        return a(str, (j) null);
    }

    public static j a(String str, j jVar) {
        return (!str.equals("@") || jVar == null) ? str.equals(InstructionFileId.DOT) ? a : new j(str, jVar) : jVar;
    }

    private static s a(String str, String str2) {
        return new s("'" + str + "': " + str2);
    }

    private static String a(byte[] bArr, int i2) {
        StringBuffer stringBuffer = new StringBuffer();
        int i3 = i2 + 1;
        int i4 = bArr[i2];
        for (int i5 = i3; i5 < i3 + i4; i5++) {
            int i6 = bArr[i5] & 255;
            if (i6 <= 32 || i6 >= 127) {
                stringBuffer.append('\\');
                stringBuffer.append(h.format(i6));
            } else {
                if (i6 == 34 || i6 == 40 || i6 == 41 || i6 == 46 || i6 == 59 || i6 == 92 || i6 == 64 || i6 == 36) {
                    stringBuffer.append('\\');
                }
                stringBuffer.append((char) i6);
            }
        }
        return stringBuffer.toString();
    }

    private final void a(int i2, int i3) {
        if (i2 < 7) {
            int i4 = (7 - i2) * 8;
            this.d &= ~(255 << i4);
            this.d = (i3 << i4) | this.d;
        }
    }

    private final void a(String str, byte[] bArr, int i2, int i3) {
        try {
            a(bArr, i2, i3);
        } catch (k unused) {
            throw a(str, "Name too long");
        }
    }

    private final void a(byte[] bArr, int i2, int i3) {
        byte[] bArr2 = this.c;
        int length = bArr2 == null ? 0 : bArr2.length - a(0);
        int i4 = i2;
        int i5 = 0;
        for (int i6 = 0; i6 < i3; i6++) {
            int i7 = bArr[i4];
            if (i7 <= 63) {
                int i8 = i7 + 1;
                i4 += i8;
                i5 += i8;
            } else {
                throw new IllegalStateException("invalid label");
            }
        }
        int i9 = length + i5;
        if (i9 <= 255) {
            int c = c();
            int i10 = c + i3;
            if (i10 <= 128) {
                byte[] bArr3 = new byte[i9];
                if (length != 0) {
                    System.arraycopy(this.c, a(0), bArr3, 0, length);
                }
                System.arraycopy(bArr, i2, bArr3, length, i5);
                this.c = bArr3;
                for (int i11 = 0; i11 < i3; i11++) {
                    a(c + i11, length);
                    length += bArr3[length] + 1;
                }
                b(i10);
                return;
            }
            throw new IllegalStateException("too many labels");
        }
        throw new k();
    }

    private final void b(int i2) {
        this.d &= -256;
        this.d |= i2;
    }

    private static final void b(j jVar, j jVar2) {
        if (jVar.a(0) == 0) {
            jVar2.c = jVar.c;
            jVar2.d = jVar.d;
            return;
        }
        int a2 = jVar.a(0);
        int length = jVar.c.length - a2;
        int c = jVar.c();
        jVar2.c = new byte[length];
        System.arraycopy(jVar.c, a2, jVar2.c, 0, length);
        for (int i2 = 0; i2 < c && i2 < 7; i2++) {
            jVar2.a(i2, jVar.a(i2) - a2);
        }
        jVar2.b(c);
    }

    private final void b(byte[] bArr, int i2, int i3) {
        try {
            a(bArr, 0, 1);
        } catch (k unused) {
        }
    }

    private final int c() {
        return (int) (this.d & 255);
    }

    public final void a(e eVar) {
        byte[] bArr;
        int c = c();
        if (c == 0) {
            bArr = new byte[0];
        } else {
            byte[] bArr2 = new byte[this.c.length - a(0)];
            int a2 = a(0);
            int i2 = 0;
            int i3 = 0;
            while (i2 < c) {
                byte[] bArr3 = this.c;
                byte b2 = bArr3[a2];
                if (b2 <= 63) {
                    i3++;
                    int i4 = a2 + 1;
                    bArr2[i3] = bArr3[a2];
                    for (int i5 = 0; i5 < b2; i5++) {
                        i3++;
                        i4++;
                        bArr2[i3] = i[this.c[i4] & 255];
                    }
                    i2++;
                    a2 = i4;
                } else {
                    throw new IllegalStateException("invalid label");
                }
            }
            bArr = bArr2;
        }
        eVar.a(bArr);
    }

    public final void a(e eVar, b bVar) {
        int c = c();
        int i2 = 0;
        while (i2 < c - 1) {
            j jVar = i2 == 0 ? this : new j(this, i2);
            int i3 = -1;
            if (bVar != null) {
                i3 = bVar.a(jVar);
            }
            if (i3 >= 0) {
                eVar.c(49152 | i3);
                return;
            }
            if (bVar != null) {
                bVar.a(eVar.a(), jVar);
            }
            int a2 = a(i2);
            byte[] bArr = this.c;
            eVar.a(bArr, a2, bArr[a2] + 1);
            i2++;
        }
        eVar.b(0);
    }

    public final void a(e eVar, b bVar, boolean z) {
        if (z) {
            a(eVar);
        } else {
            a(eVar, (b) null);
        }
    }

    public final boolean a() {
        int c = c();
        return c != 0 && this.c[a(c - 1)] == 0;
    }

    public final int b() {
        return c();
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        j jVar = (j) obj;
        if (this == jVar) {
            return 0;
        }
        int c = c();
        int c2 = jVar.c();
        int i2 = c > c2 ? c2 : c;
        for (int i3 = 1; i3 <= i2; i3++) {
            int a2 = a(c - i3);
            int a3 = jVar.a(c2 - i3);
            byte b2 = this.c[a2];
            byte b3 = jVar.c[a3];
            for (int i4 = 0; i4 < b2 && i4 < b3; i4++) {
                byte[] bArr = i;
                int i5 = bArr[this.c[(i4 + a2) + 1] & 255] - bArr[jVar.c[(i4 + a3) + 1] & 255];
                if (i5 != 0) {
                    return i5;
                }
            }
            if (b2 != b3) {
                return b2 - b3;
            }
        }
        return c - c2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (jVar.e == 0) {
            jVar.hashCode();
        }
        if (this.e == 0) {
            hashCode();
        }
        if (!(jVar.e == this.e && jVar.c() == c())) {
            return false;
        }
        byte[] bArr = jVar.c;
        int a2 = jVar.a(0);
        int c = c();
        int a3 = a(0);
        int i2 = 0;
        while (i2 < c) {
            byte[] bArr2 = this.c;
            if (bArr2[a3] != bArr[a2]) {
                return false;
            }
            int i3 = a3 + 1;
            byte b2 = bArr2[a3];
            int i4 = a2 + 1;
            if (b2 <= 63) {
                for (int i5 = 0; i5 < b2; i5++) {
                    byte[] bArr3 = i;
                    i3++;
                    i4++;
                    if (bArr3[this.c[i3] & 255] != bArr3[bArr[i4] & 255]) {
                        return false;
                    }
                }
                i2++;
                a2 = i4;
                a3 = i3;
            } else {
                throw new IllegalStateException("invalid label");
            }
        }
        return true;
    }

    public final int hashCode() {
        int i2 = this.e;
        if (i2 != 0) {
            return i2;
        }
        int i3 = 0;
        int a2 = a(0);
        while (true) {
            byte[] bArr = this.c;
            if (a2 < bArr.length) {
                i3 += (i3 << 3) + i[bArr[a2] & 255];
                a2++;
            } else {
                this.e = i3;
                return this.e;
            }
        }
    }

    public final String toString() {
        int c = c();
        if (c == 0) {
            return "@";
        }
        int i2 = 0;
        if (c == 1 && this.c[a(0)] == 0) {
            return InstructionFileId.DOT;
        }
        StringBuffer stringBuffer = new StringBuffer();
        int a2 = a(0);
        while (true) {
            if (i2 >= c) {
                break;
            }
            byte b2 = this.c[a2];
            if (b2 > 63) {
                throw new IllegalStateException("invalid label");
            } else if (b2 == 0) {
                stringBuffer.append('.');
                break;
            } else {
                if (i2 > 0) {
                    stringBuffer.append('.');
                }
                stringBuffer.append(a(this.c, a2));
                a2 += b2 + 1;
                i2++;
            }
        }
        return stringBuffer.toString();
    }
}
