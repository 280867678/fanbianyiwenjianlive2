package p063c.p118i.p195d;

/* renamed from: c.i.d.k */
/* loaded from: classes.dex */
public final class C2923k extends AbstractC2920h {

    /* renamed from: c */
    private final byte[] f12461c;

    /* renamed from: d */
    private final int f12462d;

    /* renamed from: e */
    private final int f12463e;

    /* renamed from: f */
    private final int f12464f;

    /* renamed from: g */
    private final int f12465g;

    public C2923k(byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        super(i5, i6);
        if (i3 + i5 > i || i4 + i6 > i2) {
            throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
        }
        this.f12461c = bArr;
        this.f12462d = i;
        this.f12463e = i2;
        this.f12464f = i3;
        this.f12465g = i4;
        if (!z) {
            return;
        }
        m13964g(i5, i6);
    }

    /* renamed from: g */
    private void m13964g(int i, int i2) {
        byte[] bArr = this.f12461c;
        int i3 = (this.f12465g * this.f12462d) + this.f12464f;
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
            i3 += this.f12462d;
        }
    }

    @Override // p063c.p118i.p195d.AbstractC2920h
    /* renamed from: b */
    public byte[] mo10130b() {
        int mo10132d = mo10132d();
        int mo10129a = mo10129a();
        int i = this.f12462d;
        if (mo10132d == i && mo10129a == this.f12463e) {
            return this.f12461c;
        }
        int i2 = mo10132d * mo10129a;
        byte[] bArr = new byte[i2];
        int i3 = (this.f12465g * i) + this.f12464f;
        if (mo10132d == i) {
            System.arraycopy(this.f12461c, i3, bArr, 0, i2);
            return bArr;
        }
        for (int i4 = 0; i4 < mo10129a; i4++) {
            System.arraycopy(this.f12461c, i3, bArr, i4 * mo10132d, mo10132d);
            i3 += this.f12462d;
        }
        return bArr;
    }

    @Override // p063c.p118i.p195d.AbstractC2920h
    /* renamed from: c */
    public byte[] mo10131c(int i, byte[] bArr) {
        if (i < 0 || i >= mo10129a()) {
            throw new IllegalArgumentException("Requested row is outside the image: ".concat(String.valueOf(i)));
        }
        int mo10132d = mo10132d();
        if (bArr == null || bArr.length < mo10132d) {
            bArr = new byte[mo10132d];
        }
        System.arraycopy(this.f12461c, ((i + this.f12465g) * this.f12462d) + this.f12464f, bArr, 0, mo10132d);
        return bArr;
    }
}
