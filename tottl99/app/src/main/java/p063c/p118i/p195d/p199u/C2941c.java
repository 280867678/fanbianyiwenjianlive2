package p063c.p118i.p195d.p199u;

/* renamed from: c.i.d.u.c */
/* loaded from: classes.dex */
public final class C2941c {

    /* renamed from: a */
    private final byte[] f12507a;

    /* renamed from: b */
    private int f12508b;

    /* renamed from: c */
    private int f12509c;

    public C2941c(byte[] bArr) {
        this.f12507a = bArr;
    }

    /* renamed from: a */
    public int mo10204a() {
        return ((this.f12507a.length - this.f12508b) * 8) - this.f12509c;
    }

    /* renamed from: b */
    public int mo10205b() {
        return this.f12509c;
    }

    /* renamed from: c */
    public int mo10206c() {
        return this.f12508b;
    }

    /* renamed from: d */
    public int mo10207d(int i) {
        if (i <= 0 || i > 32 || i > mo10204a()) {
            throw new IllegalArgumentException(String.valueOf(i));
        }
        int i2 = this.f12509c;
        int i3 = 0;
        if (i2 > 0) {
            int i4 = 8 - i2;
            int i5 = i < i4 ? i : i4;
            int i6 = i4 - i5;
            byte[] bArr = this.f12507a;
            int i7 = this.f12508b;
            int i8 = (((255 >> (8 - i5)) << i6) & bArr[i7]) >> i6;
            i -= i5;
            int i9 = i2 + i5;
            this.f12509c = i9;
            if (i9 == 8) {
                this.f12509c = 0;
                this.f12508b = i7 + 1;
            }
            i3 = i8;
        }
        if (i <= 0) {
            return i3;
        }
        while (i >= 8) {
            int i10 = i3 << 8;
            byte[] bArr2 = this.f12507a;
            int i11 = this.f12508b;
            i3 = (bArr2[i11] & 255) | i10;
            this.f12508b = i11 + 1;
            i -= 8;
        }
        if (i <= 0) {
            return i3;
        }
        int i12 = 8 - i;
        int i13 = (i3 << i) | ((((255 >> i12) << i12) & this.f12507a[this.f12508b]) >> i12);
        this.f12509c += i;
        return i13;
    }
}
