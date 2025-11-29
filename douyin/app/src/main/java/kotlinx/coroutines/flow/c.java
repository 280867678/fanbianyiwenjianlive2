package kotlinx.coroutines.flow;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.a0;
import kotlinx.coroutines.channels.c0;
import kotlinx.coroutines.channels.i;
import kotlinx.coroutines.flow.internal.a;
import kotlinx.coroutines.flow.internal.r;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Channels.kt */
/* loaded from: classes2.dex */
public final class c<T> extends a<T> {

    /* renamed from: d  reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f10061d = AtomicIntegerFieldUpdater.newUpdater(c.class, "consumed");

    /* renamed from: c  reason: collision with root package name */
    private final c0<T> f10062c;
    private volatile int consumed;

    public /* synthetic */ c(c0 c0Var, CoroutineContext coroutineContext, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(c0Var, (i2 & 2) != 0 ? EmptyCoroutineContext.INSTANCE : coroutineContext, (i2 & 4) != 0 ? -3 : i);
    }

    private final void c() {
        boolean z = true;
        if (f10061d.getAndSet(this, 1) != 0) {
            z = false;
        }
        if (!z) {
            throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once".toString());
        }
    }

    @Override // kotlinx.coroutines.flow.internal.a
    @NotNull
    protected a<T> a(@NotNull CoroutineContext context, int i) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return new c(this.f10062c, context, i);
    }

    @Override // kotlinx.coroutines.flow.internal.a
    @Nullable
    protected Object a(@NotNull a0<? super T> a0Var, @NotNull Continuation<? super Unit> continuation) {
        return g.a(new r(a0Var), this.f10062c, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c(@NotNull c0<? extends T> channel, @NotNull CoroutineContext context, int i) {
        super(context, i);
        Intrinsics.checkParameterIsNotNull(channel, "channel");
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.f10062c = channel;
        this.consumed = 0;
    }

    @Override // kotlinx.coroutines.flow.internal.a
    @NotNull
    public i<T> a(@NotNull p0 scope, @NotNull CoroutineStart start) {
        Intrinsics.checkParameterIsNotNull(scope, "scope");
        Intrinsics.checkParameterIsNotNull(start, "start");
        c();
        return super.a(scope, start);
    }

    @Override // kotlinx.coroutines.flow.internal.a
    @NotNull
    public c0<T> a(@NotNull p0 scope) {
        Intrinsics.checkParameterIsNotNull(scope, "scope");
        c();
        if (this.f10085b == -3) {
            return this.f10062c;
        }
        return super.a(scope);
    }

    @Override // kotlinx.coroutines.flow.internal.a, kotlinx.coroutines.flow.e
    @Nullable
    public Object a(@NotNull f<? super T> fVar, @NotNull Continuation<? super Unit> continuation) {
        if (this.f10085b != -3) {
            return super.a(fVar, continuation);
        }
        c();
        return g.a(fVar, this.f10062c, continuation);
    }

    @Override // kotlinx.coroutines.flow.internal.a
    @NotNull
    public String a() {
        return "channel=" + this.f10062c + ", ";
    }
}
