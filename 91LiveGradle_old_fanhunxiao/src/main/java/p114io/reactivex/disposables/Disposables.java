package p114io.reactivex.disposables;

import p114io.reactivex.internal.disposables.EmptyDisposable;
import p114io.reactivex.internal.functions.Functions;
import p114io.reactivex.internal.functions.ObjectHelper;

/* renamed from: io.reactivex.disposables.Disposables */
public final class Disposables {
    public static Disposable fromRunnable(Runnable runnable) {
        ObjectHelper.requireNonNull(runnable, "run is null");
        return new RunnableDisposable(runnable);
    }

    public static Disposable empty() {
        return fromRunnable(Functions.EMPTY_RUNNABLE);
    }

    public static Disposable disposed() {
        return EmptyDisposable.INSTANCE;
    }
}
