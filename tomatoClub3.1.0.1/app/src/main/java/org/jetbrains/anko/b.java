package org.jetbrains.anko;

import java.util.concurrent.Callable;

/* compiled from: Async.kt */
/* loaded from: classes2.dex */
final class b implements Callable {
    private final /* synthetic */ vt a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(vt vtVar) {
        this.a = vtVar;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [V, java.lang.Object] */
    @Override // java.util.concurrent.Callable
    public final /* synthetic */ V call() {
        return this.a.invoke();
    }
}
