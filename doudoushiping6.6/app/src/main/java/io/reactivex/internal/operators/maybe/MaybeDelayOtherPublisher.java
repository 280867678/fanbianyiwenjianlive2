package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18541o;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public final class MaybeDelayOtherPublisher<T, U> extends AbstractC18134a<T, T> {

    /* renamed from: b */
    final AbstractC20359b<U> f57487b;

    public MaybeDelayOtherPublisher(AbstractC18587w<T> wVar, AbstractC20359b<U> bVar) {
        super(wVar);
        this.f57487b = bVar;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        this.f57570a.mo15538a(new C18121a(tVar, this.f57487b));
    }

    /* renamed from: io.reactivex.internal.operators.maybe.MaybeDelayOtherPublisher$a */
    /* loaded from: classes.dex */
    static final class C18121a<T, U> implements AbstractC17789b, AbstractC18584t<T> {

        /* renamed from: a */
        final OtherSubscriber<T> f57488a;

        /* renamed from: b */
        final AbstractC20359b<U> f57489b;

        /* renamed from: c */
        AbstractC17789b f57490c;

        C18121a(AbstractC18584t<? super T> tVar, AbstractC20359b<U> bVar) {
            this.f57488a = new OtherSubscriber<>(tVar);
            this.f57489b = bVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57490c.dispose();
            this.f57490c = DisposableHelper.DISPOSED;
            SubscriptionHelper.cancel(this.f57488a);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return SubscriptionHelper.isCancelled(this.f57488a.get());
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57490c, bVar)) {
                this.f57490c = bVar;
                this.f57488a.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            this.f57490c = DisposableHelper.DISPOSED;
            this.f57488a.value = t;
            m16802a();
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            this.f57490c = DisposableHelper.DISPOSED;
            this.f57488a.error = th;
            m16802a();
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            this.f57490c = DisposableHelper.DISPOSED;
            m16802a();
        }

        /* renamed from: a */
        void m16802a() {
            this.f57489b.subscribe(this.f57488a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class OtherSubscriber<T> extends AtomicReference<AbstractC20361d> implements AbstractC18541o<Object> {
        private static final long serialVersionUID = -1215060610805418006L;
        final AbstractC18584t<? super T> actual;
        Throwable error;
        T value;

        OtherSubscriber(AbstractC18584t<? super T> tVar) {
            this.actual = tVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            SubscriptionHelper.setOnce(this, dVar, Long.MAX_VALUE);
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(Object obj) {
            AbstractC20361d dVar = get();
            if (dVar != SubscriptionHelper.CANCELLED) {
                lazySet(SubscriptionHelper.CANCELLED);
                dVar.cancel();
                onComplete();
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            Throwable th2 = this.error;
            if (th2 == null) {
                this.actual.onError(th);
            } else {
                this.actual.onError(new CompositeException(th2, th));
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            Throwable th = this.error;
            if (th != null) {
                this.actual.onError(th);
                return;
            }
            T t = this.value;
            if (t != null) {
                this.actual.onSuccess(t);
            } else {
                this.actual.onComplete();
            }
        }
    }
}
