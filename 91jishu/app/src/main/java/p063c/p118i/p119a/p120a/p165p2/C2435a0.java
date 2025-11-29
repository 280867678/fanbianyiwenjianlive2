package p063c.p118i.p119a.p120a.p165p2;

import java.nio.charset.Charset;

/* renamed from: c.i.a.a.p2.a0 */
/* loaded from: classes.dex */
public final class C2435a0 {

    /* renamed from: a */
    public byte[] f10397a;

    /* renamed from: b */
    private int f10398b;

    /* renamed from: c */
    private int f10399c;

    /* renamed from: d */
    private int f10400d;

    public C2435a0() {
        this.f10397a = C2476p0.f10477f;
    }

    public C2435a0(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public C2435a0(byte[] bArr, int i) {
        this.f10397a = bArr;
        this.f10400d = i;
    }

    /* renamed from: a */
    private void m17643a() {
        int i;
        int i2 = this.f10398b;
        C2445f.m17559f(i2 >= 0 && (i2 < (i = this.f10400d) || (i2 == i && this.f10399c == 0)));
    }

    /* renamed from: b */
    public int m17642b() {
        return ((this.f10400d - this.f10398b) * 8) - this.f10399c;
    }

    /* renamed from: c */
    public void m17641c() {
        if (this.f10399c == 0) {
            return;
        }
        this.f10399c = 0;
        this.f10398b++;
        m17643a();
    }

    /* renamed from: d */
    public int m17640d() {
        C2445f.m17559f(this.f10399c == 0);
        return this.f10398b;
    }

    /* renamed from: e */
    public int m17639e() {
        return (this.f10398b * 8) + this.f10399c;
    }

    /* renamed from: f */
    public void m17638f(int i, int i2) {
        if (i2 < 32) {
            i &= (1 << i2) - 1;
        }
        int min = Math.min(8 - this.f10399c, i2);
        int i3 = this.f10399c;
        int i4 = (8 - i3) - min;
        byte[] bArr = this.f10397a;
        int i5 = this.f10398b;
        bArr[i5] = (byte) (((65280 >> i3) | ((1 << i4) - 1)) & bArr[i5]);
        int i6 = i2 - min;
        bArr[i5] = (byte) (((i >>> i6) << i4) | bArr[i5]);
        int i7 = i5 + 1;
        while (i6 > 8) {
            this.f10397a[i7] = (byte) (i >>> (i6 - 8));
            i6 -= 8;
            i7++;
        }
        int i8 = 8 - i6;
        byte[] bArr2 = this.f10397a;
        bArr2[i7] = (byte) (bArr2[i7] & ((1 << i8) - 1));
        bArr2[i7] = (byte) (((i & ((1 << i6) - 1)) << i8) | bArr2[i7]);
        m17626r(i2);
        m17643a();
    }

    /* renamed from: g */
    public boolean m17637g() {
        boolean z = (this.f10397a[this.f10398b] & (128 >> this.f10399c)) != 0;
        m17627q();
        return z;
    }

    /* renamed from: h */
    public int m17636h(int i) {
        int i2;
        if (i == 0) {
            return 0;
        }
        this.f10399c += i;
        int i3 = 0;
        while (true) {
            i2 = this.f10399c;
            if (i2 <= 8) {
                break;
            }
            int i4 = i2 - 8;
            this.f10399c = i4;
            byte[] bArr = this.f10397a;
            int i5 = this.f10398b;
            this.f10398b = i5 + 1;
            i3 |= (bArr[i5] & 255) << i4;
        }
        byte[] bArr2 = this.f10397a;
        int i6 = this.f10398b;
        int i7 = ((-1) >>> (32 - i)) & (i3 | ((bArr2[i6] & 255) >> (8 - i2)));
        if (i2 == 8) {
            this.f10399c = 0;
            this.f10398b = i6 + 1;
        }
        m17643a();
        return i7;
    }

    /* renamed from: i */
    public void m17635i(byte[] bArr, int i, int i2) {
        int i3 = (i2 >> 3) + i;
        while (i < i3) {
            byte[] bArr2 = this.f10397a;
            int i4 = this.f10398b;
            int i5 = i4 + 1;
            this.f10398b = i5;
            byte b = bArr2[i4];
            int i6 = this.f10399c;
            bArr[i] = (byte) (b << i6);
            bArr[i] = (byte) (((255 & bArr2[i5]) >> (8 - i6)) | bArr[i]);
            i++;
        }
        int i7 = i2 & 7;
        if (i7 == 0) {
            return;
        }
        bArr[i3] = (byte) (bArr[i3] & (255 >> i7));
        int i8 = this.f10399c;
        if (i8 + i7 > 8) {
            int i9 = bArr[i3];
            byte[] bArr3 = this.f10397a;
            int i10 = this.f10398b;
            this.f10398b = i10 + 1;
            bArr[i3] = (byte) (i9 | ((bArr3[i10] & 255) << i8));
            this.f10399c = i8 - 8;
        }
        int i11 = this.f10399c + i7;
        this.f10399c = i11;
        byte[] bArr4 = this.f10397a;
        int i12 = this.f10398b;
        bArr[i3] = (byte) (((byte) (((255 & bArr4[i12]) >> (8 - i11)) << (8 - i7))) | bArr[i3]);
        if (i11 == 8) {
            this.f10399c = 0;
            this.f10398b = i12 + 1;
        }
        m17643a();
    }

    /* renamed from: j */
    public long m17634j(int i) {
        return i <= 32 ? C2476p0.m17412V0(m17636h(i)) : C2476p0.m17416T0(m17636h(i - 32), m17636h(32));
    }

    /* renamed from: k */
    public void m17633k(byte[] bArr, int i, int i2) {
        C2445f.m17559f(this.f10399c == 0);
        System.arraycopy(this.f10397a, this.f10398b, bArr, i, i2);
        this.f10398b += i2;
        m17643a();
    }

    /* renamed from: l */
    public String m17632l(int i, Charset charset) {
        byte[] bArr = new byte[i];
        m17633k(bArr, 0, i);
        return new String(bArr, charset);
    }

    /* renamed from: m */
    public void m17631m(C2437b0 c2437b0) {
        m17629o(c2437b0.m17604d(), c2437b0.m17602f());
        m17628p(c2437b0.m17603e() * 8);
    }

    /* renamed from: n */
    public void m17630n(byte[] bArr) {
        m17629o(bArr, bArr.length);
    }

    /* renamed from: o */
    public void m17629o(byte[] bArr, int i) {
        this.f10397a = bArr;
        this.f10398b = 0;
        this.f10399c = 0;
        this.f10400d = i;
    }

    /* renamed from: p */
    public void m17628p(int i) {
        int i2 = i / 8;
        this.f10398b = i2;
        this.f10399c = i - (i2 * 8);
        m17643a();
    }

    /* renamed from: q */
    public void m17627q() {
        int i = this.f10399c + 1;
        this.f10399c = i;
        if (i == 8) {
            this.f10399c = 0;
            this.f10398b++;
        }
        m17643a();
    }

    /* renamed from: r */
    public void m17626r(int i) {
        int i2 = i / 8;
        int i3 = this.f10398b + i2;
        this.f10398b = i3;
        int i4 = this.f10399c + (i - (i2 * 8));
        this.f10399c = i4;
        if (i4 > 7) {
            this.f10398b = i3 + 1;
            this.f10399c = i4 - 8;
        }
        m17643a();
    }

    /* renamed from: s */
    public void m17625s(int i) {
        C2445f.m17559f(this.f10399c == 0);
        this.f10398b += i;
        m17643a();
    }
}
