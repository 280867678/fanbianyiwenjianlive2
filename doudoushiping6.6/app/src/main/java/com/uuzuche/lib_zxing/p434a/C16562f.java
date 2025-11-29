package com.uuzuche.lib_zxing.p434a;

import android.graphics.Bitmap;
import com.google.zxing.AbstractC7100e;

/* renamed from: com.uuzuche.lib_zxing.a.f */
/* loaded from: classes5.dex */
public final class C16562f extends AbstractC7100e {

    /* renamed from: a */
    private final byte[] f52016a;

    /* renamed from: b */
    private final int f52017b;

    /* renamed from: c */
    private final int f52018c;

    /* renamed from: d */
    private final int f52019d;

    /* renamed from: e */
    private final int f52020e;

    @Override // com.google.zxing.AbstractC7100e
    /* renamed from: b */
    public boolean mo22355b() {
        return true;
    }

    public C16562f(byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6) {
        super(i5, i6);
        if (i5 + i3 > i || i6 + i4 > i2) {
            throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
        }
        this.f52016a = bArr;
        this.f52017b = i;
        this.f52018c = i2;
        this.f52019d = i3;
        this.f52020e = i4;
    }

    @Override // com.google.zxing.AbstractC7100e
    /* renamed from: a */
    public byte[] mo22356a(int i, byte[] bArr) {
        if (i < 0 || i >= m46564h()) {
            throw new IllegalArgumentException("Requested row is outside the image: " + i);
        }
        int g = m46565g();
        if (bArr == null || bArr.length < g) {
            bArr = new byte[g];
        }
        System.arraycopy(this.f52016a, ((i + this.f52020e) * this.f52017b) + this.f52019d, bArr, 0, g);
        return bArr;
    }

    @Override // com.google.zxing.AbstractC7100e
    /* renamed from: a */
    public byte[] mo22357a() {
        int g = m46565g();
        int h = m46564h();
        if (g == this.f52017b && h == this.f52018c) {
            return this.f52016a;
        }
        int i = g * h;
        byte[] bArr = new byte[i];
        int i2 = this.f52020e;
        int i3 = this.f52017b;
        int i4 = (i2 * i3) + this.f52019d;
        if (g == i3) {
            System.arraycopy(this.f52016a, i4, bArr, 0, i);
            return bArr;
        }
        byte[] bArr2 = this.f52016a;
        for (int i5 = 0; i5 < h; i5++) {
            System.arraycopy(bArr2, i4, bArr, i5 * g, g);
            i4 += this.f52017b;
        }
        return bArr;
    }

    /* renamed from: i */
    public int m22354i() {
        return this.f52017b;
    }

    /* renamed from: j */
    public int m22353j() {
        return this.f52018c;
    }

    /* renamed from: k */
    public Bitmap m22352k() {
        int g = m46565g();
        int h = m46564h();
        int[] iArr = new int[g * h];
        byte[] bArr = this.f52016a;
        int i = (this.f52020e * this.f52017b) + this.f52019d;
        for (int i2 = 0; i2 < h; i2++) {
            int i3 = i2 * g;
            for (int i4 = 0; i4 < g; i4++) {
                iArr[i3 + i4] = ((bArr[i + i4] & 255) * 65793) | (-16777216);
            }
            i += this.f52017b;
        }
        Bitmap createBitmap = Bitmap.createBitmap(g, h, Bitmap.Config.ARGB_8888);
        createBitmap.setPixels(iArr, 0, g, 0, 0, g, h);
        return createBitmap;
    }
}
