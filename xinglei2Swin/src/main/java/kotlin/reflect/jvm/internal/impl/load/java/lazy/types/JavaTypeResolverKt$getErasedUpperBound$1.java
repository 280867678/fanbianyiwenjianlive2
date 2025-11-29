package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import org.jetbrains.annotations.NotNull;

final class JavaTypeResolverKt$getErasedUpperBound$1 extends Lambda implements Function0<SimpleType> {
    final /* synthetic */ TypeParameterDescriptor $this_getErasedUpperBound;

    JavaTypeResolverKt$getErasedUpperBound$1(TypeParameterDescriptor typeParameterDescriptor) {
        this.$this_getErasedUpperBound = typeParameterDescriptor;
        super(0);
    }

    @NotNull
    public final SimpleType invoke() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Can't compute erased upper bound of type parameter `");
        stringBuilder.append(this.$this_getErasedUpperBound);
        stringBuilder.append('`');
        SimpleType createErrorType = ErrorUtils.createErrorType(stringBuilder.toString());
        Intrinsics.checkNotNullExpressionValue(createErrorType, "ErrorUtils.createErrorTy… type parameter `$this`\")");
        return createErrorType;
    }
}
