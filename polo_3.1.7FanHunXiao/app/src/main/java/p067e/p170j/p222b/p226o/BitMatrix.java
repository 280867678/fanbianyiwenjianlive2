package p067e.p170j.p222b.p226o;

import com.tencent.qcloud.core.util.IOUtils;
import java.util.Arrays;

/* renamed from: e.j.b.o.b */
/* loaded from: classes.dex */
public final class BitMatrix implements Cloneable {

    /* renamed from: b */
    public final int f16673b;

    /* renamed from: c */
    public final int f16674c;

    /* renamed from: d */
    public final int f16675d;

    /* renamed from: e */
    public final int[] f16676e;

    public BitMatrix(int i) {
        this(i, i);
    }

    /* renamed from: a */
    public void m5822a(int i, int i2) {
        int i3 = (i2 * this.f16675d) + (i / 32);
        int[] iArr = this.f16676e;
        iArr[i3] = (1 << (i & 31)) ^ iArr[i3];
    }

    /* renamed from: b */
    public boolean m5816b(int i, int i2) {
        return ((this.f16676e[(i2 * this.f16675d) + (i / 32)] >>> (i & 31)) & 1) != 0;
    }

    /* renamed from: c */
    public void m5813c(int i, int i2) {
        int i3 = (i2 * this.f16675d) + (i / 32);
        int[] iArr = this.f16676e;
        iArr[i3] = (1 << (i & 31)) | iArr[i3];
    }

    /* renamed from: d */
    public int m5812d() {
        return this.f16674c;
    }

    /* renamed from: e */
    public int[] m5811e() {
        int i = 0;
        while (true) {
            int[] iArr = this.f16676e;
            if (i >= iArr.length || iArr[i] != 0) {
                break;
            }
            i++;
        }
        int[] iArr2 = this.f16676e;
        if (i == iArr2.length) {
            return null;
        }
        int i2 = this.f16675d;
        int i3 = i / i2;
        int i4 = (i % i2) << 5;
        int i5 = iArr2[i];
        int i6 = 0;
        while ((i5 << (31 - i6)) == 0) {
            i6++;
        }
        return new int[]{i4 + i6, i3};
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BitMatrix)) {
            return false;
        }
        BitMatrix bVar = (BitMatrix) obj;
        return this.f16673b == bVar.f16673b && this.f16674c == bVar.f16674c && this.f16675d == bVar.f16675d && Arrays.equals(this.f16676e, bVar.f16676e);
    }

    /* renamed from: f */
    public int m5810f() {
        return this.f16673b;
    }

    /* renamed from: g */
    public void m5809g() {
        int f = m5810f();
        int d = m5812d();
        BitArray aVar = new BitArray(f);
        BitArray aVar2 = new BitArray(f);
        for (int i = 0; i < (d + 1) / 2; i++) {
            aVar = m5820a(i, aVar);
            int i2 = (d - 1) - i;
            aVar2 = m5820a(i2, aVar2);
            aVar.m5826e();
            aVar2.m5826e();
            m5815b(i, aVar2);
            m5815b(i2, aVar);
        }
    }

    public int hashCode() {
        int i = this.f16673b;
        return (((((((i * 31) + i) * 31) + this.f16674c) * 31) + this.f16675d) * 31) + Arrays.hashCode(this.f16676e);
    }

    public String toString() {
        return m5819a("X ", "  ");
    }

    public BitMatrix(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f16673b = i;
        this.f16674c = i2;
        this.f16675d = (i + 31) / 32;
        this.f16676e = new int[this.f16675d * i2];
    }

    public BitMatrix clone() {
        return new BitMatrix(this.f16673b, this.f16674c, this.f16675d, (int[]) this.f16676e.clone());
    }

    /* renamed from: a */
    public void m5823a() {
        int length = this.f16676e.length;
        for (int i = 0; i < length; i++) {
            this.f16676e[i] = 0;
        }
    }

    /* renamed from: b */
    public void m5815b(int i, BitArray aVar) {
        int[] b = aVar.m5834b();
        int[] iArr = this.f16676e;
        int i2 = this.f16675d;
        System.arraycopy(b, 0, iArr, i * i2, i2);
    }

    /* renamed from: c */
    public int[] m5814c() {
        int i = this.f16673b;
        int i2 = -1;
        int i3 = this.f16674c;
        int i4 = -1;
        int i5 = i;
        int i6 = 0;
        while (i6 < this.f16674c) {
            int i7 = i4;
            int i8 = i2;
            int i9 = i5;
            int i10 = 0;
            while (true) {
                int i11 = this.f16675d;
                if (i10 < i11) {
                    int i12 = this.f16676e[(i11 * i6) + i10];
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

    /* renamed from: b */
    public int[] m5817b() {
        int length = this.f16676e.length - 1;
        while (length >= 0 && this.f16676e[length] == 0) {
            length--;
        }
        if (length < 0) {
            return null;
        }
        int i = this.f16675d;
        int i2 = length / i;
        int i3 = (length % i) << 5;
        int i4 = 31;
        while ((this.f16676e[length] >>> i4) == 0) {
            i4--;
        }
        return new int[]{i3 + i4, i2};
    }

    /* renamed from: a */
    public void m5821a(int i, int i2, int i3, int i4) {
        if (i2 < 0 || i < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        } else if (i4 <= 0 || i3 <= 0) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        } else {
            int i5 = i3 + i;
            int i6 = i4 + i2;
            if (i6 > this.f16674c || i5 > this.f16673b) {
                throw new IllegalArgumentException("The region must fit inside the matrix");
            }
            while (i2 < i6) {
                int i7 = this.f16675d * i2;
                for (int i8 = i; i8 < i5; i8++) {
                    int[] iArr = this.f16676e;
                    int i9 = (i8 / 32) + i7;
                    iArr[i9] = iArr[i9] | (1 << (i8 & 31));
                }
                i2++;
            }
        }
    }

    public BitMatrix(int i, int i2, int i3, int[] iArr) {
        this.f16673b = i;
        this.f16674c = i2;
        this.f16675d = i3;
        this.f16676e = iArr;
    }

    /* renamed from: a */
    public BitArray m5820a(int i, BitArray aVar) {
        if (aVar == null || aVar.m5830c() < this.f16673b) {
            aVar = new BitArray(this.f16673b);
        } else {
            aVar.m5841a();
        }
        int i2 = i * this.f16675d;
        for (int i3 = 0; i3 < this.f16675d; i3++) {
            aVar.m5832b(i3 << 5, this.f16676e[i2 + i3]);
        }
        return aVar;
    }

    /* renamed from: a */
    public String m5819a(String str, String str2) {
        return m5818a(str, str2, IOUtils.LINE_SEPARATOR_UNIX);
    }

    /* renamed from: a */
    public final String m5818a(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(this.f16674c * (this.f16673b + 1));
        for (int i = 0; i < this.f16674c; i++) {
            for (int i2 = 0; i2 < this.f16673b; i2++) {
                sb.append(m5816b(i2, i) ? str : str2);
            }
            sb.append(str3);
        }
        return sb.toString();
    }
}
