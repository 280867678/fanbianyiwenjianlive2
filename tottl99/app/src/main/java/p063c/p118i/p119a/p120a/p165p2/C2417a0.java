package p063c.p118i.p119a.p120a.p165p2;

import java.nio.charset.Charset;

/* renamed from: c.i.a.a.p2.a0 */
/* loaded from: classes.dex */
public final class C2417a0 {

    /* renamed from: a */
    public byte[] f10391a;

    /* renamed from: b */
    private int f10392b;

    /* renamed from: c */
    private int f10393c;

    /* renamed from: d */
    private int f10394d;

    public C2417a0() {
        this.f10391a = C2458p0.f10471f;
    }

    public C2417a0(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public C2417a0(byte[] bArr, int i) {
        this.f10391a = bArr;
        this.f10394d = i;
    }

    /* renamed from: a */
    private void m11683a() {
        int i;
        int i2 = this.f10392b;
        C2427f.m11767f(i2 >= 0 && (i2 < (i = this.f10394d) || (i2 == i && this.f10393c == 0)));
    }

    /* renamed from: b */
    public int mo8831b() {
        return ((this.f10394d - this.f10392b) * 8) - this.f10393c;
    }

    /* renamed from: c */
    public void mo8832c() {
        if (this.f10393c == 0) {
            return;
        }
        this.f10393c = 0;
        this.f10392b++;
        m11683a();
    }

    /* renamed from: d */
    public int mo8833d() {
        C2427f.m11767f(this.f10393c == 0);
        return this.f10392b;
    }

    /* renamed from: e */
    public int mo8834e() {
        return (this.f10392b * 8) + this.f10393c;
    }

    /* renamed from: f */
    public void mo8835f(int i, int i2) {
        if (i2 < 32) {
            i &= (1 << i2) - 1;
        }
        int min = Math.min(8 - this.f10393c, i2);
        int i3 = this.f10393c;
        int i4 = (8 - i3) - min;
        byte[] bArr = this.f10391a;
        int i5 = this.f10392b;
        bArr[i5] = (byte) (((65280 >> i3) | ((1 << i4) - 1)) & bArr[i5]);
        int i6 = i2 - min;
        bArr[i5] = (byte) (((i >>> i6) << i4) | bArr[i5]);
        int i7 = i5 + 1;
        while (i6 > 8) {
            this.f10391a[i7] = (byte) (i >>> (i6 - 8));
            i6 -= 8;
            i7++;
        }
        int i8 = 8 - i6;
        byte[] bArr2 = this.f10391a;
        bArr2[i7] = (byte) (bArr2[i7] & ((1 << i8) - 1));
        bArr2[i7] = (byte) (((i & ((1 << i6) - 1)) << i8) | bArr2[i7]);
        mo8847r(i2);
        m11683a();
    }

    /* renamed from: g */
    public boolean mo8836g() {
        boolean z = (this.f10391a[this.f10392b] & (128 >> this.f10393c)) != 0;
        mo8846q();
        return z;
    }

    /* renamed from: h */
    public int mo8837h(int i) {
        int i2;
        if (i == 0) {
            return 0;
        }
        this.f10393c += i;
        int i3 = 0;
        while (true) {
            i2 = this.f10393c;
            if (i2 <= 8) {
                break;
            }
            int i4 = i2 - 8;
            this.f10393c = i4;
            byte[] bArr = this.f10391a;
            int i5 = this.f10392b;
            this.f10392b = i5 + 1;
            i3 |= (bArr[i5] & 255) << i4;
        }
        byte[] bArr2 = this.f10391a;
        int i6 = this.f10392b;
        int i7 = ((-1) >>> (32 - i)) & (i3 | ((bArr2[i6] & 255) >> (8 - i2)));
        if (i2 == 8) {
            this.f10393c = 0;
            this.f10392b = i6 + 1;
        }
        m11683a();
        return i7;
    }

    /* renamed from: i */
    public void mo8838i(byte[] bArr, int i, int i2) {
        int i3 = (i2 >> 3) + i;
        while (i < i3) {
            byte[] bArr2 = this.f10391a;
            int i4 = this.f10392b;
            int i5 = i4 + 1;
            this.f10392b = i5;
            byte b = bArr2[i4];
            int i6 = this.f10393c;
            bArr[i] = (byte) (b << i6);
            bArr[i] = (byte) (((255 & bArr2[i5]) >> (8 - i6)) | bArr[i]);
            i++;
        }
        int i7 = i2 & 7;
        if (i7 == 0) {
            return;
        }
        bArr[i3] = (byte) (bArr[i3] & (255 >> i7));
        int i8 = this.f10393c;
        if (i8 + i7 > 8) {
            int i9 = bArr[i3];
            byte[] bArr3 = this.f10391a;
            int i10 = this.f10392b;
            this.f10392b = i10 + 1;
            bArr[i3] = (byte) (i9 | ((bArr3[i10] & 255) << i8));
            this.f10393c = i8 - 8;
        }
        int i11 = this.f10393c + i7;
        this.f10393c = i11;
        byte[] bArr4 = this.f10391a;
        int i12 = this.f10392b;
        bArr[i3] = (byte) (((byte) (((255 & bArr4[i12]) >> (8 - i11)) << (8 - i7))) | bArr[i3]);
        if (i11 == 8) {
            this.f10393c = 0;
            this.f10392b = i12 + 1;
        }
        m11683a();
    }

    /* renamed from: j */
    public long mo8839j(int i) {
        return i <= 32 ? C2458p0.m11937V0(mo8837h(i)) : C2458p0.m11933T0(mo8837h(i - 32), mo8837h(32));
    }

    /* renamed from: k */
    public void mo8840k(byte[] bArr, int i, int i2) {
        C2427f.m11767f(this.f10393c == 0);
        System.arraycopy(this.f10391a, this.f10392b, bArr, i, i2);
        this.f10392b += i2;
        m11683a();
    }

    /* renamed from: l */
    public String mo8841l(int i, Charset charset) {
        byte[] bArr = new byte[i];
        mo8840k(bArr, 0, i);
        return new String(bArr, charset);
    }

    /* renamed from: m */
    public void mo8842m(C2419b0 c2419b0) {
        mo8844o(c2419b0.mo8870d(), c2419b0.mo8872f());
        mo8845p(c2419b0.mo8871e() * 8);
    }

    /* renamed from: n */
    public void mo8843n(byte[] bArr) {
        mo8844o(bArr, bArr.length);
    }

    /* renamed from: o */
    public void mo8844o(byte[] bArr, int i) {
        this.f10391a = bArr;
        this.f10392b = 0;
        this.f10393c = 0;
        this.f10394d = i;
    }

    /* renamed from: p */
    public void mo8845p(int i) {
        int i2 = i / 8;
        this.f10392b = i2;
        this.f10393c = i - (i2 * 8);
        m11683a();
    }

    /* renamed from: q */
    public void mo8846q() {
        int i = this.f10393c + 1;
        this.f10393c = i;
        if (i == 8) {
            this.f10393c = 0;
            this.f10392b++;
        }
        m11683a();
    }

    /* renamed from: r */
    public void mo8847r(int i) {
        int i2 = i / 8;
        int i3 = this.f10392b + i2;
        this.f10392b = i3;
        int i4 = this.f10393c + (i - (i2 * 8));
        this.f10393c = i4;
        if (i4 > 7) {
            this.f10392b = i3 + 1;
            this.f10393c = i4 - 8;
        }
        m11683a();
    }

    /* renamed from: s */
    public void mo8848s(int i) {
        C2427f.m11767f(this.f10393c == 0);
        this.f10392b += i;
        m11683a();
    }
}
