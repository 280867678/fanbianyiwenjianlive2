package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.internal.LowPriorityInOverloadResolution;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.ObsoleteCoroutinesApi;
import kotlinx.coroutines.a;
import kotlinx.coroutines.k2;
import kotlinx.coroutines.selects.d;
import kotlinx.coroutines.selects.e;
import kotlinx.coroutines.t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ChannelCoroutine.kt */
/* loaded from: classes2.dex */
public class n<E> extends a<Unit> implements m<E> {
    @NotNull
    private final m<E> r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(@NotNull CoroutineContext parentContext, @NotNull m<E> _channel, boolean z) {
        super(parentContext, z);
        Intrinsics.checkParameterIsNotNull(parentContext, "parentContext");
        Intrinsics.checkParameterIsNotNull(_channel, "_channel");
        this.r0 = _channel;
    }

    static /* synthetic */ Object a(n nVar, Object obj, Continuation continuation) {
        return nVar.r0.a(obj, continuation);
    }

    static /* synthetic */ Object a(n nVar, Continuation continuation) {
        return nVar.r0.e(continuation);
    }

    static /* synthetic */ Object b(n nVar, Continuation continuation) {
        return nVar.r0.d(continuation);
    }

    static /* synthetic */ Object c(n nVar, Continuation continuation) {
        return nVar.r0.c(continuation);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    public final m<E> A() {
        return this.r0;
    }

    @Override // kotlinx.coroutines.channels.g0
    @Nullable
    public Object a(E e, @NotNull Continuation<? super Unit> continuation) {
        return a(this, e, continuation);
    }

    @Nullable
    public final Object b(E e, @NotNull Continuation<? super Unit> continuation) {
        m<E> mVar = this.r0;
        if (mVar != null) {
            return ((c) mVar).b(e, continuation);
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.channels.AbstractSendChannel<E>");
    }

    @NotNull
    public final m<E> b() {
        return this;
    }

    @Override // kotlinx.coroutines.channels.c0
    @ObsoleteCoroutinesApi
    @Nullable
    @Deprecated(level = DeprecationLevel.WARNING, message = "Deprecated in favor of receiveOrClosed and receiveOrNull extension", replaceWith = @ReplaceWith(expression = "receiveOrNull", imports = {"kotlinx.coroutines.channels.receiveOrNull"}))
    @LowPriorityInOverloadResolution
    public Object c(@NotNull Continuation<? super E> continuation) {
        return c(this, continuation);
    }

    @Override // kotlinx.coroutines.channels.g0
    @ExperimentalCoroutinesApi
    public void c(@NotNull Function1<? super Throwable, Unit> handler) {
        Intrinsics.checkParameterIsNotNull(handler, "handler");
        this.r0.c(handler);
    }

    @Override // kotlinx.coroutines.channels.g0
    public boolean c() {
        return this.r0.c();
    }

    @Override // kotlinx.coroutines.k2, kotlinx.coroutines.d2, kotlinx.coroutines.channels.c0
    public /* synthetic */ void cancel() {
        a((Throwable) null);
    }

    @Override // kotlinx.coroutines.channels.c0
    @InternalCoroutinesApi
    @Nullable
    public Object d(@NotNull Continuation<? super k0<? extends E>> continuation) {
        return b(this, continuation);
    }

    @Override // kotlinx.coroutines.channels.g0
    @NotNull
    public e<E, g0<E>> d() {
        return this.r0.d();
    }

    @Override // kotlinx.coroutines.channels.g0
    public boolean d(@Nullable Throwable th) {
        return this.r0.d(th);
    }

    @Override // kotlinx.coroutines.channels.c0
    @Nullable
    public Object e(@NotNull Continuation<? super E> continuation) {
        return a(this, continuation);
    }

    @Override // kotlinx.coroutines.channels.g0
    public boolean e() {
        return this.r0.e();
    }

    @Override // kotlinx.coroutines.k2
    /* renamed from: f */
    public boolean a(@Nullable Throwable th) {
        CancellationException cancellationException;
        if (th == null || (cancellationException = k2.a(this, th, null, 1, null)) == null) {
            cancellationException = new JobCancellationException(t0.a((Object) this) + " was cancelled", null, this);
        }
        this.r0.a(cancellationException);
        e((Throwable) cancellationException);
        return true;
    }

    @Override // kotlinx.coroutines.channels.c0
    public boolean g() {
        return this.r0.g();
    }

    @Override // kotlinx.coroutines.channels.c0
    @NotNull
    public d<E> h() {
        return this.r0.h();
    }

    @Override // kotlinx.coroutines.channels.c0
    @NotNull
    public d<E> i() {
        return this.r0.i();
    }

    @Override // kotlinx.coroutines.channels.c0
    public boolean isEmpty() {
        return this.r0.isEmpty();
    }

    @Override // kotlinx.coroutines.channels.c0
    @NotNull
    public o<E> iterator() {
        return this.r0.iterator();
    }

    @Override // kotlinx.coroutines.channels.c0
    @NotNull
    public d<k0<E>> k() {
        return this.r0.k();
    }

    @Override // kotlinx.coroutines.channels.g0
    public boolean offer(E e) {
        return this.r0.offer(e);
    }

    @Override // kotlinx.coroutines.channels.c0
    @Nullable
    public E poll() {
        return this.r0.poll();
    }

    @Override // kotlinx.coroutines.k2, kotlinx.coroutines.d2, kotlinx.coroutines.channels.i
    public final void a(@Nullable CancellationException cancellationException) {
        a((Throwable) cancellationException);
    }
}
