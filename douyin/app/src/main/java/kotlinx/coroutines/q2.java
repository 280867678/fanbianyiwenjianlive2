package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlinx.coroutines.d2;
import kotlinx.coroutines.selects.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: NonCancellable.kt */
/* loaded from: classes2.dex */
public final class q2 extends AbstractCoroutineContextElement implements d2 {
    public static final q2 o0 = new q2();

    private q2() {
        super(d2.y);
    }

    @InternalCoroutinesApi
    public static /* synthetic */ void b0() {
    }

    @InternalCoroutinesApi
    public static /* synthetic */ void c0() {
    }

    @InternalCoroutinesApi
    public static /* synthetic */ void d0() {
    }

    @InternalCoroutinesApi
    public static /* synthetic */ void e0() {
    }

    @Override // kotlinx.coroutines.d2
    public boolean Q() {
        return false;
    }

    @Override // kotlinx.coroutines.d2
    @NotNull
    public Sequence<d2> R() {
        Sequence<d2> emptySequence;
        emptySequence = SequencesKt__SequencesKt.emptySequence();
        return emptySequence;
    }

    @Override // kotlinx.coroutines.d2
    @InternalCoroutinesApi
    @NotNull
    public CancellationException T() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // kotlinx.coroutines.d2
    @NotNull
    public c U() {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // kotlinx.coroutines.d2
    @Deprecated(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
    @NotNull
    public d2 a(@NotNull d2 other) {
        Intrinsics.checkParameterIsNotNull(other, "other");
        return d2.a.a((d2) this, other);
    }

    @Override // kotlinx.coroutines.d2, kotlinx.coroutines.channels.i
    @InternalCoroutinesApi
    public void a(@Nullable CancellationException cancellationException) {
    }

    @Override // kotlinx.coroutines.d2, kotlinx.coroutines.channels.i
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public /* synthetic */ boolean a(@Nullable Throwable th) {
        return false;
    }

    @Override // kotlinx.coroutines.d2
    @InternalCoroutinesApi
    @NotNull
    public i1 b(@NotNull Function1<? super Throwable, Unit> handler) {
        Intrinsics.checkParameterIsNotNull(handler, "handler");
        return r2.o0;
    }

    @Override // kotlinx.coroutines.d2, kotlinx.coroutines.channels.c0
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public /* synthetic */ void cancel() {
        a((CancellationException) null);
    }

    @Override // kotlinx.coroutines.d2
    public boolean isActive() {
        return true;
    }

    @Override // kotlinx.coroutines.d2
    public boolean isCancelled() {
        return false;
    }

    @Override // kotlinx.coroutines.d2
    @InternalCoroutinesApi
    public boolean start() {
        return false;
    }

    @NotNull
    public String toString() {
        return "NonCancellable";
    }

    @Override // kotlinx.coroutines.d2
    @InternalCoroutinesApi
    @Nullable
    public Object a(@NotNull Continuation<? super Unit> continuation) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // kotlinx.coroutines.d2
    @InternalCoroutinesApi
    @NotNull
    public i1 a(boolean z, boolean z2, @NotNull Function1<? super Throwable, Unit> handler) {
        Intrinsics.checkParameterIsNotNull(handler, "handler");
        return r2.o0;
    }

    @Override // kotlinx.coroutines.d2
    @InternalCoroutinesApi
    @NotNull
    public t a(@NotNull v child) {
        Intrinsics.checkParameterIsNotNull(child, "child");
        return r2.o0;
    }
}
