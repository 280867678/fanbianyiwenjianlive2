package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableCreate<T> extends Observable<T> {

    /* renamed from: a */
    public final ObservableOnSubscribe<T> f38175a;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        CreateEmitter createEmitter = new CreateEmitter(observer);
        observer.mo119a((Disposable) createEmitter);
        try {
            this.f38175a.mo5674a(createEmitter);
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            createEmitter.mo5049a(th);
        }
    }

    /* loaded from: classes2.dex */
    static final class CreateEmitter<T> extends AtomicReference<Disposable> implements ObservableEmitter<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super T> f38176a;

        public CreateEmitter(Observer<? super T> observer) {
            this.f38176a = observer;
        }

        @Override // io.reactivex.Emitter
        /* renamed from: a */
        public void mo5088a(T t) {
            if (t == null) {
                mo5049a((Throwable) new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else if (!mo123d()) {
                this.f38176a.mo118a((Observer<? super T>) t);
            }
        }

        /* JADX WARN: Finally extract failed */
        /* renamed from: b */
        public boolean m5090b(Throwable th) {
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            if (mo123d()) {
                return false;
            }
            try {
                this.f38176a.mo117a(th);
                mo124a();
                return true;
            } catch (Throwable th2) {
                mo124a();
                throw th2;
            }
        }

        @Override // io.reactivex.Emitter
        /* renamed from: c */
        public void mo5085c() {
            if (!mo123d()) {
                try {
                    this.f38176a.mo115c();
                } finally {
                    mo124a();
                }
            }
        }

        @Override // io.reactivex.ObservableEmitter, io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(get());
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", CreateEmitter.class.getSimpleName(), super.toString());
        }

        @Override // io.reactivex.Emitter
        /* renamed from: a */
        public void mo5049a(Throwable th) {
            if (!m5090b(th)) {
                RxJavaPlugins.m4582b(th);
            }
        }

        @Override // io.reactivex.ObservableEmitter
        /* renamed from: a */
        public void mo5089a(Disposable disposable) {
            DisposableHelper.m5615b(this, disposable);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
        }
    }

    /* loaded from: classes2.dex */
    static final class SerializedEmitter<T> extends AtomicInteger implements ObservableEmitter<T> {

        /* renamed from: a */
        public final ObservableEmitter<T> f38177a;

        /* renamed from: b */
        public final AtomicThrowable f38178b;

        /* renamed from: c */
        public final SpscLinkedArrayQueue<T> f38179c;

        /* renamed from: d */
        public volatile boolean f38180d;

        @Override // io.reactivex.Emitter
        /* renamed from: a */
        public void mo5088a(T t) {
            if (!this.f38177a.mo123d() && !this.f38180d) {
                if (t == null) {
                    mo5049a((Throwable) new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                    return;
                }
                if (get() != 0 || !compareAndSet(0, 1)) {
                    SpscLinkedArrayQueue<T> spscLinkedArrayQueue = this.f38179c;
                    synchronized (spscLinkedArrayQueue) {
                        spscLinkedArrayQueue.offer(t);
                    }
                    if (getAndIncrement() != 0) {
                        return;
                    }
                } else {
                    this.f38177a.mo5088a((ObservableEmitter<T>) t);
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
                m5084e();
            }
        }

        /* renamed from: b */
        public boolean m5086b(Throwable th) {
            if (!this.f38177a.mo123d() && !this.f38180d) {
                if (th == null) {
                    th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
                }
                if (this.f38178b.m4696a(th)) {
                    this.f38180d = true;
                    m5087b();
                    return true;
                }
            }
            return false;
        }

        @Override // io.reactivex.Emitter
        /* renamed from: c */
        public void mo5085c() {
            if (!this.f38177a.mo123d() && !this.f38180d) {
                this.f38180d = true;
                m5087b();
            }
        }

        @Override // io.reactivex.ObservableEmitter, io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38177a.mo123d();
        }

        /* renamed from: e */
        public void m5084e() {
            ObservableEmitter<T> observableEmitter = this.f38177a;
            SpscLinkedArrayQueue<T> spscLinkedArrayQueue = this.f38179c;
            AtomicThrowable atomicThrowable = this.f38178b;
            int i = 1;
            while (!observableEmitter.mo123d()) {
                if (atomicThrowable.get() != null) {
                    spscLinkedArrayQueue.clear();
                    observableEmitter.mo5049a(atomicThrowable.m4695b());
                    return;
                }
                boolean z = this.f38180d;
                T poll = spscLinkedArrayQueue.poll();
                boolean z2 = poll == null;
                if (z && z2) {
                    observableEmitter.mo5085c();
                    return;
                } else if (z2) {
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                } else {
                    observableEmitter.mo5088a((ObservableEmitter<T>) poll);
                }
            }
            spscLinkedArrayQueue.clear();
        }

        @Override // java.util.concurrent.atomic.AtomicInteger
        public String toString() {
            return this.f38177a.toString();
        }

        /* renamed from: b */
        public void m5087b() {
            if (getAndIncrement() == 0) {
                m5084e();
            }
        }

        @Override // io.reactivex.Emitter
        /* renamed from: a */
        public void mo5049a(Throwable th) {
            if (!m5086b(th)) {
                RxJavaPlugins.m4582b(th);
            }
        }

        @Override // io.reactivex.ObservableEmitter
        /* renamed from: a */
        public void mo5089a(Disposable disposable) {
            this.f38177a.mo5089a(disposable);
        }
    }
}
