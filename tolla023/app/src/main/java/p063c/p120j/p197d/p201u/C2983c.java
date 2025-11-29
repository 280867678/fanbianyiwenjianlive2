package p063c.p120j.p197d.p201u;

/* renamed from: c.j.d.u.c */
/* loaded from: classes.dex */
public final class C2983c {

    /* renamed from: a */
    private final byte[] f12541a;

    /* renamed from: b */
    private int f12542b;

    /* renamed from: c */
    private int f12543c;

    public C2983c(byte[] bArr) {
        this.f12541a = bArr;
    }

    /* renamed from: a */
    public int m16670a() {
        return ((this.f12541a.length - this.f12542b) * 8) - this.f12543c;
    }

    /* renamed from: b */
    public int m16669b() {
        return this.f12543c;
    }

    /* renamed from: c */
    public int m16668c() {
        return this.f12542b;
    }

    /* renamed from: d */
    public int m16667d(int i) {
        if (i <= 0 || i > 32 || i > m16670a()) {
            throw new IllegalArgumentException(String.valueOf(i));
        }
        int i2 = this.f12543c;
        int i3 = 0;
        if (i2 > 0) {
            int i4 = 8 - i2;
            int i5 = i < i4 ? i : i4;
            int i6 = i4 - i5;
            byte[] bArr = this.f12541a;
            int i7 = this.f12542b;
            int i8 = (((255 >> (8 - i5)) << i6) & bArr[i7]) >> i6;
            i -= i5;
            int i9 = i2 + i5;
            this.f12543c = i9;
            if (i9 == 8) {
                this.f12543c = 0;
                this.f12542b = i7 + 1;
            }
            i3 = i8;
        }
        if (i <= 0) {
            return i3;
        }
        while (i >= 8) {
            int i10 = i3 << 8;
            byte[] bArr2 = this.f12541a;
            int i11 = this.f12542b;
            i3 = (bArr2[i11] & 255) | i10;
            this.f12542b = i11 + 1;
            i -= 8;
        }
        if (i <= 0) {
            return i3;
        }
        int i12 = 8 - i;
        int i13 = (i3 << i) | ((((255 >> i12) << i12) & this.f12541a[this.f12542b]) >> i12);
        this.f12543c += i;
        return i13;
    }
}
