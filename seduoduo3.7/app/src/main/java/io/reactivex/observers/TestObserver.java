package io.reactivex.observers;

import io.reactivex.CompletableObserver;
import io.reactivex.MaybeObserver;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public class TestObserver<T> extends BaseTestConsumer<T, TestObserver<T>> implements Observer<T>, Disposable, MaybeObserver<T>, SingleObserver<T>, CompletableObserver {

    /* renamed from: i */
    public final Observer<? super T> f39877i;

    /* renamed from: j */
    public final AtomicReference<Disposable> f39878j;

    /* renamed from: k */
    public QueueDisposable<T> f39879k;

    /* loaded from: classes2.dex */
    enum EmptyObserver implements Observer<Object> {
        INSTANCE;

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(Object obj) {
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
        }
    }

    public TestObserver() {
        this(EmptyObserver.INSTANCE);
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo119a(Disposable disposable) {
        this.f39844e = Thread.currentThread();
        if (disposable == null) {
            this.f39842c.add(new NullPointerException("onSubscribe received a null Subscription"));
        } else if (!this.f39878j.compareAndSet(null, disposable)) {
            disposable.mo124a();
            if (this.f39878j.get() != DisposableHelper.DISPOSED) {
                this.f39842c.add(new IllegalStateException("onSubscribe received multiple subscriptions: " + disposable));
            }
        } else {
            int i = this.f39846g;
            if (i != 0 && (disposable instanceof QueueDisposable)) {
                this.f39879k = (QueueDisposable) disposable;
                int a = this.f39879k.mo4461a(i);
                this.f39847h = a;
                if (a == 1) {
                    this.f39845f = true;
                    this.f39844e = Thread.currentThread();
                    while (true) {
                        try {
                            T poll = this.f39879k.poll();
                            if (poll != null) {
                                this.f39841b.add(poll);
                            } else {
                                this.f39843d++;
                                this.f39878j.lazySet(DisposableHelper.DISPOSED);
                                return;
                            }
                        } catch (Throwable th) {
                            this.f39842c.add(th);
                            return;
                        }
                    }
                }
            }
            this.f39877i.mo119a(disposable);
        }
    }

    @Override // io.reactivex.Observer
    /* renamed from: c */
    public void mo115c() {
        if (!this.f39845f) {
            this.f39845f = true;
            if (this.f39878j.get() == null) {
                this.f39842c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.f39844e = Thread.currentThread();
            this.f39843d++;
            this.f39877i.mo115c();
        } finally {
            this.f39840a.countDown();
        }
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public final boolean mo123d() {
        return DisposableHelper.m5619a(this.f39878j.get());
    }

    public TestObserver(Observer<? super T> observer) {
        this.f39878j = new AtomicReference<>();
        this.f39877i = observer;
    }

    @Override // io.reactivex.MaybeObserver
    /* renamed from: c */
    public void mo4496c(T t) {
        mo118a((TestObserver<T>) t);
        mo115c();
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo118a(T t) {
        if (!this.f39845f) {
            this.f39845f = true;
            if (this.f39878j.get() == null) {
                this.f39842c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        this.f39844e = Thread.currentThread();
        if (this.f39847h == 2) {
            while (true) {
                try {
                    T poll = this.f39879k.poll();
                    if (poll != null) {
                        this.f39841b.add(poll);
                    } else {
                        return;
                    }
                } catch (Throwable th) {
                    this.f39842c.add(th);
                    this.f39879k.mo124a();
                    return;
                }
            }
        } else {
            this.f39841b.add(t);
            if (t == null) {
                this.f39842c.add(new NullPointerException("onNext received a null value"));
            }
            this.f39877i.mo118a((Observer<? super T>) t);
        }
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo117a(Throwable th) {
        if (!this.f39845f) {
            this.f39845f = true;
            if (this.f39878j.get() == null) {
                this.f39842c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.f39844e = Thread.currentThread();
            if (th == null) {
                this.f39842c.add(new NullPointerException("onError received a null Throwable"));
            } else {
                this.f39842c.add(th);
            }
            this.f39877i.mo117a(th);
        } finally {
            this.f39840a.countDown();
        }
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public final void mo124a() {
        DisposableHelper.m5617a(this.f39878j);
    }
}
