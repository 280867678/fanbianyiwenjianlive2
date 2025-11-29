package f.a.y;

import f.a.b0.b.a;
import f.a.b0.b.b;
import io.reactivex.disposables.RunnableDisposable;
import io.reactivex.internal.disposables.EmptyDisposable;

/* compiled from: Disposables.java */
/* loaded from: classes2.dex */
public final class c {
    public static b a(Runnable runnable) {
        b.a(runnable, "run is null");
        return new RunnableDisposable(runnable);
    }

    public static b b() {
        return a(a.f14264b);
    }

    public static b a() {
        return EmptyDisposable.INSTANCE;
    }
}
