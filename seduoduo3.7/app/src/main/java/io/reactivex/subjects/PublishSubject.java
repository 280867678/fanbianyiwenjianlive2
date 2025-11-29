package io.reactivex.subjects;

import io.reactivex.Observer;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class PublishSubject<T> extends Subject<T> {

    /* renamed from: a */
    public static final PublishDisposable[] f40065a = new PublishDisposable[0];

    /* renamed from: b */
    public static final PublishDisposable[] f40066b = new PublishDisposable[0];

    /* renamed from: c */
    public final AtomicReference<PublishDisposable<T>[]> f40067c = new AtomicReference<>(f40066b);

    /* renamed from: d */
    public Throwable f40068d;

    @CheckReturnValue
    @NonNull
    /* renamed from: l */
    public static <T> PublishSubject<T> m4493l() {
        return new PublishSubject<>();
    }

    /* renamed from: a */
    public boolean m4495a(PublishDisposable<T> publishDisposable) {
        PublishDisposable<T>[] publishDisposableArr;
        PublishDisposable<T>[] publishDisposableArr2;
        do {
            publishDisposableArr = this.f40067c.get();
            if (publishDisposableArr == f40065a) {
                return false;
            }
            int length = publishDisposableArr.length;
            publishDisposableArr2 = new PublishDisposable[length + 1];
            System.arraycopy(publishDisposableArr, 0, publishDisposableArr2, 0, length);
            publishDisposableArr2[length] = publishDisposable;
        } while (!this.f40067c.compareAndSet(publishDisposableArr, publishDisposableArr2));
        return true;
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        PublishDisposable<T> publishDisposable = new PublishDisposable<>(observer, this);
        observer.mo119a((Disposable) publishDisposable);
        if (!m4495a((PublishDisposable) publishDisposable)) {
            Throwable th = this.f40068d;
            if (th != null) {
                observer.mo117a(th);
            } else {
                observer.mo115c();
            }
        } else if (publishDisposable.mo123d()) {
            m4494b((PublishDisposable) publishDisposable);
        }
    }

    @Override // io.reactivex.Observer
    /* renamed from: c */
    public void mo115c() {
        PublishDisposable<T>[] publishDisposableArr = this.f40067c.get();
        PublishDisposable<T>[] publishDisposableArr2 = f40065a;
        if (publishDisposableArr != publishDisposableArr2) {
            for (PublishDisposable<T> publishDisposable : this.f40067c.getAndSet(publishDisposableArr2)) {
                publishDisposable.m4490b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class PublishDisposable<T> extends AtomicBoolean implements Disposable {

        /* renamed from: a */
        public final Observer<? super T> f40069a;

        /* renamed from: b */
        public final PublishSubject<T> f40070b;

        public PublishDisposable(Observer<? super T> observer, PublishSubject<T> publishSubject) {
            this.f40069a = observer;
            this.f40070b = publishSubject;
        }

        /* renamed from: a */
        public void m4492a(T t) {
            if (!get()) {
                this.f40069a.mo118a((Observer<? super T>) t);
            }
        }

        /* renamed from: b */
        public void m4490b() {
            if (!get()) {
                this.f40069a.mo115c();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return get();
        }

        /* renamed from: a */
        public void m4491a(Throwable th) {
            if (get()) {
                RxJavaPlugins.m4582b(th);
            } else {
                this.f40069a.mo117a(th);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (compareAndSet(false, true)) {
                this.f40070b.m4494b((PublishDisposable) this);
            }
        }
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo119a(Disposable disposable) {
        if (this.f40067c.get() == f40065a) {
            disposable.mo124a();
        }
    }

    /* renamed from: b */
    public void m4494b(PublishDisposable<T> publishDisposable) {
        PublishDisposable<T>[] publishDisposableArr;
        PublishDisposable<T>[] publishDisposableArr2;
        do {
            publishDisposableArr = this.f40067c.get();
            if (publishDisposableArr != f40065a && publishDisposableArr != f40066b) {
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
                        publishDisposableArr2 = f40066b;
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
        } while (!this.f40067c.compareAndSet(publishDisposableArr, publishDisposableArr2));
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo118a(T t) {
        ObjectHelper.m5573a((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        for (PublishDisposable<T> publishDisposable : this.f40067c.get()) {
            publishDisposable.m4492a((PublishDisposable<T>) t);
        }
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo117a(Throwable th) {
        ObjectHelper.m5573a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        PublishDisposable<T>[] publishDisposableArr = this.f40067c.get();
        PublishDisposable<T>[] publishDisposableArr2 = f40065a;
        if (publishDisposableArr == publishDisposableArr2) {
            RxJavaPlugins.m4582b(th);
            return;
        }
        this.f40068d = th;
        for (PublishDisposable<T> publishDisposable : this.f40067c.getAndSet(publishDisposableArr2)) {
            publishDisposable.m4491a(th);
        }
    }
}
