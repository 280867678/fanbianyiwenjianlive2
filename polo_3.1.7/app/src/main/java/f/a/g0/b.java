package f.a.g0;

import f.a.b0.i.a;
import f.a.r;
import io.reactivex.internal.util.NotificationLite;

/* compiled from: SerializedSubject.java */
/* loaded from: classes2.dex */
public final class b<T> extends c<T> implements a.AbstractC0177a<Object> {

    /* renamed from: b  reason: collision with root package name */
    public final c<T> f14542b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f14543c;

    /* renamed from: d  reason: collision with root package name */
    public a<Object> f14544d;

    /* renamed from: e  reason: collision with root package name */
    public volatile boolean f14545e;

    public b(c<T> cVar) {
        this.f14542b = cVar;
    }

    @Override // f.a.m
    public void b(r<? super T> rVar) {
        this.f14542b.a((r) rVar);
    }

    public void m() {
        a<Object> aVar;
        while (true) {
            synchronized (this) {
                aVar = this.f14544d;
                if (aVar == null) {
                    this.f14543c = false;
                    return;
                }
                this.f14544d = null;
            }
            aVar.a((a.AbstractC0177a<? super Object>) this);
        }
    }

    @Override // f.a.r
    public void onComplete() {
        if (!this.f14545e) {
            synchronized (this) {
                if (!this.f14545e) {
                    this.f14545e = true;
                    if (this.f14543c) {
                        a<Object> aVar = this.f14544d;
                        if (aVar == null) {
                            aVar = new a<>(4);
                            this.f14544d = aVar;
                        }
                        aVar.a((a<Object>) NotificationLite.complete());
                        return;
                    }
                    this.f14543c = true;
                    this.f14542b.onComplete();
                }
            }
        }
    }

    @Override // f.a.r
    public void onError(Throwable th) {
        boolean z;
        if (this.f14545e) {
            f.a.e0.a.b(th);
            return;
        }
        synchronized (this) {
            if (this.f14545e) {
                z = true;
            } else {
                this.f14545e = true;
                if (this.f14543c) {
                    a<Object> aVar = this.f14544d;
                    if (aVar == null) {
                        aVar = new a<>(4);
                        this.f14544d = aVar;
                    }
                    aVar.b(NotificationLite.error(th));
                    return;
                }
                z = false;
                this.f14543c = true;
            }
            if (z) {
                f.a.e0.a.b(th);
            } else {
                this.f14542b.onError(th);
            }
        }
    }

    @Override // f.a.r
    public void onNext(T t) {
        if (!this.f14545e) {
            synchronized (this) {
                if (!this.f14545e) {
                    if (this.f14543c) {
                        a<Object> aVar = this.f14544d;
                        if (aVar == null) {
                            aVar = new a<>(4);
                            this.f14544d = aVar;
                        }
                        aVar.a((a<Object>) NotificationLite.next(t));
                        return;
                    }
                    this.f14543c = true;
                    this.f14542b.onNext(t);
                    m();
                }
            }
        }
    }

    @Override // f.a.r
    public void onSubscribe(f.a.y.b bVar) {
        boolean z = true;
        if (!this.f14545e) {
            synchronized (this) {
                if (!this.f14545e) {
                    if (this.f14543c) {
                        a<Object> aVar = this.f14544d;
                        if (aVar == null) {
                            aVar = new a<>(4);
                            this.f14544d = aVar;
                        }
                        aVar.a((a<Object>) NotificationLite.disposable(bVar));
                        return;
                    }
                    this.f14543c = true;
                    z = false;
                }
            }
        }
        if (z) {
            bVar.dispose();
            return;
        }
        this.f14542b.onSubscribe(bVar);
        m();
    }

    @Override // f.a.b0.i.a.AbstractC0177a, f.a.a0.j
    public boolean test(Object obj) {
        return NotificationLite.acceptFull(obj, this.f14542b);
    }
}
