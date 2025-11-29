package p063c.p118i.p119a.p120a.p129i2.p137l0;

import java.util.ArrayList;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p129i2.C1872d0;
import p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1975i;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.i2.l0.j */
/* loaded from: classes.dex */
final class C1979j extends AbstractC1975i {

    /* renamed from: n */
    private C1980a f8571n;

    /* renamed from: o */
    private int f8572o;

    /* renamed from: p */
    private boolean f8573p;

    /* renamed from: q */
    private C1872d0.C1876d f8574q;

    /* renamed from: r */
    private C1872d0.C1874b f8575r;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.a.a.i2.l0.j$a */
    /* loaded from: classes.dex */
    public static final class C1980a {

        /* renamed from: a */
        public final C1872d0.C1876d f8576a;

        /* renamed from: b */
        public final C1872d0.C1874b f8577b;

        /* renamed from: c */
        public final byte[] f8578c;

        /* renamed from: d */
        public final C1872d0.C1875c[] f8579d;

        /* renamed from: e */
        public final int f8580e;

        public C1980a(C1872d0.C1876d c1876d, C1872d0.C1874b c1874b, byte[] bArr, C1872d0.C1875c[] c1875cArr, int i) {
            this.f8576a = c1876d;
            this.f8577b = c1874b;
            this.f8578c = bArr;
            this.f8579d = c1875cArr;
            this.f8580e = i;
        }
    }

    /* renamed from: n */
    static void m19145n(C2437b0 c2437b0, long j) {
        if (c2437b0.m17606b() < c2437b0.m17602f() + 4) {
            c2437b0.m17612M(Arrays.copyOf(c2437b0.m17604d(), c2437b0.m17602f() + 4));
        } else {
            c2437b0.m17610O(c2437b0.m17602f() + 4);
        }
        byte[] m17604d = c2437b0.m17604d();
        m17604d[c2437b0.m17602f() - 4] = (byte) (j & 255);
        m17604d[c2437b0.m17602f() - 3] = (byte) ((j >>> 8) & 255);
        m17604d[c2437b0.m17602f() - 2] = (byte) ((j >>> 16) & 255);
        m17604d[c2437b0.m17602f() - 1] = (byte) ((j >>> 24) & 255);
    }

    /* renamed from: o */
    private static int m19144o(byte b, C1980a c1980a) {
        return !c1980a.f8579d[m19143p(b, c1980a.f8580e, 1)].f8013a ? c1980a.f8576a.f8023g : c1980a.f8576a.f8024h;
    }

    /* renamed from: p */
    static int m19143p(byte b, int i, int i2) {
        return (b >> i2) & (255 >>> (8 - i));
    }

    /* renamed from: r */
    public static boolean m19141r(C2437b0 c2437b0) {
        try {
            return C1872d0.m19526l(1, c2437b0, true);
        } catch (C1852h1 unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1975i
    /* renamed from: e */
    public void mo19149e(long j) {
        super.mo19149e(j);
        int i = 0;
        this.f8573p = j != 0;
        C1872d0.C1876d c1876d = this.f8574q;
        if (c1876d != null) {
            i = c1876d.f8023g;
        }
        this.f8572o = i;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1975i
    /* renamed from: f */
    protected long mo19148f(C2437b0 c2437b0) {
        int i = 0;
        if ((c2437b0.m17604d()[0] & 1) == 1) {
            return -1L;
        }
        int m19144o = m19144o(c2437b0.m17604d()[0], (C1980a) C2445f.m17557h(this.f8571n));
        if (this.f8573p) {
            i = (this.f8572o + m19144o) / 4;
        }
        long j = i;
        m19145n(c2437b0, j);
        this.f8573p = true;
        this.f8572o = m19144o;
        return j;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1975i
    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    /* renamed from: i */
    protected boolean mo19147i(C2437b0 c2437b0, long j, AbstractC1975i.C1977b c1977b) {
        if (this.f8571n != null) {
            C2445f.m17560e(c1977b.f8569a);
            return false;
        }
        C1980a m19142q = m19142q(c2437b0);
        this.f8571n = m19142q;
        if (m19142q == null) {
            return true;
        }
        C1872d0.C1876d c1876d = m19142q.f8576a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(c1876d.f8026j);
        arrayList.add(m19142q.f8578c);
        c1977b.f8569a = new C2521v0.C2523b().m17007e0("audio/vorbis").m17036G(c1876d.f8021e).m17017Z(c1876d.f8020d).m17035H(c1876d.f8018b).m17005f0(c1876d.f8019c).m17023T(arrayList).m17038E();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1975i
    /* renamed from: l */
    public void mo19146l(boolean z) {
        super.mo19146l(z);
        if (z) {
            this.f8571n = null;
            this.f8574q = null;
            this.f8575r = null;
        }
        this.f8572o = 0;
        this.f8573p = false;
    }

    /* renamed from: q */
    C1980a m19142q(C2437b0 c2437b0) {
        C1872d0.C1876d c1876d = this.f8574q;
        if (c1876d == null) {
            this.f8574q = C1872d0.m19528j(c2437b0);
            return null;
        }
        C1872d0.C1874b c1874b = this.f8575r;
        if (c1874b == null) {
            this.f8575r = C1872d0.m19530h(c2437b0);
            return null;
        }
        byte[] bArr = new byte[c2437b0.m17602f()];
        System.arraycopy(c2437b0.m17604d(), 0, bArr, 0, c2437b0.m17602f());
        C1872d0.C1875c[] m19527k = C1872d0.m19527k(c2437b0, c1876d.f8018b);
        return new C1980a(c1876d, c1874b, bArr, m19527k, C1872d0.m19537a(m19527k.length - 1));
    }
}
