package io.reactivex.internal.operators.maybe;

import io.reactivex.Flowable;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class MaybeConcatArray<T> extends Flowable<T> {

    /* renamed from: b */
    public final MaybeSource<? extends T>[] f37392b;

    /* loaded from: classes2.dex */
    static final class ConcatMaybeObserver<T> extends AtomicInteger implements MaybeObserver<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f37393a;

        /* renamed from: e */
        public final MaybeSource<? extends T>[] f37397e;

        /* renamed from: f */
        public int f37398f;

        /* renamed from: g */
        public long f37399g;

        /* renamed from: b */
        public final AtomicLong f37394b = new AtomicLong();

        /* renamed from: d */
        public final SequentialDisposable f37396d = new SequentialDisposable();

        /* renamed from: c */
        public final AtomicReference<Object> f37395c = new AtomicReference<>(NotificationLite.COMPLETE);

        public ConcatMaybeObserver(Subscriber<? super T> subscriber, MaybeSource<? extends T>[] maybeSourceArr) {
            this.f37393a = subscriber;
            this.f37397e = maybeSourceArr;
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            this.f37396d.m5600a(disposable);
        }

        /* renamed from: b */
        public void m5235b() {
            if (getAndIncrement() == 0) {
                AtomicReference<Object> atomicReference = this.f37395c;
                Subscriber<? super T> subscriber = this.f37393a;
                SequentialDisposable sequentialDisposable = this.f37396d;
                while (!sequentialDisposable.mo123d()) {
                    Object obj = atomicReference.get();
                    if (obj != null) {
                        boolean z = true;
                        if (obj != NotificationLite.COMPLETE) {
                            long j = this.f37399g;
                            if (j != this.f37394b.get()) {
                                this.f37399g = j + 1;
                                atomicReference.lazySet(null);
                                subscriber.mo291a((Subscriber<? super T>) obj);
                            } else {
                                z = false;
                            }
                        } else {
                            atomicReference.lazySet(null);
                        }
                        if (z && !sequentialDisposable.mo123d()) {
                            int i = this.f37398f;
                            MaybeSource<? extends T>[] maybeSourceArr = this.f37397e;
                            if (i == maybeSourceArr.length) {
                                subscriber.mo288c();
                                return;
                            } else {
                                this.f37398f = i + 1;
                                maybeSourceArr[i].mo5723a(this);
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
                BackpressureHelper.m4693a(this.f37394b, j);
                m5235b();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f37396d.mo124a();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            this.f37393a.mo290a(th);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            this.f37395c.lazySet(t);
            m5235b();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            this.f37395c.lazySet(NotificationLite.COMPLETE);
            m5235b();
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        ConcatMaybeObserver concatMaybeObserver = new ConcatMaybeObserver(subscriber, this.f37392b);
        subscriber.mo289a((Subscription) concatMaybeObserver);
        concatMaybeObserver.m5235b();
    }
}
