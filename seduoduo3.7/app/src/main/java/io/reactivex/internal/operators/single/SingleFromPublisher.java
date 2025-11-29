package io.reactivex.internal.operators.single;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class SingleFromPublisher<T> extends Single<T> {

    /* renamed from: a */
    public final Publisher<? extends T> f39493a;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super T> singleObserver) {
        this.f39493a.mo292a(new ToSingleObserver(singleObserver));
    }

    /* loaded from: classes2.dex */
    static final class ToSingleObserver<T> implements FlowableSubscriber<T>, Disposable {

        /* renamed from: a */
        public final SingleObserver<? super T> f39494a;

        /* renamed from: b */
        public Subscription f39495b;

        /* renamed from: c */
        public T f39496c;

        /* renamed from: d */
        public boolean f39497d;

        /* renamed from: e */
        public volatile boolean f39498e;

        public ToSingleObserver(SingleObserver<? super T> singleObserver) {
            this.f39494a = singleObserver;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f39495b, subscription)) {
                this.f39495b = subscription;
                this.f39494a.mo4477a(this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f39497d) {
                this.f39497d = true;
                T t = this.f39496c;
                this.f39496c = null;
                if (t == null) {
                    this.f39494a.mo4475a(new NoSuchElementException("The source Publisher is empty"));
                } else {
                    this.f39494a.mo4472c(t);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f39498e;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f39497d) {
                if (this.f39496c != null) {
                    this.f39495b.cancel();
                    this.f39497d = true;
                    this.f39496c = null;
                    this.f39494a.mo4475a(new IndexOutOfBoundsException("Too many elements in the Publisher"));
                    return;
                }
                this.f39496c = t;
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f39497d) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f39497d = true;
            this.f39496c = null;
            this.f39494a.mo4475a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f39498e = true;
            this.f39495b.cancel();
        }
    }
}
