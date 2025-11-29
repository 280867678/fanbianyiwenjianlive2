package p063c.p118i.p119a.p120a.p129i2.p135j0;

import p063c.p118i.p119a.p120a.p129i2.AbstractC2042y;
import p063c.p118i.p119a.p120a.p129i2.C2045z;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2468v;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.i2.j0.d */
/* loaded from: classes.dex */
public final class C1903d implements AbstractC1906g {

    /* renamed from: a */
    private final long f8288a;

    /* renamed from: b */
    private final C2468v f8289b;

    /* renamed from: c */
    private final C2468v f8290c;

    /* renamed from: d */
    private long f8291d;

    public C1903d(long j, long j2, long j3) {
        this.f8291d = j;
        this.f8288a = j3;
        C2468v c2468v = new C2468v();
        this.f8289b = c2468v;
        C2468v c2468v2 = new C2468v();
        this.f8290c = c2468v2;
        c2468v.mo8987a(0L);
        c2468v2.mo8987a(j2);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p135j0.AbstractC1906g
    /* renamed from: a */
    public long mo7699a(long j) {
        return this.f8289b.mo8988b(C2458p0.m11954e(this.f8290c, j, true, true));
    }

    /* renamed from: b */
    public boolean mo7701b(long j) {
        C2468v c2468v = this.f8289b;
        return j - c2468v.mo8988b(c2468v.mo8989c() - 1) < 100000;
    }

    /* renamed from: c */
    public void mo7702c(long j, long j2) {
        if (mo7701b(j)) {
            return;
        }
        this.f8289b.mo8987a(j);
        this.f8290c.mo8987a(j2);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p135j0.AbstractC1906g
    /* renamed from: d */
    public long mo7700d() {
        return this.f8288a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void mo7703e(long j) {
        this.f8291d = j;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
    /* renamed from: f */
    public boolean mo7615f() {
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
    /* renamed from: h */
    public AbstractC2042y.C2043a mo7616h(long j) {
        int m11954e = C2458p0.m11954e(this.f8289b, j, true, true);
        C2045z c2045z = new C2045z(this.f8289b.mo8988b(m11954e), this.f8290c.mo8988b(m11954e));
        if (c2045z.f9027b == j || m11954e == this.f8289b.mo8989c() - 1) {
            return new AbstractC2042y.C2043a(c2045z);
        }
        int i = m11954e + 1;
        return new AbstractC2042y.C2043a(c2045z, new C2045z(this.f8289b.mo8988b(i), this.f8290c.mo8988b(i)));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
    /* renamed from: i */
    public long mo7617i() {
        return this.f8291d;
    }
}
