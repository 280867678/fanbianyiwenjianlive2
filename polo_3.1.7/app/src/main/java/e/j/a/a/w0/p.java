package e.j.a.a.w0;

import java.util.Arrays;

/* compiled from: LongArray.java */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: a  reason: collision with root package name */
    public int f10880a;

    /* renamed from: b  reason: collision with root package name */
    public long[] f10881b;

    public p() {
        this(32);
    }

    public void a(long j) {
        int i2 = this.f10880a;
        long[] jArr = this.f10881b;
        if (i2 == jArr.length) {
            this.f10881b = Arrays.copyOf(jArr, i2 * 2);
        }
        long[] jArr2 = this.f10881b;
        int i3 = this.f10880a;
        this.f10880a = i3 + 1;
        jArr2[i3] = j;
    }

    public long[] b() {
        return Arrays.copyOf(this.f10881b, this.f10880a);
    }

    public p(int i2) {
        this.f10881b = new long[i2];
    }

    public long a(int i2) {
        if (i2 >= 0 && i2 < this.f10880a) {
            return this.f10881b[i2];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i2 + ", size is " + this.f10880a);
    }

    public int a() {
        return this.f10880a;
    }
}
