package kotlin.collections;

import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: kotlin.collections.CollectionsKt__MutableCollectionsKt */
/* loaded from: classes.dex */
public class MutableCollections extends MutableCollectionsJVM {
    /* renamed from: d */
    public static final <T> T m4199d(@NotNull List<T> removeLast) {
        Intrinsics.m3923c(removeLast, "$this$removeLast");
        if (!removeLast.isEmpty()) {
            return removeLast.remove(CollectionsKt__CollectionsKt.m4211a((List) removeLast));
        }
        throw new NoSuchElementException("List is empty.");
    }
}
