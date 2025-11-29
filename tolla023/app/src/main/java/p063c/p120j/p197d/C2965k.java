package p063c.p120j.p197d;

/* renamed from: c.j.d.k */
/* loaded from: classes.dex */
public final class C2965k extends AbstractC2962h {

    /* renamed from: c */
    private final byte[] f12495c;

    /* renamed from: d */
    private final int f12496d;

    /* renamed from: e */
    private final int f12497e;

    /* renamed from: f */
    private final int f12498f;

    /* renamed from: g */
    private final int f12499g;

    public C2965k(byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        super(i5, i6);
        if (i3 + i5 > i || i4 + i6 > i2) {
            throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
        }
        this.f12495c = bArr;
        this.f12496d = i;
        this.f12497e = i2;
        this.f12498f = i3;
        this.f12499g = i4;
        if (!z) {
            return;
        }
        m16755g(i5, i6);
    }

    /* renamed from: g */
    private void m16755g(int i, int i2) {
        byte[] bArr = this.f12495c;
        int i3 = (this.f12499g * this.f12496d) + this.f12498f;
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
            i3 += this.f12496d;
        }
    }

    @Override // p063c.p120j.p197d.AbstractC2962h
    /* renamed from: b */
    public byte[] mo16754b() {
        int m16762d = m16762d();
        int m16763a = m16763a();
        int i = this.f12496d;
        if (m16762d == i && m16763a == this.f12497e) {
            return this.f12495c;
        }
        int i2 = m16762d * m16763a;
        byte[] bArr = new byte[i2];
        int i3 = (this.f12499g * i) + this.f12498f;
        if (m16762d == i) {
            System.arraycopy(this.f12495c, i3, bArr, 0, i2);
            return bArr;
        }
        for (int i4 = 0; i4 < m16763a; i4++) {
            System.arraycopy(this.f12495c, i3, bArr, i4 * m16762d, m16762d);
            i3 += this.f12496d;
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
        System.arraycopy(this.f12495c, ((i + this.f12499g) * this.f12496d) + this.f12498f, bArr, 0, m16762d);
        return bArr;
    }
}
