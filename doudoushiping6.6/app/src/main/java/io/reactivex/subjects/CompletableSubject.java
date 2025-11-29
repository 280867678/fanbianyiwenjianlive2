package io.reactivex.subjects;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17785d;
import io.reactivex.annotations.AbstractC17756c;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class CompletableSubject extends AbstractC17725a implements AbstractC17785d {

    /* renamed from: b */
    static final CompletableDisposable[] f59130b = new CompletableDisposable[0];

    /* renamed from: c */
    static final CompletableDisposable[] f59131c = new CompletableDisposable[0];

    /* renamed from: e */
    Throwable f59134e;

    /* renamed from: d */
    final AtomicBoolean f59133d = new AtomicBoolean();

    /* renamed from: a */
    final AtomicReference<CompletableDisposable[]> f59132a = new AtomicReference<>(f59130b);

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: p */
    public static CompletableSubject m15646p() {
        return new CompletableSubject();
    }

    CompletableSubject() {
    }

    @Override // io.reactivex.AbstractC17785d
    public void onSubscribe(AbstractC17789b bVar) {
        if (this.f59132a.get() == f59131c) {
            bVar.dispose();
        }
    }

    @Override // io.reactivex.AbstractC17785d
    public void onError(Throwable th) {
        C17871a.m16931a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f59133d.compareAndSet(false, true)) {
            this.f59134e = th;
            for (CompletableDisposable completableDisposable : this.f59132a.getAndSet(f59131c)) {
                completableDisposable.actual.onError(th);
            }
            return;
        }
        C17793a.m17090a(th);
    }

    @Override // io.reactivex.AbstractC17785d
    public void onComplete() {
        if (this.f59133d.compareAndSet(false, true)) {
            for (CompletableDisposable completableDisposable : this.f59132a.getAndSet(f59131c)) {
                completableDisposable.actual.onComplete();
            }
        }
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        CompletableDisposable completableDisposable = new CompletableDisposable(dVar, this);
        dVar.onSubscribe(completableDisposable);
        if (!m15649a(completableDisposable)) {
            Throwable th = this.f59134e;
            if (th != null) {
                dVar.onError(th);
            } else {
                dVar.onComplete();
            }
        } else if (completableDisposable.isDisposed()) {
            m15647b(completableDisposable);
        }
    }

    /* renamed from: a */
    boolean m15649a(CompletableDisposable completableDisposable) {
        CompletableDisposable[] completableDisposableArr;
        CompletableDisposable[] completableDisposableArr2;
        do {
            completableDisposableArr = this.f59132a.get();
            if (completableDisposableArr == f59131c) {
                return false;
            }
            int length = completableDisposableArr.length;
            completableDisposableArr2 = new CompletableDisposable[length + 1];
            System.arraycopy(completableDisposableArr, 0, completableDisposableArr2, 0, length);
            completableDisposableArr2[length] = completableDisposable;
        } while (!this.f59132a.compareAndSet(completableDisposableArr, completableDisposableArr2));
        return true;
    }

    /* renamed from: b */
    void m15647b(CompletableDisposable completableDisposable) {
        CompletableDisposable[] completableDisposableArr;
        CompletableDisposable[] completableDisposableArr2;
        do {
            completableDisposableArr = this.f59132a.get();
            int length = completableDisposableArr.length;
            if (length != 0) {
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    } else if (completableDisposableArr[i2] == completableDisposable) {
                        i = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i >= 0) {
                    if (length == 1) {
                        completableDisposableArr2 = f59130b;
                    } else {
                        CompletableDisposable[] completableDisposableArr3 = new CompletableDisposable[length - 1];
                        System.arraycopy(completableDisposableArr, 0, completableDisposableArr3, 0, i);
                        System.arraycopy(completableDisposableArr, i + 1, completableDisposableArr3, i, (length - i) - 1);
                        completableDisposableArr2 = completableDisposableArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!this.f59132a.compareAndSet(completableDisposableArr, completableDisposableArr2));
    }

    @AbstractC17759f
    /* renamed from: q */
    public Throwable m15645q() {
        if (this.f59132a.get() == f59131c) {
            return this.f59134e;
        }
        return null;
    }

    /* renamed from: r */
    public boolean m15644r() {
        return this.f59132a.get() == f59131c && this.f59134e != null;
    }

    /* renamed from: s */
    public boolean m15643s() {
        return this.f59132a.get() == f59131c && this.f59134e == null;
    }

    /* renamed from: t */
    public boolean m15642t() {
        return this.f59132a.get().length != 0;
    }

    /* renamed from: u */
    int m15641u() {
        return this.f59132a.get().length;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class CompletableDisposable extends AtomicReference<CompletableSubject> implements AbstractC17789b {
        private static final long serialVersionUID = -7650903191002190468L;
        final AbstractC17785d actual;

        CompletableDisposable(AbstractC17785d dVar, CompletableSubject completableSubject) {
            this.actual = dVar;
            lazySet(completableSubject);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            CompletableSubject andSet = getAndSet(null);
            if (andSet != null) {
                andSet.m15647b(this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return get() == null;
        }
    }
}
