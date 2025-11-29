package e.j.a.a.m0.w;

import com.flurry.android.Constants;
import e.j.a.a.w0.e;

/* compiled from: VorbisBitArray.java */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f9518a;

    /* renamed from: b  reason: collision with root package name */
    public final int f9519b;

    /* renamed from: c  reason: collision with root package name */
    public int f9520c;

    /* renamed from: d  reason: collision with root package name */
    public int f9521d;

    public j(byte[] bArr) {
        this.f9518a = bArr;
        this.f9519b = bArr.length;
    }

    public int a(int i2) {
        int i3 = this.f9520c;
        int min = Math.min(i2, 8 - this.f9521d);
        int i4 = i3 + 1;
        int i5 = ((this.f9518a[i3] & Constants.UNKNOWN) >> this.f9521d) & (255 >> (8 - min));
        while (min < i2) {
            i4++;
            i5 |= (this.f9518a[i4] & Constants.UNKNOWN) << min;
            min += 8;
        }
        int i6 = i5 & ((-1) >>> (32 - i2));
        b(i2);
        return i6;
    }

    public void b(int i2) {
        int i3 = i2 / 8;
        this.f9520c += i3;
        this.f9521d += i2 - (i3 * 8);
        int i4 = this.f9521d;
        if (i4 > 7) {
            this.f9520c++;
            this.f9521d = i4 - 8;
        }
        a();
    }

    public boolean c() {
        boolean z = (((this.f9518a[this.f9520c] & Constants.UNKNOWN) >> this.f9521d) & 1) == 1;
        b(1);
        return z;
    }

    public final void a() {
        int i2;
        int i3 = this.f9520c;
        e.b(i3 >= 0 && (i3 < (i2 = this.f9519b) || (i3 == i2 && this.f9521d == 0)));
    }

    public int b() {
        return (this.f9520c * 8) + this.f9521d;
    }
}
