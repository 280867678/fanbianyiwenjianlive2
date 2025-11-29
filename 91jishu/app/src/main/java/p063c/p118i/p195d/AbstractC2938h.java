package p063c.p118i.p195d;

/* renamed from: c.i.d.h */
/* loaded from: classes.dex */
public abstract class AbstractC2938h {

    /* renamed from: a */
    private final int f12462a;

    /* renamed from: b */
    private final int f12463b;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC2938h(int i, int i2) {
        this.f12462a = i;
        this.f12463b = i2;
    }

    /* renamed from: a */
    public final int m15756a() {
        return this.f12463b;
    }

    /* renamed from: b */
    public abstract byte[] mo15747b();

    /* renamed from: c */
    public abstract byte[] mo15746c(int i, byte[] bArr);

    /* renamed from: d */
    public final int m15755d() {
        return this.f12462a;
    }

    /* renamed from: e */
    public boolean m15754e() {
        return false;
    }

    /* renamed from: f */
    public AbstractC2938h m15753f() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 90 degrees.");
    }

    public final String toString() {
        int i = this.f12462a;
        byte[] bArr = new byte[i];
        StringBuilder sb = new StringBuilder(this.f12463b * (i + 1));
        for (int i2 = 0; i2 < this.f12463b; i2++) {
            bArr = mo15746c(i2, bArr);
            for (int i3 = 0; i3 < this.f12462a; i3++) {
                int i4 = bArr[i3] & 255;
                sb.append(i4 < 64 ? '#' : i4 < 128 ? '+' : i4 < 192 ? '.' : ' ');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
