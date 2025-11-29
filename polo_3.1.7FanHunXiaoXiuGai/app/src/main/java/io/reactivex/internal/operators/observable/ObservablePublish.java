package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import io1.reactivex.ObservableSource;
import io1.reactivex.Observer;
import io1.reactivex.functions.Consumer;
import io1.reactivex.p484b0.p487c.HasUpstreamObservableSource;
import io1.reactivex.p484b0.p489e.p493d.ObservablePublishClassic;
import io1.reactivex.p498c0.ConnectableObservable;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.disposables.Disposable;
import io1.reactivex.p508z.Exceptions;

/* loaded from: classes2.dex */
public final class ObservablePublish<T> extends ConnectableObservable<T> implements HasUpstreamObservableSource<T>, ObservablePublishClassic<T> {

    /* renamed from: b */
    public final ObservableSource<T> f21196b;

    /* renamed from: c */
    public final AtomicReference<C6350a<T>> f21197c;

    /* renamed from: d */
    public final ObservableSource<T> f21198d;

    /* loaded from: classes2.dex */
    public static final class InnerDisposable<T> extends AtomicReference<Object> implements Disposable {
        public static final long serialVersionUID = -1100270633763673112L;
        public final Observer<? super T> child;

        public InnerDisposable(Observer<? super T> rVar) {
            this.child = rVar;
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            Object andSet = getAndSet(this);
            if (andSet != null && andSet != this) {
                ((C6350a) andSet).m119b(this);
            }
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return get() == this;
        }

        public void setParent(C6350a<T> aVar) {
            if (!compareAndSet(null, aVar)) {
                aVar.m119b(this);
            }
        }
    }

    /* renamed from: io.reactivex.internal.operators.observable.ObservablePublish$a */
    /* loaded from: classes2.dex */
    public static final class C6350a<T> implements Observer<T>, Disposable {

        /* renamed from: f */
        public static final InnerDisposable[] f21199f = new InnerDisposable[0];

        /* renamed from: g */
        public static final InnerDisposable[] f21200g = new InnerDisposable[0];

        /* renamed from: b */
        public final AtomicReference<C6350a<T>> f21201b;

        /* renamed from: e */
        public final AtomicReference<Disposable> f21204e = new AtomicReference<>();

        /* renamed from: c */
        public final AtomicReference<InnerDisposable<T>[]> f21202c = new AtomicReference<>(f21199f);

        /* renamed from: d */
        public final AtomicBoolean f21203d = new AtomicBoolean();

        public C6350a(AtomicReference<C6350a<T>> atomicReference) {
            this.f21201b = atomicReference;
        }

        /* renamed from: a */
        public boolean m120a(InnerDisposable<T> innerDisposable) {
            InnerDisposable<T>[] innerDisposableArr;
            InnerDisposable<T>[] innerDisposableArr2;
            do {
                innerDisposableArr = this.f21202c.get();
                if (innerDisposableArr == f21200g) {
                    return false;
                }
                int length = innerDisposableArr.length;
                innerDisposableArr2 = new InnerDisposable[length + 1];
                System.arraycopy(innerDisposableArr, 0, innerDisposableArr2, 0, length);
                innerDisposableArr2[length] = innerDisposable;
            } while (!this.f21202c.compareAndSet(innerDisposableArr, innerDisposableArr2));
            return true;
        }

        /* renamed from: b */
        public void m119b(InnerDisposable<T> innerDisposable) {
            InnerDisposable<T>[] innerDisposableArr;
            InnerDisposable<T>[] innerDisposableArr2;
            do {
                innerDisposableArr = this.f21202c.get();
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
                            innerDisposableArr2 = f21199f;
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
            } while (!this.f21202c.compareAndSet(innerDisposableArr, innerDisposableArr2));
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            if (this.f21202c.getAndSet(f21200g) != f21200g) {
                this.f21201b.compareAndSet(this, null);
                DisposableHelper.dispose(this.f21204e);
            }
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return this.f21202c.get() == f21200g;
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            this.f21201b.compareAndSet(this, null);
            for (InnerDisposable<T> innerDisposable : this.f21202c.getAndSet(f21200g)) {
                innerDisposable.child.onComplete();
            }
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            this.f21201b.compareAndSet(this, null);
            InnerDisposable<T>[] andSet = this.f21202c.getAndSet(f21200g);
            if (andSet.length != 0) {
                for (InnerDisposable<T> innerDisposable : andSet) {
                    innerDisposable.child.onError(th);
                }
                return;
            }
            RxJavaPlugins.m586b(th);
        }

        @Override // p481f.p482a.Observer
        public void onNext(T t) {
            for (InnerDisposable<T> innerDisposable : this.f21202c.get()) {
                innerDisposable.child.onNext(t);
            }
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            DisposableHelper.setOnce(this.f21204e, bVar);
        }
    }

    /* renamed from: io.reactivex.internal.operators.observable.ObservablePublish$b */
    /* loaded from: classes2.dex */
    public static final class C6351b<T> implements ObservableSource<T> {

        /* renamed from: b */
        public final AtomicReference<C6350a<T>> f21205b;

        public C6351b(AtomicReference<C6350a<T>> atomicReference) {
            this.f21205b = atomicReference;
        }

        @Override // p481f.p482a.ObservableSource
        /* renamed from: a */
        public void mo118a(Observer<? super T> rVar) {
            InnerDisposable innerDisposable = new InnerDisposable(rVar);
            rVar.onSubscribe(innerDisposable);
            while (true) {
                C6350a<T> aVar = this.f21205b.get();
                if (aVar == null || aVar.isDisposed()) {
                    C6350a<T> aVar2 = new C6350a<>(this.f21205b);
                    if (!this.f21205b.compareAndSet(aVar, aVar2)) {
                        continue;
                    } else {
                        aVar = aVar2;
                    }
                }
                if (aVar.m120a(innerDisposable)) {
                    innerDisposable.setParent(aVar);
                    return;
                }
            }
        }
    }

    public ObservablePublish(ObservableSource<T> pVar, ObservableSource<T> pVar2, AtomicReference<C6350a<T>> atomicReference) {
        this.f21198d = pVar;
        this.f21196b = pVar2;
        this.f21197c = atomicReference;
    }

    /* renamed from: d */
    public static <T> ConnectableObservable<T> m121d(ObservableSource<T> pVar) {
        AtomicReference atomicReference = new AtomicReference();
        return RxJavaPlugins.m599a((ConnectableObservable) new ObservablePublish(new C6351b(atomicReference), pVar, atomicReference));
    }

    @Override // p481f.p482a.p484b0.p489e.p493d.ObservablePublishClassic
    /* renamed from: a */
    public ObservableSource<T> mo122a() {
        return this.f21196b;
    }

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super T> rVar) {
        this.f21198d.mo118a(rVar);
    }

    @Override // p481f.p482a.p498c0.ConnectableObservable
    /* renamed from: c */
    public void mo116c(Consumer<? super Disposable> eVar) {
        C6350a<T> aVar;
        while (true) {
            aVar = this.f21197c.get();
            if (aVar != null && !aVar.isDisposed()) {
                break;
            }
            C6350a<T> aVar2 = new C6350a<>(this.f21197c);
            if (this.f21197c.compareAndSet(aVar, aVar2)) {
                aVar = aVar2;
                break;
            }
        }
        boolean z = true;
        if (aVar.f21203d.get() || !aVar.f21203d.compareAndSet(false, true)) {
            z = false;
        }
        try {
            eVar.accept(aVar);
            if (z) {
                this.f21196b.mo118a(aVar);
            }
        } catch (Throwable th) {
            Exceptions.m440b(th);
            throw ExceptionHelper.m102b(th);
        }
    }
}
