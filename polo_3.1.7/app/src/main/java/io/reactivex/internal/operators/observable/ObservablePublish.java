package io.reactivex.internal.operators.observable;

import f.a.a0.e;
import f.a.b0.c.d;
import f.a.b0.e.d.s;
import f.a.p;
import f.a.r;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservablePublish<T> extends f.a.c0.a<T> implements d<T>, s<T> {

    /* renamed from: b  reason: collision with root package name */
    public final p<T> f14878b;

    /* renamed from: c  reason: collision with root package name */
    public final AtomicReference<a<T>> f14879c;

    /* renamed from: d  reason: collision with root package name */
    public final p<T> f14880d;

    /* loaded from: classes2.dex */
    public static final class InnerDisposable<T> extends AtomicReference<Object> implements f.a.y.b {
        public static final long serialVersionUID = -1100270633763673112L;
        public final r<? super T> child;

        public InnerDisposable(r<? super T> rVar) {
            this.child = rVar;
        }

        @Override // f.a.y.b
        public void dispose() {
            Object andSet = getAndSet(this);
            if (andSet != null && andSet != this) {
                ((a) andSet).b(this);
            }
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return get() == this;
        }

        public void setParent(a<T> aVar) {
            if (!compareAndSet(null, aVar)) {
                aVar.b(this);
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class a<T> implements r<T>, f.a.y.b {

        /* renamed from: f  reason: collision with root package name */
        public static final InnerDisposable[] f14881f = new InnerDisposable[0];

        /* renamed from: g  reason: collision with root package name */
        public static final InnerDisposable[] f14882g = new InnerDisposable[0];

        /* renamed from: b  reason: collision with root package name */
        public final AtomicReference<a<T>> f14883b;

        /* renamed from: e  reason: collision with root package name */
        public final AtomicReference<f.a.y.b> f14886e = new AtomicReference<>();

        /* renamed from: c  reason: collision with root package name */
        public final AtomicReference<InnerDisposable<T>[]> f14884c = new AtomicReference<>(f14881f);

        /* renamed from: d  reason: collision with root package name */
        public final AtomicBoolean f14885d = new AtomicBoolean();

        public a(AtomicReference<a<T>> atomicReference) {
            this.f14883b = atomicReference;
        }

        public boolean a(InnerDisposable<T> innerDisposable) {
            InnerDisposable<T>[] innerDisposableArr;
            InnerDisposable<T>[] innerDisposableArr2;
            do {
                innerDisposableArr = this.f14884c.get();
                if (innerDisposableArr == f14882g) {
                    return false;
                }
                int length = innerDisposableArr.length;
                innerDisposableArr2 = new InnerDisposable[length + 1];
                System.arraycopy(innerDisposableArr, 0, innerDisposableArr2, 0, length);
                innerDisposableArr2[length] = innerDisposable;
            } while (!this.f14884c.compareAndSet(innerDisposableArr, innerDisposableArr2));
            return true;
        }

        public void b(InnerDisposable<T> innerDisposable) {
            InnerDisposable<T>[] innerDisposableArr;
            InnerDisposable<T>[] innerDisposableArr2;
            do {
                innerDisposableArr = this.f14884c.get();
                int length = innerDisposableArr.length;
                if (length != 0) {
                    int i2 = -1;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            break;
                        } else if (innerDisposableArr[i3].equals(innerDisposable)) {
                            i2 = i3;
                            break;
                        } else {
                            i3++;
                        }
                    }
                    if (i2 >= 0) {
                        if (length == 1) {
                            innerDisposableArr2 = f14881f;
                        } else {
                            InnerDisposable<T>[] innerDisposableArr3 = new InnerDisposable[length - 1];
                            System.arraycopy(innerDisposableArr, 0, innerDisposableArr3, 0, i2);
                            System.arraycopy(innerDisposableArr, i2 + 1, innerDisposableArr3, i2, (length - i2) - 1);
                            innerDisposableArr2 = innerDisposableArr3;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } while (!this.f14884c.compareAndSet(innerDisposableArr, innerDisposableArr2));
        }

        @Override // f.a.y.b
        public void dispose() {
            if (this.f14884c.getAndSet(f14882g) != f14882g) {
                this.f14883b.compareAndSet(this, null);
                DisposableHelper.dispose(this.f14886e);
            }
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return this.f14884c.get() == f14882g;
        }

        @Override // f.a.r
        public void onComplete() {
            this.f14883b.compareAndSet(this, null);
            for (InnerDisposable<T> innerDisposable : this.f14884c.getAndSet(f14882g)) {
                innerDisposable.child.onComplete();
            }
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            this.f14883b.compareAndSet(this, null);
            InnerDisposable<T>[] andSet = this.f14884c.getAndSet(f14882g);
            if (andSet.length != 0) {
                for (InnerDisposable<T> innerDisposable : andSet) {
                    innerDisposable.child.onError(th);
                }
                return;
            }
            f.a.e0.a.b(th);
        }

        @Override // f.a.r
        public void onNext(T t) {
            for (InnerDisposable<T> innerDisposable : this.f14884c.get()) {
                innerDisposable.child.onNext(t);
            }
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            DisposableHelper.setOnce(this.f14886e, bVar);
        }
    }

    /* loaded from: classes2.dex */
    public static final class b<T> implements p<T> {

        /* renamed from: b  reason: collision with root package name */
        public final AtomicReference<a<T>> f14887b;

        public b(AtomicReference<a<T>> atomicReference) {
            this.f14887b = atomicReference;
        }

        @Override // f.a.p
        public void a(r<? super T> rVar) {
            InnerDisposable innerDisposable = new InnerDisposable(rVar);
            rVar.onSubscribe(innerDisposable);
            while (true) {
                a<T> aVar = this.f14887b.get();
                if (aVar == null || aVar.isDisposed()) {
                    a<T> aVar2 = new a<>(this.f14887b);
                    if (!this.f14887b.compareAndSet(aVar, aVar2)) {
                        continue;
                    } else {
                        aVar = aVar2;
                    }
                }
                if (aVar.a(innerDisposable)) {
                    innerDisposable.setParent(aVar);
                    return;
                }
            }
        }
    }

    public ObservablePublish(p<T> pVar, p<T> pVar2, AtomicReference<a<T>> atomicReference) {
        this.f14880d = pVar;
        this.f14878b = pVar2;
        this.f14879c = atomicReference;
    }

    public static <T> f.a.c0.a<T> d(p<T> pVar) {
        AtomicReference atomicReference = new AtomicReference();
        return f.a.e0.a.a((f.a.c0.a) new ObservablePublish(new b(atomicReference), pVar, atomicReference));
    }

    @Override // f.a.b0.e.d.s
    public p<T> a() {
        return this.f14878b;
    }

    @Override // f.a.m
    public void b(r<? super T> rVar) {
        this.f14880d.a(rVar);
    }

    @Override // f.a.c0.a
    public void c(e<? super f.a.y.b> eVar) {
        a<T> aVar;
        while (true) {
            aVar = this.f14879c.get();
            if (aVar != null && !aVar.isDisposed()) {
                break;
            }
            a<T> aVar2 = new a<>(this.f14879c);
            if (this.f14879c.compareAndSet(aVar, aVar2)) {
                aVar = aVar2;
                break;
            }
        }
        boolean z = true;
        if (aVar.f14885d.get() || !aVar.f14885d.compareAndSet(false, true)) {
            z = false;
        }
        try {
            eVar.accept(aVar);
            if (z) {
                this.f14878b.a(aVar);
            }
        } catch (Throwable th) {
            f.a.z.a.b(th);
            throw ExceptionHelper.b(th);
        }
    }
}
