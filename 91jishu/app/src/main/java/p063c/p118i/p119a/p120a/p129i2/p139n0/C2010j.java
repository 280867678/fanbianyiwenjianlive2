package p063c.p118i.p119a.p120a.p129i2.p139n0;

import java.io.EOFException;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1917j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2038o;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2060y;
import p063c.p118i.p119a.p120a.p129i2.C1880f;
import p063c.p118i.p119a.p120a.p129i2.C2059x;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2005i0;
import p063c.p118i.p119a.p120a.p165p2.C2435a0;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.i2.n0.j */
/* loaded from: classes.dex */
public final class C2010j implements AbstractC1917j {

    /* renamed from: a */
    public static final AbstractC2038o f8715a = C1989c.f8619b;

    /* renamed from: b */
    private final int f8716b;

    /* renamed from: c */
    private final C2012k f8717c;

    /* renamed from: d */
    private final C2437b0 f8718d;

    /* renamed from: e */
    private final C2437b0 f8719e;

    /* renamed from: f */
    private final C2435a0 f8720f;

    /* renamed from: g */
    private AbstractC1962l f8721g;

    /* renamed from: h */
    private long f8722h;

    /* renamed from: i */
    private long f8723i;

    /* renamed from: j */
    private int f8724j;

    /* renamed from: k */
    private boolean f8725k;

    /* renamed from: l */
    private boolean f8726l;

    /* renamed from: m */
    private boolean f8727m;

    public C2010j() {
        this(0);
    }

    public C2010j(int i) {
        this.f8716b = i;
        this.f8717c = new C2012k(true);
        this.f8718d = new C2437b0((int) IjkMediaMeta.FF_PROFILE_H264_INTRA);
        this.f8724j = -1;
        this.f8723i = -1L;
        C2437b0 c2437b0 = new C2437b0(10);
        this.f8719e = c2437b0;
        this.f8720f = new C2435a0(c2437b0.m17604d());
    }

    /* renamed from: a */
    private void m19069a(AbstractC1928k abstractC1928k) {
        int m17636h;
        if (this.f8725k) {
            return;
        }
        this.f8724j = -1;
        abstractC1928k.mo18892k();
        long j = 0;
        if (abstractC1928k.getPosition() == 0) {
            m19064j(abstractC1928k);
        }
        int i = 0;
        int i2 = 0;
        do {
            try {
                if (!abstractC1928k.mo18897e(this.f8719e.m17604d(), 0, 2, true)) {
                    break;
                }
                this.f8719e.m17609P(0);
                if (!C2012k.m19053m(this.f8719e.m17615J())) {
                    break;
                } else if (!abstractC1928k.mo18897e(this.f8719e.m17604d(), 0, 4, true)) {
                    break;
                } else {
                    this.f8720f.m17628p(14);
                    m17636h = this.f8720f.m17636h(13);
                    if (m17636h <= 6) {
                        this.f8725k = true;
                        throw new C1852h1("Malformed ADTS stream");
                    }
                    j += m17636h;
                    i2++;
                    if (i2 == 1000) {
                        break;
                    }
                }
            } catch (EOFException unused) {
            }
        } while (abstractC1928k.mo18890m(m17636h - 6, true));
        i = i2;
        abstractC1928k.mo18892k();
        if (i > 0) {
            this.f8724j = (int) (j / i);
        } else {
            this.f8724j = -1;
        }
        this.f8725k = true;
    }

    /* renamed from: d */
    private static int m19068d(int i, long j) {
        return (int) (((i * 8) * 1000000) / j);
    }

    /* renamed from: f */
    private AbstractC2060y m19067f(long j) {
        return new C1880f(j, this.f8723i, m19068d(this.f8724j, this.f8717c.m19055k()), this.f8724j);
    }

    /* renamed from: h */
    public static /* synthetic */ AbstractC1917j[] m19066h() {
        return new AbstractC1917j[]{new C2010j()};
    }

    @RequiresNonNull({"extractorOutput"})
    /* renamed from: i */
    private void m19065i(long j, boolean z, boolean z2) {
        if (this.f8727m) {
            return;
        }
        boolean z3 = z && this.f8724j > 0;
        if (z3 && this.f8717c.m19055k() == -9223372036854775807L && !z2) {
            return;
        }
        if (!z3 || this.f8717c.m19055k() == -9223372036854775807L) {
            this.f8721g.mo11902i(new AbstractC2060y.C2062b(-9223372036854775807L));
        } else {
            this.f8721g.mo11902i(m19067f(j));
        }
        this.f8727m = true;
    }

    /* renamed from: j */
    private int m19064j(AbstractC1928k abstractC1928k) {
        int i = 0;
        while (true) {
            abstractC1928k.mo18889o(this.f8719e.m17604d(), 0, 10);
            this.f8719e.m17609P(0);
            if (this.f8719e.m17618G() != 4801587) {
                break;
            }
            this.f8719e.m17608Q(3);
            int m17622C = this.f8719e.m17622C();
            i += m17622C + 10;
            abstractC1928k.mo18895g(m17622C);
        }
        abstractC1928k.mo18892k();
        abstractC1928k.mo18895g(i);
        if (this.f8723i == -1) {
            this.f8723i = i;
        }
        return i;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: b */
    public void mo11861b(AbstractC1962l abstractC1962l) {
        this.f8721g = abstractC1962l;
        this.f8717c.mo18974e(abstractC1962l, new AbstractC2005i0.C2009d(0, 1));
        abstractC1962l.mo11894o();
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: c */
    public void mo11860c(long j, long j2) {
        this.f8726l = false;
        this.f8717c.mo18976c();
        this.f8722h = j2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0023, code lost:
        r9.mo18892k();
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x002c, code lost:
        if ((r3 - r0) < 8192) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x002e, code lost:
        return false;
     */
    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo11858e(AbstractC1928k abstractC1928k) {
        int m19064j = m19064j(abstractC1928k);
        int i = m19064j;
        while (true) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                abstractC1928k.mo18889o(this.f8719e.m17604d(), 0, 2);
                this.f8719e.m17609P(0);
                if (!C2012k.m19053m(this.f8719e.m17615J())) {
                    break;
                }
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                abstractC1928k.mo18889o(this.f8719e.m17604d(), 0, 4);
                this.f8720f.m17628p(14);
                int m17636h = this.f8720f.m17636h(13);
                if (m17636h <= 6) {
                    return false;
                }
                abstractC1928k.mo18895g(m17636h - 6);
                i3 += m17636h;
            }
            abstractC1928k.mo18895g(i);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: g */
    public int mo11857g(AbstractC1928k abstractC1928k, C2059x c2059x) {
        C2445f.m17557h(this.f8721g);
        long mo18899b = abstractC1928k.mo18899b();
        boolean z = ((this.f8716b & 1) == 0 || mo18899b == -1) ? false : true;
        if (z) {
            m19069a(abstractC1928k);
        }
        int read = abstractC1928k.read(this.f8718d.m17604d(), 0, IjkMediaMeta.FF_PROFILE_H264_INTRA);
        boolean z2 = read == -1;
        m19065i(mo18899b, z, z2);
        if (z2) {
            return -1;
        }
        this.f8718d.m17609P(0);
        this.f8718d.m17610O(read);
        if (!this.f8726l) {
            this.f8717c.mo18973f(this.f8722h, 4);
            this.f8726l = true;
        }
        this.f8717c.mo18977b(this.f8718d);
        return 0;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    public void release() {
    }
}
