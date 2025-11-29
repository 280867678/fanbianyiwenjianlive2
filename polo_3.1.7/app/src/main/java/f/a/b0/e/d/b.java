package f.a.b0.e.d;

import f.a.d0.d;
import f.a.p;
import f.a.r;
import f.a.s;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;

/* compiled from: ObservableDelay.java */
/* loaded from: classes2.dex */
public final class b<T> extends f.a.b0.e.d.a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    public final long f14331c;

    /* renamed from: d  reason: collision with root package name */
    public final TimeUnit f14332d;

    /* renamed from: e  reason: collision with root package name */
    public final s f14333e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f14334f;

    /* compiled from: ObservableDelay.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements r<T>, f.a.y.b {

        /* renamed from: b  reason: collision with root package name */
        public final r<? super T> f14335b;

        /* renamed from: c  reason: collision with root package name */
        public final long f14336c;

        /* renamed from: d  reason: collision with root package name */
        public final TimeUnit f14337d;

        /* renamed from: e  reason: collision with root package name */
        public final s.c f14338e;

        /* renamed from: f  reason: collision with root package name */
        public final boolean f14339f;

        /* renamed from: g  reason: collision with root package name */
        public f.a.y.b f14340g;

        /* compiled from: ObservableDelay.java */
        /* renamed from: f.a.b0.e.d.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public final class RunnableC0173a implements Runnable {
            public RunnableC0173a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.this.f14335b.onComplete();
                } finally {
                    a.this.f14338e.dispose();
                }
            }
        }

        /* compiled from: ObservableDelay.java */
        /* renamed from: f.a.b0.e.d.b$a$b  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public final class RunnableC0174b implements Runnable {

            /* renamed from: b  reason: collision with root package name */
            public final Throwable f14342b;

            public RunnableC0174b(Throwable th) {
                this.f14342b = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.this.f14335b.onError(this.f14342b);
                } finally {
                    a.this.f14338e.dispose();
                }
            }
        }

        /* compiled from: ObservableDelay.java */
        /* loaded from: classes2.dex */
        public final class c implements Runnable {

            /* renamed from: b  reason: collision with root package name */
            public final T f14344b;

            public c(T t) {
                this.f14344b = t;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f14335b.onNext((T) this.f14344b);
            }
        }

        public a(r<? super T> rVar, long j, TimeUnit timeUnit, s.c cVar, boolean z) {
            this.f14335b = rVar;
            this.f14336c = j;
            this.f14337d = timeUnit;
            this.f14338e = cVar;
            this.f14339f = z;
        }

        @Override // f.a.y.b
        public void dispose() {
            this.f14340g.dispose();
            this.f14338e.dispose();
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return this.f14338e.isDisposed();
        }

        @Override // f.a.r
        public void onComplete() {
            this.f14338e.a(new RunnableC0173a(), this.f14336c, this.f14337d);
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            this.f14338e.a(new RunnableC0174b(th), this.f14339f ? this.f14336c : 0L, this.f14337d);
        }

        @Override // f.a.r
        public void onNext(T t) {
            this.f14338e.a(new c(t), this.f14336c, this.f14337d);
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            if (DisposableHelper.validate(this.f14340g, bVar)) {
                this.f14340g = bVar;
                this.f14335b.onSubscribe(this);
            }
        }
    }

    public b(p<T> pVar, long j, TimeUnit timeUnit, s sVar, boolean z) {
        super(pVar);
        this.f14331c = j;
        this.f14332d = timeUnit;
        this.f14333e = sVar;
        this.f14334f = z;
    }

    @Override // f.a.m
    public void b(r<? super T> rVar) {
        this.f14330b.a(new a(this.f14334f ? rVar : new d(rVar), this.f14331c, this.f14332d, this.f14333e.a(), this.f14334f));
    }
}
