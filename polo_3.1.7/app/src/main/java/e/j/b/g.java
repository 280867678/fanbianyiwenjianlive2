package e.j.b;

/* compiled from: PlanarYUVLuminanceSource.java */
/* loaded from: classes.dex */
public final class g extends d {

    /* renamed from: c  reason: collision with root package name */
    public final byte[] f11002c;

    /* renamed from: d  reason: collision with root package name */
    public final int f11003d;

    /* renamed from: e  reason: collision with root package name */
    public final int f11004e;

    /* renamed from: f  reason: collision with root package name */
    public final int f11005f;

    /* renamed from: g  reason: collision with root package name */
    public final int f11006g;

    public g(byte[] bArr, int i2, int i3, int i4, int i5, int i6, int i7, boolean z) {
        super(i6, i7);
        if (i4 + i6 > i2 || i5 + i7 > i3) {
            throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
        }
        this.f11002c = bArr;
        this.f11003d = i2;
        this.f11004e = i3;
        this.f11005f = i4;
        this.f11006g = i5;
        if (z) {
            a(i6, i7);
        }
    }

    @Override // e.j.b.d
    public byte[] a(int i2, byte[] bArr) {
        if (i2 < 0 || i2 >= a()) {
            throw new IllegalArgumentException("Requested row is outside the image: ".concat(String.valueOf(i2)));
        }
        int c2 = c();
        if (bArr == null || bArr.length < c2) {
            bArr = new byte[c2];
        }
        System.arraycopy(this.f11002c, ((i2 + this.f11006g) * this.f11003d) + this.f11005f, bArr, 0, c2);
        return bArr;
    }

    @Override // e.j.b.d
    public byte[] b() {
        int c2 = c();
        int a2 = a();
        if (c2 == this.f11003d && a2 == this.f11004e) {
            return this.f11002c;
        }
        int i2 = c2 * a2;
        byte[] bArr = new byte[i2];
        int i3 = this.f11006g;
        int i4 = this.f11003d;
        int i5 = (i3 * i4) + this.f11005f;
        if (c2 == i4) {
            System.arraycopy(this.f11002c, i5, bArr, 0, i2);
            return bArr;
        }
        for (int i6 = 0; i6 < a2; i6++) {
            System.arraycopy(this.f11002c, i5, bArr, i6 * c2, c2);
            i5 += this.f11003d;
        }
        return bArr;
    }

    public final void a(int i2, int i3) {
        byte[] bArr = this.f11002c;
        int i4 = (this.f11006g * this.f11003d) + this.f11005f;
        int i5 = 0;
        while (i5 < i3) {
            int i6 = (i2 / 2) + i4;
            int i7 = (i4 + i2) - 1;
            int i8 = i4;
            while (i8 < i6) {
                byte b2 = bArr[i8];
                bArr[i8] = bArr[i7];
                bArr[i7] = b2;
                i8++;
                i7--;
            }
            i5++;
            i4 += this.f11003d;
        }
    }
}
