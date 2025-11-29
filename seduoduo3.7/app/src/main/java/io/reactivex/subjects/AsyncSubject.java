package io.reactivex.subjects;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class AsyncSubject<T> extends Subject<T> {

    /* renamed from: a */
    public static final AsyncDisposable[] f40028a = new AsyncDisposable[0];

    /* renamed from: b */
    public static final AsyncDisposable[] f40029b = new AsyncDisposable[0];

    /* renamed from: c */
    public final AtomicReference<AsyncDisposable<T>[]> f40030c = new AtomicReference<>(f40028a);

    /* renamed from: d */
    public Throwable f40031d;

    /* renamed from: e */
    public T f40032e;

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo119a(Disposable disposable) {
        if (this.f40030c.get() == f40029b) {
            disposable.mo124a();
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        AsyncDisposable<T> asyncDisposable = new AsyncDisposable<>(observer, this);
        observer.mo119a((Disposable) asyncDisposable);
        if (!m4519a((AsyncDisposable) asyncDisposable)) {
            Throwable th = this.f40031d;
            if (th != null) {
                observer.mo117a(th);
                return;
            }
            T t = this.f40032e;
            if (t != null) {
                asyncDisposable.m5563b((AsyncDisposable<T>) t);
            } else {
                asyncDisposable.m4516c();
            }
        } else if (asyncDisposable.mo123d()) {
            m4518b((AsyncDisposable) asyncDisposable);
        }
    }

    @Override // io.reactivex.Observer
    /* renamed from: c */
    public void mo115c() {
        AsyncDisposable<T>[] asyncDisposableArr = this.f40030c.get();
        AsyncDisposable<T>[] asyncDisposableArr2 = f40029b;
        if (asyncDisposableArr != asyncDisposableArr2) {
            T t = this.f40032e;
            AsyncDisposable<T>[] andSet = this.f40030c.getAndSet(asyncDisposableArr2);
            int i = 0;
            if (t == null) {
                int length = andSet.length;
                while (i < length) {
                    andSet[i].m4516c();
                    i++;
                }
                return;
            }
            int length2 = andSet.length;
            while (i < length2) {
                andSet[i].m5563b((AsyncDisposable<T>) t);
                i++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class AsyncDisposable<T> extends DeferredScalarDisposable<T> {

        /* renamed from: c */
        public final AsyncSubject<T> f40033c;

        public AsyncDisposable(Observer<? super T> observer, AsyncSubject<T> asyncSubject) {
            super(observer);
            this.f40033c = asyncSubject;
        }

        @Override // io.reactivex.internal.observers.DeferredScalarDisposable, io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (super.m5561e()) {
                this.f40033c.m4518b((AsyncDisposable) this);
            }
        }

        /* renamed from: c */
        public void m4516c() {
            if (!mo123d()) {
                this.f35638a.mo115c();
            }
        }

        /* renamed from: a */
        public void m4517a(Throwable th) {
            if (mo123d()) {
                RxJavaPlugins.m4582b(th);
            } else {
                this.f35638a.mo117a(th);
            }
        }
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo118a(T t) {
        ObjectHelper.m5573a((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f40030c.get() != f40029b) {
            this.f40032e = t;
        }
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo117a(Throwable th) {
        ObjectHelper.m5573a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        AsyncDisposable<T>[] asyncDisposableArr = this.f40030c.get();
        AsyncDisposable<T>[] asyncDisposableArr2 = f40029b;
        if (asyncDisposableArr == asyncDisposableArr2) {
            RxJavaPlugins.m4582b(th);
            return;
        }
        this.f40032e = null;
        this.f40031d = th;
        for (AsyncDisposable<T> asyncDisposable : this.f40030c.getAndSet(asyncDisposableArr2)) {
            asyncDisposable.m4517a(th);
        }
    }

    /* renamed from: b */
    public void m4518b(AsyncDisposable<T> asyncDisposable) {
        AsyncDisposable<T>[] asyncDisposableArr;
        AsyncDisposable<T>[] asyncDisposableArr2;
        do {
            asyncDisposableArr = this.f40030c.get();
            int length = asyncDisposableArr.length;
            if (length != 0) {
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    } else if (asyncDisposableArr[i2] == asyncDisposable) {
                        i = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i >= 0) {
                    if (length == 1) {
                        asyncDisposableArr2 = f40028a;
                    } else {
                        AsyncDisposable<T>[] asyncDisposableArr3 = new AsyncDisposable[length - 1];
                        System.arraycopy(asyncDisposableArr, 0, asyncDisposableArr3, 0, i);
                        System.arraycopy(asyncDisposableArr, i + 1, asyncDisposableArr3, i, (length - i) - 1);
                        asyncDisposableArr2 = asyncDisposableArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!this.f40030c.compareAndSet(asyncDisposableArr, asyncDisposableArr2));
    }

    /* renamed from: a */
    public boolean m4519a(AsyncDisposable<T> asyncDisposable) {
        AsyncDisposable<T>[] asyncDisposableArr;
        AsyncDisposable<T>[] asyncDisposableArr2;
        do {
            asyncDisposableArr = this.f40030c.get();
            if (asyncDisposableArr == f40029b) {
                return false;
            }
            int length = asyncDisposableArr.length;
            asyncDisposableArr2 = new AsyncDisposable[length + 1];
            System.arraycopy(asyncDisposableArr, 0, asyncDisposableArr2, 0, length);
            asyncDisposableArr2[length] = asyncDisposable;
        } while (!this.f40030c.compareAndSet(asyncDisposableArr, asyncDisposableArr2));
        return true;
    }
}
