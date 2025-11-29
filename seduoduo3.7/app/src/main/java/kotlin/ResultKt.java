package kotlin;

import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Result.kt */
/* loaded from: classes.dex */
public final class ResultKt {
    @PublishedApi
    @NotNull
    /* renamed from: a */
    public static final Object m4411a(@NotNull Throwable exception) {
        Intrinsics.m3923c(exception, "exception");
        return new Result.Failure(exception);
    }

    @PublishedApi
    /* renamed from: a */
    public static final void m4412a(@NotNull Object obj) {
        if (obj instanceof Result.Failure) {
            throw ((Result.Failure) obj).f40191a;
        }
    }
}
