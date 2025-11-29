package io.reactivex.subjects;

import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18584t;
import io.reactivex.annotations.AbstractC17756c;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class MaybeSubject<T> extends AbstractC18571q<T> implements AbstractC18584t<T> {

    /* renamed from: b */
    static final MaybeDisposable[] f59135b = new MaybeDisposable[0];

    /* renamed from: c */
    static final MaybeDisposable[] f59136c = new MaybeDisposable[0];

    /* renamed from: e */
    T f59139e;

    /* renamed from: f */
    Throwable f59140f;

    /* renamed from: d */
    final AtomicBoolean f59138d = new AtomicBoolean();

    /* renamed from: a */
    final AtomicReference<MaybeDisposable<T>[]> f59137a = new AtomicReference<>(f59135b);

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: r */
    public static <T> MaybeSubject<T> m15637r() {
        return new MaybeSubject<>();
    }

    MaybeSubject() {
    }

    @Override // io.reactivex.AbstractC18584t
    public void onSubscribe(AbstractC17789b bVar) {
        if (this.f59137a.get() == f59136c) {
            bVar.dispose();
        }
    }

    @Override // io.reactivex.AbstractC18584t
    public void onSuccess(T t) {
        C17871a.m16931a((Object) t, "onSuccess called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f59138d.compareAndSet(false, true)) {
            this.f59139e = t;
            for (MaybeDisposable<T> maybeDisposable : this.f59137a.getAndSet(f59136c)) {
                maybeDisposable.actual.onSuccess(t);
            }
        }
    }

    @Override // io.reactivex.AbstractC18584t
    public void onError(Throwable th) {
        C17871a.m16931a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f59138d.compareAndSet(false, true)) {
            this.f59140f = th;
            for (MaybeDisposable<T> maybeDisposable : this.f59137a.getAndSet(f59136c)) {
                maybeDisposable.actual.onError(th);
            }
            return;
        }
        C17793a.m17090a(th);
    }

    @Override // io.reactivex.AbstractC18584t
    public void onComplete() {
        if (this.f59138d.compareAndSet(false, true)) {
            for (MaybeDisposable<T> maybeDisposable : this.f59137a.getAndSet(f59136c)) {
                maybeDisposable.actual.onComplete();
            }
        }
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        MaybeDisposable<T> maybeDisposable = new MaybeDisposable<>(tVar, this);
        tVar.onSubscribe(maybeDisposable);
        if (!m15640a((MaybeDisposable) maybeDisposable)) {
            Throwable th = this.f59140f;
            if (th != null) {
                tVar.onError(th);
                return;
            }
            Object obj = (T) this.f59139e;
            if (obj == null) {
                tVar.onComplete();
            } else {
                tVar.onSuccess(obj);
            }
        } else if (maybeDisposable.isDisposed()) {
            m15639b((MaybeDisposable) maybeDisposable);
        }
    }

    /* renamed from: a */
    boolean m15640a(MaybeDisposable<T> maybeDisposable) {
        MaybeDisposable<T>[] maybeDisposableArr;
        MaybeDisposable<T>[] maybeDisposableArr2;
        do {
            maybeDisposableArr = this.f59137a.get();
            if (maybeDisposableArr == f59136c) {
                return false;
            }
            int length = maybeDisposableArr.length;
            maybeDisposableArr2 = new MaybeDisposable[length + 1];
            System.arraycopy(maybeDisposableArr, 0, maybeDisposableArr2, 0, length);
            maybeDisposableArr2[length] = maybeDisposable;
        } while (!this.f59137a.compareAndSet(maybeDisposableArr, maybeDisposableArr2));
        return true;
    }

    /* renamed from: b */
    void m15639b(MaybeDisposable<T> maybeDisposable) {
        MaybeDisposable<T>[] maybeDisposableArr;
        MaybeDisposable<T>[] maybeDisposableArr2;
        do {
            maybeDisposableArr = this.f59137a.get();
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
                        maybeDisposableArr2 = f59135b;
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
        } while (!this.f59137a.compareAndSet(maybeDisposableArr, maybeDisposableArr2));
    }

    @AbstractC17759f
    /* renamed from: s */
    public T m15636s() {
        if (this.f59137a.get() == f59136c) {
            return this.f59139e;
        }
        return null;
    }

    /* renamed from: t */
    public boolean m15635t() {
        return this.f59137a.get() == f59136c && this.f59139e != null;
    }

    @AbstractC17759f
    /* renamed from: u */
    public Throwable m15634u() {
        if (this.f59137a.get() == f59136c) {
            return this.f59140f;
        }
        return null;
    }

    /* renamed from: v */
    public boolean m15633v() {
        return this.f59137a.get() == f59136c && this.f59140f != null;
    }

    /* renamed from: w */
    public boolean m15632w() {
        return this.f59137a.get() == f59136c && this.f59139e == null && this.f59140f == null;
    }

    /* renamed from: x */
    public boolean m15631x() {
        return this.f59137a.get().length != 0;
    }

    /* renamed from: y */
    int m15630y() {
        return this.f59137a.get().length;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class MaybeDisposable<T> extends AtomicReference<MaybeSubject<T>> implements AbstractC17789b {
        private static final long serialVersionUID = -7650903191002190468L;
        final AbstractC18584t<? super T> actual;

        MaybeDisposable(AbstractC18584t<? super T> tVar, MaybeSubject<T> maybeSubject) {
            this.actual = tVar;
            lazySet(maybeSubject);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            MaybeSubject<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.m15639b((MaybeDisposable) this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return get() == null;
        }
    }
}
