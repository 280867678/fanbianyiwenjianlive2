package p063c.p118i.p119a.p120a.p129i2.p131f0;

import java.util.Objects;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1860b;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p129i2.C1869c;
import p063c.p118i.p119a.p120a.p129i2.C2048p;
import p063c.p118i.p119a.p120a.p129i2.C2053s;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.i2.f0.c */
/* loaded from: classes.dex */
public final class C1883c extends AbstractC1860b {

    /* renamed from: c.i.a.a.i2.f0.c$b */
    /* loaded from: classes.dex */
    private static final class C1885b implements AbstractC1860b.AbstractC1866f {

        /* renamed from: a */
        private final C2053s f8063a;

        /* renamed from: b */
        private final int f8064b;

        /* renamed from: c */
        private final C2048p.C2049a f8065c;

        private C1885b(C2053s c2053s, int i) {
            this.f8063a = c2053s;
            this.f8064b = i;
            this.f8065c = new C2048p.C2049a();
        }

        /* renamed from: c */
        private long m19506c(AbstractC1928k abstractC1928k) {
            while (abstractC1928k.mo18896f() < abstractC1928k.mo18899b() - 6 && !C2048p.m18925h(abstractC1928k, this.f8063a, this.f8064b, this.f8065c)) {
                abstractC1928k.mo18895g(1);
            }
            if (abstractC1928k.mo18896f() >= abstractC1928k.mo18899b() - 6) {
                abstractC1928k.mo18895g((int) (abstractC1928k.mo18899b() - abstractC1928k.mo18896f()));
                return this.f8063a.f9013j;
            }
            return this.f8065c.f9000a;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1860b.AbstractC1866f
        /* renamed from: a */
        public /* synthetic */ void mo18953a() {
            C1869c.m19546a(this);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1860b.AbstractC1866f
        /* renamed from: b */
        public AbstractC1860b.C1865e mo18952b(AbstractC1928k abstractC1928k, long j) {
            long position = abstractC1928k.getPosition();
            long m19506c = m19506c(abstractC1928k);
            long mo18896f = abstractC1928k.mo18896f();
            abstractC1928k.mo18895g(Math.max(6, this.f8063a.f9006c));
            long m19506c2 = m19506c(abstractC1928k);
            return (m19506c > j || m19506c2 <= j) ? m19506c2 <= j ? AbstractC1860b.C1865e.m19547f(m19506c2, abstractC1928k.mo18896f()) : AbstractC1860b.C1865e.m19549d(m19506c, position) : AbstractC1860b.C1865e.m19548e(mo18896f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1883c(final C2053s c2053s, int i, long j, long j2) {
        super(new AbstractC1860b.AbstractC1864d() { // from class: c.i.a.a.i2.f0.b
            @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1860b.AbstractC1864d
            /* renamed from: a */
            public final long mo19507a(long j3) {
                return C2053s.this.m18901j(j3);
            }
        }, new C1885b(c2053s, i), c2053s.m18904g(), 0L, c2053s.f9013j, j, j2, c2053s.m18906e(), Math.max(6, c2053s.f9006c));
        Objects.requireNonNull(c2053s);
    }
}
