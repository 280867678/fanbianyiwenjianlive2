package io.reactivex.internal.operators.mixed;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.AbstractC18590z;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicReference;

@AbstractC17757d
/* loaded from: classes3.dex */
public final class ObservableSwitchMapCompletable<T> extends AbstractC17725a {

    /* renamed from: a */
    final AbstractC18590z<T> f57715a;

    /* renamed from: b */
    final AbstractC17774h<? super T, ? extends AbstractC17814g> f57716b;

    /* renamed from: c */
    final boolean f57717c;

    public ObservableSwitchMapCompletable(AbstractC18590z<T> zVar, AbstractC17774h<? super T, ? extends AbstractC17814g> hVar, boolean z) {
        this.f57715a = zVar;
        this.f57716b = hVar;
        this.f57717c = z;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        if (!C18189a.m16786a(this.f57715a, this.f57716b, dVar)) {
            this.f57715a.subscribe(new SwitchMapCompletableObserver(dVar, this.f57716b, this.f57717c));
        }
    }

    /* loaded from: classes.dex */
    static final class SwitchMapCompletableObserver<T> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: f */
        static final SwitchMapInnerObserver f57718f = new SwitchMapInnerObserver(null);

        /* renamed from: a */
        final AbstractC17785d f57719a;

        /* renamed from: b */
        final AbstractC17774h<? super T, ? extends AbstractC17814g> f57720b;

        /* renamed from: c */
        final boolean f57721c;

        /* renamed from: d */
        final AtomicThrowable f57722d = new AtomicThrowable();

        /* renamed from: e */
        final AtomicReference<SwitchMapInnerObserver> f57723e = new AtomicReference<>();

        /* renamed from: g */
        volatile boolean f57724g;

        /* renamed from: h */
        AbstractC17789b f57725h;

        SwitchMapCompletableObserver(AbstractC17785d dVar, AbstractC17774h<? super T, ? extends AbstractC17814g> hVar, boolean z) {
            this.f57719a = dVar;
            this.f57720b = hVar;
            this.f57721c = z;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57725h, bVar)) {
                this.f57725h = bVar;
                this.f57719a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            SwitchMapInnerObserver switchMapInnerObserver;
            try {
                AbstractC17814g gVar = (AbstractC17814g) C17871a.m16931a(this.f57720b.apply(t), "The mapper returned a null CompletableSource");
                SwitchMapInnerObserver switchMapInnerObserver2 = new SwitchMapInnerObserver(this);
                do {
                    switchMapInnerObserver = this.f57723e.get();
                    if (switchMapInnerObserver == f57718f) {
                        return;
                    }
                } while (!this.f57723e.compareAndSet(switchMapInnerObserver, switchMapInnerObserver2));
                if (switchMapInnerObserver != null) {
                    switchMapInnerObserver.dispose();
                }
                gVar.mo16999a(switchMapInnerObserver2);
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.f57725h.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (!this.f57722d.addThrowable(th)) {
                C17793a.m17090a(th);
            } else if (this.f57721c) {
                onComplete();
            } else {
                m16790a();
                Throwable terminate = this.f57722d.terminate();
                if (terminate != ExceptionHelper.f58984a) {
                    this.f57719a.onError(terminate);
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.f57724g = true;
            if (this.f57723e.get() == null) {
                Throwable terminate = this.f57722d.terminate();
                if (terminate == null) {
                    this.f57719a.onComplete();
                } else {
                    this.f57719a.onError(terminate);
                }
            }
        }

        /* renamed from: a */
        void m16790a() {
            SwitchMapInnerObserver andSet = this.f57723e.getAndSet(f57718f);
            if (andSet != null && andSet != f57718f) {
                andSet.dispose();
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57725h.dispose();
            m16790a();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57723e.get() == f57718f;
        }

        /* renamed from: a */
        void m16788a(SwitchMapInnerObserver switchMapInnerObserver, Throwable th) {
            if (!this.f57723e.compareAndSet(switchMapInnerObserver, null) || !this.f57722d.addThrowable(th)) {
                C17793a.m17090a(th);
            } else if (!this.f57721c) {
                dispose();
                Throwable terminate = this.f57722d.terminate();
                if (terminate != ExceptionHelper.f58984a) {
                    this.f57719a.onError(terminate);
                }
            } else if (this.f57724g) {
                this.f57719a.onError(this.f57722d.terminate());
            }
        }

        /* renamed from: a */
        void m16789a(SwitchMapInnerObserver switchMapInnerObserver) {
            if (this.f57723e.compareAndSet(switchMapInnerObserver, null) && this.f57724g) {
                Throwable terminate = this.f57722d.terminate();
                if (terminate == null) {
                    this.f57719a.onComplete();
                } else {
                    this.f57719a.onError(terminate);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public static final class SwitchMapInnerObserver extends AtomicReference<AbstractC17789b> implements AbstractC17785d {
            private static final long serialVersionUID = -8003404460084760287L;
            final SwitchMapCompletableObserver<?> parent;

            SwitchMapInnerObserver(SwitchMapCompletableObserver<?> switchMapCompletableObserver) {
                this.parent = switchMapCompletableObserver;
            }

            @Override // io.reactivex.AbstractC17785d
            public void onSubscribe(AbstractC17789b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }

            @Override // io.reactivex.AbstractC17785d
            public void onError(Throwable th) {
                this.parent.m16788a(this, th);
            }

            @Override // io.reactivex.AbstractC17785d
            public void onComplete() {
                this.parent.m16789a(this);
            }

            void dispose() {
                DisposableHelper.dispose(this);
            }
        }
    }
}
