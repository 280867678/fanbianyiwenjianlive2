package p063c.p118i.p119a.p120a.p129i2.p137l0;

import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2060y;
import p063c.p118i.p119a.p120a.p129i2.C2048p;
import p063c.p118i.p119a.p120a.p129i2.C2050q;
import p063c.p118i.p119a.p120a.p129i2.C2052r;
import p063c.p118i.p119a.p120a.p129i2.C2053s;
import p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1975i;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.i2.l0.c */
/* loaded from: classes.dex */
public final class C1968c extends AbstractC1975i {

    /* renamed from: n */
    private C2053s f8528n;

    /* renamed from: o */
    private C1969a f8529o;

    /* renamed from: c.i.a.a.i2.l0.c$a */
    /* loaded from: classes.dex */
    private static final class C1969a implements AbstractC1973g {

        /* renamed from: a */
        private C2053s f8530a;

        /* renamed from: b */
        private C2053s.C2054a f8531b;

        /* renamed from: c */
        private long f8532c = -1;

        /* renamed from: d */
        private long f8533d = -1;

        public C1969a(C2053s c2053s, C2053s.C2054a c2054a) {
            this.f8530a = c2053s;
            this.f8531b = c2054a;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1973g
        /* renamed from: a */
        public long mo19152a(AbstractC1928k abstractC1928k) {
            long j = this.f8533d;
            if (j >= 0) {
                long j2 = -(j + 2);
                this.f8533d = -1L;
                return j2;
            }
            return -1L;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1973g
        /* renamed from: b */
        public AbstractC2060y mo19151b() {
            C2445f.m17559f(this.f8532c != -1);
            return new C2052r(this.f8530a, this.f8532c);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1973g
        /* renamed from: c */
        public void mo19150c(long j) {
            long[] jArr = this.f8531b.f9016a;
            this.f8533d = jArr[C2476p0.m17389h(jArr, j, true, true)];
        }

        /* renamed from: d */
        public void m19178d(long j) {
            this.f8532c = j;
        }
    }

    /* renamed from: n */
    private int m19181n(C2437b0 c2437b0) {
        int i = (c2437b0.m17604d()[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            c2437b0.m17608Q(4);
            c2437b0.m17614K();
        }
        int m18923j = C2048p.m18923j(c2437b0, i);
        c2437b0.m17609P(0);
        return m18923j;
    }

    /* renamed from: o */
    private static boolean m19180o(byte[] bArr) {
        return bArr[0] == -1;
    }

    /* renamed from: p */
    public static boolean m19179p(C2437b0 c2437b0) {
        return c2437b0.m17607a() >= 5 && c2437b0.m17621D() == 127 && c2437b0.m17619F() == 1179402563;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1975i
    /* renamed from: f */
    protected long mo19148f(C2437b0 c2437b0) {
        if (!m19180o(c2437b0.m17604d())) {
            return -1L;
        }
        return m19181n(c2437b0);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1975i
    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    /* renamed from: i */
    protected boolean mo19147i(C2437b0 c2437b0, long j, AbstractC1975i.C1977b c1977b) {
        byte[] m17604d = c2437b0.m17604d();
        C2053s c2053s = this.f8528n;
        if (c2053s == null) {
            C2053s c2053s2 = new C2053s(m17604d, 17);
            this.f8528n = c2053s2;
            c1977b.f8569a = c2053s2.m18903h(Arrays.copyOfRange(m17604d, 9, c2437b0.m17602f()), null);
            return true;
        } else if ((m17604d[0] & Byte.MAX_VALUE) == 3) {
            C2053s.C2054a m18915h = C2050q.m18915h(c2437b0);
            C2053s m18908c = c2053s.m18908c(m18915h);
            this.f8528n = m18908c;
            this.f8529o = new C1969a(m18908c, m18915h);
            return true;
        } else if (!m19180o(m17604d)) {
            return true;
        } else {
            C1969a c1969a = this.f8529o;
            if (c1969a != null) {
                c1969a.m19178d(j);
                c1977b.f8570b = this.f8529o;
            }
            C2445f.m17560e(c1977b.f8569a);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1975i
    /* renamed from: l */
    public void mo19146l(boolean z) {
        super.mo19146l(z);
        if (z) {
            this.f8528n = null;
            this.f8529o = null;
        }
    }
}
