package com.google.zxing;

/* renamed from: com.google.zxing.e */
/* loaded from: classes2.dex */
public abstract class LuminanceSource {

    /* renamed from: a */
    private final int f26254a;

    /* renamed from: b */
    private final int f26255b;

    /* renamed from: a */
    public abstract byte[] mo15267a();

    /* renamed from: a */
    public abstract byte[] mo15265a(int i, byte[] bArr);

    /* renamed from: b */
    public boolean mo15264b() {
        return false;
    }

    /* renamed from: c */
    public boolean mo15280c() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public LuminanceSource(int i, int i2) {
        this.f26254a = i;
        this.f26255b = i2;
    }

    /* renamed from: g */
    public final int m15276g() {
        return this.f26254a;
    }

    /* renamed from: h */
    public final int m15275h() {
        return this.f26255b;
    }

    /* renamed from: a */
    public LuminanceSource mo15266a(int i, int i2, int i3, int i4) {
        throw new UnsupportedOperationException("This luminance source does not support cropping.");
    }

    /* renamed from: d */
    public LuminanceSource mo15279d() {
        return new InvertedLuminanceSource(this);
    }

    /* renamed from: e */
    public LuminanceSource mo15278e() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 90 degrees.");
    }

    /* renamed from: f */
    public LuminanceSource mo15277f() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 45 degrees.");
    }

    public final String toString() {
        int i = this.f26254a;
        byte[] bArr = new byte[i];
        StringBuilder sb = new StringBuilder(this.f26255b * (i + 1));
        for (int i2 = 0; i2 < this.f26255b; i2++) {
            bArr = mo15265a(i2, bArr);
            for (int i3 = 0; i3 < this.f26254a; i3++) {
                int i4 = bArr[i3] & 255;
                sb.append(i4 < 64 ? '#' : i4 < 128 ? '+' : i4 < 192 ? '.' : ' ');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
