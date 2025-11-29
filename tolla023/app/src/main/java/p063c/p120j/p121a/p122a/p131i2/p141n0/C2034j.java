package p063c.p120j.p121a.p122a.p131i2.p141n0;

import java.io.EOFException;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1941j;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2062o;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2084y;
import p063c.p120j.p121a.p122a.p131i2.C1904f;
import p063c.p120j.p121a.p122a.p131i2.C2083x;
import p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2029i0;
import p063c.p120j.p121a.p122a.p167p2.C2459a0;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.j.a.a.i2.n0.j */
/* loaded from: classes.dex */
public final class C2034j implements AbstractC1941j {

    /* renamed from: a */
    public static final AbstractC2062o f8743a = C2013c.f8647b;

    /* renamed from: b */
    private final int f8744b;

    /* renamed from: c */
    private final C2036k f8745c;

    /* renamed from: d */
    private final C2461b0 f8746d;

    /* renamed from: e */
    private final C2461b0 f8747e;

    /* renamed from: f */
    private final C2459a0 f8748f;

    /* renamed from: g */
    private AbstractC1986l f8749g;

    /* renamed from: h */
    private long f8750h;

    /* renamed from: i */
    private long f8751i;

    /* renamed from: j */
    private int f8752j;

    /* renamed from: k */
    private boolean f8753k;

    /* renamed from: l */
    private boolean f8754l;

    /* renamed from: m */
    private boolean f8755m;

    public C2034j() {
        this(0);
    }

    public C2034j(int i) {
        this.f8744b = i;
        this.f8745c = new C2036k(true);
        this.f8746d = new C2461b0((int) IjkMediaMeta.FF_PROFILE_H264_INTRA);
        this.f8752j = -1;
        this.f8751i = -1L;
        C2461b0 c2461b0 = new C2461b0(10);
        this.f8747e = c2461b0;
        this.f8748f = new C2459a0(c2461b0.m18611d());
    }

    /* renamed from: a */
    private void m20076a(AbstractC1952k abstractC1952k) {
        int m18643h;
        if (this.f8753k) {
            return;
        }
        this.f8752j = -1;
        abstractC1952k.mo19899k();
        long j = 0;
        if (abstractC1952k.getPosition() == 0) {
            m20071j(abstractC1952k);
        }
        int i = 0;
        int i2 = 0;
        do {
            try {
                if (!abstractC1952k.mo19904e(this.f8747e.m18611d(), 0, 2, true)) {
                    break;
                }
                this.f8747e.m18616P(0);
                if (!C2036k.m20060m(this.f8747e.m18622J())) {
                    break;
                } else if (!abstractC1952k.mo19904e(this.f8747e.m18611d(), 0, 4, true)) {
                    break;
                } else {
                    this.f8748f.m18635p(14);
                    m18643h = this.f8748f.m18643h(13);
                    if (m18643h <= 6) {
                        this.f8753k = true;
                        throw new C1876h1("Malformed ADTS stream");
                    }
                    j += m18643h;
                    i2++;
                    if (i2 == 1000) {
                        break;
                    }
                }
            } catch (EOFException unused) {
            }
        } while (abstractC1952k.mo19897m(m18643h - 6, true));
        i = i2;
        abstractC1952k.mo19899k();
        if (i > 0) {
            this.f8752j = (int) (j / i);
        } else {
            this.f8752j = -1;
        }
        this.f8753k = true;
    }

    /* renamed from: d */
    private static int m20075d(int i, long j) {
        return (int) (((i * 8) * 1000000) / j);
    }

    /* renamed from: f */
    private AbstractC2084y m20074f(long j) {
        return new C1904f(j, this.f8751i, m20075d(this.f8752j, this.f8745c.m20062k()), this.f8752j);
    }

    /* renamed from: h */
    public static /* synthetic */ AbstractC1941j[] m20073h() {
        return new AbstractC1941j[]{new C2034j()};
    }

    @RequiresNonNull({"extractorOutput"})
    /* renamed from: i */
    private void m20072i(long j, boolean z, boolean z2) {
        if (this.f8755m) {
            return;
        }
        boolean z3 = z && this.f8752j > 0;
        if (z3 && this.f8745c.m20062k() == -9223372036854775807L && !z2) {
            return;
        }
        if (!z3 || this.f8745c.m20062k() == -9223372036854775807L) {
            this.f8749g.mo12812i(new AbstractC2084y.C2086b(-9223372036854775807L));
        } else {
            this.f8749g.mo12812i(m20074f(j));
        }
        this.f8755m = true;
    }

    /* renamed from: j */
    private int m20071j(AbstractC1952k abstractC1952k) {
        int i = 0;
        while (true) {
            abstractC1952k.mo19896o(this.f8747e.m18611d(), 0, 10);
            this.f8747e.m18616P(0);
            if (this.f8747e.m18625G() != 4801587) {
                break;
            }
            this.f8747e.m18615Q(3);
            int m18629C = this.f8747e.m18629C();
            i += m18629C + 10;
            abstractC1952k.mo19902g(m18629C);
        }
        abstractC1952k.mo19899k();
        abstractC1952k.mo19902g(i);
        if (this.f8751i == -1) {
            this.f8751i = i;
        }
        return i;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: b */
    public void mo12771b(AbstractC1986l abstractC1986l) {
        this.f8749g = abstractC1986l;
        this.f8745c.mo19981e(abstractC1986l, new AbstractC2029i0.C2033d(0, 1));
        abstractC1986l.mo12804o();
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: c */
    public void mo12770c(long j, long j2) {
        this.f8754l = false;
        this.f8745c.mo19983c();
        this.f8750h = j2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0023, code lost:
        r9.mo19899k();
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x002c, code lost:
        if ((r3 - r0) < 8192) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x002e, code lost:
        return false;
     */
    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo12768e(AbstractC1952k abstractC1952k) {
        int m20071j = m20071j(abstractC1952k);
        int i = m20071j;
        while (true) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                abstractC1952k.mo19896o(this.f8747e.m18611d(), 0, 2);
                this.f8747e.m18616P(0);
                if (!C2036k.m20060m(this.f8747e.m18622J())) {
                    break;
                }
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                abstractC1952k.mo19896o(this.f8747e.m18611d(), 0, 4);
                this.f8748f.m18635p(14);
                int m18643h = this.f8748f.m18643h(13);
                if (m18643h <= 6) {
                    return false;
                }
                abstractC1952k.mo19902g(m18643h - 6);
                i3 += m18643h;
            }
            abstractC1952k.mo19902g(i);
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: g */
    public int mo12767g(AbstractC1952k abstractC1952k, C2083x c2083x) {
        C2469f.m18564h(this.f8749g);
        long mo19906b = abstractC1952k.mo19906b();
        boolean z = ((this.f8744b & 1) == 0 || mo19906b == -1) ? false : true;
        if (z) {
            m20076a(abstractC1952k);
        }
        int read = abstractC1952k.read(this.f8746d.m18611d(), 0, IjkMediaMeta.FF_PROFILE_H264_INTRA);
        boolean z2 = read == -1;
        m20072i(mo19906b, z, z2);
        if (z2) {
            return -1;
        }
        this.f8746d.m18616P(0);
        this.f8746d.m18617O(read);
        if (!this.f8754l) {
            this.f8745c.mo19980f(this.f8750h, 4);
            this.f8754l = true;
        }
        this.f8745c.mo19984b(this.f8746d);
        return 0;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    public void release() {
    }
}
