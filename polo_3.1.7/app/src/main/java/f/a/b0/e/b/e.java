package f.a.b0.e.b;

import f.a.b0.c.i;
import f.a.f;
import h.b.b;
import io.reactivex.internal.subscriptions.EmptySubscription;

/* compiled from: FlowableEmpty.java */
/* loaded from: classes2.dex */
public final class e extends f<Object> implements i<Object> {

    /* renamed from: c  reason: collision with root package name */
    public static final f<Object> f14319c = new e();

    @Override // f.a.f
    public void b(b<? super Object> bVar) {
        EmptySubscription.complete(bVar);
    }

    @Override // f.a.b0.c.i, java.util.concurrent.Callable
    public Object call() {
        return null;
    }
}
