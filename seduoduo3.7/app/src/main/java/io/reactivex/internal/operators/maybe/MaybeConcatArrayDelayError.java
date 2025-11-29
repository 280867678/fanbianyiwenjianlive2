package io.reactivex.internal.operators.maybe;

import io.reactivex.Flowable;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class MaybeConcatArrayDelayError<T> extends Flowable<T> {

    /* renamed from: b */
    public final MaybeSource<? extends T>[] f37400b;

    /* loaded from: classes2.dex */
    static final class ConcatMaybeObserver<T> extends AtomicInteger implements MaybeObserver<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f37401a;

        /* renamed from: e */
        public final MaybeSource<? extends T>[] f37405e;

        /* renamed from: g */
        public int f37407g;

        /* renamed from: h */
        public long f37408h;

        /* renamed from: b */
        public final AtomicLong f37402b = new AtomicLong();

        /* renamed from: d */
        public final SequentialDisposable f37404d = new SequentialDisposable();

        /* renamed from: c */
        public final AtomicReference<Object> f37403c = new AtomicReference<>(NotificationLite.COMPLETE);

        /* renamed from: f */
        public final AtomicThrowable f37406f = new AtomicThrowable();

        public ConcatMaybeObserver(Subscriber<? super T> subscriber, MaybeSource<? extends T>[] maybeSourceArr) {
            this.f37401a = subscriber;
            this.f37405e = maybeSourceArr;
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            this.f37404d.m5600a(disposable);
        }

        /* renamed from: b */
        public void m5234b() {
            if (getAndIncrement() == 0) {
                AtomicReference<Object> atomicReference = this.f37403c;
                Subscriber<? super T> subscriber = this.f37401a;
                SequentialDisposable sequentialDisposable = this.f37404d;
                while (!sequentialDisposable.mo123d()) {
                    Object obj = atomicReference.get();
                    if (obj != null) {
                        boolean z = true;
                        if (obj != NotificationLite.COMPLETE) {
                            long j = this.f37408h;
                            if (j != this.f37402b.get()) {
                                this.f37408h = j + 1;
                                atomicReference.lazySet(null);
                                subscriber.mo291a((Subscriber<? super T>) obj);
                            } else {
                                z = false;
                            }
                        } else {
                            atomicReference.lazySet(null);
                        }
                        if (z && !sequentialDisposable.mo123d()) {
                            int i = this.f37407g;
                            MaybeSource<? extends T>[] maybeSourceArr = this.f37405e;
                            if (i != maybeSourceArr.length) {
                                this.f37407g = i + 1;
                                maybeSourceArr[i].mo5723a(this);
                            } else if (this.f37406f.get() != null) {
                                subscriber.mo290a(this.f37406f.m4695b());
                                return;
                            } else {
                                subscriber.mo288c();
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
                BackpressureHelper.m4693a(this.f37402b, j);
                m5234b();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f37404d.mo124a();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            this.f37403c.lazySet(NotificationLite.COMPLETE);
            if (this.f37406f.m4696a(th)) {
                m5234b();
            } else {
                RxJavaPlugins.m4582b(th);
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            this.f37403c.lazySet(t);
            m5234b();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            this.f37403c.lazySet(NotificationLite.COMPLETE);
            m5234b();
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        ConcatMaybeObserver concatMaybeObserver = new ConcatMaybeObserver(subscriber, this.f37400b);
        subscriber.mo289a((Subscription) concatMaybeObserver);
        concatMaybeObserver.m5234b();
    }
}
