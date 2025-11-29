package com.google.zxing;

/* renamed from: com.google.zxing.e */
/* loaded from: classes.dex */
public abstract class LuminanceSource {

    /* renamed from: a */
    private final int f24228a;

    /* renamed from: b */
    private final int f24229b;

    /* renamed from: a */
    public abstract byte[] mo12682a();

    /* renamed from: a */
    public abstract byte[] mo12680a(int i, byte[] bArr);

    /* renamed from: b */
    public boolean mo12679b() {
        return false;
    }

    /* renamed from: c */
    public boolean mo12695c() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public LuminanceSource(int i, int i2) {
        this.f24228a = i;
        this.f24229b = i2;
    }

    /* renamed from: g */
    public final int m12691g() {
        return this.f24228a;
    }

    /* renamed from: h */
    public final int m12690h() {
        return this.f24229b;
    }

    /* renamed from: a */
    public LuminanceSource mo12681a(int i, int i2, int i3, int i4) {
        throw new UnsupportedOperationException("This luminance source does not support cropping.");
    }

    /* renamed from: d */
    public LuminanceSource mo12694d() {
        return new InvertedLuminanceSource(this);
    }

    /* renamed from: e */
    public LuminanceSource mo12693e() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 90 degrees.");
    }

    /* renamed from: f */
    public LuminanceSource mo12692f() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 45 degrees.");
    }

    public final String toString() {
        int i = this.f24228a;
        byte[] bArr = new byte[i];
        StringBuilder sb = new StringBuilder(this.f24229b * (i + 1));
        for (int i2 = 0; i2 < this.f24229b; i2++) {
            bArr = mo12680a(i2, bArr);
            for (int i3 = 0; i3 < this.f24228a; i3++) {
                int i4 = bArr[i3] & 255;
                sb.append(i4 < 64 ? '#' : i4 < 128 ? '+' : i4 < 192 ? '.' : ' ');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
