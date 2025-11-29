package com.google.zxing;

/* compiled from: LuminanceSource.java */
/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a  reason: collision with root package name */
    private final int f7407a;

    /* renamed from: b  reason: collision with root package name */
    private final int f7408b;

    /* JADX INFO: Access modifiers changed from: protected */
    public e(int i, int i2) {
        this.f7407a = i;
        this.f7408b = i2;
    }

    public final int a() {
        return this.f7408b;
    }

    public abstract byte[] a(int i, byte[] bArr);

    public abstract byte[] b();

    public final int c() {
        return this.f7407a;
    }

    public e d() {
        return new d(this);
    }

    public boolean e() {
        return false;
    }

    public boolean f() {
        return false;
    }

    public e g() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 90 degrees.");
    }

    public e h() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 45 degrees.");
    }

    public final String toString() {
        int i = this.f7407a;
        byte[] bArr = new byte[i];
        StringBuilder sb = new StringBuilder(this.f7408b * (i + 1));
        for (int i2 = 0; i2 < this.f7408b; i2++) {
            bArr = a(i2, bArr);
            for (int i3 = 0; i3 < this.f7407a; i3++) {
                int i4 = bArr[i3] & 255;
                sb.append(i4 < 64 ? '#' : i4 < 128 ? '+' : i4 < 192 ? '.' : ' ');
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    public e a(int i, int i2, int i3, int i4) {
        throw new UnsupportedOperationException("This luminance source does not support cropping.");
    }
}
