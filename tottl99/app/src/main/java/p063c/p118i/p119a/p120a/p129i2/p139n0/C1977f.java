package p063c.p118i.p119a.p120a.p129i2.p139n0;

import p063c.p118i.p119a.p120a.p122c2.C1690l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1899j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2020o;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2042y;
import p063c.p118i.p119a.p120a.p129i2.C2041x;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1987i0;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;

/* renamed from: c.i.a.a.i2.n0.f */
/* loaded from: classes.dex */
public final class C1977f implements AbstractC1899j {

    /* renamed from: a */
    public static final AbstractC2020o f8624a = C1966a.f8583b;

    /* renamed from: b */
    private final C1980g f8625b = new C1980g();

    /* renamed from: c */
    private final C2419b0 f8626c = new C2419b0(2786);

    /* renamed from: d */
    private boolean f8627d;

    /* renamed from: a */
    public static /* synthetic */ AbstractC1899j[] m9521a() {
        return new AbstractC1899j[]{new C1977f()};
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: b */
    public void mo7636b(AbstractC1944l abstractC1944l) {
        this.f8625b.mo7781e(abstractC1944l, new AbstractC1987i0.C1991d(0, 1));
        abstractC1944l.mo7665o();
        abstractC1944l.mo7664i(new AbstractC2042y.C2044b(-9223372036854775807L));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: c */
    public void mo7637c(long j, long j2) {
        this.f8627d = false;
        this.f8625b.mo7779c();
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0037, code lost:
        r8.mo7650k();
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0040, code lost:
        if ((r4 - r3) < 8192) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0042, code lost:
        return false;
     */
    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo7638e(AbstractC1910k abstractC1910k) {
        C2419b0 c2419b0 = new C2419b0(10);
        int i = 0;
        while (true) {
            abstractC1910k.mo7653o(c2419b0.mo8870d(), 0, 10);
            c2419b0.mo8865P(0);
            if (c2419b0.mo8856G() != 4801587) {
                break;
            }
            c2419b0.mo8866Q(3);
            int mo8852C = c2419b0.mo8852C();
            i += mo8852C + 10;
            abstractC1910k.mo7646g(mo8852C);
        }
        abstractC1910k.mo7650k();
        abstractC1910k.mo7646g(i);
        int i2 = i;
        while (true) {
            int i3 = 0;
            while (true) {
                abstractC1910k.mo7653o(c2419b0.mo8870d(), 0, 6);
                c2419b0.mo8865P(0);
                if (c2419b0.mo8859J() != 2935) {
                    break;
                }
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                int m8136f = C1690l.m8136f(c2419b0.mo8870d());
                if (m8136f == -1) {
                    return false;
                }
                abstractC1910k.mo7646g(m8136f - 6);
            }
            abstractC1910k.mo7646g(i2);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: g */
    public int mo7639g(AbstractC1910k abstractC1910k, C2041x c2041x) {
        int read = abstractC1910k.read(this.f8626c.mo8870d(), 0, 2786);
        if (read == -1) {
            return -1;
        }
        this.f8626c.mo8865P(0);
        this.f8626c.mo8864O(read);
        if (!this.f8627d) {
            this.f8625b.mo7782f(0L, 4);
            this.f8627d = true;
        }
        this.f8625b.mo7778b(this.f8626c);
        return 0;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    public void release() {
    }
}
