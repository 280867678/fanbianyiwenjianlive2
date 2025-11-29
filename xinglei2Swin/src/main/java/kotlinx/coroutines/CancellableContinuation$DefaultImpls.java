package kotlinx.coroutines;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
public final class CancellableContinuation$DefaultImpls {
    public static /* synthetic */ Object tryResume$default(CancellableContinuation cancellableContinuation, Object obj, Object obj2, int i, Object obj3) {
        if (obj3 == null) {
            if ((i & 2) != 0) {
                obj2 = null;
            }
            return cancellableContinuation.tryResume(obj, obj2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryResume");
    }

    public static /* synthetic */ boolean cancel$default(CancellableContinuation cancellableContinuation, Throwable th, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                th = null;
            }
            return cancellableContinuation.cancel(th);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
    }
}
