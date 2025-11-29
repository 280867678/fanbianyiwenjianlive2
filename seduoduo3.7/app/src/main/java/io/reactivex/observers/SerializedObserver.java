package io.reactivex.observers;

import io.reactivex.Observer;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AppendOnlyLinkedArrayList;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes2.dex */
public final class SerializedObserver<T> implements Observer<T>, Disposable {

    /* renamed from: a */
    public final Observer<? super T> f39871a;

    /* renamed from: b */
    public final boolean f39872b;

    /* renamed from: c */
    public Disposable f39873c;

    /* renamed from: d */
    public boolean f39874d;

    /* renamed from: e */
    public AppendOnlyLinkedArrayList<Object> f39875e;

    /* renamed from: f */
    public volatile boolean f39876f;

    public SerializedObserver(@NonNull Observer<? super T> observer) {
        this(observer, false);
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo119a(@NonNull Disposable disposable) {
        if (DisposableHelper.m5618a(this.f39873c, disposable)) {
            this.f39873c = disposable;
            this.f39871a.mo119a((Disposable) this);
        }
    }

    /* renamed from: b */
    public void m4610b() {
        AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList;
        do {
            synchronized (this) {
                appendOnlyLinkedArrayList = this.f39875e;
                if (appendOnlyLinkedArrayList == null) {
                    this.f39874d = false;
                    return;
                }
                this.f39875e = null;
            }
        } while (!appendOnlyLinkedArrayList.m4701a((Observer<? super T>) this.f39871a));
    }

    @Override // io.reactivex.Observer
    /* renamed from: c */
    public void mo115c() {
        if (!this.f39876f) {
            synchronized (this) {
                if (!this.f39876f) {
                    if (this.f39874d) {
                        AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList = this.f39875e;
                        if (appendOnlyLinkedArrayList == null) {
                            appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList<>(4);
                            this.f39875e = appendOnlyLinkedArrayList;
                        }
                        appendOnlyLinkedArrayList.m4699a((AppendOnlyLinkedArrayList<Object>) NotificationLite.m4654c());
                        return;
                    }
                    this.f39876f = true;
                    this.f39874d = true;
                    this.f39871a.mo115c();
                }
            }
        }
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public boolean mo123d() {
        return this.f39873c.mo123d();
    }

    public SerializedObserver(@NonNull Observer<? super T> observer, boolean z) {
        this.f39871a = observer;
        this.f39872b = z;
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public void mo124a() {
        this.f39873c.mo124a();
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo118a(@NonNull T t) {
        if (!this.f39876f) {
            if (t == null) {
                this.f39873c.mo124a();
                mo117a((Throwable) new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                return;
            }
            synchronized (this) {
                if (!this.f39876f) {
                    if (this.f39874d) {
                        AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList = this.f39875e;
                        if (appendOnlyLinkedArrayList == null) {
                            appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList<>(4);
                            this.f39875e = appendOnlyLinkedArrayList;
                        }
                        NotificationLite.m4651e(t);
                        appendOnlyLinkedArrayList.m4699a((AppendOnlyLinkedArrayList<Object>) t);
                        return;
                    }
                    this.f39874d = true;
                    this.f39871a.mo118a((Observer<? super T>) t);
                    m4610b();
                }
            }
        }
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo117a(@NonNull Throwable th) {
        if (this.f39876f) {
            RxJavaPlugins.m4582b(th);
            return;
        }
        synchronized (this) {
            boolean z = true;
            if (!this.f39876f) {
                if (this.f39874d) {
                    this.f39876f = true;
                    AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList = this.f39875e;
                    if (appendOnlyLinkedArrayList == null) {
                        appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList<>(4);
                        this.f39875e = appendOnlyLinkedArrayList;
                    }
                    Object a = NotificationLite.m4659a(th);
                    if (this.f39872b) {
                        appendOnlyLinkedArrayList.m4699a((AppendOnlyLinkedArrayList<Object>) a);
                    } else {
                        appendOnlyLinkedArrayList.m4697b(a);
                    }
                    return;
                }
                this.f39876f = true;
                this.f39874d = true;
                z = false;
            }
            if (z) {
                RxJavaPlugins.m4582b(th);
            } else {
                this.f39871a.mo117a(th);
            }
        }
    }
}
