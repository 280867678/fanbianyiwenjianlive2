package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin._Assertions;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope.Empty;
import kotlin.reflect.jvm.internal.impl.types.TypeAliasExpansionReportStrategy.DO_NOTHING;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;

public final class TypeAliasExpander {
    public static final Companion Companion = new Companion();
    @NotNull
    private static final TypeAliasExpander NON_REPORTING = new TypeAliasExpander(DO_NOTHING.INSTANCE, false);
    private final TypeAliasExpansionReportStrategy reportStrategy;
    private final boolean shouldCheckBounds;

    public static final class Companion {
        private Companion() {
        }

        public final void checkBoundsInTypeAlias(@NotNull TypeAliasExpansionReportStrategy typeAliasExpansionReportStrategy, @NotNull KotlinType kotlinType, @NotNull KotlinType kotlinType2, @NotNull TypeParameterDescriptor typeParameterDescriptor, @NotNull TypeSubstitutor typeSubstitutor) {
            Intrinsics.checkNotNullParameter(typeAliasExpansionReportStrategy, "reportStrategy");
            Intrinsics.checkNotNullParameter(kotlinType, "unsubstitutedArgument");
            Intrinsics.checkNotNullParameter(kotlinType2, "typeArgument");
            Intrinsics.checkNotNullParameter(typeParameterDescriptor, "typeParameterDescriptor");
            Intrinsics.checkNotNullParameter(typeSubstitutor, "substitutor");
            for (KotlinType safeSubstitute : typeParameterDescriptor.getUpperBounds()) {
                KotlinType safeSubstitute2 = typeSubstitutor.safeSubstitute(safeSubstitute2, Variance.INVARIANT);
                Intrinsics.checkNotNullExpressionValue(safeSubstitute2, "substitutor.safeSubstitu…ound, Variance.INVARIANT)");
                if (!KotlinTypeChecker.DEFAULT.isSubtypeOf(kotlinType2, safeSubstitute2)) {
                    typeAliasExpansionReportStrategy.boundsViolationInSubstitution(safeSubstitute2, kotlinType, kotlinType2, typeParameterDescriptor);
                }
            }
        }

        private final void assertRecursionDepth(int i, TypeAliasDescriptor typeAliasDescriptor) {
            if (i > 100) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Too deep recursion while expanding type alias ");
                stringBuilder.append(typeAliasDescriptor.getName());
                throw new AssertionError(stringBuilder.toString());
            }
        }
    }

    public TypeAliasExpander(@NotNull TypeAliasExpansionReportStrategy typeAliasExpansionReportStrategy, boolean z) {
        Intrinsics.checkNotNullParameter(typeAliasExpansionReportStrategy, "reportStrategy");
        this.reportStrategy = typeAliasExpansionReportStrategy;
        this.shouldCheckBounds = z;
    }

    @NotNull
    public final SimpleType expand(@NotNull TypeAliasExpansion typeAliasExpansion, @NotNull Annotations annotations) {
        Intrinsics.checkNotNullParameter(typeAliasExpansion, "typeAliasExpansion");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        return expandRecursively(typeAliasExpansion, annotations, false, 0, true);
    }

    private final SimpleType expandRecursively(TypeAliasExpansion typeAliasExpansion, Annotations annotations, boolean z, int i, boolean z2) {
        i = expandTypeProjection(new TypeProjectionImpl(Variance.INVARIANT, typeAliasExpansion.getDescriptor().getUnderlyingType()), typeAliasExpansion, null, i);
        KotlinType type = i.getType();
        Intrinsics.checkNotNullExpressionValue(type, "expandedProjection.type");
        SimpleType asSimpleType = TypeSubstitutionKt.asSimpleType(type);
        if (KotlinTypeKt.isError(asSimpleType)) {
            return asSimpleType;
        }
        Object obj = i.getProjectionKind() == Variance.INVARIANT ? 1 : null;
        if (_Assertions.ENABLED) {
            if (obj == null) {
                annotations = new StringBuilder();
                annotations.append("Type alias expansion: result for ");
                annotations.append(typeAliasExpansion.getDescriptor());
                annotations.append(" is ");
                annotations.append(i.getProjectionKind());
                annotations.append(", should be invariant");
                throw new AssertionError(annotations.toString());
            }
        }
        checkRepeatedAnnotations(asSimpleType.getAnnotations(), annotations);
        i = TypeUtils.makeNullableIfNeeded(combineAnnotations(asSimpleType, annotations), z);
        Intrinsics.checkNotNullExpressionValue(i, "expandedType.combineAnno…fNeeded(it, isNullable) }");
        if (z2) {
            i = SpecialTypesKt.withAbbreviation(i, createAbbreviation(typeAliasExpansion, annotations, z));
        }
        return i;
    }

    private final SimpleType createAbbreviation(TypeAliasExpansion typeAliasExpansion, Annotations annotations, boolean z) {
        TypeConstructor typeConstructor = typeAliasExpansion.getDescriptor().getTypeConstructor();
        Intrinsics.checkNotNullExpressionValue(typeConstructor, "descriptor.typeConstructor");
        return KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(annotations, typeConstructor, typeAliasExpansion.getArguments(), z, Empty.INSTANCE);
    }

    private final TypeProjection expandTypeProjection(TypeProjection typeProjection, TypeAliasExpansion typeAliasExpansion, TypeParameterDescriptor typeParameterDescriptor, int i) {
        Companion.assertRecursionDepth(i, typeAliasExpansion.getDescriptor());
        String str = "TypeUtils.makeStarProjec…ypeParameterDescriptor!!)";
        if (typeProjection.isStarProjection()) {
            Intrinsics.checkNotNull(typeParameterDescriptor);
            typeProjection = TypeUtils.makeStarProjection(typeParameterDescriptor);
            Intrinsics.checkNotNullExpressionValue(typeProjection, str);
            return typeProjection;
        }
        Object type = typeProjection.getType();
        Intrinsics.checkNotNullExpressionValue(type, "underlyingProjection.type");
        TypeProjection replacement = typeAliasExpansion.getReplacement(type.getConstructor());
        if (replacement == null) {
            return expandNonArgumentTypeProjection(typeProjection, typeAliasExpansion, i);
        }
        if (replacement.isStarProjection() != 0) {
            Intrinsics.checkNotNull(typeParameterDescriptor);
            typeProjection = TypeUtils.makeStarProjection(typeParameterDescriptor);
            Intrinsics.checkNotNullExpressionValue(typeProjection, str);
            return typeProjection;
        }
        i = replacement.getType().unwrap();
        TypeProjection projectionKind = replacement.getProjectionKind();
        Intrinsics.checkNotNullExpressionValue(projectionKind, "argument.projectionKind");
        typeProjection = typeProjection.getProjectionKind();
        Intrinsics.checkNotNullExpressionValue(typeProjection, "underlyingProjection.projectionKind");
        if (typeProjection != projectionKind) {
            replacement = Variance.INVARIANT;
            if (typeProjection != replacement) {
                if (projectionKind == replacement) {
                    if (typeParameterDescriptor != null) {
                        projectionKind = typeParameterDescriptor.getVariance();
                        if (projectionKind != null) {
                            Intrinsics.checkNotNullExpressionValue(projectionKind, "typeParameterDescriptor?…nce ?: Variance.INVARIANT");
                            if (projectionKind != typeProjection) {
                                replacement = Variance.INVARIANT;
                                if (projectionKind != replacement) {
                                    if (typeProjection != replacement) {
                                        typeProjection = replacement;
                                    } else {
                                        this.reportStrategy.conflictingProjection(typeAliasExpansion.getDescriptor(), typeParameterDescriptor, i);
                                    }
                                }
                            }
                            checkRepeatedAnnotations(type.getAnnotations(), i.getAnnotations());
                            if ((i instanceof DynamicType) == null) {
                                typeAliasExpansion = combineAnnotations((DynamicType) i, type.getAnnotations());
                            } else {
                                typeAliasExpansion = combineNullabilityAndAnnotations(TypeSubstitutionKt.asSimpleType(i), type);
                            }
                            return new TypeProjectionImpl(typeProjection, typeAliasExpansion);
                        }
                    }
                    projectionKind = Variance.INVARIANT;
                    Intrinsics.checkNotNullExpressionValue(projectionKind, "typeParameterDescriptor?…nce ?: Variance.INVARIANT");
                    if (projectionKind != typeProjection) {
                        replacement = Variance.INVARIANT;
                        if (projectionKind != replacement) {
                            if (typeProjection != replacement) {
                                this.reportStrategy.conflictingProjection(typeAliasExpansion.getDescriptor(), typeParameterDescriptor, i);
                            } else {
                                typeProjection = replacement;
                            }
                        }
                    }
                    checkRepeatedAnnotations(type.getAnnotations(), i.getAnnotations());
                    if ((i instanceof DynamicType) == null) {
                        typeAliasExpansion = combineNullabilityAndAnnotations(TypeSubstitutionKt.asSimpleType(i), type);
                    } else {
                        typeAliasExpansion = combineAnnotations((DynamicType) i, type.getAnnotations());
                    }
                    return new TypeProjectionImpl(typeProjection, typeAliasExpansion);
                }
                this.reportStrategy.conflictingProjection(typeAliasExpansion.getDescriptor(), typeParameterDescriptor, i);
            }
        }
        typeProjection = projectionKind;
        if (typeParameterDescriptor != null) {
            projectionKind = typeParameterDescriptor.getVariance();
            if (projectionKind != null) {
                Intrinsics.checkNotNullExpressionValue(projectionKind, "typeParameterDescriptor?…nce ?: Variance.INVARIANT");
                if (projectionKind != typeProjection) {
                    replacement = Variance.INVARIANT;
                    if (projectionKind != replacement) {
                        if (typeProjection != replacement) {
                            typeProjection = replacement;
                        } else {
                            this.reportStrategy.conflictingProjection(typeAliasExpansion.getDescriptor(), typeParameterDescriptor, i);
                        }
                    }
                }
                checkRepeatedAnnotations(type.getAnnotations(), i.getAnnotations());
                if ((i instanceof DynamicType) == null) {
                    typeAliasExpansion = combineAnnotations((DynamicType) i, type.getAnnotations());
                } else {
                    typeAliasExpansion = combineNullabilityAndAnnotations(TypeSubstitutionKt.asSimpleType(i), type);
                }
                return new TypeProjectionImpl(typeProjection, typeAliasExpansion);
            }
        }
        projectionKind = Variance.INVARIANT;
        Intrinsics.checkNotNullExpressionValue(projectionKind, "typeParameterDescriptor?…nce ?: Variance.INVARIANT");
        if (projectionKind != typeProjection) {
            replacement = Variance.INVARIANT;
            if (projectionKind != replacement) {
                if (typeProjection != replacement) {
                    this.reportStrategy.conflictingProjection(typeAliasExpansion.getDescriptor(), typeParameterDescriptor, i);
                } else {
                    typeProjection = replacement;
                }
            }
        }
        checkRepeatedAnnotations(type.getAnnotations(), i.getAnnotations());
        if ((i instanceof DynamicType) == null) {
            typeAliasExpansion = combineNullabilityAndAnnotations(TypeSubstitutionKt.asSimpleType(i), type);
        } else {
            typeAliasExpansion = combineAnnotations((DynamicType) i, type.getAnnotations());
        }
        return new TypeProjectionImpl(typeProjection, typeAliasExpansion);
    }

    private final DynamicType combineAnnotations(DynamicType dynamicType, Annotations annotations) {
        return dynamicType.replaceAnnotations(createCombinedAnnotations(dynamicType, annotations));
    }

    private final SimpleType combineAnnotations(SimpleType simpleType, Annotations annotations) {
        return KotlinTypeKt.isError(simpleType) ? simpleType : TypeSubstitutionKt.replace$default(simpleType, null, createCombinedAnnotations(simpleType, annotations), 1, null);
    }

    private final Annotations createCombinedAnnotations(KotlinType kotlinType, Annotations annotations) {
        if (KotlinTypeKt.isError(kotlinType)) {
            return kotlinType.getAnnotations();
        }
        return AnnotationsKt.composeAnnotations(annotations, kotlinType.getAnnotations());
    }

    private final void checkRepeatedAnnotations(Annotations annotations, Annotations annotations2) {
        Object hashSet = new HashSet();
        for (AnnotationDescriptor fqName : annotations) {
            hashSet.add(fqName.getFqName());
        }
        for (AnnotationDescriptor annotationDescriptor : annotations2) {
            if (hashSet.contains(annotationDescriptor.getFqName())) {
                this.reportStrategy.repeatedAnnotation(annotationDescriptor);
            }
        }
    }

    private final SimpleType combineNullability(SimpleType simpleType, KotlinType kotlinType) {
        simpleType = TypeUtils.makeNullableIfNeeded(simpleType, kotlinType.isMarkedNullable());
        Intrinsics.checkNotNullExpressionValue(simpleType, "TypeUtils.makeNullableIf…romType.isMarkedNullable)");
        return simpleType;
    }

    private final SimpleType combineNullabilityAndAnnotations(SimpleType simpleType, KotlinType kotlinType) {
        return combineAnnotations(combineNullability(simpleType, kotlinType), kotlinType.getAnnotations());
    }

    private final TypeProjection expandNonArgumentTypeProjection(TypeProjection typeProjection, TypeAliasExpansion typeAliasExpansion, int i) {
        KotlinType unwrap = typeProjection.getType().unwrap();
        if (DynamicTypesKt.isDynamic(unwrap)) {
            return typeProjection;
        }
        unwrap = TypeSubstitutionKt.asSimpleType(unwrap);
        if (!KotlinTypeKt.isError(unwrap)) {
            if (TypeUtilsKt.requiresTypeAliasExpansion(unwrap)) {
                TypeConstructor constructor = unwrap.getConstructor();
                ClassifierDescriptor declarationDescriptor = constructor.getDeclarationDescriptor();
                int i2 = 0;
                Object obj = constructor.getParameters().size() == unwrap.getArguments().size() ? 1 : null;
                if (_Assertions.ENABLED) {
                    if (obj == null) {
                        typeProjection = new StringBuilder();
                        typeProjection.append("Unexpected malformed type: ");
                        typeProjection.append(unwrap);
                        throw new AssertionError(typeProjection.toString());
                    }
                }
                if (!(declarationDescriptor instanceof TypeParameterDescriptor)) {
                    if (declarationDescriptor instanceof TypeAliasDescriptor) {
                        TypeAliasDescriptor typeAliasDescriptor = (TypeAliasDescriptor) declarationDescriptor;
                        if (typeAliasExpansion.isRecursion(typeAliasDescriptor)) {
                            this.reportStrategy.recursiveTypeAlias(typeAliasDescriptor);
                            typeAliasExpansion = Variance.INVARIANT;
                            i = new StringBuilder();
                            i.append("Recursive type alias: ");
                            i.append(typeAliasDescriptor.getName());
                            return new TypeProjectionImpl(typeAliasExpansion, ErrorUtils.createErrorType(i.toString()));
                        }
                        Iterable arguments = unwrap.getArguments();
                        Object arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arguments, 10));
                        for (Object next : arguments) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            arrayList.add(expandTypeProjection((TypeProjection) next, typeAliasExpansion, (TypeParameterDescriptor) constructor.getParameters().get(i2), i + 1));
                            i2 = i3;
                        }
                        KotlinType expandRecursively = expandRecursively(TypeAliasExpansion.Companion.create(typeAliasExpansion, typeAliasDescriptor, arrayList), unwrap.getAnnotations(), unwrap.isMarkedNullable(), i + 1, false);
                        typeAliasExpansion = substituteArguments(unwrap, typeAliasExpansion, i);
                        if (DynamicTypesKt.isDynamic(expandRecursively) == 0) {
                            expandRecursively = SpecialTypesKt.withAbbreviation(expandRecursively, typeAliasExpansion);
                        }
                        typeProjection = new TypeProjectionImpl(typeProjection.getProjectionKind(), expandRecursively);
                    } else {
                        typeAliasExpansion = substituteArguments(unwrap, typeAliasExpansion, i);
                        checkTypeArgumentsSubstitution(unwrap, typeAliasExpansion);
                        typeProjection = new TypeProjectionImpl(typeProjection.getProjectionKind(), typeAliasExpansion);
                    }
                }
            }
        }
        return typeProjection;
    }

    private final SimpleType substituteArguments(SimpleType simpleType, TypeAliasExpansion typeAliasExpansion, int i) {
        TypeConstructor constructor = simpleType.getConstructor();
        Iterable arguments = simpleType.getArguments();
        List arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arguments, 10));
        int i2 = 0;
        for (Object next : arguments) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            TypeProjection typeProjection = (TypeProjection) next;
            Object expandTypeProjection = expandTypeProjection(typeProjection, typeAliasExpansion, (TypeParameterDescriptor) constructor.getParameters().get(i2), i + 1);
            if (!expandTypeProjection.isStarProjection()) {
                expandTypeProjection = new TypeProjectionImpl(expandTypeProjection.getProjectionKind(), TypeUtils.makeNullableIfNeeded(expandTypeProjection.getType(), typeProjection.getType().isMarkedNullable()));
            }
            arrayList.add(expandTypeProjection);
            i2 = i3;
        }
        return TypeSubstitutionKt.replace$default(simpleType, arrayList, null, 2, null);
    }

    private final void checkTypeArgumentsSubstitution(KotlinType kotlinType, KotlinType kotlinType2) {
        TypeSubstitutor create = TypeSubstitutor.create(kotlinType2);
        Intrinsics.checkNotNullExpressionValue(create, "TypeSubstitutor.create(substitutedType)");
        int i = 0;
        for (Object next : kotlinType2.getArguments()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            TypeProjection typeProjection = (TypeProjection) next;
            if (!typeProjection.isStarProjection()) {
                KotlinType type = typeProjection.getType();
                String str = "substitutedArgument.type";
                Intrinsics.checkNotNullExpressionValue(type, str);
                if (!TypeUtilsKt.containsTypeAliasParameters(type)) {
                    TypeProjection typeProjection2 = (TypeProjection) kotlinType.getArguments().get(i);
                    TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) kotlinType.getConstructor().getParameters().get(i);
                    if (this.shouldCheckBounds) {
                        Companion companion = Companion;
                        TypeAliasExpansionReportStrategy typeAliasExpansionReportStrategy = this.reportStrategy;
                        type = typeProjection2.getType();
                        Intrinsics.checkNotNullExpressionValue(type, "unsubstitutedArgument.type");
                        KotlinType type2 = typeProjection.getType();
                        Intrinsics.checkNotNullExpressionValue(type2, str);
                        Intrinsics.checkNotNullExpressionValue(typeParameterDescriptor, "typeParameter");
                        companion.checkBoundsInTypeAlias(typeAliasExpansionReportStrategy, type, type2, typeParameterDescriptor, create);
                    }
                }
            }
            i = i2;
        }
    }
}
