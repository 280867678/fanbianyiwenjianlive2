package e.j.b.o;

import com.flurry.android.Constants;

/* compiled from: BitSource.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f11055a;

    /* renamed from: b  reason: collision with root package name */
    public int f11056b;

    /* renamed from: c  reason: collision with root package name */
    public int f11057c;

    public c(byte[] bArr) {
        this.f11055a = bArr;
    }

    public int a(int i2) {
        int i3;
        if (i2 <= 0 || i2 > 32 || i2 > a()) {
            throw new IllegalArgumentException(String.valueOf(i2));
        }
        int i4 = this.f11057c;
        if (i4 > 0) {
            int i5 = 8 - i4;
            int i6 = i2 < i5 ? i2 : i5;
            int i7 = i5 - i6;
            byte[] bArr = this.f11055a;
            int i8 = this.f11056b;
            i3 = (((255 >> (8 - i6)) << i7) & bArr[i8]) >> i7;
            i2 -= i6;
            this.f11057c += i6;
            if (this.f11057c == 8) {
                this.f11057c = 0;
                this.f11056b = i8 + 1;
            }
        } else {
            i3 = 0;
        }
        if (i2 <= 0) {
            return i3;
        }
        while (i2 >= 8) {
            byte[] bArr2 = this.f11055a;
            int i9 = this.f11056b;
            i3 = (i3 << 8) | (bArr2[i9] & Constants.UNKNOWN);
            this.f11056b = i9 + 1;
            i2 -= 8;
        }
        if (i2 <= 0) {
            return i3;
        }
        int i10 = 8 - i2;
        int i11 = (i3 << i2) | ((((255 >> i10) << i10) & this.f11055a[this.f11056b]) >> i10);
        this.f11057c += i2;
        return i11;
    }

    public int b() {
        return this.f11057c;
    }

    public int c() {
        return this.f11056b;
    }

    public int a() {
        return ((this.f11055a.length - this.f11056b) * 8) - this.f11057c;
    }
}
