package com.google.zxing;

import androidx.core.view.ViewCompat;

/* renamed from: com.google.zxing.h */
/* loaded from: classes.dex */
public final class PlanarYUVLuminanceSource extends LuminanceSource {

    /* renamed from: a */
    private static final int f24233a = 2;

    /* renamed from: b */
    private final byte[] f24234b;

    /* renamed from: c */
    private final int f24235c;

    /* renamed from: d */
    private final int f24236d;

    /* renamed from: e */
    private final int f24237e;

    /* renamed from: f */
    private final int f24238f;

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: b */
    public boolean mo12679b() {
        return true;
    }

    public PlanarYUVLuminanceSource(byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        super(i5, i6);
        if (i3 + i5 > i || i4 + i6 > i2) {
            throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
        }
        this.f24234b = bArr;
        this.f24235c = i;
        this.f24236d = i2;
        this.f24237e = i3;
        this.f24238f = i4;
        if (z) {
            m12686a(i5, i6);
        }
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
        System.arraycopy(this.f24234b, ((i + this.f24238f) * this.f24235c) + this.f24237e, bArr, 0, g);
        return bArr;
    }

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: a */
    public byte[] mo12682a() {
        int g = m12691g();
        int h = m12690h();
        if (g == this.f24235c && h == this.f24236d) {
            return this.f24234b;
        }
        int i = g * h;
        byte[] bArr = new byte[i];
        int i2 = this.f24238f;
        int i3 = this.f24235c;
        int i4 = (i2 * i3) + this.f24237e;
        if (g == i3) {
            System.arraycopy(this.f24234b, i4, bArr, 0, i);
            return bArr;
        }
        for (int i5 = 0; i5 < h; i5++) {
            System.arraycopy(this.f24234b, i4, bArr, i5 * g, g);
            i4 += this.f24235c;
        }
        return bArr;
    }

    @Override // com.google.zxing.LuminanceSource
    /* renamed from: a */
    public LuminanceSource mo12681a(int i, int i2, int i3, int i4) {
        return new PlanarYUVLuminanceSource(this.f24234b, this.f24235c, this.f24236d, this.f24237e + i, this.f24238f + i2, i3, i4, false);
    }

    /* renamed from: i */
    public int[] m12685i() {
        int g = m12691g() / 2;
        int h = m12690h() / 2;
        int[] iArr = new int[g * h];
        byte[] bArr = this.f24234b;
        int i = (this.f24238f * this.f24235c) + this.f24237e;
        for (int i2 = 0; i2 < h; i2++) {
            int i3 = i2 * g;
            for (int i4 = 0; i4 < g; i4++) {
                iArr[i3 + i4] = ((bArr[(i4 << 1) + i] & 255) * 65793) | ViewCompat.f3799s;
            }
            i += this.f24235c << 1;
        }
        return iArr;
    }

    /* renamed from: j */
    public int m12684j() {
        return m12691g() / 2;
    }

    /* renamed from: k */
    public int m12683k() {
        return m12690h() / 2;
    }

    /* renamed from: a */
    private void m12686a(int i, int i2) {
        byte[] bArr = this.f24234b;
        int i3 = (this.f24238f * this.f24235c) + this.f24237e;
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
            i3 += this.f24235c;
        }
    }
}
