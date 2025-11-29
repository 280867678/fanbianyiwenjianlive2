package p063c.p118i.p119a.p120a.p151m2;

import android.util.Pair;
import com.google.android.exoplayer2.upstream.AbstractC4489f;
import com.google.android.exoplayer2.upstream.AbstractC4517l0;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.AbstractC2521y1;
import p063c.p118i.p119a.p120a.C1585a1;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.m2.z */
/* loaded from: classes.dex */
public final class C2285z extends AbstractC2232o<Void> {

    /* renamed from: j */
    private final AbstractC2198e0 f9766j;

    /* renamed from: k */
    private final boolean f9767k;

    /* renamed from: l */
    private final AbstractC2521y1.C2524c f9768l;

    /* renamed from: m */
    private final AbstractC2521y1.C2523b f9769m;

    /* renamed from: n */
    private C2286a f9770n;

    /* renamed from: o */
    private C2283y f9771o;

    /* renamed from: p */
    private boolean f9772p;

    /* renamed from: q */
    private boolean f9773q;

    /* renamed from: r */
    private boolean f9774r;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.m2.z$a */
    /* loaded from: classes.dex */
    public static final class C2286a extends AbstractC2251u {

        /* renamed from: c */
        public static final Object f9775c = new Object();

        /* renamed from: d */
        private final Object f9776d;

        /* renamed from: e */
        private final Object f9777e;

        private C2286a(AbstractC2521y1 abstractC2521y1, Object obj, Object obj2) {
            super(abstractC2521y1);
            this.f9776d = obj;
            this.f9777e = obj2;
        }

        /* renamed from: u */
        public static C2286a m11020u(C1585a1 c1585a1) {
            return new C2286a(new C2287b(c1585a1), AbstractC2521y1.C2524c.f10804a, f9775c);
        }

        /* renamed from: v */
        public static C2286a m11021v(AbstractC2521y1 abstractC2521y1, Object obj, Object obj2) {
            return new C2286a(abstractC2521y1, obj, obj2);
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2251u, p063c.p118i.p119a.p120a.AbstractC2521y1
        /* renamed from: b */
        public int mo7335b(Object obj) {
            Object obj2;
            AbstractC2521y1 abstractC2521y1 = this.f9638b;
            if (f9775c.equals(obj) && (obj2 = this.f9777e) != null) {
                obj = obj2;
            }
            return abstractC2521y1.mo7335b(obj);
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2251u, p063c.p118i.p119a.p120a.AbstractC2521y1
        /* renamed from: g */
        public AbstractC2521y1.C2523b mo7338g(int i, AbstractC2521y1.C2523b c2523b, boolean z) {
            this.f9638b.mo7338g(i, c2523b, z);
            if (C2458p0.m11948b(c2523b.f10799b, this.f9777e) && z) {
                c2523b.f10799b = f9775c;
            }
            return c2523b;
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2251u, p063c.p118i.p119a.p120a.AbstractC2521y1
        /* renamed from: m */
        public Object mo7341m(int i) {
            Object mo7341m = this.f9638b.mo7341m(i);
            return C2458p0.m11948b(mo7341m, this.f9777e) ? f9775c : mo7341m;
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2251u, p063c.p118i.p119a.p120a.AbstractC2521y1
        /* renamed from: o */
        public AbstractC2521y1.C2524c mo7342o(int i, AbstractC2521y1.C2524c c2524c, long j) {
            this.f9638b.mo7342o(i, c2524c, j);
            if (C2458p0.m11948b(c2524c.f10806c, this.f9776d)) {
                c2524c.f10806c = AbstractC2521y1.C2524c.f10804a;
            }
            return c2524c;
        }

        /* renamed from: t */
        public C2286a mo8546t(AbstractC2521y1 abstractC2521y1) {
            return new C2286a(abstractC2521y1, this.f9776d, this.f9777e);
        }
    }

    /* renamed from: c.i.a.a.m2.z$b */
    /* loaded from: classes.dex */
    public static final class C2287b extends AbstractC2521y1 {

        /* renamed from: b */
        private final C1585a1 f9778b;

        public C2287b(C1585a1 c1585a1) {
            this.f9778b = c1585a1;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
        /* renamed from: b */
        public int mo7335b(Object obj) {
            return obj == C2286a.f9775c ? 0 : -1;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
        /* renamed from: g */
        public AbstractC2521y1.C2523b mo7338g(int i, AbstractC2521y1.C2523b c2523b, boolean z) {
            Object obj = null;
            Integer num = z ? 0 : null;
            if (z) {
                obj = C2286a.f9775c;
            }
            return c2523b.mo9140o(num, obj, 0, -9223372036854775807L, 0L);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
        /* renamed from: i */
        public int mo8451i() {
            return 1;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
        /* renamed from: m */
        public Object mo7341m(int i) {
            return C2286a.f9775c;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
        /* renamed from: o */
        public AbstractC2521y1.C2524c mo7342o(int i, AbstractC2521y1.C2524c c2524c, long j) {
            c2524c.mo9149g(AbstractC2521y1.C2524c.f10804a, this.f9778b, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
            c2524c.f10817n = true;
            return c2524c;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
        /* renamed from: p */
        public int mo8452p() {
            return 1;
        }
    }

    public C2285z(AbstractC2198e0 abstractC2198e0, boolean z) {
        this.f9766j = abstractC2198e0;
        this.f9767k = z && abstractC2198e0.mo8308m();
        this.f9768l = new AbstractC2521y1.C2524c();
        this.f9769m = new AbstractC2521y1.C2523b();
        AbstractC2521y1 mo8310o = abstractC2198e0.mo8310o();
        if (mo8310o == null) {
            this.f9770n = C2286a.m11020u(abstractC2198e0.mo8305h());
            return;
        }
        this.f9770n = C2286a.m11021v(mo8310o, null, null);
        this.f9774r = true;
    }

    /* renamed from: L */
    private Object m11004L(Object obj) {
        return (this.f9770n.f9777e == null || !this.f9770n.f9777e.equals(obj)) ? obj : C2286a.f9775c;
    }

    /* renamed from: M */
    private Object m11005M(Object obj) {
        return (this.f9770n.f9777e == null || !obj.equals(C2286a.f9775c)) ? obj : this.f9770n.f9777e;
    }

    @RequiresNonNull({"unpreparedMaskingMediaPeriod"})
    /* renamed from: Q */
    private void m11006Q(long j) {
        C2283y c2283y = this.f9771o;
        int mo7335b = this.f9770n.mo7335b(c2283y.f9757a.f9413a);
        if (mo7335b == -1) {
            return;
        }
        long j2 = this.f9770n.mo9117f(mo7335b, this.f9769m).f10801d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        c2283y.mo8537v(j);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2232o, p063c.p118i.p119a.p120a.p151m2.AbstractC2218k
    /* renamed from: A */
    public void mo8377A(AbstractC4517l0 abstractC4517l0) {
        super.mo8377A(abstractC4517l0);
        if (!this.f9767k) {
            this.f9772p = true;
            mo8441J(null, this.f9766j);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2232o, p063c.p118i.p119a.p120a.p151m2.AbstractC2218k
    /* renamed from: C */
    public void mo8379C() {
        this.f9773q = false;
        this.f9772p = false;
        super.mo8379C();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: K */
    public C2283y mo8300a(AbstractC2198e0.C2199a c2199a, AbstractC4489f abstractC4489f, long j) {
        C2283y c2283y = new C2283y(c2199a, abstractC4489f, j);
        c2283y.mo8539x(this.f9766j);
        if (this.f9773q) {
            c2283y.mo8533a(c2199a.mo8313c(m11005M(c2199a.f9413a)));
        } else {
            this.f9771o = c2283y;
            if (!this.f9772p) {
                this.f9772p = true;
                mo8441J(null, this.f9766j);
            }
        }
        return c2283y;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2232o
    /* renamed from: N */
    public AbstractC2198e0.C2199a mo8436D(Void r1, AbstractC2198e0.C2199a c2199a) {
        return c2199a.mo8313c(m11004L(c2199a.f9413a));
    }

    /* renamed from: O */
    public AbstractC2521y1 mo8544O() {
        return this.f9770n;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x009a  */
    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2232o
    /* renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo8440I(Void r12, AbstractC2198e0 abstractC2198e0, AbstractC2521y1 abstractC2521y1) {
        long j;
        C2283y c2283y;
        AbstractC2198e0.C2199a mo8313c;
        if (this.f9773q) {
            this.f9770n = this.f9770n.mo8546t(abstractC2521y1);
            C2283y c2283y2 = this.f9771o;
            if (c2283y2 != null) {
                m11006Q(c2283y2.mo8534f());
            }
        } else if (abstractC2521y1.mo9122q()) {
            this.f9770n = this.f9774r ? this.f9770n.mo8546t(abstractC2521y1) : C2286a.m11021v(abstractC2521y1, AbstractC2521y1.C2524c.f10804a, C2286a.f9775c);
        } else {
            abstractC2521y1.mo9121n(0, this.f9768l);
            long mo9144c = this.f9768l.mo9144c();
            C2283y c2283y3 = this.f9771o;
            if (c2283y3 != null) {
                long mo8535l = c2283y3.mo8535l();
                if (mo8535l != 0) {
                    j = mo8535l;
                    AbstractC2521y1.C2524c c2524c = this.f9768l;
                    Object obj = c2524c.f10806c;
                    Pair<Object, Long> mo9119j = abstractC2521y1.mo9119j(c2524c, this.f9769m, 0, j);
                    Object obj2 = mo9119j.first;
                    long longValue = ((Long) mo9119j.second).longValue();
                    this.f9770n = !this.f9774r ? this.f9770n.mo8546t(abstractC2521y1) : C2286a.m11021v(abstractC2521y1, obj, obj2);
                    c2283y = this.f9771o;
                    if (c2283y != null) {
                        m11006Q(longValue);
                        AbstractC2198e0.C2199a c2199a = c2283y.f9757a;
                        mo8313c = c2199a.mo8313c(m11005M(c2199a.f9413a));
                        this.f9774r = true;
                        this.f9773q = true;
                        mo8378B(this.f9770n);
                        if (mo8313c != null) {
                            return;
                        }
                        ((C2283y) C2427f.m11766e(this.f9771o)).mo8533a(mo8313c);
                        return;
                    }
                }
            }
            j = mo9144c;
            AbstractC2521y1.C2524c c2524c2 = this.f9768l;
            Object obj3 = c2524c2.f10806c;
            Pair<Object, Long> mo9119j2 = abstractC2521y1.mo9119j(c2524c2, this.f9769m, 0, j);
            Object obj22 = mo9119j2.first;
            long longValue2 = ((Long) mo9119j2.second).longValue();
            this.f9770n = !this.f9774r ? this.f9770n.mo8546t(abstractC2521y1) : C2286a.m11021v(abstractC2521y1, obj3, obj22);
            c2283y = this.f9771o;
            if (c2283y != null) {
            }
        }
        mo8313c = null;
        this.f9774r = true;
        this.f9773q = true;
        mo8378B(this.f9770n);
        if (mo8313c != null) {
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: h */
    public C1585a1 mo8305h() {
        return this.f9766j.mo8305h();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2232o, p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: j */
    public void mo8307j() {
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: n */
    public void mo8309n(AbstractC2191b0 abstractC2191b0) {
        ((C2283y) abstractC2191b0).mo8538w();
        if (abstractC2191b0 == this.f9771o) {
            this.f9771o = null;
        }
    }
}
