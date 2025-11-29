package kotlinx.coroutines;

import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: JobSupport.kt */
/* loaded from: classes2.dex */
public final class w2<T> extends j2<k2> {
    private final o<T> s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public w2(@NotNull k2 job, @NotNull o<? super T> continuation) {
        super(job);
        Intrinsics.checkParameterIsNotNull(job, "job");
        Intrinsics.checkParameterIsNotNull(continuation, "continuation");
        this.s0 = continuation;
    }

    @Override // kotlinx.coroutines.f0
    public void e(@Nullable Throwable th) {
        Object q = ((k2) this.r0).q();
        if (s0.a() && !(!(q instanceof y1))) {
            throw new AssertionError();
        } else if (q instanceof b0) {
            this.s0.a(((b0) q).f9837a, 0);
        } else {
            o<T> oVar = this.s0;
            Object b2 = l2.b(q);
            Result.Companion companion = Result.Companion;
            oVar.resumeWith(Result.m22constructorimpl(b2));
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        e(th);
        return Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.internal.k
    @NotNull
    public String toString() {
        return "ResumeAwaitOnCompletion[" + this.s0 + ']';
    }
}
