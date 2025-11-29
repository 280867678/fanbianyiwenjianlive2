package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin._Assertions;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeCheckerContext.LowerCapturedTypePolicy;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeCheckerContext.SupertypesPolicy;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeCheckerContext.SupertypesPolicy.LowerIfFlexible;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeCheckerContext.SupertypesPolicy.None;
import kotlin.reflect.jvm.internal.impl.types.model.ArgumentList;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AbstractTypeChecker {
    public static final AbstractTypeChecker INSTANCE = new AbstractTypeChecker();
    @JvmField
    public static boolean RUN_SLOW_ASSERTIONS;

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = new int[TypeVariance.values().length];
        public static final /* synthetic */ int[] $EnumSwitchMapping$1 = new int[LowerCapturedTypePolicy.values().length];

        static {
            $EnumSwitchMapping$0[TypeVariance.INV.ordinal()] = 1;
            $EnumSwitchMapping$0[TypeVariance.OUT.ordinal()] = 2;
            $EnumSwitchMapping$0[TypeVariance.IN.ordinal()] = 3;
            $EnumSwitchMapping$1[LowerCapturedTypePolicy.CHECK_ONLY_LOWER.ordinal()] = 1;
            $EnumSwitchMapping$1[LowerCapturedTypePolicy.CHECK_SUBTYPE_AND_LOWER.ordinal()] = 2;
            $EnumSwitchMapping$1[LowerCapturedTypePolicy.SKIP_LOWER.ordinal()] = 3;
        }
    }

    private AbstractTypeChecker() {
    }

    public static /* synthetic */ boolean isSubtypeOf$default(AbstractTypeChecker abstractTypeChecker, AbstractTypeCheckerContext abstractTypeCheckerContext, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        return abstractTypeChecker.isSubtypeOf(abstractTypeCheckerContext, kotlinTypeMarker, kotlinTypeMarker2, z);
    }

    public final boolean isSubtypeOf(@NotNull AbstractTypeCheckerContext abstractTypeCheckerContext, @NotNull KotlinTypeMarker kotlinTypeMarker, @NotNull KotlinTypeMarker kotlinTypeMarker2, boolean z) {
        Intrinsics.checkNotNullParameter(abstractTypeCheckerContext, "context");
        Intrinsics.checkNotNullParameter(kotlinTypeMarker, "subType");
        Intrinsics.checkNotNullParameter(kotlinTypeMarker2, "superType");
        return kotlinTypeMarker == kotlinTypeMarker2 ? true : INSTANCE.completeIsSubTypeOf(abstractTypeCheckerContext, abstractTypeCheckerContext.prepareType(abstractTypeCheckerContext.refineType(kotlinTypeMarker)), abstractTypeCheckerContext.prepareType(abstractTypeCheckerContext.refineType(kotlinTypeMarker2)), z);
    }

    public final boolean equalTypes(@NotNull AbstractTypeCheckerContext abstractTypeCheckerContext, @NotNull KotlinTypeMarker kotlinTypeMarker, @NotNull KotlinTypeMarker kotlinTypeMarker2) {
        Intrinsics.checkNotNullParameter(abstractTypeCheckerContext, "context");
        Intrinsics.checkNotNullParameter(kotlinTypeMarker, "a");
        Intrinsics.checkNotNullParameter(kotlinTypeMarker2, "b");
        boolean z = true;
        if (kotlinTypeMarker == kotlinTypeMarker2) {
            return true;
        }
        if (INSTANCE.isCommonDenotableType(abstractTypeCheckerContext, kotlinTypeMarker) && INSTANCE.isCommonDenotableType(abstractTypeCheckerContext, kotlinTypeMarker2)) {
            KotlinTypeMarker refineType = abstractTypeCheckerContext.refineType(kotlinTypeMarker);
            KotlinTypeMarker refineType2 = abstractTypeCheckerContext.refineType(kotlinTypeMarker2);
            Object lowerBoundIfFlexible = abstractTypeCheckerContext.lowerBoundIfFlexible(refineType);
            if (!abstractTypeCheckerContext.areEqualTypeConstructors(abstractTypeCheckerContext.typeConstructor(refineType), abstractTypeCheckerContext.typeConstructor(refineType2))) {
                return false;
            }
            if (abstractTypeCheckerContext.argumentsCount(lowerBoundIfFlexible) == 0) {
                if (abstractTypeCheckerContext.hasFlexibleNullability(refineType) == null) {
                    if (abstractTypeCheckerContext.hasFlexibleNullability(refineType2) == null) {
                        if (abstractTypeCheckerContext.isMarkedNullable(lowerBoundIfFlexible) != abstractTypeCheckerContext.isMarkedNullable(abstractTypeCheckerContext.lowerBoundIfFlexible(refineType2))) {
                            z = false;
                        }
                    }
                }
                return z;
            }
        }
        if (!isSubtypeOf$default(INSTANCE, abstractTypeCheckerContext, kotlinTypeMarker, kotlinTypeMarker2, false, 8, null) || isSubtypeOf$default(INSTANCE, abstractTypeCheckerContext, kotlinTypeMarker2, kotlinTypeMarker, false, 8, null) == null) {
            z = false;
        }
        return z;
    }

    private final boolean completeIsSubTypeOf(AbstractTypeCheckerContext abstractTypeCheckerContext, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2, boolean z) {
        Boolean checkSubtypeForSpecialCases = checkSubtypeForSpecialCases(abstractTypeCheckerContext, abstractTypeCheckerContext.lowerBoundIfFlexible(kotlinTypeMarker), abstractTypeCheckerContext.upperBoundIfFlexible(kotlinTypeMarker2));
        if (checkSubtypeForSpecialCases != null) {
            boolean booleanValue = checkSubtypeForSpecialCases.booleanValue();
            abstractTypeCheckerContext.addSubtypeConstraint(kotlinTypeMarker, kotlinTypeMarker2, z);
            return booleanValue;
        }
        z = abstractTypeCheckerContext.addSubtypeConstraint(kotlinTypeMarker, kotlinTypeMarker2, z);
        if (z) {
            return z.booleanValue();
        }
        return isSubtypeOfForSingleClassifierType(abstractTypeCheckerContext, abstractTypeCheckerContext.lowerBoundIfFlexible(kotlinTypeMarker), abstractTypeCheckerContext.upperBoundIfFlexible(kotlinTypeMarker2));
    }

    private final Boolean checkSubtypeForIntegerLiteralType(AbstractTypeCheckerContext abstractTypeCheckerContext, SimpleTypeMarker simpleTypeMarker, SimpleTypeMarker simpleTypeMarker2) {
        if (!abstractTypeCheckerContext.isIntegerLiteralType(simpleTypeMarker) && !abstractTypeCheckerContext.isIntegerLiteralType(simpleTypeMarker2)) {
            return null;
        }
        AbstractTypeChecker$checkSubtypeForIntegerLiteralType$1 abstractTypeChecker$checkSubtypeForIntegerLiteralType$1 = new AbstractTypeChecker$checkSubtypeForIntegerLiteralType$1(abstractTypeCheckerContext);
        if (abstractTypeCheckerContext.isIntegerLiteralType(simpleTypeMarker) && abstractTypeCheckerContext.isIntegerLiteralType(simpleTypeMarker2)) {
            return Boolean.valueOf(true);
        }
        if (abstractTypeCheckerContext.isIntegerLiteralType(simpleTypeMarker)) {
            if (abstractTypeChecker$checkSubtypeForIntegerLiteralType$1.invoke(simpleTypeMarker, simpleTypeMarker2, (boolean) null) != null) {
                return Boolean.valueOf(true);
            }
        } else if (!(abstractTypeCheckerContext.isIntegerLiteralType(simpleTypeMarker2) == null || abstractTypeChecker$checkSubtypeForIntegerLiteralType$1.invoke(simpleTypeMarker2, simpleTypeMarker, true) == null)) {
            return Boolean.valueOf(true);
        }
        return null;
    }

    private final boolean hasNothingSupertype(AbstractTypeCheckerContext abstractTypeCheckerContext, SimpleTypeMarker simpleTypeMarker) {
        TypeConstructorMarker typeConstructor = abstractTypeCheckerContext.typeConstructor(simpleTypeMarker);
        if (abstractTypeCheckerContext.isClassTypeConstructor(typeConstructor)) {
            return abstractTypeCheckerContext.isNothingConstructor(typeConstructor);
        }
        boolean z = true;
        if (!abstractTypeCheckerContext.isNothingConstructor(abstractTypeCheckerContext.typeConstructor(simpleTypeMarker))) {
            abstractTypeCheckerContext.initialize();
            ArrayDeque supertypesDeque = abstractTypeCheckerContext.getSupertypesDeque();
            Intrinsics.checkNotNull(supertypesDeque);
            Iterable supertypesSet = abstractTypeCheckerContext.getSupertypesSet();
            Intrinsics.checkNotNull(supertypesSet);
            supertypesDeque.push(simpleTypeMarker);
            loop0:
            while ((supertypesDeque.isEmpty() ^ 1) != 0) {
                if (supertypesSet.size() <= 1000) {
                    SimpleTypeMarker simpleTypeMarker2 = (SimpleTypeMarker) supertypesDeque.pop();
                    Intrinsics.checkNotNullExpressionValue(simpleTypeMarker2, "current");
                    if (supertypesSet.add(simpleTypeMarker2)) {
                        SupertypesPolicy supertypesPolicy;
                        if (abstractTypeCheckerContext.isClassType(simpleTypeMarker2)) {
                            supertypesPolicy = None.INSTANCE;
                        } else {
                            supertypesPolicy = LowerIfFlexible.INSTANCE;
                        }
                        if ((Intrinsics.areEqual((Object) supertypesPolicy, None.INSTANCE) ^ 1) == 0) {
                            supertypesPolicy = null;
                        }
                        if (supertypesPolicy != null) {
                            for (KotlinTypeMarker transformType : abstractTypeCheckerContext.supertypes(abstractTypeCheckerContext.typeConstructor(simpleTypeMarker2))) {
                                SimpleTypeMarker transformType2 = supertypesPolicy.transformType(abstractTypeCheckerContext, transformType);
                                if (abstractTypeCheckerContext.isNothingConstructor(abstractTypeCheckerContext.typeConstructor(transformType2))) {
                                    abstractTypeCheckerContext.clear();
                                    break loop0;
                                }
                                supertypesDeque.add(transformType2);
                            }
                            continue;
                        } else {
                            continue;
                        }
                    }
                } else {
                    abstractTypeCheckerContext = new StringBuilder();
                    abstractTypeCheckerContext.append("Too many supertypes for type: ");
                    abstractTypeCheckerContext.append(simpleTypeMarker);
                    abstractTypeCheckerContext.append(". Supertypes = ");
                    abstractTypeCheckerContext.append(CollectionsKt___CollectionsKt.joinToString$default(supertypesSet, null, null, null, 0, null, null, 63, null));
                    throw new IllegalStateException(abstractTypeCheckerContext.toString().toString());
                }
            }
            abstractTypeCheckerContext.clear();
            z = false;
        }
        return z;
    }

    private final boolean isSubtypeOfForSingleClassifierType(AbstractTypeCheckerContext abstractTypeCheckerContext, SimpleTypeMarker simpleTypeMarker, SimpleTypeMarker simpleTypeMarker2) {
        StringBuilder stringBuilder;
        AbstractTypeChecker abstractTypeChecker = this;
        AbstractTypeCheckerContext abstractTypeCheckerContext2 = abstractTypeCheckerContext;
        SimpleTypeMarker simpleTypeMarker3 = simpleTypeMarker;
        SimpleTypeMarker simpleTypeMarker4 = simpleTypeMarker2;
        if (RUN_SLOW_ASSERTIONS) {
            Object obj;
            if (!(abstractTypeCheckerContext.isSingleClassifierType(simpleTypeMarker) || abstractTypeCheckerContext2.isIntersection(abstractTypeCheckerContext.typeConstructor(simpleTypeMarker)))) {
                if (!abstractTypeCheckerContext.isAllowedTypeVariable(simpleTypeMarker)) {
                    obj = null;
                    if (_Assertions.ENABLED) {
                        if (obj != null) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("Not singleClassifierType and not intersection subType: ");
                            stringBuilder.append(simpleTypeMarker3);
                            throw new AssertionError(stringBuilder.toString());
                        }
                    }
                    if (!abstractTypeCheckerContext2.isSingleClassifierType(simpleTypeMarker4)) {
                        if (abstractTypeCheckerContext2.isAllowedTypeVariable(simpleTypeMarker4)) {
                            obj = null;
                            if (_Assertions.ENABLED) {
                                if (obj == null) {
                                    stringBuilder = new StringBuilder();
                                    stringBuilder.append("Not singleClassifierType superType: ");
                                    stringBuilder.append(simpleTypeMarker4);
                                    throw new AssertionError(stringBuilder.toString());
                                }
                            }
                        }
                    }
                    obj = 1;
                    if (_Assertions.ENABLED) {
                        if (obj == null) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("Not singleClassifierType superType: ");
                            stringBuilder.append(simpleTypeMarker4);
                            throw new AssertionError(stringBuilder.toString());
                        }
                    }
                }
            }
            obj = 1;
            if (_Assertions.ENABLED) {
                if (obj != null) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Not singleClassifierType and not intersection subType: ");
                    stringBuilder.append(simpleTypeMarker3);
                    throw new AssertionError(stringBuilder.toString());
                }
            }
            if (abstractTypeCheckerContext2.isSingleClassifierType(simpleTypeMarker4)) {
                if (abstractTypeCheckerContext2.isAllowedTypeVariable(simpleTypeMarker4)) {
                    obj = null;
                    if (_Assertions.ENABLED) {
                        if (obj == null) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("Not singleClassifierType superType: ");
                            stringBuilder.append(simpleTypeMarker4);
                            throw new AssertionError(stringBuilder.toString());
                        }
                    }
                }
            }
            obj = 1;
            if (_Assertions.ENABLED) {
                if (obj == null) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Not singleClassifierType superType: ");
                    stringBuilder.append(simpleTypeMarker4);
                    throw new AssertionError(stringBuilder.toString());
                }
            }
        }
        if (!AbstractNullabilityChecker.INSTANCE.isPossibleSubtype(abstractTypeCheckerContext2, simpleTypeMarker3, simpleTypeMarker4)) {
            return false;
        }
        Boolean checkSubtypeForIntegerLiteralType = checkSubtypeForIntegerLiteralType(abstractTypeCheckerContext2, abstractTypeCheckerContext.lowerBoundIfFlexible(simpleTypeMarker), abstractTypeCheckerContext2.upperBoundIfFlexible(simpleTypeMarker4));
        if (checkSubtypeForIntegerLiteralType != null) {
            boolean booleanValue = checkSubtypeForIntegerLiteralType.booleanValue();
            AbstractTypeCheckerContext.addSubtypeConstraint$default(abstractTypeCheckerContext, simpleTypeMarker, simpleTypeMarker2, false, 4, null);
            return booleanValue;
        }
        TypeConstructorMarker typeConstructor = abstractTypeCheckerContext2.typeConstructor(simpleTypeMarker4);
        if ((abstractTypeCheckerContext2.isEqualTypeConstructors(abstractTypeCheckerContext.typeConstructor(simpleTypeMarker), typeConstructor) && abstractTypeCheckerContext2.parametersCount(typeConstructor) == 0) || abstractTypeCheckerContext2.isAnyConstructor(abstractTypeCheckerContext2.typeConstructor(simpleTypeMarker4))) {
            return true;
        }
        List<SimpleTypeMarker> findCorrespondingSupertypes = findCorrespondingSupertypes(abstractTypeCheckerContext2, simpleTypeMarker3, typeConstructor);
        int size = findCorrespondingSupertypes.size();
        if (size == 0) {
            return hasNothingSupertype(abstractTypeCheckerContext, simpleTypeMarker);
        }
        if (size == 1) {
            return isSubtypeForSameConstructor(abstractTypeCheckerContext2, abstractTypeCheckerContext2.asArgumentList((SimpleTypeMarker) CollectionsKt___CollectionsKt.first((List) findCorrespondingSupertypes)), simpleTypeMarker4);
        }
        Object argumentList = new ArgumentList(abstractTypeCheckerContext2.parametersCount(typeConstructor));
        int parametersCount = abstractTypeCheckerContext2.parametersCount(typeConstructor);
        Object obj2 = null;
        for (int i = 0; i < parametersCount; i++) {
            Object arrayList;
            TypeArgumentMarker argumentOrNull;
            KotlinTypeMarker type;
            if (obj2 == null) {
                if (abstractTypeCheckerContext2.getVariance(abstractTypeCheckerContext2.getParameter(typeConstructor, i)) == TypeVariance.OUT) {
                    obj2 = null;
                    if (obj2 != null) {
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(findCorrespondingSupertypes, 10));
                        for (SimpleTypeMarker simpleTypeMarker5 : findCorrespondingSupertypes) {
                            argumentOrNull = abstractTypeCheckerContext2.getArgumentOrNull(simpleTypeMarker5, i);
                            if (argumentOrNull == null) {
                                if ((abstractTypeCheckerContext2.getVariance(argumentOrNull) != TypeVariance.INV ? 1 : null) != null) {
                                    argumentOrNull = null;
                                }
                                if (argumentOrNull != null) {
                                    type = abstractTypeCheckerContext2.getType(argumentOrNull);
                                    if (type != null) {
                                        arrayList.add(type);
                                    }
                                }
                            }
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("Incorrect type: ");
                            stringBuilder.append(simpleTypeMarker5);
                            stringBuilder.append(", subType: ");
                            stringBuilder.append(simpleTypeMarker3);
                            stringBuilder.append(", superType: ");
                            stringBuilder.append(simpleTypeMarker4);
                            throw new IllegalStateException(stringBuilder.toString().toString());
                        }
                        argumentList.add(abstractTypeCheckerContext2.asTypeArgument(abstractTypeCheckerContext2.intersectTypes(arrayList)));
                    }
                }
            }
            obj2 = 1;
            if (obj2 != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(findCorrespondingSupertypes, 10));
                for (SimpleTypeMarker simpleTypeMarker52 : findCorrespondingSupertypes) {
                    argumentOrNull = abstractTypeCheckerContext2.getArgumentOrNull(simpleTypeMarker52, i);
                    if (argumentOrNull == null) {
                        if (abstractTypeCheckerContext2.getVariance(argumentOrNull) != TypeVariance.INV) {
                        }
                        if ((abstractTypeCheckerContext2.getVariance(argumentOrNull) != TypeVariance.INV ? 1 : null) != null) {
                            argumentOrNull = null;
                        }
                        if (argumentOrNull != null) {
                            type = abstractTypeCheckerContext2.getType(argumentOrNull);
                            if (type != null) {
                                arrayList.add(type);
                            }
                        }
                    }
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Incorrect type: ");
                    stringBuilder.append(simpleTypeMarker52);
                    stringBuilder.append(", subType: ");
                    stringBuilder.append(simpleTypeMarker3);
                    stringBuilder.append(", superType: ");
                    stringBuilder.append(simpleTypeMarker4);
                    throw new IllegalStateException(stringBuilder.toString().toString());
                }
                argumentList.add(abstractTypeCheckerContext2.asTypeArgument(abstractTypeCheckerContext2.intersectTypes(arrayList)));
            }
        }
        if (obj2 == null && isSubtypeForSameConstructor(abstractTypeCheckerContext2, argumentList, simpleTypeMarker4)) {
            return true;
        }
        boolean z;
        if (!((findCorrespondingSupertypes instanceof Collection) && findCorrespondingSupertypes.isEmpty())) {
            for (SimpleTypeMarker asArgumentList : findCorrespondingSupertypes) {
                if (INSTANCE.isSubtypeForSameConstructor(abstractTypeCheckerContext2, abstractTypeCheckerContext2.asArgumentList(asArgumentList), simpleTypeMarker4)) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        return z;
    }

    public final boolean isSubtypeForSameConstructor(@NotNull AbstractTypeCheckerContext abstractTypeCheckerContext, @NotNull TypeArgumentListMarker typeArgumentListMarker, @NotNull SimpleTypeMarker simpleTypeMarker) {
        AbstractTypeChecker abstractTypeChecker;
        AbstractTypeCheckerContext abstractTypeCheckerContext2 = abstractTypeCheckerContext;
        TypeArgumentListMarker typeArgumentListMarker2 = typeArgumentListMarker;
        SimpleTypeMarker simpleTypeMarker2 = simpleTypeMarker;
        Intrinsics.checkNotNullParameter(abstractTypeCheckerContext2, "$this$isSubtypeForSameConstructor");
        Intrinsics.checkNotNullParameter(typeArgumentListMarker2, "capturedSubArguments");
        Intrinsics.checkNotNullParameter(simpleTypeMarker2, "superType");
        TypeConstructorMarker typeConstructor = abstractTypeCheckerContext2.typeConstructor(simpleTypeMarker2);
        int parametersCount = abstractTypeCheckerContext2.parametersCount(typeConstructor);
        for (int i = 0; i < parametersCount; i++) {
            TypeArgumentMarker argument = abstractTypeCheckerContext2.getArgument(simpleTypeMarker2, i);
            if (abstractTypeCheckerContext2.isStarProjection(argument)) {
                abstractTypeChecker = this;
            } else {
                StringBuilder stringBuilder;
                KotlinTypeMarker type = abstractTypeCheckerContext2.getType(argument);
                TypeArgumentMarker typeArgumentMarker = abstractTypeCheckerContext2.get(typeArgumentListMarker2, i);
                Object obj = abstractTypeCheckerContext2.getVariance(typeArgumentMarker) == TypeVariance.INV ? 1 : null;
                if (_Assertions.ENABLED) {
                    if (obj == null) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Incorrect sub argument: ");
                        stringBuilder.append(typeArgumentMarker);
                        throw new AssertionError(stringBuilder.toString());
                    }
                }
                KotlinTypeMarker type2 = abstractTypeCheckerContext2.getType(typeArgumentMarker);
                Enum effectiveVariance = effectiveVariance(abstractTypeCheckerContext2.getVariance(abstractTypeCheckerContext2.getParameter(typeConstructor, i)), abstractTypeCheckerContext2.getVariance(argument));
                if (effectiveVariance == null) {
                    return abstractTypeCheckerContext.isErrorTypeEqualsToAnything();
                }
                if (abstractTypeCheckerContext.argumentsDepth <= 100) {
                    boolean equalTypes;
                    abstractTypeCheckerContext2.argumentsDepth = abstractTypeCheckerContext.argumentsDepth + 1;
                    int i2 = WhenMappings.$EnumSwitchMapping$0[effectiveVariance.ordinal()];
                    if (i2 == 1) {
                        equalTypes = INSTANCE.equalTypes(abstractTypeCheckerContext2, type2, type);
                    } else if (i2 == 2) {
                        equalTypes = isSubtypeOf$default(INSTANCE, abstractTypeCheckerContext, type2, type, false, 8, null);
                    } else if (i2 == 3) {
                        equalTypes = isSubtypeOf$default(INSTANCE, abstractTypeCheckerContext, type, type2, false, 8, null);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                    abstractTypeCheckerContext2.argumentsDepth = abstractTypeCheckerContext.argumentsDepth - 1;
                    if (!equalTypes) {
                        return false;
                    }
                } else {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Arguments depth is too high. Some related argument: ");
                    stringBuilder.append(type2);
                    throw new IllegalStateException(stringBuilder.toString().toString());
                }
            }
        }
        abstractTypeChecker = this;
        return true;
    }

    private final boolean isCommonDenotableType(AbstractTypeCheckerContext abstractTypeCheckerContext, KotlinTypeMarker kotlinTypeMarker) {
        return (!abstractTypeCheckerContext.isDenotable(abstractTypeCheckerContext.typeConstructor(kotlinTypeMarker)) || abstractTypeCheckerContext.isDynamic(kotlinTypeMarker) || abstractTypeCheckerContext.isDefinitelyNotNullType(kotlinTypeMarker) || Intrinsics.areEqual(abstractTypeCheckerContext.typeConstructor(abstractTypeCheckerContext.lowerBoundIfFlexible(kotlinTypeMarker)), abstractTypeCheckerContext.typeConstructor(abstractTypeCheckerContext.upperBoundIfFlexible(kotlinTypeMarker))) == null) ? null : true;
    }

    @Nullable
    public final TypeVariance effectiveVariance(@NotNull TypeVariance typeVariance, @NotNull TypeVariance typeVariance2) {
        Intrinsics.checkNotNullParameter(typeVariance, "declared");
        Intrinsics.checkNotNullParameter(typeVariance2, "useSite");
        TypeVariance typeVariance3 = TypeVariance.INV;
        if (typeVariance == typeVariance3) {
            return typeVariance2;
        }
        return (typeVariance2 == typeVariance3 || typeVariance == typeVariance2) ? typeVariance : null;
    }

    private final Boolean checkSubtypeForSpecialCases(AbstractTypeCheckerContext abstractTypeCheckerContext, SimpleTypeMarker simpleTypeMarker, SimpleTypeMarker simpleTypeMarker2) {
        AbstractTypeCheckerContext abstractTypeCheckerContext2 = abstractTypeCheckerContext;
        SimpleTypeMarker simpleTypeMarker3 = simpleTypeMarker;
        SimpleTypeMarker simpleTypeMarker4 = simpleTypeMarker2;
        boolean isError = abstractTypeCheckerContext.isError(simpleTypeMarker);
        boolean z = true;
        Boolean valueOf = Boolean.valueOf(true);
        if (!isError) {
            if (!abstractTypeCheckerContext.isError(simpleTypeMarker4)) {
                if (!abstractTypeCheckerContext.isStubType(simpleTypeMarker)) {
                    if (!abstractTypeCheckerContext.isStubType(simpleTypeMarker4)) {
                        CapturedTypeMarker asCapturedType = abstractTypeCheckerContext.asCapturedType(simpleTypeMarker4);
                        KotlinTypeMarker lowerType = asCapturedType != null ? abstractTypeCheckerContext.lowerType(asCapturedType) : null;
                        if (!(asCapturedType == null || lowerType == null)) {
                            int i = WhenMappings.$EnumSwitchMapping$1[abstractTypeCheckerContext.getLowerCapturedTypePolicy(simpleTypeMarker3, asCapturedType).ordinal()];
                            if (i == 1) {
                                return Boolean.valueOf(isSubtypeOf$default(this, abstractTypeCheckerContext, simpleTypeMarker, lowerType, false, 8, null));
                            }
                            if (i == 2) {
                                if (isSubtypeOf$default(this, abstractTypeCheckerContext, simpleTypeMarker, lowerType, false, 8, null)) {
                                    return valueOf;
                                }
                            }
                        }
                        TypeConstructorMarker typeConstructor = abstractTypeCheckerContext.typeConstructor(simpleTypeMarker4);
                        if (!abstractTypeCheckerContext.isIntersection(typeConstructor)) {
                            return null;
                        }
                        int isMarkedNullable = abstractTypeCheckerContext.isMarkedNullable(simpleTypeMarker4) ^ 1;
                        if (_Assertions.ENABLED) {
                            if (isMarkedNullable == 0) {
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("Intersection type should not be marked nullable!: ");
                                stringBuilder.append(simpleTypeMarker4);
                                throw new AssertionError(stringBuilder.toString());
                            }
                        }
                        Iterable<KotlinTypeMarker> supertypes = abstractTypeCheckerContext.supertypes(typeConstructor);
                        if (!(supertypes instanceof Collection) || !supertypes.isEmpty()) {
                            for (KotlinTypeMarker lowerType2 : supertypes) {
                                if (!isSubtypeOf$default(INSTANCE, abstractTypeCheckerContext, simpleTypeMarker, lowerType2, false, 8, null)) {
                                    z = false;
                                    break;
                                }
                            }
                        }
                        return Boolean.valueOf(z);
                    }
                }
                return Boolean.valueOf(abstractTypeCheckerContext.isStubTypeEqualsToAnything());
            }
        }
        if (abstractTypeCheckerContext.isErrorTypeEqualsToAnything()) {
            return valueOf;
        }
        if (!abstractTypeCheckerContext.isMarkedNullable(simpleTypeMarker) || abstractTypeCheckerContext.isMarkedNullable(simpleTypeMarker4)) {
            return Boolean.valueOf(AbstractStrictEqualityTypeChecker.INSTANCE.strictEqualTypes(abstractTypeCheckerContext, abstractTypeCheckerContext.withNullability(simpleTypeMarker3, false), abstractTypeCheckerContext.withNullability(simpleTypeMarker4, false)));
        }
        return Boolean.valueOf(false);
    }

    private final List<SimpleTypeMarker> collectAllSupertypesWithGivenTypeConstructor(AbstractTypeCheckerContext abstractTypeCheckerContext, SimpleTypeMarker simpleTypeMarker, TypeConstructorMarker typeConstructorMarker) {
        List<SimpleTypeMarker> fastCorrespondingSupertypes = abstractTypeCheckerContext.fastCorrespondingSupertypes(simpleTypeMarker, typeConstructorMarker);
        if (fastCorrespondingSupertypes != null) {
            return fastCorrespondingSupertypes;
        }
        if (!abstractTypeCheckerContext.isClassTypeConstructor(typeConstructorMarker) && abstractTypeCheckerContext.isClassType(simpleTypeMarker)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (abstractTypeCheckerContext.isCommonFinalClassConstructor(typeConstructorMarker)) {
            if (abstractTypeCheckerContext.areEqualTypeConstructors(abstractTypeCheckerContext.typeConstructor(simpleTypeMarker), typeConstructorMarker) != null) {
                Object captureFromArguments = abstractTypeCheckerContext.captureFromArguments(simpleTypeMarker, CaptureStatus.FOR_SUBTYPING);
                if (captureFromArguments == null) {
                    captureFromArguments = simpleTypeMarker;
                }
                abstractTypeCheckerContext = CollectionsKt__CollectionsJVMKt.listOf(captureFromArguments);
            } else {
                abstractTypeCheckerContext = CollectionsKt__CollectionsKt.emptyList();
            }
            return abstractTypeCheckerContext;
        }
        fastCorrespondingSupertypes = new SmartList();
        abstractTypeCheckerContext.initialize();
        ArrayDeque supertypesDeque = abstractTypeCheckerContext.getSupertypesDeque();
        Intrinsics.checkNotNull(supertypesDeque);
        Iterable supertypesSet = abstractTypeCheckerContext.getSupertypesSet();
        Intrinsics.checkNotNull(supertypesSet);
        supertypesDeque.push(simpleTypeMarker);
        while ((supertypesDeque.isEmpty() ^ 1) != 0) {
            if (supertypesSet.size() <= 1000) {
                SimpleTypeMarker simpleTypeMarker2 = (SimpleTypeMarker) supertypesDeque.pop();
                Intrinsics.checkNotNullExpressionValue(simpleTypeMarker2, "current");
                if (supertypesSet.add(simpleTypeMarker2)) {
                    SupertypesPolicy supertypesPolicy;
                    SimpleTypeMarker captureFromArguments2 = abstractTypeCheckerContext.captureFromArguments(simpleTypeMarker2, CaptureStatus.FOR_SUBTYPING);
                    if (captureFromArguments2 == null) {
                        captureFromArguments2 = simpleTypeMarker2;
                    }
                    if (abstractTypeCheckerContext.areEqualTypeConstructors(abstractTypeCheckerContext.typeConstructor(captureFromArguments2), typeConstructorMarker)) {
                        fastCorrespondingSupertypes.add(captureFromArguments2);
                        supertypesPolicy = None.INSTANCE;
                    } else if (abstractTypeCheckerContext.argumentsCount(captureFromArguments2) == 0) {
                        supertypesPolicy = LowerIfFlexible.INSTANCE;
                    } else {
                        supertypesPolicy = abstractTypeCheckerContext.substitutionSupertypePolicy(captureFromArguments2);
                    }
                    if ((Intrinsics.areEqual((Object) supertypesPolicy, None.INSTANCE) ^ 1) == 0) {
                        supertypesPolicy = null;
                    }
                    if (supertypesPolicy != null) {
                        for (KotlinTypeMarker transformType : abstractTypeCheckerContext.supertypes(abstractTypeCheckerContext.typeConstructor(simpleTypeMarker2))) {
                            supertypesDeque.add(supertypesPolicy.transformType(abstractTypeCheckerContext, transformType));
                        }
                    }
                }
            } else {
                abstractTypeCheckerContext = new StringBuilder();
                abstractTypeCheckerContext.append("Too many supertypes for type: ");
                abstractTypeCheckerContext.append(simpleTypeMarker);
                abstractTypeCheckerContext.append(". Supertypes = ");
                abstractTypeCheckerContext.append(CollectionsKt___CollectionsKt.joinToString$default(supertypesSet, null, null, null, 0, null, null, 63, null));
                throw new IllegalStateException(abstractTypeCheckerContext.toString().toString());
            }
        }
        abstractTypeCheckerContext.clear();
        return fastCorrespondingSupertypes;
    }

    private final List<SimpleTypeMarker> collectAndFilter(AbstractTypeCheckerContext abstractTypeCheckerContext, SimpleTypeMarker simpleTypeMarker, TypeConstructorMarker typeConstructorMarker) {
        return selectOnlyPureKotlinSupertypes(abstractTypeCheckerContext, collectAllSupertypesWithGivenTypeConstructor(abstractTypeCheckerContext, simpleTypeMarker, typeConstructorMarker));
    }

    private final List<SimpleTypeMarker> selectOnlyPureKotlinSupertypes(AbstractTypeCheckerContext abstractTypeCheckerContext, List<? extends SimpleTypeMarker> list) {
        if (list.size() < 2) {
            return list;
        }
        Collection arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            int i = 1;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            TypeArgumentListMarker asArgumentList = abstractTypeCheckerContext.asArgumentList((SimpleTypeMarker) next);
            int size = abstractTypeCheckerContext.size(asArgumentList);
            for (int i2 = 0; i2 < size; i2++) {
                if ((abstractTypeCheckerContext.asFlexibleType(abstractTypeCheckerContext.getType(abstractTypeCheckerContext.get(asArgumentList, i2))) == null ? 1 : null) == null) {
                    i = 0;
                    break;
                }
            }
            if (i != 0) {
                arrayList.add(next);
            }
        }
        if ((arrayList.isEmpty() ^ 1) != null) {
            list = arrayList;
        }
        return list;
    }

    @NotNull
    public final List<SimpleTypeMarker> findCorrespondingSupertypes(@NotNull AbstractTypeCheckerContext abstractTypeCheckerContext, @NotNull SimpleTypeMarker simpleTypeMarker, @NotNull TypeConstructorMarker typeConstructorMarker) {
        Intrinsics.checkNotNullParameter(abstractTypeCheckerContext, "$this$findCorrespondingSupertypes");
        Intrinsics.checkNotNullParameter(simpleTypeMarker, "subType");
        Intrinsics.checkNotNullParameter(typeConstructorMarker, "superConstructor");
        if (abstractTypeCheckerContext.isClassType(simpleTypeMarker)) {
            return collectAndFilter(abstractTypeCheckerContext, simpleTypeMarker, typeConstructorMarker);
        }
        if (!abstractTypeCheckerContext.isClassTypeConstructor(typeConstructorMarker) && !abstractTypeCheckerContext.isIntegerLiteralTypeConstructor(typeConstructorMarker)) {
            return collectAllSupertypesWithGivenTypeConstructor(abstractTypeCheckerContext, simpleTypeMarker, typeConstructorMarker);
        }
        Iterable<SimpleTypeMarker> smartList = new SmartList();
        abstractTypeCheckerContext.initialize();
        ArrayDeque supertypesDeque = abstractTypeCheckerContext.getSupertypesDeque();
        Intrinsics.checkNotNull(supertypesDeque);
        Iterable supertypesSet = abstractTypeCheckerContext.getSupertypesSet();
        Intrinsics.checkNotNull(supertypesSet);
        supertypesDeque.push(simpleTypeMarker);
        while ((supertypesDeque.isEmpty() ^ 1) != 0) {
            if (supertypesSet.size() <= 1000) {
                SimpleTypeMarker simpleTypeMarker2 = (SimpleTypeMarker) supertypesDeque.pop();
                Intrinsics.checkNotNullExpressionValue(simpleTypeMarker2, "current");
                if (supertypesSet.add(simpleTypeMarker2)) {
                    SupertypesPolicy supertypesPolicy;
                    if (abstractTypeCheckerContext.isClassType(simpleTypeMarker2)) {
                        smartList.add(simpleTypeMarker2);
                        supertypesPolicy = None.INSTANCE;
                    } else {
                        supertypesPolicy = LowerIfFlexible.INSTANCE;
                    }
                    if ((Intrinsics.areEqual((Object) supertypesPolicy, None.INSTANCE) ^ 1) == 0) {
                        supertypesPolicy = null;
                    }
                    if (supertypesPolicy != null) {
                        for (KotlinTypeMarker transformType : abstractTypeCheckerContext.supertypes(abstractTypeCheckerContext.typeConstructor(simpleTypeMarker2))) {
                            supertypesDeque.add(supertypesPolicy.transformType(abstractTypeCheckerContext, transformType));
                        }
                    }
                }
            } else {
                abstractTypeCheckerContext = new StringBuilder();
                abstractTypeCheckerContext.append("Too many supertypes for type: ");
                abstractTypeCheckerContext.append(simpleTypeMarker);
                abstractTypeCheckerContext.append(". Supertypes = ");
                abstractTypeCheckerContext.append(CollectionsKt___CollectionsKt.joinToString$default(supertypesSet, null, null, null, 0, null, null, 63, null));
                throw new IllegalStateException(abstractTypeCheckerContext.toString().toString());
            }
        }
        abstractTypeCheckerContext.clear();
        Collection arrayList = new ArrayList();
        for (SimpleTypeMarker simpleTypeMarker3 : smartList) {
            AbstractTypeChecker abstractTypeChecker = INSTANCE;
            Intrinsics.checkNotNullExpressionValue(simpleTypeMarker3, "it");
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, abstractTypeChecker.collectAndFilter(abstractTypeCheckerContext, simpleTypeMarker3, typeConstructorMarker));
        }
        return arrayList;
    }
}
