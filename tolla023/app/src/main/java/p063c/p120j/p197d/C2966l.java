package p063c.p120j.p197d;

/* renamed from: c.j.d.l */
/* loaded from: classes.dex */
public final class C2966l extends AbstractC2962h {

    /* renamed from: c */
    private final byte[] f12500c;

    /* renamed from: d */
    private final int f12501d;

    /* renamed from: e */
    private final int f12502e;

    /* renamed from: f */
    private final int f12503f = 0;

    /* renamed from: g */
    private final int f12504g = 0;

    public C2966l(int i, int i2, int[] iArr) {
        super(i, i2);
        this.f12501d = i;
        this.f12502e = i2;
        int i3 = i * i2;
        this.f12500c = new byte[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = iArr[i4];
            this.f12500c[i4] = (byte) (((((i5 >> 16) & 255) + ((i5 >> 7) & 510)) + (i5 & 255)) / 4);
        }
    }

    @Override // p063c.p120j.p197d.AbstractC2962h
    /* renamed from: b */
    public byte[] mo16754b() {
        int m16762d = m16762d();
        int m16763a = m16763a();
        int i = this.f12501d;
        if (m16762d == i && m16763a == this.f12502e) {
            return this.f12500c;
        }
        int i2 = m16762d * m16763a;
        byte[] bArr = new byte[i2];
        int i3 = (this.f12504g * i) + this.f12503f;
        if (m16762d == i) {
            System.arraycopy(this.f12500c, i3, bArr, 0, i2);
            return bArr;
        }
        for (int i4 = 0; i4 < m16763a; i4++) {
            System.arraycopy(this.f12500c, i3, bArr, i4 * m16762d, m16762d);
            i3 += this.f12501d;
        }
        return bArr;
    }

    @Override // p063c.p120j.p197d.AbstractC2962h
    /* renamed from: c */
    public byte[] mo16753c(int i, byte[] bArr) {
        if (i < 0 || i >= m16763a()) {
            throw new IllegalArgumentException("Requested row is outside the image: ".concat(String.valueOf(i)));
        }
        int m16762d = m16762d();
        if (bArr == null || bArr.length < m16762d) {
            bArr = new byte[m16762d];
        }
        System.arraycopy(this.f12500c, ((i + this.f12504g) * this.f12501d) + this.f12503f, bArr, 0, m16762d);
        return bArr;
    }
}
