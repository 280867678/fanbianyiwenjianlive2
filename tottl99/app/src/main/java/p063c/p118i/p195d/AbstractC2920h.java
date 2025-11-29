package p063c.p118i.p195d;

/* renamed from: c.i.d.h */
/* loaded from: classes.dex */
public abstract class AbstractC2920h {

    /* renamed from: a */
    private final int f12456a;

    /* renamed from: b */
    private final int f12457b;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC2920h(int i, int i2) {
        this.f12456a = i;
        this.f12457b = i2;
    }

    /* renamed from: a */
    public final int mo10129a() {
        return this.f12457b;
    }

    /* renamed from: b */
    public abstract byte[] mo10130b();

    /* renamed from: c */
    public abstract byte[] mo10131c(int i, byte[] bArr);

    /* renamed from: d */
    public final int mo10132d() {
        return this.f12456a;
    }

    /* renamed from: e */
    public boolean mo10133e() {
        return false;
    }

    /* renamed from: f */
    public AbstractC2920h mo10134f() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 90 degrees.");
    }

    public final String toString() {
        int i = this.f12456a;
        byte[] bArr = new byte[i];
        StringBuilder sb = new StringBuilder(this.f12457b * (i + 1));
        for (int i2 = 0; i2 < this.f12457b; i2++) {
            bArr = mo10131c(i2, bArr);
            for (int i3 = 0; i3 < this.f12456a; i3++) {
                int i4 = bArr[i3] & 255;
                sb.append(i4 < 64 ? '#' : i4 < 128 ? '+' : i4 < 192 ? '.' : ' ');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
