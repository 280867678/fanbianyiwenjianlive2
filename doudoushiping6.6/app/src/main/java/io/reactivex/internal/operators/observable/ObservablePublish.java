package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.p472a.AbstractC17823g;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p469d.AbstractC17786a;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class ObservablePublish<T> extends AbstractC17786a<T> implements AbstractC17823g<T> {

    /* renamed from: a */
    final AbstractC17740ae<T> f57873a;

    /* renamed from: b */
    final AtomicReference<C18211a<T>> f57874b;

    /* renamed from: c */
    final AbstractC17740ae<T> f57875c;

    /* renamed from: w */
    public static <T> AbstractC17786a<T> m16742w(AbstractC17740ae<T> aeVar) {
        AtomicReference atomicReference = new AtomicReference();
        return C17793a.m17099a((AbstractC17786a) new ObservablePublish(new C18212b(atomicReference), aeVar, atomicReference));
    }

    private ObservablePublish(AbstractC17740ae<T> aeVar, AbstractC17740ae<T> aeVar2, AtomicReference<C18211a<T>> atomicReference) {
        this.f57875c = aeVar;
        this.f57873a = aeVar2;
        this.f57874b = atomicReference;
    }

    @Override // io.reactivex.internal.p472a.AbstractC17823g
    /* renamed from: a */
    public AbstractC17740ae<T> mo16723a() {
        return this.f57873a;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f57875c.subscribe(agVar);
    }

    @Override // io.reactivex.p469d.AbstractC17786a
    /* renamed from: k */
    public void mo16728k(AbstractC17773g<? super AbstractC17789b> gVar) {
        C18211a<T> aVar;
        while (true) {
            aVar = this.f57874b.get();
            if (aVar != null && !aVar.isDisposed()) {
                break;
            }
            C18211a<T> aVar2 = new C18211a<>(this.f57874b);
            if (this.f57874b.compareAndSet(aVar, aVar2)) {
                aVar = aVar2;
                break;
            }
        }
        boolean z = true;
        if (aVar.f57880e.get() || !aVar.f57880e.compareAndSet(false, true)) {
            z = false;
        }
        try {
            gVar.accept(aVar);
            if (z) {
                this.f57873a.subscribe(aVar);
            }
        } catch (Throwable th) {
            C17797a.m17024b(th);
            throw ExceptionHelper.m16589a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservablePublish$a */
    /* loaded from: classes.dex */
    public static final class C18211a<T> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: b */
        static final InnerDisposable[] f57876b = new InnerDisposable[0];

        /* renamed from: c */
        static final InnerDisposable[] f57877c = new InnerDisposable[0];

        /* renamed from: a */
        final AtomicReference<C18211a<T>> f57878a;

        /* renamed from: f */
        final AtomicReference<AbstractC17789b> f57881f = new AtomicReference<>();

        /* renamed from: d */
        final AtomicReference<InnerDisposable<T>[]> f57879d = new AtomicReference<>(f57876b);

        /* renamed from: e */
        final AtomicBoolean f57880e = new AtomicBoolean();

        C18211a(AtomicReference<C18211a<T>> atomicReference) {
            this.f57878a = atomicReference;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (this.f57879d.getAndSet(f57877c) != f57877c) {
                this.f57878a.compareAndSet(this, null);
                DisposableHelper.dispose(this.f57881f);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57879d.get() == f57877c;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            DisposableHelper.setOnce(this.f57881f, bVar);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            for (InnerDisposable<T> innerDisposable : this.f57879d.get()) {
                innerDisposable.child.onNext(t);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f57878a.compareAndSet(this, null);
            InnerDisposable<T>[] andSet = this.f57879d.getAndSet(f57877c);
            if (andSet.length != 0) {
                for (InnerDisposable<T> innerDisposable : andSet) {
                    innerDisposable.child.onError(th);
                }
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.f57878a.compareAndSet(this, null);
            for (InnerDisposable<T> innerDisposable : this.f57879d.getAndSet(f57877c)) {
                innerDisposable.child.onComplete();
            }
        }

        /* renamed from: a */
        boolean m16741a(InnerDisposable<T> innerDisposable) {
            InnerDisposable<T>[] innerDisposableArr;
            InnerDisposable<T>[] innerDisposableArr2;
            do {
                innerDisposableArr = this.f57879d.get();
                if (innerDisposableArr == f57877c) {
                    return false;
                }
                int length = innerDisposableArr.length;
                innerDisposableArr2 = new InnerDisposable[length + 1];
                System.arraycopy(innerDisposableArr, 0, innerDisposableArr2, 0, length);
                innerDisposableArr2[length] = innerDisposable;
            } while (!this.f57879d.compareAndSet(innerDisposableArr, innerDisposableArr2));
            return true;
        }

        /* renamed from: b */
        void m16740b(InnerDisposable<T> innerDisposable) {
            InnerDisposable<T>[] innerDisposableArr;
            InnerDisposable<T>[] innerDisposableArr2;
            do {
                innerDisposableArr = this.f57879d.get();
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
                            innerDisposableArr2 = f57876b;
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
            } while (!this.f57879d.compareAndSet(innerDisposableArr, innerDisposableArr2));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class InnerDisposable<T> extends AtomicReference<Object> implements AbstractC17789b {
        private static final long serialVersionUID = -1100270633763673112L;
        final AbstractC17742ag<? super T> child;

        InnerDisposable(AbstractC17742ag<? super T> agVar) {
            this.child = agVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return get() == this;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            Object andSet = getAndSet(this);
            if (andSet != null && andSet != this) {
                ((C18211a) andSet).m16740b(this);
            }
        }

        void setParent(C18211a<T> aVar) {
            if (!compareAndSet(null, aVar)) {
                aVar.m16740b(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservablePublish$b */
    /* loaded from: classes.dex */
    public static final class C18212b<T> implements AbstractC17740ae<T> {

        /* renamed from: a */
        private final AtomicReference<C18211a<T>> f57882a;

        C18212b(AtomicReference<C18211a<T>> atomicReference) {
            this.f57882a = atomicReference;
        }

        @Override // io.reactivex.AbstractC17740ae
        public void subscribe(AbstractC17742ag<? super T> agVar) {
            InnerDisposable innerDisposable = new InnerDisposable(agVar);
            agVar.onSubscribe(innerDisposable);
            while (true) {
                C18211a<T> aVar = this.f57882a.get();
                if (aVar == null || aVar.isDisposed()) {
                    C18211a<T> aVar2 = new C18211a<>(this.f57882a);
                    if (!this.f57882a.compareAndSet(aVar, aVar2)) {
                        continue;
                    } else {
                        aVar = aVar2;
                    }
                }
                if (aVar.m16741a(innerDisposable)) {
                    innerDisposable.setParent(aVar);
                    return;
                }
            }
        }
    }
}
