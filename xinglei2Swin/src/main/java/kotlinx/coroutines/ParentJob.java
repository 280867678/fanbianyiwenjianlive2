package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.CoroutineContext$Key;
import kotlin.coroutines.CoroutineContext.Element;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\f\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004H'¨\u0006\u0005"}, d2 = {"Lkotlinx/coroutines/ParentJob;", "Lkotlinx/coroutines/Job;", "getChildJobCancellationCause", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
@Deprecated(level = DeprecationLevel.ERROR, message = "This is internal API and may be removed in the future releases")
@InternalCoroutinesApi
public interface ParentJob extends Job {

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    public static final class DefaultImpls {
        public static <R> R fold(ParentJob parentJob, R r, @NotNull Function2<? super R, ? super Element, ? extends R> function2) {
            return kotlinx.coroutines.Job.DefaultImpls.fold(parentJob, r, function2);
        }

        @Nullable
        public static <E extends Element> E get(ParentJob parentJob, @NotNull CoroutineContext$Key<E> coroutineContext$Key) {
            return kotlinx.coroutines.Job.DefaultImpls.get(parentJob, coroutineContext$Key);
        }

        @NotNull
        public static CoroutineContext minusKey(ParentJob parentJob, @NotNull CoroutineContext$Key<?> coroutineContext$Key) {
            return kotlinx.coroutines.Job.DefaultImpls.minusKey(parentJob, coroutineContext$Key);
        }

        @NotNull
        public static CoroutineContext plus(ParentJob parentJob, @NotNull CoroutineContext coroutineContext) {
            return kotlinx.coroutines.Job.DefaultImpls.plus((Job) parentJob, coroutineContext);
        }

        @NotNull
        @Deprecated(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
        public static Job plus(ParentJob parentJob, @NotNull Job job) {
            return kotlinx.coroutines.Job.DefaultImpls.plus((Job) parentJob, job);
        }
    }

    @NotNull
    @InternalCoroutinesApi
    CancellationException getChildJobCancellationCause();
}
