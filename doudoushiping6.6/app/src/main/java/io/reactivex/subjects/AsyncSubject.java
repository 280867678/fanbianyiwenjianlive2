package io.reactivex.subjects;

import io.reactivex.AbstractC17742ag;
import io.reactivex.annotations.AbstractC17756c;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import io.reactivex.p470e.C17793a;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class AsyncSubject<T> extends AbstractC18578c<T> {

    /* renamed from: a */
    static final AsyncDisposable[] f59125a = new AsyncDisposable[0];

    /* renamed from: b */
    static final AsyncDisposable[] f59126b = new AsyncDisposable[0];

    /* renamed from: c */
    final AtomicReference<AsyncDisposable<T>[]> f59127c = new AtomicReference<>(f59125a);

    /* renamed from: d */
    Throwable f59128d;

    /* renamed from: e */
    T f59129e;

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: a */
    public static <T> AsyncSubject<T> m15653a() {
        return new AsyncSubject<>();
    }

    AsyncSubject() {
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onSubscribe(AbstractC17789b bVar) {
        if (this.f59127c.get() == f59126b) {
            bVar.dispose();
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onNext(T t) {
        C17871a.m16931a((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f59127c.get() != f59126b) {
            this.f59129e = t;
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onError(Throwable th) {
        C17871a.m16931a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        AsyncDisposable<T>[] asyncDisposableArr = this.f59127c.get();
        AsyncDisposable<T>[] asyncDisposableArr2 = f59126b;
        if (asyncDisposableArr == asyncDisposableArr2) {
            C17793a.m17090a(th);
            return;
        }
        this.f59129e = null;
        this.f59128d = th;
        for (AsyncDisposable<T> asyncDisposable : this.f59127c.getAndSet(asyncDisposableArr2)) {
            asyncDisposable.onError(th);
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onComplete() {
        AsyncDisposable<T>[] asyncDisposableArr = this.f59127c.get();
        AsyncDisposable<T>[] asyncDisposableArr2 = f59126b;
        if (asyncDisposableArr != asyncDisposableArr2) {
            T t = this.f59129e;
            AsyncDisposable<T>[] andSet = this.f59127c.getAndSet(asyncDisposableArr2);
            int i = 0;
            if (t == null) {
                int length = andSet.length;
                while (i < length) {
                    andSet[i].onComplete();
                    i++;
                }
                return;
            }
            int length2 = andSet.length;
            while (i < length2) {
                andSet[i].complete(t);
                i++;
            }
        }
    }

    @Override // io.reactivex.subjects.AbstractC18578c
    /* renamed from: b */
    public boolean mo15571b() {
        return this.f59127c.get().length != 0;
    }

    @Override // io.reactivex.subjects.AbstractC18578c
    /* renamed from: c */
    public boolean mo15570c() {
        return this.f59127c.get() == f59126b && this.f59128d != null;
    }

    @Override // io.reactivex.subjects.AbstractC18578c
    /* renamed from: R */
    public boolean mo15574R() {
        return this.f59127c.get() == f59126b && this.f59128d == null;
    }

    @Override // io.reactivex.subjects.AbstractC18578c
    /* renamed from: S */
    public Throwable mo15573S() {
        if (this.f59127c.get() == f59126b) {
            return this.f59128d;
        }
        return null;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        AsyncDisposable<T> asyncDisposable = new AsyncDisposable<>(agVar, this);
        agVar.onSubscribe(asyncDisposable);
        if (!m15652a((AsyncDisposable) asyncDisposable)) {
            Throwable th = this.f59128d;
            if (th != null) {
                agVar.onError(th);
                return;
            }
            T t = this.f59129e;
            if (t != null) {
                asyncDisposable.complete(t);
            } else {
                asyncDisposable.onComplete();
            }
        } else if (asyncDisposable.isDisposed()) {
            m15651b((AsyncDisposable) asyncDisposable);
        }
    }

    /* renamed from: a */
    boolean m15652a(AsyncDisposable<T> asyncDisposable) {
        AsyncDisposable<T>[] asyncDisposableArr;
        AsyncDisposable<T>[] asyncDisposableArr2;
        do {
            asyncDisposableArr = this.f59127c.get();
            if (asyncDisposableArr == f59126b) {
                return false;
            }
            int length = asyncDisposableArr.length;
            asyncDisposableArr2 = new AsyncDisposable[length + 1];
            System.arraycopy(asyncDisposableArr, 0, asyncDisposableArr2, 0, length);
            asyncDisposableArr2[length] = asyncDisposable;
        } while (!this.f59127c.compareAndSet(asyncDisposableArr, asyncDisposableArr2));
        return true;
    }

    /* renamed from: b */
    void m15651b(AsyncDisposable<T> asyncDisposable) {
        AsyncDisposable<T>[] asyncDisposableArr;
        AsyncDisposable<T>[] asyncDisposableArr2;
        do {
            asyncDisposableArr = this.f59127c.get();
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
                        asyncDisposableArr2 = f59125a;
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
        } while (!this.f59127c.compareAndSet(asyncDisposableArr, asyncDisposableArr2));
    }

    /* renamed from: T */
    public boolean m15656T() {
        return this.f59127c.get() == f59126b && this.f59129e != null;
    }

    @AbstractC17759f
    /* renamed from: U */
    public T m15655U() {
        if (this.f59127c.get() == f59126b) {
            return this.f59129e;
        }
        return null;
    }

    @Deprecated
    /* renamed from: V */
    public Object[] m15654V() {
        T U = m15655U();
        return U != null ? new Object[]{U} : new Object[0];
    }

    @Deprecated
    /* renamed from: c */
    public T[] m15650c(T[] tArr) {
        T U = m15655U();
        if (U == null) {
            if (tArr.length != 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        if (tArr.length == 0) {
            tArr = (T[]) Arrays.copyOf(tArr, 1);
        }
        tArr[0] = U;
        if (tArr.length != 1) {
            tArr[1] = null;
        }
        return tArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class AsyncDisposable<T> extends DeferredScalarDisposable<T> {
        private static final long serialVersionUID = 5629876084736248016L;
        final AsyncSubject<T> parent;

        AsyncDisposable(AbstractC17742ag<? super T> agVar, AsyncSubject<T> asyncSubject) {
            super(agVar);
            this.parent = asyncSubject;
        }

        @Override // io.reactivex.internal.observers.DeferredScalarDisposable, io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (super.tryDispose()) {
                this.parent.m15651b((AsyncDisposable) this);
            }
        }

        void onComplete() {
            if (!isDisposed()) {
                this.actual.onComplete();
            }
        }

        void onError(Throwable th) {
            if (isDisposed()) {
                C17793a.m17090a(th);
            } else {
                this.actual.onError(th);
            }
        }
    }
}
