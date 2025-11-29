package f.a.b0.e.d;

import f.a.b0.b.b;
import f.a.m;
import f.a.r;
import f.a.z.a;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;

/* compiled from: ObservableError.java */
/* loaded from: classes2.dex */
public final class g<T> extends m<T> {

    /* renamed from: b  reason: collision with root package name */
    public final Callable<? extends Throwable> f14358b;

    public g(Callable<? extends Throwable> callable) {
        this.f14358b = callable;
    }

    @Override // f.a.m
    public void b(r<? super T> rVar) {
        Throwable th;
        try {
            Object call = this.f14358b.call();
            b.a(call, "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
            th = (Throwable) call;
        } catch (Throwable th2) {
            th = th2;
            a.b(th);
        }
        EmptyDisposable.error(th, rVar);
    }
}
