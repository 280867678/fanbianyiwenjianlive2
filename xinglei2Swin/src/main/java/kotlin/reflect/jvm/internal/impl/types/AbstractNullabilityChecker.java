package kotlin.reflect.jvm.internal.impl.types;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayDeque;
import kotlin._Assertions;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeCheckerContext.SupertypesPolicy;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeCheckerContext.SupertypesPolicy.LowerIfFlexible;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeCheckerContext.SupertypesPolicy.None;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeCheckerContext.SupertypesPolicy.UpperIfFlexible;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class AbstractNullabilityChecker {
    public static final AbstractNullabilityChecker INSTANCE = new AbstractNullabilityChecker();

    private AbstractNullabilityChecker() {
    }

    public final boolean isPossibleSubtype(@NotNull AbstractTypeCheckerContext abstractTypeCheckerContext, @NotNull SimpleTypeMarker simpleTypeMarker, @NotNull SimpleTypeMarker simpleTypeMarker2) {
        Intrinsics.checkNotNullParameter(abstractTypeCheckerContext, "context");
        Intrinsics.checkNotNullParameter(simpleTypeMarker, "subType");
        Intrinsics.checkNotNullParameter(simpleTypeMarker2, "superType");
        return runIsPossibleSubtype(abstractTypeCheckerContext, simpleTypeMarker, simpleTypeMarker2);
    }

    private final boolean runIsPossibleSubtype(AbstractTypeCheckerContext abstractTypeCheckerContext, SimpleTypeMarker simpleTypeMarker, SimpleTypeMarker simpleTypeMarker2) {
        if (AbstractTypeChecker.RUN_SLOW_ASSERTIONS) {
            Object obj;
            if (!(abstractTypeCheckerContext.isSingleClassifierType(simpleTypeMarker) || abstractTypeCheckerContext.isIntersection(abstractTypeCheckerContext.typeConstructor(simpleTypeMarker)))) {
                if (!abstractTypeCheckerContext.isAllowedTypeVariable(simpleTypeMarker)) {
                    obj = null;
                    if (_Assertions.ENABLED) {
                        if (obj != null) {
                            abstractTypeCheckerContext = new StringBuilder();
                            abstractTypeCheckerContext.append("Not singleClassifierType and not intersection subType: ");
                            abstractTypeCheckerContext.append(simpleTypeMarker);
                            throw new AssertionError(abstractTypeCheckerContext.toString());
                        }
                    }
                    if (!abstractTypeCheckerContext.isSingleClassifierType(simpleTypeMarker2)) {
                        if (abstractTypeCheckerContext.isAllowedTypeVariable(simpleTypeMarker2)) {
                            obj = null;
                            if (_Assertions.ENABLED) {
                                if (obj == null) {
                                    abstractTypeCheckerContext = new StringBuilder();
                                    abstractTypeCheckerContext.append("Not singleClassifierType superType: ");
                                    abstractTypeCheckerContext.append(simpleTypeMarker2);
                                    throw new AssertionError(abstractTypeCheckerContext.toString());
                                }
                            }
                        }
                    }
                    obj = 1;
                    if (_Assertions.ENABLED) {
                        if (obj == null) {
                            abstractTypeCheckerContext = new StringBuilder();
                            abstractTypeCheckerContext.append("Not singleClassifierType superType: ");
                            abstractTypeCheckerContext.append(simpleTypeMarker2);
                            throw new AssertionError(abstractTypeCheckerContext.toString());
                        }
                    }
                }
            }
            obj = 1;
            if (_Assertions.ENABLED) {
                if (obj != null) {
                    abstractTypeCheckerContext = new StringBuilder();
                    abstractTypeCheckerContext.append("Not singleClassifierType and not intersection subType: ");
                    abstractTypeCheckerContext.append(simpleTypeMarker);
                    throw new AssertionError(abstractTypeCheckerContext.toString());
                }
            }
            if (abstractTypeCheckerContext.isSingleClassifierType(simpleTypeMarker2)) {
                if (abstractTypeCheckerContext.isAllowedTypeVariable(simpleTypeMarker2)) {
                    obj = null;
                    if (_Assertions.ENABLED) {
                        if (obj == null) {
                            abstractTypeCheckerContext = new StringBuilder();
                            abstractTypeCheckerContext.append("Not singleClassifierType superType: ");
                            abstractTypeCheckerContext.append(simpleTypeMarker2);
                            throw new AssertionError(abstractTypeCheckerContext.toString());
                        }
                    }
                }
            }
            obj = 1;
            if (_Assertions.ENABLED) {
                if (obj == null) {
                    abstractTypeCheckerContext = new StringBuilder();
                    abstractTypeCheckerContext.append("Not singleClassifierType superType: ");
                    abstractTypeCheckerContext.append(simpleTypeMarker2);
                    throw new AssertionError(abstractTypeCheckerContext.toString());
                }
            }
        }
        if (abstractTypeCheckerContext.isMarkedNullable(simpleTypeMarker2) || abstractTypeCheckerContext.isDefinitelyNotNullType(simpleTypeMarker)) {
            return true;
        }
        if (((simpleTypeMarker instanceof CapturedTypeMarker) && abstractTypeCheckerContext.isProjectionNotNull((CapturedTypeMarker) simpleTypeMarker)) || hasNotNullSupertype(abstractTypeCheckerContext, simpleTypeMarker, LowerIfFlexible.INSTANCE)) {
            return true;
        }
        if (abstractTypeCheckerContext.isDefinitelyNotNullType(simpleTypeMarker2) || hasNotNullSupertype(abstractTypeCheckerContext, simpleTypeMarker2, UpperIfFlexible.INSTANCE) || abstractTypeCheckerContext.isClassType(simpleTypeMarker)) {
            return false;
        }
        return hasPathByNotMarkedNullableNodes(abstractTypeCheckerContext, simpleTypeMarker, abstractTypeCheckerContext.typeConstructor(simpleTypeMarker2));
    }

    public final boolean hasNotNullSupertype(@NotNull AbstractTypeCheckerContext abstractTypeCheckerContext, @NotNull SimpleTypeMarker simpleTypeMarker, @NotNull SupertypesPolicy supertypesPolicy) {
        Intrinsics.checkNotNullParameter(abstractTypeCheckerContext, "$this$hasNotNullSupertype");
        Intrinsics.checkNotNullParameter(simpleTypeMarker, "type");
        Intrinsics.checkNotNullParameter(supertypesPolicy, "supertypesPolicy");
        Object obj = ((!abstractTypeCheckerContext.isClassType(simpleTypeMarker) || abstractTypeCheckerContext.isMarkedNullable(simpleTypeMarker)) && !abstractTypeCheckerContext.isDefinitelyNotNullType(simpleTypeMarker)) ? null : 1;
        if (obj != null) {
            return true;
        }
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
                    SupertypesPolicy supertypesPolicy2 = abstractTypeCheckerContext.isMarkedNullable(simpleTypeMarker2) ? None.INSTANCE : supertypesPolicy;
                    if ((Intrinsics.areEqual((Object) supertypesPolicy2, None.INSTANCE) ^ 1) == 0) {
                        supertypesPolicy2 = null;
                    }
                    if (supertypesPolicy2 != null) {
                        for (KotlinTypeMarker transformType : abstractTypeCheckerContext.supertypes(abstractTypeCheckerContext.typeConstructor(simpleTypeMarker2))) {
                            KotlinTypeMarker transformType2 = supertypesPolicy2.transformType(abstractTypeCheckerContext, transformType2);
                            Object obj2 = ((!abstractTypeCheckerContext.isClassType(transformType2) || abstractTypeCheckerContext.isMarkedNullable(transformType2)) && !abstractTypeCheckerContext.isDefinitelyNotNullType(transformType2)) ? null : 1;
                            if (obj2 != null) {
                                abstractTypeCheckerContext.clear();
                                return true;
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
        return false;
    }

    public final boolean hasPathByNotMarkedNullableNodes(@NotNull AbstractTypeCheckerContext abstractTypeCheckerContext, @NotNull SimpleTypeMarker simpleTypeMarker, @NotNull TypeConstructorMarker typeConstructorMarker) {
        Intrinsics.checkNotNullParameter(abstractTypeCheckerContext, "$this$hasPathByNotMarkedNullableNodes");
        Intrinsics.checkNotNullParameter(simpleTypeMarker, TtmlNode.START);
        Intrinsics.checkNotNullParameter(typeConstructorMarker, TtmlNode.END);
        if (INSTANCE.isApplicableAsEndNode(abstractTypeCheckerContext, simpleTypeMarker, typeConstructorMarker)) {
            return true;
        }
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
                    SupertypesPolicy supertypesPolicy = abstractTypeCheckerContext.isMarkedNullable(simpleTypeMarker2) ? None.INSTANCE : LowerIfFlexible.INSTANCE;
                    if ((Intrinsics.areEqual((Object) supertypesPolicy, None.INSTANCE) ^ 1) == 0) {
                        supertypesPolicy = null;
                    }
                    if (supertypesPolicy != null) {
                        for (KotlinTypeMarker transformType : abstractTypeCheckerContext.supertypes(abstractTypeCheckerContext.typeConstructor(simpleTypeMarker2))) {
                            SimpleTypeMarker transformType2 = supertypesPolicy.transformType(abstractTypeCheckerContext, transformType);
                            if (INSTANCE.isApplicableAsEndNode(abstractTypeCheckerContext, transformType2, typeConstructorMarker)) {
                                abstractTypeCheckerContext.clear();
                                return true;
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
        return false;
    }

    private final boolean isApplicableAsEndNode(AbstractTypeCheckerContext abstractTypeCheckerContext, SimpleTypeMarker simpleTypeMarker, TypeConstructorMarker typeConstructorMarker) {
        if (abstractTypeCheckerContext.isNothing(simpleTypeMarker)) {
            return true;
        }
        if (abstractTypeCheckerContext.isMarkedNullable(simpleTypeMarker)) {
            return null;
        }
        if (abstractTypeCheckerContext.isStubTypeEqualsToAnything() && abstractTypeCheckerContext.isStubType(simpleTypeMarker)) {
            return true;
        }
        return abstractTypeCheckerContext.isEqualTypeConstructors(abstractTypeCheckerContext.typeConstructor(simpleTypeMarker), typeConstructorMarker);
    }
}
