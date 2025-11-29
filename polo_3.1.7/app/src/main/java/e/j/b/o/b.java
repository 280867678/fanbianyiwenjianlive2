package e.j.b.o;

import com.tencent.qcloud.core.util.IOUtils;
import java.util.Arrays;

/* compiled from: BitMatrix.java */
/* loaded from: classes.dex */
public final class b implements Cloneable {

    /* renamed from: b  reason: collision with root package name */
    public final int f11051b;

    /* renamed from: c  reason: collision with root package name */
    public final int f11052c;

    /* renamed from: d  reason: collision with root package name */
    public final int f11053d;

    /* renamed from: e  reason: collision with root package name */
    public final int[] f11054e;

    public b(int i2) {
        this(i2, i2);
    }

    public void a(int i2, int i3) {
        int i4 = (i3 * this.f11053d) + (i2 / 32);
        int[] iArr = this.f11054e;
        iArr[i4] = (1 << (i2 & 31)) ^ iArr[i4];
    }

    public boolean b(int i2, int i3) {
        return ((this.f11054e[(i3 * this.f11053d) + (i2 / 32)] >>> (i2 & 31)) & 1) != 0;
    }

    public void c(int i2, int i3) {
        int i4 = (i3 * this.f11053d) + (i2 / 32);
        int[] iArr = this.f11054e;
        iArr[i4] = (1 << (i2 & 31)) | iArr[i4];
    }

    public int d() {
        return this.f11052c;
    }

    public int[] e() {
        int i2 = 0;
        while (true) {
            int[] iArr = this.f11054e;
            if (i2 >= iArr.length || iArr[i2] != 0) {
                break;
            }
            i2++;
        }
        int[] iArr2 = this.f11054e;
        if (i2 == iArr2.length) {
            return null;
        }
        int i3 = this.f11053d;
        int i4 = i2 / i3;
        int i5 = (i2 % i3) << 5;
        int i6 = iArr2[i2];
        int i7 = 0;
        while ((i6 << (31 - i7)) == 0) {
            i7++;
        }
        return new int[]{i5 + i7, i4};
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f11051b == bVar.f11051b && this.f11052c == bVar.f11052c && this.f11053d == bVar.f11053d && Arrays.equals(this.f11054e, bVar.f11054e);
    }

    public int f() {
        return this.f11051b;
    }

    public void g() {
        int f2 = f();
        int d2 = d();
        a aVar = new a(f2);
        a aVar2 = new a(f2);
        for (int i2 = 0; i2 < (d2 + 1) / 2; i2++) {
            aVar = a(i2, aVar);
            int i3 = (d2 - 1) - i2;
            aVar2 = a(i3, aVar2);
            aVar.e();
            aVar2.e();
            b(i2, aVar2);
            b(i3, aVar);
        }
    }

    public int hashCode() {
        int i2 = this.f11051b;
        return (((((((i2 * 31) + i2) * 31) + this.f11052c) * 31) + this.f11053d) * 31) + Arrays.hashCode(this.f11054e);
    }

    public String toString() {
        return a("X ", "  ");
    }

    public b(int i2, int i3) {
        if (i2 <= 0 || i3 <= 0) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f11051b = i2;
        this.f11052c = i3;
        this.f11053d = (i2 + 31) / 32;
        this.f11054e = new int[this.f11053d * i3];
    }

    public b clone() {
        return new b(this.f11051b, this.f11052c, this.f11053d, (int[]) this.f11054e.clone());
    }

    public void a() {
        int length = this.f11054e.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.f11054e[i2] = 0;
        }
    }

    public void b(int i2, a aVar) {
        int[] b2 = aVar.b();
        int[] iArr = this.f11054e;
        int i3 = this.f11053d;
        System.arraycopy(b2, 0, iArr, i2 * i3, i3);
    }

    public int[] c() {
        int i2 = this.f11051b;
        int i3 = -1;
        int i4 = this.f11052c;
        int i5 = -1;
        int i6 = i2;
        int i7 = 0;
        while (i7 < this.f11052c) {
            int i8 = i5;
            int i9 = i3;
            int i10 = i6;
            int i11 = 0;
            while (true) {
                int i12 = this.f11053d;
                if (i11 < i12) {
                    int i13 = this.f11054e[(i12 * i7) + i11];
                    if (i13 != 0) {
                        if (i7 < i4) {
                            i4 = i7;
                        }
                        if (i7 > i8) {
                            i8 = i7;
                        }
                        int i14 = i11 << 5;
                        int i15 = 31;
                        if (i14 < i10) {
                            int i16 = 0;
                            while ((i13 << (31 - i16)) == 0) {
                                i16++;
                            }
                            int i17 = i16 + i14;
                            if (i17 < i10) {
                                i10 = i17;
                            }
                        }
                        if (i14 + 31 > i9) {
                            while ((i13 >>> i15) == 0) {
                                i15--;
                            }
                            int i18 = i14 + i15;
                            if (i18 > i9) {
                                i9 = i18;
                            }
                        }
                    }
                    i11++;
                }
            }
            i7++;
            i6 = i10;
            i3 = i9;
            i5 = i8;
        }
        if (i3 < i6 || i5 < i4) {
            return null;
        }
        return new int[]{i6, i4, (i3 - i6) + 1, (i5 - i4) + 1};
    }

    public int[] b() {
        int length = this.f11054e.length - 1;
        while (length >= 0 && this.f11054e[length] == 0) {
            length--;
        }
        if (length < 0) {
            return null;
        }
        int i2 = this.f11053d;
        int i3 = length / i2;
        int i4 = (length % i2) << 5;
        int i5 = 31;
        while ((this.f11054e[length] >>> i5) == 0) {
            i5--;
        }
        return new int[]{i4 + i5, i3};
    }

    public void a(int i2, int i3, int i4, int i5) {
        if (i3 < 0 || i2 < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        } else if (i5 <= 0 || i4 <= 0) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        } else {
            int i6 = i4 + i2;
            int i7 = i5 + i3;
            if (i7 > this.f11052c || i6 > this.f11051b) {
                throw new IllegalArgumentException("The region must fit inside the matrix");
            }
            while (i3 < i7) {
                int i8 = this.f11053d * i3;
                for (int i9 = i2; i9 < i6; i9++) {
                    int[] iArr = this.f11054e;
                    int i10 = (i9 / 32) + i8;
                    iArr[i10] = iArr[i10] | (1 << (i9 & 31));
                }
                i3++;
            }
        }
    }

    public b(int i2, int i3, int i4, int[] iArr) {
        this.f11051b = i2;
        this.f11052c = i3;
        this.f11053d = i4;
        this.f11054e = iArr;
    }

    public a a(int i2, a aVar) {
        if (aVar == null || aVar.c() < this.f11051b) {
            aVar = new a(this.f11051b);
        } else {
            aVar.a();
        }
        int i3 = i2 * this.f11053d;
        for (int i4 = 0; i4 < this.f11053d; i4++) {
            aVar.b(i4 << 5, this.f11054e[i3 + i4]);
        }
        return aVar;
    }

    public String a(String str, String str2) {
        return a(str, str2, IOUtils.LINE_SEPARATOR_UNIX);
    }

    public final String a(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(this.f11052c * (this.f11051b + 1));
        for (int i2 = 0; i2 < this.f11052c; i2++) {
            for (int i3 = 0; i3 < this.f11051b; i3++) {
                sb.append(b(i3, i2) ? str : str2);
            }
            sb.append(str3);
        }
        return sb.toString();
    }
}
