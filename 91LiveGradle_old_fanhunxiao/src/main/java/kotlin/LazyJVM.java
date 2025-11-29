package kotlin;

import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* renamed from: kotlin.LazyKt__LazyJVMKt */
public class LazyJVM {
    public static <T> Lazy<T> lazy(Functions<? extends T> function0) {
        Intrinsics.checkParameterIsNotNull(function0, "initializer");
        return new SynchronizedLazyImpl(function0, null, 2, null);
    }
}
