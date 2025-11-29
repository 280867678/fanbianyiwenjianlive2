package p063c.p118i.p119a.p120a.p129i2.p131f0;

import java.util.Objects;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1842b;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p129i2.C1851c;
import p063c.p118i.p119a.p120a.p129i2.C2030p;
import p063c.p118i.p119a.p120a.p129i2.C2035s;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.i2.f0.c */
/* loaded from: classes.dex */
public final class C1865c extends AbstractC1842b {

    /* renamed from: c.i.a.a.i2.f0.c$b */
    /* loaded from: classes.dex */
    private static final class C1867b implements AbstractC1842b.AbstractC1848f {

        /* renamed from: a */
        private final C2035s f8057a;

        /* renamed from: b */
        private final int f8058b;

        /* renamed from: c */
        private final C2030p.C2031a f8059c;

        private C1867b(C2035s c2035s, int i) {
            this.f8057a = c2035s;
            this.f8058b = i;
            this.f8059c = new C2030p.C2031a();
        }

        /* renamed from: c */
        private long m8939c(AbstractC1910k abstractC1910k) {
            while (abstractC1910k.mo7645f() < abstractC1910k.mo7642b() - 6 && !C2030p.m9811h(abstractC1910k, this.f8057a, this.f8058b, this.f8059c)) {
                abstractC1910k.mo7646g(1);
            }
            if (abstractC1910k.mo7645f() >= abstractC1910k.mo7642b() - 6) {
                abstractC1910k.mo7646g((int) (abstractC1910k.mo7642b() - abstractC1910k.mo7645f()));
                return this.f8057a.f9007j;
            }
            return this.f8059c.f8994a;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1842b.AbstractC1848f
        /* renamed from: a */
        public /* synthetic */ void mo7620a() {
            C1851c.m8885a(this);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1842b.AbstractC1848f
        /* renamed from: b */
        public AbstractC1842b.C1847e mo7621b(AbstractC1910k abstractC1910k, long j) {
            long position = abstractC1910k.getPosition();
            long m8939c = m8939c(abstractC1910k);
            long mo7645f = abstractC1910k.mo7645f();
            abstractC1910k.mo7646g(Math.max(6, this.f8057a.f9000c));
            long m8939c2 = m8939c(abstractC1910k);
            return (m8939c > j || m8939c2 <= j) ? m8939c2 <= j ? AbstractC1842b.C1847e.m8876f(m8939c2, abstractC1910k.mo7645f()) : AbstractC1842b.C1847e.m8874d(m8939c, position) : AbstractC1842b.C1847e.m8875e(mo7645f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1865c(final C2035s c2035s, int i, long j, long j2) {
        super(new AbstractC1842b.AbstractC1846d() { // from class: c.i.a.a.i2.f0.b
            @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1842b.AbstractC1846d
            /* renamed from: a */
            public final long mo7619a(long j3) {
                return C2035s.this.mo7835j(j3);
            }
        }, new C1867b(c2035s, i), c2035s.mo7832g(), 0L, c2035s.f9007j, j, j2, c2035s.mo7831e(), Math.max(6, c2035s.f9000c));
        Objects.requireNonNull(c2035s);
    }
}
