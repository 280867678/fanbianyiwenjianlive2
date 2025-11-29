package io.reactivex.internal.operators.mixed;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableConcatMapCompletable<T> extends Completable {

    /* renamed from: a */
    public final Flowable<T> f37706a;

    /* renamed from: b */
    public final Function<? super T, ? extends CompletableSource> f37707b;

    /* renamed from: c */
    public final ErrorMode f37708c;

    /* renamed from: d */
    public final int f37709d;

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        this.f37706a.m5745a((FlowableSubscriber) new ConcatMapCompletableObserver(completableObserver, this.f37707b, this.f37708c, this.f37709d));
    }

    /* loaded from: classes2.dex */
    static final class ConcatMapCompletableObserver<T> extends AtomicInteger implements FlowableSubscriber<T>, Disposable {

        /* renamed from: a */
        public final CompletableObserver f37710a;

        /* renamed from: b */
        public final Function<? super T, ? extends CompletableSource> f37711b;

        /* renamed from: c */
        public final ErrorMode f37712c;

        /* renamed from: d */
        public final AtomicThrowable f37713d = new AtomicThrowable();

        /* renamed from: e */
        public final ConcatMapInnerObserver f37714e = new ConcatMapInnerObserver(this);

        /* renamed from: f */
        public final int f37715f;

        /* renamed from: g */
        public final SimplePlainQueue<T> f37716g;

        /* renamed from: h */
        public Subscription f37717h;

        /* renamed from: i */
        public volatile boolean f37718i;

        /* renamed from: j */
        public volatile boolean f37719j;

        /* renamed from: k */
        public volatile boolean f37720k;

        /* renamed from: l */
        public int f37721l;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public static final class ConcatMapInnerObserver extends AtomicReference<Disposable> implements CompletableObserver {

            /* renamed from: a */
            public final ConcatMapCompletableObserver<?> f37722a;

            public ConcatMapInnerObserver(ConcatMapCompletableObserver<?> concatMapCompletableObserver) {
                this.f37722a = concatMapCompletableObserver;
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4508a(Disposable disposable) {
                DisposableHelper.m5616a(this, disposable);
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: c */
            public void mo4503c() {
                this.f37722a.m5192e();
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4506a(Throwable th) {
                this.f37722a.m5193b(th);
            }

            /* renamed from: a */
            public void m5191a() {
                DisposableHelper.m5617a(this);
            }
        }

        public ConcatMapCompletableObserver(CompletableObserver completableObserver, Function<? super T, ? extends CompletableSource> function, ErrorMode errorMode, int i) {
            this.f37710a = completableObserver;
            this.f37711b = function;
            this.f37712c = errorMode;
            this.f37715f = i;
            this.f37716g = new SpscArrayQueue(i);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f37717h, subscription)) {
                this.f37717h = subscription;
                this.f37710a.mo4508a(this);
                subscription.mo287c(this.f37715f);
            }
        }

        /* renamed from: b */
        public void m5193b(Throwable th) {
            if (!this.f37713d.m4696a(th)) {
                RxJavaPlugins.m4582b(th);
            } else if (this.f37712c == ErrorMode.IMMEDIATE) {
                this.f37717h.cancel();
                Throwable b = this.f37713d.m4695b();
                if (b != ExceptionHelper.f39818a) {
                    this.f37710a.mo4506a(b);
                }
                if (getAndIncrement() == 0) {
                    this.f37716g.clear();
                }
            } else {
                this.f37718i = false;
                m5194b();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f37719j = true;
            m5194b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f37720k;
        }

        /* renamed from: e */
        public void m5192e() {
            this.f37718i = false;
            m5194b();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (this.f37716g.offer(t)) {
                m5194b();
                return;
            }
            this.f37717h.cancel();
            mo290a((Throwable) new MissingBackpressureException("Queue full?!"));
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (!this.f37713d.m4696a(th)) {
                RxJavaPlugins.m4582b(th);
            } else if (this.f37712c == ErrorMode.IMMEDIATE) {
                this.f37714e.m5191a();
                Throwable b = this.f37713d.m4695b();
                if (b != ExceptionHelper.f39818a) {
                    this.f37710a.mo4506a(b);
                }
                if (getAndIncrement() == 0) {
                    this.f37716g.clear();
                }
            } else {
                this.f37719j = true;
                m5194b();
            }
        }

        /* renamed from: b */
        public void m5194b() {
            if (getAndIncrement() == 0) {
                while (!this.f37720k) {
                    if (!this.f37718i) {
                        if (this.f37712c != ErrorMode.BOUNDARY || this.f37713d.get() == null) {
                            boolean z = this.f37719j;
                            T poll = this.f37716g.poll();
                            boolean z2 = poll == null;
                            if (z && z2) {
                                Throwable b = this.f37713d.m4695b();
                                if (b != null) {
                                    this.f37710a.mo4506a(b);
                                    return;
                                } else {
                                    this.f37710a.mo4503c();
                                    return;
                                }
                            } else if (!z2) {
                                int i = this.f37715f;
                                int i2 = i - (i >> 1);
                                int i3 = this.f37721l + 1;
                                if (i3 == i2) {
                                    this.f37721l = 0;
                                    this.f37717h.mo287c(i2);
                                } else {
                                    this.f37721l = i3;
                                }
                                try {
                                    CompletableSource apply = this.f37711b.apply(poll);
                                    ObjectHelper.m5573a(apply, "The mapper returned a null CompletableSource");
                                    CompletableSource completableSource = apply;
                                    this.f37718i = true;
                                    completableSource.mo5750a(this.f37714e);
                                } catch (Throwable th) {
                                    Exceptions.m5628b(th);
                                    this.f37716g.clear();
                                    this.f37717h.cancel();
                                    this.f37713d.m4696a(th);
                                    this.f37710a.mo4506a(this.f37713d.m4695b());
                                    return;
                                }
                            }
                        } else {
                            this.f37716g.clear();
                            this.f37710a.mo4506a(this.f37713d.m4695b());
                            return;
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
                this.f37716g.clear();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f37720k = true;
            this.f37717h.cancel();
            this.f37714e.m5191a();
            if (getAndIncrement() == 0) {
                this.f37716g.clear();
            }
        }
    }
}
