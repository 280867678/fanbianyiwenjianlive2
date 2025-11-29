package io.reactivex.internal.operators.mixed;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableSwitchMapCompletable<T> extends Completable {

    /* renamed from: a */
    public final Flowable<T> f37763a;

    /* renamed from: b */
    public final Function<? super T, ? extends CompletableSource> f37764b;

    /* renamed from: c */
    public final boolean f37765c;

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        this.f37763a.m5745a((FlowableSubscriber) new SwitchMapCompletableObserver(completableObserver, this.f37764b, this.f37765c));
    }

    /* loaded from: classes2.dex */
    static final class SwitchMapCompletableObserver<T> implements FlowableSubscriber<T>, Disposable {

        /* renamed from: a */
        public static final SwitchMapInnerObserver f37766a = new SwitchMapInnerObserver(null);

        /* renamed from: b */
        public final CompletableObserver f37767b;

        /* renamed from: c */
        public final Function<? super T, ? extends CompletableSource> f37768c;

        /* renamed from: d */
        public final boolean f37769d;

        /* renamed from: e */
        public final AtomicThrowable f37770e = new AtomicThrowable();

        /* renamed from: f */
        public final AtomicReference<SwitchMapInnerObserver> f37771f = new AtomicReference<>();

        /* renamed from: g */
        public volatile boolean f37772g;

        /* renamed from: h */
        public Subscription f37773h;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public static final class SwitchMapInnerObserver extends AtomicReference<Disposable> implements CompletableObserver {

            /* renamed from: a */
            public final SwitchMapCompletableObserver<?> f37774a;

            public SwitchMapInnerObserver(SwitchMapCompletableObserver<?> switchMapCompletableObserver) {
                this.f37774a = switchMapCompletableObserver;
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4508a(Disposable disposable) {
                DisposableHelper.m5613c(this, disposable);
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: c */
            public void mo4503c() {
                this.f37774a.m5181a(this);
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4506a(Throwable th) {
                this.f37774a.m5180a(this, th);
            }

            /* renamed from: a */
            public void m5178a() {
                DisposableHelper.m5617a(this);
            }
        }

        public SwitchMapCompletableObserver(CompletableObserver completableObserver, Function<? super T, ? extends CompletableSource> function, boolean z) {
            this.f37767b = completableObserver;
            this.f37768c = function;
            this.f37769d = z;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f37773h, subscription)) {
                this.f37773h = subscription;
                this.f37767b.mo4508a(this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        /* renamed from: b */
        public void m5179b() {
            SwitchMapInnerObserver andSet = this.f37771f.getAndSet(f37766a);
            if (andSet != null && andSet != f37766a) {
                andSet.m5178a();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f37772g = true;
            if (this.f37771f.get() == null) {
                Throwable b = this.f37770e.m4695b();
                if (b == null) {
                    this.f37767b.mo4503c();
                } else {
                    this.f37767b.mo4506a(b);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f37771f.get() == f37766a;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            SwitchMapInnerObserver switchMapInnerObserver;
            try {
                CompletableSource apply = this.f37768c.apply(t);
                ObjectHelper.m5573a(apply, "The mapper returned a null CompletableSource");
                CompletableSource completableSource = apply;
                SwitchMapInnerObserver switchMapInnerObserver2 = new SwitchMapInnerObserver(this);
                do {
                    switchMapInnerObserver = this.f37771f.get();
                    if (switchMapInnerObserver == f37766a) {
                        return;
                    }
                } while (!this.f37771f.compareAndSet(switchMapInnerObserver, switchMapInnerObserver2));
                if (switchMapInnerObserver != null) {
                    switchMapInnerObserver.m5178a();
                }
                completableSource.mo5750a(switchMapInnerObserver2);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f37773h.cancel();
                mo290a(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (!this.f37770e.m4696a(th)) {
                RxJavaPlugins.m4582b(th);
            } else if (this.f37769d) {
                mo288c();
            } else {
                m5179b();
                Throwable b = this.f37770e.m4695b();
                if (b != ExceptionHelper.f39818a) {
                    this.f37767b.mo4506a(b);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f37773h.cancel();
            m5179b();
        }

        /* renamed from: a */
        public void m5180a(SwitchMapInnerObserver switchMapInnerObserver, Throwable th) {
            if (!this.f37771f.compareAndSet(switchMapInnerObserver, null) || !this.f37770e.m4696a(th)) {
                RxJavaPlugins.m4582b(th);
            } else if (!this.f37769d) {
                mo124a();
                Throwable b = this.f37770e.m4695b();
                if (b != ExceptionHelper.f39818a) {
                    this.f37767b.mo4506a(b);
                }
            } else if (this.f37772g) {
                this.f37767b.mo4506a(this.f37770e.m4695b());
            }
        }

        /* renamed from: a */
        public void m5181a(SwitchMapInnerObserver switchMapInnerObserver) {
            if (this.f37771f.compareAndSet(switchMapInnerObserver, null) && this.f37772g) {
                Throwable b = this.f37770e.m4695b();
                if (b == null) {
                    this.f37767b.mo4503c();
                } else {
                    this.f37767b.mo4506a(b);
                }
            }
        }
    }
}
