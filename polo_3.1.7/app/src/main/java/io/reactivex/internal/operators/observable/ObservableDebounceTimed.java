package io.reactivex.internal.operators.observable;

import f.a.d0.d;
import f.a.p;
import f.a.r;
import f.a.s;
import f.a.y.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableDebounceTimed<T> extends f.a.b0.e.d.a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    public final long f14856c;

    /* renamed from: d  reason: collision with root package name */
    public final TimeUnit f14857d;

    /* renamed from: e  reason: collision with root package name */
    public final s f14858e;

    /* loaded from: classes2.dex */
    public static final class DebounceEmitter<T> extends AtomicReference<b> implements Runnable, b {
        public static final long serialVersionUID = 6812032969491025141L;
        public final long idx;
        public final AtomicBoolean once = new AtomicBoolean();
        public final a<T> parent;
        public final T value;

        public DebounceEmitter(T t, long j, a<T> aVar) {
            this.value = t;
            this.idx = j;
            this.parent = aVar;
        }

        @Override // f.a.y.b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return get() == DisposableHelper.DISPOSED;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.once.compareAndSet(false, true)) {
                this.parent.a(this.idx, this.value, this);
            }
        }

        public void setResource(b bVar) {
            DisposableHelper.replace(this, bVar);
        }
    }

    /* loaded from: classes2.dex */
    public static final class a<T> implements r<T>, b {

        /* renamed from: b  reason: collision with root package name */
        public final r<? super T> f14859b;

        /* renamed from: c  reason: collision with root package name */
        public final long f14860c;

        /* renamed from: d  reason: collision with root package name */
        public final TimeUnit f14861d;

        /* renamed from: e  reason: collision with root package name */
        public final s.c f14862e;

        /* renamed from: f  reason: collision with root package name */
        public b f14863f;

        /* renamed from: g  reason: collision with root package name */
        public b f14864g;

        /* renamed from: h  reason: collision with root package name */
        public volatile long f14865h;

        /* renamed from: i  reason: collision with root package name */
        public boolean f14866i;

        public a(r<? super T> rVar, long j, TimeUnit timeUnit, s.c cVar) {
            this.f14859b = rVar;
            this.f14860c = j;
            this.f14861d = timeUnit;
            this.f14862e = cVar;
        }

        public void a(long j, T t, DebounceEmitter<T> debounceEmitter) {
            if (j == this.f14865h) {
                this.f14859b.onNext(t);
                debounceEmitter.dispose();
            }
        }

        @Override // f.a.y.b
        public void dispose() {
            this.f14863f.dispose();
            this.f14862e.dispose();
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return this.f14862e.isDisposed();
        }

        @Override // f.a.r
        public void onComplete() {
            if (!this.f14866i) {
                this.f14866i = true;
                b bVar = this.f14864g;
                if (bVar != null) {
                    bVar.dispose();
                }
                DebounceEmitter debounceEmitter = (DebounceEmitter) bVar;
                if (debounceEmitter != null) {
                    debounceEmitter.run();
                }
                this.f14859b.onComplete();
                this.f14862e.dispose();
            }
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            if (this.f14866i) {
                f.a.e0.a.b(th);
                return;
            }
            b bVar = this.f14864g;
            if (bVar != null) {
                bVar.dispose();
            }
            this.f14866i = true;
            this.f14859b.onError(th);
            this.f14862e.dispose();
        }

        @Override // f.a.r
        public void onNext(T t) {
            if (!this.f14866i) {
                long j = this.f14865h + 1;
                this.f14865h = j;
                b bVar = this.f14864g;
                if (bVar != null) {
                    bVar.dispose();
                }
                DebounceEmitter debounceEmitter = new DebounceEmitter(t, j, this);
                this.f14864g = debounceEmitter;
                debounceEmitter.setResource(this.f14862e.a(debounceEmitter, this.f14860c, this.f14861d));
            }
        }

        @Override // f.a.r
        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f14863f, bVar)) {
                this.f14863f = bVar;
                this.f14859b.onSubscribe(this);
            }
        }
    }

    public ObservableDebounceTimed(p<T> pVar, long j, TimeUnit timeUnit, s sVar) {
        super(pVar);
        this.f14856c = j;
        this.f14857d = timeUnit;
        this.f14858e = sVar;
    }

    @Override // f.a.m
    public void b(r<? super T> rVar) {
        this.f14330b.a(new a(new d(rVar), this.f14856c, this.f14857d, this.f14858e.a()));
    }
}
