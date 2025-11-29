package p063c.p120j.p121a.p122a.p131i2.p133f0;

import java.util.Objects;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1884b;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p131i2.C1893c;
import p063c.p120j.p121a.p122a.p131i2.C2072p;
import p063c.p120j.p121a.p122a.p131i2.C2077s;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.a.a.i2.f0.c */
/* loaded from: classes.dex */
public final class C1907c extends AbstractC1884b {

    /* renamed from: c.j.a.a.i2.f0.c$b */
    /* loaded from: classes.dex */
    private static final class C1909b implements AbstractC1884b.AbstractC1890f {

        /* renamed from: a */
        private final C2077s f8091a;

        /* renamed from: b */
        private final int f8092b;

        /* renamed from: c */
        private final C2072p.C2073a f8093c;

        private C1909b(C2077s c2077s, int i) {
            this.f8091a = c2077s;
            this.f8092b = i;
            this.f8093c = new C2072p.C2073a();
        }

        /* renamed from: c */
        private long m20513c(AbstractC1952k abstractC1952k) {
            while (abstractC1952k.mo19903f() < abstractC1952k.mo19906b() - 6 && !C2072p.m19932h(abstractC1952k, this.f8091a, this.f8092b, this.f8093c)) {
                abstractC1952k.mo19902g(1);
            }
            if (abstractC1952k.mo19903f() >= abstractC1952k.mo19906b() - 6) {
                abstractC1952k.mo19902g((int) (abstractC1952k.mo19906b() - abstractC1952k.mo19903f()));
                return this.f8091a.f9041j;
            }
            return this.f8093c.f9028a;
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1884b.AbstractC1890f
        /* renamed from: a */
        public /* synthetic */ void mo19960a() {
            C1893c.m20553a(this);
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1884b.AbstractC1890f
        /* renamed from: b */
        public AbstractC1884b.C1889e mo19959b(AbstractC1952k abstractC1952k, long j) {
            long position = abstractC1952k.getPosition();
            long m20513c = m20513c(abstractC1952k);
            long mo19903f = abstractC1952k.mo19903f();
            abstractC1952k.mo19902g(Math.max(6, this.f8091a.f9034c));
            long m20513c2 = m20513c(abstractC1952k);
            return (m20513c > j || m20513c2 <= j) ? m20513c2 <= j ? AbstractC1884b.C1889e.m20554f(m20513c2, abstractC1952k.mo19903f()) : AbstractC1884b.C1889e.m20556d(m20513c, position) : AbstractC1884b.C1889e.m20555e(mo19903f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1907c(final C2077s c2077s, int i, long j, long j2) {
        super(new AbstractC1884b.AbstractC1888d() { // from class: c.j.a.a.i2.f0.b
            @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1884b.AbstractC1888d
            /* renamed from: a */
            public final long mo20514a(long j3) {
                return C2077s.this.m19908j(j3);
            }
        }, new C1909b(c2077s, i), c2077s.m19911g(), 0L, c2077s.f9041j, j, j2, c2077s.m19913e(), Math.max(6, c2077s.f9034c));
        Objects.requireNonNull(c2077s);
    }
}
