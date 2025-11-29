package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin._Assertions;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.SimpleClassicTypeSystemContext;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TypeEnhancementKt {
    private static final EnhancedTypeAnnotations ENHANCED_MUTABILITY_ANNOTATIONS;
    private static final EnhancedTypeAnnotations ENHANCED_NULLABILITY_ANNOTATIONS;

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = new int[MutabilityQualifier.values().length];
        public static final /* synthetic */ int[] $EnumSwitchMapping$1 = new int[NullabilityQualifier.values().length];

        static {
            $EnumSwitchMapping$0[MutabilityQualifier.READ_ONLY.ordinal()] = 1;
            $EnumSwitchMapping$0[MutabilityQualifier.MUTABLE.ordinal()] = 2;
            $EnumSwitchMapping$1[NullabilityQualifier.NULLABLE.ordinal()] = 1;
            $EnumSwitchMapping$1[NullabilityQualifier.NOT_NULL.ordinal()] = 2;
        }
    }

    @Nullable
    public static final KotlinType enhance(@NotNull KotlinType kotlinType, @NotNull Function1<? super Integer, JavaTypeQualifiers> function1) {
        Intrinsics.checkNotNullParameter(kotlinType, "$this$enhance");
        Intrinsics.checkNotNullParameter(function1, "qualifiers");
        return enhancePossiblyFlexible(kotlinType.unwrap(), function1, 0).getTypeIfChanged();
    }

    public static final boolean hasEnhancedNullability(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "$this$hasEnhancedNullability");
        return hasEnhancedNullability(SimpleClassicTypeSystemContext.INSTANCE, kotlinType);
    }

    public static final boolean hasEnhancedNullability(@NotNull TypeSystemCommonBackendContext typeSystemCommonBackendContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemCommonBackendContext, "$this$hasEnhancedNullability");
        Intrinsics.checkNotNullParameter(kotlinTypeMarker, "type");
        FqName fqName = JvmAnnotationNames.ENHANCED_NULLABILITY_ANNOTATION;
        Intrinsics.checkNotNullExpressionValue(fqName, "JvmAnnotationNames.ENHANCED_NULLABILITY_ANNOTATION");
        return typeSystemCommonBackendContext.hasAnnotation(kotlinTypeMarker, fqName);
    }

    private static final Result enhancePossiblyFlexible(UnwrappedType unwrappedType, Function1<? super Integer, JavaTypeQualifiers> function1, int i) {
        boolean z = false;
        if (KotlinTypeKt.isError(unwrappedType)) {
            return new Result(unwrappedType, 1, false);
        }
        if (unwrappedType instanceof FlexibleType) {
            FlexibleType flexibleType = (FlexibleType) unwrappedType;
            Result enhanceInflexible = enhanceInflexible(flexibleType.getLowerBound(), function1, i, TypeComponentPosition.FLEXIBLE_LOWER);
            function1 = enhanceInflexible(flexibleType.getUpperBound(), function1, i, TypeComponentPosition.FLEXIBLE_UPPER);
            i = enhanceInflexible.getSubtreeSize() == function1.getSubtreeSize() ? 1 : 0;
            if (_Assertions.ENABLED) {
                if (i == 0) {
                    unwrappedType = new StringBuilder();
                    unwrappedType.append("Different tree sizes of bounds: ");
                    unwrappedType.append("lower = (");
                    unwrappedType.append(flexibleType.getLowerBound());
                    i = ", ";
                    unwrappedType.append(i);
                    unwrappedType.append(enhanceInflexible.getSubtreeSize());
                    unwrappedType.append("), ");
                    unwrappedType.append("upper = (");
                    unwrappedType.append(flexibleType.getUpperBound());
                    unwrappedType.append(i);
                    unwrappedType.append(function1.getSubtreeSize());
                    unwrappedType.append(')');
                    throw new AssertionError(unwrappedType.toString());
                }
            }
            if (!(enhanceInflexible.getWereChanges() == 0 && function1.getWereChanges() == 0)) {
                z = true;
            }
            i = TypeWithEnhancementKt.getEnhancement(enhanceInflexible.getType());
            if (i == 0) {
                i = TypeWithEnhancementKt.getEnhancement(function1.getType());
            }
            if (z) {
                if ((unwrappedType instanceof RawTypeImpl) != null) {
                    unwrappedType = new RawTypeImpl(enhanceInflexible.getType(), function1.getType());
                } else {
                    unwrappedType = KotlinTypeFactory.flexibleType(enhanceInflexible.getType(), function1.getType());
                }
                unwrappedType = TypeWithEnhancementKt.wrapEnhancement(unwrappedType, i);
            }
            function1 = new Result(unwrappedType, enhanceInflexible.getSubtreeSize(), z);
        } else if (unwrappedType instanceof SimpleType) {
            function1 = enhanceInflexible((SimpleType) unwrappedType, function1, i, TypeComponentPosition.INFLEXIBLE);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return function1;
    }

    private static final SimpleResult enhanceInflexible(SimpleType simpleType, Function1<? super Integer, JavaTypeQualifiers> function1, int i, TypeComponentPosition typeComponentPosition) {
        KotlinType kotlinType = simpleType;
        Function1<? super Integer, JavaTypeQualifiers> function12 = function1;
        TypeComponentPosition typeComponentPosition2 = typeComponentPosition;
        if (!shouldEnhance(typeComponentPosition) && simpleType.getArguments().isEmpty()) {
            return new SimpleResult(kotlinType, 1, false);
        }
        ClassifierDescriptor declarationDescriptor = simpleType.getConstructor().getDeclarationDescriptor();
        if (declarationDescriptor == null) {
            return new SimpleResult(kotlinType, 1, false);
        }
        Object obj;
        int i2;
        KotlinType simpleType$default;
        Object obj2;
        Intrinsics.checkNotNullExpressionValue(declarationDescriptor, "constructor.declarationD…pleResult(this, 1, false)");
        JavaTypeQualifiers javaTypeQualifiers = (JavaTypeQualifiers) function12.invoke(Integer.valueOf(i));
        EnhancementResult enhanceMutability = enhanceMutability(declarationDescriptor, javaTypeQualifiers, typeComponentPosition2);
        ClassifierDescriptor classifierDescriptor = (ClassifierDescriptor) enhanceMutability.component1();
        Annotations component2 = enhanceMutability.component2();
        TypeConstructor typeConstructor = classifierDescriptor.getTypeConstructor();
        String str = "enhancedClassifier.typeConstructor";
        Intrinsics.checkNotNullExpressionValue(typeConstructor, str);
        int i3 = i + 1;
        Object obj3 = component2 != null ? 1 : null;
        Iterable arguments = simpleType.getArguments();
        Collection arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arguments, 10));
        int i4 = i3;
        i3 = 0;
        for (Object next : arguments) {
            Object makeStarProjection;
            int i5 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            TypeProjection typeProjection = (TypeProjection) next;
            if (typeProjection.isStarProjection()) {
                i4++;
                TypeConstructor typeConstructor2 = classifierDescriptor.getTypeConstructor();
                Intrinsics.checkNotNullExpressionValue(typeConstructor2, str);
                makeStarProjection = TypeUtils.makeStarProjection((TypeParameterDescriptor) typeConstructor2.getParameters().get(i3));
            } else {
                KotlinType type;
                Variance projectionKind;
                Result enhancePossiblyFlexible = enhancePossiblyFlexible(typeProjection.getType().unwrap(), function12, i4);
                if (obj3 == null) {
                    if (!enhancePossiblyFlexible.getWereChanges()) {
                        obj3 = null;
                        i4 += enhancePossiblyFlexible.getSubtreeSize();
                        type = enhancePossiblyFlexible.getType();
                        projectionKind = typeProjection.getProjectionKind();
                        Intrinsics.checkNotNullExpressionValue(projectionKind, "arg.projectionKind");
                        makeStarProjection = TypeUtilsKt.createProjection(type, projectionKind, (TypeParameterDescriptor) typeConstructor.getParameters().get(i3));
                    }
                }
                obj3 = 1;
                i4 += enhancePossiblyFlexible.getSubtreeSize();
                type = enhancePossiblyFlexible.getType();
                projectionKind = typeProjection.getProjectionKind();
                Intrinsics.checkNotNullExpressionValue(projectionKind, "arg.projectionKind");
                makeStarProjection = TypeUtilsKt.createProjection(type, projectionKind, (TypeParameterDescriptor) typeConstructor.getParameters().get(i3));
            }
            arrayList.add(makeStarProjection);
            i3 = i5;
        }
        EnhancementResult enhancedNullability = getEnhancedNullability(kotlinType, javaTypeQualifiers, typeComponentPosition2);
        boolean booleanValue = ((Boolean) enhancedNullability.component1()).booleanValue();
        Annotations component22 = enhancedNullability.component2();
        if (obj3 == null) {
            if (component22 == null) {
                obj = null;
                i2 = i4 - i;
                if (obj == null) {
                    return new SimpleResult(kotlinType, i2, false);
                }
                simpleType$default = KotlinTypeFactory.simpleType$default(compositeAnnotationsOrSingle(CollectionsKt__CollectionsKt.listOfNotNull(new Annotations[]{simpleType.getAnnotations(), component2, component22})), typeConstructor, arrayList, booleanValue, null, 16, null);
                if (javaTypeQualifiers.isNotNullTypeParameter()) {
                    simpleType$default = new NotNullTypeParameter(simpleType$default);
                }
                obj2 = (component22 == null && javaTypeQualifiers.isNullabilityQualifierForWarning()) ? 1 : null;
                if (obj2 != null) {
                    simpleType$default = TypeWithEnhancementKt.wrapEnhancement(kotlinType, simpleType$default);
                }
                if (simpleType$default != null) {
                    return new SimpleResult((SimpleType) simpleType$default, i2, true);
                }
                throw new NullPointerException("null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
            }
        }
        obj = 1;
        i2 = i4 - i;
        if (obj == null) {
            return new SimpleResult(kotlinType, i2, false);
        }
        simpleType$default = KotlinTypeFactory.simpleType$default(compositeAnnotationsOrSingle(CollectionsKt__CollectionsKt.listOfNotNull(new Annotations[]{simpleType.getAnnotations(), component2, component22})), typeConstructor, arrayList, booleanValue, null, 16, null);
        if (javaTypeQualifiers.isNotNullTypeParameter()) {
            simpleType$default = new NotNullTypeParameter(simpleType$default);
        }
        if (component22 == null) {
        }
        if (obj2 != null) {
            simpleType$default = TypeWithEnhancementKt.wrapEnhancement(kotlinType, simpleType$default);
        }
        if (simpleType$default != null) {
            return new SimpleResult((SimpleType) simpleType$default, i2, true);
        }
        throw new NullPointerException("null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
    }

    private static final Annotations compositeAnnotationsOrSingle(List<? extends Annotations> list) {
        int size = list.size();
        if (size == 0) {
            throw new IllegalStateException("At least one Annotations object expected".toString());
        } else if (size != 1) {
            return new CompositeAnnotations(CollectionsKt___CollectionsKt.toList(list));
        } else {
            return (Annotations) CollectionsKt___CollectionsKt.single((List) list);
        }
    }

    public static final boolean shouldEnhance(@NotNull TypeComponentPosition typeComponentPosition) {
        Intrinsics.checkNotNullParameter(typeComponentPosition, "$this$shouldEnhance");
        return typeComponentPosition != TypeComponentPosition.INFLEXIBLE ? true : null;
    }

    private static final <T> EnhancementResult<T> noChange(T t) {
        return new EnhancementResult(t, null);
    }

    private static final <T> EnhancementResult<T> enhancedNullability(T t) {
        return new EnhancementResult(t, ENHANCED_NULLABILITY_ANNOTATIONS);
    }

    private static final <T> EnhancementResult<T> enhancedMutability(T t) {
        return new EnhancementResult(t, ENHANCED_MUTABILITY_ANNOTATIONS);
    }

    private static final EnhancementResult<ClassifierDescriptor> enhanceMutability(ClassifierDescriptor classifierDescriptor, JavaTypeQualifiers javaTypeQualifiers, TypeComponentPosition typeComponentPosition) {
        if (!shouldEnhance(typeComponentPosition)) {
            return noChange(classifierDescriptor);
        }
        if (!(classifierDescriptor instanceof ClassDescriptor)) {
            return noChange(classifierDescriptor);
        }
        JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.INSTANCE;
        javaTypeQualifiers = javaTypeQualifiers.getMutability();
        if (javaTypeQualifiers != null) {
            javaTypeQualifiers = WhenMappings.$EnumSwitchMapping$0[javaTypeQualifiers.ordinal()];
            ClassDescriptor classDescriptor;
            if (javaTypeQualifiers != 1) {
                if (javaTypeQualifiers == 2) {
                    if (typeComponentPosition == TypeComponentPosition.FLEXIBLE_UPPER) {
                        classDescriptor = (ClassDescriptor) classifierDescriptor;
                        if (javaToKotlinClassMap.isReadOnly(classDescriptor) != null) {
                            return enhancedMutability(javaToKotlinClassMap.convertReadOnlyToMutable(classDescriptor));
                        }
                    }
                }
            } else if (typeComponentPosition == TypeComponentPosition.FLEXIBLE_LOWER) {
                classDescriptor = (ClassDescriptor) classifierDescriptor;
                if (javaToKotlinClassMap.isMutable(classDescriptor) != null) {
                    return enhancedMutability(javaToKotlinClassMap.convertMutableToReadOnly(classDescriptor));
                }
            }
        }
        return noChange(classifierDescriptor);
    }

    private static final EnhancementResult<Boolean> getEnhancedNullability(KotlinType kotlinType, JavaTypeQualifiers javaTypeQualifiers, TypeComponentPosition typeComponentPosition) {
        if (shouldEnhance(typeComponentPosition) == null) {
            return noChange(Boolean.valueOf(kotlinType.isMarkedNullable()));
        }
        javaTypeQualifiers = javaTypeQualifiers.getNullability();
        if (javaTypeQualifiers != null) {
            javaTypeQualifiers = WhenMappings.$EnumSwitchMapping$1[javaTypeQualifiers.ordinal()];
            if (javaTypeQualifiers == 1) {
                kotlinType = enhancedNullability(Boolean.valueOf(true));
            } else if (javaTypeQualifiers == 2) {
                kotlinType = enhancedNullability(Boolean.valueOf(null));
            }
            return kotlinType;
        }
        kotlinType = noChange(Boolean.valueOf(kotlinType.isMarkedNullable()));
        return kotlinType;
    }

    static {
        FqName fqName = JvmAnnotationNames.ENHANCED_NULLABILITY_ANNOTATION;
        Intrinsics.checkNotNullExpressionValue(fqName, "JvmAnnotationNames.ENHANCED_NULLABILITY_ANNOTATION");
        ENHANCED_NULLABILITY_ANNOTATIONS = new EnhancedTypeAnnotations(fqName);
        fqName = JvmAnnotationNames.ENHANCED_MUTABILITY_ANNOTATION;
        Intrinsics.checkNotNullExpressionValue(fqName, "JvmAnnotationNames.ENHANCED_MUTABILITY_ANNOTATION");
        ENHANCED_MUTABILITY_ANNOTATIONS = new EnhancedTypeAnnotations(fqName);
    }
}
