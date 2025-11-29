package kotlin.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext.Element;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
public final class CoroutineContext$Element$DefaultImpls {
    @NotNull
    public static CoroutineContext plus(@NotNull Element element, @NotNull CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(coroutineContext, "context");
        return CoroutineContext$DefaultImpls.plus(element, coroutineContext);
    }

    @Nullable
    public static <E extends Element> E get(@NotNull Element element, @NotNull CoroutineContext$Key<E> coroutineContext$Key) {
        Intrinsics.checkNotNullParameter(coroutineContext$Key, "key");
        if (Intrinsics.areEqual(element.getKey(), (Object) coroutineContext$Key) == null) {
            return null;
        }
        if (element != null) {
            return element;
        }
        throw new NullPointerException("null cannot be cast to non-null type E");
    }

    public static <R> R fold(@NotNull Element element, R r, @NotNull Function2<? super R, ? super Element, ? extends R> function2) {
        Intrinsics.checkNotNullParameter(function2, "operation");
        return function2.invoke(r, element);
    }

    @NotNull
    public static CoroutineContext minusKey(@NotNull Element element, @NotNull CoroutineContext$Key<?> coroutineContext$Key) {
        Intrinsics.checkNotNullParameter(coroutineContext$Key, "key");
        return Intrinsics.areEqual(element.getKey(), (Object) coroutineContext$Key) != null ? EmptyCoroutineContext.INSTANCE : element;
    }
}
