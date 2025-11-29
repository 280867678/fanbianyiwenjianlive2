package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.FilteredAnnotations;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.typesApproximation.CapturedTypeApproximationKt;
import kotlin.reflect.jvm.internal.impl.utils.ExceptionUtilsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class TypeSubstitutor {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final TypeSubstitutor EMPTY = create(TypeSubstitution.EMPTY);
    @NotNull
    private final TypeSubstitution substitution;

    /* renamed from: kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor$2 */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$org$jetbrains$kotlin$types$TypeSubstitutor$VarianceConflictType = new int[VarianceConflictType.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r0 = kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor.VarianceConflictType.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$org$jetbrains$kotlin$types$TypeSubstitutor$VarianceConflictType = r0;
            r0 = $SwitchMap$org$jetbrains$kotlin$types$TypeSubstitutor$VarianceConflictType;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor.VarianceConflictType.OUT_IN_IN_POSITION;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$org$jetbrains$kotlin$types$TypeSubstitutor$VarianceConflictType;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor.VarianceConflictType.IN_IN_OUT_POSITION;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$org$jetbrains$kotlin$types$TypeSubstitutor$VarianceConflictType;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor.VarianceConflictType.NO_CONFLICT;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor.2.<clinit>():void");
        }
    }

    private static final class SubstitutionException extends Exception {
        public SubstitutionException(String str) {
            super(str);
        }
    }

    private enum VarianceConflictType {
        NO_CONFLICT,
        IN_IN_OUT_POSITION,
        OUT_IN_IN_POSITION
    }

    private static /* synthetic */ void $$$reportNull$$$0(int i) {
        String str;
        int i2;
        IllegalArgumentException illegalArgumentException;
        if (!(i == 6 || i == 31 || i == 34)) {
            switch (i) {
                case 9:
                case 10:
                case 11:
                    break;
                default:
                    switch (i) {
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            break;
                        default:
                            switch (i) {
                                case 26:
                                case 27:
                                case 28:
                                case 29:
                                    break;
                                default:
                                    switch (i) {
                                        case 37:
                                        case 38:
                                        case 39:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                            }
                    }
            }
        }
        str = "@NotNull method %s.%s must not return null";
        if (!(i == 6 || i == 31 || i == 34)) {
            switch (i) {
                case 9:
                case 10:
                case 11:
                    break;
                default:
                    switch (i) {
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            break;
                        default:
                            switch (i) {
                                case 26:
                                case 27:
                                case 28:
                                case 29:
                                    break;
                                default:
                                    switch (i) {
                                        case 37:
                                        case 38:
                                        case 39:
                                            break;
                                        default:
                                            i2 = 3;
                                            break;
                                    }
                            }
                    }
            }
        }
        i2 = 2;
        Object[] objArr = new Object[i2];
        String str2 = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
        switch (i) {
            case 1:
                objArr[0] = "first";
                break;
            case 2:
                objArr[0] = "second";
                break;
            case 3:
                objArr[0] = "substitutionContext";
                break;
            case 4:
                objArr[0] = "context";
                break;
            case 6:
            case 9:
            case 10:
            case 11:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 26:
            case 27:
            case 28:
            case 29:
            case 31:
            case 34:
            case 37:
            case 38:
            case 39:
                objArr[0] = str2;
                break;
            case 7:
            case 12:
                objArr[0] = "type";
                break;
            case 8:
            case 13:
                objArr[0] = "howThisTypeIsUsed";
                break;
            case 14:
            case 15:
            case 33:
                objArr[0] = "typeProjection";
                break;
            case 16:
            case 25:
                objArr[0] = "originalProjection";
                break;
            case 23:
                objArr[0] = "originalType";
                break;
            case 24:
                objArr[0] = "substituted";
                break;
            case 30:
                objArr[0] = "annotations";
                break;
            case 32:
            case 35:
                objArr[0] = "typeParameterVariance";
                break;
            case 36:
                objArr[0] = "projectionKind";
                break;
            default:
                objArr[0] = "substitution";
                break;
        }
        String str3 = "combine";
        String str4 = "filterOutUnsafeVariance";
        String str5 = "projectedTypeForConflictedTypeWithUnsafeVariance";
        String str6 = "unsafeSubstitute";
        String str7 = "safeSubstitute";
        if (i == 6) {
            objArr[1] = "getSubstitution";
        } else if (i != 31) {
            if (i != 34) {
                switch (i) {
                    case 9:
                    case 10:
                    case 11:
                        objArr[1] = str7;
                        break;
                    default:
                        switch (i) {
                            case 17:
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                                objArr[1] = str6;
                                break;
                            default:
                                switch (i) {
                                    case 26:
                                    case 27:
                                    case 28:
                                    case 29:
                                        objArr[1] = str5;
                                        break;
                                    default:
                                        switch (i) {
                                            case 37:
                                            case 38:
                                            case 39:
                                                break;
                                            default:
                                                objArr[1] = str2;
                                                break;
                                        }
                                }
                        }
                }
            }
            objArr[1] = str3;
        } else {
            objArr[1] = str4;
        }
        if (i != 1 && i != 2) {
            switch (i) {
                case 5:
                    objArr[2] = "<init>";
                    break;
                case 6:
                case 9:
                case 10:
                case 11:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 26:
                case 27:
                case 28:
                case 29:
                case 31:
                case 34:
                case 37:
                case 38:
                case 39:
                    break;
                case 7:
                case 8:
                    objArr[2] = str7;
                    break;
                case 12:
                case 13:
                case 14:
                    objArr[2] = "substitute";
                    break;
                case 15:
                    objArr[2] = "substituteWithoutApproximation";
                    break;
                case 16:
                    objArr[2] = str6;
                    break;
                case 23:
                case 24:
                case 25:
                    objArr[2] = str5;
                    break;
                case 30:
                    objArr[2] = str4;
                    break;
                case 32:
                case 33:
                case 35:
                case 36:
                    objArr[2] = str3;
                    break;
                default:
                    objArr[2] = "create";
                    break;
            }
        }
        objArr[2] = "createChainedSubstitutor";
        str = String.format(str, objArr);
        if (!(i == 6 || i == 31 || i == 34)) {
            switch (i) {
                case 9:
                case 10:
                case 11:
                    break;
                default:
                    switch (i) {
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            break;
                        default:
                            switch (i) {
                                case 26:
                                case 27:
                                case 28:
                                case 29:
                                    break;
                                default:
                                    switch (i) {
                                        case 37:
                                        case 38:
                                        case 39:
                                            break;
                                        default:
                                            illegalArgumentException = new IllegalArgumentException(str);
                                            break;
                                    }
                            }
                    }
            }
        }
        illegalArgumentException = new IllegalStateException(str);
        throw illegalArgumentException;
    }

    @NotNull
    public static TypeSubstitutor create(@NotNull TypeSubstitution typeSubstitution) {
        if (typeSubstitution == null) {
            $$$reportNull$$$0(0);
        }
        return new TypeSubstitutor(typeSubstitution);
    }

    @NotNull
    public static TypeSubstitutor createChainedSubstitutor(@NotNull TypeSubstitution typeSubstitution, @NotNull TypeSubstitution typeSubstitution2) {
        if (typeSubstitution == null) {
            $$$reportNull$$$0(1);
        }
        if (typeSubstitution2 == null) {
            $$$reportNull$$$0(2);
        }
        return create(DisjointKeysUnionTypeSubstitution.create(typeSubstitution, typeSubstitution2));
    }

    @NotNull
    public static TypeSubstitutor create(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            $$$reportNull$$$0(4);
        }
        return create(TypeConstructorSubstitution.create(kotlinType.getConstructor(), kotlinType.getArguments()));
    }

    protected TypeSubstitutor(@NotNull TypeSubstitution typeSubstitution) {
        if (typeSubstitution == null) {
            $$$reportNull$$$0(5);
        }
        this.substitution = typeSubstitution;
    }

    public boolean isEmpty() {
        return this.substitution.isEmpty();
    }

    @NotNull
    public TypeSubstitution getSubstitution() {
        TypeSubstitution typeSubstitution = this.substitution;
        if (typeSubstitution == null) {
            $$$reportNull$$$0(6);
        }
        return typeSubstitution;
    }

    @NotNull
    public KotlinType safeSubstitute(@NotNull KotlinType kotlinType, @NotNull Variance variance) {
        if (kotlinType == null) {
            $$$reportNull$$$0(7);
        }
        if (variance == null) {
            $$$reportNull$$$0(8);
        }
        if (isEmpty()) {
            if (kotlinType == null) {
                $$$reportNull$$$0(9);
            }
            return kotlinType;
        }
        try {
            kotlinType = unsafeSubstitute(new TypeProjectionImpl(variance, kotlinType), null, null).getType();
            if (kotlinType == null) {
                $$$reportNull$$$0(10);
            }
            return kotlinType;
        } catch (KotlinType kotlinType2) {
            kotlinType2 = ErrorUtils.createErrorType(kotlinType2.getMessage());
            if (kotlinType2 == null) {
                $$$reportNull$$$0(11);
            }
            return kotlinType2;
        }
    }

    @Nullable
    public KotlinType substitute(@NotNull KotlinType kotlinType, @NotNull Variance variance) {
        if (kotlinType == null) {
            $$$reportNull$$$0(12);
        }
        if (variance == null) {
            $$$reportNull$$$0(13);
        }
        kotlinType = substitute(new TypeProjectionImpl(variance, getSubstitution().prepareTopLevelType(kotlinType, variance)));
        if (kotlinType == null) {
            return null;
        }
        return kotlinType.getType();
    }

    @Nullable
    public TypeProjection substitute(@NotNull TypeProjection typeProjection) {
        if (typeProjection == null) {
            $$$reportNull$$$0(14);
        }
        typeProjection = substituteWithoutApproximation(typeProjection);
        if (this.substitution.approximateCapturedTypes() || this.substitution.approximateContravariantCapturedTypes()) {
            return CapturedTypeApproximationKt.approximateCapturedTypesIfNecessary(typeProjection, this.substitution.approximateContravariantCapturedTypes());
        }
        return typeProjection;
    }

    @org.jetbrains.annotations.Nullable
    public kotlin.reflect.jvm.internal.impl.types.TypeProjection substituteWithoutApproximation(@org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.types.TypeProjection r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r2 = this;
        if (r3 != 0) goto L_0x0007;
    L_0x0002:
        r0 = 15;
        $$$reportNull$$$0(r0);
    L_0x0007:
        r0 = r2.isEmpty();
        if (r0 == 0) goto L_0x000e;
    L_0x000d:
        return r3;
    L_0x000e:
        r0 = 0;
        r1 = 0;
        r3 = r2.unsafeSubstitute(r3, r1, r0);	 Catch:{ SubstitutionException -> 0x0015 }
        return r3;
    L_0x0015:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor.substituteWithoutApproximation(kotlin.reflect.jvm.internal.impl.types.TypeProjection):kotlin.reflect.jvm.internal.impl.types.TypeProjection");
    }

    @NotNull
    private TypeProjection unsafeSubstitute(@NotNull TypeProjection typeProjection, @Nullable TypeParameterDescriptor typeParameterDescriptor, int i) throws SubstitutionException {
        if (typeProjection == null) {
            $$$reportNull$$$0(16);
        }
        assertRecursionDepth(i, typeProjection, this.substitution);
        if (typeProjection.isStarProjection()) {
            if (typeProjection == null) {
                $$$reportNull$$$0(17);
            }
            return typeProjection;
        }
        Annotated type = typeProjection.getType();
        if (type instanceof TypeWithEnhancement) {
            TypeWithEnhancement typeWithEnhancement = (TypeWithEnhancement) type;
            KotlinType origin = typeWithEnhancement.getOrigin();
            KotlinType enhancement = typeWithEnhancement.getEnhancement();
            typeParameterDescriptor = unsafeSubstitute(new TypeProjectionImpl(typeProjection.getProjectionKind(), origin), typeParameterDescriptor, i + 1);
            return new TypeProjectionImpl(typeParameterDescriptor.getProjectionKind(), TypeWithEnhancementKt.wrapEnhancement(typeParameterDescriptor.getType().unwrap(), substitute(enhancement, typeProjection.getProjectionKind())));
        }
        if (!DynamicTypesKt.isDynamic(type)) {
            if (!(type.unwrap() instanceof RawType)) {
                TypeProjection typeProjection2 = this.substitution.get(type);
                typeProjection2 = typeProjection2 != null ? projectedTypeForConflictedTypeWithUnsafeVariance(type, typeProjection2, typeParameterDescriptor, typeProjection) : null;
                Variance projectionKind = typeProjection.getProjectionKind();
                if (typeProjection2 == null && FlexibleTypesKt.isFlexible(type) && !TypeCapabilitiesKt.isCustomTypeVariable(type)) {
                    FlexibleType asFlexibleType = FlexibleTypesKt.asFlexibleType(type);
                    i++;
                    typeProjection2 = unsafeSubstitute(new TypeProjectionImpl(projectionKind, asFlexibleType.getLowerBound()), typeParameterDescriptor, i);
                    typeParameterDescriptor = unsafeSubstitute(new TypeProjectionImpl(projectionKind, asFlexibleType.getUpperBound()), typeParameterDescriptor, i);
                    i = typeProjection2.getProjectionKind();
                    if (typeProjection2.getType() != asFlexibleType.getLowerBound() || typeParameterDescriptor.getType() != asFlexibleType.getUpperBound()) {
                        return new TypeProjectionImpl(i, KotlinTypeFactory.flexibleType(TypeSubstitutionKt.asSimpleType(typeProjection2.getType()), TypeSubstitutionKt.asSimpleType(typeParameterDescriptor.getType())));
                    }
                    if (typeProjection == null) {
                        $$$reportNull$$$0(19);
                    }
                    return typeProjection;
                }
                if (KotlinBuiltIns.isNothing(type) == null) {
                    if (KotlinTypeKt.isError(type) == null) {
                        if (typeProjection2 != null) {
                            typeProjection = conflictType(projectionKind, typeProjection2.getProjectionKind());
                            if (CapturedTypeConstructorKt.isCaptured(type) == null) {
                                typeParameterDescriptor = AnonymousClass2.$SwitchMap$org$jetbrains$kotlin$types$TypeSubstitutor$VarianceConflictType[typeProjection.ordinal()];
                                if (typeParameterDescriptor == 1) {
                                    throw new SubstitutionException("Out-projection in in-position");
                                } else if (typeParameterDescriptor == 2) {
                                    return new TypeProjectionImpl(Variance.OUT_VARIANCE, type.getConstructor().getBuiltIns().getNullableAnyType());
                                }
                            }
                            typeParameterDescriptor = TypeCapabilitiesKt.getCustomTypeVariable(type);
                            if (typeProjection2.isStarProjection()) {
                                if (typeProjection2 == null) {
                                    $$$reportNull$$$0(21);
                                }
                                return typeProjection2;
                            }
                            if (typeParameterDescriptor != null) {
                                typeParameterDescriptor = typeParameterDescriptor.substitutionResult(typeProjection2.getType());
                            } else {
                                typeParameterDescriptor = TypeUtils.makeNullableIfNeeded(typeProjection2.getType(), type.isMarkedNullable());
                            }
                            if (!type.getAnnotations().isEmpty()) {
                                Annotations filterOutUnsafeVariance = filterOutUnsafeVariance(this.substitution.filterAnnotations(type.getAnnotations()));
                                typeParameterDescriptor = TypeUtilsKt.replaceAnnotations(typeParameterDescriptor, new CompositeAnnotations(typeParameterDescriptor.getAnnotations(), filterOutUnsafeVariance));
                            }
                            if (typeProjection == VarianceConflictType.NO_CONFLICT) {
                                projectionKind = combine(projectionKind, typeProjection2.getProjectionKind());
                            }
                            return new TypeProjectionImpl(projectionKind, typeParameterDescriptor);
                        }
                        typeProjection = substituteCompoundType(typeProjection, i);
                        if (typeProjection == null) {
                            $$$reportNull$$$0(22);
                        }
                        return typeProjection;
                    }
                }
                if (typeProjection == null) {
                    $$$reportNull$$$0(20);
                }
                return typeProjection;
            }
        }
        if (typeProjection == null) {
            $$$reportNull$$$0(18);
        }
        return typeProjection;
    }

    @NotNull
    private static TypeProjection projectedTypeForConflictedTypeWithUnsafeVariance(@NotNull KotlinType kotlinType, @NotNull TypeProjection typeProjection, @Nullable TypeParameterDescriptor typeParameterDescriptor, @NotNull TypeProjection typeProjection2) {
        if (kotlinType == null) {
            $$$reportNull$$$0(23);
        }
        if (typeProjection == null) {
            $$$reportNull$$$0(24);
        }
        if (typeProjection2 == null) {
            $$$reportNull$$$0(25);
        }
        if (kotlinType.getAnnotations().hasAnnotation(KotlinBuiltIns.FQ_NAMES.unsafeVariance) == null) {
            if (typeProjection == null) {
                $$$reportNull$$$0(26);
            }
            return typeProjection;
        }
        kotlinType = typeProjection.getType().getConstructor();
        if (kotlinType instanceof NewCapturedTypeConstructor) {
            kotlinType = ((NewCapturedTypeConstructor) kotlinType).getProjection();
            Variance projectionKind = kotlinType.getProjectionKind();
            if (conflictType(typeProjection2.getProjectionKind(), projectionKind) == VarianceConflictType.OUT_IN_IN_POSITION) {
                return new TypeProjectionImpl(kotlinType.getType());
            }
            if (typeParameterDescriptor == null) {
                if (typeProjection == null) {
                    $$$reportNull$$$0(28);
                }
                return typeProjection;
            } else if (conflictType(typeParameterDescriptor.getVariance(), projectionKind) == VarianceConflictType.OUT_IN_IN_POSITION) {
                return new TypeProjectionImpl(kotlinType.getType());
            } else {
                if (typeProjection == null) {
                    $$$reportNull$$$0(29);
                }
                return typeProjection;
            }
        }
        if (typeProjection == null) {
            $$$reportNull$$$0(27);
        }
        return typeProjection;
    }

    @NotNull
    private static Annotations filterOutUnsafeVariance(@NotNull Annotations annotations) {
        if (annotations == null) {
            $$$reportNull$$$0(30);
        }
        if (annotations.hasAnnotation(KotlinBuiltIns.FQ_NAMES.unsafeVariance)) {
            return new FilteredAnnotations(annotations, new Function1<FqName, Boolean>() {
                private static /* synthetic */ void $$$reportNull$$$0(int i) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", new Object[]{"name", "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor$1", "invoke"}));
                }

                public Boolean invoke(@NotNull FqName fqName) {
                    if (fqName == null) {
                        AnonymousClass1.$$$reportNull$$$0(0);
                    }
                    return Boolean.valueOf(fqName.equals(KotlinBuiltIns.FQ_NAMES.unsafeVariance) ^ 1);
                }
            });
        }
        if (annotations == null) {
            $$$reportNull$$$0(31);
        }
        return annotations;
    }

    private TypeProjection substituteCompoundType(TypeProjection typeProjection, int i) throws SubstitutionException {
        KotlinType type = typeProjection.getType();
        Variance projectionKind = typeProjection.getProjectionKind();
        if (type.getConstructor().getDeclarationDescriptor() instanceof TypeParameterDescriptor) {
            return typeProjection;
        }
        typeProjection = null;
        KotlinType abbreviation = SpecialTypesKt.getAbbreviation(type);
        if (abbreviation != null) {
            typeProjection = substitute(abbreviation, Variance.INVARIANT);
        }
        i = TypeSubstitutionKt.replace(type, substituteTypeArguments(type.getConstructor().getParameters(), type.getArguments(), i), this.substitution.filterAnnotations(type.getAnnotations()));
        if ((i instanceof SimpleType) && (typeProjection instanceof SimpleType)) {
            i = SpecialTypesKt.withAbbreviation((SimpleType) i, (SimpleType) typeProjection);
        }
        return new TypeProjectionImpl(projectionKind, i);
    }

    private List<TypeProjection> substituteTypeArguments(List<TypeParameterDescriptor> list, List<TypeProjection> list2, int i) throws SubstitutionException {
        List<TypeProjection> arrayList = new ArrayList(list.size());
        Object obj = null;
        for (int i2 = 0; i2 < list.size(); i2++) {
            TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) list.get(i2);
            TypeProjection typeProjection = (TypeProjection) list2.get(i2);
            TypeProjection unsafeSubstitute = unsafeSubstitute(typeProjection, typeParameterDescriptor, i + 1);
            int i3 = AnonymousClass2.$SwitchMap$org$jetbrains$kotlin$types$TypeSubstitutor$VarianceConflictType[conflictType(typeParameterDescriptor.getVariance(), unsafeSubstitute.getProjectionKind()).ordinal()];
            if (i3 == 1 || i3 == 2) {
                unsafeSubstitute = TypeUtils.makeStarProjection(typeParameterDescriptor);
            } else if (i3 == 3) {
                if (!(typeParameterDescriptor.getVariance() == Variance.INVARIANT || unsafeSubstitute.isStarProjection())) {
                    unsafeSubstitute = new TypeProjectionImpl(Variance.INVARIANT, unsafeSubstitute.getType());
                }
            }
            if (unsafeSubstitute != typeProjection) {
                obj = 1;
            }
            arrayList.add(unsafeSubstitute);
        }
        return obj == null ? list2 : arrayList;
    }

    @NotNull
    public static Variance combine(@NotNull Variance variance, @NotNull TypeProjection typeProjection) {
        if (variance == null) {
            $$$reportNull$$$0(32);
        }
        if (typeProjection == null) {
            $$$reportNull$$$0(33);
        }
        if (!typeProjection.isStarProjection()) {
            return combine(variance, typeProjection.getProjectionKind());
        }
        variance = Variance.OUT_VARIANCE;
        if (variance == null) {
            $$$reportNull$$$0(34);
        }
        return variance;
    }

    @NotNull
    public static Variance combine(@NotNull Variance variance, @NotNull Variance variance2) {
        if (variance == null) {
            $$$reportNull$$$0(35);
        }
        if (variance2 == null) {
            $$$reportNull$$$0(36);
        }
        Variance variance3 = Variance.INVARIANT;
        if (variance == variance3) {
            if (variance2 == null) {
                $$$reportNull$$$0(37);
            }
            return variance2;
        } else if (variance2 == variance3) {
            if (variance == null) {
                $$$reportNull$$$0(38);
            }
            return variance;
        } else if (variance == variance2) {
            if (variance2 == null) {
                $$$reportNull$$$0(39);
            }
            return variance2;
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Variance conflict: type parameter variance '");
            stringBuilder.append(variance);
            stringBuilder.append("' and ");
            stringBuilder.append("projection kind '");
            stringBuilder.append(variance2);
            stringBuilder.append("' cannot be combined");
            throw new AssertionError(stringBuilder.toString());
        }
    }

    private static VarianceConflictType conflictType(Variance variance, Variance variance2) {
        if (variance == Variance.IN_VARIANCE && variance2 == Variance.OUT_VARIANCE) {
            return VarianceConflictType.OUT_IN_IN_POSITION;
        }
        if (variance == Variance.OUT_VARIANCE && variance2 == Variance.IN_VARIANCE) {
            return VarianceConflictType.IN_IN_OUT_POSITION;
        }
        return VarianceConflictType.NO_CONFLICT;
    }

    private static void assertRecursionDepth(int i, TypeProjection typeProjection, TypeSubstitution typeSubstitution) {
        if (i > 100) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Recursion too deep. Most likely infinite loop while substituting ");
            stringBuilder.append(safeToString(typeProjection));
            stringBuilder.append("; substitution: ");
            stringBuilder.append(safeToString(typeSubstitution));
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    private static String safeToString(Object obj) {
        try {
            return obj.toString();
        } catch (Object obj2) {
            if (ExceptionUtilsKt.isProcessCanceledException(obj2)) {
                RuntimeException runtimeException = (RuntimeException) obj2;
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("[Exception while computing toString(): ");
                stringBuilder.append(obj2);
                stringBuilder.append("]");
                return stringBuilder.toString();
            }
        }
    }
}
