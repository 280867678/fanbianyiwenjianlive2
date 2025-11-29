package p063c.p118i.p119a.p120a.p151m2;

import android.os.Handler;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p063c.p118i.p119a.p120a.C1838i0;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.m2.g0 */
/* loaded from: classes.dex */
public interface AbstractC2204g0 {

    /* renamed from: c.i.a.a.m2.g0$a */
    /* loaded from: classes.dex */
    public static class C2205a {

        /* renamed from: a */
        public final int f9433a;

        /* renamed from: b */
        public final AbstractC2198e0.C2199a f9434b;

        /* renamed from: c */
        private final CopyOnWriteArrayList<C2206a> f9435c;

        /* renamed from: d */
        private final long f9436d;

        /* renamed from: c.i.a.a.m2.g0$a$a */
        /* loaded from: classes.dex */
        public static final class C2206a {

            /* renamed from: a */
            public Handler f9437a;

            /* renamed from: b */
            public AbstractC2204g0 f9438b;

            public C2206a(Handler handler, AbstractC2204g0 abstractC2204g0) {
                this.f9437a = handler;
                this.f9438b = abstractC2204g0;
            }
        }

        public C2205a() {
            this(new CopyOnWriteArrayList(), 0, null, 0L);
        }

        private C2205a(CopyOnWriteArrayList<C2206a> copyOnWriteArrayList, int i, AbstractC2198e0.C2199a c2199a, long j) {
            this.f9435c = copyOnWriteArrayList;
            this.f9433a = i;
            this.f9434b = c2199a;
            this.f9436d = j;
        }

        /* renamed from: b */
        private long m10505b(long j) {
            long m8818d = C1838i0.m8818d(j);
            if (m8818d == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return this.f9436d + m8818d;
        }

        /* renamed from: e */
        public /* synthetic */ void mo8325f(AbstractC2204g0 abstractC2204g0, C2189a0 c2189a0) {
            abstractC2204g0.onDownstreamFormatChanged(this.f9433a, this.f9434b, c2189a0);
        }

        /* renamed from: g */
        public /* synthetic */ void mo8326h(AbstractC2204g0 abstractC2204g0, C2279w c2279w, C2189a0 c2189a0) {
            abstractC2204g0.onLoadCanceled(this.f9433a, this.f9434b, c2279w, c2189a0);
        }

        /* renamed from: i */
        public /* synthetic */ void mo8327j(AbstractC2204g0 abstractC2204g0, C2279w c2279w, C2189a0 c2189a0) {
            abstractC2204g0.onLoadCompleted(this.f9433a, this.f9434b, c2279w, c2189a0);
        }

        /* renamed from: k */
        public /* synthetic */ void mo8328l(AbstractC2204g0 abstractC2204g0, C2279w c2279w, C2189a0 c2189a0, IOException iOException, boolean z) {
            abstractC2204g0.onLoadError(this.f9433a, this.f9434b, c2279w, c2189a0, iOException, z);
        }

        /* renamed from: m */
        public /* synthetic */ void mo8329n(AbstractC2204g0 abstractC2204g0, C2279w c2279w, C2189a0 c2189a0) {
            abstractC2204g0.onLoadStarted(this.f9433a, this.f9434b, c2279w, c2189a0);
        }

        /* renamed from: o */
        public /* synthetic */ void mo8330p(AbstractC2204g0 abstractC2204g0, AbstractC2198e0.C2199a c2199a, C2189a0 c2189a0) {
            abstractC2204g0.onUpstreamDiscarded(this.f9433a, c2199a, c2189a0);
        }

        /* renamed from: A */
        public void mo8316A(C2279w c2279w, int i, int i2, C2503v0 c2503v0, int i3, Object obj, long j, long j2) {
            mo8317B(c2279w, new C2189a0(i, i2, c2503v0, i3, obj, m10505b(j), m10505b(j2)));
        }

        /* renamed from: B */
        public void mo8317B(final C2279w c2279w, final C2189a0 c2189a0) {
            Iterator<C2206a> it = this.f9435c.iterator();
            while (it.hasNext()) {
                C2206a next = it.next();
                final AbstractC2204g0 abstractC2204g0 = next.f9438b;
                C2458p0.m11905F0(next.f9437a, new Runnable() { // from class: c.i.a.a.m2.f
                    {
                        AbstractC2204g0.C2205a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC2204g0.C2205a.this.mo8329n(abstractC2204g0, c2279w, c2189a0);
                    }
                });
            }
        }

        /* renamed from: C */
        public void mo8318C(AbstractC2204g0 abstractC2204g0) {
            Iterator<C2206a> it = this.f9435c.iterator();
            while (it.hasNext()) {
                C2206a next = it.next();
                if (next.f9438b == abstractC2204g0) {
                    this.f9435c.remove(next);
                }
            }
        }

        /* renamed from: D */
        public void mo8319D(int i, long j, long j2) {
            mo8320E(new C2189a0(1, i, null, 3, null, m10505b(j), m10505b(j2)));
        }

        /* renamed from: E */
        public void mo8320E(final C2189a0 c2189a0) {
            final AbstractC2198e0.C2199a c2199a = (AbstractC2198e0.C2199a) C2427f.m11766e(this.f9434b);
            Iterator<C2206a> it = this.f9435c.iterator();
            while (it.hasNext()) {
                C2206a next = it.next();
                final AbstractC2204g0 abstractC2204g0 = next.f9438b;
                C2458p0.m11905F0(next.f9437a, new Runnable() { // from class: c.i.a.a.m2.b
                    {
                        AbstractC2204g0.C2205a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC2204g0.C2205a.this.mo8330p(abstractC2204g0, c2199a, c2189a0);
                    }
                });
            }
        }

        /* renamed from: F */
        public C2205a mo8321F(int i, AbstractC2198e0.C2199a c2199a, long j) {
            return new C2205a(this.f9435c, i, c2199a, j);
        }

        /* renamed from: a */
        public void mo8322a(Handler handler, AbstractC2204g0 abstractC2204g0) {
            C2427f.m11766e(handler);
            C2427f.m11766e(abstractC2204g0);
            this.f9435c.add(new C2206a(handler, abstractC2204g0));
        }

        /* renamed from: c */
        public void mo8323c(int i, C2503v0 c2503v0, int i2, Object obj, long j) {
            mo8324d(new C2189a0(1, i, c2503v0, i2, obj, m10505b(j), -9223372036854775807L));
        }

        /* renamed from: d */
        public void mo8324d(final C2189a0 c2189a0) {
            Iterator<C2206a> it = this.f9435c.iterator();
            while (it.hasNext()) {
                C2206a next = it.next();
                final AbstractC2204g0 abstractC2204g0 = next.f9438b;
                C2458p0.m11905F0(next.f9437a, new Runnable() { // from class: c.i.a.a.m2.e
                    {
                        AbstractC2204g0.C2205a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC2204g0.C2205a.this.mo8325f(abstractC2204g0, c2189a0);
                    }
                });
            }
        }

        /* renamed from: q */
        public void mo8331q(C2279w c2279w, int i) {
            mo8332r(c2279w, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        /* renamed from: r */
        public void mo8332r(C2279w c2279w, int i, int i2, C2503v0 c2503v0, int i3, Object obj, long j, long j2) {
            mo8333s(c2279w, new C2189a0(i, i2, c2503v0, i3, obj, m10505b(j), m10505b(j2)));
        }

        /* renamed from: s */
        public void mo8333s(final C2279w c2279w, final C2189a0 c2189a0) {
            Iterator<C2206a> it = this.f9435c.iterator();
            while (it.hasNext()) {
                C2206a next = it.next();
                final AbstractC2204g0 abstractC2204g0 = next.f9438b;
                C2458p0.m11905F0(next.f9437a, new Runnable() { // from class: c.i.a.a.m2.g
                    {
                        AbstractC2204g0.C2205a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC2204g0.C2205a.this.mo8326h(abstractC2204g0, c2279w, c2189a0);
                    }
                });
            }
        }

        /* renamed from: t */
        public void mo8334t(C2279w c2279w, int i) {
            mo8335u(c2279w, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        /* renamed from: u */
        public void mo8335u(C2279w c2279w, int i, int i2, C2503v0 c2503v0, int i3, Object obj, long j, long j2) {
            mo8336v(c2279w, new C2189a0(i, i2, c2503v0, i3, obj, m10505b(j), m10505b(j2)));
        }

        /* renamed from: v */
        public void mo8336v(final C2279w c2279w, final C2189a0 c2189a0) {
            Iterator<C2206a> it = this.f9435c.iterator();
            while (it.hasNext()) {
                C2206a next = it.next();
                final AbstractC2204g0 abstractC2204g0 = next.f9438b;
                C2458p0.m11905F0(next.f9437a, new Runnable() { // from class: c.i.a.a.m2.d
                    {
                        AbstractC2204g0.C2205a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC2204g0.C2205a.this.mo8327j(abstractC2204g0, c2279w, c2189a0);
                    }
                });
            }
        }

        /* renamed from: w */
        public void mo8337w(C2279w c2279w, int i, int i2, C2503v0 c2503v0, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
            mo8339y(c2279w, new C2189a0(i, i2, c2503v0, i3, obj, m10505b(j), m10505b(j2)), iOException, z);
        }

        /* renamed from: x */
        public void mo8338x(C2279w c2279w, int i, IOException iOException, boolean z) {
            mo8337w(c2279w, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
        }

        /* renamed from: y */
        public void mo8339y(final C2279w c2279w, final C2189a0 c2189a0, final IOException iOException, final boolean z) {
            Iterator<C2206a> it = this.f9435c.iterator();
            while (it.hasNext()) {
                C2206a next = it.next();
                final AbstractC2204g0 abstractC2204g0 = next.f9438b;
                C2458p0.m11905F0(next.f9437a, new Runnable() { // from class: c.i.a.a.m2.c
                    {
                        AbstractC2204g0.C2205a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC2204g0.C2205a.this.mo8328l(abstractC2204g0, c2279w, c2189a0, iOException, z);
                    }
                });
            }
        }

        /* renamed from: z */
        public void mo8340z(C2279w c2279w, int i) {
            mo8316A(c2279w, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }
    }

    void onDownstreamFormatChanged(int i, AbstractC2198e0.C2199a c2199a, C2189a0 c2189a0);

    void onLoadCanceled(int i, AbstractC2198e0.C2199a c2199a, C2279w c2279w, C2189a0 c2189a0);

    void onLoadCompleted(int i, AbstractC2198e0.C2199a c2199a, C2279w c2279w, C2189a0 c2189a0);

    void onLoadError(int i, AbstractC2198e0.C2199a c2199a, C2279w c2279w, C2189a0 c2189a0, IOException iOException, boolean z);

    void onLoadStarted(int i, AbstractC2198e0.C2199a c2199a, C2279w c2279w, C2189a0 c2189a0);

    void onUpstreamDiscarded(int i, AbstractC2198e0.C2199a c2199a, C2189a0 c2189a0);
}
