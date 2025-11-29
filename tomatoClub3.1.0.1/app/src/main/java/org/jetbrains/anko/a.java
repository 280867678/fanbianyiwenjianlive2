package org.jetbrains.anko;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.h;

/* compiled from: Async.kt */
/* loaded from: classes2.dex */
public final class a<T> {
    private final WeakReference<T> a;

    public a(WeakReference<T> weakReference) {
        h.b(weakReference, "weakRef");
        this.a = weakReference;
    }

    public final WeakReference<T> a() {
        return this.a;
    }
}
