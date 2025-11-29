package p063c.p120j.p121a.p122a.p167p2;

import java.nio.charset.Charset;

/* renamed from: c.j.a.a.p2.a0 */
/* loaded from: classes.dex */
public final class C2459a0 {

    /* renamed from: a */
    public byte[] f10425a;

    /* renamed from: b */
    private int f10426b;

    /* renamed from: c */
    private int f10427c;

    /* renamed from: d */
    private int f10428d;

    public C2459a0() {
        this.f10425a = C2500p0.f10505f;
    }

    public C2459a0(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public C2459a0(byte[] bArr, int i) {
        this.f10425a = bArr;
        this.f10428d = i;
    }

    /* renamed from: a */
    private void m18650a() {
        int i;
        int i2 = this.f10426b;
        C2469f.m18566f(i2 >= 0 && (i2 < (i = this.f10428d) || (i2 == i && this.f10427c == 0)));
    }

    /* renamed from: b */
    public int m18649b() {
        return ((this.f10428d - this.f10426b) * 8) - this.f10427c;
    }

    /* renamed from: c */
    public void m18648c() {
        if (this.f10427c == 0) {
            return;
        }
        this.f10427c = 0;
        this.f10426b++;
        m18650a();
    }

    /* renamed from: d */
    public int m18647d() {
        C2469f.m18566f(this.f10427c == 0);
        return this.f10426b;
    }

    /* renamed from: e */
    public int m18646e() {
        return (this.f10426b * 8) + this.f10427c;
    }

    /* renamed from: f */
    public void m18645f(int i, int i2) {
        if (i2 < 32) {
            i &= (1 << i2) - 1;
        }
        int min = Math.min(8 - this.f10427c, i2);
        int i3 = this.f10427c;
        int i4 = (8 - i3) - min;
        byte[] bArr = this.f10425a;
        int i5 = this.f10426b;
        bArr[i5] = (byte) (((65280 >> i3) | ((1 << i4) - 1)) & bArr[i5]);
        int i6 = i2 - min;
        bArr[i5] = (byte) (((i >>> i6) << i4) | bArr[i5]);
        int i7 = i5 + 1;
        while (i6 > 8) {
            this.f10425a[i7] = (byte) (i >>> (i6 - 8));
            i6 -= 8;
            i7++;
        }
        int i8 = 8 - i6;
        byte[] bArr2 = this.f10425a;
        bArr2[i7] = (byte) (bArr2[i7] & ((1 << i8) - 1));
        bArr2[i7] = (byte) (((i & ((1 << i6) - 1)) << i8) | bArr2[i7]);
        m18633r(i2);
        m18650a();
    }

    /* renamed from: g */
    public boolean m18644g() {
        boolean z = (this.f10425a[this.f10426b] & (128 >> this.f10427c)) != 0;
        m18634q();
        return z;
    }

    /* renamed from: h */
    public int m18643h(int i) {
        int i2;
        if (i == 0) {
            return 0;
        }
        this.f10427c += i;
        int i3 = 0;
        while (true) {
            i2 = this.f10427c;
            if (i2 <= 8) {
                break;
            }
            int i4 = i2 - 8;
            this.f10427c = i4;
            byte[] bArr = this.f10425a;
            int i5 = this.f10426b;
            this.f10426b = i5 + 1;
            i3 |= (bArr[i5] & 255) << i4;
        }
        byte[] bArr2 = this.f10425a;
        int i6 = this.f10426b;
        int i7 = ((-1) >>> (32 - i)) & (i3 | ((bArr2[i6] & 255) >> (8 - i2)));
        if (i2 == 8) {
            this.f10427c = 0;
            this.f10426b = i6 + 1;
        }
        m18650a();
        return i7;
    }

    /* renamed from: i */
    public void m18642i(byte[] bArr, int i, int i2) {
        int i3 = (i2 >> 3) + i;
        while (i < i3) {
            byte[] bArr2 = this.f10425a;
            int i4 = this.f10426b;
            int i5 = i4 + 1;
            this.f10426b = i5;
            byte b = bArr2[i4];
            int i6 = this.f10427c;
            bArr[i] = (byte) (b << i6);
            bArr[i] = (byte) (((255 & bArr2[i5]) >> (8 - i6)) | bArr[i]);
            i++;
        }
        int i7 = i2 & 7;
        if (i7 == 0) {
            return;
        }
        bArr[i3] = (byte) (bArr[i3] & (255 >> i7));
        int i8 = this.f10427c;
        if (i8 + i7 > 8) {
            int i9 = bArr[i3];
            byte[] bArr3 = this.f10425a;
            int i10 = this.f10426b;
            this.f10426b = i10 + 1;
            bArr[i3] = (byte) (i9 | ((bArr3[i10] & 255) << i8));
            this.f10427c = i8 - 8;
        }
        int i11 = this.f10427c + i7;
        this.f10427c = i11;
        byte[] bArr4 = this.f10425a;
        int i12 = this.f10426b;
        bArr[i3] = (byte) (((byte) (((255 & bArr4[i12]) >> (8 - i11)) << (8 - i7))) | bArr[i3]);
        if (i11 == 8) {
            this.f10427c = 0;
            this.f10426b = i12 + 1;
        }
        m18650a();
    }

    /* renamed from: j */
    public long m18641j(int i) {
        return i <= 32 ? C2500p0.m18419V0(m18643h(i)) : C2500p0.m18423T0(m18643h(i - 32), m18643h(32));
    }

    /* renamed from: k */
    public void m18640k(byte[] bArr, int i, int i2) {
        C2469f.m18566f(this.f10427c == 0);
        System.arraycopy(this.f10425a, this.f10426b, bArr, i, i2);
        this.f10426b += i2;
        m18650a();
    }

    /* renamed from: l */
    public String m18639l(int i, Charset charset) {
        byte[] bArr = new byte[i];
        m18640k(bArr, 0, i);
        return new String(bArr, charset);
    }

    /* renamed from: m */
    public void m18638m(C2461b0 c2461b0) {
        m18636o(c2461b0.m18611d(), c2461b0.m18609f());
        m18635p(c2461b0.m18610e() * 8);
    }

    /* renamed from: n */
    public void m18637n(byte[] bArr) {
        m18636o(bArr, bArr.length);
    }

    /* renamed from: o */
    public void m18636o(byte[] bArr, int i) {
        this.f10425a = bArr;
        this.f10426b = 0;
        this.f10427c = 0;
        this.f10428d = i;
    }

    /* renamed from: p */
    public void m18635p(int i) {
        int i2 = i / 8;
        this.f10426b = i2;
        this.f10427c = i - (i2 * 8);
        m18650a();
    }

    /* renamed from: q */
    public void m18634q() {
        int i = this.f10427c + 1;
        this.f10427c = i;
        if (i == 8) {
            this.f10427c = 0;
            this.f10426b++;
        }
        m18650a();
    }

    /* renamed from: r */
    public void m18633r(int i) {
        int i2 = i / 8;
        int i3 = this.f10426b + i2;
        this.f10426b = i3;
        int i4 = this.f10427c + (i - (i2 * 8));
        this.f10427c = i4;
        if (i4 > 7) {
            this.f10426b = i3 + 1;
            this.f10427c = i4 - 8;
        }
        m18650a();
    }

    /* renamed from: s */
    public void m18632s(int i) {
        C2469f.m18566f(this.f10427c == 0);
        this.f10426b += i;
        m18650a();
    }
}
