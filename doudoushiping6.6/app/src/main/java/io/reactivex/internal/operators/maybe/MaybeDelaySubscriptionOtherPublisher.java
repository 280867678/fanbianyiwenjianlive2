package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18541o;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public final class MaybeDelaySubscriptionOtherPublisher<T, U> extends AbstractC18134a<T, T> {

    /* renamed from: b */
    final AbstractC20359b<U> f57491b;

    public MaybeDelaySubscriptionOtherPublisher(AbstractC18587w<T> wVar, AbstractC20359b<U> bVar) {
        super(wVar);
        this.f57491b = bVar;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        this.f57491b.subscribe(new C18122a(tVar, this.f57570a));
    }

    /* renamed from: io.reactivex.internal.operators.maybe.MaybeDelaySubscriptionOtherPublisher$a */
    /* loaded from: classes.dex */
    static final class C18122a<T> implements AbstractC17789b, AbstractC18541o<Object> {

        /* renamed from: a */
        final DelayMaybeObserver<T> f57492a;

        /* renamed from: b */
        AbstractC18587w<T> f57493b;

        /* renamed from: c */
        AbstractC20361d f57494c;

        C18122a(AbstractC18584t<? super T> tVar, AbstractC18587w<T> wVar) {
            this.f57492a = new DelayMaybeObserver<>(tVar);
            this.f57493b = wVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57494c, dVar)) {
                this.f57494c = dVar;
                this.f57492a.actual.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(Object obj) {
            if (this.f57494c != SubscriptionHelper.CANCELLED) {
                this.f57494c.cancel();
                this.f57494c = SubscriptionHelper.CANCELLED;
                m16801a();
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f57494c != SubscriptionHelper.CANCELLED) {
                this.f57494c = SubscriptionHelper.CANCELLED;
                this.f57492a.actual.onError(th);
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (this.f57494c != SubscriptionHelper.CANCELLED) {
                this.f57494c = SubscriptionHelper.CANCELLED;
                m16801a();
            }
        }

        /* renamed from: a */
        void m16801a() {
            AbstractC18587w<T> wVar = this.f57493b;
            this.f57493b = null;
            wVar.mo15538a(this.f57492a);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.f57492a.get());
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57494c.cancel();
            this.f57494c = SubscriptionHelper.CANCELLED;
            DisposableHelper.dispose(this.f57492a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class DelayMaybeObserver<T> extends AtomicReference<AbstractC17789b> implements AbstractC18584t<T> {
        private static final long serialVersionUID = 706635022205076709L;
        final AbstractC18584t<? super T> actual;

        DelayMaybeObserver(AbstractC18584t<? super T> tVar) {
            this.actual = tVar;
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            this.actual.onSuccess(t);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            this.actual.onError(th);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            this.actual.onComplete();
        }
    }
}
