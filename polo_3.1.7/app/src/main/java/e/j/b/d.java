package e.j.b;

import com.flurry.android.Constants;

/* compiled from: LuminanceSource.java */
/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a  reason: collision with root package name */
    public final int f10997a;

    /* renamed from: b  reason: collision with root package name */
    public final int f10998b;

    public d(int i2, int i3) {
        this.f10997a = i2;
        this.f10998b = i3;
    }

    public final int a() {
        return this.f10998b;
    }

    public abstract byte[] a(int i2, byte[] bArr);

    public abstract byte[] b();

    public final int c() {
        return this.f10997a;
    }

    public boolean d() {
        return false;
    }

    public d e() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 90 degrees.");
    }

    public final String toString() {
        int i2 = this.f10997a;
        byte[] bArr = new byte[i2];
        StringBuilder sb = new StringBuilder(this.f10998b * (i2 + 1));
        for (int i3 = 0; i3 < this.f10998b; i3++) {
            bArr = a(i3, bArr);
            for (int i4 = 0; i4 < this.f10997a; i4++) {
                int i5 = bArr[i4] & Constants.UNKNOWN;
                sb.append(i5 < 64 ? '#' : i5 < 128 ? '+' : i5 < 192 ? '.' : ' ');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
