package f;

import b.a.a.a.a;
import d.j.b.d;
import f.a0.b;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class e implements g, f, Cloneable, ByteChannel {

    /* renamed from: b  reason: collision with root package name */
    public t f3435b;

    /* renamed from: c  reason: collision with root package name */
    public long f3436c;

    public long A(byte b2, long j, long j2) {
        t tVar;
        long j3 = 0;
        if (0 <= j && j2 >= j) {
            long j4 = this.f3436c;
            if (j2 > j4) {
                j2 = j4;
            }
            if (!(j == j2 || (tVar = this.f3435b) == null)) {
                if (j4 - j < j) {
                    while (j4 > j) {
                        tVar = tVar.f3474g;
                        d.b(tVar);
                        j4 -= tVar.f3470c - tVar.f3469b;
                    }
                    while (j4 < j2) {
                        byte[] bArr = tVar.f3468a;
                        int min = (int) Math.min(tVar.f3470c, (tVar.f3469b + j2) - j4);
                        for (int i = (int) ((tVar.f3469b + j) - j4); i < min; i++) {
                            if (bArr[i] == b2) {
                                return (i - tVar.f3469b) + j4;
                            }
                        }
                        j4 += tVar.f3470c - tVar.f3469b;
                        tVar = tVar.f3473f;
                        d.b(tVar);
                        j = j4;
                    }
                } else {
                    while (true) {
                        long j5 = (tVar.f3470c - tVar.f3469b) + j3;
                        if (j5 > j) {
                            break;
                        }
                        tVar = tVar.f3473f;
                        d.b(tVar);
                        j3 = j5;
                    }
                    while (j3 < j2) {
                        byte[] bArr2 = tVar.f3468a;
                        int min2 = (int) Math.min(tVar.f3470c, (tVar.f3469b + j2) - j3);
                        for (int i2 = (int) ((tVar.f3469b + j) - j3); i2 < min2; i2++) {
                            if (bArr2[i2] == b2) {
                                return (i2 - tVar.f3469b) + j3;
                            }
                        }
                        j3 += tVar.f3470c - tVar.f3469b;
                        tVar = tVar.f3473f;
                        d.b(tVar);
                        j = j3;
                    }
                }
            }
            return -1L;
        }
        StringBuilder i3 = a.i("size=");
        i3.append(this.f3436c);
        i3.append(" fromIndex=");
        i3.append(j);
        i3.append(" toIndex=");
        i3.append(j2);
        throw new IllegalArgumentException(i3.toString().toString());
    }

    public long B(h hVar) {
        int i;
        d.d(hVar, "targetBytes");
        d.d(hVar, "targetBytes");
        t tVar = this.f3435b;
        if (tVar == null) {
            return -1L;
        }
        long j = this.f3436c;
        long j2 = 0;
        if (j - 0 < 0) {
            while (j > 0) {
                tVar = tVar.f3474g;
                d.b(tVar);
                j -= tVar.f3470c - tVar.f3469b;
            }
            if (hVar.c() == 2) {
                byte f2 = hVar.f(0);
                byte f3 = hVar.f(1);
                while (j < this.f3436c) {
                    byte[] bArr = tVar.f3468a;
                    i = (int) ((tVar.f3469b + j2) - j);
                    int i2 = tVar.f3470c;
                    while (i < i2) {
                        byte b2 = bArr[i];
                        if (!(b2 == f2 || b2 == f3)) {
                            i++;
                        }
                    }
                    j2 = (tVar.f3470c - tVar.f3469b) + j;
                    tVar = tVar.f3473f;
                    d.b(tVar);
                    j = j2;
                }
                return -1L;
            }
            byte[] e2 = hVar.e();
            while (j < this.f3436c) {
                byte[] bArr2 = tVar.f3468a;
                i = (int) ((tVar.f3469b + j2) - j);
                int i3 = tVar.f3470c;
                while (i < i3) {
                    byte b3 = bArr2[i];
                    for (byte b4 : e2) {
                        if (b3 != b4) {
                        }
                    }
                    i++;
                }
                j2 = (tVar.f3470c - tVar.f3469b) + j;
                tVar = tVar.f3473f;
                d.b(tVar);
                j = j2;
            }
            return -1L;
        }
        j = 0;
        while (true) {
            long j3 = (tVar.f3470c - tVar.f3469b) + j;
            if (j3 > 0) {
                break;
            }
            tVar = tVar.f3473f;
            d.b(tVar);
            j = j3;
        }
        if (hVar.c() == 2) {
            byte f4 = hVar.f(0);
            byte f5 = hVar.f(1);
            while (j < this.f3436c) {
                byte[] bArr3 = tVar.f3468a;
                i = (int) ((tVar.f3469b + j2) - j);
                int i4 = tVar.f3470c;
                while (i < i4) {
                    byte b5 = bArr3[i];
                    if (!(b5 == f4 || b5 == f5)) {
                        i++;
                    }
                }
                j2 = (tVar.f3470c - tVar.f3469b) + j;
                tVar = tVar.f3473f;
                d.b(tVar);
                j = j2;
            }
            return -1L;
        }
        byte[] e3 = hVar.e();
        while (j < this.f3436c) {
            byte[] bArr4 = tVar.f3468a;
            i = (int) ((tVar.f3469b + j2) - j);
            int i5 = tVar.f3470c;
            while (i < i5) {
                byte b6 = bArr4[i];
                for (byte b7 : e3) {
                    if (b6 != b7) {
                    }
                }
                i++;
            }
            j2 = (tVar.f3470c - tVar.f3469b) + j;
            tVar = tVar.f3473f;
            d.b(tVar);
            j = j2;
        }
        return -1L;
        return (i - tVar.f3469b) + j;
    }

    public h C() {
        return h(this.f3436c);
    }

    public short D() {
        int k = k() & 65535;
        return (short) (((k & 255) << 8) | ((65280 & k) >>> 8));
    }

    public String E(long j, Charset charset) {
        d.d(charset, "charset");
        if (!(j >= 0 && j <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        } else if (this.f3436c < j) {
            throw new EOFException();
        } else if (j == 0) {
            return "";
        } else {
            t tVar = this.f3435b;
            d.b(tVar);
            int i = tVar.f3469b;
            if (i + j > tVar.f3470c) {
                return new String(t(j), charset);
            }
            int i2 = (int) j;
            String str = new String(tVar.f3468a, i, i2, charset);
            int i3 = tVar.f3469b + i2;
            tVar.f3469b = i3;
            this.f3436c -= j;
            if (i3 == tVar.f3470c) {
                this.f3435b = tVar.a();
                u.a(tVar);
            }
            return str;
        }
    }

    public String F() {
        return E(this.f3436c, d.m.a.f2928a);
    }

    public String G(long j) {
        return E(j, d.m.a.f2928a);
    }

    public final h H(int i) {
        if (i == 0) {
            return h.f3437e;
        }
        b.b.a.a.a.i(this.f3436c, 0L, i);
        t tVar = this.f3435b;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            d.b(tVar);
            int i5 = tVar.f3470c;
            int i6 = tVar.f3469b;
            if (i5 != i6) {
                i3 += i5 - i6;
                i4++;
                tVar = tVar.f3473f;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        byte[][] bArr = new byte[i4];
        int[] iArr = new int[i4 * 2];
        t tVar2 = this.f3435b;
        int i7 = 0;
        while (i2 < i) {
            d.b(tVar2);
            bArr[i7] = tVar2.f3468a;
            i2 += tVar2.f3470c - tVar2.f3469b;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = tVar2.f3469b;
            tVar2.f3471d = true;
            i7++;
            tVar2 = tVar2.f3473f;
        }
        return new v(bArr, iArr);
    }

    public final t I(int i) {
        boolean z = true;
        if (i < 1 || i > 8192) {
            z = false;
        }
        if (z) {
            t tVar = this.f3435b;
            if (tVar == null) {
                t b2 = u.b();
                this.f3435b = b2;
                b2.f3474g = b2;
                b2.f3473f = b2;
                return b2;
            }
            d.b(tVar);
            t tVar2 = tVar.f3474g;
            d.b(tVar2);
            if (tVar2.f3470c + i <= 8192 && tVar2.f3472e) {
                return tVar2;
            }
            t b3 = u.b();
            tVar2.b(b3);
            return b3;
        }
        throw new IllegalArgumentException("unexpected capacity".toString());
    }

    public e J(h hVar) {
        d.d(hVar, "byteString");
        hVar.k(this, 0, hVar.c());
        return this;
    }

    public e K(byte[] bArr) {
        d.d(bArr, "source");
        L(bArr, 0, bArr.length);
        return this;
    }

    public e L(byte[] bArr, int i, int i2) {
        d.d(bArr, "source");
        long j = i2;
        b.b.a.a.a.i(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            t I = I(1);
            int min = Math.min(i3 - i, 8192 - I.f3470c);
            int i4 = i + min;
            d.g.e.b(bArr, I.f3468a, I.f3470c, i, i4);
            I.f3470c += min;
            i = i4;
        }
        this.f3436c += j;
        return this;
    }

    public long M(y yVar) {
        d.d(yVar, "source");
        long j = 0;
        while (true) {
            long g2 = yVar.g(this, 8192);
            if (g2 == -1) {
                return j;
            }
            j += g2;
        }
    }

    public e N(int i) {
        t I = I(1);
        byte[] bArr = I.f3468a;
        int i2 = I.f3470c;
        I.f3470c = i2 + 1;
        bArr[i2] = (byte) i;
        this.f3436c++;
        return this;
    }

    /* renamed from: O */
    public e f(long j) {
        if (j == 0) {
            N(48);
        } else {
            long j2 = (j >>> 1) | j;
            long j3 = j2 | (j2 >>> 2);
            long j4 = j3 | (j3 >>> 4);
            long j5 = j4 | (j4 >>> 8);
            long j6 = j5 | (j5 >>> 16);
            long j7 = j6 | (j6 >>> 32);
            long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
            long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
            long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
            long j11 = j10 + (j10 >>> 8);
            long j12 = j11 + (j11 >>> 16);
            int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + 3) / 4);
            t I = I(i);
            byte[] bArr = I.f3468a;
            int i2 = I.f3470c;
            for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
                bArr[i3] = f.a0.a.f3426a[(int) (15 & j)];
                j >>>= 4;
            }
            I.f3470c += i;
            this.f3436c += i;
        }
        return this;
    }

    public e P(int i) {
        t I = I(4);
        byte[] bArr = I.f3468a;
        int i2 = I.f3470c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i >>> 16) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i >>> 8) & 255);
        bArr[i5] = (byte) (i & 255);
        I.f3470c = i5 + 1;
        this.f3436c += 4;
        return this;
    }

    public e Q(int i) {
        t I = I(2);
        byte[] bArr = I.f3468a;
        int i2 = I.f3470c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i3] = (byte) (i & 255);
        I.f3470c = i3 + 1;
        this.f3436c += 2;
        return this;
    }

    public e R(String str) {
        d.d(str, "string");
        S(str, 0, str.length());
        return this;
    }

    public e S(String str, int i, int i2) {
        char charAt;
        long j;
        long j2;
        d.d(str, "string");
        if (i >= 0) {
            if (i2 >= i) {
                if (i2 <= str.length()) {
                    while (i < i2) {
                        char charAt2 = str.charAt(i);
                        if (charAt2 < 128) {
                            t I = I(1);
                            byte[] bArr = I.f3468a;
                            int i3 = I.f3470c - i;
                            int min = Math.min(i2, 8192 - i3);
                            i++;
                            bArr[i + i3] = (byte) charAt2;
                            while (i < min && (charAt = str.charAt(i)) < 128) {
                                i++;
                                bArr[i + i3] = (byte) charAt;
                            }
                            int i4 = I.f3470c;
                            int i5 = (i3 + i) - i4;
                            I.f3470c = i4 + i5;
                            this.f3436c += i5;
                        } else {
                            if (charAt2 < 2048) {
                                t I2 = I(2);
                                byte[] bArr2 = I2.f3468a;
                                int i6 = I2.f3470c;
                                bArr2[i6] = (byte) ((charAt2 >> 6) | 192);
                                bArr2[i6 + 1] = (byte) ((charAt2 & '?') | 128);
                                I2.f3470c = i6 + 2;
                                j = this.f3436c;
                                j2 = 2;
                            } else if (charAt2 < 55296 || charAt2 > 57343) {
                                t I3 = I(3);
                                byte[] bArr3 = I3.f3468a;
                                int i7 = I3.f3470c;
                                bArr3[i7] = (byte) ((charAt2 >> '\f') | 224);
                                bArr3[i7 + 1] = (byte) ((63 & (charAt2 >> 6)) | 128);
                                bArr3[i7 + 2] = (byte) ((charAt2 & '?') | 128);
                                I3.f3470c = i7 + 3;
                                j = this.f3436c;
                                j2 = 3;
                            } else {
                                int i8 = i + 1;
                                char charAt3 = i8 < i2 ? str.charAt(i8) : (char) 0;
                                if (charAt2 > 56319 || 56320 > charAt3 || 57343 < charAt3) {
                                    N(63);
                                    i = i8;
                                } else {
                                    int i9 = (((charAt2 & 1023) << 10) | (charAt3 & 1023)) + 65536;
                                    t I4 = I(4);
                                    byte[] bArr4 = I4.f3468a;
                                    int i10 = I4.f3470c;
                                    bArr4[i10] = (byte) ((i9 >> 18) | 240);
                                    bArr4[i10 + 1] = (byte) (((i9 >> 12) & 63) | 128);
                                    bArr4[i10 + 2] = (byte) (((i9 >> 6) & 63) | 128);
                                    bArr4[i10 + 3] = (byte) ((i9 & 63) | 128);
                                    I4.f3470c = i10 + 4;
                                    this.f3436c += 4;
                                    i += 2;
                                }
                            }
                            this.f3436c = j + j2;
                            i++;
                        }
                    }
                    return this;
                }
                throw new IllegalArgumentException(("endIndex > string.length: " + i2 + " > " + str.length()).toString());
            }
            throw new IllegalArgumentException(a.c("endIndex < beginIndex: ", i2, " < ", i).toString());
        }
        throw new IllegalArgumentException(a.b("beginIndex < 0: ", i).toString());
    }

    public e T(int i) {
        long j;
        long j2;
        String str;
        if (i < 128) {
            N(i);
        } else {
            if (i < 2048) {
                t I = I(2);
                byte[] bArr = I.f3468a;
                int i2 = I.f3470c;
                bArr[i2] = (byte) ((i >> 6) | 192);
                bArr[i2 + 1] = (byte) ((i & 63) | 128);
                I.f3470c = i2 + 2;
                j2 = this.f3436c;
                j = 2;
            } else if (55296 <= i && 57343 >= i) {
                N(63);
            } else if (i < 65536) {
                t I2 = I(3);
                byte[] bArr2 = I2.f3468a;
                int i3 = I2.f3470c;
                bArr2[i3] = (byte) ((i >> 12) | 224);
                bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
                bArr2[i3 + 2] = (byte) ((i & 63) | 128);
                I2.f3470c = i3 + 3;
                j2 = this.f3436c;
                j = 3;
            } else if (i <= 1114111) {
                t I3 = I(4);
                byte[] bArr3 = I3.f3468a;
                int i4 = I3.f3470c;
                bArr3[i4] = (byte) ((i >> 18) | 240);
                bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
                bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
                bArr3[i4 + 3] = (byte) ((i & 63) | 128);
                I3.f3470c = i4 + 4;
                j2 = this.f3436c;
                j = 4;
            } else {
                StringBuilder i5 = a.i("Unexpected code point: 0x");
                if (i != 0) {
                    char[] cArr = b.f3427a;
                    int i6 = 0;
                    char[] cArr2 = {cArr[(i >> 28) & 15], cArr[(i >> 24) & 15], cArr[(i >> 20) & 15], cArr[(i >> 16) & 15], cArr[(i >> 12) & 15], cArr[(i >> 8) & 15], cArr[(i >> 4) & 15], cArr[i & 15]};
                    while (i6 < 8 && cArr2[i6] == '0') {
                        i6++;
                    }
                    str = new String(cArr2, i6, 8 - i6);
                } else {
                    str = "0";
                }
                i5.append(str);
                throw new IllegalArgumentException(i5.toString());
            }
            this.f3436c = j2 + j;
        }
        return this;
    }

    @Override // f.g, f.f
    public e a() {
        return this;
    }

    @Override // f.y
    public z b() {
        return z.f3480d;
    }

    @Override // f.f
    public /* bridge */ /* synthetic */ f c(byte[] bArr) {
        K(bArr);
        return this;
    }

    public Object clone() {
        e eVar = new e();
        if (this.f3436c != 0) {
            t tVar = this.f3435b;
            d.b(tVar);
            t c2 = tVar.c();
            eVar.f3435b = c2;
            c2.f3474g = c2;
            c2.f3473f = c2;
            for (t tVar2 = tVar.f3473f; tVar2 != tVar; tVar2 = tVar2.f3473f) {
                t tVar3 = c2.f3474g;
                d.b(tVar3);
                d.b(tVar2);
                tVar3.b(tVar2.c());
            }
            eVar.f3436c = this.f3436c;
        }
        return eVar;
    }

    @Override // f.y, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // f.w
    public void d(e eVar, long j) {
        t tVar;
        int i;
        t tVar2;
        t tVar3;
        d.d(eVar, "source");
        if (eVar != this) {
            b.b.a.a.a.i(eVar.f3436c, 0L, j);
            while (j > 0) {
                t tVar4 = eVar.f3435b;
                d.b(tVar4);
                int i2 = tVar4.f3470c;
                d.b(eVar.f3435b);
                if (j < i2 - tVar.f3469b) {
                    t tVar5 = this.f3435b;
                    if (tVar5 != null) {
                        d.b(tVar5);
                        tVar2 = tVar5.f3474g;
                    } else {
                        tVar2 = null;
                    }
                    if (tVar2 != null && tVar2.f3472e) {
                        if ((tVar2.f3470c + j) - (tVar2.f3471d ? 0 : tVar2.f3469b) <= 8192) {
                            t tVar6 = eVar.f3435b;
                            d.b(tVar6);
                            tVar6.d(tVar2, (int) j);
                            eVar.f3436c -= j;
                            this.f3436c += j;
                            return;
                        }
                    }
                    t tVar7 = eVar.f3435b;
                    d.b(tVar7);
                    int i3 = (int) j;
                    if (i3 > 0 && i3 <= tVar7.f3470c - tVar7.f3469b) {
                        if (i3 >= 1024) {
                            tVar3 = tVar7.c();
                        } else {
                            tVar3 = u.b();
                            byte[] bArr = tVar7.f3468a;
                            byte[] bArr2 = tVar3.f3468a;
                            int i4 = tVar7.f3469b;
                            d.g.e.c(bArr, bArr2, 0, i4, i4 + i3, 2);
                        }
                        tVar3.f3470c = tVar3.f3469b + i3;
                        tVar7.f3469b += i3;
                        t tVar8 = tVar7.f3474g;
                        d.b(tVar8);
                        tVar8.b(tVar3);
                        eVar.f3435b = tVar3;
                    } else {
                        throw new IllegalArgumentException("byteCount out of range".toString());
                    }
                }
                t tVar9 = eVar.f3435b;
                d.b(tVar9);
                long j2 = tVar9.f3470c - tVar9.f3469b;
                eVar.f3435b = tVar9.a();
                t tVar10 = this.f3435b;
                if (tVar10 == null) {
                    this.f3435b = tVar9;
                    tVar9.f3474g = tVar9;
                    tVar9.f3473f = tVar9;
                } else {
                    d.b(tVar10);
                    t tVar11 = tVar10.f3474g;
                    d.b(tVar11);
                    tVar11.b(tVar9);
                    t tVar12 = tVar9.f3474g;
                    if (tVar12 != tVar9) {
                        d.b(tVar12);
                        if (tVar12.f3472e) {
                            int i5 = tVar9.f3470c - tVar9.f3469b;
                            t tVar13 = tVar9.f3474g;
                            d.b(tVar13);
                            int i6 = 8192 - tVar13.f3470c;
                            t tVar14 = tVar9.f3474g;
                            d.b(tVar14);
                            if (tVar14.f3471d) {
                                i = 0;
                            } else {
                                t tVar15 = tVar9.f3474g;
                                d.b(tVar15);
                                i = tVar15.f3469b;
                            }
                            if (i5 <= i6 + i) {
                                t tVar16 = tVar9.f3474g;
                                d.b(tVar16);
                                tVar9.d(tVar16, i5);
                                tVar9.a();
                                u.a(tVar9);
                            }
                        }
                    } else {
                        throw new IllegalStateException("cannot compact".toString());
                    }
                }
                eVar.f3436c -= j2;
                this.f3436c += j2;
                j -= j2;
            }
            return;
        }
        throw new IllegalArgumentException("source == this".toString());
    }

    @Override // f.f
    public /* bridge */ /* synthetic */ f e(h hVar) {
        J(hVar);
        return this;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof e)) {
                return false;
            }
            long j = this.f3436c;
            e eVar = (e) obj;
            if (j != eVar.f3436c) {
                return false;
            }
            if (j != 0) {
                t tVar = this.f3435b;
                d.b(tVar);
                t tVar2 = eVar.f3435b;
                d.b(tVar2);
                int i = tVar.f3469b;
                int i2 = tVar2.f3469b;
                long j2 = 0;
                while (j2 < this.f3436c) {
                    long min = Math.min(tVar.f3470c - i, tVar2.f3470c - i2);
                    for (long j3 = 0; j3 < min; j3++) {
                        i++;
                        i2++;
                        if (tVar.f3468a[i] != tVar2.f3468a[i2]) {
                            return false;
                        }
                    }
                    if (i == tVar.f3470c) {
                        tVar = tVar.f3473f;
                        d.b(tVar);
                        i = tVar.f3469b;
                    }
                    if (i2 == tVar2.f3470c) {
                        tVar2 = tVar2.f3473f;
                        d.b(tVar2);
                        i2 = tVar2.f3469b;
                    }
                    j2 += min;
                }
            }
        }
        return true;
    }

    @Override // f.f, f.w, java.io.Flushable
    public void flush() {
    }

    @Override // f.y
    public long g(e eVar, long j) {
        d.d(eVar, "sink");
        if (j >= 0) {
            long j2 = this.f3436c;
            if (j2 == 0) {
                return -1L;
            }
            if (j > j2) {
                j = j2;
            }
            eVar.d(this, j);
            return j;
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
    }

    @Override // f.g
    public h h(long j) {
        if (!(j >= 0 && j <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        } else if (this.f3436c < j) {
            throw new EOFException();
        } else if (j < 4096) {
            return new h(t(j));
        } else {
            h H = H((int) j);
            j(j);
            return H;
        }
    }

    public int hashCode() {
        t tVar = this.f3435b;
        if (tVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = tVar.f3470c;
            for (int i3 = tVar.f3469b; i3 < i2; i3++) {
                i = (i * 31) + tVar.f3468a[i3];
            }
            tVar = tVar.f3473f;
            d.b(tVar);
        } while (tVar != this.f3435b);
        return i;
    }

    @Override // f.g
    public String i(long j) {
        if (j >= 0) {
            long j2 = Long.MAX_VALUE;
            if (j != Long.MAX_VALUE) {
                j2 = j + 1;
            }
            byte b2 = (byte) 10;
            long A = A(b2, 0L, j2);
            if (A != -1) {
                return f.a0.a.a(this, A);
            }
            if (j2 < this.f3436c && z(j2 - 1) == ((byte) 13) && z(j2) == b2) {
                return f.a0.a.a(this, j2);
            }
            e eVar = new e();
            y(eVar, 0L, Math.min(32, this.f3436c));
            StringBuilder i = a.i("\\n not found: limit=");
            i.append(Math.min(this.f3436c, j));
            i.append(" content=");
            i.append(eVar.C().d());
            i.append((char) 8230);
            throw new EOFException(i.toString());
        }
        throw new IllegalArgumentException(("limit < 0: " + j).toString());
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // f.g
    public void j(long j) {
        while (j > 0) {
            t tVar = this.f3435b;
            if (tVar != null) {
                int min = (int) Math.min(j, tVar.f3470c - tVar.f3469b);
                long j2 = min;
                this.f3436c -= j2;
                j -= j2;
                int i = tVar.f3469b + min;
                tVar.f3469b = i;
                if (i == tVar.f3470c) {
                    this.f3435b = tVar.a();
                    u.a(tVar);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    @Override // f.g
    public short k() {
        if (this.f3436c >= 2) {
            t tVar = this.f3435b;
            d.b(tVar);
            int i = tVar.f3469b;
            int i2 = tVar.f3470c;
            if (i2 - i < 2) {
                return (short) (((w() & 255) << 8) | (w() & 255));
            }
            byte[] bArr = tVar.f3468a;
            int i3 = i + 1;
            int i4 = i3 + 1;
            int i5 = ((bArr[i] & 255) << 8) | (bArr[i3] & 255);
            this.f3436c -= 2;
            if (i4 == i2) {
                this.f3435b = tVar.a();
                u.a(tVar);
            } else {
                tVar.f3469b = i4;
            }
            return (short) i5;
        }
        throw new EOFException();
    }

    @Override // f.f
    public /* bridge */ /* synthetic */ f l(int i) {
        Q(i);
        return this;
    }

    @Override // f.g
    public int m() {
        if (this.f3436c >= 4) {
            t tVar = this.f3435b;
            d.b(tVar);
            int i = tVar.f3469b;
            int i2 = tVar.f3470c;
            if (i2 - i < 4) {
                return ((w() & 255) << 24) | ((w() & 255) << 16) | ((w() & 255) << 8) | (w() & 255);
            }
            byte[] bArr = tVar.f3468a;
            int i3 = i + 1;
            int i4 = i3 + 1;
            int i5 = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
            int i6 = i4 + 1;
            int i7 = i5 | ((bArr[i4] & 255) << 8);
            int i8 = i6 + 1;
            int i9 = i7 | (bArr[i6] & 255);
            this.f3436c -= 4;
            if (i8 == i2) {
                this.f3435b = tVar.a();
                u.a(tVar);
            } else {
                tVar.f3469b = i8;
            }
            return i9;
        }
        throw new EOFException();
    }

    @Override // f.f
    public /* bridge */ /* synthetic */ f n(int i) {
        P(i);
        return this;
    }

    @Override // f.g
    public String o() {
        return i(Long.MAX_VALUE);
    }

    @Override // f.g
    public void p(long j) {
        if (this.f3436c < j) {
            throw new EOFException();
        }
    }

    @Override // f.f
    public /* bridge */ /* synthetic */ f q(String str) {
        R(str);
        return this;
    }

    @Override // f.g
    public boolean r() {
        return this.f3436c == 0;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        d.d(byteBuffer, "sink");
        t tVar = this.f3435b;
        if (tVar == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), tVar.f3470c - tVar.f3469b);
        byteBuffer.put(tVar.f3468a, tVar.f3469b, min);
        int i = tVar.f3469b + min;
        tVar.f3469b = i;
        this.f3436c -= min;
        if (i == tVar.f3470c) {
            this.f3435b = tVar.a();
            u.a(tVar);
        }
        return min;
    }

    @Override // f.f
    public /* bridge */ /* synthetic */ f s(int i) {
        N(i);
        return this;
    }

    @Override // f.g
    public byte[] t(long j) {
        int i;
        int i2 = 0;
        if (!(j >= 0 && j <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        } else if (this.f3436c >= j) {
            int i3 = (int) j;
            byte[] bArr = new byte[i3];
            d.d(bArr, "sink");
            while (i2 < i3) {
                int i4 = i3 - i2;
                d.d(bArr, "sink");
                b.b.a.a.a.i(i3, i2, i4);
                t tVar = this.f3435b;
                if (tVar != null) {
                    i = Math.min(i4, tVar.f3470c - tVar.f3469b);
                    byte[] bArr2 = tVar.f3468a;
                    int i5 = tVar.f3469b;
                    d.g.e.b(bArr2, bArr, i2, i5, i5 + i);
                    int i6 = tVar.f3469b + i;
                    tVar.f3469b = i6;
                    this.f3436c -= i;
                    if (i6 == tVar.f3470c) {
                        this.f3435b = tVar.a();
                        u.a(tVar);
                    }
                } else {
                    i = -1;
                }
                if (i != -1) {
                    i2 += i;
                } else {
                    throw new EOFException();
                }
            }
            return bArr;
        } else {
            throw new EOFException();
        }
    }

    public String toString() {
        long j = this.f3436c;
        if (j <= ((long) Integer.MAX_VALUE)) {
            return H((int) j).toString();
        }
        StringBuilder i = a.i("size > Int.MAX_VALUE: ");
        i.append(this.f3436c);
        throw new IllegalStateException(i.toString().toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ba A[EDGE_INSN: B:42:0x00ba->B:37:0x00ba ?: BREAK  , SYNTHETIC] */
    @Override // f.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long u() {
        /*
            Method dump skipped, instructions count: 201
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f.e.u():long");
    }

    @Override // f.g
    public String v(Charset charset) {
        d.d(charset, "charset");
        return E(this.f3436c, charset);
    }

    @Override // f.g
    public byte w() {
        if (this.f3436c != 0) {
            t tVar = this.f3435b;
            d.b(tVar);
            int i = tVar.f3469b;
            int i2 = tVar.f3470c;
            int i3 = i + 1;
            byte b2 = tVar.f3468a[i];
            this.f3436c--;
            if (i3 == i2) {
                this.f3435b = tVar.a();
                u.a(tVar);
            } else {
                tVar.f3469b = i3;
            }
            return b2;
        }
        throw new EOFException();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        d.d(byteBuffer, "source");
        int remaining = byteBuffer.remaining();
        int i = remaining;
        while (i > 0) {
            t I = I(1);
            int min = Math.min(i, 8192 - I.f3470c);
            byteBuffer.get(I.f3468a, I.f3470c, min);
            i -= min;
            I.f3470c += min;
        }
        this.f3436c += remaining;
        return remaining;
    }

    @Override // f.g
    public int x(p pVar) {
        d.d(pVar, "options");
        int b2 = f.a0.a.b(this, pVar, false);
        if (b2 == -1) {
            return -1;
        }
        j(pVar.f3458b[b2].c());
        return b2;
    }

    public final e y(e eVar, long j, long j2) {
        d.d(eVar, "out");
        b.b.a.a.a.i(this.f3436c, j, j2);
        if (j2 != 0) {
            eVar.f3436c += j2;
            t tVar = this.f3435b;
            while (true) {
                d.b(tVar);
                int i = tVar.f3470c;
                int i2 = tVar.f3469b;
                if (j >= i - i2) {
                    j -= i - i2;
                    tVar = tVar.f3473f;
                }
            }
            while (j2 > 0) {
                d.b(tVar);
                t c2 = tVar.c();
                int i3 = c2.f3469b + ((int) j);
                c2.f3469b = i3;
                c2.f3470c = Math.min(i3 + ((int) j2), c2.f3470c);
                t tVar2 = eVar.f3435b;
                if (tVar2 == null) {
                    c2.f3474g = c2;
                    c2.f3473f = c2;
                    eVar.f3435b = c2;
                } else {
                    d.b(tVar2);
                    t tVar3 = tVar2.f3474g;
                    d.b(tVar3);
                    tVar3.b(c2);
                }
                j2 -= c2.f3470c - c2.f3469b;
                tVar = tVar.f3473f;
                j = 0;
            }
        }
        return this;
    }

    public final byte z(long j) {
        b.b.a.a.a.i(this.f3436c, j, 1L);
        t tVar = this.f3435b;
        if (tVar != null) {
            long j2 = this.f3436c;
            if (j2 - j < j) {
                while (j2 > j) {
                    tVar = tVar.f3474g;
                    d.b(tVar);
                    j2 -= tVar.f3470c - tVar.f3469b;
                }
                d.b(tVar);
                return tVar.f3468a[(int) ((tVar.f3469b + j) - j2)];
            }
            long j3 = 0;
            while (true) {
                long j4 = (tVar.f3470c - tVar.f3469b) + j3;
                if (j4 > j) {
                    d.b(tVar);
                    return tVar.f3468a[(int) ((tVar.f3469b + j) - j3)];
                }
                tVar = tVar.f3473f;
                d.b(tVar);
                j3 = j4;
            }
        } else {
            t tVar2 = null;
            d.b(null);
            return tVar2.f3468a[(int) ((tVar2.f3469b + j) - (-1))];
        }
    }
}
