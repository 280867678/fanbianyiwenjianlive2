package p067e.p170j.p222b.p239t.p243g;

import java.lang.reflect.Array;

/* renamed from: e.j.b.t.g.a */
/* loaded from: classes.dex */
public final class BarcodeMatrix {

    /* renamed from: a */
    public final BarcodeRow[] f16949a;

    /* renamed from: b */
    public int f16950b;

    /* renamed from: c */
    public final int f16951c;

    /* renamed from: d */
    public final int f16952d;

    public BarcodeMatrix(int i, int i2) {
        this.f16949a = new BarcodeRow[i];
        int length = this.f16949a.length;
        for (int i3 = 0; i3 < length; i3++) {
            this.f16949a[i3] = new BarcodeRow(((i2 + 4) * 17) + 1);
        }
        this.f16952d = i2 * 17;
        this.f16951c = i;
        this.f16950b = -1;
    }

    /* renamed from: a */
    public BarcodeRow m5312a() {
        return this.f16949a[this.f16950b];
    }

    /* renamed from: b */
    public void m5310b() {
        this.f16950b++;
    }

    /* renamed from: a */
    public byte[][] m5311a(int i, int i2) {
        byte[][] bArr = (byte[][]) Array.newInstance(byte.class, this.f16951c * i2, this.f16952d * i);
        int i3 = this.f16951c * i2;
        for (int i4 = 0; i4 < i3; i4++) {
            bArr[(i3 - i4) - 1] = this.f16949a[i4 / i2].m5309a(i);
        }
        return bArr;
    }
}
