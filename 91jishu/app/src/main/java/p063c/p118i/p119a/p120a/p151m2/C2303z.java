package p063c.p118i.p119a.p120a.p151m2;

import android.util.Pair;
import com.google.android.exoplayer2.upstream.AbstractC4511f;
import com.google.android.exoplayer2.upstream.AbstractC4539l0;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.AbstractC2539y1;
import p063c.p118i.p119a.p120a.C1603a1;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.m2.z */
/* loaded from: classes.dex */
public final class C2303z extends AbstractC2250o<Void> {

    /* renamed from: j */
    private final AbstractC2216e0 f9772j;

    /* renamed from: k */
    private final boolean f9773k;

    /* renamed from: l */
    private final AbstractC2539y1.C2542c f9774l;

    /* renamed from: m */
    private final AbstractC2539y1.C2541b f9775m;

    /* renamed from: n */
    private C2304a f9776n;

    /* renamed from: o */
    private C2301y f9777o;

    /* renamed from: p */
    private boolean f9778p;

    /* renamed from: q */
    private boolean f9779q;

    /* renamed from: r */
    private boolean f9780r;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.m2.z$a */
    /* loaded from: classes.dex */
    public static final class C2304a extends AbstractC2269u {

        /* renamed from: c */
        public static final Object f9781c = new Object();

        /* renamed from: d */
        private final Object f9782d;

        /* renamed from: e */
        private final Object f9783e;

        private C2304a(AbstractC2539y1 abstractC2539y1, Object obj, Object obj2) {
            super(abstractC2539y1);
            this.f9782d = obj;
            this.f9783e = obj2;
        }

        /* renamed from: u */
        public static C2304a m18169u(C1603a1 c1603a1) {
            return new C2304a(new C2305b(c1603a1), AbstractC2539y1.C2542c.f10810a, f9781c);
        }

        /* renamed from: v */
        public static C2304a m18168v(AbstractC2539y1 abstractC2539y1, Object obj, Object obj2) {
            return new C2304a(abstractC2539y1, obj, obj2);
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2269u, p063c.p118i.p119a.p120a.AbstractC2539y1
        /* renamed from: b */
        public int mo12226b(Object obj) {
            Object obj2;
            AbstractC2539y1 abstractC2539y1 = this.f9644b;
            if (f9781c.equals(obj) && (obj2 = this.f9783e) != null) {
                obj = obj2;
            }
            return abstractC2539y1.mo12226b(obj);
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2269u, p063c.p118i.p119a.p120a.AbstractC2539y1
        /* renamed from: g */
        public AbstractC2539y1.C2541b mo12225g(int i, AbstractC2539y1.C2541b c2541b, boolean z) {
            this.f9644b.mo12225g(i, c2541b, z);
            if (C2476p0.m17401b(c2541b.f10805b, this.f9783e) && z) {
                c2541b.f10805b = f9781c;
            }
            return c2541b;
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2269u, p063c.p118i.p119a.p120a.AbstractC2539y1
        /* renamed from: m */
        public Object mo12223m(int i) {
            Object mo12223m = this.f9644b.mo12223m(i);
            return C2476p0.m17401b(mo12223m, this.f9783e) ? f9781c : mo12223m;
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2269u, p063c.p118i.p119a.p120a.AbstractC2539y1
        /* renamed from: o */
        public AbstractC2539y1.C2542c mo12222o(int i, AbstractC2539y1.C2542c c2542c, long j) {
            this.f9644b.mo12222o(i, c2542c, j);
            if (C2476p0.m17401b(c2542c.f10812c, this.f9782d)) {
                c2542c.f10812c = AbstractC2539y1.C2542c.f10810a;
            }
            return c2542c;
        }

        /* renamed from: t */
        public C2304a m18170t(AbstractC2539y1 abstractC2539y1) {
            return new C2304a(abstractC2539y1, this.f9782d, this.f9783e);
        }
    }

    /* renamed from: c.i.a.a.m2.z$b */
    /* loaded from: classes.dex */
    public static final class C2305b extends AbstractC2539y1 {

        /* renamed from: b */
        private final C1603a1 f9784b;

        public C2305b(C1603a1 c1603a1) {
            this.f9784b = c1603a1;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
        /* renamed from: b */
        public int mo12226b(Object obj) {
            return obj == C2304a.f9781c ? 0 : -1;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
        /* renamed from: g */
        public AbstractC2539y1.C2541b mo12225g(int i, AbstractC2539y1.C2541b c2541b, boolean z) {
            Object obj = null;
            Integer num = z ? 0 : null;
            if (z) {
                obj = C2304a.f9781c;
            }
            return c2541b.m16806o(num, obj, 0, -9223372036854775807L, 0L);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
        /* renamed from: i */
        public int mo12224i() {
            return 1;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
        /* renamed from: m */
        public Object mo12223m(int i) {
            return C2304a.f9781c;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
        /* renamed from: o */
        public AbstractC2539y1.C2542c mo12222o(int i, AbstractC2539y1.C2542c c2542c, long j) {
            c2542c.m16798g(AbstractC2539y1.C2542c.f10810a, this.f9784b, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
            c2542c.f10823n = true;
            return c2542c;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
        /* renamed from: p */
        public int mo12221p() {
            return 1;
        }
    }

    public C2303z(AbstractC2216e0 abstractC2216e0, boolean z) {
        this.f9772j = abstractC2216e0;
        this.f9773k = z && abstractC2216e0.mo18192m();
        this.f9774l = new AbstractC2539y1.C2542c();
        this.f9775m = new AbstractC2539y1.C2541b();
        AbstractC2539y1 mo18191o = abstractC2216e0.mo18191o();
        if (mo18191o == null) {
            this.f9776n = C2304a.m18169u(abstractC2216e0.mo11741h());
            return;
        }
        this.f9776n = C2304a.m18168v(mo18191o, null, null);
        this.f9780r = true;
    }

    /* renamed from: L */
    private Object m18177L(Object obj) {
        return (this.f9776n.f9783e == null || !this.f9776n.f9783e.equals(obj)) ? obj : C2304a.f9781c;
    }

    /* renamed from: M */
    private Object m18176M(Object obj) {
        return (this.f9776n.f9783e == null || !obj.equals(C2304a.f9781c)) ? obj : this.f9776n.f9783e;
    }

    @RequiresNonNull({"unpreparedMaskingMediaPeriod"})
    /* renamed from: Q */
    private void m18172Q(long j) {
        C2301y c2301y = this.f9777o;
        int mo12226b = this.f9776n.mo12226b(c2301y.f9763a.f9419a);
        if (mo12226b == -1) {
            return;
        }
        long j2 = this.f9776n.m16828f(mo12226b, this.f9775m).f10807d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        c2301y.m18185v(j);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2250o, p063c.p118i.p119a.p120a.p151m2.AbstractC2236k
    /* renamed from: A */
    public void mo11751A(AbstractC4539l0 abstractC4539l0) {
        super.mo11751A(abstractC4539l0);
        if (!this.f9773k) {
            this.f9778p = true;
            m18286J(null, this.f9772j);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2250o, p063c.p118i.p119a.p120a.p151m2.AbstractC2236k
    /* renamed from: C */
    public void mo11750C() {
        this.f9779q = false;
        this.f9778p = false;
        super.mo11750C();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: K */
    public C2301y mo11742a(AbstractC2216e0.C2217a c2217a, AbstractC4511f abstractC4511f, long j) {
        C2301y c2301y = new C2301y(c2217a, abstractC4511f, j);
        c2301y.m18183x(this.f9772j);
        if (this.f9779q) {
            c2301y.m18190a(c2217a.m18474c(m18176M(c2217a.f9419a)));
        } else {
            this.f9777o = c2301y;
            if (!this.f9778p) {
                this.f9778p = true;
                m18286J(null, this.f9772j);
            }
        }
        return c2301y;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2250o
    /* renamed from: N */
    public AbstractC2216e0.C2217a mo18180D(Void r1, AbstractC2216e0.C2217a c2217a) {
        return c2217a.m18474c(m18177L(c2217a.f9419a));
    }

    /* renamed from: O */
    public AbstractC2539y1 m18174O() {
        return this.f9776n;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x009a  */
    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2250o
    /* renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo18179I(Void r12, AbstractC2216e0 abstractC2216e0, AbstractC2539y1 abstractC2539y1) {
        long j;
        C2301y c2301y;
        AbstractC2216e0.C2217a m18474c;
        if (this.f9779q) {
            this.f9776n = this.f9776n.m18170t(abstractC2539y1);
            C2301y c2301y2 = this.f9777o;
            if (c2301y2 != null) {
                m18172Q(c2301y2.m18189f());
            }
        } else if (abstractC2539y1.m16822q()) {
            this.f9776n = this.f9780r ? this.f9776n.m18170t(abstractC2539y1) : C2304a.m18168v(abstractC2539y1, AbstractC2539y1.C2542c.f10810a, C2304a.f9781c);
        } else {
            abstractC2539y1.m16823n(0, this.f9774l);
            long m16802c = this.f9774l.m16802c();
            C2301y c2301y3 = this.f9777o;
            if (c2301y3 != null) {
                long m18188l = c2301y3.m18188l();
                if (m18188l != 0) {
                    j = m18188l;
                    AbstractC2539y1.C2542c c2542c = this.f9774l;
                    Object obj = c2542c.f10812c;
                    Pair<Object, Long> m16826j = abstractC2539y1.m16826j(c2542c, this.f9775m, 0, j);
                    Object obj2 = m16826j.first;
                    long longValue = ((Long) m16826j.second).longValue();
                    this.f9776n = !this.f9780r ? this.f9776n.m18170t(abstractC2539y1) : C2304a.m18168v(abstractC2539y1, obj, obj2);
                    c2301y = this.f9777o;
                    if (c2301y != null) {
                        m18172Q(longValue);
                        AbstractC2216e0.C2217a c2217a = c2301y.f9763a;
                        m18474c = c2217a.m18474c(m18176M(c2217a.f9419a));
                        this.f9780r = true;
                        this.f9779q = true;
                        m18386B(this.f9776n);
                        if (m18474c != null) {
                            return;
                        }
                        ((C2301y) C2445f.m17560e(this.f9777o)).m18190a(m18474c);
                        return;
                    }
                }
            }
            j = m16802c;
            AbstractC2539y1.C2542c c2542c2 = this.f9774l;
            Object obj3 = c2542c2.f10812c;
            Pair<Object, Long> m16826j2 = abstractC2539y1.m16826j(c2542c2, this.f9775m, 0, j);
            Object obj22 = m16826j2.first;
            long longValue2 = ((Long) m16826j2.second).longValue();
            this.f9776n = !this.f9780r ? this.f9776n.m18170t(abstractC2539y1) : C2304a.m18168v(abstractC2539y1, obj3, obj22);
            c2301y = this.f9777o;
            if (c2301y != null) {
            }
        }
        m18474c = null;
        this.f9780r = true;
        this.f9779q = true;
        m18386B(this.f9776n);
        if (m18474c != null) {
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: h */
    public C1603a1 mo11741h() {
        return this.f9772j.mo11741h();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2250o, p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: j */
    public void mo11740j() {
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: n */
    public void mo11739n(AbstractC2209b0 abstractC2209b0) {
        ((C2301y) abstractC2209b0).m18184w();
        if (abstractC2209b0 == this.f9777o) {
            this.f9777o = null;
        }
    }
}
