package org.jetbrains.anko;

import java.util.concurrent.Callable;
import kotlin.jvm.functions.Functions;

/* access modifiers changed from: package-private */
/* compiled from: Async.kt */
public final class AsyncKt$sam$Callable$761a5578 implements Callable {
    private final /* synthetic */ Functions function;

    AsyncKt$sam$Callable$761a5578(Functions function0) {
        this.function = function0;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ V call() {
        return (V) this.function.invoke();
    }
}
