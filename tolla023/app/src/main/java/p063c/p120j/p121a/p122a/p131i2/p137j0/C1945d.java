package p063c.p120j.p121a.p122a.p131i2.p137j0;

import p063c.p120j.p121a.p122a.p131i2.AbstractC2084y;
import p063c.p120j.p121a.p122a.p131i2.C2087z;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2510v;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.a.a.i2.j0.d */
/* loaded from: classes.dex */
public final class C1945d implements AbstractC1948g {

    /* renamed from: a */
    private final long f8322a;

    /* renamed from: b */
    private final C2510v f8323b;

    /* renamed from: c */
    private final C2510v f8324c;

    /* renamed from: d */
    private long f8325d;

    public C1945d(long j, long j2, long j3) {
        this.f8325d = j;
        this.f8322a = j3;
        C2510v c2510v = new C2510v();
        this.f8323b = c2510v;
        C2510v c2510v2 = new C2510v();
        this.f8324c = c2510v2;
        c2510v.m18301a(0L);
        c2510v2.m18301a(j2);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p137j0.AbstractC1948g
    /* renamed from: a */
    public long mo20360a(long j) {
        return this.f8323b.m18300b(C2500p0.m18402e(this.f8324c, j, true, true));
    }

    /* renamed from: b */
    public boolean m20382b(long j) {
        C2510v c2510v = this.f8323b;
        return j - c2510v.m18300b(c2510v.m18299c() - 1) < 100000;
    }

    /* renamed from: c */
    public void m20381c(long j, long j2) {
        if (m20382b(j)) {
            return;
        }
        this.f8323b.m18301a(j);
        this.f8324c.m18301a(j2);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p137j0.AbstractC1948g
    /* renamed from: d */
    public long mo20357d() {
        return this.f8322a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m20380e(long j) {
        this.f8325d = j;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
    /* renamed from: f */
    public boolean mo19890f() {
        return true;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
    /* renamed from: h */
    public AbstractC2084y.C2085a mo19889h(long j) {
        int m18402e = C2500p0.m18402e(this.f8323b, j, true, true);
        C2087z c2087z = new C2087z(this.f8323b.m18300b(m18402e), this.f8324c.m18300b(m18402e));
        if (c2087z.f9061b == j || m18402e == this.f8323b.m18299c() - 1) {
            return new AbstractC2084y.C2085a(c2087z);
        }
        int i = m18402e + 1;
        return new AbstractC2084y.C2085a(c2087z, new C2087z(this.f8323b.m18300b(i), this.f8324c.m18300b(i)));
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
    /* renamed from: i */
    public long mo19888i() {
        return this.f8325d;
    }
}
