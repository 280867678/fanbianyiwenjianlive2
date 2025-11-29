package io.reactivex.subjects;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class SingleSubject<T> extends Single<T> implements SingleObserver<T> {

    /* renamed from: a */
    public static final SingleDisposable[] f40104a = new SingleDisposable[0];

    /* renamed from: b */
    public static final SingleDisposable[] f40105b = new SingleDisposable[0];

    /* renamed from: e */
    public T f40108e;

    /* renamed from: f */
    public Throwable f40109f;

    /* renamed from: d */
    public final AtomicBoolean f40107d = new AtomicBoolean();

    /* renamed from: c */
    public final AtomicReference<SingleDisposable<T>[]> f40106c = new AtomicReference<>(f40104a);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class SingleDisposable<T> extends AtomicReference<SingleSubject<T>> implements Disposable {

        /* renamed from: a */
        public final SingleObserver<? super T> f40110a;

        public SingleDisposable(SingleObserver<? super T> singleObserver, SingleSubject<T> singleSubject) {
            this.f40110a = singleObserver;
            lazySet(singleSubject);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            SingleSubject<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.m4473b(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return get() == null;
        }
    }

    @Override // io.reactivex.SingleObserver
    /* renamed from: a */
    public void mo4477a(@NonNull Disposable disposable) {
        if (this.f40106c.get() == f40105b) {
            disposable.mo124a();
        }
    }

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(@NonNull SingleObserver<? super T> singleObserver) {
        SingleDisposable<T> singleDisposable = new SingleDisposable<>(singleObserver, this);
        singleObserver.mo4477a(singleDisposable);
        if (!m4476a((SingleDisposable) singleDisposable)) {
            Throwable th = this.f40109f;
            if (th != null) {
                singleObserver.mo4475a(th);
            } else {
                singleObserver.mo4472c((T) this.f40108e);
            }
        } else if (singleDisposable.mo123d()) {
            m4473b(singleDisposable);
        }
    }

    @Override // io.reactivex.SingleObserver
    /* renamed from: c */
    public void mo4472c(@NonNull T t) {
        ObjectHelper.m5573a((Object) t, "onSuccess called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f40107d.compareAndSet(false, true)) {
            this.f40108e = t;
            for (SingleDisposable<T> singleDisposable : this.f40106c.getAndSet(f40105b)) {
                singleDisposable.f40110a.mo4472c(t);
            }
        }
    }

    @Override // io.reactivex.SingleObserver
    /* renamed from: a */
    public void mo4475a(@NonNull Throwable th) {
        ObjectHelper.m5573a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f40107d.compareAndSet(false, true)) {
            this.f40109f = th;
            for (SingleDisposable<T> singleDisposable : this.f40106c.getAndSet(f40105b)) {
                singleDisposable.f40110a.mo4475a(th);
            }
            return;
        }
        RxJavaPlugins.m4582b(th);
    }

    /* renamed from: a */
    public boolean m4476a(@NonNull SingleDisposable<T> singleDisposable) {
        SingleDisposable<T>[] singleDisposableArr;
        SingleDisposable<T>[] singleDisposableArr2;
        do {
            singleDisposableArr = this.f40106c.get();
            if (singleDisposableArr == f40105b) {
                return false;
            }
            int length = singleDisposableArr.length;
            singleDisposableArr2 = new SingleDisposable[length + 1];
            System.arraycopy(singleDisposableArr, 0, singleDisposableArr2, 0, length);
            singleDisposableArr2[length] = singleDisposable;
        } while (!this.f40106c.compareAndSet(singleDisposableArr, singleDisposableArr2));
        return true;
    }

    /* renamed from: b */
    public void m4473b(@NonNull SingleDisposable<T> singleDisposable) {
        SingleDisposable<T>[] singleDisposableArr;
        SingleDisposable<T>[] singleDisposableArr2;
        do {
            singleDisposableArr = this.f40106c.get();
            int length = singleDisposableArr.length;
            if (length != 0) {
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    } else if (singleDisposableArr[i2] == singleDisposable) {
                        i = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i >= 0) {
                    if (length == 1) {
                        singleDisposableArr2 = f40104a;
                    } else {
                        SingleDisposable<T>[] singleDisposableArr3 = new SingleDisposable[length - 1];
                        System.arraycopy(singleDisposableArr, 0, singleDisposableArr3, 0, i);
                        System.arraycopy(singleDisposableArr, i + 1, singleDisposableArr3, i, (length - i) - 1);
                        singleDisposableArr2 = singleDisposableArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!this.f40106c.compareAndSet(singleDisposableArr, singleDisposableArr2));
    }
}
