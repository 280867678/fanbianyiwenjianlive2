package io.reactivex.internal.operators.mixed;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20361d;

@AbstractC17757d
/* loaded from: classes3.dex */
public final class FlowableSwitchMapCompletable<T> extends AbstractC17725a {

    /* renamed from: a */
    final AbstractC18536j<T> f57682a;

    /* renamed from: b */
    final AbstractC17774h<? super T, ? extends AbstractC17814g> f57683b;

    /* renamed from: c */
    final boolean f57684c;

    public FlowableSwitchMapCompletable(AbstractC18536j<T> jVar, AbstractC17774h<? super T, ? extends AbstractC17814g> hVar, boolean z) {
        this.f57682a = jVar;
        this.f57683b = hVar;
        this.f57684c = z;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        this.f57682a.m16385a((AbstractC18541o) new SwitchMapCompletableObserver(dVar, this.f57683b, this.f57684c));
    }

    /* loaded from: classes.dex */
    static final class SwitchMapCompletableObserver<T> implements AbstractC17789b, AbstractC18541o<T> {

        /* renamed from: f */
        static final SwitchMapInnerObserver f57685f = new SwitchMapInnerObserver(null);

        /* renamed from: a */
        final AbstractC17785d f57686a;

        /* renamed from: b */
        final AbstractC17774h<? super T, ? extends AbstractC17814g> f57687b;

        /* renamed from: c */
        final boolean f57688c;

        /* renamed from: d */
        final AtomicThrowable f57689d = new AtomicThrowable();

        /* renamed from: e */
        final AtomicReference<SwitchMapInnerObserver> f57690e = new AtomicReference<>();

        /* renamed from: g */
        volatile boolean f57691g;

        /* renamed from: h */
        AbstractC20361d f57692h;

        SwitchMapCompletableObserver(AbstractC17785d dVar, AbstractC17774h<? super T, ? extends AbstractC17814g> hVar, boolean z) {
            this.f57686a = dVar;
            this.f57687b = hVar;
            this.f57688c = z;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57692h, dVar)) {
                this.f57692h = dVar;
                this.f57686a.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            SwitchMapInnerObserver switchMapInnerObserver;
            try {
                AbstractC17814g gVar = (AbstractC17814g) C17871a.m16931a(this.f57687b.apply(t), "The mapper returned a null CompletableSource");
                SwitchMapInnerObserver switchMapInnerObserver2 = new SwitchMapInnerObserver(this);
                do {
                    switchMapInnerObserver = this.f57690e.get();
                    if (switchMapInnerObserver == f57685f) {
                        return;
                    }
                } while (!this.f57690e.compareAndSet(switchMapInnerObserver, switchMapInnerObserver2));
                if (switchMapInnerObserver != null) {
                    switchMapInnerObserver.dispose();
                }
                gVar.mo16999a(switchMapInnerObserver2);
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.f57692h.cancel();
                onError(th);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (!this.f57689d.addThrowable(th)) {
                C17793a.m17090a(th);
            } else if (this.f57688c) {
                onComplete();
            } else {
                m16793a();
                Throwable terminate = this.f57689d.terminate();
                if (terminate != ExceptionHelper.f58984a) {
                    this.f57686a.onError(terminate);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.f57691g = true;
            if (this.f57690e.get() == null) {
                Throwable terminate = this.f57689d.terminate();
                if (terminate == null) {
                    this.f57686a.onComplete();
                } else {
                    this.f57686a.onError(terminate);
                }
            }
        }

        /* renamed from: a */
        void m16793a() {
            SwitchMapInnerObserver andSet = this.f57690e.getAndSet(f57685f);
            if (andSet != null && andSet != f57685f) {
                andSet.dispose();
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57692h.cancel();
            m16793a();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57690e.get() == f57685f;
        }

        /* renamed from: a */
        void m16791a(SwitchMapInnerObserver switchMapInnerObserver, Throwable th) {
            if (!this.f57690e.compareAndSet(switchMapInnerObserver, null) || !this.f57689d.addThrowable(th)) {
                C17793a.m17090a(th);
            } else if (!this.f57688c) {
                dispose();
                Throwable terminate = this.f57689d.terminate();
                if (terminate != ExceptionHelper.f58984a) {
                    this.f57686a.onError(terminate);
                }
            } else if (this.f57691g) {
                this.f57686a.onError(this.f57689d.terminate());
            }
        }

        /* renamed from: a */
        void m16792a(SwitchMapInnerObserver switchMapInnerObserver) {
            if (this.f57690e.compareAndSet(switchMapInnerObserver, null) && this.f57691g) {
                Throwable terminate = this.f57689d.terminate();
                if (terminate == null) {
                    this.f57686a.onComplete();
                } else {
                    this.f57686a.onError(terminate);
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
                this.parent.m16791a(this, th);
            }

            @Override // io.reactivex.AbstractC17785d
            public void onComplete() {
                this.parent.m16792a(this);
            }

            void dispose() {
                DisposableHelper.dispose(this);
            }
        }
    }
}
