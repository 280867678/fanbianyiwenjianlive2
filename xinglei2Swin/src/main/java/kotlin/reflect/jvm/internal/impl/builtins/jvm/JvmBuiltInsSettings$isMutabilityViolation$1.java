package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.utils.DFS.Neighbors;
import org.jetbrains.annotations.NotNull;

final class JvmBuiltInsSettings$isMutabilityViolation$1<N> implements Neighbors<CallableMemberDescriptor> {
    public static final JvmBuiltInsSettings$isMutabilityViolation$1 INSTANCE = new JvmBuiltInsSettings$isMutabilityViolation$1();

    JvmBuiltInsSettings$isMutabilityViolation$1() {
    }

    @NotNull
    public final Iterable<CallableMemberDescriptor> getNeighbors(CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics.checkNotNullExpressionValue(callableMemberDescriptor, "it");
        callableMemberDescriptor = callableMemberDescriptor.getOriginal();
        Intrinsics.checkNotNullExpressionValue(callableMemberDescriptor, "it.original");
        return callableMemberDescriptor.getOverriddenDescriptors();
    }
}
