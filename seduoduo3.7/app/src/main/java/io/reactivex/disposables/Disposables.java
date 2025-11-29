package io.reactivex.disposables;

import io.reactivex.annotations.NonNull;
import io.reactivex.functions.Action;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;

/* loaded from: classes2.dex */
public final class Disposables {
    public Disposables() {
        throw new IllegalStateException("No instances!");
    }

    @NonNull
    /* renamed from: a */
    public static Disposable m5640a(@NonNull Runnable runnable) {
        ObjectHelper.m5573a(runnable, "run is null");
        return new RunnableDisposable(runnable);
    }

    @NonNull
    /* renamed from: b */
    public static Disposable m5639b() {
        return m5640a(Functions.f35573b);
    }

    @NonNull
    /* renamed from: a */
    public static Disposable m5641a(@NonNull Action action) {
        ObjectHelper.m5573a(action, "run is null");
        return new ActionDisposable(action);
    }

    @NonNull
    /* renamed from: a */
    public static Disposable m5642a() {
        return EmptyDisposable.INSTANCE;
    }
}
