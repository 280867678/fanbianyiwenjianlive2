package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Exceptions.kt */
/* loaded from: classes2.dex */
public final class r1 {
    @NotNull
    public static final CancellationException a(@Nullable String str, @Nullable Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    public static final void a(@NotNull Throwable addSuppressedThrowable, @NotNull Throwable other) {
        Intrinsics.checkParameterIsNotNull(addSuppressedThrowable, "$this$addSuppressedThrowable");
        Intrinsics.checkParameterIsNotNull(other, "other");
        ExceptionsKt__ExceptionsKt.addSuppressed(addSuppressedThrowable, other);
    }
}
