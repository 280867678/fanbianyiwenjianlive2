package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class InlineClassMappingKt {
    @Nullable
    public static final KotlinTypeMarker computeExpandedTypeForInlineClass(@NotNull TypeSystemCommonBackendContext typeSystemCommonBackendContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.checkNotNullParameter(typeSystemCommonBackendContext, "$this$computeExpandedTypeForInlineClass");
        Intrinsics.checkNotNullParameter(kotlinTypeMarker, "inlineClassType");
        return computeExpandedTypeInner(typeSystemCommonBackendContext, kotlinTypeMarker, new HashSet());
    }

    private static final KotlinTypeMarker computeExpandedTypeInner(TypeSystemCommonBackendContext typeSystemCommonBackendContext, KotlinTypeMarker kotlinTypeMarker, HashSet<TypeConstructorMarker> hashSet) {
        TypeConstructorMarker typeConstructor = typeSystemCommonBackendContext.typeConstructor(kotlinTypeMarker);
        if (!hashSet.add(typeConstructor)) {
            return null;
        }
        TypeParameterMarker typeParameterClassifier = typeSystemCommonBackendContext.getTypeParameterClassifier(typeConstructor);
        if (typeParameterClassifier != null) {
            hashSet = computeExpandedTypeInner(typeSystemCommonBackendContext, typeSystemCommonBackendContext.getRepresentativeUpperBound(typeParameterClassifier), hashSet);
            if (hashSet == null) {
                kotlinTypeMarker = null;
            } else if (!typeSystemCommonBackendContext.isNullableType(hashSet)) {
                if (typeSystemCommonBackendContext.isMarkedNullable(kotlinTypeMarker) != null) {
                    kotlinTypeMarker = typeSystemCommonBackendContext.makeNullable(hashSet);
                }
            }
            return kotlinTypeMarker;
        }
        if (typeSystemCommonBackendContext.isInlineClass(typeConstructor)) {
            KotlinTypeMarker substitutedUnderlyingType = typeSystemCommonBackendContext.getSubstitutedUnderlyingType(kotlinTypeMarker);
            if (substitutedUnderlyingType != null) {
                hashSet = computeExpandedTypeInner(typeSystemCommonBackendContext, substitutedUnderlyingType, hashSet);
                if (hashSet != null) {
                    if (typeSystemCommonBackendContext.isNullableType(kotlinTypeMarker)) {
                        if (!typeSystemCommonBackendContext.isNullableType(hashSet)) {
                            if (!(hashSet instanceof SimpleTypeMarker) || !typeSystemCommonBackendContext.isPrimitiveType((SimpleTypeMarker) hashSet)) {
                                kotlinTypeMarker = typeSystemCommonBackendContext.makeNullable(hashSet);
                            }
                        }
                    }
                }
            }
            return null;
        }
        return kotlinTypeMarker;
        kotlinTypeMarker = hashSet;
        return kotlinTypeMarker;
    }
}
