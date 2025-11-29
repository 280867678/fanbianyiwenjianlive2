package p063c.p120j.p121a.p122a.p153m2;

import android.util.Pair;
import com.google.android.exoplayer2.upstream.AbstractC4584f;
import com.google.android.exoplayer2.upstream.AbstractC4612l0;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p120j.p121a.p122a.AbstractC2563y1;
import p063c.p120j.p121a.p122a.C1627a1;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.m2.z */
/* loaded from: classes.dex */
public final class C2327z extends AbstractC2274o<Void> {

    /* renamed from: j */
    private final AbstractC2240e0 f9800j;

    /* renamed from: k */
    private final boolean f9801k;

    /* renamed from: l */
    private final AbstractC2563y1.C2566c f9802l;

    /* renamed from: m */
    private final AbstractC2563y1.C2565b f9803m;

    /* renamed from: n */
    private C2328a f9804n;

    /* renamed from: o */
    private C2325y f9805o;

    /* renamed from: p */
    private boolean f9806p;

    /* renamed from: q */
    private boolean f9807q;

    /* renamed from: r */
    private boolean f9808r;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.m2.z$a */
    /* loaded from: classes.dex */
    public static final class C2328a extends AbstractC2293u {

        /* renamed from: c */
        public static final Object f9809c = new Object();

        /* renamed from: d */
        private final Object f9810d;

        /* renamed from: e */
        private final Object f9811e;

        private C2328a(AbstractC2563y1 abstractC2563y1, Object obj, Object obj2) {
            super(abstractC2563y1);
            this.f9810d = obj;
            this.f9811e = obj2;
        }

        /* renamed from: u */
        public static C2328a m19176u(C1627a1 c1627a1) {
            return new C2328a(new C2329b(c1627a1), AbstractC2563y1.C2566c.f10838a, f9809c);
        }

        /* renamed from: v */
        public static C2328a m19175v(AbstractC2563y1 abstractC2563y1, Object obj, Object obj2) {
            return new C2328a(abstractC2563y1, obj, obj2);
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2293u, p063c.p120j.p121a.p122a.AbstractC2563y1
        /* renamed from: b */
        public int mo13136b(Object obj) {
            Object obj2;
            AbstractC2563y1 abstractC2563y1 = this.f9672b;
            if (f9809c.equals(obj) && (obj2 = this.f9811e) != null) {
                obj = obj2;
            }
            return abstractC2563y1.mo13136b(obj);
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2293u, p063c.p120j.p121a.p122a.AbstractC2563y1
        /* renamed from: g */
        public AbstractC2563y1.C2565b mo13135g(int i, AbstractC2563y1.C2565b c2565b, boolean z) {
            this.f9672b.mo13135g(i, c2565b, z);
            if (C2500p0.m18408b(c2565b.f10833b, this.f9811e) && z) {
                c2565b.f10833b = f9809c;
            }
            return c2565b;
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2293u, p063c.p120j.p121a.p122a.AbstractC2563y1
        /* renamed from: m */
        public Object mo13133m(int i) {
            Object mo13133m = this.f9672b.mo13133m(i);
            return C2500p0.m18408b(mo13133m, this.f9811e) ? f9809c : mo13133m;
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2293u, p063c.p120j.p121a.p122a.AbstractC2563y1
        /* renamed from: o */
        public AbstractC2563y1.C2566c mo13132o(int i, AbstractC2563y1.C2566c c2566c, long j) {
            this.f9672b.mo13132o(i, c2566c, j);
            if (C2500p0.m18408b(c2566c.f10840c, this.f9810d)) {
                c2566c.f10840c = AbstractC2563y1.C2566c.f10838a;
            }
            return c2566c;
        }

        /* renamed from: t */
        public C2328a m19177t(AbstractC2563y1 abstractC2563y1) {
            return new C2328a(abstractC2563y1, this.f9810d, this.f9811e);
        }
    }

    /* renamed from: c.j.a.a.m2.z$b */
    /* loaded from: classes.dex */
    public static final class C2329b extends AbstractC2563y1 {

        /* renamed from: b */
        private final C1627a1 f9812b;

        public C2329b(C1627a1 c1627a1) {
            this.f9812b = c1627a1;
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
        /* renamed from: b */
        public int mo13136b(Object obj) {
            return obj == C2328a.f9809c ? 0 : -1;
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
        /* renamed from: g */
        public AbstractC2563y1.C2565b mo13135g(int i, AbstractC2563y1.C2565b c2565b, boolean z) {
            Object obj = null;
            Integer num = z ? 0 : null;
            if (z) {
                obj = C2328a.f9809c;
            }
            return c2565b.m17813o(num, obj, 0, -9223372036854775807L, 0L);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
        /* renamed from: i */
        public int mo13134i() {
            return 1;
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
        /* renamed from: m */
        public Object mo13133m(int i) {
            return C2328a.f9809c;
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
        /* renamed from: o */
        public AbstractC2563y1.C2566c mo13132o(int i, AbstractC2563y1.C2566c c2566c, long j) {
            c2566c.m17805g(AbstractC2563y1.C2566c.f10838a, this.f9812b, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
            c2566c.f10851n = true;
            return c2566c;
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
        /* renamed from: p */
        public int mo13131p() {
            return 1;
        }
    }

    public C2327z(AbstractC2240e0 abstractC2240e0, boolean z) {
        this.f9800j = abstractC2240e0;
        this.f9801k = z && abstractC2240e0.mo19199m();
        this.f9802l = new AbstractC2563y1.C2566c();
        this.f9803m = new AbstractC2563y1.C2565b();
        AbstractC2563y1 mo19198o = abstractC2240e0.mo19198o();
        if (mo19198o == null) {
            this.f9804n = C2328a.m19176u(abstractC2240e0.mo12651h());
            return;
        }
        this.f9804n = C2328a.m19175v(mo19198o, null, null);
        this.f9808r = true;
    }

    /* renamed from: L */
    private Object m19184L(Object obj) {
        return (this.f9804n.f9811e == null || !this.f9804n.f9811e.equals(obj)) ? obj : C2328a.f9809c;
    }

    /* renamed from: M */
    private Object m19183M(Object obj) {
        return (this.f9804n.f9811e == null || !obj.equals(C2328a.f9809c)) ? obj : this.f9804n.f9811e;
    }

    @RequiresNonNull({"unpreparedMaskingMediaPeriod"})
    /* renamed from: Q */
    private void m19179Q(long j) {
        C2325y c2325y = this.f9805o;
        int mo13136b = this.f9804n.mo13136b(c2325y.f9791a.f9447a);
        if (mo13136b == -1) {
            return;
        }
        long j2 = this.f9804n.m17835f(mo13136b, this.f9803m).f10835d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        c2325y.m19192v(j);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2274o, p063c.p120j.p121a.p122a.p153m2.AbstractC2260k
    /* renamed from: A */
    public void mo12661A(AbstractC4612l0 abstractC4612l0) {
        super.mo12661A(abstractC4612l0);
        if (!this.f9801k) {
            this.f9806p = true;
            m19293J(null, this.f9800j);
        }
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2274o, p063c.p120j.p121a.p122a.p153m2.AbstractC2260k
    /* renamed from: C */
    public void mo12660C() {
        this.f9807q = false;
        this.f9806p = false;
        super.mo12660C();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: K */
    public C2325y mo12652a(AbstractC2240e0.C2241a c2241a, AbstractC4584f abstractC4584f, long j) {
        C2325y c2325y = new C2325y(c2241a, abstractC4584f, j);
        c2325y.m19190x(this.f9800j);
        if (this.f9807q) {
            c2325y.m19197a(c2241a.m19481c(m19183M(c2241a.f9447a)));
        } else {
            this.f9805o = c2325y;
            if (!this.f9806p) {
                this.f9806p = true;
                m19293J(null, this.f9800j);
            }
        }
        return c2325y;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2274o
    /* renamed from: N */
    public AbstractC2240e0.C2241a mo19187D(Void r1, AbstractC2240e0.C2241a c2241a) {
        return c2241a.m19481c(m19184L(c2241a.f9447a));
    }

    /* renamed from: O */
    public AbstractC2563y1 m19181O() {
        return this.f9804n;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x009a  */
    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2274o
    /* renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo19186I(Void r12, AbstractC2240e0 abstractC2240e0, AbstractC2563y1 abstractC2563y1) {
        long j;
        C2325y c2325y;
        AbstractC2240e0.C2241a m19481c;
        if (this.f9807q) {
            this.f9804n = this.f9804n.m19177t(abstractC2563y1);
            C2325y c2325y2 = this.f9805o;
            if (c2325y2 != null) {
                m19179Q(c2325y2.m19196f());
            }
        } else if (abstractC2563y1.m17829q()) {
            this.f9804n = this.f9808r ? this.f9804n.m19177t(abstractC2563y1) : C2328a.m19175v(abstractC2563y1, AbstractC2563y1.C2566c.f10838a, C2328a.f9809c);
        } else {
            abstractC2563y1.m17830n(0, this.f9802l);
            long m17809c = this.f9802l.m17809c();
            C2325y c2325y3 = this.f9805o;
            if (c2325y3 != null) {
                long m19195l = c2325y3.m19195l();
                if (m19195l != 0) {
                    j = m19195l;
                    AbstractC2563y1.C2566c c2566c = this.f9802l;
                    Object obj = c2566c.f10840c;
                    Pair<Object, Long> m17833j = abstractC2563y1.m17833j(c2566c, this.f9803m, 0, j);
                    Object obj2 = m17833j.first;
                    long longValue = ((Long) m17833j.second).longValue();
                    this.f9804n = !this.f9808r ? this.f9804n.m19177t(abstractC2563y1) : C2328a.m19175v(abstractC2563y1, obj, obj2);
                    c2325y = this.f9805o;
                    if (c2325y != null) {
                        m19179Q(longValue);
                        AbstractC2240e0.C2241a c2241a = c2325y.f9791a;
                        m19481c = c2241a.m19481c(m19183M(c2241a.f9447a));
                        this.f9808r = true;
                        this.f9807q = true;
                        m19393B(this.f9804n);
                        if (m19481c != null) {
                            return;
                        }
                        ((C2325y) C2469f.m18567e(this.f9805o)).m19197a(m19481c);
                        return;
                    }
                }
            }
            j = m17809c;
            AbstractC2563y1.C2566c c2566c2 = this.f9802l;
            Object obj3 = c2566c2.f10840c;
            Pair<Object, Long> m17833j2 = abstractC2563y1.m17833j(c2566c2, this.f9803m, 0, j);
            Object obj22 = m17833j2.first;
            long longValue2 = ((Long) m17833j2.second).longValue();
            this.f9804n = !this.f9808r ? this.f9804n.m19177t(abstractC2563y1) : C2328a.m19175v(abstractC2563y1, obj3, obj22);
            c2325y = this.f9805o;
            if (c2325y != null) {
            }
        }
        m19481c = null;
        this.f9808r = true;
        this.f9807q = true;
        m19393B(this.f9804n);
        if (m19481c != null) {
        }
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: h */
    public C1627a1 mo12651h() {
        return this.f9800j.mo12651h();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2274o, p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: j */
    public void mo12650j() {
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: n */
    public void mo12649n(AbstractC2233b0 abstractC2233b0) {
        ((C2325y) abstractC2233b0).m19191w();
        if (abstractC2233b0 == this.f9805o) {
            this.f9805o = null;
        }
    }
}
