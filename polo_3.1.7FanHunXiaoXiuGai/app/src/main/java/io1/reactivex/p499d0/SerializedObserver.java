package io1.reactivex.p499d0;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.NotificationLite;
import io1.reactivex.Observer;
import io1.reactivex.p484b0.p497i.AppendOnlyLinkedArrayList;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.disposables.Disposable;

/* renamed from: f.a.d0.d */
/* loaded from: classes2.dex */
public final class SerializedObserver<T> implements Observer<T>, Disposable {

    /* renamed from: b */
    public final Observer<? super T> f20771b;

    /* renamed from: c */
    public final boolean f20772c;

    /* renamed from: d */
    public Disposable f20773d;

    /* renamed from: e */
    public boolean f20774e;

    /* renamed from: f */
    public AppendOnlyLinkedArrayList<Object> f20775f;

    /* renamed from: g */
    public volatile boolean f20776g;

    public SerializedObserver(Observer<? super T> rVar) {
        this(rVar, false);
    }

    /* renamed from: a */
    public void m605a() {
        AppendOnlyLinkedArrayList<Object> aVar;
        do {
            synchronized (this) {
                aVar = this.f20775f;
                if (aVar == null) {
                    this.f20774e = false;
                    return;
                }
                this.f20775f = null;
            }
        } while (!aVar.m632a((Observer<? super T>) this.f20771b));
    }

    @Override // p481f.p482a.p507y.Disposable
    public void dispose() {
        this.f20773d.dispose();
    }

    @Override // p481f.p482a.p507y.Disposable
    public boolean isDisposed() {
        return this.f20773d.isDisposed();
    }

    @Override // p481f.p482a.Observer
    public void onComplete() {
        if (!this.f20776g) {
            synchronized (this) {
                if (!this.f20776g) {
                    if (this.f20774e) {
                        AppendOnlyLinkedArrayList<Object> aVar = this.f20775f;
                        if (aVar == null) {
                            aVar = new AppendOnlyLinkedArrayList<>(4);
                            this.f20775f = aVar;
                        }
                        aVar.m630a((AppendOnlyLinkedArrayList<Object>) NotificationLite.complete());
                        return;
                    }
                    this.f20776g = true;
                    this.f20774e = true;
                    this.f20771b.onComplete();
                }
            }
        }
    }

    @Override // p481f.p482a.Observer
    public void onError(Throwable th) {
        if (this.f20776g) {
            RxJavaPlugins.m586b(th);
            return;
        }
        synchronized (this) {
            boolean z = true;
            if (!this.f20776g) {
                if (this.f20774e) {
                    this.f20776g = true;
                    AppendOnlyLinkedArrayList<Object> aVar = this.f20775f;
                    if (aVar == null) {
                        aVar = new AppendOnlyLinkedArrayList<>(4);
                        this.f20775f = aVar;
                    }
                    Object error = NotificationLite.error(th);
                    if (this.f20772c) {
                        aVar.m630a((AppendOnlyLinkedArrayList<Object>) error);
                    } else {
                        aVar.m629b(error);
                    }
                    return;
                }
                this.f20776g = true;
                this.f20774e = true;
                z = false;
            }
            if (z) {
                RxJavaPlugins.m586b(th);
            } else {
                this.f20771b.onError(th);
            }
        }
    }

    @Override // p481f.p482a.Observer
    public void onNext(T t) {
        if (!this.f20776g) {
            if (t == null) {
                this.f20773d.dispose();
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                return;
            }
            synchronized (this) {
                if (!this.f20776g) {
                    if (this.f20774e) {
                        AppendOnlyLinkedArrayList<Object> aVar = this.f20775f;
                        if (aVar == null) {
                            aVar = new AppendOnlyLinkedArrayList<>(4);
                            this.f20775f = aVar;
                        }
                        aVar.m630a((AppendOnlyLinkedArrayList<Object>) NotificationLite.next(t));
                        return;
                    }
                    this.f20774e = true;
                    this.f20771b.onNext(t);
                    m605a();
                }
            }
        }
    }

    @Override // p481f.p482a.Observer
    public void onSubscribe(Disposable bVar) {
        if (DisposableHelper.validate(this.f20773d, bVar)) {
            this.f20773d = bVar;
            this.f20771b.onSubscribe(this);
        }
    }

    public SerializedObserver(Observer<? super T> rVar, boolean z) {
        this.f20771b = rVar;
        this.f20772c = z;
    }
}
