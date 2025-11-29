package org.jetbrains.anko;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: org.jetbrains.anko.AnkoAsyncContext */
public final class Async<T> {
    private final WeakReference<T> weakRef;

    public Async(WeakReference<T> weakReference) {
        Intrinsics.checkParameterIsNotNull(weakReference, "weakRef");
        this.weakRef = weakReference;
    }

    public final WeakReference<T> getWeakRef() {
        return this.weakRef;
    }
}
