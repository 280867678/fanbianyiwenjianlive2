package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.NotNull;

final class DeserializedPackageFragmentImpl$classDataFinder$1 extends Lambda implements Function1<ClassId, SourceElement> {
    final /* synthetic */ DeserializedPackageFragmentImpl this$0;

    DeserializedPackageFragmentImpl$classDataFinder$1(DeserializedPackageFragmentImpl deserializedPackageFragmentImpl) {
        this.this$0 = deserializedPackageFragmentImpl;
        super(1);
    }

    @NotNull
    public final SourceElement invoke(@NotNull ClassId classId) {
        Intrinsics.checkNotNullParameter(classId, "it");
        classId = DeserializedPackageFragmentImpl.access$getContainerSource$p(this.this$0);
        if (classId != null) {
            return classId;
        }
        classId = SourceElement.NO_SOURCE;
        Intrinsics.checkNotNullExpressionValue(classId, "SourceElement.NO_SOURCE");
        return classId;
    }
}
