package p063c.p118i.p119a.p120a.p129i2.p139n0;

import p063c.p118i.p119a.p120a.p122c2.C1708l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1917j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2038o;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2060y;
import p063c.p118i.p119a.p120a.p129i2.C2059x;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2005i0;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;

/* renamed from: c.i.a.a.i2.n0.f */
/* loaded from: classes.dex */
public final class C1995f implements AbstractC1917j {

    /* renamed from: a */
    public static final AbstractC2038o f8630a = C1984a.f8589b;

    /* renamed from: b */
    private final C1998g f8631b = new C1998g();

    /* renamed from: c */
    private final C2437b0 f8632c = new C2437b0(2786);

    /* renamed from: d */
    private boolean f8633d;

    /* renamed from: a */
    public static /* synthetic */ AbstractC1917j[] m19113a() {
        return new AbstractC1917j[]{new C1995f()};
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: b */
    public void mo11861b(AbstractC1962l abstractC1962l) {
        this.f8631b.mo18974e(abstractC1962l, new AbstractC2005i0.C2009d(0, 1));
        abstractC1962l.mo11894o();
        abstractC1962l.mo11902i(new AbstractC2060y.C2062b(-9223372036854775807L));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: c */
    public void mo11860c(long j, long j2) {
        this.f8633d = false;
        this.f8631b.mo18976c();
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0037, code lost:
        r8.mo18892k();
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0040, code lost:
        if ((r4 - r3) < 8192) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0042, code lost:
        return false;
     */
    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo11858e(AbstractC1928k abstractC1928k) {
        C2437b0 c2437b0 = new C2437b0(10);
        int i = 0;
        while (true) {
            abstractC1928k.mo18889o(c2437b0.m17604d(), 0, 10);
            c2437b0.m17609P(0);
            if (c2437b0.m17618G() != 4801587) {
                break;
            }
            c2437b0.m17608Q(3);
            int m17622C = c2437b0.m17622C();
            i += m17622C + 10;
            abstractC1928k.mo18895g(m17622C);
        }
        abstractC1928k.mo18892k();
        abstractC1928k.mo18895g(i);
        int i2 = i;
        while (true) {
            int i3 = 0;
            while (true) {
                abstractC1928k.mo18889o(c2437b0.m17604d(), 0, 6);
                c2437b0.m17609P(0);
                if (c2437b0.m17615J() != 2935) {
                    break;
                }
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                int m20098f = C1708l.m20098f(c2437b0.m17604d());
                if (m20098f == -1) {
                    return false;
                }
                abstractC1928k.mo18895g(m20098f - 6);
            }
            abstractC1928k.mo18895g(i2);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: g */
    public int mo11857g(AbstractC1928k abstractC1928k, C2059x c2059x) {
        int read = abstractC1928k.read(this.f8632c.m17604d(), 0, 2786);
        if (read == -1) {
            return -1;
        }
        this.f8632c.m17609P(0);
        this.f8632c.m17610O(read);
        if (!this.f8633d) {
            this.f8631b.mo18973f(0L, 4);
            this.f8633d = true;
        }
        this.f8631b.mo18977b(this.f8632c);
        return 0;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    public void release() {
    }
}
