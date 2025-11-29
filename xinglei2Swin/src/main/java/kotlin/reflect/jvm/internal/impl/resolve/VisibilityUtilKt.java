package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import kotlin._Assertions;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import org.jetbrains.annotations.NotNull;

public final class VisibilityUtilKt {
    @NotNull
    public static final CallableMemberDescriptor findMemberWithMaxVisibility(@NotNull Collection<? extends CallableMemberDescriptor> collection) {
        Intrinsics.checkNotNullParameter(collection, "descriptors");
        int isEmpty = collection.isEmpty() ^ 1;
        if (_Assertions.ENABLED) {
            if (isEmpty == 0) {
                throw new AssertionError("Assertion failed");
            }
        }
        Object obj = null;
        for (CallableMemberDescriptor callableMemberDescriptor : collection) {
            if (obj != null) {
                Integer compare = Visibilities.compare(obj.getVisibility(), callableMemberDescriptor.getVisibility());
                if (compare != null) {
                    if (compare.intValue() >= 0) {
                    }
                }
            }
            obj = callableMemberDescriptor;
        }
        Intrinsics.checkNotNull(obj);
        return obj;
    }
}
