package p063c.p118i.p119a.p120a.p129i2;

import p063c.p118i.p119a.p120a.p129i2.AbstractC2042y;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.i2.w */
/* loaded from: classes.dex */
public final class C2040w implements AbstractC2042y {

    /* renamed from: a */
    private final long[] f9017a;

    /* renamed from: b */
    private final long[] f9018b;

    /* renamed from: c */
    private final long f9019c;

    /* renamed from: d */
    private final boolean f9020d;

    public C2040w(long[] jArr, long[] jArr2, long j) {
        C2427f.m11762a(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z = length > 0;
        this.f9020d = z;
        if (!z || jArr2[0] <= 0) {
            this.f9017a = jArr;
            this.f9018b = jArr2;
        } else {
            int i = length + 1;
            long[] jArr3 = new long[i];
            this.f9017a = jArr3;
            long[] jArr4 = new long[i];
            this.f9018b = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.f9019c = j;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
    /* renamed from: f */
    public boolean mo7615f() {
        return this.f9020d;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
    /* renamed from: h */
    public AbstractC2042y.C2043a mo7616h(long j) {
        if (!this.f9020d) {
            return new AbstractC2042y.C2043a(C2045z.f9026a);
        }
        int m11960h = C2458p0.m11960h(this.f9018b, j, true, true);
        C2045z c2045z = new C2045z(this.f9018b[m11960h], this.f9017a[m11960h]);
        if (c2045z.f9027b == j || m11960h == this.f9018b.length - 1) {
            return new AbstractC2042y.C2043a(c2045z);
        }
        int i = m11960h + 1;
        return new AbstractC2042y.C2043a(c2045z, new C2045z(this.f9018b[i], this.f9017a[i]));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
    /* renamed from: i */
    public long mo7617i() {
        return this.f9019c;
    }
}
