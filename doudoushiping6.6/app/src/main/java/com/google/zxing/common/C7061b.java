package com.google.zxing.common;

import com.tomatolive.library.utils.ConstantUtils;
import java.util.Arrays;

/* renamed from: com.google.zxing.common.b */
/* loaded from: classes4.dex */
public final class C7061b implements Cloneable {

    /* renamed from: a */
    private final int f23221a;

    /* renamed from: b */
    private final int f23222b;

    /* renamed from: c */
    private final int f23223c;

    /* renamed from: d */
    private final int[] f23224d;

    public C7061b(int i) {
        this(i, i);
    }

    public C7061b(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f23221a = i;
        this.f23222b = i2;
        this.f23223c = (i + 31) / 32;
        this.f23224d = new int[this.f23223c * i2];
    }

    private C7061b(int i, int i2, int i3, int[] iArr) {
        this.f23221a = i;
        this.f23222b = i2;
        this.f23223c = i3;
        this.f23224d = iArr;
    }

    /* renamed from: a */
    public static C7061b m46787a(boolean[][] zArr) {
        int length = zArr.length;
        int length2 = zArr[0].length;
        C7061b bVar = new C7061b(length2, length);
        for (int i = 0; i < length; i++) {
            boolean[] zArr2 = zArr[i];
            for (int i2 = 0; i2 < length2; i2++) {
                if (zArr2[i2]) {
                    bVar.m46785b(i2, i);
                }
            }
        }
        return bVar;
    }

    /* renamed from: a */
    public static C7061b m46788a(String str, String str2, String str3) {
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
            C7061b bVar = new C7061b(i4, i5);
            for (int i6 = 0; i6 < i2; i6++) {
                if (zArr[i6]) {
                    bVar.m46785b(i6 % i4, i6 / i4);
                }
            }
            return bVar;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public boolean m46793a(int i, int i2) {
        return ((this.f23224d[(i2 * this.f23223c) + (i / 32)] >>> (i & 31)) & 1) != 0;
    }

    /* renamed from: b */
    public void m46785b(int i, int i2) {
        int i3 = (i2 * this.f23223c) + (i / 32);
        int[] iArr = this.f23224d;
        iArr[i3] = (1 << (i & 31)) | iArr[i3];
    }

    /* renamed from: c */
    public void m46781c(int i, int i2) {
        int i3 = (i2 * this.f23223c) + (i / 32);
        int[] iArr = this.f23224d;
        iArr[i3] = ((1 << (i & 31)) ^ (-1)) & iArr[i3];
    }

    /* renamed from: d */
    public void m46778d(int i, int i2) {
        int i3 = (i2 * this.f23223c) + (i / 32);
        int[] iArr = this.f23224d;
        iArr[i3] = (1 << (i & 31)) ^ iArr[i3];
    }

    /* renamed from: a */
    public void m46790a(C7061b bVar) {
        if (this.f23221a == bVar.m46776f() && this.f23222b == bVar.m46775g() && this.f23223c == bVar.m46774h()) {
            C7057a aVar = new C7057a(this.f23221a);
            for (int i = 0; i < this.f23222b; i++) {
                int i2 = this.f23223c * i;
                int[] d = bVar.m46791a(i, aVar).m46812d();
                for (int i3 = 0; i3 < this.f23223c; i3++) {
                    int[] iArr = this.f23224d;
                    int i4 = i2 + i3;
                    iArr[i4] = iArr[i4] ^ d[i3];
                }
            }
            return;
        }
        throw new IllegalArgumentException("input matrix dimensions do not match");
    }

    /* renamed from: a */
    public void m46794a() {
        int length = this.f23224d.length;
        for (int i = 0; i < length; i++) {
            this.f23224d[i] = 0;
        }
    }

    /* renamed from: a */
    public void m46792a(int i, int i2, int i3, int i4) {
        if (i2 < 0 || i < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        } else if (i4 <= 0 || i3 <= 0) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        } else {
            int i5 = i3 + i;
            int i6 = i4 + i2;
            if (i6 > this.f23222b || i5 > this.f23221a) {
                throw new IllegalArgumentException("The region must fit inside the matrix");
            }
            while (i2 < i6) {
                int i7 = this.f23223c * i2;
                for (int i8 = i; i8 < i5; i8++) {
                    int[] iArr = this.f23224d;
                    int i9 = (i8 / 32) + i7;
                    iArr[i9] = iArr[i9] | (1 << (i8 & 31));
                }
                i2++;
            }
        }
    }

    /* renamed from: a */
    public C7057a m46791a(int i, C7057a aVar) {
        if (aVar == null || aVar.m46826a() < this.f23221a) {
            aVar = new C7057a(this.f23221a);
        } else {
            aVar.m46815c();
        }
        int i2 = i * this.f23223c;
        for (int i3 = 0; i3 < this.f23223c; i3++) {
            aVar.m46824a(i3 << 5, this.f23224d[i2 + i3]);
        }
        return aVar;
    }

    /* renamed from: b */
    public void m46784b(int i, C7057a aVar) {
        int[] d = aVar.m46812d();
        int[] iArr = this.f23224d;
        int i2 = this.f23223c;
        System.arraycopy(d, 0, iArr, i * i2, i2);
    }

    /* renamed from: b */
    public void m46786b() {
        int f = m46776f();
        int g = m46775g();
        C7057a aVar = new C7057a(f);
        C7057a aVar2 = new C7057a(f);
        for (int i = 0; i < (g + 1) / 2; i++) {
            aVar = m46791a(i, aVar);
            int i2 = (g - 1) - i;
            aVar2 = m46791a(i2, aVar2);
            aVar.m46810e();
            aVar2.m46810e();
            m46784b(i, aVar2);
            m46784b(i2, aVar);
        }
    }

    /* renamed from: c */
    public int[] m46782c() {
        int i = this.f23221a;
        int i2 = -1;
        int i3 = this.f23222b;
        int i4 = -1;
        int i5 = i;
        int i6 = 0;
        while (i6 < this.f23222b) {
            int i7 = i4;
            int i8 = i2;
            int i9 = i5;
            int i10 = 0;
            while (true) {
                int i11 = this.f23223c;
                if (i10 < i11) {
                    int i12 = this.f23224d[(i11 * i6) + i10];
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
    public int[] m46779d() {
        int i = 0;
        while (true) {
            int[] iArr = this.f23224d;
            if (i >= iArr.length || iArr[i] != 0) {
                break;
            }
            i++;
        }
        int[] iArr2 = this.f23224d;
        if (i == iArr2.length) {
            return null;
        }
        int i2 = this.f23223c;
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
    public int[] m46777e() {
        int length = this.f23224d.length - 1;
        while (length >= 0 && this.f23224d[length] == 0) {
            length--;
        }
        if (length < 0) {
            return null;
        }
        int i = this.f23223c;
        int i2 = length / i;
        int i3 = (length % i) << 5;
        int i4 = 31;
        while ((this.f23224d[length] >>> i4) == 0) {
            i4--;
        }
        return new int[]{i3 + i4, i2};
    }

    /* renamed from: f */
    public int m46776f() {
        return this.f23221a;
    }

    /* renamed from: g */
    public int m46775g() {
        return this.f23222b;
    }

    /* renamed from: h */
    public int m46774h() {
        return this.f23223c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C7061b)) {
            return false;
        }
        C7061b bVar = (C7061b) obj;
        return this.f23221a == bVar.f23221a && this.f23222b == bVar.f23222b && this.f23223c == bVar.f23223c && Arrays.equals(this.f23224d, bVar.f23224d);
    }

    public int hashCode() {
        int i = this.f23221a;
        return (((((((i * 31) + i) * 31) + this.f23222b) * 31) + this.f23223c) * 31) + Arrays.hashCode(this.f23224d);
    }

    public String toString() {
        return m46789a("X ", ConstantUtils.PLACEHOLDER_STR_TWO);
    }

    /* renamed from: a */
    public String m46789a(String str, String str2) {
        return m46780c(str, str2, "\n");
    }

    @Deprecated
    /* renamed from: b */
    public String m46783b(String str, String str2, String str3) {
        return m46780c(str, str2, str3);
    }

    /* renamed from: c */
    private String m46780c(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(this.f23222b * (this.f23221a + 1));
        for (int i = 0; i < this.f23222b; i++) {
            for (int i2 = 0; i2 < this.f23221a; i2++) {
                sb.append(m46793a(i2, i) ? str : str2);
            }
            sb.append(str3);
        }
        return sb.toString();
    }

    /* renamed from: i */
    public C7061b clone() {
        return new C7061b(this.f23221a, this.f23222b, this.f23223c, (int[]) this.f23224d.clone());
    }
}
