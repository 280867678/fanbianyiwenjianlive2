package kotlin.collections;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: kotlin.collections.CollectionsKt__CollectionsJVMKt */
/* loaded from: classes.dex */
public class CollectionsJVM {
    @NotNull
    /* renamed from: a */
    public static final <T> List<T> m4215a(T t) {
        List<T> singletonList = Collections.singletonList(t);
        Intrinsics.m3926b(singletonList, "java.util.Collections.singletonList(element)");
        return singletonList;
    }

    @NotNull
    /* renamed from: a */
    public static final <T> List<T> m4216a(@NotNull Iterable<? extends T> shuffled) {
        Intrinsics.m3923c(shuffled, "$this$shuffled");
        List<T> g = _Collections.m4182g(shuffled);
        Collections.shuffle(g);
        return g;
    }

    @NotNull
    /* renamed from: a */
    public static final <T> Object[] m4214a(@NotNull T[] copyToArrayOfAny, boolean z) {
        Intrinsics.m3923c(copyToArrayOfAny, "$this$copyToArrayOfAny");
        if (z && Intrinsics.m3933a(copyToArrayOfAny.getClass(), Object[].class)) {
            return copyToArrayOfAny;
        }
        Object[] copyOf = Arrays.copyOf(copyToArrayOfAny, copyToArrayOfAny.length, Object[].class);
        Intrinsics.m3926b(copyOf, "java.util.Arrays.copyOf(… Array<Any?>::class.java)");
        return copyOf;
    }
}
