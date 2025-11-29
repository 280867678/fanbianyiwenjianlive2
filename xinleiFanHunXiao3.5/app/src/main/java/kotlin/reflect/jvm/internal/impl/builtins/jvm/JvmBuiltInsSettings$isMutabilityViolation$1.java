package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.utils.DFS;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes12.dex */
final class JvmBuiltInsSettings$isMutabilityViolation$1<N> implements DFS.Neighbors<CallableMemberDescriptor> {
    public static final JvmBuiltInsSettings$isMutabilityViolation$1 INSTANCE = new JvmBuiltInsSettings$isMutabilityViolation$1();

    JvmBuiltInsSettings$isMutabilityViolation$1() {
    }

    @NotNull
    public final Iterable<CallableMemberDescriptor> getNeighbors(CallableMemberDescriptor it2) {
        Intrinsics.checkNotNullExpressionValue(it2, "it");
        CallableMemberDescriptor original = it2.getOriginal();
        Intrinsics.checkNotNullExpressionValue(original, "it.original");
        return original.getOverriddenDescriptors();
    }
}
