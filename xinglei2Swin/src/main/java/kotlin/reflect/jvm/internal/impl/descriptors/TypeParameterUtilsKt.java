package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin._Assertions;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TypeParameterUtilsKt {
    @NotNull
    public static final List<TypeParameterDescriptor> computeConstructorTypeParameters(@NotNull ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters) {
        Intrinsics.checkNotNullParameter(classifierDescriptorWithTypeParameters, "$this$computeConstructorTypeParameters");
        Collection declaredTypeParameters = classifierDescriptorWithTypeParameters.getDeclaredTypeParameters();
        String str = "declaredTypeParameters";
        Intrinsics.checkNotNullExpressionValue(declaredTypeParameters, str);
        if (!classifierDescriptorWithTypeParameters.isInner() && !(classifierDescriptorWithTypeParameters.getContainingDeclaration() instanceof CallableDescriptor)) {
            return declaredTypeParameters;
        }
        Object obj;
        Collection toList = SequencesKt.toList(SequencesKt.flatMap(SequencesKt.filter(SequencesKt.takeWhile(DescriptorUtilsKt.getParents(classifierDescriptorWithTypeParameters), TypeParameterUtilsKt$computeConstructorTypeParameters$parametersFromContainingFunctions$1.INSTANCE), TypeParameterUtilsKt$computeConstructorTypeParameters$parametersFromContainingFunctions$2.INSTANCE), TypeParameterUtilsKt$computeConstructorTypeParameters$parametersFromContainingFunctions$3.INSTANCE));
        Iterator it = DescriptorUtilsKt.getParents(classifierDescriptorWithTypeParameters).iterator();
        do {
            Iterable iterable = null;
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
        } while (!(obj instanceof ClassDescriptor));
        ClassDescriptor classDescriptor = (ClassDescriptor) obj;
        if (classDescriptor != null) {
            TypeConstructor typeConstructor = classDescriptor.getTypeConstructor();
            if (typeConstructor != null) {
                iterable = typeConstructor.getParameters();
            }
        }
        if (iterable == null) {
            iterable = CollectionsKt__CollectionsKt.emptyList();
        }
        if (toList.isEmpty() && iterable.isEmpty()) {
            classifierDescriptorWithTypeParameters = classifierDescriptorWithTypeParameters.getDeclaredTypeParameters();
            Intrinsics.checkNotNullExpressionValue(classifierDescriptorWithTypeParameters, str);
            return classifierDescriptorWithTypeParameters;
        }
        Iterable<TypeParameterDescriptor> plus = CollectionsKt___CollectionsKt.plus(toList, iterable);
        Iterable arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(plus, 10));
        for (TypeParameterDescriptor typeParameterDescriptor : plus) {
            Intrinsics.checkNotNullExpressionValue(typeParameterDescriptor, "it");
            arrayList.add(capturedCopyForInnerDeclaration(typeParameterDescriptor, classifierDescriptorWithTypeParameters, declaredTypeParameters.size()));
        }
        return CollectionsKt___CollectionsKt.plus(declaredTypeParameters, arrayList);
    }

    private static final CapturedTypeParameterDescriptor capturedCopyForInnerDeclaration(TypeParameterDescriptor typeParameterDescriptor, DeclarationDescriptor declarationDescriptor, int i) {
        return new CapturedTypeParameterDescriptor(typeParameterDescriptor, declarationDescriptor, i);
    }

    @Nullable
    public static final PossiblyInnerType buildPossiblyInnerType(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "$this$buildPossiblyInnerType");
        ClassifierDescriptor declarationDescriptor = kotlinType.getConstructor().getDeclarationDescriptor();
        if (!(declarationDescriptor instanceof ClassifierDescriptorWithTypeParameters)) {
            declarationDescriptor = null;
        }
        return buildPossiblyInnerType(kotlinType, (ClassifierDescriptorWithTypeParameters) declarationDescriptor, 0);
    }

    private static final PossiblyInnerType buildPossiblyInnerType(KotlinType kotlinType, ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters, int i) {
        PossiblyInnerType possiblyInnerType = null;
        if (classifierDescriptorWithTypeParameters != null) {
            if (!ErrorUtils.isError(classifierDescriptorWithTypeParameters)) {
                int size = classifierDescriptorWithTypeParameters.getDeclaredTypeParameters().size() + i;
                if (classifierDescriptorWithTypeParameters.isInner()) {
                    i = kotlinType.getArguments().subList(i, size);
                    DeclarationDescriptor containingDeclaration = classifierDescriptorWithTypeParameters.getContainingDeclaration();
                    if (containingDeclaration instanceof ClassifierDescriptorWithTypeParameters) {
                        possiblyInnerType = containingDeclaration;
                    }
                    return new PossiblyInnerType(classifierDescriptorWithTypeParameters, i, buildPossiblyInnerType(kotlinType, (ClassifierDescriptorWithTypeParameters) possiblyInnerType, size));
                }
                Object obj;
                if (size != kotlinType.getArguments().size()) {
                    if (!DescriptorUtils.isLocal(classifierDescriptorWithTypeParameters)) {
                        obj = null;
                        if (_Assertions.ENABLED) {
                            if (obj != null) {
                                classifierDescriptorWithTypeParameters = new StringBuilder();
                                classifierDescriptorWithTypeParameters.append(kotlinType.getArguments().size() - size);
                                classifierDescriptorWithTypeParameters.append(" trailing arguments were found in ");
                                classifierDescriptorWithTypeParameters.append(kotlinType);
                                classifierDescriptorWithTypeParameters.append(" type");
                                throw new AssertionError(classifierDescriptorWithTypeParameters.toString());
                            }
                        }
                        return new PossiblyInnerType(classifierDescriptorWithTypeParameters, kotlinType.getArguments().subList(i, kotlinType.getArguments().size()), null);
                    }
                }
                obj = 1;
                if (_Assertions.ENABLED) {
                    if (obj != null) {
                        classifierDescriptorWithTypeParameters = new StringBuilder();
                        classifierDescriptorWithTypeParameters.append(kotlinType.getArguments().size() - size);
                        classifierDescriptorWithTypeParameters.append(" trailing arguments were found in ");
                        classifierDescriptorWithTypeParameters.append(kotlinType);
                        classifierDescriptorWithTypeParameters.append(" type");
                        throw new AssertionError(classifierDescriptorWithTypeParameters.toString());
                    }
                }
                return new PossiblyInnerType(classifierDescriptorWithTypeParameters, kotlinType.getArguments().subList(i, kotlinType.getArguments().size()), null);
            }
        }
        return null;
    }
}
