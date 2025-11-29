package f.a.b0.h;

import f.a.b0.c.h;
import h.b.c;
import io.reactivex.internal.subscriptions.SubscriptionHelper;

/* compiled from: BasicFuseableConditionalSubscriber.java */
/* loaded from: classes2.dex */
public abstract class a<T, R> implements f.a.b0.c.a<T>, h<R> {

    /* renamed from: b  reason: collision with root package name */
    public final f.a.b0.c.a<? super R> f14482b;

    /* renamed from: c  reason: collision with root package name */
    public c f14483c;

    /* renamed from: d  reason: collision with root package name */
    public h<T> f14484d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f14485e;

    /* renamed from: f  reason: collision with root package name */
    public int f14486f;

    public a(f.a.b0.c.a<? super R> aVar) {
        this.f14482b = aVar;
    }

    public void a() {
    }

    public final void a(Throwable th) {
        f.a.z.a.b(th);
        this.f14483c.cancel();
        onError(th);
    }

    public boolean b() {
        return true;
    }

    @Override // h.b.c
    public void cancel() {
        this.f14483c.cancel();
    }

    @Override // f.a.b0.c.k
    public void clear() {
        this.f14484d.clear();
    }

    @Override // f.a.b0.c.k
    public boolean isEmpty() {
        return this.f14484d.isEmpty();
    }

    @Override // f.a.b0.c.k
    public final boolean offer(R r) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // h.b.b
    public void onComplete() {
        if (!this.f14485e) {
            this.f14485e = true;
            this.f14482b.onComplete();
        }
    }

    @Override // h.b.b
    public void onError(Throwable th) {
        if (this.f14485e) {
            f.a.e0.a.b(th);
            return;
        }
        this.f14485e = true;
        this.f14482b.onError(th);
    }

    @Override // f.a.g, h.b.b
    public final void onSubscribe(c cVar) {
        if (SubscriptionHelper.validate(this.f14483c, cVar)) {
            this.f14483c = cVar;
            if (cVar instanceof h) {
                this.f14484d = (h) cVar;
            }
            if (b()) {
                this.f14482b.onSubscribe(this);
                a();
            }
        }
    }

    @Override // h.b.c
    public void request(long j) {
        this.f14483c.request(j);
    }

    public final int a(int i2) {
        h<T> hVar = this.f14484d;
        if (hVar == null || (i2 & 4) != 0) {
            return 0;
        }
        int requestFusion = hVar.requestFusion(i2);
        if (requestFusion != 0) {
            this.f14486f = requestFusion;
        }
        return requestFusion;
    }
}
