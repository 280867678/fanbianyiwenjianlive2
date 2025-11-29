package p063c.p118i.p195d;

/* renamed from: c.i.d.k */
/* loaded from: classes.dex */
public final class C2941k extends AbstractC2938h {

    /* renamed from: c */
    private final byte[] f12467c;

    /* renamed from: d */
    private final int f12468d;

    /* renamed from: e */
    private final int f12469e;

    /* renamed from: f */
    private final int f12470f;

    /* renamed from: g */
    private final int f12471g;

    public C2941k(byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        super(i5, i6);
        if (i3 + i5 > i || i4 + i6 > i2) {
            throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
        }
        this.f12467c = bArr;
        this.f12468d = i;
        this.f12469e = i2;
        this.f12470f = i3;
        this.f12471g = i4;
        if (!z) {
            return;
        }
        m15748g(i5, i6);
    }

    /* renamed from: g */
    private void m15748g(int i, int i2) {
        byte[] bArr = this.f12467c;
        int i3 = (this.f12471g * this.f12468d) + this.f12470f;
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
            i3 += this.f12468d;
        }
    }

    @Override // p063c.p118i.p195d.AbstractC2938h
    /* renamed from: b */
    public byte[] mo15747b() {
        int m15755d = m15755d();
        int m15756a = m15756a();
        int i = this.f12468d;
        if (m15755d == i && m15756a == this.f12469e) {
            return this.f12467c;
        }
        int i2 = m15755d * m15756a;
        byte[] bArr = new byte[i2];
        int i3 = (this.f12471g * i) + this.f12470f;
        if (m15755d == i) {
            System.arraycopy(this.f12467c, i3, bArr, 0, i2);
            return bArr;
        }
        for (int i4 = 0; i4 < m15756a; i4++) {
            System.arraycopy(this.f12467c, i3, bArr, i4 * m15755d, m15755d);
            i3 += this.f12468d;
        }
        return bArr;
    }

    @Override // p063c.p118i.p195d.AbstractC2938h
    /* renamed from: c */
    public byte[] mo15746c(int i, byte[] bArr) {
        if (i < 0 || i >= m15756a()) {
            throw new IllegalArgumentException("Requested row is outside the image: ".concat(String.valueOf(i)));
        }
        int m15755d = m15755d();
        if (bArr == null || bArr.length < m15755d) {
            bArr = new byte[m15755d];
        }
        System.arraycopy(this.f12467c, ((i + this.f12471g) * this.f12468d) + this.f12470f, bArr, 0, m15755d);
        return bArr;
    }
}
