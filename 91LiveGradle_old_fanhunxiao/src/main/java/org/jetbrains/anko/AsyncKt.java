package org.jetbrains.anko;

import java.lang.ref.WeakReference;
import java.util.concurrent.Future;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class AsyncKt {
    private static final Function1<Throwable, Unit> crashLogger = AsyncKt$crashLogger$1.INSTANCE;

    public static final <T> boolean uiThread(Async<T> ankoAsyncContext, Function1<? super T, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(ankoAsyncContext, "$receiver");
        Intrinsics.checkParameterIsNotNull(function1, "f");
        T t = ankoAsyncContext.getWeakRef().get();
        if (t == null) {
            return false;
        }
        if (Intrinsics.areEqual(ContextHelper.INSTANCE.getMainThread(), Thread.currentThread())) {
            function1.invoke(t);
            return true;
        }
        ContextHelper.INSTANCE.getHandler().post(new AsyncKt$uiThread$1(function1, t));
        return true;
    }

    public static /* bridge */ /* synthetic */ Future doAsync$default(Object obj, Function1 function1, Function1 function12, int i, Object obj2) {
        if ((i & 1) != 0) {
            function1 = crashLogger;
        }
        return doAsync(obj, function1, function12);
    }

    public static final <T> Future<Unit> doAsync(T t, Function1<? super Throwable, Unit> function1, Function1<? super Async<T>, Unit> function12) {
        Intrinsics.checkParameterIsNotNull(function12, "task");
        return BackgroundExecutor.INSTANCE.submit(new AsyncKt$doAsync$1(function12, new Async(new WeakReference(t)), function1));
    }
}
