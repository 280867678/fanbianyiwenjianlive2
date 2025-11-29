package p067e.p170j.p222b;

/* renamed from: e.j.b.g */
/* loaded from: classes.dex */
public final class PlanarYUVLuminanceSource extends LuminanceSource {

    /* renamed from: c */
    public final byte[] f16624c;

    /* renamed from: d */
    public final int f16625d;

    /* renamed from: e */
    public final int f16626e;

    /* renamed from: f */
    public final int f16627f;

    /* renamed from: g */
    public final int f16628g;

    public PlanarYUVLuminanceSource(byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        super(i5, i6);
        if (i3 + i5 > i || i4 + i6 > i2) {
            throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
        }
        this.f16624c = bArr;
        this.f16625d = i;
        this.f16626e = i2;
        this.f16627f = i3;
        this.f16628g = i4;
        if (z) {
            m5919a(i5, i6);
        }
    }

    @Override // p067e.p170j.p222b.LuminanceSource
    /* renamed from: a */
    public byte[] mo5918a(int i, byte[] bArr) {
        if (i < 0 || i >= m5926a()) {
            throw new IllegalArgumentException("Requested row is outside the image: ".concat(String.valueOf(i)));
        }
        int c = m5925c();
        if (bArr == null || bArr.length < c) {
            bArr = new byte[c];
        }
        System.arraycopy(this.f16624c, ((i + this.f16628g) * this.f16625d) + this.f16627f, bArr, 0, c);
        return bArr;
    }

    @Override // p067e.p170j.p222b.LuminanceSource
    /* renamed from: b */
    public byte[] mo5917b() {
        int c = m5925c();
        int a = m5926a();
        if (c == this.f16625d && a == this.f16626e) {
            return this.f16624c;
        }
        int i = c * a;
        byte[] bArr = new byte[i];
        int i2 = this.f16628g;
        int i3 = this.f16625d;
        int i4 = (i2 * i3) + this.f16627f;
        if (c == i3) {
            System.arraycopy(this.f16624c, i4, bArr, 0, i);
            return bArr;
        }
        for (int i5 = 0; i5 < a; i5++) {
            System.arraycopy(this.f16624c, i4, bArr, i5 * c, c);
            i4 += this.f16625d;
        }
        return bArr;
    }

    /* renamed from: a */
    public final void m5919a(int i, int i2) {
        byte[] bArr = this.f16624c;
        int i3 = (this.f16628g * this.f16625d) + this.f16627f;
        int i4 = 0;
        while (i4 < i2) {
            int i5 = (i / 2) + i3;
            int i6 = (i3 + i) - 1;
            int i7 = i3;
            while (i7 < i5) {
                byte b = bArr[i7];
                bArr[i7] = bArr[i6];
                bArr[i6] = b;
                i7++;
                i6--;
            }
            i4++;
            i3 += this.f16625d;
        }
    }
}
