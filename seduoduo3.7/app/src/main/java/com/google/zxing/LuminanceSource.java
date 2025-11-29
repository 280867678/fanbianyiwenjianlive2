package com.google.zxing;

/* loaded from: classes2.dex */
public abstract class LuminanceSource {

    /* renamed from: a */
    public final int f28000a;

    /* renamed from: b */
    public final int f28001b;

    /* renamed from: a */
    public final int m15151a() {
        return this.f28001b;
    }

    /* renamed from: a */
    public abstract byte[] mo15148a(int i, byte[] bArr);

    /* renamed from: b */
    public abstract byte[] mo15147b();

    /* renamed from: c */
    public final int m15150c() {
        return this.f28000a;
    }

    public final String toString() {
        int i = this.f28000a;
        byte[] bArr = new byte[i];
        StringBuilder sb = new StringBuilder(this.f28001b * (i + 1));
        for (int i2 = 0; i2 < this.f28001b; i2++) {
            bArr = mo15148a(i2, bArr);
            for (int i3 = 0; i3 < this.f28000a; i3++) {
                int i4 = bArr[i3] & 255;
                sb.append(i4 < 64 ? '#' : i4 < 128 ? '+' : i4 < 192 ? '.' : ' ');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
