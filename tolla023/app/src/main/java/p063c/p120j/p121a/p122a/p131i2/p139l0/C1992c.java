package p063c.p120j.p121a.p122a.p131i2.p139l0;

import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2084y;
import p063c.p120j.p121a.p122a.p131i2.C2072p;
import p063c.p120j.p121a.p122a.p131i2.C2074q;
import p063c.p120j.p121a.p122a.p131i2.C2076r;
import p063c.p120j.p121a.p122a.p131i2.C2077s;
import p063c.p120j.p121a.p122a.p131i2.p139l0.AbstractC1999i;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.a.a.i2.l0.c */
/* loaded from: classes.dex */
public final class C1992c extends AbstractC1999i {

    /* renamed from: n */
    private C2077s f8556n;

    /* renamed from: o */
    private C1993a f8557o;

    /* renamed from: c.j.a.a.i2.l0.c$a */
    /* loaded from: classes.dex */
    private static final class C1993a implements AbstractC1997g {

        /* renamed from: a */
        private C2077s f8558a;

        /* renamed from: b */
        private C2077s.C2078a f8559b;

        /* renamed from: c */
        private long f8560c = -1;

        /* renamed from: d */
        private long f8561d = -1;

        public C1993a(C2077s c2077s, C2077s.C2078a c2078a) {
            this.f8558a = c2077s;
            this.f8559b = c2078a;
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.p139l0.AbstractC1997g
        /* renamed from: a */
        public long mo20159a(AbstractC1952k abstractC1952k) {
            long j = this.f8561d;
            if (j >= 0) {
                long j2 = -(j + 2);
                this.f8561d = -1L;
                return j2;
            }
            return -1L;
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.p139l0.AbstractC1997g
        /* renamed from: b */
        public AbstractC2084y mo20158b() {
            C2469f.m18566f(this.f8560c != -1);
            return new C2076r(this.f8558a, this.f8560c);
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.p139l0.AbstractC1997g
        /* renamed from: c */
        public void mo20157c(long j) {
            long[] jArr = this.f8559b.f9044a;
            this.f8561d = jArr[C2500p0.m18396h(jArr, j, true, true)];
        }

        /* renamed from: d */
        public void m20185d(long j) {
            this.f8560c = j;
        }
    }

    /* renamed from: n */
    private int m20188n(C2461b0 c2461b0) {
        int i = (c2461b0.m18611d()[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            c2461b0.m18615Q(4);
            c2461b0.m18621K();
        }
        int m19930j = C2072p.m19930j(c2461b0, i);
        c2461b0.m18616P(0);
        return m19930j;
    }

    /* renamed from: o */
    private static boolean m20187o(byte[] bArr) {
        return bArr[0] == -1;
    }

    /* renamed from: p */
    public static boolean m20186p(C2461b0 c2461b0) {
        return c2461b0.m18614a() >= 5 && c2461b0.m18628D() == 127 && c2461b0.m18626F() == 1179402563;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p139l0.AbstractC1999i
    /* renamed from: f */
    protected long mo20155f(C2461b0 c2461b0) {
        if (!m20187o(c2461b0.m18611d())) {
            return -1L;
        }
        return m20188n(c2461b0);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p139l0.AbstractC1999i
    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    /* renamed from: i */
    protected boolean mo20154i(C2461b0 c2461b0, long j, AbstractC1999i.C2001b c2001b) {
        byte[] m18611d = c2461b0.m18611d();
        C2077s c2077s = this.f8556n;
        if (c2077s == null) {
            C2077s c2077s2 = new C2077s(m18611d, 17);
            this.f8556n = c2077s2;
            c2001b.f8597a = c2077s2.m19910h(Arrays.copyOfRange(m18611d, 9, c2461b0.m18609f()), null);
            return true;
        } else if ((m18611d[0] & Byte.MAX_VALUE) == 3) {
            C2077s.C2078a m19922h = C2074q.m19922h(c2461b0);
            C2077s m19915c = c2077s.m19915c(m19922h);
            this.f8556n = m19915c;
            this.f8557o = new C1993a(m19915c, m19922h);
            return true;
        } else if (!m20187o(m18611d)) {
            return true;
        } else {
            C1993a c1993a = this.f8557o;
            if (c1993a != null) {
                c1993a.m20185d(j);
                c2001b.f8598b = this.f8557o;
            }
            C2469f.m18567e(c2001b.f8597a);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p121a.p122a.p131i2.p139l0.AbstractC1999i
    /* renamed from: l */
    public void mo20153l(boolean z) {
        super.mo20153l(z);
        if (z) {
            this.f8556n = null;
            this.f8557o = null;
        }
    }
}
