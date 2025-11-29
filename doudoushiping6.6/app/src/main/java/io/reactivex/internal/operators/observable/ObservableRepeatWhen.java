package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.C18526g;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.subjects.AbstractC18578c;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class ObservableRepeatWhen<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final AbstractC17774h<? super AbstractC18590z<Object>, ? extends AbstractC17740ae<?>> f57901b;

    public ObservableRepeatWhen(AbstractC17740ae<T> aeVar, AbstractC17774h<? super AbstractC18590z<Object>, ? extends AbstractC17740ae<?>> hVar) {
        super(aeVar);
        this.f57901b = hVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        AbstractC18578c<T> aa = PublishSubject.m15629a().m15572aa();
        try {
            AbstractC17740ae aeVar = (AbstractC17740ae) C17871a.m16931a(this.f57901b.apply(aa), "The handler returned a null ObservableSource");
            RepeatWhenObserver repeatWhenObserver = new RepeatWhenObserver(agVar, aa, this.f58049a);
            agVar.onSubscribe(repeatWhenObserver);
            aeVar.subscribe(repeatWhenObserver.inner);
            repeatWhenObserver.subscribeNext();
        } catch (Throwable th) {
            C17797a.m17024b(th);
            EmptyDisposable.error(th, agVar);
        }
    }

    /* loaded from: classes.dex */
    static final class RepeatWhenObserver<T> extends AtomicInteger implements AbstractC17742ag<T>, AbstractC17789b {
        private static final long serialVersionUID = 802743776666017014L;
        volatile boolean active;
        final AbstractC17742ag<? super T> actual;
        final AbstractC18578c<Object> signaller;
        final AbstractC17740ae<T> source;
        final AtomicInteger wip = new AtomicInteger();
        final AtomicThrowable error = new AtomicThrowable();
        final RepeatWhenObserver<T>.InnerRepeatObserver inner = new InnerRepeatObserver();

        /* renamed from: d */
        final AtomicReference<AbstractC17789b> f57902d = new AtomicReference<>();

        RepeatWhenObserver(AbstractC17742ag<? super T> agVar, AbstractC18578c<Object> cVar, AbstractC17740ae<T> aeVar) {
            this.actual = agVar;
            this.signaller = cVar;
            this.source = aeVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            DisposableHelper.replace(this.f57902d, bVar);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            C18526g.m16562a(this.actual, t, this, this.error);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            DisposableHelper.dispose(this.inner);
            C18526g.m16561a((AbstractC17742ag<?>) this.actual, th, (AtomicInteger) this, this.error);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.active = false;
            this.signaller.onNext(0);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.f57902d.get());
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this.f57902d);
            DisposableHelper.dispose(this.inner);
        }

        void innerNext() {
            subscribeNext();
        }

        void innerError(Throwable th) {
            DisposableHelper.dispose(this.f57902d);
            C18526g.m16561a((AbstractC17742ag<?>) this.actual, th, (AtomicInteger) this, this.error);
        }

        void innerComplete() {
            DisposableHelper.dispose(this.f57902d);
            C18526g.m16560a(this.actual, this, this.error);
        }

        void subscribeNext() {
            if (this.wip.getAndIncrement() == 0) {
                while (!isDisposed()) {
                    if (!this.active) {
                        this.active = true;
                        this.source.subscribe(this);
                    }
                    if (this.wip.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        /* loaded from: classes.dex */
        final class InnerRepeatObserver extends AtomicReference<AbstractC17789b> implements AbstractC17742ag<Object> {
            private static final long serialVersionUID = 3254781284376480842L;

            InnerRepeatObserver() {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onNext(Object obj) {
                RepeatWhenObserver.this.innerNext();
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                RepeatWhenObserver.this.innerError(th);
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onComplete() {
                RepeatWhenObserver.this.innerComplete();
            }
        }
    }
}
