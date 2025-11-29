package kotlin.coroutines;

import kotlin.ExperimentalStdlibApi;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.coroutines.CoroutineContext.Element;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a+\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0004H\u0007¢\u0006\u0002\u0010\u0005\u001a\u0018\u0010\u0006\u001a\u00020\u0007*\u00020\u00022\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0007¨\u0006\b"}, d2 = {"getPolymorphicElement", "E", "Lkotlin/coroutines/CoroutineContext$Element;", "key", "Lkotlin/coroutines/CoroutineContext$Key;", "(Lkotlin/coroutines/CoroutineContext$Element;Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;", "minusPolymorphicKey", "Lkotlin/coroutines/CoroutineContext;", "kotlin-stdlib"}, k = 2, mv = {1, 4, 0})
public final class CoroutineContextImplKt {
    @SinceKotlin(version = "1.3")
    @Nullable
    @ExperimentalStdlibApi
    public static final <E extends Element> E getPolymorphicElement(@NotNull Element element, @NotNull CoroutineContext$Key<E> coroutineContext$Key) {
        Intrinsics.checkNotNullParameter(element, "$this$getPolymorphicElement");
        Intrinsics.checkNotNullParameter(coroutineContext$Key, "key");
        E e = null;
        if (coroutineContext$Key instanceof AbstractCoroutineContextKey) {
            AbstractCoroutineContextKey abstractCoroutineContextKey = (AbstractCoroutineContextKey) coroutineContext$Key;
            if (abstractCoroutineContextKey.isSubKey$kotlin_stdlib(element.getKey())) {
                E tryCast$kotlin_stdlib = abstractCoroutineContextKey.tryCast$kotlin_stdlib(element);
                if ((tryCast$kotlin_stdlib instanceof Element) != null) {
                    e = tryCast$kotlin_stdlib;
                }
            }
            return e;
        }
        if (element.getKey() != coroutineContext$Key) {
            element = null;
        }
        return element;
    }

    @SinceKotlin(version = "1.3")
    @NotNull
    @ExperimentalStdlibApi
    public static final CoroutineContext minusPolymorphicKey(@NotNull Element element, @NotNull CoroutineContext$Key<?> coroutineContext$Key) {
        Intrinsics.checkNotNullParameter(element, "$this$minusPolymorphicKey");
        Intrinsics.checkNotNullParameter(coroutineContext$Key, "key");
        if (coroutineContext$Key instanceof AbstractCoroutineContextKey) {
            AbstractCoroutineContextKey abstractCoroutineContextKey = (AbstractCoroutineContextKey) coroutineContext$Key;
            if (abstractCoroutineContextKey.isSubKey$kotlin_stdlib(element.getKey()) && abstractCoroutineContextKey.tryCast$kotlin_stdlib(element) != null) {
                element = EmptyCoroutineContext.INSTANCE;
            }
            return element;
        }
        if (element.getKey() == coroutineContext$Key) {
            element = EmptyCoroutineContext.INSTANCE;
        }
        return element;
    }
}
