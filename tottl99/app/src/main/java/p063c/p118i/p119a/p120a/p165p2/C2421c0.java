package p063c.p118i.p119a.p120a.p165p2;

/* renamed from: c.i.a.a.p2.c0 */
/* loaded from: classes.dex */
public final class C2421c0 {

    /* renamed from: a */
    private byte[] f10400a;

    /* renamed from: b */
    private int f10401b;

    /* renamed from: c */
    private int f10402c;

    /* renamed from: d */
    private int f10403d;

    public C2421c0(byte[] bArr, int i, int i2) {
        mo8900i(bArr, i, i2);
    }

    /* renamed from: a */
    private void m11745a() {
        int i;
        int i2 = this.f10402c;
        C2427f.m11767f(i2 >= 0 && (i2 < (i = this.f10401b) || (i2 == i && this.f10403d == 0)));
    }

    /* renamed from: f */
    private int m11746f() {
        int i = 0;
        int i2 = 0;
        while (!mo8896d()) {
            i2++;
        }
        int i3 = (1 << i2) - 1;
        if (i2 > 0) {
            i = mo8897e(i2);
        }
        return i3 + i;
    }

    /* renamed from: j */
    private boolean m11747j(int i) {
        if (2 <= i && i < this.f10401b) {
            byte[] bArr = this.f10400a;
            if (bArr[i] == 3 && bArr[i - 2] == 0 && bArr[i - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public boolean mo8894b(int i) {
        int i2 = this.f10402c;
        int i3 = i / 8;
        int i4 = i2 + i3;
        int i5 = (this.f10403d + i) - (i3 * 8);
        if (i5 > 7) {
            i4++;
            i5 -= 8;
        }
        while (true) {
            i2++;
            if (i2 > i4 || i4 >= this.f10401b) {
                break;
            } else if (m11747j(i2)) {
                i4++;
                i2 += 2;
            }
        }
        int i6 = this.f10401b;
        if (i4 >= i6) {
            return i4 == i6 && i5 == 0;
        }
        return true;
    }

    /* renamed from: c */
    public boolean mo8895c() {
        int i = this.f10402c;
        int i2 = this.f10403d;
        int i3 = 0;
        while (this.f10402c < this.f10401b && !mo8896d()) {
            i3++;
        }
        boolean z = this.f10402c == this.f10401b;
        this.f10402c = i;
        this.f10403d = i2;
        return !z && mo8894b((i3 * 2) + 1);
    }

    /* renamed from: d */
    public boolean mo8896d() {
        boolean z = (this.f10400a[this.f10402c] & (128 >> this.f10403d)) != 0;
        mo8901k();
        return z;
    }

    /* renamed from: e */
    public int mo8897e(int i) {
        int i2;
        int i3;
        this.f10403d += i;
        int i4 = 0;
        while (true) {
            i2 = this.f10403d;
            i3 = 2;
            if (i2 <= 8) {
                break;
            }
            int i5 = i2 - 8;
            this.f10403d = i5;
            byte[] bArr = this.f10400a;
            int i6 = this.f10402c;
            i4 |= (bArr[i6] & 255) << i5;
            if (!m11747j(i6 + 1)) {
                i3 = 1;
            }
            this.f10402c = i6 + i3;
        }
        byte[] bArr2 = this.f10400a;
        int i7 = this.f10402c;
        int i8 = ((-1) >>> (32 - i)) & (i4 | ((bArr2[i7] & 255) >> (8 - i2)));
        if (i2 == 8) {
            this.f10403d = 0;
            if (!m11747j(i7 + 1)) {
                i3 = 1;
            }
            this.f10402c = i7 + i3;
        }
        m11745a();
        return i8;
    }

    /* renamed from: g */
    public int mo8898g() {
        int m11746f = m11746f();
        return (m11746f % 2 == 0 ? -1 : 1) * ((m11746f + 1) / 2);
    }

    /* renamed from: h */
    public int mo8899h() {
        return m11746f();
    }

    /* renamed from: i */
    public void mo8900i(byte[] bArr, int i, int i2) {
        this.f10400a = bArr;
        this.f10402c = i;
        this.f10401b = i2;
        this.f10403d = 0;
        m11745a();
    }

    /* renamed from: k */
    public void mo8901k() {
        int i = 1;
        int i2 = this.f10403d + 1;
        this.f10403d = i2;
        if (i2 == 8) {
            this.f10403d = 0;
            int i3 = this.f10402c;
            if (m11747j(i3 + 1)) {
                i = 2;
            }
            this.f10402c = i3 + i;
        }
        m11745a();
    }

    /* renamed from: l */
    public void mo8902l(int i) {
        int i2 = this.f10402c;
        int i3 = i / 8;
        int i4 = i2 + i3;
        this.f10402c = i4;
        int i5 = this.f10403d + (i - (i3 * 8));
        this.f10403d = i5;
        if (i5 > 7) {
            this.f10402c = i4 + 1;
            this.f10403d = i5 - 8;
        }
        while (true) {
            i2++;
            if (i2 > this.f10402c) {
                m11745a();
                return;
            } else if (m11747j(i2)) {
                this.f10402c++;
                i2 += 2;
            }
        }
    }
}
