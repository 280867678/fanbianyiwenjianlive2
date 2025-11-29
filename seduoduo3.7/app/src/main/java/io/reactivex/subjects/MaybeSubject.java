package io.reactivex.subjects;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class MaybeSubject<T> extends Maybe<T> implements MaybeObserver<T> {

    /* renamed from: a */
    public static final MaybeDisposable[] f40058a = new MaybeDisposable[0];

    /* renamed from: b */
    public static final MaybeDisposable[] f40059b = new MaybeDisposable[0];

    /* renamed from: e */
    public T f40062e;

    /* renamed from: f */
    public Throwable f40063f;

    /* renamed from: d */
    public final AtomicBoolean f40061d = new AtomicBoolean();

    /* renamed from: c */
    public final AtomicReference<MaybeDisposable<T>[]> f40060c = new AtomicReference<>(f40058a);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class MaybeDisposable<T> extends AtomicReference<MaybeSubject<T>> implements Disposable {

        /* renamed from: a */
        public final MaybeObserver<? super T> f40064a;

        public MaybeDisposable(MaybeObserver<? super T> maybeObserver, MaybeSubject<T> maybeSubject) {
            this.f40064a = maybeObserver;
            lazySet(maybeSubject);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            MaybeSubject<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.m4498b(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return get() == null;
        }
    }

    @Override // io.reactivex.MaybeObserver
    /* renamed from: a */
    public void mo4502a(Disposable disposable) {
        if (this.f40060c.get() == f40059b) {
            disposable.mo124a();
        }
    }

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        MaybeDisposable<T> maybeDisposable = new MaybeDisposable<>(maybeObserver, this);
        maybeObserver.mo4502a(maybeDisposable);
        if (!m4501a((MaybeDisposable) maybeDisposable)) {
            Throwable th = this.f40063f;
            if (th != null) {
                maybeObserver.mo4500a(th);
                return;
            }
            Object obj = (T) this.f40062e;
            if (obj == null) {
                maybeObserver.mo4497c();
            } else {
                maybeObserver.mo4496c(obj);
            }
        } else if (maybeDisposable.mo123d()) {
            m4498b(maybeDisposable);
        }
    }

    @Override // io.reactivex.MaybeObserver
    /* renamed from: c */
    public void mo4496c(T t) {
        ObjectHelper.m5573a((Object) t, "onSuccess called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f40061d.compareAndSet(false, true)) {
            this.f40062e = t;
            for (MaybeDisposable<T> maybeDisposable : this.f40060c.getAndSet(f40059b)) {
                maybeDisposable.f40064a.mo4496c(t);
            }
        }
    }

    @Override // io.reactivex.MaybeObserver
    /* renamed from: a */
    public void mo4500a(Throwable th) {
        ObjectHelper.m5573a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f40061d.compareAndSet(false, true)) {
            this.f40063f = th;
            for (MaybeDisposable<T> maybeDisposable : this.f40060c.getAndSet(f40059b)) {
                maybeDisposable.f40064a.mo4500a(th);
            }
            return;
        }
        RxJavaPlugins.m4582b(th);
    }

    @Override // io.reactivex.MaybeObserver
    /* renamed from: c */
    public void mo4497c() {
        if (this.f40061d.compareAndSet(false, true)) {
            for (MaybeDisposable<T> maybeDisposable : this.f40060c.getAndSet(f40059b)) {
                maybeDisposable.f40064a.mo4497c();
            }
        }
    }

    /* renamed from: a */
    public boolean m4501a(MaybeDisposable<T> maybeDisposable) {
        MaybeDisposable<T>[] maybeDisposableArr;
        MaybeDisposable<T>[] maybeDisposableArr2;
        do {
            maybeDisposableArr = this.f40060c.get();
            if (maybeDisposableArr == f40059b) {
                return false;
            }
            int length = maybeDisposableArr.length;
            maybeDisposableArr2 = new MaybeDisposable[length + 1];
            System.arraycopy(maybeDisposableArr, 0, maybeDisposableArr2, 0, length);
            maybeDisposableArr2[length] = maybeDisposable;
        } while (!this.f40060c.compareAndSet(maybeDisposableArr, maybeDisposableArr2));
        return true;
    }

    /* renamed from: b */
    public void m4498b(MaybeDisposable<T> maybeDisposable) {
        MaybeDisposable<T>[] maybeDisposableArr;
        MaybeDisposable<T>[] maybeDisposableArr2;
        do {
            maybeDisposableArr = this.f40060c.get();
            int length = maybeDisposableArr.length;
            if (length != 0) {
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    } else if (maybeDisposableArr[i2] == maybeDisposable) {
                        i = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i >= 0) {
                    if (length == 1) {
                        maybeDisposableArr2 = f40058a;
                    } else {
                        MaybeDisposable<T>[] maybeDisposableArr3 = new MaybeDisposable[length - 1];
                        System.arraycopy(maybeDisposableArr, 0, maybeDisposableArr3, 0, i);
                        System.arraycopy(maybeDisposableArr, i + 1, maybeDisposableArr3, i, (length - i) - 1);
                        maybeDisposableArr2 = maybeDisposableArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!this.f40060c.compareAndSet(maybeDisposableArr, maybeDisposableArr2));
    }
}
