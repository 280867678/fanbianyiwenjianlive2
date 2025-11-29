package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableFromObservable<T> extends Flowable<T> {

    /* renamed from: b */
    public final Observable<T> f36416b;

    /* loaded from: classes2.dex */
    static final class SubscriberObserver<T> implements Observer<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f36417a;

        /* renamed from: b */
        public Disposable f36418b;

        public SubscriberObserver(Subscriber<? super T> subscriber) {
            this.f36417a = subscriber;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f36417a.mo290a(th);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f36417a.mo288c();
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f36418b.mo124a();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            this.f36417a.mo291a((Subscriber<? super T>) t);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            this.f36418b = disposable;
            this.f36417a.mo289a((Subscription) this);
        }
    }

    public FlowableFromObservable(Observable<T> observable) {
        this.f36416b = observable;
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f36416b.mo4970a(new SubscriberObserver(subscriber));
    }
}
