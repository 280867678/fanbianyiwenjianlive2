package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.selects.e;
import kotlinx.coroutines.selects.f;
import kotlinx.coroutines.u3.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Actor.kt */
/* loaded from: classes2.dex */
final class v<E> extends d<E> implements e<E, g0<? super E>> {
    private final Function2<f<E>, Continuation<? super Unit>, Object> s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public v(@NotNull CoroutineContext parentContext, @NotNull m<E> channel, @NotNull Function2<? super f<E>, ? super Continuation<? super Unit>, ? extends Object> block) {
        super(parentContext, channel, false);
        Intrinsics.checkParameterIsNotNull(parentContext, "parentContext");
        Intrinsics.checkParameterIsNotNull(channel, "channel");
        Intrinsics.checkParameterIsNotNull(block, "block");
        this.s0 = block;
    }

    @Override // kotlinx.coroutines.channels.n, kotlinx.coroutines.channels.g0
    @Nullable
    public Object a(E e, @NotNull Continuation<? super Unit> continuation) {
        start();
        return super.a((v<E>) e, continuation);
    }

    @Override // kotlinx.coroutines.channels.n, kotlinx.coroutines.channels.g0
    @NotNull
    public e<E, g0<E>> d() {
        return this;
    }

    @Override // kotlinx.coroutines.channels.n, kotlinx.coroutines.channels.g0
    public boolean d(@Nullable Throwable th) {
        start();
        return super.d(th);
    }

    @Override // kotlinx.coroutines.channels.n, kotlinx.coroutines.channels.g0
    public boolean offer(E e) {
        start();
        return super.offer(e);
    }

    @Override // kotlinx.coroutines.a
    protected void y() {
        a.a(this.s0, this, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.selects.e
    public <R> void a(@NotNull f<? super R> select, E e, @NotNull Function2<? super g0<? super E>, ? super Continuation<? super R>, ? extends Object> block) {
        Intrinsics.checkParameterIsNotNull(select, "select");
        Intrinsics.checkParameterIsNotNull(block, "block");
        start();
        super.d().a(select, e, block);
    }
}
