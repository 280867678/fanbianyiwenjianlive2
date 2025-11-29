package p063c.p118i.p119a.p120a.p129i2.p137l0;

import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2042y;
import p063c.p118i.p119a.p120a.p129i2.C2030p;
import p063c.p118i.p119a.p120a.p129i2.C2032q;
import p063c.p118i.p119a.p120a.p129i2.C2034r;
import p063c.p118i.p119a.p120a.p129i2.C2035s;
import p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1957i;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.i2.l0.c */
/* loaded from: classes.dex */
public final class C1950c extends AbstractC1957i {

    /* renamed from: n */
    private C2035s f8522n;

    /* renamed from: o */
    private C1951a f8523o;

    /* renamed from: c.i.a.a.i2.l0.c$a */
    /* loaded from: classes.dex */
    private static final class C1951a implements AbstractC1955g {

        /* renamed from: a */
        private C2035s f8524a;

        /* renamed from: b */
        private C2035s.C2036a f8525b;

        /* renamed from: c */
        private long f8526c = -1;

        /* renamed from: d */
        private long f8527d = -1;

        public C1951a(C2035s c2035s, C2035s.C2036a c2036a) {
            this.f8524a = c2035s;
            this.f8525b = c2036a;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1955g
        /* renamed from: a */
        public long mo7740a(AbstractC1910k abstractC1910k) {
            long j = this.f8527d;
            if (j >= 0) {
                long j2 = -(j + 2);
                this.f8527d = -1L;
                return j2;
            }
            return -1L;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1955g
        /* renamed from: b */
        public AbstractC2042y mo7741b() {
            C2427f.m11767f(this.f8526c != -1);
            return new C2034r(this.f8524a, this.f8526c);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1955g
        /* renamed from: c */
        public void mo7742c(long j) {
            long[] jArr = this.f8525b.f9010a;
            this.f8527d = jArr[C2458p0.m11960h(jArr, j, true, true)];
        }

        /* renamed from: d */
        public void mo7748d(long j) {
            this.f8526c = j;
        }
    }

    /* renamed from: n */
    private int m9410n(C2419b0 c2419b0) {
        int i = (c2419b0.mo8870d()[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            c2419b0.mo8866Q(4);
            c2419b0.mo8860K();
        }
        int m9813j = C2030p.m9813j(c2419b0, i);
        c2419b0.mo8865P(0);
        return m9813j;
    }

    /* renamed from: o */
    private static boolean m9411o(byte[] bArr) {
        return bArr[0] == -1;
    }

    /* renamed from: p */
    public static boolean m9412p(C2419b0 c2419b0) {
        return c2419b0.mo8867a() >= 5 && c2419b0.mo8853D() == 127 && c2419b0.mo8855F() == 1179402563;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1957i
    /* renamed from: f */
    protected long mo7745f(C2419b0 c2419b0) {
        if (!m9411o(c2419b0.mo8870d())) {
            return -1L;
        }
        return m9410n(c2419b0);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1957i
    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    /* renamed from: i */
    protected boolean mo7746i(C2419b0 c2419b0, long j, AbstractC1957i.C1959b c1959b) {
        byte[] mo8870d = c2419b0.mo8870d();
        C2035s c2035s = this.f8522n;
        if (c2035s == null) {
            C2035s c2035s2 = new C2035s(mo8870d, 17);
            this.f8522n = c2035s2;
            c1959b.f8563a = c2035s2.mo7833h(Arrays.copyOfRange(mo8870d, 9, c2419b0.mo8872f()), null);
            return true;
        } else if ((mo8870d[0] & Byte.MAX_VALUE) == 3) {
            C2035s.C2036a m9821h = C2032q.m9821h(c2419b0);
            C2035s mo7829c = c2035s.mo7829c(m9821h);
            this.f8522n = mo7829c;
            this.f8523o = new C1951a(mo7829c, m9821h);
            return true;
        } else if (!m9411o(mo8870d)) {
            return true;
        } else {
            C1951a c1951a = this.f8523o;
            if (c1951a != null) {
                c1951a.mo7748d(j);
                c1959b.f8564b = this.f8523o;
            }
            C2427f.m11766e(c1959b.f8563a);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1957i
    /* renamed from: l */
    public void mo7747l(boolean z) {
        super.mo7747l(z);
        if (z) {
            this.f8522n = null;
            this.f8523o = null;
        }
    }
}
