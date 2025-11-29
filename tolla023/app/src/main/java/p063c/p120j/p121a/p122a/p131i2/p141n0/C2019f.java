package p063c.p120j.p121a.p122a.p131i2.p141n0;

import p063c.p120j.p121a.p122a.p124c2.C1732l;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1941j;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2062o;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2084y;
import p063c.p120j.p121a.p122a.p131i2.C2083x;
import p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2029i0;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;

/* renamed from: c.j.a.a.i2.n0.f */
/* loaded from: classes.dex */
public final class C2019f implements AbstractC1941j {

    /* renamed from: a */
    public static final AbstractC2062o f8658a = C2008a.f8617b;

    /* renamed from: b */
    private final C2022g f8659b = new C2022g();

    /* renamed from: c */
    private final C2461b0 f8660c = new C2461b0(2786);

    /* renamed from: d */
    private boolean f8661d;

    /* renamed from: a */
    public static /* synthetic */ AbstractC1941j[] m20120a() {
        return new AbstractC1941j[]{new C2019f()};
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: b */
    public void mo12771b(AbstractC1986l abstractC1986l) {
        this.f8659b.mo19981e(abstractC1986l, new AbstractC2029i0.C2033d(0, 1));
        abstractC1986l.mo12804o();
        abstractC1986l.mo12812i(new AbstractC2084y.C2086b(-9223372036854775807L));
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: c */
    public void mo12770c(long j, long j2) {
        this.f8661d = false;
        this.f8659b.mo19983c();
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0037, code lost:
        r8.mo19899k();
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0040, code lost:
        if ((r4 - r3) < 8192) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0042, code lost:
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
                abstractC1952k.mo19896o(c2461b0.m18611d(), 0, 6);
                c2461b0.m18616P(0);
                if (c2461b0.m18622J() != 2935) {
                    break;
                }
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                int m21105f = C1732l.m21105f(c2461b0.m18611d());
                if (m21105f == -1) {
                    return false;
                }
                abstractC1952k.mo19902g(m21105f - 6);
            }
            abstractC1952k.mo19902g(i2);
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: g */
    public int mo12767g(AbstractC1952k abstractC1952k, C2083x c2083x) {
        int read = abstractC1952k.read(this.f8660c.m18611d(), 0, 2786);
        if (read == -1) {
            return -1;
        }
        this.f8660c.m18616P(0);
        this.f8660c.m18617O(read);
        if (!this.f8661d) {
            this.f8659b.mo19980f(0L, 4);
            this.f8661d = true;
        }
        this.f8659b.mo19984b(this.f8660c);
        return 0;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    public void release() {
    }
}
