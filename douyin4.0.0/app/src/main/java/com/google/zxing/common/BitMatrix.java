package com.google.zxing.common;

import java.util.Arrays;

/* renamed from: com.google.zxing.common.b */
/* loaded from: classes2.dex */
public final class BitMatrix implements Cloneable {

    /* renamed from: a */
    private final int f25893a;

    /* renamed from: b */
    private final int f25894b;

    /* renamed from: c */
    private final int f25895c;

    /* renamed from: d */
    private final int[] f25896d;

    public BitMatrix(int i) {
        this(i, i);
    }

    public BitMatrix(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f25893a = i;
        this.f25894b = i2;
        this.f25895c = (i + 31) / 32;
        this.f25896d = new int[this.f25895c * i2];
    }

    private BitMatrix(int i, int i2, int i3, int[] iArr) {
        this.f25893a = i;
        this.f25894b = i2;
        this.f25895c = i3;
        this.f25896d = iArr;
    }

    /* renamed from: a */
    public static BitMatrix m15683a(boolean[][] zArr) {
        int length = zArr.length;
        int length2 = zArr[0].length;
        BitMatrix bVar = new BitMatrix(length2, length);
        for (int i = 0; i < length; i++) {
            boolean[] zArr2 = zArr[i];
            for (int i2 = 0; i2 < length2; i2++) {
                if (zArr2[i2]) {
                    bVar.m15681b(i2, i);
                }
            }
        }
        return bVar;
    }

    /* renamed from: a */
    public static BitMatrix m15684a(String str, String str2, String str3) {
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
                } else if (str.substring(i, str2.length() + i).equals(str2)) {
                    i += str2.length();
                    zArr[i2] = true;
                    i2++;
                } else if (str.substring(i, str3.length() + i).equals(str3)) {
                    i += str3.length();
                    zArr[i2] = false;
                    i2++;
                } else {
                    throw new IllegalArgumentException("illegal character encountered: " + str.substring(i));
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
            BitMatrix bVar = new BitMatrix(i4, i5);
            for (int i6 = 0; i6 < i2; i6++) {
                if (zArr[i6]) {
                    bVar.m15681b(i6 % i4, i6 / i4);
                }
            }
            return bVar;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public boolean m15689a(int i, int i2) {
        return ((this.f25896d[(i2 * this.f25895c) + (i / 32)] >>> (i & 31)) & 1) != 0;
    }

    /* renamed from: b */
    public void m15681b(int i, int i2) {
        int i3 = (i2 * this.f25895c) + (i / 32);
        int[] iArr = this.f25896d;
        iArr[i3] = (1 << (i & 31)) | iArr[i3];
    }

    /* renamed from: c */
    public void m15677c(int i, int i2) {
        int i3 = (i2 * this.f25895c) + (i / 32);
        int[] iArr = this.f25896d;
        iArr[i3] = (~(1 << (i & 31))) & iArr[i3];
    }

    /* renamed from: d */
    public void m15674d(int i, int i2) {
        int i3 = (i2 * this.f25895c) + (i / 32);
        int[] iArr = this.f25896d;
        iArr[i3] = (1 << (i & 31)) ^ iArr[i3];
    }

    /* renamed from: a */
    public void m15686a(BitMatrix bVar) {
        if (this.f25893a == bVar.m15672f() && this.f25894b == bVar.m15671g() && this.f25895c == bVar.m15670h()) {
            BitArray aVar = new BitArray(this.f25893a);
            for (int i = 0; i < this.f25894b; i++) {
                int i2 = this.f25895c * i;
                int[] d = bVar.m15687a(i, aVar).m15708d();
                for (int i3 = 0; i3 < this.f25895c; i3++) {
                    int[] iArr = this.f25896d;
                    int i4 = i2 + i3;
                    iArr[i4] = iArr[i4] ^ d[i3];
                }
            }
            return;
        }
        throw new IllegalArgumentException("input matrix dimensions do not match");
    }

    /* renamed from: a */
    public void m15690a() {
        int length = this.f25896d.length;
        for (int i = 0; i < length; i++) {
            this.f25896d[i] = 0;
        }
    }

    /* renamed from: a */
    public void m15688a(int i, int i2, int i3, int i4) {
        if (i2 < 0 || i < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        } else if (i4 <= 0 || i3 <= 0) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        } else {
            int i5 = i3 + i;
            int i6 = i4 + i2;
            if (i6 > this.f25894b || i5 > this.f25893a) {
                throw new IllegalArgumentException("The region must fit inside the matrix");
            }
            while (i2 < i6) {
                int i7 = this.f25895c * i2;
                for (int i8 = i; i8 < i5; i8++) {
                    int[] iArr = this.f25896d;
                    int i9 = (i8 / 32) + i7;
                    iArr[i9] = iArr[i9] | (1 << (i8 & 31));
                }
                i2++;
            }
        }
    }

    /* renamed from: a */
    public BitArray m15687a(int i, BitArray aVar) {
        if (aVar == null || aVar.m15722a() < this.f25893a) {
            aVar = new BitArray(this.f25893a);
        } else {
            aVar.m15711c();
        }
        int i2 = i * this.f25895c;
        for (int i3 = 0; i3 < this.f25895c; i3++) {
            aVar.m15720a(i3 << 5, this.f25896d[i2 + i3]);
        }
        return aVar;
    }

    /* renamed from: b */
    public void m15680b(int i, BitArray aVar) {
        int[] d = aVar.m15708d();
        int[] iArr = this.f25896d;
        int i2 = this.f25895c;
        System.arraycopy(d, 0, iArr, i * i2, i2);
    }

    /* renamed from: b */
    public void m15682b() {
        int f = m15672f();
        int g = m15671g();
        BitArray aVar = new BitArray(f);
        BitArray aVar2 = new BitArray(f);
        for (int i = 0; i < (g + 1) / 2; i++) {
            aVar = m15687a(i, aVar);
            int i2 = (g - 1) - i;
            aVar2 = m15687a(i2, aVar2);
            aVar.m15706e();
            aVar2.m15706e();
            m15680b(i, aVar2);
            m15680b(i2, aVar);
        }
    }

    /* renamed from: c */
    public int[] m15678c() {
        int i = this.f25893a;
        int i2 = -1;
        int i3 = this.f25894b;
        int i4 = -1;
        int i5 = i;
        int i6 = 0;
        while (i6 < this.f25894b) {
            int i7 = i4;
            int i8 = i2;
            int i9 = i5;
            int i10 = 0;
            while (true) {
                int i11 = this.f25895c;
                if (i10 < i11) {
                    int i12 = this.f25896d[(i11 * i6) + i10];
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

    /* renamed from: d */
    public int[] m15675d() {
        int i = 0;
        while (true) {
            int[] iArr = this.f25896d;
            if (i >= iArr.length || iArr[i] != 0) {
                break;
            }
            i++;
        }
        int[] iArr2 = this.f25896d;
        if (i == iArr2.length) {
            return null;
        }
        int i2 = this.f25895c;
        int i3 = i / i2;
        int i4 = (i % i2) << 5;
        int i5 = iArr2[i];
        int i6 = 0;
        while ((i5 << (31 - i6)) == 0) {
            i6++;
        }
        return new int[]{i4 + i6, i3};
    }

    /* renamed from: e */
    public int[] m15673e() {
        int length = this.f25896d.length - 1;
        while (length >= 0 && this.f25896d[length] == 0) {
            length--;
        }
        if (length < 0) {
            return null;
        }
        int i = this.f25895c;
        int i2 = length / i;
        int i3 = (length % i) << 5;
        int i4 = 31;
        while ((this.f25896d[length] >>> i4) == 0) {
            i4--;
        }
        return new int[]{i3 + i4, i2};
    }

    /* renamed from: f */
    public int m15672f() {
        return this.f25893a;
    }

    /* renamed from: g */
    public int m15671g() {
        return this.f25894b;
    }

    /* renamed from: h */
    public int m15670h() {
        return this.f25895c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BitMatrix)) {
            return false;
        }
        BitMatrix bVar = (BitMatrix) obj;
        return this.f25893a == bVar.f25893a && this.f25894b == bVar.f25894b && this.f25895c == bVar.f25895c && Arrays.equals(this.f25896d, bVar.f25896d);
    }

    public int hashCode() {
        int i = this.f25893a;
        return (((((((i * 31) + i) * 31) + this.f25894b) * 31) + this.f25895c) * 31) + Arrays.hashCode(this.f25896d);
    }

    public String toString() {
        return m15685a("X ", "  ");
    }

    /* renamed from: a */
    public String m15685a(String str, String str2) {
        return m15676c(str, str2, "\n");
    }

    @Deprecated
    /* renamed from: b */
    public String m15679b(String str, String str2, String str3) {
        return m15676c(str, str2, str3);
    }

    /* renamed from: c */
    private String m15676c(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(this.f25894b * (this.f25893a + 1));
        for (int i = 0; i < this.f25894b; i++) {
            for (int i2 = 0; i2 < this.f25893a; i2++) {
                sb.append(m15689a(i2, i) ? str : str2);
            }
            sb.append(str3);
        }
        return sb.toString();
    }

    /* renamed from: i */
    public BitMatrix clone() {
        return new BitMatrix(this.f25893a, this.f25894b, this.f25895c, (int[]) this.f25896d.clone());
    }
}
