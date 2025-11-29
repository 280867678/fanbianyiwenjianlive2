package p063c.p120j.p197d;

/* renamed from: c.j.d.h */
/* loaded from: classes.dex */
public abstract class AbstractC2962h {

    /* renamed from: a */
    private final int f12490a;

    /* renamed from: b */
    private final int f12491b;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC2962h(int i, int i2) {
        this.f12490a = i;
        this.f12491b = i2;
    }

    /* renamed from: a */
    public final int m16763a() {
        return this.f12491b;
    }

    /* renamed from: b */
    public abstract byte[] mo16754b();

    /* renamed from: c */
    public abstract byte[] mo16753c(int i, byte[] bArr);

    /* renamed from: d */
    public final int m16762d() {
        return this.f12490a;
    }

    /* renamed from: e */
    public boolean m16761e() {
        return false;
    }

    /* renamed from: f */
    public AbstractC2962h m16760f() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 90 degrees.");
    }

    public final String toString() {
        int i = this.f12490a;
        byte[] bArr = new byte[i];
        StringBuilder sb = new StringBuilder(this.f12491b * (i + 1));
        for (int i2 = 0; i2 < this.f12491b; i2++) {
            bArr = mo16753c(i2, bArr);
            for (int i3 = 0; i3 < this.f12490a; i3++) {
                int i4 = bArr[i3] & 255;
                sb.append(i4 < 64 ? '#' : i4 < 128 ? '+' : i4 < 192 ? '.' : ' ');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
