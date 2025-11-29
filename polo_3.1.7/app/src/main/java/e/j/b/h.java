package e.j.b;

import com.tencent.smtt.sdk.TbsListener;

/* compiled from: RGBLuminanceSource.java */
/* loaded from: classes.dex */
public final class h extends d {

    /* renamed from: c  reason: collision with root package name */
    public final byte[] f11007c;

    /* renamed from: d  reason: collision with root package name */
    public final int f11008d;

    /* renamed from: e  reason: collision with root package name */
    public final int f11009e;

    /* renamed from: f  reason: collision with root package name */
    public final int f11010f = 0;

    /* renamed from: g  reason: collision with root package name */
    public final int f11011g = 0;

    public h(int i2, int i3, int[] iArr) {
        super(i2, i3);
        this.f11008d = i2;
        this.f11009e = i3;
        int i4 = i2 * i3;
        this.f11007c = new byte[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            int i6 = iArr[i5];
            this.f11007c[i5] = (byte) (((((i6 >> 16) & 255) + ((i6 >> 7) & TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_MINIQBSUCCESS)) + (i6 & 255)) / 4);
        }
    }

    @Override // e.j.b.d
    public byte[] a(int i2, byte[] bArr) {
        if (i2 < 0 || i2 >= a()) {
            throw new IllegalArgumentException("Requested row is outside the image: ".concat(String.valueOf(i2)));
        }
        int c2 = c();
        if (bArr == null || bArr.length < c2) {
            bArr = new byte[c2];
        }
        System.arraycopy(this.f11007c, ((i2 + this.f11011g) * this.f11008d) + this.f11010f, bArr, 0, c2);
        return bArr;
    }

    @Override // e.j.b.d
    public byte[] b() {
        int c2 = c();
        int a2 = a();
        if (c2 == this.f11008d && a2 == this.f11009e) {
            return this.f11007c;
        }
        int i2 = c2 * a2;
        byte[] bArr = new byte[i2];
        int i3 = this.f11011g;
        int i4 = this.f11008d;
        int i5 = (i3 * i4) + this.f11010f;
        if (c2 == i4) {
            System.arraycopy(this.f11007c, i5, bArr, 0, i2);
            return bArr;
        }
        for (int i6 = 0; i6 < a2; i6++) {
            System.arraycopy(this.f11007c, i5, bArr, i6 * c2, c2);
            i5 += this.f11008d;
        }
        return bArr;
    }
}
