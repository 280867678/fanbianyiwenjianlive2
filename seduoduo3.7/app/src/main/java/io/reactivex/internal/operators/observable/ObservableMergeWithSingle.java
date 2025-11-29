package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableMergeWithSingle<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final SingleSource<? extends T> f38560b;

    /* loaded from: classes2.dex */
    static final class MergeWithObserver<T> extends AtomicInteger implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super T> f38561a;

        /* renamed from: b */
        public final AtomicReference<Disposable> f38562b = new AtomicReference<>();

        /* renamed from: c */
        public final OtherObserver<T> f38563c = new OtherObserver<>(this);

        /* renamed from: d */
        public final AtomicThrowable f38564d = new AtomicThrowable();

        /* renamed from: e */
        public volatile SimplePlainQueue<T> f38565e;

        /* renamed from: f */
        public T f38566f;

        /* renamed from: g */
        public volatile boolean f38567g;

        /* renamed from: h */
        public volatile boolean f38568h;

        /* renamed from: i */
        public volatile int f38569i;

        /* loaded from: classes2.dex */
        static final class OtherObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T> {

            /* renamed from: a */
            public final MergeWithObserver<T> f38570a;

            public OtherObserver(MergeWithObserver<T> mergeWithObserver) {
                this.f38570a = mergeWithObserver;
            }

            @Override // io.reactivex.SingleObserver
            /* renamed from: a */
            public void mo4477a(Disposable disposable) {
                DisposableHelper.m5613c(this, disposable);
            }

            @Override // io.reactivex.SingleObserver
            /* renamed from: c */
            public void mo4472c(T t) {
                this.f38570a.m5007b((MergeWithObserver<T>) t);
            }

            @Override // io.reactivex.SingleObserver
            /* renamed from: a */
            public void mo4475a(Throwable th) {
                this.f38570a.m5006b(th);
            }
        }

        public MergeWithObserver(Observer<? super T> observer) {
            this.f38561a = observer;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            DisposableHelper.m5613c(this.f38562b, disposable);
        }

        /* renamed from: b */
        public void m5007b(T t) {
            if (compareAndSet(0, 1)) {
                this.f38561a.mo118a((Observer<? super T>) t);
                this.f38569i = 2;
            } else {
                this.f38566f = t;
                this.f38569i = 1;
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            m5005e();
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f38568h = true;
            m5008b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(this.f38562b.get());
        }

        /* renamed from: e */
        public void m5005e() {
            Observer<? super T> observer = this.f38561a;
            int i = 1;
            while (!this.f38567g) {
                if (this.f38564d.get() != null) {
                    this.f38566f = null;
                    this.f38565e = null;
                    observer.mo117a(this.f38564d.m4695b());
                    return;
                }
                int i2 = this.f38569i;
                if (i2 == 1) {
                    this.f38566f = null;
                    this.f38569i = 2;
                    observer.mo118a((Observer<? super T>) ((T) this.f38566f));
                    i2 = 2;
                }
                boolean z = this.f38568h;
                SimplePlainQueue<T> simplePlainQueue = this.f38565e;
                T poll = simplePlainQueue != null ? simplePlainQueue.poll() : (Object) null;
                boolean z2 = poll == null;
                if (z && z2 && i2 == 2) {
                    this.f38565e = null;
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
            this.f38566f = null;
            this.f38565e = null;
        }

        /* renamed from: f */
        public SimplePlainQueue<T> m5004f() {
            SimplePlainQueue<T> simplePlainQueue = this.f38565e;
            if (simplePlainQueue != null) {
                return simplePlainQueue;
            }
            SpscLinkedArrayQueue spscLinkedArrayQueue = new SpscLinkedArrayQueue(Observable.m5691b());
            this.f38565e = spscLinkedArrayQueue;
            return spscLinkedArrayQueue;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (compareAndSet(0, 1)) {
                this.f38561a.mo118a((Observer<? super T>) t);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                m5004f().offer(t);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            m5005e();
        }

        /* renamed from: b */
        public void m5006b(Throwable th) {
            if (this.f38564d.m4696a(th)) {
                DisposableHelper.m5617a(this.f38562b);
                m5008b();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f38564d.m4696a(th)) {
                DisposableHelper.m5617a(this.f38562b);
                m5008b();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        /* renamed from: b */
        public void m5008b() {
            if (getAndIncrement() == 0) {
                m5005e();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38567g = true;
            DisposableHelper.m5617a(this.f38562b);
            DisposableHelper.m5617a(this.f38563c);
            if (getAndIncrement() == 0) {
                this.f38565e = null;
                this.f38566f = null;
            }
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        MergeWithObserver mergeWithObserver = new MergeWithObserver(observer);
        observer.mo119a((Disposable) mergeWithObserver);
        this.f37911a.mo4970a(mergeWithObserver);
        this.f38560b.mo5655a(mergeWithObserver.f38563c);
    }
}
