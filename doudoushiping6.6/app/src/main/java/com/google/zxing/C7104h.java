package com.google.zxing;

/* renamed from: com.google.zxing.h */
/* loaded from: classes4.dex */
public final class C7104h extends AbstractC7100e {

    /* renamed from: a */
    private static final int f23374a = 2;

    /* renamed from: b */
    private final byte[] f23375b;

    /* renamed from: c */
    private final int f23376c;

    /* renamed from: d */
    private final int f23377d;

    /* renamed from: e */
    private final int f23378e;

    /* renamed from: f */
    private final int f23379f;

    @Override // com.google.zxing.AbstractC7100e
    /* renamed from: b */
    public boolean mo22355b() {
        return true;
    }

    public C7104h(byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        super(i5, i6);
        if (i3 + i5 > i || i4 + i6 > i2) {
            throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
        }
        this.f23375b = bArr;
        this.f23376c = i;
        this.f23377d = i2;
        this.f23378e = i3;
        this.f23379f = i4;
        if (z) {
            m46560a(i5, i6);
        }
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
        System.arraycopy(this.f23375b, ((i + this.f23379f) * this.f23376c) + this.f23378e, bArr, 0, g);
        return bArr;
    }

    @Override // com.google.zxing.AbstractC7100e
    /* renamed from: a */
    public byte[] mo22357a() {
        int g = m46565g();
        int h = m46564h();
        if (g == this.f23376c && h == this.f23377d) {
            return this.f23375b;
        }
        int i = g * h;
        byte[] bArr = new byte[i];
        int i2 = this.f23379f;
        int i3 = this.f23376c;
        int i4 = (i2 * i3) + this.f23378e;
        if (g == i3) {
            System.arraycopy(this.f23375b, i4, bArr, 0, i);
            return bArr;
        }
        for (int i5 = 0; i5 < h; i5++) {
            System.arraycopy(this.f23375b, i4, bArr, i5 * g, g);
            i4 += this.f23376c;
        }
        return bArr;
    }

    @Override // com.google.zxing.AbstractC7100e
    /* renamed from: a */
    public AbstractC7100e mo46556a(int i, int i2, int i3, int i4) {
        return new C7104h(this.f23375b, this.f23376c, this.f23377d, this.f23378e + i, this.f23379f + i2, i3, i4, false);
    }

    /* renamed from: i */
    public int[] m46559i() {
        int g = m46565g() / 2;
        int h = m46564h() / 2;
        int[] iArr = new int[g * h];
        byte[] bArr = this.f23375b;
        int i = (this.f23379f * this.f23376c) + this.f23378e;
        for (int i2 = 0; i2 < h; i2++) {
            int i3 = i2 * g;
            for (int i4 = 0; i4 < g; i4++) {
                iArr[i3 + i4] = ((bArr[(i4 << 1) + i] & 255) * 65793) | (-16777216);
            }
            i += this.f23376c << 1;
        }
        return iArr;
    }

    /* renamed from: j */
    public int m46558j() {
        return m46565g() / 2;
    }

    /* renamed from: k */
    public int m46557k() {
        return m46564h() / 2;
    }

    /* renamed from: a */
    private void m46560a(int i, int i2) {
        byte[] bArr = this.f23375b;
        int i3 = (this.f23379f * this.f23376c) + this.f23378e;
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
            i3 += this.f23376c;
        }
    }
}
