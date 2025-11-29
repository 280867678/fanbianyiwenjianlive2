package kotlinx.coroutines;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.CoroutineContext$Key;
import kotlin.coroutines.CoroutineContext.Element;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.Job.DefaultImpls;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
public final class Deferred$DefaultImpls {
    public static <T, R> R fold(Deferred<? extends T> deferred, R r, @NotNull Function2<? super R, ? super Element, ? extends R> function2) {
        return DefaultImpls.fold(deferred, r, function2);
    }

    @Nullable
    public static <T, E extends Element> E get(Deferred<? extends T> deferred, @NotNull CoroutineContext$Key<E> coroutineContext$Key) {
        return DefaultImpls.get(deferred, coroutineContext$Key);
    }

    @NotNull
    public static <T> CoroutineContext minusKey(Deferred<? extends T> deferred, @NotNull CoroutineContext$Key<?> coroutineContext$Key) {
        return DefaultImpls.minusKey(deferred, coroutineContext$Key);
    }

    @NotNull
    public static <T> CoroutineContext plus(Deferred<? extends T> deferred, @NotNull CoroutineContext coroutineContext) {
        return DefaultImpls.plus((Job) deferred, coroutineContext);
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
    public static <T> Job plus(Deferred<? extends T> deferred, @NotNull Job job) {
        return DefaultImpls.plus((Job) deferred, job);
    }
}
