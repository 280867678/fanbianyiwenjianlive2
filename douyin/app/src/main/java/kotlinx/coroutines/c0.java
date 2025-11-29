package kotlinx.coroutines;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CompletedExceptionally.kt */
/* loaded from: classes2.dex */
public final class c0 {
    @Nullable
    public static final <T> Object a(@NotNull Object obj) {
        if (Result.m29isSuccessimpl(obj)) {
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        Throwable th = Result.m25exceptionOrNullimpl(obj);
        if (th == null) {
            Intrinsics.throwNpe();
        }
        return new b0(th, false, 2, null);
    }
}
