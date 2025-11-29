package f.a.b0.e.d;

import f.a.b0.c.i;
import f.a.m;
import f.a.r;
import io.reactivex.internal.disposables.EmptyDisposable;

/* compiled from: ObservableEmpty.java */
/* loaded from: classes2.dex */
public final class f extends m<Object> implements i<Object> {

    /* renamed from: b  reason: collision with root package name */
    public static final m<Object> f14357b = new f();

    @Override // f.a.m
    public void b(r<? super Object> rVar) {
        EmptyDisposable.complete(rVar);
    }

    @Override // f.a.b0.c.i, java.util.concurrent.Callable
    public Object call() {
        return null;
    }
}
