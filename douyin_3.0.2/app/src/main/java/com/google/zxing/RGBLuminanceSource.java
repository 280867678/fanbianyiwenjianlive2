package com.google.zxing;

/* renamed from: com.google.zxing.i */
/* loaded from: classes.dex */
public final class RGBLuminanceSource extends LuminanceSource {

    /* renamed from: a */
    private final byte[] f24239a;

    /* renamed from: b */
    private final int f24240b;

    /* renamed from: c */
    private final int f24241c;

    /* renamed from: d */
    private final int f24242d;

    /* renamed from: e */
    private final int f24243e;

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: b */
    public boolean mo12679b() {
        return true;
    }

    public RGBLuminanceSource(int i, int i2, int[] iArr) {
        super(i, i2);
        this.f24240b = i;
        this.f24241c = i2;
        this.f24242d = 0;
        this.f24243e = 0;
        int i3 = i * i2;
        this.f24239a = new byte[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = iArr[i4];
            this.f24239a[i4] = (byte) (((((i5 >> 16) & 255) + ((i5 >> 7) & 510)) + (i5 & 255)) / 4);
        }
    }

    private RGBLuminanceSource(byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6) {
        super(i5, i6);
        if (i5 + i3 > i || i6 + i4 > i2) {
            throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
        }
        this.f24239a = bArr;
        this.f24240b = i;
        this.f24241c = i2;
        this.f24242d = i3;
        this.f24243e = i4;
    }

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: a */
    public byte[] mo12680a(int i, byte[] bArr) {
        if (i < 0 || i >= m12690h()) {
            throw new IllegalArgumentException("Requested row is outside the image: ".concat(String.valueOf(i)));
        }
        int g = m12691g();
        if (bArr == null || bArr.length < g) {
            bArr = new byte[g];
        }
        System.arraycopy(this.f24239a, ((i + this.f24243e) * this.f24240b) + this.f24242d, bArr, 0, g);
        return bArr;
    }

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: a */
    public byte[] mo12682a() {
        int g = m12691g();
        int h = m12690h();
        if (g == this.f24240b && h == this.f24241c) {
            return this.f24239a;
        }
        int i = g * h;
        byte[] bArr = new byte[i];
        int i2 = this.f24243e;
        int i3 = this.f24240b;
        int i4 = (i2 * i3) + this.f24242d;
        if (g == i3) {
            System.arraycopy(this.f24239a, i4, bArr, 0, i);
            return bArr;
        }
        for (int i5 = 0; i5 < h; i5++) {
            System.arraycopy(this.f24239a, i4, bArr, i5 * g, g);
            i4 += this.f24240b;
        }
        return bArr;
    }

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: a */
    public LuminanceSource mo12681a(int i, int i2, int i3, int i4) {
        return new RGBLuminanceSource(this.f24239a, this.f24240b, this.f24241c, this.f24242d + i, this.f24243e + i2, i3, i4);
    }
}
