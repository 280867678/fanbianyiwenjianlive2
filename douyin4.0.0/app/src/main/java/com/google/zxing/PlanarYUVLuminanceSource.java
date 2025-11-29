package com.google.zxing;

import androidx.core.view.ViewCompat;

/* renamed from: com.google.zxing.h */
/* loaded from: classes2.dex */
public final class PlanarYUVLuminanceSource extends LuminanceSource {

    /* renamed from: a */
    private static final int f26259a = 2;

    /* renamed from: b */
    private final byte[] f26260b;

    /* renamed from: c */
    private final int f26261c;

    /* renamed from: d */
    private final int f26262d;

    /* renamed from: e */
    private final int f26263e;

    /* renamed from: f */
    private final int f26264f;

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: b */
    public boolean mo15264b() {
        return true;
    }

    public PlanarYUVLuminanceSource(byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        super(i5, i6);
        if (i3 + i5 > i || i4 + i6 > i2) {
            throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
        }
        this.f26260b = bArr;
        this.f26261c = i;
        this.f26262d = i2;
        this.f26263e = i3;
        this.f26264f = i4;
        if (z) {
            m15271a(i5, i6);
        }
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
        System.arraycopy(this.f26260b, ((i + this.f26264f) * this.f26261c) + this.f26263e, bArr, 0, g);
        return bArr;
    }

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: a */
    public byte[] mo15267a() {
        int g = m15276g();
        int h = m15275h();
        if (g == this.f26261c && h == this.f26262d) {
            return this.f26260b;
        }
        int i = g * h;
        byte[] bArr = new byte[i];
        int i2 = this.f26264f;
        int i3 = this.f26261c;
        int i4 = (i2 * i3) + this.f26263e;
        if (g == i3) {
            System.arraycopy(this.f26260b, i4, bArr, 0, i);
            return bArr;
        }
        for (int i5 = 0; i5 < h; i5++) {
            System.arraycopy(this.f26260b, i4, bArr, i5 * g, g);
            i4 += this.f26261c;
        }
        return bArr;
    }

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: a */
    public LuminanceSource mo15266a(int i, int i2, int i3, int i4) {
        return new PlanarYUVLuminanceSource(this.f26260b, this.f26261c, this.f26262d, this.f26263e + i, this.f26264f + i2, i3, i4, false);
    }

    /* renamed from: i */
    public int[] m15270i() {
        int g = m15276g() / 2;
        int h = m15275h() / 2;
        int[] iArr = new int[g * h];
        byte[] bArr = this.f26260b;
        int i = (this.f26264f * this.f26261c) + this.f26263e;
        for (int i2 = 0; i2 < h; i2++) {
            int i3 = i2 * g;
            for (int i4 = 0; i4 < g; i4++) {
                iArr[i3 + i4] = ((bArr[(i4 << 1) + i] & 255) * 65793) | ViewCompat.f5179s;
            }
            i += this.f26261c << 1;
        }
        return iArr;
    }

    /* renamed from: j */
    public int m15269j() {
        return m15276g() / 2;
    }

    /* renamed from: k */
    public int m15268k() {
        return m15275h() / 2;
    }

    /* renamed from: a */
    private void m15271a(int i, int i2) {
        byte[] bArr = this.f26260b;
        int i3 = (this.f26264f * this.f26261c) + this.f26263e;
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
            i3 += this.f26261c;
        }
    }
}
