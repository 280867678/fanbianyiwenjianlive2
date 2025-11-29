package kotlinx.coroutines;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ThreadPoolDispatcher.kt */
/* loaded from: classes2.dex */
public final class m3 {
    @ObsoleteCoroutinesApi
    @NotNull
    public static final s1 a(@NotNull String name) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        return a(1, name);
    }

    @ObsoleteCoroutinesApi
    @NotNull
    public static final s1 a(int i, @NotNull String name) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        boolean z = true;
        if (i < 1) {
            z = false;
        }
        if (z) {
            return new l3(i, name);
        }
        throw new IllegalArgumentException(("Expected at least one thread, but " + i + " specified").toString());
    }
}
