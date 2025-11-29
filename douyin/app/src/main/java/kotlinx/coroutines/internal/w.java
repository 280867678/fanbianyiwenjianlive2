package kotlinx.coroutines.internal;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a;
import org.jetbrains.annotations.NotNull;

/* compiled from: Scopes.kt */
/* loaded from: classes2.dex */
public final class w {
    @NotNull
    public static final Throwable a(@NotNull a<?> tryRecover, @NotNull Throwable exception) {
        Continuation<T> continuation;
        Intrinsics.checkParameterIsNotNull(tryRecover, "$this$tryRecover");
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        if (!(tryRecover instanceof v)) {
            tryRecover = null;
        }
        v vVar = (v) tryRecover;
        return (vVar == null || (continuation = vVar.r0) == 0) ? exception : z.c(exception, continuation);
    }
}
