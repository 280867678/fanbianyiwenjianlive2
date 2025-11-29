package kotlin;

import kotlin.LazyKt;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: kotlin.LazyKt__LazyJVMKt */
/* loaded from: classes.dex */
public class LazyJVM {
    @NotNull
    /* renamed from: a */
    public static final <T> Lazy<T> m4423a(@NotNull Functions<? extends T> initializer) {
        Intrinsics.m3923c(initializer, "initializer");
        return new SynchronizedLazyImpl(initializer, null, 2, null);
    }

    @NotNull
    /* renamed from: a */
    public static final <T> Lazy<T> m4424a(@NotNull LazyThreadSafetyMode mode, @NotNull Functions<? extends T> initializer) {
        Intrinsics.m3923c(mode, "mode");
        Intrinsics.m3923c(initializer, "initializer");
        int i = LazyKt.WhenMappings.f40179a[mode.ordinal()];
        if (i == 1) {
            return new SynchronizedLazyImpl(initializer, null, 2, null);
        }
        if (i == 2) {
            return new SafePublicationLazyImpl(initializer);
        }
        if (i == 3) {
            return new UnsafeLazyImpl(initializer);
        }
        throw new NoWhenBranchMatchedException();
    }
}
