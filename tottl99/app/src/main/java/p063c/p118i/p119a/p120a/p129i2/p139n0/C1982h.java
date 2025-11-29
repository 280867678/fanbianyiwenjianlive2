package p063c.p118i.p119a.p120a.p129i2.p139n0;

import p063c.p118i.p119a.p120a.p122c2.C1693m;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1899j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2020o;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2042y;
import p063c.p118i.p119a.p120a.p129i2.C2041x;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1987i0;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;

/* renamed from: c.i.a.a.i2.n0.h */
/* loaded from: classes.dex */
public final class C1982h implements AbstractC1899j {

    /* renamed from: a */
    public static final AbstractC2020o f8653a = C1968b.f8592b;

    /* renamed from: b */
    private final C1986i f8654b = new C1986i();

    /* renamed from: c */
    private final C2419b0 f8655c = new C2419b0(16384);

    /* renamed from: d */
    private boolean f8656d;

    /* renamed from: a */
    public static /* synthetic */ AbstractC1899j[] m9546a() {
        return new AbstractC1899j[]{new C1982h()};
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: b */
    public void mo7636b(AbstractC1944l abstractC1944l) {
        this.f8654b.mo7781e(abstractC1944l, new AbstractC1987i0.C1991d(0, 1));
        abstractC1944l.mo7665o();
        abstractC1944l.mo7664i(new AbstractC2042y.C2044b(-9223372036854775807L));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: c */
    public void mo7637c(long j, long j2) {
        this.f8656d = false;
        this.f8654b.mo7779c();
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003d, code lost:
        r9.mo7650k();
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
        if ((r4 - r3) < 8192) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0048, code lost:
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
                abstractC1910k.mo7653o(c2419b0.mo8870d(), 0, 7);
                c2419b0.mo8865P(0);
                int mo8859J = c2419b0.mo8859J();
                if (mo8859J != 44096 && mo8859J != 44097) {
                    break;
                }
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                int m8144e = C1693m.m8144e(c2419b0.mo8870d(), mo8859J);
                if (m8144e == -1) {
                    return false;
                }
                abstractC1910k.mo7646g(m8144e - 7);
            }
            abstractC1910k.mo7646g(i2);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: g */
    public int mo7639g(AbstractC1910k abstractC1910k, C2041x c2041x) {
        int read = abstractC1910k.read(this.f8655c.mo8870d(), 0, 16384);
        if (read == -1) {
            return -1;
        }
        this.f8655c.mo8865P(0);
        this.f8655c.mo8864O(read);
        if (!this.f8656d) {
            this.f8654b.mo7782f(0L, 4);
            this.f8656d = true;
        }
        this.f8654b.mo7778b(this.f8655c);
        return 0;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    public void release() {
    }
}
