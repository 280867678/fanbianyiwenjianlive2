package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext$Key;
import kotlinx.coroutines.CoroutineExceptionHandler.Key;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/coroutines/Job$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lkotlinx/coroutines/Job;", "()V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
public final class Job$Key implements CoroutineContext$Key<Job> {
    static final /* synthetic */ Job$Key $$INSTANCE = new Job$Key();

    static {
        Key key = CoroutineExceptionHandler.Key;
    }

    private Job$Key() {
    }
}
