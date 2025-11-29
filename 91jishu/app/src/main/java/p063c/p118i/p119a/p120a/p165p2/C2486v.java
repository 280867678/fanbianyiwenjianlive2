package p063c.p118i.p119a.p120a.p165p2;

import java.util.Arrays;

/* renamed from: c.i.a.a.p2.v */
/* loaded from: classes.dex */
public final class C2486v {

    /* renamed from: a */
    private int f10506a;

    /* renamed from: b */
    private long[] f10507b;

    public C2486v() {
        this(32);
    }

    public C2486v(int i) {
        this.f10507b = new long[i];
    }

    /* renamed from: a */
    public void m17294a(long j) {
        int i = this.f10506a;
        long[] jArr = this.f10507b;
        if (i == jArr.length) {
            this.f10507b = Arrays.copyOf(jArr, i * 2);
        }
        long[] jArr2 = this.f10507b;
        int i2 = this.f10506a;
        this.f10506a = i2 + 1;
        jArr2[i2] = j;
    }

    /* renamed from: b */
    public long m17293b(int i) {
        if (i < 0 || i >= this.f10506a) {
            int i2 = this.f10506a;
            StringBuilder sb = new StringBuilder(46);
            sb.append("Invalid index ");
            sb.append(i);
            sb.append(", size is ");
            sb.append(i2);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        return this.f10507b[i];
    }

    /* renamed from: c */
    public int m17292c() {
        return this.f10506a;
    }

    /* renamed from: d */
    public long[] m17291d() {
        return Arrays.copyOf(this.f10507b, this.f10506a);
    }
}
