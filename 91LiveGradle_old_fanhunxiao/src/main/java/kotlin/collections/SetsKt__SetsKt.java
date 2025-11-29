package kotlin.collections;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* compiled from: Sets.kt */
public class SetsKt__SetsKt extends SetsJVM {
    public static final <T> Set<T> emptySet() {
        return Sets.INSTANCE;
    }

    public static <T> Set<T> setOf(T... tArr) {
        Intrinsics.checkParameterIsNotNull(tArr, "elements");
        return tArr.length > 0 ? _Arrays.toSet(tArr) : emptySet();
    }
}
