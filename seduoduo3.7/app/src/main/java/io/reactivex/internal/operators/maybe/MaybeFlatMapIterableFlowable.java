package io.reactivex.internal.operators.maybe;

import io.reactivex.Flowable;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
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
public final class MaybeFlatMapIterableFlowable<T, R> extends Flowable<R> {

    /* renamed from: b */
    public final MaybeSource<T> f37503b;

    /* renamed from: c */
    public final Function<? super T, ? extends Iterable<? extends R>> f37504c;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super R> subscriber) {
        this.f37503b.mo5723a(new FlatMapIterableObserver(subscriber, this.f37504c));
    }

    /* loaded from: classes2.dex */
    static final class FlatMapIterableObserver<T, R> extends BasicIntQueueSubscription<R> implements MaybeObserver<T> {

        /* renamed from: a */
        public final Subscriber<? super R> f37505a;

        /* renamed from: b */
        public final Function<? super T, ? extends Iterable<? extends R>> f37506b;

        /* renamed from: c */
        public final AtomicLong f37507c = new AtomicLong();

        /* renamed from: d */
        public Disposable f37508d;

        /* renamed from: e */
        public volatile Iterator<? extends R> f37509e;

        /* renamed from: f */
        public volatile boolean f37510f;

        /* renamed from: g */
        public boolean f37511g;

        public FlatMapIterableObserver(Subscriber<? super R> subscriber, Function<? super T, ? extends Iterable<? extends R>> function) {
            this.f37505a = subscriber;
            this.f37506b = function;
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f37508d, disposable)) {
                this.f37508d = disposable;
                this.f37505a.mo289a((Subscription) this);
            }
        }

        /* renamed from: b */
        public void m5221b() {
            if (getAndIncrement() == 0) {
                Subscriber<? super R> subscriber = this.f37505a;
                Iterator<? extends R> it = this.f37509e;
                if (!this.f37511g || it == null) {
                    int i = 1;
                    while (true) {
                        if (it != null) {
                            long j = this.f37507c.get();
                            if (j == Long.MAX_VALUE) {
                                m5222a(subscriber, it);
                                return;
                            }
                            long j2 = 0;
                            while (j2 != j) {
                                if (!this.f37510f) {
                                    try {
                                        Object obj = (R) it.next();
                                        ObjectHelper.m5573a(obj, "The iterator returned a null value");
                                        subscriber.mo291a((Subscriber<? super R>) obj);
                                        if (!this.f37510f) {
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
                                BackpressureHelper.m4690c(this.f37507c, j2);
                            }
                        }
                        i = addAndGet(-i);
                        if (i != 0) {
                            if (it == null) {
                                it = this.f37509e;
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

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            try {
                Iterator<? extends R> it = this.f37506b.apply(t).iterator();
                if (!it.hasNext()) {
                    this.f37505a.mo288c();
                    return;
                }
                this.f37509e = it;
                m5221b();
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f37505a.mo290a(th);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f37510f = true;
            this.f37508d.mo124a();
            this.f37508d = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f37509e = null;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f37509e == null;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public R poll() throws Exception {
            Iterator<? extends R> it = this.f37509e;
            if (it == null) {
                return null;
            }
            R next = it.next();
            ObjectHelper.m5573a(next, "The iterator returned a null value");
            if (!it.hasNext()) {
                this.f37509e = null;
            }
            return next;
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            this.f37508d = DisposableHelper.DISPOSED;
            this.f37505a.mo290a(th);
        }

        /* renamed from: a */
        public void m5222a(Subscriber<? super R> subscriber, Iterator<? extends R> it) {
            while (!this.f37510f) {
                try {
                    subscriber.mo291a((Subscriber<? super R>) ((R) it.next()));
                    if (!this.f37510f) {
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

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            this.f37505a.mo288c();
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this.f37507c, j);
                m5221b();
            }
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public int mo4461a(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.f37511g = true;
            return 2;
        }
    }
}
