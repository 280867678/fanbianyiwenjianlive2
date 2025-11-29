package p063c.p120j.p121a.p122a.p167p2;

import java.util.Arrays;

/* renamed from: c.j.a.a.p2.v */
/* loaded from: classes.dex */
public final class C2510v {

    /* renamed from: a */
    private int f10534a;

    /* renamed from: b */
    private long[] f10535b;

    public C2510v() {
        this(32);
    }

    public C2510v(int i) {
        this.f10535b = new long[i];
    }

    /* renamed from: a */
    public void m18301a(long j) {
        int i = this.f10534a;
        long[] jArr = this.f10535b;
        if (i == jArr.length) {
            this.f10535b = Arrays.copyOf(jArr, i * 2);
        }
        long[] jArr2 = this.f10535b;
        int i2 = this.f10534a;
        this.f10534a = i2 + 1;
        jArr2[i2] = j;
    }

    /* renamed from: b */
    public long m18300b(int i) {
        if (i < 0 || i >= this.f10534a) {
            int i2 = this.f10534a;
            StringBuilder sb = new StringBuilder(46);
            sb.append("Invalid index ");
            sb.append(i);
            sb.append(", size is ");
            sb.append(i2);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        return this.f10535b[i];
    }

    /* renamed from: c */
    public int m18299c() {
        return this.f10534a;
    }

    /* renamed from: d */
    public long[] m18298d() {
        return Arrays.copyOf(this.f10535b, this.f10534a);
    }
}
