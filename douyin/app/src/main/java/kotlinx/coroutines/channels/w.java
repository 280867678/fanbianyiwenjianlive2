package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.u3.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Broadcast.kt */
/* loaded from: classes2.dex */
public final class w<E> extends k<E> {
    private Function2<? super a0<? super E>, ? super Continuation<? super Unit>, ? extends Object> s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(@NotNull CoroutineContext parentContext, @NotNull i<E> channel, @NotNull Function2<? super a0<? super E>, ? super Continuation<? super Unit>, ? extends Object> block) {
        super(parentContext, channel, false);
        Intrinsics.checkParameterIsNotNull(parentContext, "parentContext");
        Intrinsics.checkParameterIsNotNull(channel, "channel");
        Intrinsics.checkParameterIsNotNull(block, "block");
        this.s0 = block;
    }

    @Override // kotlinx.coroutines.channels.k, kotlinx.coroutines.channels.i
    @NotNull
    public c0<E> j() {
        c0<E> j = A().j();
        start();
        return j;
    }

    @Override // kotlinx.coroutines.a
    protected void y() {
        Function2<? super a0<? super E>, ? super Continuation<? super Unit>, ? extends Object> function2 = this.s0;
        if (function2 != null) {
            this.s0 = null;
            a.a(function2, this, this);
            return;
        }
        throw new IllegalStateException("Already started".toString());
    }
}
