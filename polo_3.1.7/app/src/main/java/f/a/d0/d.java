package f.a.d0;

import f.a.b0.i.a;
import f.a.r;
import f.a.y.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.NotificationLite;

/* compiled from: SerializedObserver.java */
/* loaded from: classes2.dex */
public final class d<T> implements r<T>, b {

    /* renamed from: b  reason: collision with root package name */
    public final r<? super T> f14502b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f14503c;

    /* renamed from: d  reason: collision with root package name */
    public b f14504d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f14505e;

    /* renamed from: f  reason: collision with root package name */
    public a<Object> f14506f;

    /* renamed from: g  reason: collision with root package name */
    public volatile boolean f14507g;

    public d(r<? super T> rVar) {
        this(rVar, false);
    }

    public void a() {
        a<Object> aVar;
        do {
            synchronized (this) {
                aVar = this.f14506f;
                if (aVar == null) {
                    this.f14505e = false;
                    return;
                }
                this.f14506f = null;
            }
        } while (!aVar.a((r<? super T>) this.f14502b));
    }

    @Override // f.a.y.b
    public void dispose() {
        this.f14504d.dispose();
    }

    @Override // f.a.y.b
    public boolean isDisposed() {
        return this.f14504d.isDisposed();
    }

    @Override // f.a.r
    public void onComplete() {
        if (!this.f14507g) {
            synchronized (this) {
                if (!this.f14507g) {
                    if (this.f14505e) {
                        a<Object> aVar = this.f14506f;
                        if (aVar == null) {
                            aVar = new a<>(4);
                            this.f14506f = aVar;
                        }
                        aVar.a((a<Object>) NotificationLite.complete());
                        return;
                    }
                    this.f14507g = true;
                    this.f14505e = true;
                    this.f14502b.onComplete();
                }
            }
        }
    }

    @Override // f.a.r
    public void onError(Throwable th) {
        if (this.f14507g) {
            f.a.e0.a.b(th);
            return;
        }
        synchronized (this) {
            boolean z = true;
            if (!this.f14507g) {
                if (this.f14505e) {
                    this.f14507g = true;
                    a<Object> aVar = this.f14506f;
                    if (aVar == null) {
                        aVar = new a<>(4);
                        this.f14506f = aVar;
                    }
                    Object error = NotificationLite.error(th);
                    if (this.f14503c) {
                        aVar.a((a<Object>) error);
                    } else {
                        aVar.b(error);
                    }
                    return;
                }
                this.f14507g = true;
                this.f14505e = true;
                z = false;
            }
            if (z) {
                f.a.e0.a.b(th);
            } else {
                this.f14502b.onError(th);
            }
        }
    }

    @Override // f.a.r
    public void onNext(T t) {
        if (!this.f14507g) {
            if (t == null) {
                this.f14504d.dispose();
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                return;
            }
            synchronized (this) {
                if (!this.f14507g) {
                    if (this.f14505e) {
                        a<Object> aVar = this.f14506f;
                        if (aVar == null) {
                            aVar = new a<>(4);
                            this.f14506f = aVar;
                        }
                        aVar.a((a<Object>) NotificationLite.next(t));
                        return;
                    }
                    this.f14505e = true;
                    this.f14502b.onNext(t);
                    a();
                }
            }
        }
    }

    @Override // f.a.r
    public void onSubscribe(b bVar) {
        if (DisposableHelper.validate(this.f14504d, bVar)) {
            this.f14504d = bVar;
            this.f14502b.onSubscribe(this);
        }
    }

    public d(r<? super T> rVar, boolean z) {
        this.f14502b = rVar;
        this.f14503c = z;
    }
}
