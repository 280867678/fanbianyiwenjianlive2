package kotlinx.coroutines;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.CoroutineContext$Key;
import kotlin.coroutines.CoroutineContext.Element;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
public final class CompletableDeferred$DefaultImpls {
    public static <T, R> R fold(CompletableDeferred<T> completableDeferred, R r, @NotNull Function2<? super R, ? super Element, ? extends R> function2) {
        return Deferred$DefaultImpls.fold(completableDeferred, r, function2);
    }

    @Nullable
    public static <T, E extends Element> E get(CompletableDeferred<T> completableDeferred, @NotNull CoroutineContext$Key<E> coroutineContext$Key) {
        return Deferred$DefaultImpls.get(completableDeferred, coroutineContext$Key);
    }

    @NotNull
    public static <T> CoroutineContext minusKey(CompletableDeferred<T> completableDeferred, @NotNull CoroutineContext$Key<?> coroutineContext$Key) {
        return Deferred$DefaultImpls.minusKey(completableDeferred, coroutineContext$Key);
    }

    @NotNull
    public static <T> CoroutineContext plus(CompletableDeferred<T> completableDeferred, @NotNull CoroutineContext coroutineContext) {
        return Deferred$DefaultImpls.plus((Deferred) completableDeferred, coroutineContext);
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
    public static <T> Job plus(CompletableDeferred<T> completableDeferred, @NotNull Job job) {
        return Deferred$DefaultImpls.plus((Deferred) completableDeferred, job);
    }
}
