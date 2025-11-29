package kotlinx.coroutines;

import java.util.concurrent.Future;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Future.kt */
/* loaded from: classes2.dex */
final class j extends l {
    private final Future<?> o0;

    public j(@NotNull Future<?> future) {
        Intrinsics.checkParameterIsNotNull(future, "future");
        this.o0 = future;
    }

    @Override // kotlinx.coroutines.m
    public void a(@Nullable Throwable th) {
        this.o0.cancel(false);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        a(th);
        return Unit.INSTANCE;
    }

    @NotNull
    public String toString() {
        return "CancelFutureOnCancel[" + this.o0 + ']';
    }
}
