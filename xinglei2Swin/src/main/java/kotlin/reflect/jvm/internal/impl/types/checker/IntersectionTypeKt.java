package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.DynamicTypesKt;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import org.jetbrains.annotations.NotNull;

public final class IntersectionTypeKt {
    @NotNull
    public static final UnwrappedType intersectTypes(@NotNull List<? extends UnwrappedType> list) {
        Intrinsics.checkNotNullParameter(list, "types");
        int size = list.size();
        if (size == 0) {
            throw new IllegalStateException("Expected some types".toString());
        } else if (size == 1) {
            return (UnwrappedType) CollectionsKt___CollectionsKt.single((List) list);
        } else {
            List arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Object obj = null;
            Object obj2 = null;
            for (UnwrappedType unwrappedType : list) {
                Object obj3;
                if (obj == null) {
                    if (!KotlinTypeKt.isError(unwrappedType)) {
                        obj = null;
                        if (unwrappedType instanceof SimpleType) {
                            obj3 = (SimpleType) unwrappedType;
                        } else if (unwrappedType instanceof FlexibleType) {
                            throw new NoWhenBranchMatchedException();
                        } else if (DynamicTypesKt.isDynamic(unwrappedType)) {
                            return unwrappedType;
                        } else {
                            obj3 = ((FlexibleType) unwrappedType).getLowerBound();
                            obj2 = 1;
                        }
                        arrayList.add(obj3);
                    }
                }
                obj = 1;
                if (unwrappedType instanceof SimpleType) {
                    obj3 = (SimpleType) unwrappedType;
                } else if (unwrappedType instanceof FlexibleType) {
                    throw new NoWhenBranchMatchedException();
                } else if (DynamicTypesKt.isDynamic(unwrappedType)) {
                    return unwrappedType;
                } else {
                    obj3 = ((FlexibleType) unwrappedType).getLowerBound();
                    obj2 = 1;
                }
                arrayList.add(obj3);
            }
            if (obj != null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Intersection of error types: ");
                stringBuilder.append(list);
                list = ErrorUtils.createErrorType(stringBuilder.toString());
                Intrinsics.checkNotNullExpressionValue(list, "ErrorUtils.createErrorTy… of error types: $types\")");
                return list;
            } else if (obj2 == null) {
                return TypeIntersector.INSTANCE.intersectTypes$descriptors(arrayList);
            } else {
                Object arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (UnwrappedType upperIfFlexible : list) {
                    arrayList2.add(FlexibleTypesKt.upperIfFlexible(upperIfFlexible));
                }
                return KotlinTypeFactory.flexibleType(TypeIntersector.INSTANCE.intersectTypes$descriptors(arrayList), TypeIntersector.INSTANCE.intersectTypes$descriptors(arrayList2));
            }
        }
    }
}
