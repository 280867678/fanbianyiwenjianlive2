package p063c.p120j.p121a.p122a.p131i2.p140m0;

import java.io.IOException;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1941j;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2084y;
import p063c.p120j.p121a.p122a.p131i2.C2083x;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.i2.m0.a */
/* loaded from: classes.dex */
public final class C2006a implements AbstractC1941j {

    /* renamed from: a */
    private final C2545v0 f8609a;

    /* renamed from: c */
    private AbstractC1891b0 f8611c;

    /* renamed from: e */
    private int f8613e;

    /* renamed from: f */
    private long f8614f;

    /* renamed from: g */
    private int f8615g;

    /* renamed from: h */
    private int f8616h;

    /* renamed from: b */
    private final C2461b0 f8610b = new C2461b0(9);

    /* renamed from: d */
    private int f8612d = 0;

    public C2006a(C2545v0 c2545v0) {
        this.f8609a = c2545v0;
    }

    /* renamed from: a */
    private boolean m20146a(AbstractC1952k abstractC1952k) {
        this.f8610b.m18620L(8);
        if (abstractC1952k.mo19905c(this.f8610b.m18611d(), 0, 8, true)) {
            if (this.f8610b.m18601n() != 1380139777) {
                throw new IOException("Input not RawCC");
            }
            this.f8613e = this.f8610b.m18628D();
            return true;
        }
        return false;
    }

    @RequiresNonNull({"trackOutput"})
    /* renamed from: d */
    private void m20145d(AbstractC1952k abstractC1952k) {
        while (this.f8615g > 0) {
            this.f8610b.m18620L(3);
            abstractC1952k.readFully(this.f8610b.m18611d(), 0, 3);
            this.f8611c.mo12791c(this.f8610b, 3);
            this.f8616h += 3;
            this.f8615g--;
        }
        int i = this.f8616h;
        if (i > 0) {
            this.f8611c.mo12785d(this.f8614f, 1, i, 0, null);
        }
    }

    /* renamed from: f */
    private boolean m20144f(AbstractC1952k abstractC1952k) {
        long m18592w;
        int i = this.f8613e;
        if (i == 0) {
            this.f8610b.m18620L(5);
            if (!abstractC1952k.mo19905c(this.f8610b.m18611d(), 0, 5, true)) {
                return false;
            }
            m18592w = (this.f8610b.m18626F() * 1000) / 45;
        } else if (i != 1) {
            int i2 = this.f8613e;
            StringBuilder sb = new StringBuilder(39);
            sb.append("Unsupported version number: ");
            sb.append(i2);
            throw new C1876h1(sb.toString());
        } else {
            this.f8610b.m18620L(9);
            if (!abstractC1952k.mo19905c(this.f8610b.m18611d(), 0, 9, true)) {
                return false;
            }
            m18592w = this.f8610b.m18592w();
        }
        this.f8614f = m18592w;
        this.f8615g = this.f8610b.m18628D();
        this.f8616h = 0;
        return true;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: b */
    public void mo12771b(AbstractC1986l abstractC1986l) {
        abstractC1986l.mo12812i(new AbstractC2084y.C2086b(-9223372036854775807L));
        AbstractC1891b0 mo12816f = abstractC1986l.mo12816f(0, 3);
        this.f8611c = mo12816f;
        mo12816f.mo12790e(this.f8609a);
        abstractC1986l.mo12804o();
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: c */
    public void mo12770c(long j, long j2) {
        this.f8612d = 0;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: e */
    public boolean mo12768e(AbstractC1952k abstractC1952k) {
        this.f8610b.m18620L(8);
        abstractC1952k.mo19896o(this.f8610b.m18611d(), 0, 8);
        return this.f8610b.m18601n() == 1380139777;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: g */
    public int mo12767g(AbstractC1952k abstractC1952k, C2083x c2083x) {
        C2469f.m18564h(this.f8611c);
        while (true) {
            int i = this.f8612d;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException();
                    }
                    m20145d(abstractC1952k);
                    this.f8612d = 1;
                    return 0;
                } else if (!m20144f(abstractC1952k)) {
                    this.f8612d = 0;
                    return -1;
                } else {
                    this.f8612d = 2;
                }
            } else if (!m20146a(abstractC1952k)) {
                return -1;
            } else {
                this.f8612d = 1;
            }
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    public void release() {
    }
}
