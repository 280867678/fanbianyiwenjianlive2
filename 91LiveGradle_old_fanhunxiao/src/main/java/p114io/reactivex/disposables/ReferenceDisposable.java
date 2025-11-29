package p114io.reactivex.disposables;

import java.util.concurrent.atomic.AtomicReference;
import p114io.reactivex.internal.functions.ObjectHelper;

/* access modifiers changed from: package-private */
/* renamed from: io.reactivex.disposables.ReferenceDisposable */
public abstract class ReferenceDisposable<T> extends AtomicReference<T> implements Disposable {
    private static final long serialVersionUID = 6537757548749041217L;

    /* access modifiers changed from: protected */
    public abstract void onDisposed(T t);

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ReferenceDisposable(T t) {
        super(t);
        ObjectHelper.requireNonNull(t, "value is null");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: io.reactivex.disposables.ReferenceDisposable<T> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p114io.reactivex.disposables.Disposable
    public final void dispose() {
        Object andSet;
        if (get() != null && (andSet = getAndSet(null)) != null) {
            onDisposed(andSet);
        }
    }

    @Override // p114io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return get() == null;
    }
}
