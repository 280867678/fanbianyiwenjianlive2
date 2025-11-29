package kotlin.reflect.jvm.internal.impl.utils;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class ExceptionUtilsKt {
    @NotNull
    public static final RuntimeException rethrow(@NotNull Throwable th) {
        Intrinsics.checkNotNullParameter(th, "e");
        throw th;
    }

    public static final boolean isProcessCanceledException(@NotNull Throwable th) {
        Intrinsics.checkNotNullParameter(th, "$this$isProcessCanceledException");
        th = th.getClass();
        while (!Intrinsics.areEqual(th.getCanonicalName(), (Object) "com.intellij.openapi.progress.ProcessCanceledException")) {
            th = th.getSuperclass();
            if (th == null) {
                return null;
            }
        }
        return true;
    }
}
