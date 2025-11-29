package com.google.zxing.common;

import java.util.Arrays;

/* compiled from: BitMatrix.java */
/* loaded from: classes.dex */
public final class b implements Cloneable {
    private final int o0;
    private final int p0;
    private final int q0;
    private final int[] r0;

    public b(int i) {
        this(i, i);
    }

    public static b a(boolean[][] zArr) {
        int length = zArr.length;
        int length2 = zArr[0].length;
        b bVar = new b(length2, length);
        for (int i = 0; i < length; i++) {
            boolean[] zArr2 = zArr[i];
            for (int i2 = 0; i2 < length2; i2++) {
                if (zArr2[i2]) {
                    bVar.c(i2, i);
                }
            }
        }
        return bVar;
    }

    public static b c(String str, String str2, String str3) {
        if (str != null) {
            boolean[] zArr = new boolean[str.length()];
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = -1;
            int i5 = 0;
            while (i < str.length()) {
                if (str.charAt(i) == '\n' || str.charAt(i) == '\r') {
                    if (i2 > i3) {
                        if (i4 == -1) {
                            i4 = i2 - i3;
                        } else if (i2 - i3 != i4) {
                            throw new IllegalArgumentException("row lengths do not match");
                        }
                        i5++;
                        i3 = i2;
                    }
                    i++;
                } else {
                    if (str.substring(i, str2.length() + i).equals(str2)) {
                        i += str2.length();
                        zArr[i2] = true;
                    } else if (str.substring(i, str3.length() + i).equals(str3)) {
                        i += str3.length();
                        zArr[i2] = false;
                    } else {
                        throw new IllegalArgumentException("illegal character encountered: " + str.substring(i));
                    }
                    i2++;
                }
            }
            if (i2 > i3) {
                if (i4 == -1) {
                    i4 = i2 - i3;
                } else if (i2 - i3 != i4) {
                    throw new IllegalArgumentException("row lengths do not match");
                }
                i5++;
            }
            b bVar = new b(i4, i5);
            for (int i6 = 0; i6 < i2; i6++) {
                if (zArr[i6]) {
                    bVar.c(i6 % i4, i6 / i4);
                }
            }
            return bVar;
        }
        throw new IllegalArgumentException();
    }

    public boolean b(int i, int i2) {
        return ((this.r0[(i2 * this.q0) + (i / 32)] >>> (i & 31)) & 1) != 0;
    }

    public void d(int i, int i2) {
        int i3 = (i2 * this.q0) + (i / 32);
        int[] iArr = this.r0;
        iArr[i3] = (~(1 << (i & 31))) & iArr[i3];
    }

    public int[] e() {
        int i = this.o0;
        int i2 = -1;
        int i3 = this.p0;
        int i4 = -1;
        int i5 = i;
        int i6 = 0;
        while (i6 < this.p0) {
            int i7 = i4;
            int i8 = i2;
            int i9 = i5;
            int i10 = 0;
            while (true) {
                int i11 = this.q0;
                if (i10 < i11) {
                    int i12 = this.r0[(i11 * i6) + i10];
                    if (i12 != 0) {
                        if (i6 < i3) {
                            i3 = i6;
                        }
                        if (i6 > i7) {
                            i7 = i6;
                        }
                        int i13 = i10 << 5;
                        int i14 = 31;
                        if (i13 < i9) {
                            int i15 = 0;
                            while ((i12 << (31 - i15)) == 0) {
                                i15++;
                            }
                            int i16 = i15 + i13;
                            if (i16 < i9) {
                                i9 = i16;
                            }
                        }
                        if (i13 + 31 > i8) {
                            while ((i12 >>> i14) == 0) {
                                i14--;
                            }
                            int i17 = i13 + i14;
                            if (i17 > i8) {
                                i8 = i17;
                            }
                        }
                    }
                    i10++;
                }
            }
            i6++;
            i5 = i9;
            i2 = i8;
            i4 = i7;
        }
        if (i2 < i5 || i4 < i3) {
            return null;
        }
        return new int[]{i5, i3, (i2 - i5) + 1, (i4 - i3) + 1};
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.o0 == bVar.o0 && this.p0 == bVar.p0 && this.q0 == bVar.q0 && Arrays.equals(this.r0, bVar.r0);
    }

    public int f() {
        return this.p0;
    }

    public int g() {
        return this.q0;
    }

    public int[] h() {
        int i = 0;
        while (true) {
            int[] iArr = this.r0;
            if (i >= iArr.length || iArr[i] != 0) {
                break;
            }
            i++;
        }
        int[] iArr2 = this.r0;
        if (i == iArr2.length) {
            return null;
        }
        int i2 = this.q0;
        int i3 = i / i2;
        int i4 = (i % i2) << 5;
        int i5 = iArr2[i];
        int i6 = 0;
        while ((i5 << (31 - i6)) == 0) {
            i6++;
        }
        return new int[]{i4 + i6, i3};
    }

    public int hashCode() {
        int i = this.o0;
        return (((((((i * 31) + i) * 31) + this.p0) * 31) + this.q0) * 31) + Arrays.hashCode(this.r0);
    }

    public int i() {
        return this.o0;
    }

    public void j() {
        int i = i();
        int f = f();
        a aVar = new a(i);
        a aVar2 = new a(i);
        for (int i2 = 0; i2 < (f + 1) / 2; i2++) {
            aVar = a(i2, aVar);
            int i3 = (f - 1) - i2;
            aVar2 = a(i3, aVar2);
            aVar.g();
            aVar2.g();
            b(i2, aVar2);
            b(i3, aVar);
        }
    }

    public String toString() {
        return a("X ", "  ");
    }

    public b(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.o0 = i;
        this.p0 = i2;
        this.q0 = (i + 31) / 32;
        this.r0 = new int[this.q0 * i2];
    }

    public b clone() {
        return new b(this.o0, this.p0, this.q0, (int[]) this.r0.clone());
    }

    public void b(int i, a aVar) {
        int[] d2 = aVar.d();
        int[] iArr = this.r0;
        int i2 = this.q0;
        System.arraycopy(d2, 0, iArr, i * i2, i2);
    }

    public int[] d() {
        int length = this.r0.length - 1;
        while (length >= 0 && this.r0[length] == 0) {
            length--;
        }
        if (length < 0) {
            return null;
        }
        int i = this.q0;
        int i2 = length / i;
        int i3 = (length % i) << 5;
        int i4 = 31;
        while ((this.r0[length] >>> i4) == 0) {
            i4--;
        }
        return new int[]{i3 + i4, i2};
    }

    private String b(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(this.p0 * (this.o0 + 1));
        for (int i = 0; i < this.p0; i++) {
            for (int i2 = 0; i2 < this.o0; i2++) {
                sb.append(b(i2, i) ? str : str2);
            }
            sb.append(str3);
        }
        return sb.toString();
    }

    public void a(int i, int i2) {
        int i3 = (i2 * this.q0) + (i / 32);
        int[] iArr = this.r0;
        iArr[i3] = (1 << (i & 31)) ^ iArr[i3];
    }

    private b(int i, int i2, int i3, int[] iArr) {
        this.o0 = i;
        this.p0 = i2;
        this.q0 = i3;
        this.r0 = iArr;
    }

    public void a(b bVar) {
        if (this.o0 == bVar.i() && this.p0 == bVar.f() && this.q0 == bVar.g()) {
            a aVar = new a(this.o0);
            for (int i = 0; i < this.p0; i++) {
                int i2 = this.q0 * i;
                int[] d2 = bVar.a(i, aVar).d();
                for (int i3 = 0; i3 < this.q0; i3++) {
                    int[] iArr = this.r0;
                    int i4 = i2 + i3;
                    iArr[i4] = iArr[i4] ^ d2[i3];
                }
            }
            return;
        }
        throw new IllegalArgumentException("input matrix dimensions do not match");
    }

    public void a(int i, int i2, int i3, int i4) {
        if (i2 < 0 || i < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        } else if (i4 <= 0 || i3 <= 0) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        } else {
            int i5 = i3 + i;
            int i6 = i4 + i2;
            if (i6 > this.p0 || i5 > this.o0) {
                throw new IllegalArgumentException("The region must fit inside the matrix");
            }
            while (i2 < i6) {
                int i7 = this.q0 * i2;
                for (int i8 = i; i8 < i5; i8++) {
                    int[] iArr = this.r0;
                    int i9 = (i8 / 32) + i7;
                    iArr[i9] = iArr[i9] | (1 << (i8 & 31));
                }
                i2++;
            }
        }
    }

    public void c(int i, int i2) {
        int i3 = (i2 * this.q0) + (i / 32);
        int[] iArr = this.r0;
        iArr[i3] = (1 << (i & 31)) | iArr[i3];
    }

    public void c() {
        int length = this.r0.length;
        for (int i = 0; i < length; i++) {
            this.r0[i] = 0;
        }
    }

    public a a(int i, a aVar) {
        if (aVar == null || aVar.e() < this.o0) {
            aVar = new a(this.o0);
        } else {
            aVar.c();
        }
        int i2 = i * this.q0;
        for (int i3 = 0; i3 < this.q0; i3++) {
            aVar.b(i3 << 5, this.r0[i2 + i3]);
        }
        return aVar;
    }

    public String a(String str, String str2) {
        return b(str, str2, "\n");
    }

    @Deprecated
    public String a(String str, String str2, String str3) {
        return b(str, str2, str3);
    }
}
