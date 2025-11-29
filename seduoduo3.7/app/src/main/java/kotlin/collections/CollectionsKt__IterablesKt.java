package kotlin.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Iterables.kt */
/* loaded from: classes.dex */
public class CollectionsKt__IterablesKt extends CollectionsKt__CollectionsKt {
    @PublishedApi
    /* renamed from: a */
    public static final <T> int m4204a(@NotNull Iterable<? extends T> collectionSizeOrDefault, int i) {
        Intrinsics.m3923c(collectionSizeOrDefault, "$this$collectionSizeOrDefault");
        return collectionSizeOrDefault instanceof Collection ? ((Collection) collectionSizeOrDefault).size() : i;
    }

    /* renamed from: b */
    public static final <T> boolean m4202b(Collection<? extends T> collection) {
        return collection.size() > 2 && (collection instanceof ArrayList);
    }

    @NotNull
    /* renamed from: b */
    public static final <T> Collection<T> m4203b(@NotNull Iterable<? extends T> convertToSetForSetOperation) {
        Intrinsics.m3923c(convertToSetForSetOperation, "$this$convertToSetForSetOperation");
        if (convertToSetForSetOperation instanceof Set) {
            return (Collection) convertToSetForSetOperation;
        }
        if (!(convertToSetForSetOperation instanceof Collection)) {
            return _Collections.m4187e(convertToSetForSetOperation);
        }
        Collection<T> collection = (Collection) convertToSetForSetOperation;
        return m4202b((Collection) collection) ? _Collections.m4187e(convertToSetForSetOperation) : collection;
    }
}
