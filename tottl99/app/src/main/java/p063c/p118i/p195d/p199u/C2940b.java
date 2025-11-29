package p063c.p118i.p195d.p199u;

import java.util.Arrays;

/* renamed from: c.i.d.u.b */
/* loaded from: classes.dex */
public final class C2940b implements Cloneable {

    /* renamed from: a */
    private final int f12503a;

    /* renamed from: b */
    private final int f12504b;

    /* renamed from: c */
    private final int f12505c;

    /* renamed from: d */
    private final int[] f12506d;

    public C2940b(int i) {
        this(i, i);
    }

    public C2940b(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f12503a = i;
        this.f12504b = i2;
        int i3 = (i + 31) / 32;
        this.f12505c = i3;
        this.f12506d = new int[i3 * i2];
    }

    private C2940b(int i, int i2, int i3, int[] iArr) {
        this.f12503a = i;
        this.f12504b = i2;
        this.f12505c = i3;
        this.f12506d = iArr;
    }

    /* renamed from: a */
    private String m14038a(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(this.f12504b * (this.f12503a + 1));
        for (int i = 0; i < this.f12504b; i++) {
            for (int i2 = 0; i2 < this.f12503a; i2++) {
                sb.append(mo10189d(i2, i) ? str : str2);
            }
            sb.append(str3);
        }
        return sb.toString();
    }

    /* renamed from: b */
    public C2940b clone() {
        return new C2940b(this.f12503a, this.f12504b, this.f12505c, (int[]) this.f12506d.clone());
    }

    /* renamed from: c */
    public void mo10187c(int i, int i2) {
        int i3 = (i2 * this.f12505c) + (i / 32);
        int[] iArr = this.f12506d;
        iArr[i3] = (1 << (i & 31)) ^ iArr[i3];
    }

    /* renamed from: d */
    public boolean mo10189d(int i, int i2) {
        return ((this.f12506d[(i2 * this.f12505c) + (i / 32)] >>> (i & 31)) & 1) != 0;
    }

    /* renamed from: e */
    public int[] mo10190e() {
        int length = this.f12506d.length - 1;
        while (length >= 0 && this.f12506d[length] == 0) {
            length--;
        }
        if (length < 0) {
            return null;
        }
        int i = this.f12505c;
        int i2 = length / i;
        int i3 = (length % i) << 5;
        int i4 = 31;
        while ((this.f12506d[length] >>> i4) == 0) {
            i4--;
        }
        return new int[]{i3 + i4, i2};
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C2940b)) {
            return false;
        }
        C2940b c2940b = (C2940b) obj;
        return this.f12503a == c2940b.f12503a && this.f12504b == c2940b.f12504b && this.f12505c == c2940b.f12505c && Arrays.equals(this.f12506d, c2940b.f12506d);
    }

    /* renamed from: f */
    public int[] mo10192f() {
        int i = this.f12503a;
        int i2 = this.f12504b;
        int i3 = -1;
        int i4 = -1;
        for (int i5 = 0; i5 < this.f12504b; i5++) {
            int i6 = 0;
            while (true) {
                int i7 = this.f12505c;
                if (i6 < i7) {
                    int i8 = this.f12506d[(i7 * i5) + i6];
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
    public int mo10193g() {
        return this.f12504b;
    }

    /* renamed from: h */
    public C2939a mo10194h(int i, C2939a c2939a) {
        if (c2939a == null || c2939a.mo10177k() < this.f12503a) {
            c2939a = new C2939a(this.f12503a);
        } else {
            c2939a.mo10169d();
        }
        int i2 = i * this.f12505c;
        for (int i3 = 0; i3 < this.f12505c; i3++) {
            c2939a.mo10182r(i3 << 5, this.f12506d[i2 + i3]);
        }
        return c2939a;
    }

    public int hashCode() {
        int i = this.f12503a;
        return (((((((i * 31) + i) * 31) + this.f12504b) * 31) + this.f12505c) * 31) + Arrays.hashCode(this.f12506d);
    }

    /* renamed from: i */
    public int[] mo10196i() {
        int[] iArr;
        int i = 0;
        while (true) {
            iArr = this.f12506d;
            if (i >= iArr.length || iArr[i] != 0) {
                break;
            }
            i++;
        }
        if (i == iArr.length) {
            return null;
        }
        int i2 = this.f12505c;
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
    public int mo10197j() {
        return this.f12503a;
    }

    /* renamed from: k */
    public void mo10198k() {
        int mo10197j = mo10197j();
        int mo10193g = mo10193g();
        C2939a c2939a = new C2939a(mo10197j);
        C2939a c2939a2 = new C2939a(mo10197j);
        for (int i = 0; i < (mo10193g + 1) / 2; i++) {
            c2939a = mo10194h(i, c2939a);
            int i2 = (mo10193g - 1) - i;
            c2939a2 = mo10194h(i2, c2939a2);
            c2939a.mo10180p();
            c2939a2.mo10180p();
            mo10201o(i, c2939a2);
            mo10201o(i2, c2939a);
        }
    }

    /* renamed from: m */
    public void mo10199m(int i, int i2) {
        int i3 = (i2 * this.f12505c) + (i / 32);
        int[] iArr = this.f12506d;
        iArr[i3] = (1 << (i & 31)) | iArr[i3];
    }

    /* renamed from: n */
    public void mo10200n(int i, int i2, int i3, int i4) {
        if (i2 < 0 || i < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i4 <= 0 || i3 <= 0) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i5 = i3 + i;
        int i6 = i4 + i2;
        if (i6 > this.f12504b || i5 > this.f12503a) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i2 < i6) {
            int i7 = this.f12505c * i2;
            for (int i8 = i; i8 < i5; i8++) {
                int[] iArr = this.f12506d;
                int i9 = (i8 / 32) + i7;
                iArr[i9] = iArr[i9] | (1 << (i8 & 31));
            }
            i2++;
        }
    }

    /* renamed from: o */
    public void mo10201o(int i, C2939a c2939a) {
        int[] mo10173h = c2939a.mo10173h();
        int[] iArr = this.f12506d;
        int i2 = this.f12505c;
        System.arraycopy(mo10173h, 0, iArr, i * i2, i2);
    }

    /* renamed from: p */
    public String mo10202p(String str, String str2) {
        return m14038a(str, str2, "\n");
    }

    public String toString() {
        return mo10202p("X ", "  ");
    }
}
