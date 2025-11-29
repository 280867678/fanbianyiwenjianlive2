package kotlin.reflect.jvm.internal.impl.types.typeUtil;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin._Assertions;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedType;
import kotlin.reflect.jvm.internal.impl.types.checker.NewTypeVariableConstructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TypeUtilsKt {
    @NotNull
    public static final KotlinBuiltIns getBuiltIns(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "$this$builtIns");
        kotlinType = kotlinType.getConstructor().getBuiltIns();
        Intrinsics.checkNotNullExpressionValue(kotlinType, "constructor.builtIns");
        return kotlinType;
    }

    @NotNull
    public static final KotlinType makeNullable(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "$this$makeNullable");
        kotlinType = TypeUtils.makeNullable(kotlinType);
        Intrinsics.checkNotNullExpressionValue(kotlinType, "TypeUtils.makeNullable(this)");
        return kotlinType;
    }

    @NotNull
    public static final KotlinType makeNotNullable(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "$this$makeNotNullable");
        kotlinType = TypeUtils.makeNotNullable(kotlinType);
        Intrinsics.checkNotNullExpressionValue(kotlinType, "TypeUtils.makeNotNullable(this)");
        return kotlinType;
    }

    public static final boolean isTypeParameter(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "$this$isTypeParameter");
        return TypeUtils.isTypeParameter(kotlinType);
    }

    public static final boolean isSubtypeOf(@NotNull KotlinType kotlinType, @NotNull KotlinType kotlinType2) {
        Intrinsics.checkNotNullParameter(kotlinType, "$this$isSubtypeOf");
        Intrinsics.checkNotNullParameter(kotlinType2, "superType");
        return KotlinTypeChecker.DEFAULT.isSubtypeOf(kotlinType, kotlinType2);
    }

    @NotNull
    public static final KotlinType replaceAnnotations(@NotNull KotlinType kotlinType, @NotNull Annotations annotations) {
        Intrinsics.checkNotNullParameter(kotlinType, "$this$replaceAnnotations");
        Intrinsics.checkNotNullParameter(annotations, "newAnnotations");
        if (kotlinType.getAnnotations().isEmpty() && annotations.isEmpty()) {
            return kotlinType;
        }
        return kotlinType.unwrap().replaceAnnotations(annotations);
    }

    @NotNull
    public static final TypeProjection createProjection(@NotNull KotlinType kotlinType, @NotNull Variance variance, @Nullable TypeParameterDescriptor typeParameterDescriptor) {
        Intrinsics.checkNotNullParameter(kotlinType, "type");
        Intrinsics.checkNotNullParameter(variance, "projectionKind");
        if ((typeParameterDescriptor != null ? typeParameterDescriptor.getVariance() : null) == variance) {
            variance = Variance.INVARIANT;
        }
        return new TypeProjectionImpl(variance, kotlinType);
    }

    @NotNull
    public static final TypeProjection asTypeProjection(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "$this$asTypeProjection");
        return new TypeProjectionImpl(kotlinType);
    }

    public static final boolean contains(@NotNull KotlinType kotlinType, @NotNull Function1<? super UnwrappedType, Boolean> function1) {
        Intrinsics.checkNotNullParameter(kotlinType, "$this$contains");
        Intrinsics.checkNotNullParameter(function1, "predicate");
        return TypeUtils.contains(kotlinType, function1);
    }

    public static final boolean containsTypeAliasParameters(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "$this$containsTypeAliasParameters");
        return contains(kotlinType, TypeUtilsKt$containsTypeAliasParameters$1.INSTANCE);
    }

    public static final boolean isTypeAliasParameter(@NotNull ClassifierDescriptor classifierDescriptor) {
        Intrinsics.checkNotNullParameter(classifierDescriptor, "$this$isTypeAliasParameter");
        return (!(classifierDescriptor instanceof TypeParameterDescriptor) || (((TypeParameterDescriptor) classifierDescriptor).getContainingDeclaration() instanceof TypeAliasDescriptor) == null) ? null : true;
    }

    public static final boolean requiresTypeAliasExpansion(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "$this$requiresTypeAliasExpansion");
        return contains(kotlinType, TypeUtilsKt$requiresTypeAliasExpansion$1.INSTANCE);
    }

    public static final boolean canHaveUndefinedNullability(@NotNull UnwrappedType unwrappedType) {
        Intrinsics.checkNotNullParameter(unwrappedType, "$this$canHaveUndefinedNullability");
        if (!((unwrappedType.getConstructor() instanceof NewTypeVariableConstructor) || (unwrappedType.getConstructor().getDeclarationDescriptor() instanceof TypeParameterDescriptor))) {
            if ((unwrappedType instanceof NewCapturedType) == null) {
                return null;
            }
        }
        return true;
    }

    @NotNull
    public static final KotlinType getRepresentativeUpperBound(@NotNull TypeParameterDescriptor typeParameterDescriptor) {
        Object obj;
        Intrinsics.checkNotNullParameter(typeParameterDescriptor, "$this$representativeUpperBound");
        Collection upperBounds = typeParameterDescriptor.getUpperBounds();
        String str = "upperBounds";
        Intrinsics.checkNotNullExpressionValue(upperBounds, str);
        int isEmpty = upperBounds.isEmpty() ^ 1;
        if (_Assertions.ENABLED) {
            if (isEmpty == 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Upper bounds should not be empty: ");
                stringBuilder.append(typeParameterDescriptor);
                throw new AssertionError(stringBuilder.toString());
            }
        }
        Iterable upperBounds2 = typeParameterDescriptor.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds2, str);
        Iterator it = upperBounds2.iterator();
        Object obj2;
        do {
            ClassifierDescriptor classifierDescriptor = null;
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            ClassifierDescriptor declarationDescriptor = ((KotlinType) obj).getConstructor().getDeclarationDescriptor();
            if (declarationDescriptor instanceof ClassDescriptor) {
                classifierDescriptor = declarationDescriptor;
            }
            ClassDescriptor classDescriptor = (ClassDescriptor) classifierDescriptor;
            obj2 = null;
            if (!(classDescriptor == null || classDescriptor.getKind() == ClassKind.INTERFACE || classDescriptor.getKind() == ClassKind.ANNOTATION_CLASS)) {
                obj2 = 1;
                continue;
            }
        } while (obj2 == null);
        KotlinType kotlinType = (KotlinType) obj;
        if (kotlinType != null) {
            return kotlinType;
        }
        List upperBounds3 = typeParameterDescriptor.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds3, str);
        typeParameterDescriptor = CollectionsKt___CollectionsKt.first(upperBounds3);
        Intrinsics.checkNotNullExpressionValue(typeParameterDescriptor, "upperBounds.first()");
        return (KotlinType) typeParameterDescriptor;
    }

    @NotNull
    public static final KotlinType replaceArgumentsWithStarProjections(@NotNull KotlinType kotlinType) {
        UnwrappedType flexibleType;
        Intrinsics.checkNotNullParameter(kotlinType, "$this$replaceArgumentsWithStarProjections");
        kotlinType = kotlinType.unwrap();
        String str = "constructor.parameters";
        List arrayList;
        if (kotlinType instanceof FlexibleType) {
            Iterable<TypeParameterDescriptor> parameters;
            FlexibleType flexibleType2 = (FlexibleType) kotlinType;
            SimpleType lowerBound = flexibleType2.getLowerBound();
            if (!lowerBound.getConstructor().getParameters().isEmpty()) {
                if (lowerBound.getConstructor().getDeclarationDescriptor() != null) {
                    parameters = lowerBound.getConstructor().getParameters();
                    Intrinsics.checkNotNullExpressionValue(parameters, str);
                    List arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(parameters, 10));
                    for (TypeParameterDescriptor starProjectionImpl : parameters) {
                        arrayList2.add(new StarProjectionImpl(starProjectionImpl));
                    }
                    lowerBound = TypeSubstitutionKt.replace$default(lowerBound, arrayList2, null, 2, null);
                }
            }
            SimpleType upperBound = flexibleType2.getUpperBound();
            if (!upperBound.getConstructor().getParameters().isEmpty()) {
                if (upperBound.getConstructor().getDeclarationDescriptor() != null) {
                    parameters = upperBound.getConstructor().getParameters();
                    Intrinsics.checkNotNullExpressionValue(parameters, str);
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(parameters, 10));
                    for (TypeParameterDescriptor starProjectionImpl2 : parameters) {
                        arrayList.add(new StarProjectionImpl(starProjectionImpl2));
                    }
                    upperBound = TypeSubstitutionKt.replace$default(upperBound, arrayList, null, 2, null);
                }
            }
            flexibleType = KotlinTypeFactory.flexibleType(lowerBound, upperBound);
        } else if (kotlinType instanceof SimpleType) {
            flexibleType = (SimpleType) kotlinType;
            if (!flexibleType.getConstructor().getParameters().isEmpty()) {
                if (flexibleType.getConstructor().getDeclarationDescriptor() != null) {
                    Iterable<TypeParameterDescriptor> parameters2 = flexibleType.getConstructor().getParameters();
                    Intrinsics.checkNotNullExpressionValue(parameters2, str);
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(parameters2, 10));
                    for (TypeParameterDescriptor starProjectionImpl3 : parameters2) {
                        arrayList.add(new StarProjectionImpl(starProjectionImpl3));
                    }
                    flexibleType = TypeSubstitutionKt.replace$default((SimpleType) flexibleType, arrayList, null, 2, null);
                }
            }
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return TypeWithEnhancementKt.inheritEnhancement(flexibleType, kotlinType);
    }
}
