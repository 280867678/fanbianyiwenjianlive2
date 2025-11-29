package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeCheckerContext.SupertypesPolicy.DoCustomTransform;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import org.jetbrains.annotations.NotNull;

public final class ClassicTypeCheckerContext$Companion {
    private ClassicTypeCheckerContext$Companion() {
    }

    @NotNull
    public final DoCustomTransform classicSubstitutionSupertypePolicy(@NotNull ClassicTypeSystemContext classicTypeSystemContext, @NotNull SimpleTypeMarker simpleTypeMarker) {
        Intrinsics.checkNotNullParameter(classicTypeSystemContext, "$this$classicSubstitutionSupertypePolicy");
        Intrinsics.checkNotNullParameter(simpleTypeMarker, "type");
        if (simpleTypeMarker instanceof SimpleType) {
            return new ClassicTypeCheckerContext$Companion$classicSubstitutionSupertypePolicy$2(classicTypeSystemContext, TypeConstructorSubstitution.Companion.create((KotlinType) simpleTypeMarker).buildSubstitutor());
        }
        throw new IllegalArgumentException(ClassicTypeCheckerContextKt.errorMessage(simpleTypeMarker).toString());
    }
}
