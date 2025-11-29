package e.j.a.a.w0;

import com.flurry.android.Constants;

/* compiled from: ParsableNalUnitBitArray.java */
/* loaded from: classes.dex */
public final class w {

    /* renamed from: a  reason: collision with root package name */
    public byte[] f10909a;

    /* renamed from: b  reason: collision with root package name */
    public int f10910b;

    /* renamed from: c  reason: collision with root package name */
    public int f10911c;

    /* renamed from: d  reason: collision with root package name */
    public int f10912d;

    public w(byte[] bArr, int i2, int i3) {
        a(bArr, i2, i3);
    }

    public void a(byte[] bArr, int i2, int i3) {
        this.f10909a = bArr;
        this.f10911c = i2;
        this.f10910b = i3;
        this.f10912d = 0;
        a();
    }

    public int b(int i2) {
        int i3;
        int i4;
        this.f10912d += i2;
        int i5 = 0;
        while (true) {
            i3 = this.f10912d;
            i4 = 2;
            if (i3 <= 8) {
                break;
            }
            this.f10912d = i3 - 8;
            byte[] bArr = this.f10909a;
            int i6 = this.f10911c;
            i5 |= (bArr[i6] & Constants.UNKNOWN) << this.f10912d;
            if (!c(i6 + 1)) {
                i4 = 1;
            }
            this.f10911c = i6 + i4;
        }
        byte[] bArr2 = this.f10909a;
        int i7 = this.f10911c;
        int i8 = ((-1) >>> (32 - i2)) & (i5 | ((bArr2[i7] & Constants.UNKNOWN) >> (8 - i3)));
        if (i3 == 8) {
            this.f10912d = 0;
            if (!c(i7 + 1)) {
                i4 = 1;
            }
            this.f10911c = i7 + i4;
        }
        a();
        return i8;
    }

    public boolean c() {
        boolean z = (this.f10909a[this.f10911c] & (128 >> this.f10912d)) != 0;
        g();
        return z;
    }

    public void d(int i2) {
        int i3 = this.f10911c;
        int i4 = i2 / 8;
        this.f10911c = i3 + i4;
        this.f10912d += i2 - (i4 * 8);
        int i5 = this.f10912d;
        if (i5 > 7) {
            this.f10911c++;
            this.f10912d = i5 - 8;
        }
        while (true) {
            i3++;
            if (i3 > this.f10911c) {
                a();
                return;
            } else if (c(i3)) {
                this.f10911c++;
                i3 += 2;
            }
        }
    }

    public int e() {
        int d2 = d();
        return (d2 % 2 == 0 ? -1 : 1) * ((d2 + 1) / 2);
    }

    public int f() {
        return d();
    }

    public void g() {
        int i2 = 1;
        int i3 = this.f10912d + 1;
        this.f10912d = i3;
        if (i3 == 8) {
            this.f10912d = 0;
            int i4 = this.f10911c;
            if (c(i4 + 1)) {
                i2 = 2;
            }
            this.f10911c = i4 + i2;
        }
        a();
    }

    public final boolean c(int i2) {
        if (2 <= i2 && i2 < this.f10910b) {
            byte[] bArr = this.f10909a;
            if (bArr[i2] == 3 && bArr[i2 - 2] == 0 && bArr[i2 - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    public boolean a(int i2) {
        int i3 = this.f10911c;
        int i4 = i2 / 8;
        int i5 = i3 + i4;
        int i6 = (this.f10912d + i2) - (i4 * 8);
        if (i6 > 7) {
            i5++;
            i6 -= 8;
        }
        while (true) {
            i3++;
            if (i3 > i5 || i5 >= this.f10910b) {
                break;
            } else if (c(i3)) {
                i5++;
                i3 += 2;
            }
        }
        int i7 = this.f10910b;
        if (i5 >= i7) {
            return i5 == i7 && i6 == 0;
        }
        return true;
    }

    public boolean b() {
        int i2 = this.f10911c;
        int i3 = this.f10912d;
        int i4 = 0;
        while (this.f10911c < this.f10910b && !c()) {
            i4++;
        }
        boolean z = this.f10911c == this.f10910b;
        this.f10911c = i2;
        this.f10912d = i3;
        return !z && a((i4 * 2) + 1);
    }

    public final void a() {
        int i2;
        int i3 = this.f10911c;
        e.b(i3 >= 0 && (i3 < (i2 = this.f10910b) || (i3 == i2 && this.f10912d == 0)));
    }

    public final int d() {
        int i2 = 0;
        int i3 = 0;
        while (!c()) {
            i3++;
        }
        int i4 = (1 << i3) - 1;
        if (i3 > 0) {
            i2 = b(i3);
        }
        return i4 + i2;
    }
}
