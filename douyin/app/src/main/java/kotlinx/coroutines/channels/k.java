package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.a;
import kotlinx.coroutines.channels.g0;
import kotlinx.coroutines.k2;
import kotlinx.coroutines.m0;
import kotlinx.coroutines.selects.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Broadcast.kt */
/* loaded from: classes2.dex */
public class k<E> extends a<Unit> implements a0<E>, i<E> {
    @NotNull
    private final i<E> r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(@NotNull CoroutineContext parentContext, @NotNull i<E> _channel, boolean z) {
        super(parentContext, z);
        Intrinsics.checkParameterIsNotNull(parentContext, "parentContext");
        Intrinsics.checkParameterIsNotNull(_channel, "_channel");
        this.r0 = _channel;
    }

    static /* synthetic */ Object a(k kVar, Object obj, Continuation continuation) {
        return kVar.r0.a(obj, continuation);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    public final i<E> A() {
        return this.r0;
    }

    @Override // kotlinx.coroutines.channels.g0
    @Nullable
    public Object a(E e, @NotNull Continuation<? super Unit> continuation) {
        return a(this, e, continuation);
    }

    @Override // kotlinx.coroutines.channels.a0
    @NotNull
    public g0<E> b() {
        return this;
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

    @Override // kotlinx.coroutines.channels.g0
    @NotNull
    public e<E, g0<E>> d() {
        return this.r0.d();
    }

    @Override // kotlinx.coroutines.channels.g0
    public boolean d(@Nullable Throwable th) {
        return this.r0.d(th);
    }

    @Override // kotlinx.coroutines.channels.g0
    public boolean e() {
        return this.r0.e();
    }

    @Override // kotlinx.coroutines.a, kotlinx.coroutines.k2, kotlinx.coroutines.d2
    public boolean isActive() {
        return super.isActive();
    }

    @Override // kotlinx.coroutines.channels.i
    @NotNull
    public c0<E> j() {
        return this.r0.j();
    }

    @Override // kotlinx.coroutines.channels.g0
    public boolean offer(E e) {
        return this.r0.offer(e);
    }

    @Override // kotlinx.coroutines.k2, kotlinx.coroutines.d2, kotlinx.coroutines.channels.i
    public final void a(@Nullable CancellationException cancellationException) {
        a((Throwable) cancellationException);
    }

    @Override // kotlinx.coroutines.k2
    /* renamed from: f */
    public boolean a(@Nullable Throwable th) {
        i<E> iVar = this.r0;
        CancellationException cancellationException = null;
        if (th != null) {
            cancellationException = k2.a(this, th, null, 1, null);
        }
        iVar.a(cancellationException);
        e(th);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void f(@NotNull Unit value) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        g0.a.a(this.r0, null, 1, null);
    }

    @Override // kotlinx.coroutines.a
    protected void a(@NotNull Throwable cause, boolean z) {
        Intrinsics.checkParameterIsNotNull(cause, "cause");
        if (!this.r0.d(cause) && !z) {
            m0.a(getContext(), cause);
        }
    }
}
