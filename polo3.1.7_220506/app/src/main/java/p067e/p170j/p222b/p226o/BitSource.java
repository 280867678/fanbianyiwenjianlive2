package p067e.p170j.p222b.p226o;

import com.flurry.android.Constants;

/* renamed from: e.j.b.o.c */
/* loaded from: classes.dex */
public final class BitSource {

    /* renamed from: a */
    public final byte[] f16677a;

    /* renamed from: b */
    public int f16678b;

    /* renamed from: c */
    public int f16679c;

    public BitSource(byte[] bArr) {
        this.f16677a = bArr;
    }

    /* renamed from: a */
    public int m5807a(int i) {
        int i2;
        if (i <= 0 || i > 32 || i > m5808a()) {
            throw new IllegalArgumentException(String.valueOf(i));
        }
        int i3 = this.f16679c;
        if (i3 > 0) {
            int i4 = 8 - i3;
            int i5 = i < i4 ? i : i4;
            int i6 = i4 - i5;
            byte[] bArr = this.f16677a;
            int i7 = this.f16678b;
            i2 = (((255 >> (8 - i5)) << i6) & bArr[i7]) >> i6;
            i -= i5;
            this.f16679c += i5;
            if (this.f16679c == 8) {
                this.f16679c = 0;
                this.f16678b = i7 + 1;
            }
        } else {
            i2 = 0;
        }
        if (i <= 0) {
            return i2;
        }
        while (i >= 8) {
            byte[] bArr2 = this.f16677a;
            int i8 = this.f16678b;
            i2 = (i2 << 8) | (bArr2[i8] & Constants.UNKNOWN);
            this.f16678b = i8 + 1;
            i -= 8;
        }
        if (i <= 0) {
            return i2;
        }
        int i9 = 8 - i;
        int i10 = (i2 << i) | ((((255 >> i9) << i9) & this.f16677a[this.f16678b]) >> i9);
        this.f16679c += i;
        return i10;
    }

    /* renamed from: b */
    public int m5806b() {
        return this.f16679c;
    }

    /* renamed from: c */
    public int m5805c() {
        return this.f16678b;
    }

    /* renamed from: a */
    public int m5808a() {
        return ((this.f16677a.length - this.f16678b) * 8) - this.f16679c;
    }
}
