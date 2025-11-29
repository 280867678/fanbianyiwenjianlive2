package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CancellableContinuation.kt */
/* loaded from: classes2.dex */
final class v2 extends l {
    private final k o0;

    public v2(@NotNull k node) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        this.o0 = node;
    }

    @Override // kotlinx.coroutines.m
    public void a(@Nullable Throwable th) {
        this.o0.o();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        a(th);
        return Unit.INSTANCE;
    }

    @NotNull
    public String toString() {
        return "RemoveOnCancel[" + this.o0 + ']';
    }
}
