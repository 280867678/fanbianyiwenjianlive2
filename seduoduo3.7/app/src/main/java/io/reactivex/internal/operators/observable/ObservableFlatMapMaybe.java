package io.reactivex.internal.operators.observable;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableFlatMapMaybe<T, R> extends AbstractObservableWithUpstream<T, R> {

    /* renamed from: b */
    public final Function<? super T, ? extends MaybeSource<? extends R>> f38340b;

    /* renamed from: c */
    public final boolean f38341c;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super R> observer) {
        this.f37911a.mo4970a(new FlatMapMaybeObserver(observer, this.f38340b, this.f38341c));
    }

    /* loaded from: classes2.dex */
    static final class FlatMapMaybeObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super R> f38342a;

        /* renamed from: b */
        public final boolean f38343b;

        /* renamed from: f */
        public final Function<? super T, ? extends MaybeSource<? extends R>> f38347f;

        /* renamed from: h */
        public Disposable f38349h;

        /* renamed from: i */
        public volatile boolean f38350i;

        /* renamed from: c */
        public final CompositeDisposable f38344c = new CompositeDisposable();

        /* renamed from: e */
        public final AtomicThrowable f38346e = new AtomicThrowable();

        /* renamed from: d */
        public final AtomicInteger f38345d = new AtomicInteger(1);

        /* renamed from: g */
        public final AtomicReference<SpscLinkedArrayQueue<R>> f38348g = new AtomicReference<>();

        /* loaded from: classes2.dex */
        final class InnerObserver extends AtomicReference<Disposable> implements MaybeObserver<R>, Disposable {
            public InnerObserver() {
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: a */
            public void mo4502a(Disposable disposable) {
                DisposableHelper.m5613c(this, disposable);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: c */
            public void mo4496c(R r) {
                FlatMapMaybeObserver.this.m5063a((FlatMapMaybeObserver<T, InnerObserver>.InnerObserver) this, (InnerObserver) r);
            }

            @Override // io.reactivex.disposables.Disposable
            /* renamed from: d */
            public boolean mo123d() {
                return DisposableHelper.m5619a(get());
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: a */
            public void mo4500a(Throwable th) {
                FlatMapMaybeObserver.this.m5062a(this, th);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: c */
            public void mo4497c() {
                FlatMapMaybeObserver.this.m5064a(this);
            }

            @Override // io.reactivex.disposables.Disposable
            /* renamed from: a */
            public void mo124a() {
                DisposableHelper.m5617a((AtomicReference<Disposable>) this);
            }
        }

        public FlatMapMaybeObserver(Observer<? super R> observer, Function<? super T, ? extends MaybeSource<? extends R>> function, boolean z) {
            this.f38342a = observer;
            this.f38347f = function;
            this.f38343b = z;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38349h, disposable)) {
                this.f38349h = disposable;
                this.f38342a.mo119a((Disposable) this);
            }
        }

        /* renamed from: b */
        public void m5061b() {
            SpscLinkedArrayQueue<R> spscLinkedArrayQueue = this.f38348g.get();
            if (spscLinkedArrayQueue != null) {
                spscLinkedArrayQueue.clear();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f38345d.decrementAndGet();
            m5060e();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38350i;
        }

        /* renamed from: e */
        public void m5060e() {
            if (getAndIncrement() == 0) {
                m5059f();
            }
        }

        /* renamed from: f */
        public void m5059f() {
            Observer<? super R> observer = this.f38342a;
            AtomicInteger atomicInteger = this.f38345d;
            AtomicReference<SpscLinkedArrayQueue<R>> atomicReference = this.f38348g;
            int i = 1;
            while (!this.f38350i) {
                if (this.f38343b || this.f38346e.get() == null) {
                    boolean z = false;
                    boolean z2 = atomicInteger.get() == 0;
                    SpscLinkedArrayQueue<R> spscLinkedArrayQueue = atomicReference.get();
                    R poll = spscLinkedArrayQueue != null ? spscLinkedArrayQueue.poll() : (Object) null;
                    if (poll == null) {
                        z = true;
                    }
                    if (z2 && z) {
                        Throwable b = this.f38346e.m4695b();
                        if (b != null) {
                            observer.mo117a(b);
                            return;
                        } else {
                            observer.mo115c();
                            return;
                        }
                    } else if (z) {
                        i = addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    } else {
                        observer.mo118a((Observer<? super R>) poll);
                    }
                } else {
                    Throwable b2 = this.f38346e.m4695b();
                    m5061b();
                    observer.mo117a(b2);
                    return;
                }
            }
            m5061b();
        }

        /* renamed from: g */
        public SpscLinkedArrayQueue<R> m5058g() {
            SpscLinkedArrayQueue<R> spscLinkedArrayQueue;
            do {
                SpscLinkedArrayQueue<R> spscLinkedArrayQueue2 = this.f38348g.get();
                if (spscLinkedArrayQueue2 != null) {
                    return spscLinkedArrayQueue2;
                }
                spscLinkedArrayQueue = new SpscLinkedArrayQueue<>(Observable.m5691b());
            } while (!this.f38348g.compareAndSet(null, spscLinkedArrayQueue));
            return spscLinkedArrayQueue;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            try {
                MaybeSource<? extends R> apply = this.f38347f.apply(t);
                ObjectHelper.m5573a(apply, "The mapper returned a null MaybeSource");
                MaybeSource<? extends R> maybeSource = apply;
                this.f38345d.getAndIncrement();
                InnerObserver innerObserver = new InnerObserver();
                if (!this.f38350i && this.f38344c.mo5602b(innerObserver)) {
                    maybeSource.mo5723a(innerObserver);
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f38349h.mo124a();
                mo117a(th);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38345d.decrementAndGet();
            if (this.f38346e.m4696a(th)) {
                if (!this.f38343b) {
                    this.f38344c.mo124a();
                }
                m5060e();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38350i = true;
            this.f38349h.mo124a();
            this.f38344c.mo124a();
        }

        /* renamed from: a */
        public void m5063a(FlatMapMaybeObserver<T, R>.InnerObserver innerObserver, R r) {
            this.f38344c.mo5601c(innerObserver);
            if (get() == 0) {
                boolean z = true;
                if (compareAndSet(0, 1)) {
                    this.f38342a.mo118a((Observer<? super R>) r);
                    if (this.f38345d.decrementAndGet() != 0) {
                        z = false;
                    }
                    SpscLinkedArrayQueue<R> spscLinkedArrayQueue = this.f38348g.get();
                    if (!z || (spscLinkedArrayQueue != null && !spscLinkedArrayQueue.isEmpty())) {
                        if (decrementAndGet() == 0) {
                            return;
                        }
                        m5059f();
                    }
                    Throwable b = this.f38346e.m4695b();
                    if (b != null) {
                        this.f38342a.mo117a(b);
                        return;
                    } else {
                        this.f38342a.mo115c();
                        return;
                    }
                }
            }
            SpscLinkedArrayQueue<R> g = m5058g();
            synchronized (g) {
                g.offer(r);
            }
            this.f38345d.decrementAndGet();
            if (getAndIncrement() != 0) {
                return;
            }
            m5059f();
        }

        /* renamed from: a */
        public void m5062a(FlatMapMaybeObserver<T, R>.InnerObserver innerObserver, Throwable th) {
            this.f38344c.mo5601c(innerObserver);
            if (this.f38346e.m4696a(th)) {
                if (!this.f38343b) {
                    this.f38349h.mo124a();
                    this.f38344c.mo124a();
                }
                this.f38345d.decrementAndGet();
                m5060e();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        /* renamed from: a */
        public void m5064a(FlatMapMaybeObserver<T, R>.InnerObserver innerObserver) {
            this.f38344c.mo5601c(innerObserver);
            if (get() == 0) {
                boolean z = true;
                if (compareAndSet(0, 1)) {
                    if (this.f38345d.decrementAndGet() != 0) {
                        z = false;
                    }
                    SpscLinkedArrayQueue<R> spscLinkedArrayQueue = this.f38348g.get();
                    if (z && (spscLinkedArrayQueue == null || spscLinkedArrayQueue.isEmpty())) {
                        Throwable b = this.f38346e.m4695b();
                        if (b != null) {
                            this.f38342a.mo117a(b);
                            return;
                        } else {
                            this.f38342a.mo115c();
                            return;
                        }
                    } else if (decrementAndGet() != 0) {
                        m5059f();
                        return;
                    } else {
                        return;
                    }
                }
            }
            this.f38345d.decrementAndGet();
            m5060e();
        }
    }
}
