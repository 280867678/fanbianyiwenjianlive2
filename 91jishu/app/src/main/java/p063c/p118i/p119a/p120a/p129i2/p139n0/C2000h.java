package p063c.p118i.p119a.p120a.p129i2.p139n0;

import p063c.p118i.p119a.p120a.p122c2.C1711m;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1917j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2038o;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2060y;
import p063c.p118i.p119a.p120a.p129i2.C2059x;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2005i0;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;

/* renamed from: c.i.a.a.i2.n0.h */
/* loaded from: classes.dex */
public final class C2000h implements AbstractC1917j {

    /* renamed from: a */
    public static final AbstractC2038o f8659a = C1986b.f8598b;

    /* renamed from: b */
    private final C2004i f8660b = new C2004i();

    /* renamed from: c */
    private final C2437b0 f8661c = new C2437b0(16384);

    /* renamed from: d */
    private boolean f8662d;

    /* renamed from: a */
    public static /* synthetic */ AbstractC1917j[] m19099a() {
        return new AbstractC1917j[]{new C2000h()};
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: b */
    public void mo11861b(AbstractC1962l abstractC1962l) {
        this.f8660b.mo18974e(abstractC1962l, new AbstractC2005i0.C2009d(0, 1));
        abstractC1962l.mo11894o();
        abstractC1962l.mo11902i(new AbstractC2060y.C2062b(-9223372036854775807L));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: c */
    public void mo11860c(long j, long j2) {
        this.f8662d = false;
        this.f8660b.mo18976c();
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003d, code lost:
        r9.mo18892k();
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
        if ((r4 - r3) < 8192) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0048, code lost:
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
                abstractC1928k.mo18889o(c2437b0.m17604d(), 0, 7);
                c2437b0.m17609P(0);
                int m17615J = c2437b0.m17615J();
                if (m17615J != 44096 && m17615J != 44097) {
                    break;
                }
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                int m20090e = C1711m.m20090e(c2437b0.m17604d(), m17615J);
                if (m20090e == -1) {
                    return false;
                }
                abstractC1928k.mo18895g(m20090e - 7);
            }
            abstractC1928k.mo18895g(i2);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: g */
    public int mo11857g(AbstractC1928k abstractC1928k, C2059x c2059x) {
        int read = abstractC1928k.read(this.f8661c.m17604d(), 0, 16384);
        if (read == -1) {
            return -1;
        }
        this.f8661c.m17609P(0);
        this.f8661c.m17610O(read);
        if (!this.f8662d) {
            this.f8660b.mo18973f(0L, 4);
            this.f8662d = true;
        }
        this.f8660b.mo18977b(this.f8661c);
        return 0;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    public void release() {
    }
}
