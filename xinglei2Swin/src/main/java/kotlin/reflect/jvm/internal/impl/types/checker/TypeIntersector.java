package kotlin.reflect.jvm.internal.impl.types.checker;

import com.slzhibo.library.utils.litepal.util.Const.Config;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin._Assertions;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import org.jetbrains.annotations.NotNull;

public final class TypeIntersector {
    public static final TypeIntersector INSTANCE = new TypeIntersector();

    private enum ResultNullability {
        ;

        static final class ACCEPT_NULL extends ResultNullability {
            ACCEPT_NULL(String str, int i) {
                super(str, i);
            }

            @NotNull
            public ResultNullability combine(@NotNull UnwrappedType unwrappedType) {
                Intrinsics.checkNotNullParameter(unwrappedType, "nextType");
                return getResultNullability(unwrappedType);
            }
        }

        static final class NOT_NULL extends ResultNullability {
            @NotNull
            public NOT_NULL combine(@NotNull UnwrappedType unwrappedType) {
                Intrinsics.checkNotNullParameter(unwrappedType, "nextType");
                return this;
            }

            NOT_NULL(String str, int i) {
                super(str, i);
            }
        }

        static final class START extends ResultNullability {
            START(String str, int i) {
                super(str, i);
            }

            @NotNull
            public ResultNullability combine(@NotNull UnwrappedType unwrappedType) {
                Intrinsics.checkNotNullParameter(unwrappedType, "nextType");
                return getResultNullability(unwrappedType);
            }
        }

        static final class UNKNOWN extends ResultNullability {
            UNKNOWN(String str, int i) {
                super(str, i);
            }

            @NotNull
            public ResultNullability combine(@NotNull UnwrappedType unwrappedType) {
                Intrinsics.checkNotNullParameter(unwrappedType, "nextType");
                unwrappedType = getResultNullability(unwrappedType);
                return unwrappedType == ResultNullability.ACCEPT_NULL ? this : unwrappedType;
            }
        }

        @NotNull
        public abstract ResultNullability combine(@NotNull UnwrappedType unwrappedType);

        @NotNull
        protected final ResultNullability getResultNullability(@NotNull UnwrappedType unwrappedType) {
            Intrinsics.checkNotNullParameter(unwrappedType, "$this$resultNullability");
            if (unwrappedType.isMarkedNullable()) {
                return ACCEPT_NULL;
            }
            if (NullabilityChecker.INSTANCE.isSubtypeOfAny(unwrappedType) != null) {
                return NOT_NULL;
            }
            return UNKNOWN;
        }
    }

    private TypeIntersector() {
    }

    @NotNull
    public final SimpleType intersectTypes$descriptors(@NotNull List<? extends SimpleType> list) {
        Intrinsics.checkNotNullParameter(list, "types");
        Object obj = list.size() > 1 ? 1 : null;
        if (_Assertions.ENABLED) {
            if (obj == null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Size should be at least 2, but it is ");
                stringBuilder.append(list.size());
                throw new AssertionError(stringBuilder.toString());
            }
        }
        Iterable<UnwrappedType> arrayList = new ArrayList();
        for (SimpleType simpleType : list) {
            SimpleType simpleType2;
            if (simpleType2.getConstructor() instanceof IntersectionTypeConstructor) {
                Iterable<KotlinType> supertypes = simpleType2.getConstructor().getSupertypes();
                Intrinsics.checkNotNullExpressionValue(supertypes, "type.constructor.supertypes");
                Collection arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(supertypes, 10));
                for (KotlinType kotlinType : supertypes) {
                    Intrinsics.checkNotNullExpressionValue(kotlinType, "it");
                    Object upperIfFlexible = FlexibleTypesKt.upperIfFlexible(kotlinType);
                    if (simpleType2.isMarkedNullable()) {
                        upperIfFlexible = upperIfFlexible.makeNullableAsSpecified(true);
                    }
                    arrayList2.add(upperIfFlexible);
                }
                arrayList.addAll(arrayList2);
            } else {
                arrayList.add(simpleType2);
            }
        }
        list = ResultNullability.START;
        for (UnwrappedType combine : arrayList) {
            list = list.combine(combine);
        }
        Object linkedHashSet = new LinkedHashSet();
        for (Object obj2 : arrayList) {
            Object obj22;
            if (list == ResultNullability.NOT_NULL) {
                if (obj22 instanceof NewCapturedType) {
                    simpleType2 = SpecialTypesKt.withNotNullProjection((NewCapturedType) obj22);
                }
                obj22 = SpecialTypesKt.makeSimpleTypeDefinitelyNotNullOrNotNull(simpleType2);
            }
            linkedHashSet.add(obj22);
        }
        return intersectTypesWithoutIntersectionType(linkedHashSet);
    }

    private final SimpleType intersectTypesWithoutIntersectionType(Set<? extends SimpleType> set) {
        if (set.size() == 1) {
            return (SimpleType) CollectionsKt___CollectionsKt.single((Iterable) set);
        }
        Function0 typeIntersector$intersectTypesWithoutIntersectionType$errorMessage$1 = new TypeIntersector$intersectTypesWithoutIntersectionType$errorMessage$1(set);
        Collection filterTypes = filterTypes(set, new TypeIntersector$intersectTypesWithoutIntersectionType$filteredEqualTypes$1(this));
        int isEmpty = filterTypes.isEmpty() ^ 1;
        if (_Assertions.ENABLED) {
            if (isEmpty == 0) {
                throw new AssertionError(typeIntersector$intersectTypesWithoutIntersectionType$errorMessage$1.invoke());
            }
        }
        SimpleType findIntersectionType = IntegerLiteralTypeConstructor.Companion.findIntersectionType(filterTypes);
        if (findIntersectionType != null) {
            return findIntersectionType;
        }
        Iterable filterTypes2 = filterTypes(filterTypes, new TypeIntersector$intersectTypesWithoutIntersectionType$filteredSuperAndEqualTypes$1(NewKotlinTypeChecker.Companion.getDefault()));
        int isEmpty2 = 1 ^ filterTypes2.isEmpty();
        if (_Assertions.ENABLED) {
            if (isEmpty2 == 0) {
                throw new AssertionError(typeIntersector$intersectTypesWithoutIntersectionType$errorMessage$1.invoke());
            }
        }
        if (filterTypes2.size() < 2) {
            return (SimpleType) CollectionsKt___CollectionsKt.single(filterTypes2);
        }
        return new IntersectionTypeConstructor(set).createType();
    }

    private final Collection<SimpleType> filterTypes(Collection<? extends SimpleType> collection, Function2<? super SimpleType, ? super SimpleType, Boolean> function2) {
        Object<SimpleType> arrayList = new ArrayList(collection);
        collection = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(collection, "filteredTypes.iterator()");
        while (collection.hasNext()) {
            SimpleType simpleType = (SimpleType) collection.next();
            Object obj = null;
            if (!arrayList.isEmpty()) {
                for (SimpleType simpleType2 : arrayList) {
                    Object obj2;
                    if (simpleType2 != simpleType) {
                        Intrinsics.checkNotNullExpressionValue(simpleType2, Config.CASES_LOWER);
                        Intrinsics.checkNotNullExpressionValue(simpleType, Config.CASES_UPPER);
                        if (((Boolean) function2.invoke(simpleType2, simpleType)).booleanValue()) {
                            obj2 = 1;
                            continue;
                            if (obj2 != null) {
                                obj = 1;
                                break;
                            }
                        }
                    }
                    obj2 = null;
                    continue;
                    if (obj2 != null) {
                        obj = 1;
                        break;
                    }
                }
            }
            if (obj != null) {
                collection.remove();
            }
        }
        return arrayList;
    }

    private final boolean isStrictSupertype(KotlinType kotlinType, KotlinType kotlinType2) {
        NewKotlinTypeCheckerImpl newKotlinTypeCheckerImpl = NewKotlinTypeChecker.Companion.getDefault();
        return (newKotlinTypeCheckerImpl.isSubtypeOf(kotlinType, kotlinType2) && newKotlinTypeCheckerImpl.isSubtypeOf(kotlinType2, kotlinType) == null) ? true : null;
    }
}
