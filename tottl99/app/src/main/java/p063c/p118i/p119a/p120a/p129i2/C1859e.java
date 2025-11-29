package p063c.p118i.p119a.p120a.p129i2;

import java.util.Arrays;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2042y;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.i2.e */
/* loaded from: classes.dex */
public final class C1859e implements AbstractC2042y {

    /* renamed from: a */
    public final int f8021a;

    /* renamed from: b */
    public final int[] f8022b;

    /* renamed from: c */
    public final long[] f8023c;

    /* renamed from: d */
    public final long[] f8024d;

    /* renamed from: e */
    public final long[] f8025e;

    /* renamed from: f */
    private final long f8026f;

    public C1859e(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f8022b = iArr;
        this.f8023c = jArr;
        this.f8024d = jArr2;
        this.f8025e = jArr3;
        int length = iArr.length;
        this.f8021a = length;
        if (length > 0) {
            this.f8026f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f8026f = 0L;
        }
    }

    /* renamed from: b */
    public int mo7634b(long j) {
        return C2458p0.m11960h(this.f8025e, j, true, true);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
    /* renamed from: f */
    public boolean mo7615f() {
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
    /* renamed from: h */
    public AbstractC2042y.C2043a mo7616h(long j) {
        int mo7634b = mo7634b(j);
        C2045z c2045z = new C2045z(this.f8025e[mo7634b], this.f8023c[mo7634b]);
        if (c2045z.f9027b >= j || mo7634b == this.f8021a - 1) {
            return new AbstractC2042y.C2043a(c2045z);
        }
        int i = mo7634b + 1;
        return new AbstractC2042y.C2043a(c2045z, new C2045z(this.f8025e[i], this.f8023c[i]));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
    /* renamed from: i */
    public long mo7617i() {
        return this.f8026f;
    }

    public String toString() {
        int i = this.f8021a;
        String arrays = Arrays.toString(this.f8022b);
        String arrays2 = Arrays.toString(this.f8023c);
        String arrays3 = Arrays.toString(this.f8025e);
        String arrays4 = Arrays.toString(this.f8024d);
        StringBuilder sb = new StringBuilder(String.valueOf(arrays).length() + 71 + String.valueOf(arrays2).length() + String.valueOf(arrays3).length() + String.valueOf(arrays4).length());
        sb.append("ChunkIndex(length=");
        sb.append(i);
        sb.append(", sizes=");
        sb.append(arrays);
        sb.append(", offsets=");
        sb.append(arrays2);
        sb.append(", timeUs=");
        sb.append(arrays3);
        sb.append(", durationsUs=");
        sb.append(arrays4);
        sb.append(")");
        return sb.toString();
    }
}
