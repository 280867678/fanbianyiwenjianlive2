package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeCheckerContext;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeCheckerContext.SupertypesPolicy.DoCustomTransform;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import org.jetbrains.annotations.NotNull;

public final class ClassicTypeCheckerContext$Companion$classicSubstitutionSupertypePolicy$2 extends DoCustomTransform {
    final /* synthetic */ TypeSubstitutor $substitutor;
    final /* synthetic */ ClassicTypeSystemContext $this_classicSubstitutionSupertypePolicy;

    ClassicTypeCheckerContext$Companion$classicSubstitutionSupertypePolicy$2(ClassicTypeSystemContext classicTypeSystemContext, TypeSubstitutor typeSubstitutor) {
        this.$this_classicSubstitutionSupertypePolicy = classicTypeSystemContext;
        this.$substitutor = typeSubstitutor;
    }

    @NotNull
    public SimpleTypeMarker transformType(@NotNull AbstractTypeCheckerContext abstractTypeCheckerContext, @NotNull KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.checkNotNullParameter(abstractTypeCheckerContext, "context");
        Intrinsics.checkNotNullParameter(kotlinTypeMarker, "type");
        abstractTypeCheckerContext = this.$this_classicSubstitutionSupertypePolicy;
        TypeSubstitutor typeSubstitutor = this.$substitutor;
        kotlinTypeMarker = abstractTypeCheckerContext.lowerBoundIfFlexible(kotlinTypeMarker);
        if (kotlinTypeMarker != null) {
            kotlinTypeMarker = typeSubstitutor.safeSubstitute((KotlinType) kotlinTypeMarker, Variance.INVARIANT);
            Intrinsics.checkNotNullExpressionValue(kotlinTypeMarker, "substitutor.safeSubstitu…ANT\n                    )");
            abstractTypeCheckerContext = abstractTypeCheckerContext.asSimpleType(kotlinTypeMarker);
            Intrinsics.checkNotNull(abstractTypeCheckerContext);
            return abstractTypeCheckerContext;
        }
        throw new NullPointerException("null cannot be cast to non-null type org.jetbrains.kotlin.types.KotlinType");
    }
}
