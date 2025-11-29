package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.HasUpstreamObservableSource;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observables.ConnectableObservable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservablePublish<T> extends ConnectableObservable<T> implements HasUpstreamObservableSource<T> {

    /* renamed from: a */
    public final ObservableSource<T> f38598a;

    /* renamed from: b */
    public final AtomicReference<PublishObserver<T>> f38599b;

    /* renamed from: c */
    public final ObservableSource<T> f38600c;

    /* loaded from: classes2.dex */
    static final class PublishSource<T> implements ObservableSource<T> {

        /* renamed from: a */
        public final AtomicReference<PublishObserver<T>> f38608a;

        @Override // io.reactivex.ObservableSource
        /* renamed from: a */
        public void mo4970a(Observer<? super T> observer) {
            InnerDisposable innerDisposable = new InnerDisposable(observer);
            observer.mo119a((Disposable) innerDisposable);
            while (true) {
                PublishObserver<T> publishObserver = this.f38608a.get();
                if (publishObserver == null || publishObserver.mo123d()) {
                    PublishObserver<T> publishObserver2 = new PublishObserver<>(this.f38608a);
                    if (!this.f38608a.compareAndSet(publishObserver, publishObserver2)) {
                        continue;
                    } else {
                        publishObserver = publishObserver2;
                    }
                }
                if (publishObserver.m4998a(innerDisposable)) {
                    innerDisposable.m4999a(publishObserver);
                    return;
                }
            }
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        this.f38600c.mo4970a(observer);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class InnerDisposable<T> extends AtomicReference<Object> implements Disposable {

        /* renamed from: a */
        public final Observer<? super T> f38601a;

        public InnerDisposable(Observer<? super T> observer) {
            this.f38601a = observer;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            Object andSet = getAndSet(this);
            if (andSet != null && andSet != this) {
                ((PublishObserver) andSet).m4997b(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return get() == this;
        }

        /* renamed from: a */
        public void m4999a(PublishObserver<T> publishObserver) {
            if (!compareAndSet(null, publishObserver)) {
                publishObserver.m4997b(this);
            }
        }
    }

    @Override // io.reactivex.observables.ConnectableObservable
    /* renamed from: b */
    public void mo4623b(Consumer<? super Disposable> consumer) {
        PublishObserver<T> publishObserver;
        while (true) {
            publishObserver = this.f38599b.get();
            if (publishObserver != null && !publishObserver.mo123d()) {
                break;
            }
            PublishObserver<T> publishObserver2 = new PublishObserver<>(this.f38599b);
            if (this.f38599b.compareAndSet(publishObserver, publishObserver2)) {
                publishObserver = publishObserver2;
                break;
            }
        }
        boolean z = true;
        if (publishObserver.f38606e.get() || !publishObserver.f38606e.compareAndSet(false, true)) {
            z = false;
        }
        try {
            consumer.accept(publishObserver);
            if (z) {
                this.f38598a.mo4970a(publishObserver);
            }
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            throw ExceptionHelper.m4673b(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class PublishObserver<T> implements Observer<T>, Disposable {

        /* renamed from: a */
        public static final InnerDisposable[] f38602a = new InnerDisposable[0];

        /* renamed from: b */
        public static final InnerDisposable[] f38603b = new InnerDisposable[0];

        /* renamed from: c */
        public final AtomicReference<PublishObserver<T>> f38604c;

        /* renamed from: f */
        public final AtomicReference<Disposable> f38607f = new AtomicReference<>();

        /* renamed from: d */
        public final AtomicReference<InnerDisposable<T>[]> f38605d = new AtomicReference<>(f38602a);

        /* renamed from: e */
        public final AtomicBoolean f38606e = new AtomicBoolean();

        public PublishObserver(AtomicReference<PublishObserver<T>> atomicReference) {
            this.f38604c = atomicReference;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (this.f38605d.getAndSet(f38603b) != f38603b) {
                this.f38604c.compareAndSet(this, null);
                DisposableHelper.m5617a(this.f38607f);
            }
        }

        /* renamed from: b */
        public void m4997b(InnerDisposable<T> innerDisposable) {
            InnerDisposable<T>[] innerDisposableArr;
            InnerDisposable<T>[] innerDisposableArr2;
            do {
                innerDisposableArr = this.f38605d.get();
                int length = innerDisposableArr.length;
                if (length != 0) {
                    int i = -1;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        } else if (innerDisposableArr[i2].equals(innerDisposable)) {
                            i = i2;
                            break;
                        } else {
                            i2++;
                        }
                    }
                    if (i >= 0) {
                        if (length == 1) {
                            innerDisposableArr2 = f38602a;
                        } else {
                            InnerDisposable<T>[] innerDisposableArr3 = new InnerDisposable[length - 1];
                            System.arraycopy(innerDisposableArr, 0, innerDisposableArr3, 0, i);
                            System.arraycopy(innerDisposableArr, i + 1, innerDisposableArr3, i, (length - i) - 1);
                            innerDisposableArr2 = innerDisposableArr3;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } while (!this.f38605d.compareAndSet(innerDisposableArr, innerDisposableArr2));
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f38604c.compareAndSet(this, null);
            for (InnerDisposable<T> innerDisposable : this.f38605d.getAndSet(f38603b)) {
                innerDisposable.f38601a.mo115c();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38605d.get() == f38603b;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            DisposableHelper.m5613c(this.f38607f, disposable);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            for (InnerDisposable<T> innerDisposable : this.f38605d.get()) {
                innerDisposable.f38601a.mo118a((Observer<? super T>) t);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38604c.compareAndSet(this, null);
            InnerDisposable<T>[] andSet = this.f38605d.getAndSet(f38603b);
            if (andSet.length != 0) {
                for (InnerDisposable<T> innerDisposable : andSet) {
                    innerDisposable.f38601a.mo117a(th);
                }
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        /* renamed from: a */
        public boolean m4998a(InnerDisposable<T> innerDisposable) {
            InnerDisposable<T>[] innerDisposableArr;
            InnerDisposable<T>[] innerDisposableArr2;
            do {
                innerDisposableArr = this.f38605d.get();
                if (innerDisposableArr == f38603b) {
                    return false;
                }
                int length = innerDisposableArr.length;
                innerDisposableArr2 = new InnerDisposable[length + 1];
                System.arraycopy(innerDisposableArr, 0, innerDisposableArr2, 0, length);
                innerDisposableArr2[length] = innerDisposable;
            } while (!this.f38605d.compareAndSet(innerDisposableArr, innerDisposableArr2));
            return true;
        }
    }
}
