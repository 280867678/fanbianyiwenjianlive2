package p063c.p120j.p121a.p122a.p131i2.p139l0;

import java.util.ArrayList;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p131i2.C1896d0;
import p063c.p120j.p121a.p122a.p131i2.p139l0.AbstractC1999i;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.i2.l0.j */
/* loaded from: classes.dex */
final class C2003j extends AbstractC1999i {

    /* renamed from: n */
    private C2004a f8599n;

    /* renamed from: o */
    private int f8600o;

    /* renamed from: p */
    private boolean f8601p;

    /* renamed from: q */
    private C1896d0.C1900d f8602q;

    /* renamed from: r */
    private C1896d0.C1898b f8603r;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.a.a.i2.l0.j$a */
    /* loaded from: classes.dex */
    public static final class C2004a {

        /* renamed from: a */
        public final C1896d0.C1900d f8604a;

        /* renamed from: b */
        public final C1896d0.C1898b f8605b;

        /* renamed from: c */
        public final byte[] f8606c;

        /* renamed from: d */
        public final C1896d0.C1899c[] f8607d;

        /* renamed from: e */
        public final int f8608e;

        public C2004a(C1896d0.C1900d c1900d, C1896d0.C1898b c1898b, byte[] bArr, C1896d0.C1899c[] c1899cArr, int i) {
            this.f8604a = c1900d;
            this.f8605b = c1898b;
            this.f8606c = bArr;
            this.f8607d = c1899cArr;
            this.f8608e = i;
        }
    }

    /* renamed from: n */
    static void m20152n(C2461b0 c2461b0, long j) {
        if (c2461b0.m18613b() < c2461b0.m18609f() + 4) {
            c2461b0.m18619M(Arrays.copyOf(c2461b0.m18611d(), c2461b0.m18609f() + 4));
        } else {
            c2461b0.m18617O(c2461b0.m18609f() + 4);
        }
        byte[] m18611d = c2461b0.m18611d();
        m18611d[c2461b0.m18609f() - 4] = (byte) (j & 255);
        m18611d[c2461b0.m18609f() - 3] = (byte) ((j >>> 8) & 255);
        m18611d[c2461b0.m18609f() - 2] = (byte) ((j >>> 16) & 255);
        m18611d[c2461b0.m18609f() - 1] = (byte) ((j >>> 24) & 255);
    }

    /* renamed from: o */
    private static int m20151o(byte b, C2004a c2004a) {
        return !c2004a.f8607d[m20150p(b, c2004a.f8608e, 1)].f8041a ? c2004a.f8604a.f8051g : c2004a.f8604a.f8052h;
    }

    /* renamed from: p */
    static int m20150p(byte b, int i, int i2) {
        return (b >> i2) & (255 >>> (8 - i));
    }

    /* renamed from: r */
    public static boolean m20148r(C2461b0 c2461b0) {
        try {
            return C1896d0.m20533l(1, c2461b0, true);
        } catch (C1876h1 unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p121a.p122a.p131i2.p139l0.AbstractC1999i
    /* renamed from: e */
    public void mo20156e(long j) {
        super.mo20156e(j);
        int i = 0;
        this.f8601p = j != 0;
        C1896d0.C1900d c1900d = this.f8602q;
        if (c1900d != null) {
            i = c1900d.f8051g;
        }
        this.f8600o = i;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p139l0.AbstractC1999i
    /* renamed from: f */
    protected long mo20155f(C2461b0 c2461b0) {
        int i = 0;
        if ((c2461b0.m18611d()[0] & 1) == 1) {
            return -1L;
        }
        int m20151o = m20151o(c2461b0.m18611d()[0], (C2004a) C2469f.m18564h(this.f8599n));
        if (this.f8601p) {
            i = (this.f8600o + m20151o) / 4;
        }
        long j = i;
        m20152n(c2461b0, j);
        this.f8601p = true;
        this.f8600o = m20151o;
        return j;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p139l0.AbstractC1999i
    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    /* renamed from: i */
    protected boolean mo20154i(C2461b0 c2461b0, long j, AbstractC1999i.C2001b c2001b) {
        if (this.f8599n != null) {
            C2469f.m18567e(c2001b.f8597a);
            return false;
        }
        C2004a m20149q = m20149q(c2461b0);
        this.f8599n = m20149q;
        if (m20149q == null) {
            return true;
        }
        C1896d0.C1900d c1900d = m20149q.f8604a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(c1900d.f8054j);
        arrayList.add(m20149q.f8606c);
        c2001b.f8597a = new C2545v0.C2547b().m18014e0("audio/vorbis").m18043G(c1900d.f8049e).m18024Z(c1900d.f8048d).m18042H(c1900d.f8046b).m18012f0(c1900d.f8047c).m18030T(arrayList).m18045E();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p121a.p122a.p131i2.p139l0.AbstractC1999i
    /* renamed from: l */
    public void mo20153l(boolean z) {
        super.mo20153l(z);
        if (z) {
            this.f8599n = null;
            this.f8602q = null;
            this.f8603r = null;
        }
        this.f8600o = 0;
        this.f8601p = false;
    }

    /* renamed from: q */
    C2004a m20149q(C2461b0 c2461b0) {
        C1896d0.C1900d c1900d = this.f8602q;
        if (c1900d == null) {
            this.f8602q = C1896d0.m20535j(c2461b0);
            return null;
        }
        C1896d0.C1898b c1898b = this.f8603r;
        if (c1898b == null) {
            this.f8603r = C1896d0.m20537h(c2461b0);
            return null;
        }
        byte[] bArr = new byte[c2461b0.m18609f()];
        System.arraycopy(c2461b0.m18611d(), 0, bArr, 0, c2461b0.m18609f());
        C1896d0.C1899c[] m20534k = C1896d0.m20534k(c2461b0, c1900d.f8046b);
        return new C2004a(c1900d, c1898b, bArr, m20534k, C1896d0.m20544a(m20534k.length - 1));
    }
}
