package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import com.seven.movie.commonservice.api.ApiConstant;
import java.util.ArrayList;
import kotlin._Assertions;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution.Companion;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;

public final class MappingUtilKt {
    @NotNull
    public static final TypeConstructorSubstitution createMappedTypeParametersSubstitution(@NotNull ClassDescriptor classDescriptor, @NotNull ClassDescriptor classDescriptor2) {
        Intrinsics.checkNotNullParameter(classDescriptor, ApiConstant.FROM);
        Intrinsics.checkNotNullParameter(classDescriptor2, "to");
        Object obj = classDescriptor.getDeclaredTypeParameters().size() == classDescriptor2.getDeclaredTypeParameters().size() ? 1 : null;
        if (_Assertions.ENABLED) {
            if (obj == null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(classDescriptor);
                stringBuilder.append(" and ");
                stringBuilder.append(classDescriptor2);
                stringBuilder.append(" should have same number of type parameters, ");
                stringBuilder.append("but ");
                stringBuilder.append(classDescriptor.getDeclaredTypeParameters().size());
                stringBuilder.append(" / ");
                stringBuilder.append(classDescriptor2.getDeclaredTypeParameters().size());
                stringBuilder.append(" found");
                throw new AssertionError(stringBuilder.toString());
            }
        }
        Companion companion = TypeConstructorSubstitution.Companion;
        ClassDescriptor<TypeParameterDescriptor> declaredTypeParameters = classDescriptor.getDeclaredTypeParameters();
        Intrinsics.checkNotNullExpressionValue(declaredTypeParameters, "from.declaredTypeParameters");
        Iterable arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(declaredTypeParameters, 10));
        for (TypeParameterDescriptor typeConstructor : declaredTypeParameters) {
            arrayList.add(typeConstructor.getTypeConstructor());
        }
        declaredTypeParameters = classDescriptor2.getDeclaredTypeParameters();
        Intrinsics.checkNotNullExpressionValue(declaredTypeParameters, "to.declaredTypeParameters");
        classDescriptor2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(declaredTypeParameters, 10));
        for (TypeParameterDescriptor typeParameterDescriptor : declaredTypeParameters) {
            Intrinsics.checkNotNullExpressionValue(typeParameterDescriptor, "it");
            KotlinType defaultType = typeParameterDescriptor.getDefaultType();
            Intrinsics.checkNotNullExpressionValue(defaultType, "it.defaultType");
            classDescriptor2.add(TypeUtilsKt.asTypeProjection(defaultType));
        }
        return Companion.createByConstructorsMap$default(companion, MapsKt__MapsKt.toMap(CollectionsKt___CollectionsKt.zip(arrayList, (Iterable) classDescriptor2)), false, 2, null);
    }
}
