package kotlinx.coroutines.channels;

import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.s0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AbstractChannel.kt */
/* loaded from: classes2.dex */
public final class s<E> extends f0 implements d0<E> {
    @JvmField
    @Nullable
    public final Throwable r0;

    public s(@Nullable Throwable th) {
        this.r0 = th;
    }

    @Override // kotlinx.coroutines.channels.f0
    public void a(@NotNull s<?> closed) {
        Intrinsics.checkParameterIsNotNull(closed, "closed");
        if (s0.a()) {
            throw new AssertionError();
        }
    }

    @Override // kotlinx.coroutines.channels.d0
    @Nullable
    public Object b(E e, @Nullable Object obj) {
        return b.j;
    }

    @Override // kotlinx.coroutines.channels.d0
    public void c(@NotNull Object token) {
        Intrinsics.checkParameterIsNotNull(token, "token");
        if (s0.a()) {
            if (!(token == b.j)) {
                throw new AssertionError();
            }
        }
    }

    @Override // kotlinx.coroutines.channels.d0
    @NotNull
    public s<E> d() {
        return this;
    }

    @Override // kotlinx.coroutines.channels.f0
    @Nullable
    public Object e(@Nullable Object obj) {
        return b.j;
    }

    @Override // kotlinx.coroutines.channels.f0
    @NotNull
    public s<E> r() {
        return this;
    }

    @NotNull
    public final Throwable s() {
        Throwable th = this.r0;
        return th != null ? th : new ClosedReceiveChannelException(q.f9861a);
    }

    @NotNull
    public final Throwable t() {
        Throwable th = this.r0;
        return th != null ? th : new ClosedSendChannelException(q.f9861a);
    }

    @Override // kotlinx.coroutines.internal.k
    @NotNull
    public String toString() {
        return "Closed[" + this.r0 + ']';
    }

    @Override // kotlinx.coroutines.channels.f0
    public void d(@NotNull Object token) {
        Intrinsics.checkParameterIsNotNull(token, "token");
        if (s0.a()) {
            if (!(token == b.j)) {
                throw new AssertionError();
            }
        }
    }
}
