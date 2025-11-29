package f.a.b0.e.b;

import f.a.b0.c.i;
import f.a.f;
import h.b.b;
import io.reactivex.internal.subscriptions.ScalarSubscription;

/* compiled from: FlowableJust.java */
/* loaded from: classes2.dex */
public final class h<T> extends f<T> implements i<T> {

    /* renamed from: c  reason: collision with root package name */
    public final T f14326c;

    public h(T t) {
        this.f14326c = t;
    }

    @Override // f.a.f
    public void b(b<? super T> bVar) {
        bVar.onSubscribe(new ScalarSubscription(bVar, this.f14326c));
    }

    @Override // f.a.b0.c.i, java.util.concurrent.Callable
    public T call() {
        return this.f14326c;
    }
}
