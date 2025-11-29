package kotlinx.coroutines.intrinsics;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.Result.Companion;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.CompletedExceptionally;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.JobSupportKt;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.internal.ScopeCoroutine;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.internal.ThreadContextKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a9\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00042\u001a\u0010\u0005\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\b\u001a>\u0010\b\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0000ø\u0001\u0000¢\u0006\u0002\u0010\t\u001aR\u0010\b\u001a\u00020\u0001\"\u0004\b\u0000\u0010\n\"\u0004\b\u0001\u0010\u0002*\u001e\b\u0001\u0012\u0004\u0012\u0002H\n\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b2\u0006\u0010\f\u001a\u0002H\n2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0000ø\u0001\u0000¢\u0006\u0002\u0010\r\u001a>\u0010\u000e\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0000ø\u0001\u0000¢\u0006\u0002\u0010\t\u001aR\u0010\u000e\u001a\u00020\u0001\"\u0004\b\u0000\u0010\n\"\u0004\b\u0001\u0010\u0002*\u001e\b\u0001\u0012\u0004\u0012\u0002H\n\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b2\u0006\u0010\f\u001a\u0002H\n2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0000ø\u0001\u0000¢\u0006\u0002\u0010\r\u001aY\u0010\u000f\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\n*\b\u0012\u0004\u0012\u0002H\u00020\u00102\u0006\u0010\f\u001a\u0002H\n2'\u0010\u0005\u001a#\b\u0001\u0012\u0004\u0012\u0002H\n\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b¢\u0006\u0002\b\u0011H\u0000ø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001aY\u0010\u0013\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\n*\b\u0012\u0004\u0012\u0002H\u00020\u00102\u0006\u0010\f\u001a\u0002H\n2'\u0010\u0005\u001a#\b\u0001\u0012\u0004\u0012\u0002H\n\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b¢\u0006\u0002\b\u0011H\u0000ø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a?\u0010\u0014\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00102\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00062\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0019H\b\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, d2 = {"startDirect", "", "T", "completion", "Lkotlin/coroutines/Continuation;", "block", "Lkotlin/Function1;", "", "startCoroutineUndispatched", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V", "R", "Lkotlin/Function2;", "receiver", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V", "startCoroutineUnintercepted", "startUndispatchedOrReturn", "Lkotlinx/coroutines/internal/ScopeCoroutine;", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/internal/ScopeCoroutine;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "startUndispatchedOrReturnIgnoreTimeout", "undispatchedResult", "shouldThrow", "", "", "startBlock", "Lkotlin/Function0;", "kotlinx-coroutines-core"}, k = 2, mv = {1, 1, 16})
public final class UndispatchedKt {
    @Nullable
    public static final <T, R> Object startUndispatchedOrReturn(@NotNull ScopeCoroutine<? super T> scopeCoroutine, R r, @NotNull Function2<? super R, ? super Continuation<? super T>, ? extends Object> function2) {
        scopeCoroutine.initParentJob$kotlinx_coroutines_core();
        if (function2 != null) {
            try {
                r = ((Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2)).invoke(r, scopeCoroutine);
            } catch (R r2) {
                r2 = new CompletedExceptionally(r2, false, 2, null);
            }
            if (r2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            }
            r2 = scopeCoroutine.makeCompletingOnce$kotlinx_coroutines_core(r2);
            if (r2 == JobSupportKt.COMPLETING_WAITING_CHILDREN) {
                return IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            }
            if ((r2 instanceof CompletedExceptionally) == null) {
                return JobSupportKt.unboxState(r2);
            }
            r2 = ((CompletedExceptionally) r2).cause;
            scopeCoroutine = scopeCoroutine.uCont;
            if (DebugKt.getRECOVER_STACK_TRACES() != null) {
                if ((scopeCoroutine instanceof CoroutineStackFrame) != null) {
                    r2 = StackTraceRecoveryKt.recoverFromStackFrame(r2, scopeCoroutine);
                }
            }
            throw r2;
        }
        throw new TypeCastException("null cannot be cast to non-null type (R, kotlin.coroutines.Continuation<T>) -> kotlin.Any?");
    }

    @Nullable
    public static final <T, R> Object startUndispatchedOrReturnIgnoreTimeout(@NotNull ScopeCoroutine<? super T> scopeCoroutine, R r, @NotNull Function2<? super R, ? super Continuation<? super T>, ? extends Object> function2) {
        scopeCoroutine.initParentJob$kotlinx_coroutines_core();
        boolean z = false;
        if (function2 != null) {
            try {
                r = ((Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2)).invoke(r, scopeCoroutine);
            } catch (R r2) {
                r2 = new CompletedExceptionally(r2, false, 2, null);
            }
            if (r2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            }
            function2 = scopeCoroutine.makeCompletingOnce$kotlinx_coroutines_core(r2);
            if (function2 == JobSupportKt.COMPLETING_WAITING_CHILDREN) {
                return IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            }
            if (!(function2 instanceof CompletedExceptionally)) {
                return JobSupportKt.unboxState(function2);
            }
            CompletedExceptionally completedExceptionally = (CompletedExceptionally) function2;
            Throwable th = completedExceptionally.cause;
            if (!((th instanceof TimeoutCancellationException) && ((TimeoutCancellationException) th).coroutine == scopeCoroutine)) {
                z = true;
            }
            if (z) {
                r2 = completedExceptionally.cause;
                scopeCoroutine = scopeCoroutine.uCont;
                if (DebugKt.getRECOVER_STACK_TRACES() != null) {
                    if ((scopeCoroutine instanceof CoroutineStackFrame) != null) {
                        r2 = StackTraceRecoveryKt.recoverFromStackFrame(r2, scopeCoroutine);
                    }
                }
                throw r2;
            } else if ((r2 instanceof CompletedExceptionally) == null) {
                return r2;
            } else {
                r2 = ((CompletedExceptionally) r2).cause;
                scopeCoroutine = scopeCoroutine.uCont;
                if (DebugKt.getRECOVER_STACK_TRACES() != null) {
                    if ((scopeCoroutine instanceof CoroutineStackFrame) != null) {
                        r2 = StackTraceRecoveryKt.recoverFromStackFrame(r2, scopeCoroutine);
                    }
                }
                throw r2;
            }
        }
        throw new TypeCastException("null cannot be cast to non-null type (R, kotlin.coroutines.Continuation<T>) -> kotlin.Any?");
    }

    private static final <T> Object undispatchedResult(@NotNull ScopeCoroutine<? super T> scopeCoroutine, Function1<? super Throwable, Boolean> function1, Function0<? extends Object> function0) {
        try {
            function0 = function0.invoke();
        } catch (Function0<? extends Object> function02) {
            function02 = new CompletedExceptionally(function02, false, 2, null);
        }
        if (function02 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        Symbol makeCompletingOnce$kotlinx_coroutines_core = scopeCoroutine.makeCompletingOnce$kotlinx_coroutines_core(function02);
        if (makeCompletingOnce$kotlinx_coroutines_core == JobSupportKt.COMPLETING_WAITING_CHILDREN) {
            return IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        if (makeCompletingOnce$kotlinx_coroutines_core instanceof CompletedExceptionally) {
            CompletedExceptionally completedExceptionally = (CompletedExceptionally) makeCompletingOnce$kotlinx_coroutines_core;
            if (((Boolean) function1.invoke(completedExceptionally.cause)).booleanValue() != null) {
                function1 = completedExceptionally.cause;
                scopeCoroutine = scopeCoroutine.uCont;
                if (DebugKt.getRECOVER_STACK_TRACES() != null) {
                    if ((scopeCoroutine instanceof CoroutineStackFrame) != null) {
                        function1 = StackTraceRecoveryKt.recoverFromStackFrame(function1, scopeCoroutine);
                    }
                }
                throw function1;
            } else if ((function02 instanceof CompletedExceptionally) != null) {
                function1 = ((CompletedExceptionally) function02).cause;
                scopeCoroutine = scopeCoroutine.uCont;
                if (DebugKt.getRECOVER_STACK_TRACES() != null) {
                    if ((scopeCoroutine instanceof CoroutineStackFrame) != null) {
                        function1 = StackTraceRecoveryKt.recoverFromStackFrame(function1, scopeCoroutine);
                    }
                }
                throw function1;
            }
        }
        function02 = JobSupportKt.unboxState(makeCompletingOnce$kotlinx_coroutines_core);
        return function02;
    }

    public static final <T> void startCoroutineUnintercepted(@NotNull Function1<? super Continuation<? super T>, ? extends Object> function1, @NotNull Continuation<? super T> continuation) {
        continuation = DebugProbesKt.probeCoroutineCreated(continuation);
        if (function1 != null) {
            try {
                function1 = ((Function1) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function1, 1)).invoke(continuation);
                if (function1 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    Companion companion = Result.Companion;
                    continuation.resumeWith(Result.constructor-impl(function1));
                    return;
                }
                return;
            } catch (Function1<? super Continuation<? super T>, ? extends Object> function12) {
                companion = Result.Companion;
                continuation.resumeWith(Result.constructor-impl(ResultKt.createFailure(function12)));
                return;
            }
        }
        throw new TypeCastException("null cannot be cast to non-null type (kotlin.coroutines.Continuation<T>) -> kotlin.Any?");
    }

    public static final <R, T> void startCoroutineUnintercepted(@NotNull Function2<? super R, ? super Continuation<? super T>, ? extends Object> function2, R r, @NotNull Continuation<? super T> continuation) {
        continuation = DebugProbesKt.probeCoroutineCreated(continuation);
        if (function2 != null) {
            try {
                R invoke = ((Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2)).invoke(r, continuation);
                if (invoke != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    r = Result.Companion;
                    continuation.resumeWith(Result.constructor-impl(invoke));
                    return;
                }
                return;
            } catch (Function2<? super R, ? super Continuation<? super T>, ? extends Object> function22) {
                r = Result.Companion;
                continuation.resumeWith(Result.constructor-impl(ResultKt.createFailure(function22)));
                return;
            }
        }
        throw new TypeCastException("null cannot be cast to non-null type (R, kotlin.coroutines.Continuation<T>) -> kotlin.Any?");
    }

    public static final <T> void startCoroutineUndispatched(@NotNull Function1<? super Continuation<? super T>, ? extends Object> function1, @NotNull Continuation<? super T> continuation) {
        Continuation probeCoroutineCreated = DebugProbesKt.probeCoroutineCreated(continuation);
        Object updateThreadContext;
        try {
            continuation = continuation.getContext();
            updateThreadContext = ThreadContextKt.updateThreadContext(continuation, null);
            if (function1 != null) {
                function1 = ((Function1) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function1, 1)).invoke(probeCoroutineCreated);
                ThreadContextKt.restoreThreadContext(continuation, updateThreadContext);
                if (function1 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    continuation = Result.Companion;
                    probeCoroutineCreated.resumeWith(Result.constructor-impl(function1));
                    return;
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type (kotlin.coroutines.Continuation<T>) -> kotlin.Any?");
        } catch (Function1<? super Continuation<? super T>, ? extends Object> function12) {
            continuation = Result.Companion;
            probeCoroutineCreated.resumeWith(Result.constructor-impl(ResultKt.createFailure(function12)));
        }
    }

    public static final <R, T> void startCoroutineUndispatched(@NotNull Function2<? super R, ? super Continuation<? super T>, ? extends Object> function2, R r, @NotNull Continuation<? super T> continuation) {
        Object updateThreadContext;
        Continuation probeCoroutineCreated = DebugProbesKt.probeCoroutineCreated(continuation);
        try {
            continuation = continuation.getContext();
            updateThreadContext = ThreadContextKt.updateThreadContext(continuation, null);
            if (function2 != null) {
                R invoke = ((Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2)).invoke(r, probeCoroutineCreated);
                ThreadContextKt.restoreThreadContext(continuation, updateThreadContext);
                if (invoke != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    r = Result.Companion;
                    probeCoroutineCreated.resumeWith(Result.constructor-impl(invoke));
                    return;
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type (R, kotlin.coroutines.Continuation<T>) -> kotlin.Any?");
        } catch (Function2<? super R, ? super Continuation<? super T>, ? extends Object> function22) {
            r = Result.Companion;
            probeCoroutineCreated.resumeWith(Result.constructor-impl(ResultKt.createFailure(function22)));
        }
    }

    private static final <T> void startDirect(Continuation<? super T> continuation, Function1<? super Continuation<? super T>, ? extends Object> function1) {
        continuation = DebugProbesKt.probeCoroutineCreated(continuation);
        Companion companion;
        try {
            function1 = function1.invoke(continuation);
            if (function1 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                companion = Result.Companion;
                continuation.resumeWith(Result.constructor-impl(function1));
            }
        } catch (Function1<? super Continuation<? super T>, ? extends Object> function12) {
            companion = Result.Companion;
            continuation.resumeWith(Result.constructor-impl(ResultKt.createFailure(function12)));
        }
    }
}
