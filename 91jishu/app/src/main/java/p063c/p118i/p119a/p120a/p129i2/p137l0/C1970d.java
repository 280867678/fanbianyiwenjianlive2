package p063c.p118i.p119a.p120a.p129i2.p137l0;

import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1917j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2038o;
import p063c.p118i.p119a.p120a.p129i2.C2059x;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.i2.l0.d */
/* loaded from: classes.dex */
public class C1970d implements AbstractC1917j {

    /* renamed from: a */
    public static final AbstractC2038o f8534a = C1964a.f8514b;

    /* renamed from: b */
    private AbstractC1962l f8535b;

    /* renamed from: c */
    private AbstractC1975i f8536c;

    /* renamed from: d */
    private boolean f8537d;

    /* renamed from: a */
    public static /* synthetic */ AbstractC1917j[] m19177a() {
        return new AbstractC1917j[]{new C1970d()};
    }

    /* renamed from: d */
    private static C2437b0 m19176d(C2437b0 c2437b0) {
        c2437b0.m17609P(0);
        return c2437b0;
    }

    @EnsuresNonNullIf(expression = {"streamReader"}, result = true)
    /* renamed from: f */
    private boolean m19175f(AbstractC1928k abstractC1928k) {
        AbstractC1975i c1974h;
        C1972f c1972f = new C1972f();
        if (c1972f.m19167b(abstractC1928k, true) && (c1972f.f8544b & 2) == 2) {
            int min = Math.min(c1972f.f8551i, 8);
            C2437b0 c2437b0 = new C2437b0(min);
            abstractC1928k.mo18889o(c2437b0.m17604d(), 0, min);
            if (C1968c.m19179p(m19176d(c2437b0))) {
                c1974h = new C1968c();
            } else if (C1979j.m19141r(m19176d(c2437b0))) {
                c1974h = new C1979j();
            } else if (C1974h.m19162o(m19176d(c2437b0))) {
                c1974h = new C1974h();
            }
            this.f8536c = c1974h;
            return true;
        }
        return false;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: b */
    public void mo11861b(AbstractC1962l abstractC1962l) {
        this.f8535b = abstractC1962l;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: c */
    public void mo11860c(long j, long j2) {
        AbstractC1975i abstractC1975i = this.f8536c;
        if (abstractC1975i != null) {
            abstractC1975i.m19153m(j, j2);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: e */
    public boolean mo11858e(AbstractC1928k abstractC1928k) {
        try {
            return m19175f(abstractC1928k);
        } catch (C1852h1 unused) {
            return false;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: g */
    public int mo11857g(AbstractC1928k abstractC1928k, C2059x c2059x) {
        C2445f.m17557h(this.f8535b);
        if (this.f8536c == null) {
            if (!m19175f(abstractC1928k)) {
                throw new C1852h1("Failed to determine bitstream type");
            }
            abstractC1928k.mo18892k();
        }
        if (!this.f8537d) {
            AbstractC1867b0 mo11906f = this.f8535b.mo11906f(0, 1);
            this.f8535b.mo11894o();
            this.f8536c.m19158d(this.f8535b, mo11906f);
            this.f8537d = true;
        }
        return this.f8536c.m19157g(abstractC1928k, c2059x);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    public void release() {
    }
}
