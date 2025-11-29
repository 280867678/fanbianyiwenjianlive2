package kotlin.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext.Element;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
public final class ContinuationInterceptor$DefaultImpls {
    public static <R> R fold(@NotNull ContinuationInterceptor continuationInterceptor, R r, @NotNull Function2<? super R, ? super Element, ? extends R> function2) {
        Intrinsics.checkNotNullParameter(function2, "operation");
        return CoroutineContext$Element$DefaultImpls.fold(continuationInterceptor, r, function2);
    }

    @NotNull
    public static CoroutineContext plus(@NotNull ContinuationInterceptor continuationInterceptor, @NotNull CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(coroutineContext, "context");
        return CoroutineContext$Element$DefaultImpls.plus(continuationInterceptor, coroutineContext);
    }

    public static void releaseInterceptedContinuation(@NotNull ContinuationInterceptor continuationInterceptor, @NotNull Continuation<?> continuation) {
        Intrinsics.checkNotNullParameter(continuation, "continuation");
    }

    @Nullable
    public static <E extends Element> E get(@NotNull ContinuationInterceptor continuationInterceptor, @NotNull CoroutineContext$Key<E> coroutineContext$Key) {
        Intrinsics.checkNotNullParameter(coroutineContext$Key, "key");
        E e = null;
        if (coroutineContext$Key instanceof AbstractCoroutineContextKey) {
            AbstractCoroutineContextKey abstractCoroutineContextKey = (AbstractCoroutineContextKey) coroutineContext$Key;
            if (abstractCoroutineContextKey.isSubKey$kotlin_stdlib(continuationInterceptor.getKey())) {
                E tryCast$kotlin_stdlib = abstractCoroutineContextKey.tryCast$kotlin_stdlib(continuationInterceptor);
                if ((tryCast$kotlin_stdlib instanceof Element) != null) {
                    e = tryCast$kotlin_stdlib;
                }
            }
            return e;
        }
        if (ContinuationInterceptor.Key != coroutineContext$Key) {
            continuationInterceptor = null;
        } else if (continuationInterceptor == null) {
            throw new NullPointerException("null cannot be cast to non-null type E");
        }
        return continuationInterceptor;
    }

    @NotNull
    public static CoroutineContext minusKey(@NotNull ContinuationInterceptor continuationInterceptor, @NotNull CoroutineContext$Key<?> coroutineContext$Key) {
        Intrinsics.checkNotNullParameter(coroutineContext$Key, "key");
        if (coroutineContext$Key instanceof AbstractCoroutineContextKey) {
            AbstractCoroutineContextKey abstractCoroutineContextKey = (AbstractCoroutineContextKey) coroutineContext$Key;
            if (abstractCoroutineContextKey.isSubKey$kotlin_stdlib(continuationInterceptor.getKey()) && abstractCoroutineContextKey.tryCast$kotlin_stdlib(continuationInterceptor) != null) {
                continuationInterceptor = EmptyCoroutineContext.INSTANCE;
            }
            return continuationInterceptor;
        }
        if (ContinuationInterceptor.Key == coroutineContext$Key) {
            continuationInterceptor = EmptyCoroutineContext.INSTANCE;
        }
        return continuationInterceptor;
    }
}
