package e.j.a.a.w0;

import android.support.annotation.Nullable;
import com.flurry.android.Constants;
import java.nio.charset.Charset;

/* compiled from: ParsableByteArray.java */
/* loaded from: classes.dex */
public final class v {

    /* renamed from: a  reason: collision with root package name */
    public byte[] f10906a;

    /* renamed from: b  reason: collision with root package name */
    public int f10907b;

    /* renamed from: c  reason: collision with root package name */
    public int f10908c;

    public v() {
        this.f10906a = i0.f10865f;
    }

    public int A() {
        byte[] bArr = this.f10906a;
        int i2 = this.f10907b;
        this.f10907b = i2 + 1;
        int i3 = this.f10907b;
        this.f10907b = i3 + 1;
        return (bArr[i3] & Constants.UNKNOWN) | ((bArr[i2] & Constants.UNKNOWN) << 8);
    }

    public long B() {
        int i2;
        int i3;
        byte b2;
        int i4;
        long j = this.f10906a[this.f10907b];
        int i5 = 7;
        while (true) {
            if (i5 < 0) {
                break;
            }
            if (((1 << i5) & j) != 0) {
                i5--;
            } else if (i5 < 6) {
                j &= i4 - 1;
                i3 = 7 - i5;
            } else if (i5 == 7) {
                i3 = 1;
            }
        }
        i3 = 0;
        if (i3 != 0) {
            for (i2 = 1; i2 < i3; i2++) {
                if ((this.f10906a[this.f10907b + i2] & 192) == 128) {
                    j = (j << 6) | (b2 & 63);
                } else {
                    throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j);
                }
            }
            this.f10907b += i3;
            return j;
        }
        throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + j);
    }

    public void C() {
        this.f10907b = 0;
        this.f10908c = 0;
    }

    public void a(byte[] bArr) {
        a(bArr, bArr.length);
    }

    public int b() {
        return this.f10906a.length;
    }

    public void c(int i2) {
        a(b() < i2 ? new byte[i2] : this.f10906a, i2);
    }

    public int d() {
        return this.f10908c;
    }

    public void e(int i2) {
        e.a(i2 >= 0 && i2 <= this.f10908c);
        this.f10907b = i2;
    }

    public void f(int i2) {
        e(this.f10907b + i2);
    }

    public double g() {
        return Double.longBitsToDouble(q());
    }

    public float h() {
        return Float.intBitsToFloat(i());
    }

    public int i() {
        byte[] bArr = this.f10906a;
        int i2 = this.f10907b;
        this.f10907b = i2 + 1;
        int i3 = this.f10907b;
        this.f10907b = i3 + 1;
        int i4 = ((bArr[i2] & Constants.UNKNOWN) << 24) | ((bArr[i3] & Constants.UNKNOWN) << 16);
        int i5 = this.f10907b;
        this.f10907b = i5 + 1;
        int i6 = i4 | ((bArr[i5] & Constants.UNKNOWN) << 8);
        int i7 = this.f10907b;
        this.f10907b = i7 + 1;
        return (bArr[i7] & Constants.UNKNOWN) | i6;
    }

    public int j() {
        byte[] bArr = this.f10906a;
        int i2 = this.f10907b;
        this.f10907b = i2 + 1;
        int i3 = this.f10907b;
        this.f10907b = i3 + 1;
        int i4 = (((bArr[i2] & Constants.UNKNOWN) << 24) >> 8) | ((bArr[i3] & Constants.UNKNOWN) << 8);
        int i5 = this.f10907b;
        this.f10907b = i5 + 1;
        return (bArr[i5] & Constants.UNKNOWN) | i4;
    }

    @Nullable
    public String k() {
        if (a() == 0) {
            return null;
        }
        int i2 = this.f10907b;
        while (i2 < this.f10908c && !i0.g(this.f10906a[i2])) {
            i2++;
        }
        int i3 = this.f10907b;
        if (i2 - i3 >= 3) {
            byte[] bArr = this.f10906a;
            if (bArr[i3] == -17 && bArr[i3 + 1] == -69 && bArr[i3 + 2] == -65) {
                this.f10907b = i3 + 3;
            }
        }
        byte[] bArr2 = this.f10906a;
        int i4 = this.f10907b;
        String a2 = i0.a(bArr2, i4, i2 - i4);
        this.f10907b = i2;
        int i5 = this.f10907b;
        int i6 = this.f10908c;
        if (i5 == i6) {
            return a2;
        }
        if (this.f10906a[i5] == 13) {
            this.f10907b = i5 + 1;
            if (this.f10907b == i6) {
                return a2;
            }
        }
        byte[] bArr3 = this.f10906a;
        int i7 = this.f10907b;
        if (bArr3[i7] == 10) {
            this.f10907b = i7 + 1;
        }
        return a2;
    }

    public int l() {
        byte[] bArr = this.f10906a;
        int i2 = this.f10907b;
        this.f10907b = i2 + 1;
        int i3 = bArr[i2] & Constants.UNKNOWN;
        int i4 = this.f10907b;
        this.f10907b = i4 + 1;
        int i5 = i3 | ((bArr[i4] & Constants.UNKNOWN) << 8);
        int i6 = this.f10907b;
        this.f10907b = i6 + 1;
        int i7 = i5 | ((bArr[i6] & Constants.UNKNOWN) << 16);
        int i8 = this.f10907b;
        this.f10907b = i8 + 1;
        return ((bArr[i8] & Constants.UNKNOWN) << 24) | i7;
    }

    public long m() {
        byte[] bArr = this.f10906a;
        int i2 = this.f10907b;
        this.f10907b = i2 + 1;
        int i3 = this.f10907b;
        this.f10907b = i3 + 1;
        long j = (bArr[i2] & 255) | ((bArr[i3] & 255) << 8);
        int i4 = this.f10907b;
        this.f10907b = i4 + 1;
        long j2 = j | ((bArr[i4] & 255) << 16);
        int i5 = this.f10907b;
        this.f10907b = i5 + 1;
        long j3 = j2 | ((bArr[i5] & 255) << 24);
        int i6 = this.f10907b;
        this.f10907b = i6 + 1;
        long j4 = j3 | ((bArr[i6] & 255) << 32);
        int i7 = this.f10907b;
        this.f10907b = i7 + 1;
        long j5 = j4 | ((bArr[i7] & 255) << 40);
        int i8 = this.f10907b;
        this.f10907b = i8 + 1;
        long j6 = j5 | ((bArr[i8] & 255) << 48);
        int i9 = this.f10907b;
        this.f10907b = i9 + 1;
        return j6 | ((255 & bArr[i9]) << 56);
    }

    public long n() {
        byte[] bArr = this.f10906a;
        int i2 = this.f10907b;
        this.f10907b = i2 + 1;
        int i3 = this.f10907b;
        this.f10907b = i3 + 1;
        long j = (bArr[i2] & 255) | ((bArr[i3] & 255) << 8);
        int i4 = this.f10907b;
        this.f10907b = i4 + 1;
        long j2 = j | ((bArr[i4] & 255) << 16);
        int i5 = this.f10907b;
        this.f10907b = i5 + 1;
        return j2 | ((255 & bArr[i5]) << 24);
    }

    public int o() {
        int l = l();
        if (l >= 0) {
            return l;
        }
        throw new IllegalStateException("Top bit not zero: " + l);
    }

    public int p() {
        byte[] bArr = this.f10906a;
        int i2 = this.f10907b;
        this.f10907b = i2 + 1;
        int i3 = bArr[i2] & Constants.UNKNOWN;
        int i4 = this.f10907b;
        this.f10907b = i4 + 1;
        return ((bArr[i4] & Constants.UNKNOWN) << 8) | i3;
    }

    public long q() {
        byte[] bArr = this.f10906a;
        int i2 = this.f10907b;
        this.f10907b = i2 + 1;
        int i3 = this.f10907b;
        this.f10907b = i3 + 1;
        long j = ((bArr[i2] & 255) << 56) | ((bArr[i3] & 255) << 48);
        int i4 = this.f10907b;
        this.f10907b = i4 + 1;
        long j2 = j | ((bArr[i4] & 255) << 40);
        int i5 = this.f10907b;
        this.f10907b = i5 + 1;
        long j3 = j2 | ((bArr[i5] & 255) << 32);
        int i6 = this.f10907b;
        this.f10907b = i6 + 1;
        long j4 = j3 | ((bArr[i6] & 255) << 24);
        int i7 = this.f10907b;
        this.f10907b = i7 + 1;
        long j5 = j4 | ((bArr[i7] & 255) << 16);
        int i8 = this.f10907b;
        this.f10907b = i8 + 1;
        long j6 = j5 | ((bArr[i8] & 255) << 8);
        int i9 = this.f10907b;
        this.f10907b = i9 + 1;
        return j6 | (255 & bArr[i9]);
    }

    @Nullable
    public String r() {
        if (a() == 0) {
            return null;
        }
        int i2 = this.f10907b;
        while (i2 < this.f10908c && this.f10906a[i2] != 0) {
            i2++;
        }
        byte[] bArr = this.f10906a;
        int i3 = this.f10907b;
        String a2 = i0.a(bArr, i3, i2 - i3);
        this.f10907b = i2;
        int i4 = this.f10907b;
        if (i4 < this.f10908c) {
            this.f10907b = i4 + 1;
        }
        return a2;
    }

    public short s() {
        byte[] bArr = this.f10906a;
        int i2 = this.f10907b;
        this.f10907b = i2 + 1;
        int i3 = this.f10907b;
        this.f10907b = i3 + 1;
        return (short) ((bArr[i3] & Constants.UNKNOWN) | ((bArr[i2] & Constants.UNKNOWN) << 8));
    }

    public int t() {
        return (u() << 21) | (u() << 14) | (u() << 7) | u();
    }

    public int u() {
        byte[] bArr = this.f10906a;
        int i2 = this.f10907b;
        this.f10907b = i2 + 1;
        return bArr[i2] & Constants.UNKNOWN;
    }

    public int v() {
        byte[] bArr = this.f10906a;
        int i2 = this.f10907b;
        this.f10907b = i2 + 1;
        int i3 = this.f10907b;
        this.f10907b = i3 + 1;
        int i4 = (bArr[i3] & Constants.UNKNOWN) | ((bArr[i2] & Constants.UNKNOWN) << 8);
        this.f10907b += 2;
        return i4;
    }

    public long w() {
        byte[] bArr = this.f10906a;
        int i2 = this.f10907b;
        this.f10907b = i2 + 1;
        int i3 = this.f10907b;
        this.f10907b = i3 + 1;
        long j = ((bArr[i2] & 255) << 24) | ((bArr[i3] & 255) << 16);
        int i4 = this.f10907b;
        this.f10907b = i4 + 1;
        long j2 = j | ((bArr[i4] & 255) << 8);
        int i5 = this.f10907b;
        this.f10907b = i5 + 1;
        return j2 | (255 & bArr[i5]);
    }

    public int x() {
        byte[] bArr = this.f10906a;
        int i2 = this.f10907b;
        this.f10907b = i2 + 1;
        int i3 = this.f10907b;
        this.f10907b = i3 + 1;
        int i4 = ((bArr[i2] & Constants.UNKNOWN) << 16) | ((bArr[i3] & Constants.UNKNOWN) << 8);
        int i5 = this.f10907b;
        this.f10907b = i5 + 1;
        return (bArr[i5] & Constants.UNKNOWN) | i4;
    }

    public int y() {
        int i2 = i();
        if (i2 >= 0) {
            return i2;
        }
        throw new IllegalStateException("Top bit not zero: " + i2);
    }

    public long z() {
        long q = q();
        if (q >= 0) {
            return q;
        }
        throw new IllegalStateException("Top bit not zero: " + q);
    }

    public void a(byte[] bArr, int i2) {
        this.f10906a = bArr;
        this.f10908c = i2;
        this.f10907b = 0;
    }

    public String b(int i2) {
        return a(i2, Charset.forName("UTF-8"));
    }

    public int c() {
        return this.f10907b;
    }

    public void d(int i2) {
        e.a(i2 >= 0 && i2 <= this.f10906a.length);
        this.f10908c = i2;
    }

    public int f() {
        return this.f10906a[this.f10907b] & Constants.UNKNOWN;
    }

    public v(int i2) {
        this.f10906a = new byte[i2];
        this.f10908c = i2;
    }

    public char e() {
        byte[] bArr = this.f10906a;
        int i2 = this.f10907b;
        return (char) ((bArr[i2 + 1] & Constants.UNKNOWN) | ((bArr[i2] & Constants.UNKNOWN) << 8));
    }

    public int a() {
        return this.f10908c - this.f10907b;
    }

    public v(byte[] bArr) {
        this.f10906a = bArr;
        this.f10908c = bArr.length;
    }

    public void a(u uVar, int i2) {
        a(uVar.f10902a, 0, i2);
        uVar.b(0);
    }

    public void a(byte[] bArr, int i2, int i3) {
        System.arraycopy(this.f10906a, this.f10907b, bArr, i2, i3);
        this.f10907b += i3;
    }

    public v(byte[] bArr, int i2) {
        this.f10906a = bArr;
        this.f10908c = i2;
    }

    public String a(int i2, Charset charset) {
        String str = new String(this.f10906a, this.f10907b, i2, charset);
        this.f10907b += i2;
        return str;
    }

    public String a(int i2) {
        if (i2 == 0) {
            return "";
        }
        int i3 = (this.f10907b + i2) - 1;
        String a2 = i0.a(this.f10906a, this.f10907b, (i3 >= this.f10908c || this.f10906a[i3] != 0) ? i2 : i2 - 1);
        this.f10907b += i2;
        return a2;
    }
}
