package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CancellableContinuation.kt */
/* loaded from: classes2.dex */
final class j1 extends l {
    private final i1 o0;

    public j1(@NotNull i1 handle) {
        Intrinsics.checkParameterIsNotNull(handle, "handle");
        this.o0 = handle;
    }

    @Override // kotlinx.coroutines.m
    public void a(@Nullable Throwable th) {
        this.o0.b();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        a(th);
        return Unit.INSTANCE;
    }

    @NotNull
    public String toString() {
        return "DisposeOnCancel[" + this.o0 + ']';
    }
}
