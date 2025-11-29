package p007b.p023c.p024a;

import p007b.p023c.p024a.p027c.C0755a;

/* renamed from: b.c.a.ia */
public class C0789ia {

    /* renamed from: a */
    public static final int f693a = C0755a.m548b().mo11585c();

    /* renamed from: b */
    public int f694b = 0;

    /* renamed from: c */
    public int f695c = 0;

    /* renamed from: d */
    public int f696d = 0;

    /* renamed from: f */
    public byte[] f697f = new byte[f693a];

    /* renamed from: g */
    public boolean f698g = false;

    /* renamed from: a */
    public int mo11786a() {
        return this.f696d;
    }

    /* renamed from: a */
    public int mo11787a(byte[] bArr, int i) {
        if (i <= 0) {
            return 0;
        }
        int i2 = this.f695c;
        int i3 = this.f696d;
        if (i3 <= i) {
            i = i3;
        }
        if (i == 0) {
            return i;
        }
        int i4 = i2 + i;
        int i5 = f693a;
        if (i4 > i5) {
            int i6 = i5 - i2;
            System.arraycopy(this.f697f, i2, bArr, 0, i6);
            System.arraycopy(this.f697f, 0, bArr, i6, i - i6);
        } else {
            System.arraycopy(this.f697f, i2, bArr, 0, i);
        }
        this.f695c = i4 % f693a;
        this.f696d -= i;
        return i;
    }

    /* renamed from: a */
    public boolean mo11788a(int i) {
        int i2;
        if (i >= 0) {
            int i3 = this.f696d;
            if (i3 < i + 1) {
                return false;
            }
            this.f695c = (this.f695c + i) % f693a;
            this.f696d = i3 - i;
            return true;
        }
        if (!this.f698g) {
            i2 = this.f695c;
        } else {
            int i4 = this.f695c - this.f694b;
            int i5 = f693a;
            i2 = (i4 + i5) % i5;
        }
        if (Math.abs(i) > i2) {
            return false;
        }
        int i6 = f693a;
        this.f695c = ((this.f695c + i) + i6) % i6;
        this.f696d += Math.abs(i);
        return true;
    }

    /* renamed from: b */
    public int mo11789b() {
        return f693a - this.f696d;
    }

    /* renamed from: b */
    public int mo11790b(byte[] bArr, int i) {
        if (i <= 0) {
            return 0;
        }
        int i2 = f693a - this.f696d;
        if (i2 <= i) {
            i = i2;
        }
        if (i == 0) {
            return i;
        }
        if (this.f694b + i >= f693a) {
            this.f698g = true;
        }
        int i3 = this.f694b;
        int i4 = i3 + i;
        int i5 = f693a;
        if (i4 > i5) {
            int i6 = i5 - i3;
            System.arraycopy(bArr, 0, this.f697f, i3, i6);
            System.arraycopy(bArr, i6, this.f697f, 0, i - i6);
        } else {
            System.arraycopy(bArr, 0, this.f697f, i3, i);
        }
        this.f696d += i;
        this.f694b = (this.f694b + i) % f693a;
        return i;
    }

    /* renamed from: c */
    public void mo11791c() {
        this.f694b = 0;
        this.f695c = 0;
        this.f696d = 0;
        this.f698g = false;
    }
}
