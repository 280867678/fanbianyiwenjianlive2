package io.reactivex.subjects;

import io.reactivex.AbstractC17742ag;
import io.reactivex.annotations.AbstractC17756c;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class PublishSubject<T> extends AbstractC18578c<T> {

    /* renamed from: a */
    static final PublishDisposable[] f59141a = new PublishDisposable[0];

    /* renamed from: b */
    static final PublishDisposable[] f59142b = new PublishDisposable[0];

    /* renamed from: c */
    final AtomicReference<PublishDisposable<T>[]> f59143c = new AtomicReference<>(f59142b);

    /* renamed from: d */
    Throwable f59144d;

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: a */
    public static <T> PublishSubject<T> m15629a() {
        return new PublishSubject<>();
    }

    PublishSubject() {
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        PublishDisposable<T> publishDisposable = new PublishDisposable<>(agVar, this);
        agVar.onSubscribe(publishDisposable);
        if (!m15628a((PublishDisposable) publishDisposable)) {
            Throwable th = this.f59144d;
            if (th != null) {
                agVar.onError(th);
            } else {
                agVar.onComplete();
            }
        } else if (publishDisposable.isDisposed()) {
            m15627b((PublishDisposable) publishDisposable);
        }
    }

    /* renamed from: a */
    boolean m15628a(PublishDisposable<T> publishDisposable) {
        PublishDisposable<T>[] publishDisposableArr;
        PublishDisposable<T>[] publishDisposableArr2;
        do {
            publishDisposableArr = this.f59143c.get();
            if (publishDisposableArr == f59141a) {
                return false;
            }
            int length = publishDisposableArr.length;
            publishDisposableArr2 = new PublishDisposable[length + 1];
            System.arraycopy(publishDisposableArr, 0, publishDisposableArr2, 0, length);
            publishDisposableArr2[length] = publishDisposable;
        } while (!this.f59143c.compareAndSet(publishDisposableArr, publishDisposableArr2));
        return true;
    }

    /* renamed from: b */
    void m15627b(PublishDisposable<T> publishDisposable) {
        PublishDisposable<T>[] publishDisposableArr;
        PublishDisposable<T>[] publishDisposableArr2;
        do {
            publishDisposableArr = this.f59143c.get();
            if (publishDisposableArr != f59141a && publishDisposableArr != f59142b) {
                int length = publishDisposableArr.length;
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    } else if (publishDisposableArr[i2] == publishDisposable) {
                        i = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i >= 0) {
                    if (length == 1) {
                        publishDisposableArr2 = f59142b;
                    } else {
                        PublishDisposable<T>[] publishDisposableArr3 = new PublishDisposable[length - 1];
                        System.arraycopy(publishDisposableArr, 0, publishDisposableArr3, 0, i);
                        System.arraycopy(publishDisposableArr, i + 1, publishDisposableArr3, i, (length - i) - 1);
                        publishDisposableArr2 = publishDisposableArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!this.f59143c.compareAndSet(publishDisposableArr, publishDisposableArr2));
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onSubscribe(AbstractC17789b bVar) {
        if (this.f59143c.get() == f59141a) {
            bVar.dispose();
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onNext(T t) {
        C17871a.m16931a((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        for (PublishDisposable<T> publishDisposable : this.f59143c.get()) {
            publishDisposable.onNext(t);
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onError(Throwable th) {
        C17871a.m16931a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        PublishDisposable<T>[] publishDisposableArr = this.f59143c.get();
        PublishDisposable<T>[] publishDisposableArr2 = f59141a;
        if (publishDisposableArr == publishDisposableArr2) {
            C17793a.m17090a(th);
            return;
        }
        this.f59144d = th;
        for (PublishDisposable<T> publishDisposable : this.f59143c.getAndSet(publishDisposableArr2)) {
            publishDisposable.onError(th);
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onComplete() {
        PublishDisposable<T>[] publishDisposableArr = this.f59143c.get();
        PublishDisposable<T>[] publishDisposableArr2 = f59141a;
        if (publishDisposableArr != publishDisposableArr2) {
            for (PublishDisposable<T> publishDisposable : this.f59143c.getAndSet(publishDisposableArr2)) {
                publishDisposable.onComplete();
            }
        }
    }

    @Override // io.reactivex.subjects.AbstractC18578c
    /* renamed from: b */
    public boolean mo15571b() {
        return this.f59143c.get().length != 0;
    }

    @Override // io.reactivex.subjects.AbstractC18578c
    @AbstractC17759f
    /* renamed from: S */
    public Throwable mo15573S() {
        if (this.f59143c.get() == f59141a) {
            return this.f59144d;
        }
        return null;
    }

    @Override // io.reactivex.subjects.AbstractC18578c
    /* renamed from: c */
    public boolean mo15570c() {
        return this.f59143c.get() == f59141a && this.f59144d != null;
    }

    @Override // io.reactivex.subjects.AbstractC18578c
    /* renamed from: R */
    public boolean mo15574R() {
        return this.f59143c.get() == f59141a && this.f59144d == null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class PublishDisposable<T> extends AtomicBoolean implements AbstractC17789b {
        private static final long serialVersionUID = 3562861878281475070L;
        final AbstractC17742ag<? super T> actual;
        final PublishSubject<T> parent;

        PublishDisposable(AbstractC17742ag<? super T> agVar, PublishSubject<T> publishSubject) {
            this.actual = agVar;
            this.parent = publishSubject;
        }

        public void onNext(T t) {
            if (!get()) {
                this.actual.onNext(t);
            }
        }

        public void onError(Throwable th) {
            if (get()) {
                C17793a.m17090a(th);
            } else {
                this.actual.onError(th);
            }
        }

        public void onComplete() {
            if (!get()) {
                this.actual.onComplete();
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.parent.m15627b((PublishDisposable) this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return get();
        }
    }
}
