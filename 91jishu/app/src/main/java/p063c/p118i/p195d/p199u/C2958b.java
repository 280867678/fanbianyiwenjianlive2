package p063c.p118i.p195d.p199u;

import java.util.Arrays;

/* renamed from: c.i.d.u.b */
/* loaded from: classes.dex */
public final class C2958b implements Cloneable {

    /* renamed from: a */
    private final int f12509a;

    /* renamed from: b */
    private final int f12510b;

    /* renamed from: c */
    private final int f12511c;

    /* renamed from: d */
    private final int[] f12512d;

    public C2958b(int i) {
        this(i, i);
    }

    public C2958b(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f12509a = i;
        this.f12510b = i2;
        int i3 = (i + 31) / 32;
        this.f12511c = i3;
        this.f12512d = new int[i3 * i2];
    }

    private C2958b(int i, int i2, int i3, int[] iArr) {
        this.f12509a = i;
        this.f12510b = i2;
        this.f12511c = i3;
        this.f12512d = iArr;
    }

    /* renamed from: a */
    private String m15678a(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(this.f12510b * (this.f12509a + 1));
        for (int i = 0; i < this.f12510b; i++) {
            for (int i2 = 0; i2 < this.f12509a; i2++) {
                sb.append(m15675d(i2, i) ? str : str2);
            }
            sb.append(str3);
        }
        return sb.toString();
    }

    /* renamed from: b */
    public C2958b clone() {
        return new C2958b(this.f12509a, this.f12510b, this.f12511c, (int[]) this.f12512d.clone());
    }

    /* renamed from: c */
    public void m15676c(int i, int i2) {
        int i3 = (i2 * this.f12511c) + (i / 32);
        int[] iArr = this.f12512d;
        iArr[i3] = (1 << (i & 31)) ^ iArr[i3];
    }

    /* renamed from: d */
    public boolean m15675d(int i, int i2) {
        return ((this.f12512d[(i2 * this.f12511c) + (i / 32)] >>> (i & 31)) & 1) != 0;
    }

    /* renamed from: e */
    public int[] m15674e() {
        int length = this.f12512d.length - 1;
        while (length >= 0 && this.f12512d[length] == 0) {
            length--;
        }
        if (length < 0) {
            return null;
        }
        int i = this.f12511c;
        int i2 = length / i;
        int i3 = (length % i) << 5;
        int i4 = 31;
        while ((this.f12512d[length] >>> i4) == 0) {
            i4--;
        }
        return new int[]{i3 + i4, i2};
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C2958b)) {
            return false;
        }
        C2958b c2958b = (C2958b) obj;
        return this.f12509a == c2958b.f12509a && this.f12510b == c2958b.f12510b && this.f12511c == c2958b.f12511c && Arrays.equals(this.f12512d, c2958b.f12512d);
    }

    /* renamed from: f */
    public int[] m15673f() {
        int i = this.f12509a;
        int i2 = this.f12510b;
        int i3 = -1;
        int i4 = -1;
        for (int i5 = 0; i5 < this.f12510b; i5++) {
            int i6 = 0;
            while (true) {
                int i7 = this.f12511c;
                if (i6 < i7) {
                    int i8 = this.f12512d[(i7 * i5) + i6];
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
    public int m15672g() {
        return this.f12510b;
    }

    /* renamed from: h */
    public C2957a m15671h(int i, C2957a c2957a) {
        if (c2957a == null || c2957a.m15687k() < this.f12509a) {
            c2957a = new C2957a(this.f12509a);
        } else {
            c2957a.m15694d();
        }
        int i2 = i * this.f12511c;
        for (int i3 = 0; i3 < this.f12511c; i3++) {
            c2957a.m15681r(i3 << 5, this.f12512d[i2 + i3]);
        }
        return c2957a;
    }

    public int hashCode() {
        int i = this.f12509a;
        return (((((((i * 31) + i) * 31) + this.f12510b) * 31) + this.f12511c) * 31) + Arrays.hashCode(this.f12512d);
    }

    /* renamed from: i */
    public int[] m15670i() {
        int[] iArr;
        int i = 0;
        while (true) {
            iArr = this.f12512d;
            if (i >= iArr.length || iArr[i] != 0) {
                break;
            }
            i++;
        }
        if (i == iArr.length) {
            return null;
        }
        int i2 = this.f12511c;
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
    public int m15669j() {
        return this.f12509a;
    }

    /* renamed from: k */
    public void m15668k() {
        int m15669j = m15669j();
        int m15672g = m15672g();
        C2957a c2957a = new C2957a(m15669j);
        C2957a c2957a2 = new C2957a(m15669j);
        for (int i = 0; i < (m15672g + 1) / 2; i++) {
            c2957a = m15671h(i, c2957a);
            int i2 = (m15672g - 1) - i;
            c2957a2 = m15671h(i2, c2957a2);
            c2957a.m15683p();
            c2957a2.m15683p();
            m15665o(i, c2957a2);
            m15665o(i2, c2957a);
        }
    }

    /* renamed from: m */
    public void m15667m(int i, int i2) {
        int i3 = (i2 * this.f12511c) + (i / 32);
        int[] iArr = this.f12512d;
        iArr[i3] = (1 << (i & 31)) | iArr[i3];
    }

    /* renamed from: n */
    public void m15666n(int i, int i2, int i3, int i4) {
        if (i2 < 0 || i < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i4 <= 0 || i3 <= 0) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i5 = i3 + i;
        int i6 = i4 + i2;
        if (i6 > this.f12510b || i5 > this.f12509a) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i2 < i6) {
            int i7 = this.f12511c * i2;
            for (int i8 = i; i8 < i5; i8++) {
                int[] iArr = this.f12512d;
                int i9 = (i8 / 32) + i7;
                iArr[i9] = iArr[i9] | (1 << (i8 & 31));
            }
            i2++;
        }
    }

    /* renamed from: o */
    public void m15665o(int i, C2957a c2957a) {
        int[] m15690h = c2957a.m15690h();
        int[] iArr = this.f12512d;
        int i2 = this.f12511c;
        System.arraycopy(m15690h, 0, iArr, i * i2, i2);
    }

    /* renamed from: p */
    public String m15664p(String str, String str2) {
        return m15678a(str, str2, "\n");
    }

    public String toString() {
        return m15664p("X ", "  ");
    }
}
