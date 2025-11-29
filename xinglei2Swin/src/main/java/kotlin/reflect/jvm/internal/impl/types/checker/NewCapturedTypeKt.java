package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class NewCapturedTypeKt {
    @Nullable
    public static final SimpleType captureFromArguments(@NotNull SimpleType simpleType, @NotNull CaptureStatus captureStatus) {
        Intrinsics.checkNotNullParameter(simpleType, "type");
        Intrinsics.checkNotNullParameter(captureStatus, "status");
        captureStatus = captureArguments(simpleType, captureStatus);
        return captureStatus != null ? replaceArguments(simpleType, captureStatus) : null;
    }

    private static final SimpleType replaceArguments(UnwrappedType unwrappedType, List<? extends TypeProjection> list) {
        return KotlinTypeFactory.simpleType$default(unwrappedType.getAnnotations(), unwrappedType.getConstructor(), list, unwrappedType.isMarkedNullable(), null, 16, null);
    }

    private static final List<TypeProjection> captureArguments(UnwrappedType unwrappedType, CaptureStatus captureStatus) {
        if (unwrappedType.getArguments().size() != unwrappedType.getConstructor().getParameters().size()) {
            return null;
        }
        TypeProjection typeProjection;
        List<TypeProjection> arguments = unwrappedType.getArguments();
        Object obj = 1;
        if (!(arguments instanceof Collection) || !arguments.isEmpty()) {
            for (TypeProjection typeProjection2 : arguments) {
                Object obj2;
                if (typeProjection2.getProjectionKind() == Variance.INVARIANT) {
                    obj2 = 1;
                    continue;
                } else {
                    obj2 = null;
                    continue;
                }
                if (obj2 == null) {
                    obj = null;
                    break;
                }
            }
        }
        if (obj != null) {
            return null;
        }
        Iterable parameters = unwrappedType.getConstructor().getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "type.constructor.parameters");
        Iterable<Pair> zip = CollectionsKt___CollectionsKt.zip((Iterable) arguments, parameters);
        List<TypeProjection> arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(zip, 10));
        for (Pair pair : zip) {
            Object obj3 = (TypeProjection) pair.component1();
            TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) pair.component2();
            if (obj3.getProjectionKind() != Variance.INVARIANT) {
                UnwrappedType unwrap = (obj3.isStarProjection() || obj3.getProjectionKind() != Variance.IN_VARIANCE) ? null : obj3.getType().unwrap();
                Intrinsics.checkNotNullExpressionValue(typeParameterDescriptor, "parameter");
                obj3 = TypeUtilsKt.asTypeProjection(new NewCapturedType(captureStatus, unwrap, obj3, typeParameterDescriptor));
            }
            arrayList.add(obj3);
        }
        captureStatus = TypeConstructorSubstitution.Companion.create(unwrappedType.getConstructor(), arrayList).buildSubstitutor();
        int size = arguments.size();
        for (int i = 0; i < size; i++) {
            TypeProjection typeProjection3 = (TypeProjection) arguments.get(i);
            typeProjection2 = (TypeProjection) arrayList.get(i);
            if (typeProjection3.getProjectionKind() != Variance.INVARIANT) {
                obj3 = unwrappedType.getConstructor().getParameters().get(i);
                Intrinsics.checkNotNullExpressionValue(obj3, "type.constructor.parameters[index]");
                Iterable<KotlinType> upperBounds = ((TypeParameterDescriptor) obj3).getUpperBounds();
                Intrinsics.checkNotNullExpressionValue(upperBounds, "type.constructor.parameters[index].upperBounds");
                Object arrayList2 = new ArrayList();
                for (KotlinType safeSubstitute : upperBounds) {
                    arrayList2.add(NewKotlinTypeChecker.Companion.getDefault().transformToNewType(captureStatus.safeSubstitute(safeSubstitute, Variance.INVARIANT).unwrap()));
                }
                if (!typeProjection3.isStarProjection() && typeProjection3.getProjectionKind() == Variance.OUT_VARIANCE) {
                    arrayList2.add(NewKotlinTypeChecker.Companion.getDefault().transformToNewType(typeProjection3.getType().unwrap()));
                }
                KotlinType type = typeProjection2.getType();
                if (type != null) {
                    ((NewCapturedType) type).getConstructor().initializeSupertypes(arrayList2);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedType");
                }
            }
        }
        return arrayList;
    }
}
