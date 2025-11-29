package p063c.p118i.p119a.p120a.p151m2;

import android.os.Handler;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p063c.p118i.p119a.p120a.C1856i0;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.m2.g0 */
/* loaded from: classes.dex */
public interface AbstractC2222g0 {

    /* renamed from: c.i.a.a.m2.g0$a */
    /* loaded from: classes.dex */
    public static class C2223a {

        /* renamed from: a */
        public final int f9439a;

        /* renamed from: b */
        public final AbstractC2216e0.C2217a f9440b;

        /* renamed from: c */
        private final CopyOnWriteArrayList<C2224a> f9441c;

        /* renamed from: d */
        private final long f9442d;

        /* renamed from: c.i.a.a.m2.g0$a$a */
        /* loaded from: classes.dex */
        public static final class C2224a {

            /* renamed from: a */
            public Handler f9443a;

            /* renamed from: b */
            public AbstractC2222g0 f9444b;

            public C2224a(Handler handler, AbstractC2222g0 abstractC2222g0) {
                this.f9443a = handler;
                this.f9444b = abstractC2222g0;
            }
        }

        public C2223a() {
            this(new CopyOnWriteArrayList(), 0, null, 0L);
        }

        private C2223a(CopyOnWriteArrayList<C2224a> copyOnWriteArrayList, int i, AbstractC2216e0.C2217a c2217a, long j) {
            this.f9441c = copyOnWriteArrayList;
            this.f9439a = i;
            this.f9440b = c2217a;
            this.f9442d = j;
        }

        /* renamed from: b */
        private long m18459b(long j) {
            long m19598d = C1856i0.m19598d(j);
            if (m19598d == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return this.f9442d + m19598d;
        }

        /* renamed from: e */
        public /* synthetic */ void m18455f(AbstractC2222g0 abstractC2222g0, C2207a0 c2207a0) {
            abstractC2222g0.onDownstreamFormatChanged(this.f9439a, this.f9440b, c2207a0);
        }

        /* renamed from: g */
        public /* synthetic */ void m18453h(AbstractC2222g0 abstractC2222g0, C2297w c2297w, C2207a0 c2207a0) {
            abstractC2222g0.onLoadCanceled(this.f9439a, this.f9440b, c2297w, c2207a0);
        }

        /* renamed from: i */
        public /* synthetic */ void m18451j(AbstractC2222g0 abstractC2222g0, C2297w c2297w, C2207a0 c2207a0) {
            abstractC2222g0.onLoadCompleted(this.f9439a, this.f9440b, c2297w, c2207a0);
        }

        /* renamed from: k */
        public /* synthetic */ void m18449l(AbstractC2222g0 abstractC2222g0, C2297w c2297w, C2207a0 c2207a0, IOException iOException, boolean z) {
            abstractC2222g0.onLoadError(this.f9439a, this.f9440b, c2297w, c2207a0, iOException, z);
        }

        /* renamed from: m */
        public /* synthetic */ void m18447n(AbstractC2222g0 abstractC2222g0, C2297w c2297w, C2207a0 c2207a0) {
            abstractC2222g0.onLoadStarted(this.f9439a, this.f9440b, c2297w, c2207a0);
        }

        /* renamed from: o */
        public /* synthetic */ void m18445p(AbstractC2222g0 abstractC2222g0, AbstractC2216e0.C2217a c2217a, C2207a0 c2207a0) {
            abstractC2222g0.onUpstreamDiscarded(this.f9439a, c2217a, c2207a0);
        }

        /* renamed from: A */
        public void m18466A(C2297w c2297w, int i, int i2, C2521v0 c2521v0, int i3, Object obj, long j, long j2) {
            m18465B(c2297w, new C2207a0(i, i2, c2521v0, i3, obj, m18459b(j), m18459b(j2)));
        }

        /* renamed from: B */
        public void m18465B(final C2297w c2297w, final C2207a0 c2207a0) {
            Iterator<C2224a> it = this.f9441c.iterator();
            while (it.hasNext()) {
                C2224a next = it.next();
                final AbstractC2222g0 abstractC2222g0 = next.f9444b;
                C2476p0.m17444F0(next.f9443a, new Runnable() { // from class: c.i.a.a.m2.f
                    {
                        AbstractC2222g0.C2223a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC2222g0.C2223a.this.m18447n(abstractC2222g0, c2297w, c2207a0);
                    }
                });
            }
        }

        /* renamed from: C */
        public void m18464C(AbstractC2222g0 abstractC2222g0) {
            Iterator<C2224a> it = this.f9441c.iterator();
            while (it.hasNext()) {
                C2224a next = it.next();
                if (next.f9444b == abstractC2222g0) {
                    this.f9441c.remove(next);
                }
            }
        }

        /* renamed from: D */
        public void m18463D(int i, long j, long j2) {
            m18462E(new C2207a0(1, i, null, 3, null, m18459b(j), m18459b(j2)));
        }

        /* renamed from: E */
        public void m18462E(final C2207a0 c2207a0) {
            final AbstractC2216e0.C2217a c2217a = (AbstractC2216e0.C2217a) C2445f.m17560e(this.f9440b);
            Iterator<C2224a> it = this.f9441c.iterator();
            while (it.hasNext()) {
                C2224a next = it.next();
                final AbstractC2222g0 abstractC2222g0 = next.f9444b;
                C2476p0.m17444F0(next.f9443a, new Runnable() { // from class: c.i.a.a.m2.b
                    {
                        AbstractC2222g0.C2223a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC2222g0.C2223a.this.m18445p(abstractC2222g0, c2217a, c2207a0);
                    }
                });
            }
        }

        /* renamed from: F */
        public C2223a m18461F(int i, AbstractC2216e0.C2217a c2217a, long j) {
            return new C2223a(this.f9441c, i, c2217a, j);
        }

        /* renamed from: a */
        public void m18460a(Handler handler, AbstractC2222g0 abstractC2222g0) {
            C2445f.m17560e(handler);
            C2445f.m17560e(abstractC2222g0);
            this.f9441c.add(new C2224a(handler, abstractC2222g0));
        }

        /* renamed from: c */
        public void m18458c(int i, C2521v0 c2521v0, int i2, Object obj, long j) {
            m18457d(new C2207a0(1, i, c2521v0, i2, obj, m18459b(j), -9223372036854775807L));
        }

        /* renamed from: d */
        public void m18457d(final C2207a0 c2207a0) {
            Iterator<C2224a> it = this.f9441c.iterator();
            while (it.hasNext()) {
                C2224a next = it.next();
                final AbstractC2222g0 abstractC2222g0 = next.f9444b;
                C2476p0.m17444F0(next.f9443a, new Runnable() { // from class: c.i.a.a.m2.e
                    {
                        AbstractC2222g0.C2223a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC2222g0.C2223a.this.m18455f(abstractC2222g0, c2207a0);
                    }
                });
            }
        }

        /* renamed from: q */
        public void m18444q(C2297w c2297w, int i) {
            m18443r(c2297w, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        /* renamed from: r */
        public void m18443r(C2297w c2297w, int i, int i2, C2521v0 c2521v0, int i3, Object obj, long j, long j2) {
            m18442s(c2297w, new C2207a0(i, i2, c2521v0, i3, obj, m18459b(j), m18459b(j2)));
        }

        /* renamed from: s */
        public void m18442s(final C2297w c2297w, final C2207a0 c2207a0) {
            Iterator<C2224a> it = this.f9441c.iterator();
            while (it.hasNext()) {
                C2224a next = it.next();
                final AbstractC2222g0 abstractC2222g0 = next.f9444b;
                C2476p0.m17444F0(next.f9443a, new Runnable() { // from class: c.i.a.a.m2.g
                    {
                        AbstractC2222g0.C2223a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC2222g0.C2223a.this.m18453h(abstractC2222g0, c2297w, c2207a0);
                    }
                });
            }
        }

        /* renamed from: t */
        public void m18441t(C2297w c2297w, int i) {
            m18440u(c2297w, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        /* renamed from: u */
        public void m18440u(C2297w c2297w, int i, int i2, C2521v0 c2521v0, int i3, Object obj, long j, long j2) {
            m18439v(c2297w, new C2207a0(i, i2, c2521v0, i3, obj, m18459b(j), m18459b(j2)));
        }

        /* renamed from: v */
        public void m18439v(final C2297w c2297w, final C2207a0 c2207a0) {
            Iterator<C2224a> it = this.f9441c.iterator();
            while (it.hasNext()) {
                C2224a next = it.next();
                final AbstractC2222g0 abstractC2222g0 = next.f9444b;
                C2476p0.m17444F0(next.f9443a, new Runnable() { // from class: c.i.a.a.m2.d
                    {
                        AbstractC2222g0.C2223a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC2222g0.C2223a.this.m18451j(abstractC2222g0, c2297w, c2207a0);
                    }
                });
            }
        }

        /* renamed from: w */
        public void m18438w(C2297w c2297w, int i, int i2, C2521v0 c2521v0, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
            m18436y(c2297w, new C2207a0(i, i2, c2521v0, i3, obj, m18459b(j), m18459b(j2)), iOException, z);
        }

        /* renamed from: x */
        public void m18437x(C2297w c2297w, int i, IOException iOException, boolean z) {
            m18438w(c2297w, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
        }

        /* renamed from: y */
        public void m18436y(final C2297w c2297w, final C2207a0 c2207a0, final IOException iOException, final boolean z) {
            Iterator<C2224a> it = this.f9441c.iterator();
            while (it.hasNext()) {
                C2224a next = it.next();
                final AbstractC2222g0 abstractC2222g0 = next.f9444b;
                C2476p0.m17444F0(next.f9443a, new Runnable() { // from class: c.i.a.a.m2.c
                    {
                        AbstractC2222g0.C2223a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC2222g0.C2223a.this.m18449l(abstractC2222g0, c2297w, c2207a0, iOException, z);
                    }
                });
            }
        }

        /* renamed from: z */
        public void m18435z(C2297w c2297w, int i) {
            m18466A(c2297w, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }
    }

    void onDownstreamFormatChanged(int i, AbstractC2216e0.C2217a c2217a, C2207a0 c2207a0);

    void onLoadCanceled(int i, AbstractC2216e0.C2217a c2217a, C2297w c2297w, C2207a0 c2207a0);

    void onLoadCompleted(int i, AbstractC2216e0.C2217a c2217a, C2297w c2297w, C2207a0 c2207a0);

    void onLoadError(int i, AbstractC2216e0.C2217a c2217a, C2297w c2297w, C2207a0 c2207a0, IOException iOException, boolean z);

    void onLoadStarted(int i, AbstractC2216e0.C2217a c2217a, C2297w c2297w, C2207a0 c2207a0);

    void onUpstreamDiscarded(int i, AbstractC2216e0.C2217a c2217a, C2207a0 c2207a0);
}
