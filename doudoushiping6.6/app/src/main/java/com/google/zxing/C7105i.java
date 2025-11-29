package com.google.zxing;

import com.tencent.smtt.sdk.TbsListener;

/* renamed from: com.google.zxing.i */
/* loaded from: classes4.dex */
public final class C7105i extends AbstractC7100e {

    /* renamed from: a */
    private final byte[] f23380a;

    /* renamed from: b */
    private final int f23381b;

    /* renamed from: c */
    private final int f23382c;

    /* renamed from: d */
    private final int f23383d;

    /* renamed from: e */
    private final int f23384e;

    @Override // com.google.zxing.AbstractC7100e
    /* renamed from: b */
    public boolean mo22355b() {
        return true;
    }

    public C7105i(int i, int i2, int[] iArr) {
        super(i, i2);
        this.f23381b = i;
        this.f23382c = i2;
        this.f23383d = 0;
        this.f23384e = 0;
        int i3 = i * i2;
        this.f23380a = new byte[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = iArr[i4];
            this.f23380a[i4] = (byte) (((((i5 >> 16) & 255) + ((i5 >> 7) & TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_MINIQBSUCCESS)) + (i5 & 255)) / 4);
        }
    }

    private C7105i(byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6) {
        super(i5, i6);
        if (i5 + i3 > i || i6 + i4 > i2) {
            throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
        }
        this.f23380a = bArr;
        this.f23381b = i;
        this.f23382c = i2;
        this.f23383d = i3;
        this.f23384e = i4;
    }

    @Override // com.google.zxing.AbstractC7100e
    /* renamed from: a */
    public byte[] mo22356a(int i, byte[] bArr) {
        if (i < 0 || i >= m46564h()) {
            throw new IllegalArgumentException("Requested row is outside the image: ".concat(String.valueOf(i)));
        }
        int g = m46565g();
        if (bArr == null || bArr.length < g) {
            bArr = new byte[g];
        }
        System.arraycopy(this.f23380a, ((i + this.f23384e) * this.f23381b) + this.f23383d, bArr, 0, g);
        return bArr;
    }

    @Override // com.google.zxing.AbstractC7100e
    /* renamed from: a */
    public byte[] mo22357a() {
        int g = m46565g();
        int h = m46564h();
        if (g == this.f23381b && h == this.f23382c) {
            return this.f23380a;
        }
        int i = g * h;
        byte[] bArr = new byte[i];
        int i2 = this.f23384e;
        int i3 = this.f23381b;
        int i4 = (i2 * i3) + this.f23383d;
        if (g == i3) {
            System.arraycopy(this.f23380a, i4, bArr, 0, i);
            return bArr;
        }
        for (int i5 = 0; i5 < h; i5++) {
            System.arraycopy(this.f23380a, i4, bArr, i5 * g, g);
            i4 += this.f23381b;
        }
        return bArr;
    }

    @Override // com.google.zxing.AbstractC7100e
    /* renamed from: a */
    public AbstractC7100e mo46556a(int i, int i2, int i3, int i4) {
        return new C7105i(this.f23380a, this.f23381b, this.f23382c, this.f23383d + i, this.f23384e + i2, i3, i4);
    }
}
