package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;

final class AbstractTypeAliasDescriptor$isInner$1 extends Lambda implements Function1<UnwrappedType, Boolean> {
    final /* synthetic */ AbstractTypeAliasDescriptor this$0;

    AbstractTypeAliasDescriptor$isInner$1(AbstractTypeAliasDescriptor abstractTypeAliasDescriptor) {
        this.this$0 = abstractTypeAliasDescriptor;
        super(1);
    }

    public final Boolean invoke(UnwrappedType unwrappedType) {
        Intrinsics.checkNotNullExpressionValue(unwrappedType, "type");
        boolean z = false;
        if (!KotlinTypeKt.isError(unwrappedType)) {
            unwrappedType = unwrappedType.getConstructor().getDeclarationDescriptor();
            unwrappedType = (!(unwrappedType instanceof TypeParameterDescriptor) || (Intrinsics.areEqual(((TypeParameterDescriptor) unwrappedType).getContainingDeclaration(), this.this$0) ^ 1) == null) ? null : true;
            if (unwrappedType != null) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }
}
