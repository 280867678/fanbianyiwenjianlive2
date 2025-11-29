package p063c.p120j.p121a.p122a.p153m2;

import android.os.Handler;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p063c.p120j.p121a.p122a.C1880i0;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.m2.g0 */
/* loaded from: classes.dex */
public interface AbstractC2246g0 {

    /* renamed from: c.j.a.a.m2.g0$a */
    /* loaded from: classes.dex */
    public static class C2247a {

        /* renamed from: a */
        public final int f9467a;

        /* renamed from: b */
        public final AbstractC2240e0.C2241a f9468b;

        /* renamed from: c */
        private final CopyOnWriteArrayList<C2248a> f9469c;

        /* renamed from: d */
        private final long f9470d;

        /* renamed from: c.j.a.a.m2.g0$a$a */
        /* loaded from: classes.dex */
        public static final class C2248a {

            /* renamed from: a */
            public Handler f9471a;

            /* renamed from: b */
            public AbstractC2246g0 f9472b;

            public C2248a(Handler handler, AbstractC2246g0 abstractC2246g0) {
                this.f9471a = handler;
                this.f9472b = abstractC2246g0;
            }
        }

        public C2247a() {
            this(new CopyOnWriteArrayList(), 0, null, 0L);
        }

        private C2247a(CopyOnWriteArrayList<C2248a> copyOnWriteArrayList, int i, AbstractC2240e0.C2241a c2241a, long j) {
            this.f9469c = copyOnWriteArrayList;
            this.f9467a = i;
            this.f9468b = c2241a;
            this.f9470d = j;
        }

        /* renamed from: b */
        private long m19466b(long j) {
            long m20605d = C1880i0.m20605d(j);
            if (m20605d == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return this.f9470d + m20605d;
        }

        /* renamed from: e */
        public /* synthetic */ void m19462f(AbstractC2246g0 abstractC2246g0, C2231a0 c2231a0) {
            abstractC2246g0.onDownstreamFormatChanged(this.f9467a, this.f9468b, c2231a0);
        }

        /* renamed from: g */
        public /* synthetic */ void m19460h(AbstractC2246g0 abstractC2246g0, C2321w c2321w, C2231a0 c2231a0) {
            abstractC2246g0.onLoadCanceled(this.f9467a, this.f9468b, c2321w, c2231a0);
        }

        /* renamed from: i */
        public /* synthetic */ void m19458j(AbstractC2246g0 abstractC2246g0, C2321w c2321w, C2231a0 c2231a0) {
            abstractC2246g0.onLoadCompleted(this.f9467a, this.f9468b, c2321w, c2231a0);
        }

        /* renamed from: k */
        public /* synthetic */ void m19456l(AbstractC2246g0 abstractC2246g0, C2321w c2321w, C2231a0 c2231a0, IOException iOException, boolean z) {
            abstractC2246g0.onLoadError(this.f9467a, this.f9468b, c2321w, c2231a0, iOException, z);
        }

        /* renamed from: m */
        public /* synthetic */ void m19454n(AbstractC2246g0 abstractC2246g0, C2321w c2321w, C2231a0 c2231a0) {
            abstractC2246g0.onLoadStarted(this.f9467a, this.f9468b, c2321w, c2231a0);
        }

        /* renamed from: o */
        public /* synthetic */ void m19452p(AbstractC2246g0 abstractC2246g0, AbstractC2240e0.C2241a c2241a, C2231a0 c2231a0) {
            abstractC2246g0.onUpstreamDiscarded(this.f9467a, c2241a, c2231a0);
        }

        /* renamed from: A */
        public void m19473A(C2321w c2321w, int i, int i2, C2545v0 c2545v0, int i3, Object obj, long j, long j2) {
            m19472B(c2321w, new C2231a0(i, i2, c2545v0, i3, obj, m19466b(j), m19466b(j2)));
        }

        /* renamed from: B */
        public void m19472B(final C2321w c2321w, final C2231a0 c2231a0) {
            Iterator<C2248a> it = this.f9469c.iterator();
            while (it.hasNext()) {
                C2248a next = it.next();
                final AbstractC2246g0 abstractC2246g0 = next.f9472b;
                C2500p0.m18451F0(next.f9471a, new Runnable() { // from class: c.j.a.a.m2.f
                    {
                        AbstractC2246g0.C2247a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC2246g0.C2247a.this.m19454n(abstractC2246g0, c2321w, c2231a0);
                    }
                });
            }
        }

        /* renamed from: C */
        public void m19471C(AbstractC2246g0 abstractC2246g0) {
            Iterator<C2248a> it = this.f9469c.iterator();
            while (it.hasNext()) {
                C2248a next = it.next();
                if (next.f9472b == abstractC2246g0) {
                    this.f9469c.remove(next);
                }
            }
        }

        /* renamed from: D */
        public void m19470D(int i, long j, long j2) {
            m19469E(new C2231a0(1, i, null, 3, null, m19466b(j), m19466b(j2)));
        }

        /* renamed from: E */
        public void m19469E(final C2231a0 c2231a0) {
            final AbstractC2240e0.C2241a c2241a = (AbstractC2240e0.C2241a) C2469f.m18567e(this.f9468b);
            Iterator<C2248a> it = this.f9469c.iterator();
            while (it.hasNext()) {
                C2248a next = it.next();
                final AbstractC2246g0 abstractC2246g0 = next.f9472b;
                C2500p0.m18451F0(next.f9471a, new Runnable() { // from class: c.j.a.a.m2.b
                    {
                        AbstractC2246g0.C2247a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC2246g0.C2247a.this.m19452p(abstractC2246g0, c2241a, c2231a0);
                    }
                });
            }
        }

        /* renamed from: F */
        public C2247a m19468F(int i, AbstractC2240e0.C2241a c2241a, long j) {
            return new C2247a(this.f9469c, i, c2241a, j);
        }

        /* renamed from: a */
        public void m19467a(Handler handler, AbstractC2246g0 abstractC2246g0) {
            C2469f.m18567e(handler);
            C2469f.m18567e(abstractC2246g0);
            this.f9469c.add(new C2248a(handler, abstractC2246g0));
        }

        /* renamed from: c */
        public void m19465c(int i, C2545v0 c2545v0, int i2, Object obj, long j) {
            m19464d(new C2231a0(1, i, c2545v0, i2, obj, m19466b(j), -9223372036854775807L));
        }

        /* renamed from: d */
        public void m19464d(final C2231a0 c2231a0) {
            Iterator<C2248a> it = this.f9469c.iterator();
            while (it.hasNext()) {
                C2248a next = it.next();
                final AbstractC2246g0 abstractC2246g0 = next.f9472b;
                C2500p0.m18451F0(next.f9471a, new Runnable() { // from class: c.j.a.a.m2.e
                    {
                        AbstractC2246g0.C2247a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC2246g0.C2247a.this.m19462f(abstractC2246g0, c2231a0);
                    }
                });
            }
        }

        /* renamed from: q */
        public void m19451q(C2321w c2321w, int i) {
            m19450r(c2321w, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        /* renamed from: r */
        public void m19450r(C2321w c2321w, int i, int i2, C2545v0 c2545v0, int i3, Object obj, long j, long j2) {
            m19449s(c2321w, new C2231a0(i, i2, c2545v0, i3, obj, m19466b(j), m19466b(j2)));
        }

        /* renamed from: s */
        public void m19449s(final C2321w c2321w, final C2231a0 c2231a0) {
            Iterator<C2248a> it = this.f9469c.iterator();
            while (it.hasNext()) {
                C2248a next = it.next();
                final AbstractC2246g0 abstractC2246g0 = next.f9472b;
                C2500p0.m18451F0(next.f9471a, new Runnable() { // from class: c.j.a.a.m2.g
                    {
                        AbstractC2246g0.C2247a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC2246g0.C2247a.this.m19460h(abstractC2246g0, c2321w, c2231a0);
                    }
                });
            }
        }

        /* renamed from: t */
        public void m19448t(C2321w c2321w, int i) {
            m19447u(c2321w, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        /* renamed from: u */
        public void m19447u(C2321w c2321w, int i, int i2, C2545v0 c2545v0, int i3, Object obj, long j, long j2) {
            m19446v(c2321w, new C2231a0(i, i2, c2545v0, i3, obj, m19466b(j), m19466b(j2)));
        }

        /* renamed from: v */
        public void m19446v(final C2321w c2321w, final C2231a0 c2231a0) {
            Iterator<C2248a> it = this.f9469c.iterator();
            while (it.hasNext()) {
                C2248a next = it.next();
                final AbstractC2246g0 abstractC2246g0 = next.f9472b;
                C2500p0.m18451F0(next.f9471a, new Runnable() { // from class: c.j.a.a.m2.d
                    {
                        AbstractC2246g0.C2247a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC2246g0.C2247a.this.m19458j(abstractC2246g0, c2321w, c2231a0);
                    }
                });
            }
        }

        /* renamed from: w */
        public void m19445w(C2321w c2321w, int i, int i2, C2545v0 c2545v0, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
            m19443y(c2321w, new C2231a0(i, i2, c2545v0, i3, obj, m19466b(j), m19466b(j2)), iOException, z);
        }

        /* renamed from: x */
        public void m19444x(C2321w c2321w, int i, IOException iOException, boolean z) {
            m19445w(c2321w, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
        }

        /* renamed from: y */
        public void m19443y(final C2321w c2321w, final C2231a0 c2231a0, final IOException iOException, final boolean z) {
            Iterator<C2248a> it = this.f9469c.iterator();
            while (it.hasNext()) {
                C2248a next = it.next();
                final AbstractC2246g0 abstractC2246g0 = next.f9472b;
                C2500p0.m18451F0(next.f9471a, new Runnable() { // from class: c.j.a.a.m2.c
                    {
                        AbstractC2246g0.C2247a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC2246g0.C2247a.this.m19456l(abstractC2246g0, c2321w, c2231a0, iOException, z);
                    }
                });
            }
        }

        /* renamed from: z */
        public void m19442z(C2321w c2321w, int i) {
            m19473A(c2321w, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }
    }

    void onDownstreamFormatChanged(int i, AbstractC2240e0.C2241a c2241a, C2231a0 c2231a0);

    void onLoadCanceled(int i, AbstractC2240e0.C2241a c2241a, C2321w c2321w, C2231a0 c2231a0);

    void onLoadCompleted(int i, AbstractC2240e0.C2241a c2241a, C2321w c2321w, C2231a0 c2231a0);

    void onLoadError(int i, AbstractC2240e0.C2241a c2241a, C2321w c2321w, C2231a0 c2231a0, IOException iOException, boolean z);

    void onLoadStarted(int i, AbstractC2240e0.C2241a c2241a, C2321w c2321w, C2231a0 c2231a0);

    void onUpstreamDiscarded(int i, AbstractC2240e0.C2241a c2241a, C2231a0 c2231a0);
}
