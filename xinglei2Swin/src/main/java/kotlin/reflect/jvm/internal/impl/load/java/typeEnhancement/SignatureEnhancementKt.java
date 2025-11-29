package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SignatureEnhancementKt {
    @NotNull
    public static final JavaTypeQualifiers createJavaTypeQualifiers(@Nullable NullabilityQualifier nullabilityQualifier, @Nullable MutabilityQualifier mutabilityQualifier, boolean z, boolean z2) {
        if (z2) {
            if (nullabilityQualifier == NullabilityQualifier.NOT_NULL) {
                return new JavaTypeQualifiers(nullabilityQualifier, mutabilityQualifier, true, z);
            }
        }
        return new JavaTypeQualifiers(nullabilityQualifier, mutabilityQualifier, false, z);
    }

    @Nullable
    public static final <T> T select(@NotNull Set<? extends T> set, @NotNull T t, @NotNull T t2, @Nullable T t3, boolean z) {
        Intrinsics.checkNotNullParameter(set, "$this$select");
        Intrinsics.checkNotNullParameter(t, "low");
        Intrinsics.checkNotNullParameter(t2, "high");
        if (z) {
            set = set.contains(t) ? t : set.contains(t2) != null ? t2 : null;
            if (Intrinsics.areEqual((Object) set, (Object) t) != null && Intrinsics.areEqual((Object) t3, (Object) t2) != null) {
                set = null;
            } else if (t3 != null) {
                set = t3;
            }
            return set;
        }
        Iterable iterable;
        if (t3 != null) {
            t = CollectionsKt___CollectionsKt.toSet(SetsKt___SetsKt.plus((Set) set, (Object) t3));
            if (t != null) {
                iterable = t;
            }
        }
        return CollectionsKt___CollectionsKt.singleOrNull(iterable);
    }

    @Nullable
    public static final NullabilityQualifier select(@NotNull Set<? extends NullabilityQualifier> set, @Nullable NullabilityQualifier nullabilityQualifier, boolean z) {
        Intrinsics.checkNotNullParameter(set, "$this$select");
        NullabilityQualifier nullabilityQualifier2 = NullabilityQualifier.FORCE_FLEXIBILITY;
        return nullabilityQualifier == nullabilityQualifier2 ? nullabilityQualifier2 : (NullabilityQualifier) select(set, NullabilityQualifier.NOT_NULL, NullabilityQualifier.NULLABLE, nullabilityQualifier, z);
    }
}
