package io.reactivex.subjects;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.annotations.AbstractC17756c;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class SingleSubject<T> extends AbstractC17748ai<T> implements AbstractC17751al<T> {

    /* renamed from: b */
    static final SingleDisposable[] f59151b = new SingleDisposable[0];

    /* renamed from: c */
    static final SingleDisposable[] f59152c = new SingleDisposable[0];

    /* renamed from: e */
    T f59155e;

    /* renamed from: f */
    Throwable f59156f;

    /* renamed from: d */
    final AtomicBoolean f59154d = new AtomicBoolean();

    /* renamed from: a */
    final AtomicReference<SingleDisposable<T>[]> f59153a = new AtomicReference<>(f59151b);

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: p */
    public static <T> SingleSubject<T> m15607p() {
        return new SingleSubject<>();
    }

    SingleSubject() {
    }

    @Override // io.reactivex.AbstractC17751al
    public void onSubscribe(@AbstractC17758e AbstractC17789b bVar) {
        if (this.f59153a.get() == f59152c) {
            bVar.dispose();
        }
    }

    @Override // io.reactivex.AbstractC17751al
    public void onSuccess(@AbstractC17758e T t) {
        C17871a.m16931a((Object) t, "onSuccess called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f59154d.compareAndSet(false, true)) {
            this.f59155e = t;
            for (SingleDisposable<T> singleDisposable : this.f59153a.getAndSet(f59152c)) {
                singleDisposable.actual.onSuccess(t);
            }
        }
    }

    @Override // io.reactivex.AbstractC17751al
    public void onError(@AbstractC17758e Throwable th) {
        C17871a.m16931a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f59154d.compareAndSet(false, true)) {
            this.f59156f = th;
            for (SingleDisposable<T> singleDisposable : this.f59153a.getAndSet(f59152c)) {
                singleDisposable.actual.onError(th);
            }
            return;
        }
        C17793a.m17090a(th);
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(@AbstractC17758e AbstractC17751al<? super T> alVar) {
        SingleDisposable<T> singleDisposable = new SingleDisposable<>(alVar, this);
        alVar.onSubscribe(singleDisposable);
        if (!m15610a((SingleDisposable) singleDisposable)) {
            Throwable th = this.f59156f;
            if (th != null) {
                alVar.onError(th);
            } else {
                alVar.onSuccess((T) this.f59155e);
            }
        } else if (singleDisposable.isDisposed()) {
            m15608b((SingleDisposable) singleDisposable);
        }
    }

    /* renamed from: a */
    boolean m15610a(@AbstractC17758e SingleDisposable<T> singleDisposable) {
        SingleDisposable<T>[] singleDisposableArr;
        SingleDisposable<T>[] singleDisposableArr2;
        do {
            singleDisposableArr = this.f59153a.get();
            if (singleDisposableArr == f59152c) {
                return false;
            }
            int length = singleDisposableArr.length;
            singleDisposableArr2 = new SingleDisposable[length + 1];
            System.arraycopy(singleDisposableArr, 0, singleDisposableArr2, 0, length);
            singleDisposableArr2[length] = singleDisposable;
        } while (!this.f59153a.compareAndSet(singleDisposableArr, singleDisposableArr2));
        return true;
    }

    /* renamed from: b */
    void m15608b(@AbstractC17758e SingleDisposable<T> singleDisposable) {
        SingleDisposable<T>[] singleDisposableArr;
        SingleDisposable<T>[] singleDisposableArr2;
        do {
            singleDisposableArr = this.f59153a.get();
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
                        singleDisposableArr2 = f59151b;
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
        } while (!this.f59153a.compareAndSet(singleDisposableArr, singleDisposableArr2));
    }

    @AbstractC17759f
    /* renamed from: q */
    public T m15606q() {
        if (this.f59153a.get() == f59152c) {
            return this.f59155e;
        }
        return null;
    }

    /* renamed from: r */
    public boolean m15605r() {
        return this.f59153a.get() == f59152c && this.f59155e != null;
    }

    @AbstractC17759f
    /* renamed from: s */
    public Throwable m15604s() {
        if (this.f59153a.get() == f59152c) {
            return this.f59156f;
        }
        return null;
    }

    /* renamed from: t */
    public boolean m15603t() {
        return this.f59153a.get() == f59152c && this.f59156f != null;
    }

    /* renamed from: u */
    public boolean m15602u() {
        return this.f59153a.get().length != 0;
    }

    /* renamed from: v */
    int m15601v() {
        return this.f59153a.get().length;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class SingleDisposable<T> extends AtomicReference<SingleSubject<T>> implements AbstractC17789b {
        private static final long serialVersionUID = -7650903191002190468L;
        final AbstractC17751al<? super T> actual;

        SingleDisposable(AbstractC17751al<? super T> alVar, SingleSubject<T> singleSubject) {
            this.actual = alVar;
            lazySet(singleSubject);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            SingleSubject<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.m15608b((SingleDisposable) this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return get() == null;
        }
    }
}
