package f.a.h0;

import f.a.g;
import h.b.b;
import h.b.c;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;

/* compiled from: SerializedSubscriber.java */
/* loaded from: classes2.dex */
public final class a<T> implements g<T>, c {

    /* renamed from: b  reason: collision with root package name */
    public final b<? super T> f14546b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f14547c;

    /* renamed from: d  reason: collision with root package name */
    public c f14548d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f14549e;

    /* renamed from: f  reason: collision with root package name */
    public f.a.b0.i.a<Object> f14550f;

    /* renamed from: g  reason: collision with root package name */
    public volatile boolean f14551g;

    public a(b<? super T> bVar) {
        this(bVar, false);
    }

    public void a() {
        f.a.b0.i.a<Object> aVar;
        do {
            synchronized (this) {
                aVar = this.f14550f;
                if (aVar == null) {
                    this.f14549e = false;
                    return;
                }
                this.f14550f = null;
            }
        } while (!aVar.a((b<? super T>) this.f14546b));
    }

    @Override // h.b.c
    public void cancel() {
        this.f14548d.cancel();
    }

    @Override // h.b.b
    public void onComplete() {
        if (!this.f14551g) {
            synchronized (this) {
                if (!this.f14551g) {
                    if (this.f14549e) {
                        f.a.b0.i.a<Object> aVar = this.f14550f;
                        if (aVar == null) {
                            aVar = new f.a.b0.i.a<>(4);
                            this.f14550f = aVar;
                        }
                        aVar.a((f.a.b0.i.a<Object>) NotificationLite.complete());
                        return;
                    }
                    this.f14551g = true;
                    this.f14549e = true;
                    this.f14546b.onComplete();
                }
            }
        }
    }

    @Override // h.b.b
    public void onError(Throwable th) {
        if (this.f14551g) {
            f.a.e0.a.b(th);
            return;
        }
        synchronized (this) {
            boolean z = true;
            if (!this.f14551g) {
                if (this.f14549e) {
                    this.f14551g = true;
                    f.a.b0.i.a<Object> aVar = this.f14550f;
                    if (aVar == null) {
                        aVar = new f.a.b0.i.a<>(4);
                        this.f14550f = aVar;
                    }
                    Object error = NotificationLite.error(th);
                    if (this.f14547c) {
                        aVar.a((f.a.b0.i.a<Object>) error);
                    } else {
                        aVar.b(error);
                    }
                    return;
                }
                this.f14551g = true;
                this.f14549e = true;
                z = false;
            }
            if (z) {
                f.a.e0.a.b(th);
            } else {
                this.f14546b.onError(th);
            }
        }
    }

    @Override // h.b.b
    public void onNext(T t) {
        if (!this.f14551g) {
            if (t == null) {
                this.f14548d.cancel();
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                return;
            }
            synchronized (this) {
                if (!this.f14551g) {
                    if (this.f14549e) {
                        f.a.b0.i.a<Object> aVar = this.f14550f;
                        if (aVar == null) {
                            aVar = new f.a.b0.i.a<>(4);
                            this.f14550f = aVar;
                        }
                        aVar.a((f.a.b0.i.a<Object>) NotificationLite.next(t));
                        return;
                    }
                    this.f14549e = true;
                    this.f14546b.onNext(t);
                    a();
                }
            }
        }
    }

    @Override // f.a.g, h.b.b
    public void onSubscribe(c cVar) {
        if (SubscriptionHelper.validate(this.f14548d, cVar)) {
            this.f14548d = cVar;
            this.f14546b.onSubscribe(this);
        }
    }

    @Override // h.b.c
    public void request(long j) {
        this.f14548d.request(j);
    }

    public a(b<? super T> bVar, boolean z) {
        this.f14546b = bVar;
        this.f14547c = z;
    }
}
