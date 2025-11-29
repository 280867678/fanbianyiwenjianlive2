package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.utils.DFS.Neighbors;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;

final class LazyJavaStaticClassScope$flatMapJavaStaticSupertypesScopes$1<N> implements Neighbors<ClassDescriptor> {
    public static final LazyJavaStaticClassScope$flatMapJavaStaticSupertypesScopes$1 INSTANCE = new LazyJavaStaticClassScope$flatMapJavaStaticSupertypesScopes$1();

    LazyJavaStaticClassScope$flatMapJavaStaticSupertypesScopes$1() {
    }

    @NotNull
    public final Iterable<ClassDescriptor> getNeighbors(ClassDescriptor classDescriptor) {
        Intrinsics.checkNotNullExpressionValue(classDescriptor, "it");
        classDescriptor = classDescriptor.getTypeConstructor();
        Intrinsics.checkNotNullExpressionValue(classDescriptor, "it.typeConstructor");
        classDescriptor = classDescriptor.getSupertypes();
        Intrinsics.checkNotNullExpressionValue(classDescriptor, "it.typeConstructor.supertypes");
        return SequencesKt.asIterable(SequencesKt.mapNotNull(CollectionsKt___CollectionsKt.asSequence(classDescriptor), AnonymousClass1.INSTANCE));
    }
}
