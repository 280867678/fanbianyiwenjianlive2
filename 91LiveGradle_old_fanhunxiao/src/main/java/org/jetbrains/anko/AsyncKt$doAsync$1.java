package org.jetbrains.anko;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Lambda;

/* access modifiers changed from: package-private */
/* compiled from: Async.kt */
public final class AsyncKt$doAsync$1 extends Lambda implements Functions<Unit> {
    final /* synthetic */ Async $context;
    final /* synthetic */ Function1 $exceptionHandler;
    final /* synthetic */ Function1 $task;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AsyncKt$doAsync$1(Function1 function1, Async ankoAsyncContext, Function1 function12) {
        super(0);
        this.$task = function1;
        this.$context = ankoAsyncContext;
        this.$exceptionHandler = function12;
    }

    @Override // kotlin.jvm.functions.Functions
    public final void invoke() {
        try {
            Unit unit = (Unit) this.$task.invoke(this.$context);
        } catch (Throwable th) {
            Function1 function1 = this.$exceptionHandler;
            if ((function1 != null ? (Unit) function1.invoke(th) : null) == null) {
                Unit unit2 = Unit.INSTANCE;
            }
        }
    }
}
