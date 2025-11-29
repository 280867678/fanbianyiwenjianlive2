package io.reactivex.internal.operators.single;

import io.reactivex.Flowable;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class SingleFlatMapIterableFlowable<T, R> extends Flowable<R> {

    /* renamed from: b */
    public final SingleSource<T> f39463b;

    /* renamed from: c */
    public final Function<? super T, ? extends Iterable<? extends R>> f39464c;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super R> subscriber) {
        this.f39463b.mo5655a(new FlatMapIterableObserver(subscriber, this.f39464c));
    }

    /* loaded from: classes2.dex */
    static final class FlatMapIterableObserver<T, R> extends BasicIntQueueSubscription<R> implements SingleObserver<T> {

        /* renamed from: a */
        public final Subscriber<? super R> f39465a;

        /* renamed from: b */
        public final Function<? super T, ? extends Iterable<? extends R>> f39466b;

        /* renamed from: c */
        public final AtomicLong f39467c = new AtomicLong();

        /* renamed from: d */
        public Disposable f39468d;

        /* renamed from: e */
        public volatile Iterator<? extends R> f39469e;

        /* renamed from: f */
        public volatile boolean f39470f;

        /* renamed from: g */
        public boolean f39471g;

        public FlatMapIterableObserver(Subscriber<? super R> subscriber, Function<? super T, ? extends Iterable<? extends R>> function) {
            this.f39465a = subscriber;
            this.f39466b = function;
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4477a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f39468d, disposable)) {
                this.f39468d = disposable;
                this.f39465a.mo289a((Subscription) this);
            }
        }

        /* renamed from: b */
        public void m4834b() {
            if (getAndIncrement() == 0) {
                Subscriber<? super R> subscriber = this.f39465a;
                Iterator<? extends R> it = this.f39469e;
                if (!this.f39471g || it == null) {
                    int i = 1;
                    while (true) {
                        if (it != null) {
                            long j = this.f39467c.get();
                            if (j == Long.MAX_VALUE) {
                                m4835a(subscriber, it);
                                return;
                            }
                            long j2 = 0;
                            while (j2 != j) {
                                if (!this.f39470f) {
                                    try {
                                        Object obj = (R) it.next();
                                        ObjectHelper.m5573a(obj, "The iterator returned a null value");
                                        subscriber.mo291a((Subscriber<? super R>) obj);
                                        if (!this.f39470f) {
                                            j2++;
                                            try {
                                                if (!it.hasNext()) {
                                                    subscriber.mo288c();
                                                    return;
                                                }
                                            } catch (Throwable th) {
                                                Exceptions.m5628b(th);
                                                subscriber.mo290a(th);
                                                return;
                                            }
                                        } else {
                                            return;
                                        }
                                    } catch (Throwable th2) {
                                        Exceptions.m5628b(th2);
                                        subscriber.mo290a(th2);
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            }
                            if (j2 != 0) {
                                BackpressureHelper.m4690c(this.f39467c, j2);
                            }
                        }
                        i = addAndGet(-i);
                        if (i != 0) {
                            if (it == null) {
                                it = this.f39469e;
                            }
                        } else {
                            return;
                        }
                    }
                } else {
                    subscriber.mo291a((Subscriber<? super R>) null);
                    subscriber.mo288c();
                }
            }
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: c */
        public void mo4472c(T t) {
            try {
                Iterator<? extends R> it = this.f39466b.apply(t).iterator();
                if (!it.hasNext()) {
                    this.f39465a.mo288c();
                    return;
                }
                this.f39469e = it;
                m4834b();
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f39465a.mo290a(th);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f39470f = true;
            this.f39468d.mo124a();
            this.f39468d = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f39469e = null;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f39469e == null;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public R poll() throws Exception {
            Iterator<? extends R> it = this.f39469e;
            if (it == null) {
                return null;
            }
            R next = it.next();
            ObjectHelper.m5573a(next, "The iterator returned a null value");
            if (!it.hasNext()) {
                this.f39469e = null;
            }
            return next;
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4475a(Throwable th) {
            this.f39468d = DisposableHelper.DISPOSED;
            this.f39465a.mo290a(th);
        }

        /* renamed from: a */
        public void m4835a(Subscriber<? super R> subscriber, Iterator<? extends R> it) {
            while (!this.f39470f) {
                try {
                    subscriber.mo291a((Subscriber<? super R>) ((R) it.next()));
                    if (!this.f39470f) {
                        try {
                            if (!it.hasNext()) {
                                subscriber.mo288c();
                                return;
                            }
                        } catch (Throwable th) {
                            Exceptions.m5628b(th);
                            subscriber.mo290a(th);
                            return;
                        }
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    Exceptions.m5628b(th2);
                    subscriber.mo290a(th2);
                    return;
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this.f39467c, j);
                m4834b();
            }
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public int mo4461a(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.f39471g = true;
            return 2;
        }
    }
}
