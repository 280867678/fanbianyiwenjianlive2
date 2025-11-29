package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor.Capability;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;

public final class KotlinTypeRefinerKt {
    @NotNull
    private static final Capability<Ref<KotlinTypeRefiner>> REFINER_CAPABILITY = new Capability("KotlinTypeRefiner");

    @NotNull
    public static final Capability<Ref<KotlinTypeRefiner>> getREFINER_CAPABILITY() {
        return REFINER_CAPABILITY;
    }

    @NotNull
    public static final List<KotlinType> refineTypes(@NotNull KotlinTypeRefiner kotlinTypeRefiner, @NotNull Iterable<? extends KotlinType> iterable) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "$this$refineTypes");
        Intrinsics.checkNotNullParameter(iterable, "types");
        Object arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        for (KotlinType refineType : iterable) {
            arrayList.add(kotlinTypeRefiner.refineType(refineType));
        }
        return arrayList;
    }
}
