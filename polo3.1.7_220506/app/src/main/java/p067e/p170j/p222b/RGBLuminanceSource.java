package p067e.p170j.p222b;

import com.tencent.smtt.sdk.TbsListener;

/* renamed from: e.j.b.h */
/* loaded from: classes.dex */
public final class RGBLuminanceSource extends LuminanceSource {

    /* renamed from: c */
    public final byte[] f16629c;

    /* renamed from: d */
    public final int f16630d;

    /* renamed from: e */
    public final int f16631e;

    /* renamed from: f */
    public final int f16632f = 0;

    /* renamed from: g */
    public final int f16633g = 0;

    public RGBLuminanceSource(int i, int i2, int[] iArr) {
        super(i, i2);
        this.f16630d = i;
        this.f16631e = i2;
        int i3 = i * i2;
        this.f16629c = new byte[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = iArr[i4];
            this.f16629c[i4] = (byte) (((((i5 >> 16) & 255) + ((i5 >> 7) & TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_MINIQBSUCCESS)) + (i5 & 255)) / 4);
        }
    }

    @Override // p067e.p170j.p222b.LuminanceSource
    /* renamed from: a */
    public byte[] mo5918a(int i, byte[] bArr) {
        if (i < 0 || i >= m5926a()) {
            throw new IllegalArgumentException("Requested row is outside the image: ".concat(String.valueOf(i)));
        }
        int c = m5925c();
        if (bArr == null || bArr.length < c) {
            bArr = new byte[c];
        }
        System.arraycopy(this.f16629c, ((i + this.f16633g) * this.f16630d) + this.f16632f, bArr, 0, c);
        return bArr;
    }

    @Override // p067e.p170j.p222b.LuminanceSource
    /* renamed from: b */
    public byte[] mo5917b() {
        int c = m5925c();
        int a = m5926a();
        if (c == this.f16630d && a == this.f16631e) {
            return this.f16629c;
        }
        int i = c * a;
        byte[] bArr = new byte[i];
        int i2 = this.f16633g;
        int i3 = this.f16630d;
        int i4 = (i2 * i3) + this.f16632f;
        if (c == i3) {
            System.arraycopy(this.f16629c, i4, bArr, 0, i);
            return bArr;
        }
        for (int i5 = 0; i5 < a; i5++) {
            System.arraycopy(this.f16629c, i4, bArr, i5 * c, c);
            i4 += this.f16630d;
        }
        return bArr;
    }
}
