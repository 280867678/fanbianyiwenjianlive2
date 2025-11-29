package p063c.p120j.p197d.p201u;

import java.util.Arrays;

/* renamed from: c.j.d.u.b */
/* loaded from: classes.dex */
public final class C2982b implements Cloneable {

    /* renamed from: a */
    private final int f12537a;

    /* renamed from: b */
    private final int f12538b;

    /* renamed from: c */
    private final int f12539c;

    /* renamed from: d */
    private final int[] f12540d;

    public C2982b(int i) {
        this(i, i);
    }

    public C2982b(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f12537a = i;
        this.f12538b = i2;
        int i3 = (i + 31) / 32;
        this.f12539c = i3;
        this.f12540d = new int[i3 * i2];
    }

    private C2982b(int i, int i2, int i3, int[] iArr) {
        this.f12537a = i;
        this.f12538b = i2;
        this.f12539c = i3;
        this.f12540d = iArr;
    }

    /* renamed from: a */
    private String m16685a(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(this.f12538b * (this.f12537a + 1));
        for (int i = 0; i < this.f12538b; i++) {
            for (int i2 = 0; i2 < this.f12537a; i2++) {
                sb.append(m16682d(i2, i) ? str : str2);
            }
            sb.append(str3);
        }
        return sb.toString();
    }

    /* renamed from: b */
    public C2982b clone() {
        return new C2982b(this.f12537a, this.f12538b, this.f12539c, (int[]) this.f12540d.clone());
    }

    /* renamed from: c */
    public void m16683c(int i, int i2) {
        int i3 = (i2 * this.f12539c) + (i / 32);
        int[] iArr = this.f12540d;
        iArr[i3] = (1 << (i & 31)) ^ iArr[i3];
    }

    /* renamed from: d */
    public boolean m16682d(int i, int i2) {
        return ((this.f12540d[(i2 * this.f12539c) + (i / 32)] >>> (i & 31)) & 1) != 0;
    }

    /* renamed from: e */
    public int[] m16681e() {
        int length = this.f12540d.length - 1;
        while (length >= 0 && this.f12540d[length] == 0) {
            length--;
        }
        if (length < 0) {
            return null;
        }
        int i = this.f12539c;
        int i2 = length / i;
        int i3 = (length % i) << 5;
        int i4 = 31;
        while ((this.f12540d[length] >>> i4) == 0) {
            i4--;
        }
        return new int[]{i3 + i4, i2};
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C2982b)) {
            return false;
        }
        C2982b c2982b = (C2982b) obj;
        return this.f12537a == c2982b.f12537a && this.f12538b == c2982b.f12538b && this.f12539c == c2982b.f12539c && Arrays.equals(this.f12540d, c2982b.f12540d);
    }

    /* renamed from: f */
    public int[] m16680f() {
        int i = this.f12537a;
        int i2 = this.f12538b;
        int i3 = -1;
        int i4 = -1;
        for (int i5 = 0; i5 < this.f12538b; i5++) {
            int i6 = 0;
            while (true) {
                int i7 = this.f12539c;
                if (i6 < i7) {
                    int i8 = this.f12540d[(i7 * i5) + i6];
                    if (i8 != 0) {
                        if (i5 < i2) {
                            i2 = i5;
                        }
                        if (i5 > i4) {
                            i4 = i5;
                        }
                        int i9 = i6 << 5;
                        if (i9 < i) {
                            int i10 = 0;
                            while ((i8 << (31 - i10)) == 0) {
                                i10++;
                            }
                            int i11 = i10 + i9;
                            if (i11 < i) {
                                i = i11;
                            }
                        }
                        if (i9 + 31 > i3) {
                            int i12 = 31;
                            while ((i8 >>> i12) == 0) {
                                i12--;
                            }
                            int i13 = i9 + i12;
                            if (i13 > i3) {
                                i3 = i13;
                            }
                        }
                    }
                    i6++;
                }
            }
        }
        if (i3 < i || i4 < i2) {
            return null;
        }
        return new int[]{i, i2, (i3 - i) + 1, (i4 - i2) + 1};
    }

    /* renamed from: g */
    public int m16679g() {
        return this.f12538b;
    }

    /* renamed from: h */
    public C2981a m16678h(int i, C2981a c2981a) {
        if (c2981a == null || c2981a.m16694k() < this.f12537a) {
            c2981a = new C2981a(this.f12537a);
        } else {
            c2981a.m16701d();
        }
        int i2 = i * this.f12539c;
        for (int i3 = 0; i3 < this.f12539c; i3++) {
            c2981a.m16688r(i3 << 5, this.f12540d[i2 + i3]);
        }
        return c2981a;
    }

    public int hashCode() {
        int i = this.f12537a;
        return (((((((i * 31) + i) * 31) + this.f12538b) * 31) + this.f12539c) * 31) + Arrays.hashCode(this.f12540d);
    }

    /* renamed from: i */
    public int[] m16677i() {
        int[] iArr;
        int i = 0;
        while (true) {
            iArr = this.f12540d;
            if (i >= iArr.length || iArr[i] != 0) {
                break;
            }
            i++;
        }
        if (i == iArr.length) {
            return null;
        }
        int i2 = this.f12539c;
        int i3 = i / i2;
        int i4 = (i % i2) << 5;
        int i5 = iArr[i];
        int i6 = 0;
        while ((i5 << (31 - i6)) == 0) {
            i6++;
        }
        return new int[]{i4 + i6, i3};
    }

    /* renamed from: j */
    public int m16676j() {
        return this.f12537a;
    }

    /* renamed from: k */
    public void m16675k() {
        int m16676j = m16676j();
        int m16679g = m16679g();
        C2981a c2981a = new C2981a(m16676j);
        C2981a c2981a2 = new C2981a(m16676j);
        for (int i = 0; i < (m16679g + 1) / 2; i++) {
            c2981a = m16678h(i, c2981a);
            int i2 = (m16679g - 1) - i;
            c2981a2 = m16678h(i2, c2981a2);
            c2981a.m16690p();
            c2981a2.m16690p();
            m16672o(i, c2981a2);
            m16672o(i2, c2981a);
        }
    }

    /* renamed from: l */
    public void m16674l(int i, int i2) {
        int i3 = (i2 * this.f12539c) + (i / 32);
        int[] iArr = this.f12540d;
        iArr[i3] = (1 << (i & 31)) | iArr[i3];
    }

    /* renamed from: m */
    public void m16673m(int i, int i2, int i3, int i4) {
        if (i2 < 0 || i < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i4 <= 0 || i3 <= 0) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i5 = i3 + i;
        int i6 = i4 + i2;
        if (i6 > this.f12538b || i5 > this.f12537a) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i2 < i6) {
            int i7 = this.f12539c * i2;
            for (int i8 = i; i8 < i5; i8++) {
                int[] iArr = this.f12540d;
                int i9 = (i8 / 32) + i7;
                iArr[i9] = iArr[i9] | (1 << (i8 & 31));
            }
            i2++;
        }
    }

    /* renamed from: o */
    public void m16672o(int i, C2981a c2981a) {
        int[] m16697h = c2981a.m16697h();
        int[] iArr = this.f12540d;
        int i2 = this.f12539c;
        System.arraycopy(m16697h, 0, iArr, i * i2, i2);
    }

    /* renamed from: p */
    public String m16671p(String str, String str2) {
        return m16685a(str, str2, "\n");
    }

    public String toString() {
        return m16671p("X ", "  ");
    }
}
