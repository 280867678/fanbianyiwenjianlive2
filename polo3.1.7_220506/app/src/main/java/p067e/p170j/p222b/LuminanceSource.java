package p067e.p170j.p222b;

import com.flurry.android.Constants;

/* renamed from: e.j.b.d */
/* loaded from: classes.dex */
public abstract class LuminanceSource {

    /* renamed from: a */
    public final int f16619a;

    /* renamed from: b */
    public final int f16620b;

    public LuminanceSource(int i, int i2) {
        this.f16619a = i;
        this.f16620b = i2;
    }

    /* renamed from: a */
    public final int m5926a() {
        return this.f16620b;
    }

    /* renamed from: a */
    public abstract byte[] mo5918a(int i, byte[] bArr);

    /* renamed from: b */
    public abstract byte[] mo5917b();

    /* renamed from: c */
    public final int m5925c() {
        return this.f16619a;
    }

    /* renamed from: d */
    public boolean m5924d() {
        return false;
    }

    /* renamed from: e */
    public LuminanceSource m5923e() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 90 degrees.");
    }

    public final String toString() {
        int i = this.f16619a;
        byte[] bArr = new byte[i];
        StringBuilder sb = new StringBuilder(this.f16620b * (i + 1));
        for (int i2 = 0; i2 < this.f16620b; i2++) {
            bArr = mo5918a(i2, bArr);
            for (int i3 = 0; i3 < this.f16619a; i3++) {
                int i4 = bArr[i3] & Constants.UNKNOWN;
                sb.append(i4 < 64 ? '#' : i4 < 128 ? '+' : i4 < 192 ? '.' : ' ');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
