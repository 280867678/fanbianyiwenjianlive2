package p063c.p118i.p195d;

/* renamed from: c.i.d.l */
/* loaded from: classes.dex */
public final class C2924l extends AbstractC2920h {

    /* renamed from: c */
    private final byte[] f12466c;

    /* renamed from: d */
    private final int f12467d;

    /* renamed from: e */
    private final int f12468e;

    /* renamed from: f */
    private final int f12469f = 0;

    /* renamed from: g */
    private final int f12470g = 0;

    public C2924l(int i, int i2, int[] iArr) {
        super(i, i2);
        this.f12467d = i;
        this.f12468e = i2;
        int i3 = i * i2;
        this.f12466c = new byte[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = iArr[i4];
            this.f12466c[i4] = (byte) (((((i5 >> 16) & 255) + ((i5 >> 7) & 510)) + (i5 & 255)) / 4);
        }
    }

    @Override // p063c.p118i.p195d.AbstractC2920h
    /* renamed from: b */
    public byte[] mo10130b() {
        int mo10132d = mo10132d();
        int mo10129a = mo10129a();
        int i = this.f12467d;
        if (mo10132d == i && mo10129a == this.f12468e) {
            return this.f12466c;
        }
        int i2 = mo10132d * mo10129a;
        byte[] bArr = new byte[i2];
        int i3 = (this.f12470g * i) + this.f12469f;
        if (mo10132d == i) {
            System.arraycopy(this.f12466c, i3, bArr, 0, i2);
            return bArr;
        }
        for (int i4 = 0; i4 < mo10129a; i4++) {
            System.arraycopy(this.f12466c, i3, bArr, i4 * mo10132d, mo10132d);
            i3 += this.f12467d;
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
        System.arraycopy(this.f12466c, ((i + this.f12470g) * this.f12467d) + this.f12469f, bArr, 0, mo10132d);
        return bArr;
    }
}
