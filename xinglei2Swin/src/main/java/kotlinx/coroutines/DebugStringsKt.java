package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.Result.Companion;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0007\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\bH\u0000\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0018\u0010\u0005\u001a\u00020\u0001*\u00020\u00028@X\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004¨\u0006\t"}, d2 = {"classSimpleName", "", "", "getClassSimpleName", "(Ljava/lang/Object;)Ljava/lang/String;", "hexAddress", "getHexAddress", "toDebugString", "Lkotlin/coroutines/Continuation;", "kotlinx-coroutines-core"}, k = 2, mv = {1, 1, 16})
public final class DebugStringsKt {
    @NotNull
    public static final String getHexAddress(@NotNull Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    @NotNull
    public static final String toDebugString(@NotNull Continuation<?> continuation) {
        if (continuation instanceof DispatchedContinuation) {
            return continuation.toString();
        }
        Continuation<?> constructor-impl;
        try {
            Companion companion = Result.Companion;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(continuation);
            stringBuilder.append('@');
            stringBuilder.append(getHexAddress(continuation));
            constructor-impl = Result.constructor-impl(stringBuilder.toString());
        } catch (Throwable th) {
            Companion companion2 = Result.Companion;
            constructor-impl = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(constructor-impl) != null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(continuation.getClass().getName());
            stringBuilder.append('@');
            stringBuilder.append(getHexAddress(continuation));
            constructor-impl = stringBuilder.toString();
        }
        return (String) constructor-impl;
    }

    @NotNull
    public static final String getClassSimpleName(@NotNull Object obj) {
        return obj.getClass().getSimpleName();
    }
}
