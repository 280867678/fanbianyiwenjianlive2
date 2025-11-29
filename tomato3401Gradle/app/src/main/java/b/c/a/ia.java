package b.c.a;

import b.c.a.c.a;

/* loaded from: classes2.dex */
public class ia {

    /* renamed from: a  reason: collision with root package name */
    public static final int f232a = a.b().c();

    /* renamed from: b  reason: collision with root package name */
    public int f233b = 0;
    public int c = 0;
    public int d = 0;
    public boolean g = false;
    public byte[] f = new byte[f232a];

    public int a() {
        return this.d;
    }

    public int a(byte[] bArr, int i) {
        if (i <= 0) {
            return 0;
        }
        int i2 = this.c;
        int i3 = this.d;
        if (i3 <= i) {
            i = i3;
        }
        if (i == 0) {
            return i;
        }
        int i4 = i2 + i;
        int i5 = f232a;
        if (i4 > i5) {
            int i6 = i5 - i2;
            System.arraycopy(this.f, i2, bArr, 0, i6);
            System.arraycopy(this.f, 0, bArr, i6, i - i6);
        } else {
            System.arraycopy(this.f, i2, bArr, 0, i);
        }
        this.c = i4 % f232a;
        this.d -= i;
        return i;
    }

    public boolean a(int i) {
        int i2;
        if (i >= 0) {
            int i3 = this.d;
            if (i3 < i + 1) {
                return false;
            }
            this.c = (this.c + i) % f232a;
            this.d = i3 - i;
            return true;
        }
        if (!this.g) {
            i2 = this.c;
        } else {
            int i4 = this.c - this.f233b;
            int i5 = f232a;
            i2 = (i4 + i5) % i5;
        }
        if (Math.abs(i) > i2) {
            return false;
        }
        int i6 = f232a;
        this.c = ((this.c + i) + i6) % i6;
        this.d += Math.abs(i);
        return true;
    }

    public int b() {
        return f232a - this.d;
    }

    public int b(byte[] bArr, int i) {
        if (i <= 0) {
            return 0;
        }
        int i2 = f232a - this.d;
        if (i2 <= i) {
            i = i2;
        }
        if (i == 0) {
            return i;
        }
        if (this.f233b + i >= f232a) {
            this.g = true;
        }
        int i3 = this.f233b;
        int i4 = i3 + i;
        int i5 = f232a;
        if (i4 > i5) {
            int i6 = i5 - i3;
            System.arraycopy(bArr, 0, this.f, i3, i6);
            System.arraycopy(bArr, i6, this.f, 0, i - i6);
        } else {
            System.arraycopy(bArr, 0, this.f, i3, i);
        }
        this.d += i;
        this.f233b = (this.f233b + i) % f232a;
        return i;
    }

    public void c() {
        this.f233b = 0;
        this.c = 0;
        this.d = 0;
        this.g = false;
    }
}
