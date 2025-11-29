package p063c.p120j.p121a.p122a.p167p2;

/* renamed from: c.j.a.a.p2.c0 */
/* loaded from: classes.dex */
public final class C2463c0 {

    /* renamed from: a */
    private byte[] f10434a;

    /* renamed from: b */
    private int f10435b;

    /* renamed from: c */
    private int f10436c;

    /* renamed from: d */
    private int f10437d;

    public C2463c0(byte[] bArr, int i, int i2) {
        m18580i(bArr, i, i2);
    }

    /* renamed from: a */
    private void m18588a() {
        int i;
        int i2 = this.f10436c;
        C2469f.m18566f(i2 >= 0 && (i2 < (i = this.f10435b) || (i2 == i && this.f10437d == 0)));
    }

    /* renamed from: f */
    private int m18583f() {
        int i = 0;
        int i2 = 0;
        while (!m18585d()) {
            i2++;
        }
        int i3 = (1 << i2) - 1;
        if (i2 > 0) {
            i = m18584e(i2);
        }
        return i3 + i;
    }

    /* renamed from: j */
    private boolean m18579j(int i) {
        if (2 <= i && i < this.f10435b) {
            byte[] bArr = this.f10434a;
            if (bArr[i] == 3 && bArr[i - 2] == 0 && bArr[i - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public boolean m18587b(int i) {
        int i2 = this.f10436c;
        int i3 = i / 8;
        int i4 = i2 + i3;
        int i5 = (this.f10437d + i) - (i3 * 8);
        if (i5 > 7) {
            i4++;
            i5 -= 8;
        }
        while (true) {
            i2++;
            if (i2 > i4 || i4 >= this.f10435b) {
                break;
            } else if (m18579j(i2)) {
                i4++;
                i2 += 2;
            }
        }
        int i6 = this.f10435b;
        if (i4 >= i6) {
            return i4 == i6 && i5 == 0;
        }
        return true;
    }

    /* renamed from: c */
    public boolean m18586c() {
        int i = this.f10436c;
        int i2 = this.f10437d;
        int i3 = 0;
        while (this.f10436c < this.f10435b && !m18585d()) {
            i3++;
        }
        boolean z = this.f10436c == this.f10435b;
        this.f10436c = i;
        this.f10437d = i2;
        return !z && m18587b((i3 * 2) + 1);
    }

    /* renamed from: d */
    public boolean m18585d() {
        boolean z = (this.f10434a[this.f10436c] & (128 >> this.f10437d)) != 0;
        m18578k();
        return z;
    }

    /* renamed from: e */
    public int m18584e(int i) {
        int i2;
        int i3;
        this.f10437d += i;
        int i4 = 0;
        while (true) {
            i2 = this.f10437d;
            i3 = 2;
            if (i2 <= 8) {
                break;
            }
            int i5 = i2 - 8;
            this.f10437d = i5;
            byte[] bArr = this.f10434a;
            int i6 = this.f10436c;
            i4 |= (bArr[i6] & 255) << i5;
            if (!m18579j(i6 + 1)) {
                i3 = 1;
            }
            this.f10436c = i6 + i3;
        }
        byte[] bArr2 = this.f10434a;
        int i7 = this.f10436c;
        int i8 = ((-1) >>> (32 - i)) & (i4 | ((bArr2[i7] & 255) >> (8 - i2)));
        if (i2 == 8) {
            this.f10437d = 0;
            if (!m18579j(i7 + 1)) {
                i3 = 1;
            }
            this.f10436c = i7 + i3;
        }
        m18588a();
        return i8;
    }

    /* renamed from: g */
    public int m18582g() {
        int m18583f = m18583f();
        return (m18583f % 2 == 0 ? -1 : 1) * ((m18583f + 1) / 2);
    }

    /* renamed from: h */
    public int m18581h() {
        return m18583f();
    }

    /* renamed from: i */
    public void m18580i(byte[] bArr, int i, int i2) {
        this.f10434a = bArr;
        this.f10436c = i;
        this.f10435b = i2;
        this.f10437d = 0;
        m18588a();
    }

    /* renamed from: k */
    public void m18578k() {
        int i = 1;
        int i2 = this.f10437d + 1;
        this.f10437d = i2;
        if (i2 == 8) {
            this.f10437d = 0;
            int i3 = this.f10436c;
            if (m18579j(i3 + 1)) {
                i = 2;
            }
            this.f10436c = i3 + i;
        }
        m18588a();
    }

    /* renamed from: l */
    public void m18577l(int i) {
        int i2 = this.f10436c;
        int i3 = i / 8;
        int i4 = i2 + i3;
        this.f10436c = i4;
        int i5 = this.f10437d + (i - (i3 * 8));
        this.f10437d = i5;
        if (i5 > 7) {
            this.f10436c = i4 + 1;
            this.f10437d = i5 - 8;
        }
        while (true) {
            i2++;
            if (i2 > this.f10436c) {
                m18588a();
                return;
            } else if (m18579j(i2)) {
                this.f10436c++;
                i2 += 2;
            }
        }
    }
}
