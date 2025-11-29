package com.google.zxing;

/* renamed from: com.google.zxing.i */
/* loaded from: classes2.dex */
public final class RGBLuminanceSource extends LuminanceSource {

    /* renamed from: a */
    private final byte[] f26265a;

    /* renamed from: b */
    private final int f26266b;

    /* renamed from: c */
    private final int f26267c;

    /* renamed from: d */
    private final int f26268d;

    /* renamed from: e */
    private final int f26269e;

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: b */
    public boolean mo15264b() {
        return true;
    }

    public RGBLuminanceSource(int i, int i2, int[] iArr) {
        super(i, i2);
        this.f26266b = i;
        this.f26267c = i2;
        this.f26268d = 0;
        this.f26269e = 0;
        int i3 = i * i2;
        this.f26265a = new byte[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = iArr[i4];
            this.f26265a[i4] = (byte) (((((i5 >> 16) & 255) + ((i5 >> 7) & 510)) + (i5 & 255)) / 4);
        }
    }

    private RGBLuminanceSource(byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6) {
        super(i5, i6);
        if (i5 + i3 > i || i6 + i4 > i2) {
            throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
        }
        this.f26265a = bArr;
        this.f26266b = i;
        this.f26267c = i2;
        this.f26268d = i3;
        this.f26269e = i4;
    }

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: a */
    public byte[] mo15265a(int i, byte[] bArr) {
        if (i < 0 || i >= m15275h()) {
            throw new IllegalArgumentException("Requested row is outside the image: ".concat(String.valueOf(i)));
        }
        int g = m15276g();
        if (bArr == null || bArr.length < g) {
            bArr = new byte[g];
        }
        System.arraycopy(this.f26265a, ((i + this.f26269e) * this.f26266b) + this.f26268d, bArr, 0, g);
        return bArr;
    }

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: a */
    public byte[] mo15267a() {
        int g = m15276g();
        int h = m15275h();
        if (g == this.f26266b && h == this.f26267c) {
            return this.f26265a;
        }
        int i = g * h;
        byte[] bArr = new byte[i];
        int i2 = this.f26269e;
        int i3 = this.f26266b;
        int i4 = (i2 * i3) + this.f26268d;
        if (g == i3) {
            System.arraycopy(this.f26265a, i4, bArr, 0, i);
            return bArr;
        }
        for (int i5 = 0; i5 < h; i5++) {
            System.arraycopy(this.f26265a, i4, bArr, i5 * g, g);
            i4 += this.f26266b;
        }
        return bArr;
    }

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: a */
    public LuminanceSource mo15266a(int i, int i2, int i3, int i4) {
        return new RGBLuminanceSource(this.f26265a, this.f26266b, this.f26267c, this.f26268d + i, this.f26269e + i2, i3, i4);
    }
}
