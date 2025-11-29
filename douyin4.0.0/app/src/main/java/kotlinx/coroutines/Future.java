package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00022\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004\u001a\u0018\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0007¨\u0006\b"}, m3940d2 = {"cancelFutureOnCancellation", "", "Lkotlinx/coroutines/CancellableContinuation;", "future", "Ljava/util/concurrent/Future;", "cancelFutureOnCompletion", "Lkotlinx/coroutines/DisposableHandle;", "Lkotlinx/coroutines/Job;", "kotlinx-coroutines-core"}, m3939k = 5, m3938mv = {1, 1, 15}, m3935xs = "kotlinx/coroutines/JobKt")
/* renamed from: kotlinx.coroutines.ch */
/* loaded from: classes2.dex */
public final /* synthetic */ class Future {
    @InternalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final DisposableHandle m3649a(@NotNull Job cancelFutureOnCompletion, @NotNull java.util.concurrent.Future<?> future) {
        Intrinsics.checkParameterIsNotNull(cancelFutureOnCompletion, "$this$cancelFutureOnCompletion");
        Intrinsics.checkParameterIsNotNull(future, "future");
        return cancelFutureOnCompletion.mo2999a_(new CancelFutureOnCompletion(cancelFutureOnCompletion, future));
    }

    /* renamed from: a */
    public static final void m3648a(@NotNull CancellableContinuation<?> cancelFutureOnCancellation, @NotNull java.util.concurrent.Future<?> future) {
        Intrinsics.checkParameterIsNotNull(cancelFutureOnCancellation, "$this$cancelFutureOnCancellation");
        Intrinsics.checkParameterIsNotNull(future, "future");
        cancelFutureOnCancellation.mo2229a((Function1<? super Throwable, Unit>) new CancelFutureOnCancel(future));
    }
}
