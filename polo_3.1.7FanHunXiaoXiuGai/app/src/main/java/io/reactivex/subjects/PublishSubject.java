package io.reactivex.subjects;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import io1.reactivex.Observer;
import io1.reactivex.p484b0.p486b.ObjectHelper;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.subjects.Subject;
import io1.reactivex.disposables.Disposable;

/* loaded from: classes2.dex */
public final class PublishSubject<T> extends Subject<T> {

    /* renamed from: d */
    public static final PublishDisposable[] f21243d = new PublishDisposable[0];

    /* renamed from: e */
    public static final PublishDisposable[] f21244e = new PublishDisposable[0];

    /* renamed from: b */
    public final AtomicReference<PublishDisposable<T>[]> f21245b = new AtomicReference<>(f21244e);

    /* renamed from: c */
    public Throwable f21246c;

    /* loaded from: classes2.dex */
    public static final class PublishDisposable<T> extends AtomicBoolean implements Disposable {
        public static final long serialVersionUID = 3562861878281475070L;
        public final Observer<? super T> downstream;
        public final PublishSubject<T> parent;

        public PublishDisposable(Observer<? super T> rVar, PublishSubject<T> publishSubject) {
            this.downstream = rVar;
            this.parent = publishSubject;
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.parent.m99b(this);
            }
        }

        @Override // p481f.p482a.p507y.Disposable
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
                RxJavaPlugins.m586b(th);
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

    /* renamed from: m */
    public static <T> PublishSubject<T> m98m() {
        return new PublishSubject<>();
    }

    /* renamed from: a */
    public boolean m101a(PublishDisposable<T> publishDisposable) {
        PublishDisposable<T>[] publishDisposableArr;
        PublishDisposable<T>[] publishDisposableArr2;
        do {
            publishDisposableArr = this.f21245b.get();
            if (publishDisposableArr == f21243d) {
                return false;
            }
            int length = publishDisposableArr.length;
            publishDisposableArr2 = new PublishDisposable[length + 1];
            System.arraycopy(publishDisposableArr, 0, publishDisposableArr2, 0, length);
            publishDisposableArr2[length] = publishDisposable;
        } while (!this.f21245b.compareAndSet(publishDisposableArr, publishDisposableArr2));
        return true;
    }

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super T> rVar) {
        PublishDisposable<T> publishDisposable = new PublishDisposable<>(rVar, this);
        rVar.onSubscribe(publishDisposable);
        if (!m101a((PublishDisposable) publishDisposable)) {
            Throwable th = this.f21246c;
            if (th != null) {
                rVar.onError(th);
            } else {
                rVar.onComplete();
            }
        } else if (publishDisposable.isDisposed()) {
            m99b(publishDisposable);
        }
    }

    @Override // p481f.p482a.Observer
    public void onComplete() {
        PublishDisposable<T>[] publishDisposableArr = this.f21245b.get();
        PublishDisposable<T>[] publishDisposableArr2 = f21243d;
        if (publishDisposableArr != publishDisposableArr2) {
            for (PublishDisposable<T> publishDisposable : this.f21245b.getAndSet(publishDisposableArr2)) {
                publishDisposable.onComplete();
            }
        }
    }

    @Override // p481f.p482a.Observer
    public void onError(Throwable th) {
        ObjectHelper.m694a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        PublishDisposable<T>[] publishDisposableArr = this.f21245b.get();
        PublishDisposable<T>[] publishDisposableArr2 = f21243d;
        if (publishDisposableArr == publishDisposableArr2) {
            RxJavaPlugins.m586b(th);
            return;
        }
        this.f21246c = th;
        for (PublishDisposable<T> publishDisposable : this.f21245b.getAndSet(publishDisposableArr2)) {
            publishDisposable.onError(th);
        }
    }

    @Override // p481f.p482a.Observer
    public void onNext(T t) {
        ObjectHelper.m694a((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        for (PublishDisposable<T> publishDisposable : this.f21245b.get()) {
            publishDisposable.onNext(t);
        }
    }

    @Override // p481f.p482a.Observer
    public void onSubscribe(Disposable bVar) {
        if (this.f21245b.get() == f21243d) {
            bVar.dispose();
        }
    }

    /* renamed from: b */
    public void m99b(PublishDisposable<T> publishDisposable) {
        PublishDisposable<T>[] publishDisposableArr;
        PublishDisposable<T>[] publishDisposableArr2;
        do {
            publishDisposableArr = this.f21245b.get();
            if (publishDisposableArr != f21243d && publishDisposableArr != f21244e) {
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
                        publishDisposableArr2 = f21244e;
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
        } while (!this.f21245b.compareAndSet(publishDisposableArr, publishDisposableArr2));
    }
}
