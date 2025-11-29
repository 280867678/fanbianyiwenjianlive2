package io.reactivex.internal.operators.observable;

import f.a.a0.h;
import f.a.b0.e.d.a;
import f.a.b0.i.d;
import f.a.g0.c;
import f.a.m;
import f.a.p;
import f.a.r;
import f.a.y.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableRepeatWhen<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    public final h<? super m<Object>, ? extends p<?>> f14896c;

    /* loaded from: classes2.dex */
    public static final class RepeatWhenObserver<T> extends AtomicInteger implements r<T>, b {
        public static final long serialVersionUID = 802743776666017014L;
        public volatile boolean active;
        public final r<? super T> downstream;
        public final c<Object> signaller;
        public final p<T> source;
        public final AtomicInteger wip = new AtomicInteger();
        public final AtomicThrowable error = new AtomicThrowable();
        public final RepeatWhenObserver<T>.InnerRepeatObserver inner = new InnerRepeatObserver();
        public final AtomicReference<b> upstream = new AtomicReference<>();

        /* loaded from: classes2.dex */
        public final class InnerRepeatObserver extends AtomicReference<b> implements r<Object> {
            public static final long serialVersionUID = 3254781284376480842L;

            public InnerRepeatObserver() {
            }

            @Override // f.a.r
            public void onComplete() {
                RepeatWhenObserver.this.innerComplete();
            }

            @Override // f.a.r
            public void onError(Throwable th) {
                RepeatWhenObserver.this.innerError(th);
            }

            @Override // f.a.r
            public void onNext(Object obj) {
                RepeatWhenObserver.this.innerNext();
            }

            @Override // f.a.r
            public void onSubscribe(b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }
        }

        public RepeatWhenObserver(r<? super T> rVar, c<Object> cVar, p<T> pVar) {
            this.downstream = rVar;
            this.signaller = cVar;
            this.source = pVar;
        }

        @Override // f.a.y.b
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            DisposableHelper.dispose(this.inner);
        }

        public void innerComplete() {
            DisposableHelper.dispose(this.upstream);
            d.a(this.downstream, this, this.error);
        }

        public void innerError(Throwable th) {
            DisposableHelper.dispose(this.upstream);
            d.a((r<?>) this.downstream, th, (AtomicInteger) this, this.error);
        }

        public void innerNext() {
            subscribeNext();
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.upstream.get());
        }

        @Override // f.a.r
        public void onComplete() {
            DisposableHelper.replace(this.upstream, null);
            this.active = false;
            this.signaller.onNext(0);
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            DisposableHelper.dispose(this.inner);
            d.a((r<?>) this.downstream, th, (AtomicInteger) this, this.error);
        }

        @Override // f.a.r
        public void onNext(T t) {
            d.a(this.downstream, t, this, this.error);
        }

        @Override // f.a.r
        public void onSubscribe(b bVar) {
            DisposableHelper.setOnce(this.upstream, bVar);
        }

        public void subscribeNext() {
            if (this.wip.getAndIncrement() == 0) {
                while (!isDisposed()) {
                    if (!this.active) {
                        this.active = true;
                        this.source.a(this);
                    }
                    if (this.wip.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }
    }

    public ObservableRepeatWhen(p<T> pVar, h<? super m<Object>, ? extends p<?>> hVar) {
        super(pVar);
        this.f14896c = hVar;
    }

    @Override // f.a.m
    public void b(r<? super T> rVar) {
        c<T> l = PublishSubject.m().l();
        try {
            Object apply = this.f14896c.apply(l);
            f.a.b0.b.b.a(apply, "The handler returned a null ObservableSource");
            p pVar = (p) apply;
            RepeatWhenObserver repeatWhenObserver = new RepeatWhenObserver(rVar, l, this.f14330b);
            rVar.onSubscribe(repeatWhenObserver);
            pVar.a(repeatWhenObserver.inner);
            repeatWhenObserver.subscribeNext();
        } catch (Throwable th) {
            f.a.z.a.b(th);
            EmptyDisposable.error(th, rVar);
        }
    }
}
