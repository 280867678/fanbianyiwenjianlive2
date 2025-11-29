package io1.reactivex.subjects;

import io.reactivex.internal.util.NotificationLite;
import io1.reactivex.Observer;
import io1.reactivex.p484b0.p497i.AppendOnlyLinkedArrayList;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.disposables.Disposable;

/* renamed from: f.a.g0.b */
/* loaded from: classes2.dex */
public final class SerializedSubject<T> extends Subject<T> implements AppendOnlyLinkedArrayList.AbstractC6200a<Object> {

    /* renamed from: b */
    public final Subject<T> f20822b;

    /* renamed from: c */
    public boolean f20823c;

    /* renamed from: d */
    public AppendOnlyLinkedArrayList<Object> f20824d;

    /* renamed from: e */
    public volatile boolean f20825e;

    public SerializedSubject(Subject<T> cVar) {
        this.f20822b = cVar;
    }

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super T> rVar) {
        this.f20822b.mo118a((Observer) rVar);
    }

    /* renamed from: m */
    public void m538m() {
        AppendOnlyLinkedArrayList<Object> aVar;
        while (true) {
            synchronized (this) {
                aVar = this.f20824d;
                if (aVar == null) {
                    this.f20823c = false;
                    return;
                }
                this.f20824d = null;
            }
            aVar.m633a((AppendOnlyLinkedArrayList.AbstractC6200a<? super Object>) this);
        }
    }

    @Override // p481f.p482a.Observer
    public void onComplete() {
        if (!this.f20825e) {
            synchronized (this) {
                if (!this.f20825e) {
                    this.f20825e = true;
                    if (this.f20823c) {
                        AppendOnlyLinkedArrayList<Object> aVar = this.f20824d;
                        if (aVar == null) {
                            aVar = new AppendOnlyLinkedArrayList<>(4);
                            this.f20824d = aVar;
                        }
                        aVar.m630a((AppendOnlyLinkedArrayList<Object>) NotificationLite.complete());
                        return;
                    }
                    this.f20823c = true;
                    this.f20822b.onComplete();
                }
            }
        }
    }

    @Override // p481f.p482a.Observer
    public void onError(Throwable th) {
        boolean z;
        if (this.f20825e) {
            RxJavaPlugins.m586b(th);
            return;
        }
        synchronized (this) {
            if (this.f20825e) {
                z = true;
            } else {
                this.f20825e = true;
                if (this.f20823c) {
                    AppendOnlyLinkedArrayList<Object> aVar = this.f20824d;
                    if (aVar == null) {
                        aVar = new AppendOnlyLinkedArrayList<>(4);
                        this.f20824d = aVar;
                    }
                    aVar.m629b(NotificationLite.error(th));
                    return;
                }
                z = false;
                this.f20823c = true;
            }
            if (z) {
                RxJavaPlugins.m586b(th);
            } else {
                this.f20822b.onError(th);
            }
        }
    }

    @Override // p481f.p482a.Observer
    public void onNext(T t) {
        if (!this.f20825e) {
            synchronized (this) {
                if (!this.f20825e) {
                    if (this.f20823c) {
                        AppendOnlyLinkedArrayList<Object> aVar = this.f20824d;
                        if (aVar == null) {
                            aVar = new AppendOnlyLinkedArrayList<>(4);
                            this.f20824d = aVar;
                        }
                        aVar.m630a((AppendOnlyLinkedArrayList<Object>) NotificationLite.next(t));
                        return;
                    }
                    this.f20823c = true;
                    this.f20822b.onNext(t);
                    m538m();
                }
            }
        }
    }

    @Override // p481f.p482a.Observer
    public void onSubscribe(Disposable bVar) {
        boolean z = true;
        if (!this.f20825e) {
            synchronized (this) {
                if (!this.f20825e) {
                    if (this.f20823c) {
                        AppendOnlyLinkedArrayList<Object> aVar = this.f20824d;
                        if (aVar == null) {
                            aVar = new AppendOnlyLinkedArrayList<>(4);
                            this.f20824d = aVar;
                        }
                        aVar.m630a((AppendOnlyLinkedArrayList<Object>) NotificationLite.disposable(bVar));
                        return;
                    }
                    this.f20823c = true;
                    z = false;
                }
            }
        }
        if (z) {
            bVar.dispose();
            return;
        }
        this.f20822b.onSubscribe(bVar);
        m538m();
    }

    @Override // p481f.p482a.p484b0.p497i.AppendOnlyLinkedArrayList.AbstractC6200a, p481f.p482a.p483a0.AbstractC6140j
    public boolean test(Object obj) {
        return NotificationLite.acceptFull(obj, this.f20822b);
    }
}
