package io.reactivex.subjects;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class CompletableSubject extends Completable implements CompletableObserver {

    /* renamed from: a */
    public static final CompletableDisposable[] f40052a = new CompletableDisposable[0];

    /* renamed from: b */
    public static final CompletableDisposable[] f40053b = new CompletableDisposable[0];

    /* renamed from: e */
    public Throwable f40056e;

    /* renamed from: d */
    public final AtomicBoolean f40055d = new AtomicBoolean();

    /* renamed from: c */
    public final AtomicReference<CompletableDisposable[]> f40054c = new AtomicReference<>(f40052a);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class CompletableDisposable extends AtomicReference<CompletableSubject> implements Disposable {

        /* renamed from: a */
        public final CompletableObserver f40057a;

        public CompletableDisposable(CompletableObserver completableObserver, CompletableSubject completableSubject) {
            this.f40057a = completableObserver;
            lazySet(completableSubject);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            CompletableSubject andSet = getAndSet(null);
            if (andSet != null) {
                andSet.m4504b(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return get() == null;
        }
    }

    @Override // io.reactivex.CompletableObserver
    /* renamed from: a */
    public void mo4508a(Disposable disposable) {
        if (this.f40054c.get() == f40053b) {
            disposable.mo124a();
        }
    }

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        CompletableDisposable completableDisposable = new CompletableDisposable(completableObserver, this);
        completableObserver.mo4508a(completableDisposable);
        if (!m4507a(completableDisposable)) {
            Throwable th = this.f40056e;
            if (th != null) {
                completableObserver.mo4506a(th);
            } else {
                completableObserver.mo4503c();
            }
        } else if (completableDisposable.mo123d()) {
            m4504b(completableDisposable);
        }
    }

    @Override // io.reactivex.CompletableObserver
    /* renamed from: c */
    public void mo4503c() {
        if (this.f40055d.compareAndSet(false, true)) {
            for (CompletableDisposable completableDisposable : this.f40054c.getAndSet(f40053b)) {
                completableDisposable.f40057a.mo4503c();
            }
        }
    }

    @Override // io.reactivex.CompletableObserver
    /* renamed from: a */
    public void mo4506a(Throwable th) {
        ObjectHelper.m5573a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f40055d.compareAndSet(false, true)) {
            this.f40056e = th;
            for (CompletableDisposable completableDisposable : this.f40054c.getAndSet(f40053b)) {
                completableDisposable.f40057a.mo4506a(th);
            }
            return;
        }
        RxJavaPlugins.m4582b(th);
    }

    /* renamed from: a */
    public boolean m4507a(CompletableDisposable completableDisposable) {
        CompletableDisposable[] completableDisposableArr;
        CompletableDisposable[] completableDisposableArr2;
        do {
            completableDisposableArr = this.f40054c.get();
            if (completableDisposableArr == f40053b) {
                return false;
            }
            int length = completableDisposableArr.length;
            completableDisposableArr2 = new CompletableDisposable[length + 1];
            System.arraycopy(completableDisposableArr, 0, completableDisposableArr2, 0, length);
            completableDisposableArr2[length] = completableDisposable;
        } while (!this.f40054c.compareAndSet(completableDisposableArr, completableDisposableArr2));
        return true;
    }

    /* renamed from: b */
    public void m4504b(CompletableDisposable completableDisposable) {
        CompletableDisposable[] completableDisposableArr;
        CompletableDisposable[] completableDisposableArr2;
        do {
            completableDisposableArr = this.f40054c.get();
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
                        completableDisposableArr2 = f40052a;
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
        } while (!this.f40054c.compareAndSet(completableDisposableArr, completableDisposableArr2));
    }
}
