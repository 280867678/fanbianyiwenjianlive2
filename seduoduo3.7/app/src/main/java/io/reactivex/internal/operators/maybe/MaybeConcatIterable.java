package io.reactivex.internal.operators.maybe;

import io.reactivex.Flowable;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class MaybeConcatIterable<T> extends Flowable<T> {

    /* renamed from: b */
    public final Iterable<? extends MaybeSource<? extends T>> f37409b;

    /* loaded from: classes2.dex */
    static final class ConcatMaybeObserver<T> extends AtomicInteger implements MaybeObserver<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f37410a;

        /* renamed from: e */
        public final Iterator<? extends MaybeSource<? extends T>> f37414e;

        /* renamed from: f */
        public long f37415f;

        /* renamed from: b */
        public final AtomicLong f37411b = new AtomicLong();

        /* renamed from: d */
        public final SequentialDisposable f37413d = new SequentialDisposable();

        /* renamed from: c */
        public final AtomicReference<Object> f37412c = new AtomicReference<>(NotificationLite.COMPLETE);

        public ConcatMaybeObserver(Subscriber<? super T> subscriber, Iterator<? extends MaybeSource<? extends T>> it) {
            this.f37410a = subscriber;
            this.f37414e = it;
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            this.f37413d.m5600a(disposable);
        }

        /* renamed from: b */
        public void m5233b() {
            if (getAndIncrement() == 0) {
                AtomicReference<Object> atomicReference = this.f37412c;
                Subscriber<? super T> subscriber = this.f37410a;
                SequentialDisposable sequentialDisposable = this.f37413d;
                while (!sequentialDisposable.mo123d()) {
                    Object obj = atomicReference.get();
                    if (obj != null) {
                        boolean z = true;
                        if (obj != NotificationLite.COMPLETE) {
                            long j = this.f37415f;
                            if (j != this.f37411b.get()) {
                                this.f37415f = j + 1;
                                atomicReference.lazySet(null);
                                subscriber.mo291a((Subscriber<? super T>) obj);
                            } else {
                                z = false;
                            }
                        } else {
                            atomicReference.lazySet(null);
                        }
                        if (z && !sequentialDisposable.mo123d()) {
                            try {
                                if (this.f37414e.hasNext()) {
                                    try {
                                        MaybeSource<? extends T> next = this.f37414e.next();
                                        ObjectHelper.m5573a(next, "The source Iterator returned a null MaybeSource");
                                        next.mo5723a(this);
                                    } catch (Throwable th) {
                                        Exceptions.m5628b(th);
                                        subscriber.mo290a(th);
                                        return;
                                    }
                                } else {
                                    subscriber.mo288c();
                                }
                            } catch (Throwable th2) {
                                Exceptions.m5628b(th2);
                                subscriber.mo290a(th2);
                                return;
                            }
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
                atomicReference.lazySet(null);
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this.f37411b, j);
                m5233b();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f37413d.mo124a();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            this.f37410a.mo290a(th);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            this.f37412c.lazySet(t);
            m5233b();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            this.f37412c.lazySet(NotificationLite.COMPLETE);
            m5233b();
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        try {
            Iterator<? extends MaybeSource<? extends T>> it = this.f37409b.iterator();
            ObjectHelper.m5573a(it, "The sources Iterable returned a null Iterator");
            ConcatMaybeObserver concatMaybeObserver = new ConcatMaybeObserver(subscriber, it);
            subscriber.mo289a((Subscription) concatMaybeObserver);
            concatMaybeObserver.m5233b();
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            EmptySubscription.m4718a(th, subscriber);
        }
    }
}
