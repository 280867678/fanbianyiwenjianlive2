package kotlinx.coroutines.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractCoroutine;
import org.jetbrains.annotations.NotNull;

@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0003\u001a\u00020\u0001H\u0000¨\u0006\u0004"}, m3940d2 = {"tryRecover", "", "Lkotlinx/coroutines/AbstractCoroutine;", "exception", "kotlinx-coroutines-core"}, m3939k = 2, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.internal.x */
/* loaded from: classes2.dex */
public final class Scopes {
    @NotNull
    /* renamed from: a */
    public static final Throwable m2254a(@NotNull AbstractCoroutine<?> tryRecover, @NotNull Throwable exception) {
        Continuation<T> continuation;
        Intrinsics.checkParameterIsNotNull(tryRecover, "$this$tryRecover");
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        if (!(tryRecover instanceof ScopeCoroutine)) {
            tryRecover = null;
        }
        ScopeCoroutine wVar = (ScopeCoroutine) tryRecover;
        return (wVar == null || (continuation = wVar.f36126c) == 0) ? exception : StackTraceRecovery.m2450a(exception, (Continuation<?>) continuation);
    }
}
