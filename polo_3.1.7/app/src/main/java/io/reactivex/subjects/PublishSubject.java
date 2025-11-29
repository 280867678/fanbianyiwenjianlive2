package io.reactivex.subjects;

import f.a.e0.a;
import f.a.g0.c;
import f.a.r;
import f.a.y.b;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class PublishSubject<T> extends c<T> {

    /* renamed from: d  reason: collision with root package name */
    public static final PublishDisposable[] f14925d = new PublishDisposable[0];

    /* renamed from: e  reason: collision with root package name */
    public static final PublishDisposable[] f14926e = new PublishDisposable[0];

    /* renamed from: b  reason: collision with root package name */
    public final AtomicReference<PublishDisposable<T>[]> f14927b = new AtomicReference<>(f14926e);

    /* renamed from: c  reason: collision with root package name */
    public Throwable f14928c;

    /* loaded from: classes2.dex */
    public static final class PublishDisposable<T> extends AtomicBoolean implements b {
        public static final long serialVersionUID = 3562861878281475070L;
        public final r<? super T> downstream;
        public final PublishSubject<T> parent;

        public PublishDisposable(r<? super T> rVar, PublishSubject<T> publishSubject) {
            this.downstream = rVar;
            this.parent = publishSubject;
        }

        @Override // f.a.y.b
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.parent.b(this);
            }
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return get();
        }

        public void onComplete() {
            if (!get()) {
                this.downstream.onComplete();
            }
        }

        public void onError(Throwable th) {
            if (get()) {
                a.b(th);
            } else {
                this.downstream.onError(th);
            }
        }

        public void onNext(T t) {
            if (!get()) {
                this.downstream.onNext(t);
            }
        }
    }

    public static <T> PublishSubject<T> m() {
        return new PublishSubject<>();
    }

    public boolean a(PublishDisposable<T> publishDisposable) {
        PublishDisposable<T>[] publishDisposableArr;
        PublishDisposable<T>[] publishDisposableArr2;
        do {
            publishDisposableArr = this.f14927b.get();
            if (publishDisposableArr == f14925d) {
                return false;
            }
            int length = publishDisposableArr.length;
            publishDisposableArr2 = new PublishDisposable[length + 1];
            System.arraycopy(publishDisposableArr, 0, publishDisposableArr2, 0, length);
            publishDisposableArr2[length] = publishDisposable;
        } while (!this.f14927b.compareAndSet(publishDisposableArr, publishDisposableArr2));
        return true;
    }

    @Override // f.a.m
    public void b(r<? super T> rVar) {
        PublishDisposable<T> publishDisposable = new PublishDisposable<>(rVar, this);
        rVar.onSubscribe(publishDisposable);
        if (!a((PublishDisposable) publishDisposable)) {
            Throwable th = this.f14928c;
            if (th != null) {
                rVar.onError(th);
            } else {
                rVar.onComplete();
            }
        } else if (publishDisposable.isDisposed()) {
            b(publishDisposable);
        }
    }

    @Override // f.a.r
    public void onComplete() {
        PublishDisposable<T>[] publishDisposableArr = this.f14927b.get();
        PublishDisposable<T>[] publishDisposableArr2 = f14925d;
        if (publishDisposableArr != publishDisposableArr2) {
            for (PublishDisposable<T> publishDisposable : this.f14927b.getAndSet(publishDisposableArr2)) {
                publishDisposable.onComplete();
            }
        }
    }

    @Override // f.a.r
    public void onError(Throwable th) {
        f.a.b0.b.b.a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        PublishDisposable<T>[] publishDisposableArr = this.f14927b.get();
        PublishDisposable<T>[] publishDisposableArr2 = f14925d;
        if (publishDisposableArr == publishDisposableArr2) {
            a.b(th);
            return;
        }
        this.f14928c = th;
        for (PublishDisposable<T> publishDisposable : this.f14927b.getAndSet(publishDisposableArr2)) {
            publishDisposable.onError(th);
        }
    }

    @Override // f.a.r
    public void onNext(T t) {
        f.a.b0.b.b.a((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        for (PublishDisposable<T> publishDisposable : this.f14927b.get()) {
            publishDisposable.onNext(t);
        }
    }

    @Override // f.a.r
    public void onSubscribe(b bVar) {
        if (this.f14927b.get() == f14925d) {
            bVar.dispose();
        }
    }

    public void b(PublishDisposable<T> publishDisposable) {
        PublishDisposable<T>[] publishDisposableArr;
        PublishDisposable<T>[] publishDisposableArr2;
        do {
            publishDisposableArr = this.f14927b.get();
            if (publishDisposableArr != f14925d && publishDisposableArr != f14926e) {
                int length = publishDisposableArr.length;
                int i2 = -1;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        break;
                    } else if (publishDisposableArr[i3] == publishDisposable) {
                        i2 = i3;
                        break;
                    } else {
                        i3++;
                    }
                }
                if (i2 >= 0) {
                    if (length == 1) {
                        publishDisposableArr2 = f14926e;
                    } else {
                        PublishDisposable<T>[] publishDisposableArr3 = new PublishDisposable[length - 1];
                        System.arraycopy(publishDisposableArr, 0, publishDisposableArr3, 0, i2);
                        System.arraycopy(publishDisposableArr, i2 + 1, publishDisposableArr3, i2, (length - i2) - 1);
                        publishDisposableArr2 = publishDisposableArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!this.f14927b.compareAndSet(publishDisposableArr, publishDisposableArr2));
    }
}
