package p063c.p120j.p121a.p122a.p131i2.p141n0;

import p063c.p120j.p121a.p122a.p124c2.C1735m;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1941j;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2062o;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2084y;
import p063c.p120j.p121a.p122a.p131i2.C2083x;
import p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2029i0;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;

/* renamed from: c.j.a.a.i2.n0.h */
/* loaded from: classes.dex */
public final class C2024h implements AbstractC1941j {

    /* renamed from: a */
    public static final AbstractC2062o f8687a = C2010b.f8626b;

    /* renamed from: b */
    private final C2028i f8688b = new C2028i();

    /* renamed from: c */
    private final C2461b0 f8689c = new C2461b0(16384);

    /* renamed from: d */
    private boolean f8690d;

    /* renamed from: a */
    public static /* synthetic */ AbstractC1941j[] m20106a() {
        return new AbstractC1941j[]{new C2024h()};
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: b */
    public void mo12771b(AbstractC1986l abstractC1986l) {
        this.f8688b.mo19981e(abstractC1986l, new AbstractC2029i0.C2033d(0, 1));
        abstractC1986l.mo12804o();
        abstractC1986l.mo12812i(new AbstractC2084y.C2086b(-9223372036854775807L));
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: c */
    public void mo12770c(long j, long j2) {
        this.f8690d = false;
        this.f8688b.mo19983c();
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003d, code lost:
        r9.mo19899k();
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
        if ((r4 - r3) < 8192) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0048, code lost:
        return false;
     */
    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo12768e(AbstractC1952k abstractC1952k) {
        C2461b0 c2461b0 = new C2461b0(10);
        int i = 0;
        while (true) {
            abstractC1952k.mo19896o(c2461b0.m18611d(), 0, 10);
            c2461b0.m18616P(0);
            if (c2461b0.m18625G() != 4801587) {
                break;
            }
            c2461b0.m18615Q(3);
            int m18629C = c2461b0.m18629C();
            i += m18629C + 10;
            abstractC1952k.mo19902g(m18629C);
        }
        abstractC1952k.mo19899k();
        abstractC1952k.mo19902g(i);
        int i2 = i;
        while (true) {
            int i3 = 0;
            while (true) {
                abstractC1952k.mo19896o(c2461b0.m18611d(), 0, 7);
                c2461b0.m18616P(0);
                int m18622J = c2461b0.m18622J();
                if (m18622J != 44096 && m18622J != 44097) {
                    break;
                }
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                int m21097e = C1735m.m21097e(c2461b0.m18611d(), m18622J);
                if (m21097e == -1) {
                    return false;
                }
                abstractC1952k.mo19902g(m21097e - 7);
            }
            abstractC1952k.mo19902g(i2);
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: g */
    public int mo12767g(AbstractC1952k abstractC1952k, C2083x c2083x) {
        int read = abstractC1952k.read(this.f8689c.m18611d(), 0, 16384);
        if (read == -1) {
            return -1;
        }
        this.f8689c.m18616P(0);
        this.f8689c.m18617O(read);
        if (!this.f8690d) {
            this.f8688b.mo19980f(0L, 4);
            this.f8690d = true;
        }
        this.f8688b.mo19984b(this.f8689c);
        return 0;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    public void release() {
    }
}
