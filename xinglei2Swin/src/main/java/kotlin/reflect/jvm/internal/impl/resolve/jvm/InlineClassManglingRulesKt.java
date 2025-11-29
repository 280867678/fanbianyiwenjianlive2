package kotlin.reflect.jvm.internal.impl.resolve.jvm;

import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;

public final class InlineClassManglingRulesKt {
    public static final boolean shouldHideConstructorDueToInlineClassTypeValueParameters(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics.checkNotNullParameter(callableMemberDescriptor, "descriptor");
        if (!(callableMemberDescriptor instanceof ClassConstructorDescriptor)) {
            callableMemberDescriptor = null;
        }
        ClassConstructorDescriptor classConstructorDescriptor = (ClassConstructorDescriptor) callableMemberDescriptor;
        boolean z = false;
        if (classConstructorDescriptor != null) {
            if (Visibilities.isPrivate(classConstructorDescriptor.getVisibility())) {
                return false;
            }
            ClassDescriptor constructedClass = classConstructorDescriptor.getConstructedClass();
            Intrinsics.checkNotNullExpressionValue(constructedClass, "constructorDescriptor.constructedClass");
            if (constructedClass.isInline() || DescriptorUtils.isSealedClass(classConstructorDescriptor.getConstructedClass())) {
                return false;
            }
            CallableMemberDescriptor<ValueParameterDescriptor> valueParameters = classConstructorDescriptor.getValueParameters();
            Intrinsics.checkNotNullExpressionValue(valueParameters, "constructorDescriptor.valueParameters");
            if (!(valueParameters instanceof Collection) || !valueParameters.isEmpty()) {
                for (ValueParameterDescriptor valueParameterDescriptor : valueParameters) {
                    Intrinsics.checkNotNullExpressionValue(valueParameterDescriptor, "it");
                    KotlinType type = valueParameterDescriptor.getType();
                    Intrinsics.checkNotNullExpressionValue(type, "it.type");
                    if (requiresFunctionNameManglingInParameterTypes(type)) {
                        z = true;
                        break;
                    }
                }
            }
        }
        return z;
    }

    public static final boolean isInlineClassThatRequiresMangling(@NotNull DeclarationDescriptor declarationDescriptor) {
        Intrinsics.checkNotNullParameter(declarationDescriptor, "$this$isInlineClassThatRequiresMangling");
        return (InlineClassesUtilsKt.isInlineClass(declarationDescriptor) && isDontMangleClass((ClassDescriptor) declarationDescriptor) == null) ? true : null;
    }

    public static final boolean isInlineClassThatRequiresMangling(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "$this$isInlineClassThatRequiresMangling");
        DeclarationDescriptor declarationDescriptor = kotlinType.getConstructor().getDeclarationDescriptor();
        return declarationDescriptor != null && isInlineClassThatRequiresMangling(declarationDescriptor) == 1;
    }

    private static final boolean requiresFunctionNameManglingInParameterTypes(KotlinType kotlinType) {
        if (!isInlineClassThatRequiresMangling(kotlinType)) {
            if (isTypeParameterWithUpperBoundThatRequiresMangling(kotlinType) == null) {
                return null;
            }
        }
        return true;
    }

    private static final boolean isDontMangleClass(ClassDescriptor classDescriptor) {
        return Intrinsics.areEqual(DescriptorUtilsKt.getFqNameSafe(classDescriptor), DescriptorUtils.RESULT_FQ_NAME);
    }

    private static final boolean isTypeParameterWithUpperBoundThatRequiresMangling(KotlinType kotlinType) {
        kotlinType = kotlinType.getConstructor().getDeclarationDescriptor();
        if (!(kotlinType instanceof TypeParameterDescriptor)) {
            kotlinType = null;
        }
        TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) kotlinType;
        return typeParameterDescriptor != null ? requiresFunctionNameManglingInParameterTypes(TypeUtilsKt.getRepresentativeUpperBound(typeParameterDescriptor)) : null;
    }
}
