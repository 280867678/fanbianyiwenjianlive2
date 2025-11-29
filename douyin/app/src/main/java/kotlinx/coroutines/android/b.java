package kotlinx.coroutines.android;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i1;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.y0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: HandlerDispatcher.kt */
/* loaded from: classes2.dex */
public abstract class b extends o2 implements y0 {
    private b() {
    }

    @Override // kotlinx.coroutines.y0
    @Nullable
    public Object a(long j, @NotNull Continuation<? super Unit> continuation) {
        return y0.a.a(this, j, continuation);
    }

    @Override // kotlinx.coroutines.o2
    @NotNull
    public abstract b b0();

    public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public i1 a(long j, @NotNull Runnable block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        return y0.a.a(this, j, block);
    }
}
