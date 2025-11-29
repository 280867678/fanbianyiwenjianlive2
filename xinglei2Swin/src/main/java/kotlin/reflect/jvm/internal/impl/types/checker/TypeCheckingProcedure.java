package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.TypeCapabilitiesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class TypeCheckingProcedure {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final TypeCheckingProcedureCallbacks constraints;

    /* renamed from: kotlin.reflect.jvm.internal.impl.types.checker.TypeCheckingProcedure$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$jetbrains$kotlin$types$Variance = new int[Variance.values().length];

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
            r0 = kotlin.reflect.jvm.internal.impl.types.Variance.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$org$jetbrains$kotlin$types$Variance = r0;
            r0 = $SwitchMap$org$jetbrains$kotlin$types$Variance;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = kotlin.reflect.jvm.internal.impl.types.Variance.INVARIANT;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$org$jetbrains$kotlin$types$Variance;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = kotlin.reflect.jvm.internal.impl.types.Variance.IN_VARIANCE;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$org$jetbrains$kotlin$types$Variance;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = kotlin.reflect.jvm.internal.impl.types.Variance.OUT_VARIANCE;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.types.checker.TypeCheckingProcedure.1.<clinit>():void");
        }
    }

    public enum EnrichedProjectionKind {
        IN,
        OUT,
        INV,
        STAR;

        @NotNull
        public static EnrichedProjectionKind fromVariance(@NotNull Variance variance) {
            if (variance == null) {
                $$$reportNull$$$0(0);
            }
            variance = AnonymousClass1.$SwitchMap$org$jetbrains$kotlin$types$Variance[variance.ordinal()];
            if (variance == 1) {
                variance = INV;
                if (variance == null) {
                    $$$reportNull$$$0(1);
                }
                return variance;
            } else if (variance == 2) {
                variance = IN;
                if (variance == null) {
                    $$$reportNull$$$0(2);
                }
                return variance;
            } else if (variance == 3) {
                variance = OUT;
                if (variance == null) {
                    $$$reportNull$$$0(3);
                }
                return variance;
            } else {
                throw new IllegalStateException("Unknown variance");
            }
        }
    }

    private static /* synthetic */ void $$$reportNull$$$0(int i) {
        String str = (i == 7 || i == 10) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        int i2 = (i == 7 || i == 10) ? 2 : 3;
        Object[] objArr = new Object[i2];
        String str2 = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure";
        switch (i) {
            case 1:
            case 3:
            case 16:
            case 18:
                objArr[0] = "supertype";
                break;
            case 4:
                objArr[0] = "typeCheckingProcedureCallbacks";
                break;
            case 5:
            case 8:
            case 21:
                objArr[0] = "parameter";
                break;
            case 6:
            case 9:
                objArr[0] = "argument";
                break;
            case 7:
            case 10:
                objArr[0] = str2;
                break;
            case 11:
                objArr[0] = "type1";
                break;
            case 12:
                objArr[0] = "type2";
                break;
            case 13:
                objArr[0] = "typeParameter";
                break;
            case 14:
                objArr[0] = "typeArgument";
                break;
            case 19:
                objArr[0] = "subtypeArgumentProjection";
                break;
            case 20:
                objArr[0] = "supertypeArgumentProjection";
                break;
            default:
                objArr[0] = "subtype";
                break;
        }
        String str3 = "getInType";
        String str4 = "getOutType";
        if (i == 7) {
            objArr[1] = str4;
        } else if (i != 10) {
            objArr[1] = str2;
        } else {
            objArr[1] = str3;
        }
        switch (i) {
            case 5:
            case 6:
                objArr[2] = str4;
                break;
            case 7:
            case 10:
                break;
            case 8:
            case 9:
                objArr[2] = str3;
                break;
            case 11:
            case 12:
                objArr[2] = "equalTypes";
                break;
            case 13:
            case 14:
                objArr[2] = "getEffectiveProjectionKind";
                break;
            case 15:
            case 16:
                objArr[2] = "isSubtypeOf";
                break;
            case 17:
            case 18:
                objArr[2] = "checkSubtypeForTheSameConstructor";
                break;
            case 19:
            case 20:
            case 21:
                objArr[2] = "capture";
                break;
            default:
                objArr[2] = "findCorrespondingSupertype";
                break;
        }
        str = String.format(str, objArr);
        IllegalArgumentException illegalStateException = (i == 7 || i == 10) ? new IllegalStateException(str) : new IllegalArgumentException(str);
        throw illegalStateException;
    }

    @Nullable
    public static KotlinType findCorrespondingSupertype(@NotNull KotlinType kotlinType, @NotNull KotlinType kotlinType2) {
        if (kotlinType == null) {
            $$$reportNull$$$0(0);
        }
        if (kotlinType2 == null) {
            $$$reportNull$$$0(1);
        }
        return findCorrespondingSupertype(kotlinType, kotlinType2, new TypeCheckerProcedureCallbacksImpl());
    }

    @Nullable
    public static KotlinType findCorrespondingSupertype(@NotNull KotlinType kotlinType, @NotNull KotlinType kotlinType2, @NotNull TypeCheckingProcedureCallbacks typeCheckingProcedureCallbacks) {
        if (kotlinType == null) {
            $$$reportNull$$$0(2);
        }
        if (kotlinType2 == null) {
            $$$reportNull$$$0(3);
        }
        if (typeCheckingProcedureCallbacks == null) {
            $$$reportNull$$$0(4);
        }
        return UtilsKt.findCorrespondingSupertype(kotlinType, kotlinType2, typeCheckingProcedureCallbacks);
    }

    @NotNull
    private static KotlinType getOutType(@NotNull TypeParameterDescriptor typeParameterDescriptor, @NotNull TypeProjection typeProjection) {
        Object obj;
        if (typeParameterDescriptor == null) {
            $$$reportNull$$$0(5);
        }
        if (typeProjection == null) {
            $$$reportNull$$$0(6);
        }
        if (typeProjection.getProjectionKind() != Variance.IN_VARIANCE) {
            if (typeParameterDescriptor.getVariance() != Variance.IN_VARIANCE) {
                obj = null;
                typeParameterDescriptor = obj == null ? DescriptorUtilsKt.getBuiltIns(typeParameterDescriptor).getNullableAnyType() : typeProjection.getType();
                if (typeParameterDescriptor == null) {
                    $$$reportNull$$$0(7);
                }
                return typeParameterDescriptor;
            }
        }
        obj = 1;
        if (obj == null) {
        }
        if (typeParameterDescriptor == null) {
            $$$reportNull$$$0(7);
        }
        return typeParameterDescriptor;
    }

    @NotNull
    private static KotlinType getInType(@NotNull TypeParameterDescriptor typeParameterDescriptor, @NotNull TypeProjection typeProjection) {
        Object obj;
        if (typeParameterDescriptor == null) {
            $$$reportNull$$$0(8);
        }
        if (typeProjection == null) {
            $$$reportNull$$$0(9);
        }
        if (typeProjection.getProjectionKind() != Variance.OUT_VARIANCE) {
            if (typeParameterDescriptor.getVariance() != Variance.OUT_VARIANCE) {
                obj = null;
                typeParameterDescriptor = obj == null ? DescriptorUtilsKt.getBuiltIns(typeParameterDescriptor).getNothingType() : typeProjection.getType();
                if (typeParameterDescriptor == null) {
                    $$$reportNull$$$0(10);
                }
                return typeParameterDescriptor;
            }
        }
        obj = 1;
        if (obj == null) {
        }
        if (typeParameterDescriptor == null) {
            $$$reportNull$$$0(10);
        }
        return typeParameterDescriptor;
    }

    public TypeCheckingProcedure(TypeCheckingProcedureCallbacks typeCheckingProcedureCallbacks) {
        this.constraints = typeCheckingProcedureCallbacks;
    }

    public boolean equalTypes(@NotNull KotlinType kotlinType, @NotNull KotlinType kotlinType2) {
        if (kotlinType == null) {
            $$$reportNull$$$0(11);
        }
        if (kotlinType2 == null) {
            $$$reportNull$$$0(12);
        }
        boolean z = true;
        if (kotlinType == kotlinType2) {
            return true;
        }
        if (FlexibleTypesKt.isFlexible(kotlinType)) {
            if (!FlexibleTypesKt.isFlexible(kotlinType2)) {
                return heterogeneousEquivalence(kotlinType2, kotlinType);
            }
            if (KotlinTypeKt.isError(kotlinType) || KotlinTypeKt.isError(kotlinType2) || !isSubtypeOf(kotlinType, kotlinType2) || isSubtypeOf(kotlinType2, kotlinType) == null) {
                z = false;
            }
            return z;
        } else if (FlexibleTypesKt.isFlexible(kotlinType2)) {
            return heterogeneousEquivalence(kotlinType, kotlinType2);
        } else {
            if (kotlinType.isMarkedNullable() != kotlinType2.isMarkedNullable()) {
                return false;
            }
            if (kotlinType.isMarkedNullable()) {
                return this.constraints.assertEqualTypes(TypeUtils.makeNotNullable(kotlinType), TypeUtils.makeNotNullable(kotlinType2), this);
            }
            TypeConstructor constructor = kotlinType.getConstructor();
            TypeConstructor constructor2 = kotlinType2.getConstructor();
            if (!this.constraints.assertEqualTypeConstructors(constructor, constructor2)) {
                return false;
            }
            kotlinType = kotlinType.getArguments();
            kotlinType2 = kotlinType2.getArguments();
            if (kotlinType.size() != kotlinType2.size()) {
                return false;
            }
            for (int i = 0; i < kotlinType.size(); i++) {
                TypeProjection typeProjection = (TypeProjection) kotlinType.get(i);
                TypeProjection typeProjection2 = (TypeProjection) kotlinType2.get(i);
                if (!typeProjection.isStarProjection() || !typeProjection2.isStarProjection()) {
                    TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) constructor.getParameters().get(i);
                    TypeParameterDescriptor typeParameterDescriptor2 = (TypeParameterDescriptor) constructor2.getParameters().get(i);
                    if (!capture(typeProjection, typeProjection2, typeParameterDescriptor)) {
                        if (getEffectiveProjectionKind(typeParameterDescriptor, typeProjection) != getEffectiveProjectionKind(typeParameterDescriptor2, typeProjection2) || !this.constraints.assertEqualTypes(typeProjection.getType(), typeProjection2.getType(), this)) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }
    }

    protected boolean heterogeneousEquivalence(KotlinType kotlinType, KotlinType kotlinType2) {
        return (!isSubtypeOf(FlexibleTypesKt.asFlexibleType(kotlinType2).getLowerBound(), kotlinType) || isSubtypeOf(kotlinType, FlexibleTypesKt.asFlexibleType(kotlinType2).getUpperBound()) == null) ? null : true;
    }

    public static EnrichedProjectionKind getEffectiveProjectionKind(@NotNull TypeParameterDescriptor typeParameterDescriptor, @NotNull TypeProjection typeProjection) {
        if (typeParameterDescriptor == null) {
            $$$reportNull$$$0(13);
        }
        if (typeProjection == null) {
            $$$reportNull$$$0(14);
        }
        typeParameterDescriptor = typeParameterDescriptor.getVariance();
        typeProjection = typeProjection.getProjectionKind();
        if (typeProjection == Variance.INVARIANT) {
            TypeProjection typeProjection2 = typeProjection;
            typeProjection = typeParameterDescriptor;
            typeParameterDescriptor = typeProjection2;
        }
        if (typeParameterDescriptor == Variance.IN_VARIANCE && typeProjection == Variance.OUT_VARIANCE) {
            return EnrichedProjectionKind.STAR;
        }
        if (typeParameterDescriptor == Variance.OUT_VARIANCE && typeProjection == Variance.IN_VARIANCE) {
            return EnrichedProjectionKind.STAR;
        }
        return EnrichedProjectionKind.fromVariance(typeProjection);
    }

    public boolean isSubtypeOf(@NotNull KotlinType kotlinType, @NotNull KotlinType kotlinType2) {
        if (kotlinType == null) {
            $$$reportNull$$$0(15);
        }
        if (kotlinType2 == null) {
            $$$reportNull$$$0(16);
        }
        if (TypeCapabilitiesKt.sameTypeConstructors(kotlinType, kotlinType2)) {
            if (kotlinType.isMarkedNullable() != null) {
                if (kotlinType2.isMarkedNullable() == null) {
                    kotlinType = null;
                    return kotlinType;
                }
            }
            kotlinType = true;
            return kotlinType;
        }
        KotlinType subtypeRepresentative = TypeCapabilitiesKt.getSubtypeRepresentative(kotlinType);
        KotlinType supertypeRepresentative = TypeCapabilitiesKt.getSupertypeRepresentative(kotlinType2);
        if (subtypeRepresentative == kotlinType) {
            if (supertypeRepresentative == kotlinType2) {
                return isSubtypeOfForRepresentatives(kotlinType, kotlinType2);
            }
        }
        return isSubtypeOf(subtypeRepresentative, supertypeRepresentative);
    }

    private boolean isSubtypeOfForRepresentatives(KotlinType kotlinType, KotlinType kotlinType2) {
        if (!KotlinTypeKt.isError(kotlinType)) {
            if (!KotlinTypeKt.isError(kotlinType2)) {
                if (!kotlinType2.isMarkedNullable() && kotlinType.isMarkedNullable()) {
                    return false;
                }
                if (KotlinBuiltIns.isNothingOrNullableNothing(kotlinType)) {
                    return true;
                }
                KotlinType findCorrespondingSupertype = findCorrespondingSupertype(kotlinType, kotlinType2, this.constraints);
                if (findCorrespondingSupertype == null) {
                    return this.constraints.noCorrespondingSupertype(kotlinType, kotlinType2);
                }
                if (kotlinType2.isMarkedNullable() != null || findCorrespondingSupertype.isMarkedNullable() == null) {
                    return checkSubtypeForTheSameConstructor(findCorrespondingSupertype, kotlinType2);
                }
                return false;
            }
        }
        return true;
    }

    private boolean checkSubtypeForTheSameConstructor(@NotNull KotlinType kotlinType, @NotNull KotlinType kotlinType2) {
        if (kotlinType == null) {
            $$$reportNull$$$0(17);
        }
        if (kotlinType2 == null) {
            $$$reportNull$$$0(18);
        }
        TypeConstructor constructor = kotlinType.getConstructor();
        kotlinType = kotlinType.getArguments();
        kotlinType2 = kotlinType2.getArguments();
        if (kotlinType.size() != kotlinType2.size()) {
            return false;
        }
        List parameters = constructor.getParameters();
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= parameters.size()) {
                return true;
            }
            TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) parameters.get(i);
            TypeProjection typeProjection = (TypeProjection) kotlinType2.get(i);
            TypeProjection typeProjection2 = (TypeProjection) kotlinType.get(i);
            if (!typeProjection.isStarProjection()) {
                if (!capture(typeProjection2, typeProjection, typeParameterDescriptor)) {
                    if (!KotlinTypeKt.isError(typeProjection2.getType())) {
                        if (!KotlinTypeKt.isError(typeProjection.getType())) {
                            z = false;
                        }
                    }
                    if (z || typeParameterDescriptor.getVariance() != Variance.INVARIANT || typeProjection2.getProjectionKind() != Variance.INVARIANT || typeProjection.getProjectionKind() != Variance.INVARIANT) {
                        KotlinType outType = getOutType(typeParameterDescriptor, typeProjection);
                        if (!this.constraints.assertSubtype(getOutType(typeParameterDescriptor, typeProjection2), outType, this)) {
                            return false;
                        }
                        outType = getInType(typeParameterDescriptor, typeProjection);
                        KotlinType inType = getInType(typeParameterDescriptor, typeProjection2);
                        if (!(typeProjection.getProjectionKind() == Variance.OUT_VARIANCE || this.constraints.assertSubtype(outType, inType, this))) {
                            return false;
                        }
                    } else if (!this.constraints.assertEqualTypes(typeProjection2.getType(), typeProjection.getType(), this)) {
                        return false;
                    }
                }
            }
            i++;
        }
    }

    private boolean capture(@NotNull TypeProjection typeProjection, @NotNull TypeProjection typeProjection2, @NotNull TypeParameterDescriptor typeParameterDescriptor) {
        if (typeProjection == null) {
            $$$reportNull$$$0(19);
        }
        if (typeProjection2 == null) {
            $$$reportNull$$$0(20);
        }
        if (typeParameterDescriptor == null) {
            $$$reportNull$$$0(21);
        }
        if (typeParameterDescriptor.getVariance() == Variance.INVARIANT && typeProjection.getProjectionKind() != Variance.INVARIANT && typeProjection2.getProjectionKind() == Variance.INVARIANT) {
            return this.constraints.capture(typeProjection2.getType(), typeProjection);
        }
        return false;
    }
}
