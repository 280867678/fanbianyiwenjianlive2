package org.jetbrains.anko;

import kotlin.jvm.functions.Function1;

/* access modifiers changed from: package-private */
/* compiled from: Async.kt */
public final class AsyncKt$uiThread$1 implements Runnable {

    /* renamed from: $f */
    final /* synthetic */ Function1 f3038$f;
    final /* synthetic */ Object $ref;

    AsyncKt$uiThread$1(Function1 function1, Object obj) {
        this.f3038$f = function1;
        this.$ref = obj;
    }

    public final void run() {
        this.f3038$f.invoke(this.$ref);
    }
}
