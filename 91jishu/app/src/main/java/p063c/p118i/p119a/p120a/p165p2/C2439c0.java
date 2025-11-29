package p063c.p118i.p119a.p120a.p165p2;

/* renamed from: c.i.a.a.p2.c0 */
/* loaded from: classes.dex */
public final class C2439c0 {

    /* renamed from: a */
    private byte[] f10406a;

    /* renamed from: b */
    private int f10407b;

    /* renamed from: c */
    private int f10408c;

    /* renamed from: d */
    private int f10409d;

    public C2439c0(byte[] bArr, int i, int i2) {
        m17573i(bArr, i, i2);
    }

    /* renamed from: a */
    private void m17581a() {
        int i;
        int i2 = this.f10408c;
        C2445f.m17559f(i2 >= 0 && (i2 < (i = this.f10407b) || (i2 == i && this.f10409d == 0)));
    }

    /* renamed from: f */
    private int m17576f() {
        int i = 0;
        int i2 = 0;
        while (!m17578d()) {
            i2++;
        }
        int i3 = (1 << i2) - 1;
        if (i2 > 0) {
            i = m17577e(i2);
        }
        return i3 + i;
    }

    /* renamed from: j */
    private boolean m17572j(int i) {
        if (2 <= i && i < this.f10407b) {
            byte[] bArr = this.f10406a;
            if (bArr[i] == 3 && bArr[i - 2] == 0 && bArr[i - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public boolean m17580b(int i) {
        int i2 = this.f10408c;
        int i3 = i / 8;
        int i4 = i2 + i3;
        int i5 = (this.f10409d + i) - (i3 * 8);
        if (i5 > 7) {
            i4++;
            i5 -= 8;
        }
        while (true) {
            i2++;
            if (i2 > i4 || i4 >= this.f10407b) {
                break;
            } else if (m17572j(i2)) {
                i4++;
                i2 += 2;
            }
        }
        int i6 = this.f10407b;
        if (i4 >= i6) {
            return i4 == i6 && i5 == 0;
        }
        return true;
    }

    /* renamed from: c */
    public boolean m17579c() {
        int i = this.f10408c;
        int i2 = this.f10409d;
        int i3 = 0;
        while (this.f10408c < this.f10407b && !m17578d()) {
            i3++;
        }
        boolean z = this.f10408c == this.f10407b;
        this.f10408c = i;
        this.f10409d = i2;
        return !z && m17580b((i3 * 2) + 1);
    }

    /* renamed from: d */
    public boolean m17578d() {
        boolean z = (this.f10406a[this.f10408c] & (128 >> this.f10409d)) != 0;
        m17571k();
        return z;
    }

    /* renamed from: e */
    public int m17577e(int i) {
        int i2;
        int i3;
        this.f10409d += i;
        int i4 = 0;
        while (true) {
            i2 = this.f10409d;
            i3 = 2;
            if (i2 <= 8) {
                break;
            }
            int i5 = i2 - 8;
            this.f10409d = i5;
            byte[] bArr = this.f10406a;
            int i6 = this.f10408c;
            i4 |= (bArr[i6] & 255) << i5;
            if (!m17572j(i6 + 1)) {
                i3 = 1;
            }
            this.f10408c = i6 + i3;
        }
        byte[] bArr2 = this.f10406a;
        int i7 = this.f10408c;
        int i8 = ((-1) >>> (32 - i)) & (i4 | ((bArr2[i7] & 255) >> (8 - i2)));
        if (i2 == 8) {
            this.f10409d = 0;
            if (!m17572j(i7 + 1)) {
                i3 = 1;
            }
            this.f10408c = i7 + i3;
        }
        m17581a();
        return i8;
    }

    /* renamed from: g */
    public int m17575g() {
        int m17576f = m17576f();
        return (m17576f % 2 == 0 ? -1 : 1) * ((m17576f + 1) / 2);
    }

    /* renamed from: h */
    public int m17574h() {
        return m17576f();
    }

    /* renamed from: i */
    public void m17573i(byte[] bArr, int i, int i2) {
        this.f10406a = bArr;
        this.f10408c = i;
        this.f10407b = i2;
        this.f10409d = 0;
        m17581a();
    }

    /* renamed from: k */
    public void m17571k() {
        int i = 1;
        int i2 = this.f10409d + 1;
        this.f10409d = i2;
        if (i2 == 8) {
            this.f10409d = 0;
            int i3 = this.f10408c;
            if (m17572j(i3 + 1)) {
                i = 2;
            }
            this.f10408c = i3 + i;
        }
        m17581a();
    }

    /* renamed from: l */
    public void m17570l(int i) {
        int i2 = this.f10408c;
        int i3 = i / 8;
        int i4 = i2 + i3;
        this.f10408c = i4;
        int i5 = this.f10409d + (i - (i3 * 8));
        this.f10409d = i5;
        if (i5 > 7) {
            this.f10408c = i4 + 1;
            this.f10409d = i5 - 8;
        }
        while (true) {
            i2++;
            if (i2 > this.f10408c) {
                m17581a();
                return;
            } else if (m17572j(i2)) {
                this.f10408c++;
                i2 += 2;
            }
        }
    }
}
