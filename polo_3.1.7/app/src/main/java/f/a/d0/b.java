package f.a.d0;

import f.a.b0.i.c;
import f.a.r;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: DisposableObserver.java */
/* loaded from: classes2.dex */
public abstract class b<T> implements r<T>, f.a.y.b {
    public final AtomicReference<f.a.y.b> upstream = new AtomicReference<>();

    @Override // f.a.y.b
    public final void dispose() {
        DisposableHelper.dispose(this.upstream);
    }

    @Override // f.a.y.b
    public final boolean isDisposed() {
        return this.upstream.get() == DisposableHelper.DISPOSED;
    }

    public void onStart() {
    }

    @Override // f.a.r
    public final void onSubscribe(f.a.y.b bVar) {
        if (c.a(this.upstream, bVar, getClass())) {
            onStart();
        }
    }
}
