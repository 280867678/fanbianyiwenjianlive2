package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import java.util.Collection;
import kotlin.Pair;
import kotlin._Assertions;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.RawType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;

public final class RawTypeImpl extends FlexibleType implements RawType {
    private RawTypeImpl(SimpleType simpleType, SimpleType simpleType2, boolean z) {
        super(simpleType, simpleType2);
        if (!z) {
            z = KotlinTypeChecker.DEFAULT.isSubtypeOf(simpleType, simpleType2);
            if (!_Assertions.ENABLED) {
                return;
            }
            if (!z) {
                z = new StringBuilder();
                z.append("Lower bound ");
                z.append(simpleType);
                z.append(" of a flexible type must be a subtype of the upper bound ");
                z.append(simpleType2);
                throw new AssertionError(z.toString());
            }
        }
    }

    public RawTypeImpl(@NotNull SimpleType simpleType, @NotNull SimpleType simpleType2) {
        Intrinsics.checkNotNullParameter(simpleType, "lowerBound");
        Intrinsics.checkNotNullParameter(simpleType2, "upperBound");
        this(simpleType, simpleType2, false);
    }

    @NotNull
    public SimpleType getDelegate() {
        return getLowerBound();
    }

    @NotNull
    public MemberScope getMemberScope() {
        ClassifierDescriptor declarationDescriptor = getConstructor().getDeclarationDescriptor();
        if (!(declarationDescriptor instanceof ClassDescriptor)) {
            declarationDescriptor = null;
        }
        ClassDescriptor classDescriptor = (ClassDescriptor) declarationDescriptor;
        if (classDescriptor != null) {
            MemberScope memberScope = classDescriptor.getMemberScope(RawSubstitution.INSTANCE);
            Intrinsics.checkNotNullExpressionValue(memberScope, "classDescriptor.getMemberScope(RawSubstitution)");
            return memberScope;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Incorrect classifier: ");
        stringBuilder.append(getConstructor().getDeclarationDescriptor());
        throw new IllegalStateException(stringBuilder.toString().toString());
    }

    @NotNull
    public RawTypeImpl replaceAnnotations(@NotNull Annotations annotations) {
        Intrinsics.checkNotNullParameter(annotations, "newAnnotations");
        return new RawTypeImpl(getLowerBound().replaceAnnotations(annotations), getUpperBound().replaceAnnotations(annotations));
    }

    @NotNull
    public RawTypeImpl makeNullableAsSpecified(boolean z) {
        return new RawTypeImpl(getLowerBound().makeNullableAsSpecified(z), getUpperBound().makeNullableAsSpecified(z));
    }

    @NotNull
    public String render(@NotNull DescriptorRenderer descriptorRenderer, @NotNull DescriptorRendererOptions descriptorRendererOptions) {
        Intrinsics.checkNotNullParameter(descriptorRenderer, "renderer");
        Intrinsics.checkNotNullParameter(descriptorRendererOptions, "options");
        RawTypeImpl$render$1 rawTypeImpl$render$1 = RawTypeImpl$render$1.INSTANCE;
        RawTypeImpl$render$2 rawTypeImpl$render$2 = new RawTypeImpl$render$2(descriptorRenderer);
        RawTypeImpl$render$3 rawTypeImpl$render$3 = RawTypeImpl$render$3.INSTANCE;
        String renderType = descriptorRenderer.renderType(getLowerBound());
        Object renderType2 = descriptorRenderer.renderType(getUpperBound());
        if (descriptorRendererOptions.getDebugMode() != null) {
            descriptorRenderer = new StringBuilder();
            descriptorRenderer.append("raw (");
            descriptorRenderer.append(renderType);
            descriptorRenderer.append("..");
            descriptorRenderer.append(renderType2);
            descriptorRenderer.append(')');
            return descriptorRenderer.toString();
        } else if (getUpperBound().getArguments().isEmpty() != null) {
            return descriptorRenderer.renderFlexibleType(renderType, renderType2, TypeUtilsKt.getBuiltIns(this));
        } else {
            descriptorRendererOptions = rawTypeImpl$render$2.invoke(getLowerBound());
            Iterable invoke = rawTypeImpl$render$2.invoke(getUpperBound());
            DescriptorRendererOptions descriptorRendererOptions2 = descriptorRendererOptions;
            String joinToString$default = CollectionsKt___CollectionsKt.joinToString$default(descriptorRendererOptions2, ", ", null, null, 0, null, RawTypeImpl$render$newArgs$1.INSTANCE, 30, null);
            DescriptorRendererOptions<Pair> zip = CollectionsKt___CollectionsKt.zip((Iterable) descriptorRendererOptions, invoke);
            Object obj = 1;
            if (!(zip instanceof Collection) || !zip.isEmpty()) {
                for (Pair pair : zip) {
                    if (!RawTypeImpl$render$1.INSTANCE.invoke((String) pair.getFirst(), (String) pair.getSecond())) {
                        obj = null;
                        break;
                    }
                }
            }
            if (obj != null) {
                renderType2 = rawTypeImpl$render$3.invoke((String) renderType2, joinToString$default);
            }
            Object invoke2 = rawTypeImpl$render$3.invoke(renderType, joinToString$default);
            if (Intrinsics.areEqual(invoke2, renderType2)) {
                return invoke2;
            }
            return descriptorRenderer.renderFlexibleType(invoke2, renderType2, TypeUtilsKt.getBuiltIns(this));
        }
    }

    @NotNull
    public FlexibleType refine(@NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        KotlinType refineType = kotlinTypeRefiner.refineType(getLowerBound());
        String str = "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType";
        if (refineType != null) {
            SimpleType simpleType = (SimpleType) refineType;
            kotlinTypeRefiner = kotlinTypeRefiner.refineType(getUpperBound());
            if (kotlinTypeRefiner != null) {
                return new RawTypeImpl(simpleType, (SimpleType) kotlinTypeRefiner, true);
            }
            throw new NullPointerException(str);
        }
        throw new NullPointerException(str);
    }
}
