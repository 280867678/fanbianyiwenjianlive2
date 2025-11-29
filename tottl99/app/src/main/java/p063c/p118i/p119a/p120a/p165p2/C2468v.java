package p063c.p118i.p119a.p120a.p165p2;

import java.util.Arrays;

/* renamed from: c.i.a.a.p2.v */
/* loaded from: classes.dex */
public final class C2468v {

    /* renamed from: a */
    private int f10500a;

    /* renamed from: b */
    private long[] f10501b;

    public C2468v() {
        this(32);
    }

    public C2468v(int i) {
        this.f10501b = new long[i];
    }

    /* renamed from: a */
    public void mo8987a(long j) {
        int i = this.f10500a;
        long[] jArr = this.f10501b;
        if (i == jArr.length) {
            this.f10501b = Arrays.copyOf(jArr, i * 2);
        }
        long[] jArr2 = this.f10501b;
        int i2 = this.f10500a;
        this.f10500a = i2 + 1;
        jArr2[i2] = j;
    }

    /* renamed from: b */
    public long mo8988b(int i) {
        if (i < 0 || i >= this.f10500a) {
            int i2 = this.f10500a;
            StringBuilder sb = new StringBuilder(46);
            sb.append("Invalid index ");
            sb.append(i);
            sb.append(", size is ");
            sb.append(i2);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        return this.f10501b[i];
    }

    /* renamed from: c */
    public int mo8989c() {
        return this.f10500a;
    }

    /* renamed from: d */
    public long[] mo8990d() {
        return Arrays.copyOf(this.f10501b, this.f10500a);
    }
}
