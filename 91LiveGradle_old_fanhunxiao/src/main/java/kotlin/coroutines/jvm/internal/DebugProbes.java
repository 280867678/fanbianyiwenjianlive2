package kotlin.coroutines.jvm.internal;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: kotlin.coroutines.jvm.internal.DebugProbesKt */
public final class DebugProbes {
    public static final void probeCoroutineResumed(Continuation<?> continuation) {
        Intrinsics.checkParameterIsNotNull(continuation, "frame");
    }
}
