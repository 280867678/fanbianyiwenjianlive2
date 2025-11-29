package com.google.zxing;

/* renamed from: com.google.zxing.e */
/* loaded from: classes4.dex */
public abstract class AbstractC7100e {

    /* renamed from: a */
    private final int f23368a;

    /* renamed from: b */
    private final int f23369b;

    /* renamed from: a */
    public abstract byte[] mo22357a();

    /* renamed from: a */
    public abstract byte[] mo22356a(int i, byte[] bArr);

    /* renamed from: b */
    public boolean mo22355b() {
        return false;
    }

    /* renamed from: c */
    public boolean mo46569c() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC7100e(int i, int i2) {
        this.f23368a = i;
        this.f23369b = i2;
    }

    /* renamed from: g */
    public final int m46565g() {
        return this.f23368a;
    }

    /* renamed from: h */
    public final int m46564h() {
        return this.f23369b;
    }

    /* renamed from: a */
    public AbstractC7100e mo46556a(int i, int i2, int i3, int i4) {
        throw new UnsupportedOperationException("This luminance source does not support cropping.");
    }

    /* renamed from: d */
    public AbstractC7100e mo46568d() {
        return new C7075d(this);
    }

    /* renamed from: e */
    public AbstractC7100e mo46567e() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 90 degrees.");
    }

    /* renamed from: f */
    public AbstractC7100e mo46566f() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 45 degrees.");
    }

    public final String toString() {
        int i = this.f23368a;
        byte[] bArr = new byte[i];
        StringBuilder sb = new StringBuilder(this.f23369b * (i + 1));
        for (int i2 = 0; i2 < this.f23369b; i2++) {
            bArr = mo22356a(i2, bArr);
            for (int i3 = 0; i3 < this.f23368a; i3++) {
                int i4 = bArr[i3] & 255;
                sb.append(i4 < 64 ? '#' : i4 < 128 ? '+' : i4 < 192 ? '.' : ' ');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
