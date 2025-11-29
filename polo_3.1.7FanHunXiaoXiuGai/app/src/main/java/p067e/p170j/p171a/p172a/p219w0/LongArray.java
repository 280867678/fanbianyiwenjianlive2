package p067e.p170j.p171a.p172a.p219w0;

import java.util.Arrays;

/* renamed from: e.j.a.a.w0.p */
/* loaded from: classes.dex */
public final class LongArray {

    /* renamed from: a */
    public int f16444a;

    /* renamed from: b */
    public long[] f16445b;

    public LongArray() {
        this(32);
    }

    /* renamed from: a */
    public void m6179a(long j) {
        int i = this.f16444a;
        long[] jArr = this.f16445b;
        if (i == jArr.length) {
            this.f16445b = Arrays.copyOf(jArr, i * 2);
        }
        long[] jArr2 = this.f16445b;
        int i2 = this.f16444a;
        this.f16444a = i2 + 1;
        jArr2[i2] = j;
    }

    /* renamed from: b */
    public long[] m6178b() {
        return Arrays.copyOf(this.f16445b, this.f16444a);
    }

    public LongArray(int i) {
        this.f16445b = new long[i];
    }

    /* renamed from: a */
    public long m6180a(int i) {
        if (i >= 0 && i < this.f16444a) {
            return this.f16445b[i];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i + ", size is " + this.f16444a);
    }

    /* renamed from: a */
    public int m6181a() {
        return this.f16444a;
    }
}
