package f.a.b0.d;

import f.a.b0.c.f;
import f.a.r;
import f.a.y.b;
import io.reactivex.internal.disposables.DisposableHelper;

/* compiled from: BasicFuseableObserver.java */
/* loaded from: classes2.dex */
public abstract class a<T, R> implements r<T>, f<R> {

    /* renamed from: b  reason: collision with root package name */
    public final r<? super R> f14275b;

    /* renamed from: c  reason: collision with root package name */
    public b f14276c;

    /* renamed from: d  reason: collision with root package name */
    public f<T> f14277d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f14278e;

    /* renamed from: f  reason: collision with root package name */
    public int f14279f;

    public a(r<? super R> rVar) {
        this.f14275b = rVar;
    }

    public void a() {
    }

    public final void a(Throwable th) {
        f.a.z.a.b(th);
        this.f14276c.dispose();
        onError(th);
    }

    public boolean b() {
        return true;
    }

    @Override // f.a.b0.c.k
    public void clear() {
        this.f14277d.clear();
    }

    @Override // f.a.y.b
    public void dispose() {
        this.f14276c.dispose();
    }

    @Override // f.a.y.b
    public boolean isDisposed() {
        return this.f14276c.isDisposed();
    }

    @Override // f.a.b0.c.k
    public boolean isEmpty() {
        return this.f14277d.isEmpty();
    }

    @Override // f.a.b0.c.k
    public final boolean offer(R r) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // f.a.r
    public void onComplete() {
        if (!this.f14278e) {
            this.f14278e = true;
            this.f14275b.onComplete();
        }
    }

    @Override // f.a.r
    public void onError(Throwable th) {
        if (this.f14278e) {
            f.a.e0.a.b(th);
            return;
        }
        this.f14278e = true;
        this.f14275b.onError(th);
    }

    @Override // f.a.r
    public final void onSubscribe(b bVar) {
        if (DisposableHelper.validate(this.f14276c, bVar)) {
            this.f14276c = bVar;
            if (bVar instanceof f) {
                this.f14277d = (f) bVar;
            }
            if (b()) {
                this.f14275b.onSubscribe(this);
                a();
            }
        }
    }

    public final int a(int i2) {
        f<T> fVar = this.f14277d;
        if (fVar == null || (i2 & 4) != 0) {
            return 0;
        }
        int requestFusion = fVar.requestFusion(i2);
        if (requestFusion != 0) {
            this.f14279f = requestFusion;
        }
        return requestFusion;
    }
}
