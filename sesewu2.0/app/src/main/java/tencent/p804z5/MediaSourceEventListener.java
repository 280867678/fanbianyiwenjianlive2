package tencent.p804z5;

import android.os.Handler;
import java.io.IOException;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import tencent.p679v4.C;
import tencent.p679v4.Format;
import tencent.p774y6.C6958m0;
import tencent.p804z5.AbstractC7134d0;
import tencent.p804z5.MediaSourceEventListener;

/* renamed from: tencent.z5.e0 */
/* loaded from: classes.dex */
public interface MediaSourceEventListener {
    default void onDownstreamFormatChanged(int i, AbstractC7134d0.C7135a aVar, MediaLoadData a0Var) {
    }

    default void onLoadCanceled(int i, AbstractC7134d0.C7135a aVar, LoadEventInfo xVar, MediaLoadData a0Var) {
    }

    default void onLoadCompleted(int i, AbstractC7134d0.C7135a aVar, LoadEventInfo xVar, MediaLoadData a0Var) {
    }

    default void onLoadError(int i, AbstractC7134d0.C7135a aVar, LoadEventInfo xVar, MediaLoadData a0Var, IOException iOException, boolean z) {
    }

    default void onLoadStarted(int i, AbstractC7134d0.C7135a aVar, LoadEventInfo xVar, MediaLoadData a0Var) {
    }

    default void onUpstreamDiscarded(int i, AbstractC7134d0.C7135a aVar, MediaLoadData a0Var) {
    }

    /* compiled from: MediaSourceEventListener.java */
    /* renamed from: tencent.z5.e0$a */
    /* loaded from: classes.dex */
    public static class C7138a {

        /* renamed from: a */
        public final int f27011a;

        /* renamed from: b */
        public final AbstractC7134d0.C7135a f27012b;

        /* renamed from: c */
        public final CopyOnWriteArrayList<C7139a> f27013c;

        /* renamed from: d */
        public final long f27014d;

        /* compiled from: MediaSourceEventListener.java */
        /* renamed from: tencent.z5.e0$a$a */
        /* loaded from: classes.dex */
        public static final class C7139a {

            /* renamed from: a */
            public Handler f27015a;

            /* renamed from: b */
            public MediaSourceEventListener f27016b;

            public C7139a(Handler handler, MediaSourceEventListener e0Var) {
                this.f27015a = handler;
                this.f27016b = e0Var;
            }
        }

        public C7138a() {
            this.f27013c = new CopyOnWriteArrayList<>();
            this.f27011a = 0;
            this.f27012b = null;
            this.f27014d = 0L;
        }

        /* renamed from: a */
        public final long m356a(long j) {
            long c = C.m2787c(j);
            if (c == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return this.f27014d + c;
        }

        /* renamed from: b */
        public void m355b(int i, Format y0Var, int i2, Object obj, long j) {
            m354c(new MediaLoadData(1, i, y0Var, i2, obj, m356a(j), -9223372036854775807L));
        }

        /* renamed from: c */
        public void m354c(final MediaLoadData a0Var) {
            Iterator<C7139a> it = this.f27013c.iterator();
            while (it.hasNext()) {
                C7139a next = it.next();
                final MediaSourceEventListener e0Var = next.f27016b;
                C6958m0.m639N(next.f27015a, new Runnable() { // from class: tencent.z5.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceEventListener.C7138a aVar = MediaSourceEventListener.C7138a.this;
                        e0Var.onDownstreamFormatChanged(aVar.f27011a, aVar.f27012b, a0Var);
                    }
                });
            }
        }

        /* renamed from: d */
        public void m353d(LoadEventInfo xVar, int i) {
            m352e(xVar, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        /* renamed from: e */
        public void m352e(LoadEventInfo xVar, int i, int i2, Format y0Var, int i3, Object obj, long j, long j2) {
            m351f(xVar, new MediaLoadData(i, i2, y0Var, i3, obj, m356a(j), m356a(j2)));
        }

        /* renamed from: f */
        public void m351f(final LoadEventInfo xVar, final MediaLoadData a0Var) {
            Iterator<C7139a> it = this.f27013c.iterator();
            while (it.hasNext()) {
                C7139a next = it.next();
                final MediaSourceEventListener e0Var = next.f27016b;
                C6958m0.m639N(next.f27015a, new Runnable() { // from class: tencent.z5.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceEventListener.C7138a aVar = MediaSourceEventListener.C7138a.this;
                        e0Var.onLoadCanceled(aVar.f27011a, aVar.f27012b, xVar, a0Var);
                    }
                });
            }
        }

        /* renamed from: g */
        public void m350g(LoadEventInfo xVar, int i) {
            m349h(xVar, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        /* renamed from: h */
        public void m349h(LoadEventInfo xVar, int i, int i2, Format y0Var, int i3, Object obj, long j, long j2) {
            m348i(xVar, new MediaLoadData(i, i2, y0Var, i3, obj, m356a(j), m356a(j2)));
        }

        /* renamed from: i */
        public void m348i(final LoadEventInfo xVar, final MediaLoadData a0Var) {
            Iterator<C7139a> it = this.f27013c.iterator();
            while (it.hasNext()) {
                C7139a next = it.next();
                final MediaSourceEventListener e0Var = next.f27016b;
                C6958m0.m639N(next.f27015a, new Runnable() { // from class: tencent.z5.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceEventListener.C7138a aVar = MediaSourceEventListener.C7138a.this;
                        e0Var.onLoadCompleted(aVar.f27011a, aVar.f27012b, xVar, a0Var);
                    }
                });
            }
        }

        /* renamed from: j */
        public void m347j(LoadEventInfo xVar, int i, int i2, Format y0Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
            m345l(xVar, new MediaLoadData(i, i2, y0Var, i3, obj, m356a(j), m356a(j2)), iOException, z);
        }

        /* renamed from: k */
        public void m346k(LoadEventInfo xVar, int i, IOException iOException, boolean z) {
            m347j(xVar, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
        }

        /* renamed from: l */
        public void m345l(final LoadEventInfo xVar, final MediaLoadData a0Var, final IOException iOException, final boolean z) {
            Iterator<C7139a> it = this.f27013c.iterator();
            while (it.hasNext()) {
                C7139a next = it.next();
                final MediaSourceEventListener e0Var = next.f27016b;
                C6958m0.m639N(next.f27015a, new Runnable() { // from class: tencent.z5.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceEventListener.C7138a aVar = MediaSourceEventListener.C7138a.this;
                        e0Var.onLoadError(aVar.f27011a, aVar.f27012b, xVar, a0Var, iOException, z);
                    }
                });
            }
        }

        /* renamed from: m */
        public void m344m(LoadEventInfo xVar, int i) {
            m343n(xVar, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        /* renamed from: n */
        public void m343n(LoadEventInfo xVar, int i, int i2, Format y0Var, int i3, Object obj, long j, long j2) {
            m342o(xVar, new MediaLoadData(i, i2, y0Var, i3, obj, m356a(j), m356a(j2)));
        }

        /* renamed from: o */
        public void m342o(final LoadEventInfo xVar, final MediaLoadData a0Var) {
            Iterator<C7139a> it = this.f27013c.iterator();
            while (it.hasNext()) {
                C7139a next = it.next();
                final MediaSourceEventListener e0Var = next.f27016b;
                C6958m0.m639N(next.f27015a, new Runnable() { // from class: tencent.z5.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceEventListener.C7138a aVar = MediaSourceEventListener.C7138a.this;
                        e0Var.onLoadStarted(aVar.f27011a, aVar.f27012b, xVar, a0Var);
                    }
                });
            }
        }

        /* renamed from: p */
        public void m341p(int i, long j, long j2) {
            m340q(new MediaLoadData(1, i, null, 3, null, m356a(j), m356a(j2)));
        }

        /* renamed from: q */
        public void m340q(final MediaLoadData a0Var) {
            final AbstractC7134d0.C7135a aVar = this.f27012b;
            Objects.requireNonNull(aVar);
            Iterator<C7139a> it = this.f27013c.iterator();
            while (it.hasNext()) {
                C7139a next = it.next();
                final MediaSourceEventListener e0Var = next.f27016b;
                C6958m0.m639N(next.f27015a, new Runnable() { // from class: tencent.z5.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceEventListener.C7138a aVar2 = MediaSourceEventListener.C7138a.this;
                        e0Var.onUpstreamDiscarded(aVar2.f27011a, aVar, a0Var);
                    }
                });
            }
        }

        /* renamed from: r */
        public C7138a m339r(int i, AbstractC7134d0.C7135a aVar, long j) {
            return new C7138a(this.f27013c, i, aVar, j);
        }

        public C7138a(CopyOnWriteArrayList<C7139a> copyOnWriteArrayList, int i, AbstractC7134d0.C7135a aVar, long j) {
            this.f27013c = copyOnWriteArrayList;
            this.f27011a = i;
            this.f27012b = aVar;
            this.f27014d = j;
        }
    }
}
