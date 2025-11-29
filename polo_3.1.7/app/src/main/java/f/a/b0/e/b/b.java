package f.a.b0.e.b;

import f.a.f;
import f.a.g;
import f.a.s;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;

/* compiled from: FlowableDelay.java */
/* loaded from: classes2.dex */
public final class b<T> extends f.a.b0.e.b.a<T, T> {

    /* renamed from: d  reason: collision with root package name */
    public final long f14286d;

    /* renamed from: e  reason: collision with root package name */
    public final TimeUnit f14287e;

    /* renamed from: f  reason: collision with root package name */
    public final s f14288f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f14289g;

    /* compiled from: FlowableDelay.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements g<T>, h.b.c {

        /* renamed from: b  reason: collision with root package name */
        public final h.b.b<? super T> f14290b;

        /* renamed from: c  reason: collision with root package name */
        public final long f14291c;

        /* renamed from: d  reason: collision with root package name */
        public final TimeUnit f14292d;

        /* renamed from: e  reason: collision with root package name */
        public final s.c f14293e;

        /* renamed from: f  reason: collision with root package name */
        public final boolean f14294f;

        /* renamed from: g  reason: collision with root package name */
        public h.b.c f14295g;

        /* compiled from: FlowableDelay.java */
        /* renamed from: f.a.b0.e.b.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public final class RunnableC0171a implements Runnable {
            public RunnableC0171a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.this.f14290b.onComplete();
                } finally {
                    a.this.f14293e.dispose();
                }
            }
        }

        /* compiled from: FlowableDelay.java */
        /* renamed from: f.a.b0.e.b.b$a$b  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public final class RunnableC0172b implements Runnable {

            /* renamed from: b  reason: collision with root package name */
            public final Throwable f14297b;

            public RunnableC0172b(Throwable th) {
                this.f14297b = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.this.f14290b.onError(this.f14297b);
                } finally {
                    a.this.f14293e.dispose();
                }
            }
        }

        /* compiled from: FlowableDelay.java */
        /* loaded from: classes2.dex */
        public final class c implements Runnable {

            /* renamed from: b  reason: collision with root package name */
            public final T f14299b;

            public c(T t) {
                this.f14299b = t;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f14290b.onNext((T) this.f14299b);
            }
        }

        public a(h.b.b<? super T> bVar, long j, TimeUnit timeUnit, s.c cVar, boolean z) {
            this.f14290b = bVar;
            this.f14291c = j;
            this.f14292d = timeUnit;
            this.f14293e = cVar;
            this.f14294f = z;
        }

        @Override // h.b.c
        public void cancel() {
            this.f14295g.cancel();
            this.f14293e.dispose();
        }

        @Override // h.b.b
        public void onComplete() {
            this.f14293e.a(new RunnableC0171a(), this.f14291c, this.f14292d);
        }

        @Override // h.b.b
        public void onError(Throwable th) {
            this.f14293e.a(new RunnableC0172b(th), this.f14294f ? this.f14291c : 0L, this.f14292d);
        }

        @Override // h.b.b
        public void onNext(T t) {
            this.f14293e.a(new c(t), this.f14291c, this.f14292d);
        }

        @Override // f.a.g, h.b.b
        public void onSubscribe(h.b.c cVar) {
            if (SubscriptionHelper.validate(this.f14295g, cVar)) {
                this.f14295g = cVar;
                this.f14290b.onSubscribe(this);
            }
        }

        @Override // h.b.c
        public void request(long j) {
            this.f14295g.request(j);
        }
    }

    public b(f<T> fVar, long j, TimeUnit timeUnit, s sVar, boolean z) {
        super(fVar);
        this.f14286d = j;
        this.f14287e = timeUnit;
        this.f14288f = sVar;
        this.f14289g = z;
    }

    @Override // f.a.f
    public void b(h.b.b<? super T> bVar) {
        this.f14285c.a((g) new a(this.f14289g ? bVar : new f.a.h0.a(bVar), this.f14286d, this.f14287e, this.f14288f.a(), this.f14289g));
    }
}
