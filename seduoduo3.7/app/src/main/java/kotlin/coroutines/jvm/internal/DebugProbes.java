package kotlin.coroutines.jvm.internal;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: kotlin.coroutines.jvm.internal.DebugProbesKt */
/* loaded from: classes.dex */
public final class DebugProbes {
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: a */
    public static final <T> Continuation<T> m3999a(@NotNull Continuation<? super T> completion) {
        Intrinsics.m3923c(completion, "completion");
        return completion;
    }

    /* renamed from: b */
    public static final void m3998b(@NotNull Continuation<?> frame) {
        Intrinsics.m3923c(frame, "frame");
    }

    /* renamed from: c */
    public static final void m3997c(@NotNull Continuation<?> frame) {
        Intrinsics.m3923c(frame, "frame");
    }
}
