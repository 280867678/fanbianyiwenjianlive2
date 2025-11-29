package e.j.b.t.g;

/* compiled from: BarcodeRow.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f11309a;

    /* renamed from: b  reason: collision with root package name */
    public int f11310b = 0;

    public b(int i2) {
        this.f11309a = new byte[i2];
    }

    public final void a(int i2, boolean z) {
        this.f11309a[i2] = z ? (byte) 1 : (byte) 0;
    }

    public void a(boolean z, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = this.f11310b;
            this.f11310b = i4 + 1;
            a(i4, z);
        }
    }

    public byte[] a(int i2) {
        byte[] bArr = new byte[this.f11309a.length * i2];
        for (int i3 = 0; i3 < bArr.length; i3++) {
            bArr[i3] = this.f11309a[i3 / i2];
        }
        return bArr;
    }
}
