package io.reactivex.internal.operators.observable;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableMergeWithMaybe<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final MaybeSource<? extends T> f38549b;

    /* loaded from: classes2.dex */
    static final class MergeWithObserver<T> extends AtomicInteger implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super T> f38550a;

        /* renamed from: b */
        public final AtomicReference<Disposable> f38551b = new AtomicReference<>();

        /* renamed from: c */
        public final OtherObserver<T> f38552c = new OtherObserver<>(this);

        /* renamed from: d */
        public final AtomicThrowable f38553d = new AtomicThrowable();

        /* renamed from: e */
        public volatile SimplePlainQueue<T> f38554e;

        /* renamed from: f */
        public T f38555f;

        /* renamed from: g */
        public volatile boolean f38556g;

        /* renamed from: h */
        public volatile boolean f38557h;

        /* renamed from: i */
        public volatile int f38558i;

        /* loaded from: classes2.dex */
        static final class OtherObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T> {

            /* renamed from: a */
            public final MergeWithObserver<T> f38559a;

            public OtherObserver(MergeWithObserver<T> mergeWithObserver) {
                this.f38559a = mergeWithObserver;
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: a */
            public void mo4502a(Disposable disposable) {
                DisposableHelper.m5613c(this, disposable);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: c */
            public void mo4496c(T t) {
                this.f38559a.m5013b((MergeWithObserver<T>) t);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: a */
            public void mo4500a(Throwable th) {
                this.f38559a.m5012b(th);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: c */
            public void mo4497c() {
                this.f38559a.m5009g();
            }
        }

        public MergeWithObserver(Observer<? super T> observer) {
            this.f38550a = observer;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            DisposableHelper.m5613c(this.f38551b, disposable);
        }

        /* renamed from: b */
        public void m5013b(T t) {
            if (compareAndSet(0, 1)) {
                this.f38550a.mo118a((Observer<? super T>) t);
                this.f38558i = 2;
            } else {
                this.f38555f = t;
                this.f38558i = 1;
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            m5011e();
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f38557h = true;
            m5014b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(this.f38551b.get());
        }

        /* renamed from: e */
        public void m5011e() {
            Observer<? super T> observer = this.f38550a;
            int i = 1;
            while (!this.f38556g) {
                if (this.f38553d.get() != null) {
                    this.f38555f = null;
                    this.f38554e = null;
                    observer.mo117a(this.f38553d.m4695b());
                    return;
                }
                int i2 = this.f38558i;
                if (i2 == 1) {
                    this.f38555f = null;
                    this.f38558i = 2;
                    observer.mo118a((Observer<? super T>) ((T) this.f38555f));
                    i2 = 2;
                }
                boolean z = this.f38557h;
                SimplePlainQueue<T> simplePlainQueue = this.f38554e;
                T poll = simplePlainQueue != null ? simplePlainQueue.poll() : (Object) null;
                boolean z2 = poll == null;
                if (z && z2 && i2 == 2) {
                    this.f38554e = null;
                    observer.mo115c();
                    return;
                } else if (z2) {
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                } else {
                    observer.mo118a((Observer<? super T>) poll);
                }
            }
            this.f38555f = null;
            this.f38554e = null;
        }

        /* renamed from: f */
        public SimplePlainQueue<T> m5010f() {
            SimplePlainQueue<T> simplePlainQueue = this.f38554e;
            if (simplePlainQueue != null) {
                return simplePlainQueue;
            }
            SpscLinkedArrayQueue spscLinkedArrayQueue = new SpscLinkedArrayQueue(Observable.m5691b());
            this.f38554e = spscLinkedArrayQueue;
            return spscLinkedArrayQueue;
        }

        /* renamed from: g */
        public void m5009g() {
            this.f38558i = 2;
            m5014b();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (compareAndSet(0, 1)) {
                this.f38550a.mo118a((Observer<? super T>) t);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                m5010f().offer(t);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            m5011e();
        }

        /* renamed from: b */
        public void m5012b(Throwable th) {
            if (this.f38553d.m4696a(th)) {
                DisposableHelper.m5617a(this.f38551b);
                m5014b();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f38553d.m4696a(th)) {
                DisposableHelper.m5617a(this.f38551b);
                m5014b();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        /* renamed from: b */
        public void m5014b() {
            if (getAndIncrement() == 0) {
                m5011e();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38556g = true;
            DisposableHelper.m5617a(this.f38551b);
            DisposableHelper.m5617a(this.f38552c);
            if (getAndIncrement() == 0) {
                this.f38554e = null;
                this.f38555f = null;
            }
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        MergeWithObserver mergeWithObserver = new MergeWithObserver(observer);
        observer.mo119a((Disposable) mergeWithObserver);
        this.f37911a.mo4970a(mergeWithObserver);
        this.f38549b.mo5723a(mergeWithObserver.f38552c);
    }
}
