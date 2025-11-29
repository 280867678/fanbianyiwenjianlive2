package kotlinx.coroutines.channels;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AbstractChannel.kt */
/* loaded from: classes2.dex */
public final class h0 extends f0 {
    @Nullable
    private final Object r0;
    @JvmField
    @NotNull
    public final n<Unit> s0;

    /* JADX WARN: Multi-variable type inference failed */
    public h0(@Nullable Object obj, @NotNull n<? super Unit> cont) {
        Intrinsics.checkParameterIsNotNull(cont, "cont");
        this.r0 = obj;
        this.s0 = cont;
    }

    @Override // kotlinx.coroutines.channels.f0
    public void a(@NotNull s<?> closed) {
        Intrinsics.checkParameterIsNotNull(closed, "closed");
        n<Unit> nVar = this.s0;
        Throwable t = closed.t();
        Result.Companion companion = Result.Companion;
        nVar.resumeWith(Result.m22constructorimpl(ResultKt.createFailure(t)));
    }

    @Override // kotlinx.coroutines.channels.f0
    public void d(@NotNull Object token) {
        Intrinsics.checkParameterIsNotNull(token, "token");
        this.s0.a(token);
    }

    @Override // kotlinx.coroutines.channels.f0
    @Nullable
    public Object e(@Nullable Object obj) {
        return this.s0.a((n<Unit>) Unit.INSTANCE, obj);
    }

    @Override // kotlinx.coroutines.channels.f0
    @Nullable
    public Object r() {
        return this.r0;
    }

    @Override // kotlinx.coroutines.internal.k
    @NotNull
    public String toString() {
        return "SendElement(" + r() + ')';
    }
}
