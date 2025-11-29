package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.u3.a;
import org.jetbrains.annotations.NotNull;

/* compiled from: Builders.common.kt */
/* loaded from: classes2.dex */
final class n2 extends e3 {
    private Function2<? super p0, ? super Continuation<? super Unit>, ? extends Object> r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(@NotNull CoroutineContext parentContext, @NotNull Function2<? super p0, ? super Continuation<? super Unit>, ? extends Object> block) {
        super(parentContext, false);
        Intrinsics.checkParameterIsNotNull(parentContext, "parentContext");
        Intrinsics.checkParameterIsNotNull(block, "block");
        this.r0 = block;
    }

    @Override // kotlinx.coroutines.a
    protected void y() {
        Function2<? super p0, ? super Continuation<? super Unit>, ? extends Object> function2 = this.r0;
        if (function2 != null) {
            this.r0 = null;
            a.a(function2, this, this);
            return;
        }
        throw new IllegalStateException("Already started".toString());
    }
}
