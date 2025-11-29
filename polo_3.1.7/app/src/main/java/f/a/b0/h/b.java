package f.a.b0.h;

import f.a.b0.c.h;
import f.a.g;
import f.a.z.a;
import h.b.c;
import io.reactivex.internal.subscriptions.SubscriptionHelper;

/* compiled from: BasicFuseableSubscriber.java */
/* loaded from: classes2.dex */
public abstract class b<T, R> implements g<T>, h<R> {

    /* renamed from: b  reason: collision with root package name */
    public final h.b.b<? super R> f14487b;

    /* renamed from: c  reason: collision with root package name */
    public c f14488c;

    /* renamed from: d  reason: collision with root package name */
    public h<T> f14489d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f14490e;

    /* renamed from: f  reason: collision with root package name */
    public int f14491f;

    public b(h.b.b<? super R> bVar) {
        this.f14487b = bVar;
    }

    public void a() {
    }

    public final void a(Throwable th) {
        a.b(th);
        this.f14488c.cancel();
        onError(th);
    }

    public boolean b() {
        return true;
    }

    @Override // h.b.c
    public void cancel() {
        this.f14488c.cancel();
    }

    @Override // f.a.b0.c.k
    public void clear() {
        this.f14489d.clear();
    }

    @Override // f.a.b0.c.k
    public boolean isEmpty() {
        return this.f14489d.isEmpty();
    }

    @Override // f.a.b0.c.k
    public final boolean offer(R r) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // h.b.b
    public void onComplete() {
        if (!this.f14490e) {
            this.f14490e = true;
            this.f14487b.onComplete();
        }
    }

    @Override // h.b.b
    public void onError(Throwable th) {
        if (this.f14490e) {
            f.a.e0.a.b(th);
            return;
        }
        this.f14490e = true;
        this.f14487b.onError(th);
    }

    @Override // f.a.g, h.b.b
    public final void onSubscribe(c cVar) {
        if (SubscriptionHelper.validate(this.f14488c, cVar)) {
            this.f14488c = cVar;
            if (cVar instanceof h) {
                this.f14489d = (h) cVar;
            }
            if (b()) {
                this.f14487b.onSubscribe(this);
                a();
            }
        }
    }

    @Override // h.b.c
    public void request(long j) {
        this.f14488c.request(j);
    }

    public final int a(int i2) {
        h<T> hVar = this.f14489d;
        if (hVar == null || (i2 & 4) != 0) {
            return 0;
        }
        int requestFusion = hVar.requestFusion(i2);
        if (requestFusion != 0) {
            this.f14491f = requestFusion;
        }
        return requestFusion;
    }
}
