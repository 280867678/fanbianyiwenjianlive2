package kotlinx.coroutines.selects;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SelectUnbiased.kt */
/* loaded from: classes2.dex */
public final class h {
    @Nullable
    public static final <R> Object a(@NotNull Function1<? super a<? super R>, Unit> function1, @NotNull Continuation<? super R> continuation) {
        Object coroutine_suspended;
        i iVar = new i(continuation);
        try {
            function1.invoke(iVar);
        } catch (Throwable th) {
            iVar.a(th);
        }
        Object c2 = iVar.c();
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (c2 == coroutine_suspended) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return c2;
    }

    @Nullable
    private static final Object b(@NotNull Function1 function1, @NotNull Continuation continuation) {
        Object coroutine_suspended;
        InlineMarker.mark(0);
        i iVar = new i(continuation);
        try {
            function1.invoke(iVar);
        } catch (Throwable th) {
            iVar.a(th);
        }
        Object c2 = iVar.c();
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (c2 == coroutine_suspended) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        InlineMarker.mark(1);
        return c2;
    }
}
