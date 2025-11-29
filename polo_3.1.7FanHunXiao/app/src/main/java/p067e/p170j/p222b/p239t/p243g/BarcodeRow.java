package p067e.p170j.p222b.p239t.p243g;

/* renamed from: e.j.b.t.g.b */
/* loaded from: classes.dex */
public final class BarcodeRow {

    /* renamed from: a */
    public final byte[] f16953a;

    /* renamed from: b */
    public int f16954b = 0;

    public BarcodeRow(int i) {
        this.f16953a = new byte[i];
    }

    /* renamed from: a */
    public final void m5308a(int i, boolean z) {
        this.f16953a[i] = z ? (byte) 1 : (byte) 0;
    }

    /* renamed from: a */
    public void m5307a(boolean z, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.f16954b;
            this.f16954b = i3 + 1;
            m5308a(i3, z);
        }
    }

    /* renamed from: a */
    public byte[] m5309a(int i) {
        byte[] bArr = new byte[this.f16953a.length * i];
        for (int i2 = 0; i2 < bArr.length; i2++) {
            bArr[i2] = this.f16953a[i2 / i];
        }
        return bArr;
    }
}
