package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Collection;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawSubstitution;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition.Contract;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.OverrideCompatibilityInfo;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.OverrideCompatibilityInfo.Result;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ErasedOverridabilityCondition implements ExternalOverridabilityCondition {

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = new int[Result.values().length];

        static {
            $EnumSwitchMapping$0[Result.OVERRIDABLE.ordinal()] = 1;
        }
    }

    @NotNull
    public ExternalOverridabilityCondition.Result isOverridable(@NotNull CallableDescriptor callableDescriptor, @NotNull CallableDescriptor callableDescriptor2, @Nullable ClassDescriptor classDescriptor) {
        Intrinsics.checkNotNullParameter(callableDescriptor, "superDescriptor");
        Intrinsics.checkNotNullParameter(callableDescriptor2, "subDescriptor");
        if ((callableDescriptor2 instanceof JavaMethodDescriptor) != null) {
            JavaMethodDescriptor javaMethodDescriptor = (JavaMethodDescriptor) callableDescriptor2;
            Collection typeParameters = javaMethodDescriptor.getTypeParameters();
            Intrinsics.checkNotNullExpressionValue(typeParameters, "subDescriptor.typeParameters");
            if ((typeParameters.isEmpty() ^ 1) == 0) {
                OverrideCompatibilityInfo basicOverridabilityProblem = OverridingUtil.getBasicOverridabilityProblem(callableDescriptor, callableDescriptor2);
                Object obj = null;
                if ((basicOverridabilityProblem != null ? basicOverridabilityProblem.getResult() : null) != null) {
                    return ExternalOverridabilityCondition.Result.UNKNOWN;
                }
                Iterable valueParameters = javaMethodDescriptor.getValueParameters();
                Intrinsics.checkNotNullExpressionValue(valueParameters, "subDescriptor.valueParameters");
                Sequence map = SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(valueParameters), ErasedOverridabilityCondition$isOverridable$signatureTypes$1.INSTANCE);
                KotlinType returnType = javaMethodDescriptor.getReturnType();
                Intrinsics.checkNotNull(returnType);
                map = SequencesKt.plus(map, returnType);
                classDescriptor = javaMethodDescriptor.getExtensionReceiverParameter();
                if (classDescriptor != null) {
                    obj = classDescriptor.getType();
                }
                for (KotlinType kotlinType : SequencesKt.plus(map, CollectionsKt__CollectionsKt.listOfNotNull(r2))) {
                    Object obj2;
                    if ((kotlinType.getArguments().isEmpty() ^ 1) == 0 || (kotlinType.unwrap() instanceof RawTypeImpl)) {
                        obj2 = null;
                        continue;
                    } else {
                        obj2 = 1;
                        continue;
                    }
                    if (obj2 != null) {
                        classDescriptor = true;
                        break;
                    }
                }
                classDescriptor = null;
                if (classDescriptor != null) {
                    return ExternalOverridabilityCondition.Result.UNKNOWN;
                }
                callableDescriptor = (CallableDescriptor) callableDescriptor.substitute(RawSubstitution.INSTANCE.buildSubstitutor());
                if (callableDescriptor == null) {
                    return ExternalOverridabilityCondition.Result.UNKNOWN;
                }
                if ((callableDescriptor instanceof SimpleFunctionDescriptor) != null) {
                    SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) callableDescriptor;
                    typeParameters = simpleFunctionDescriptor.getTypeParameters();
                    Intrinsics.checkNotNullExpressionValue(typeParameters, "erasedSuper.typeParameters");
                    if ((typeParameters.isEmpty() ^ 1) != 0) {
                        callableDescriptor = simpleFunctionDescriptor.newCopyBuilder().setTypeParameters(CollectionsKt__CollectionsKt.emptyList()).build();
                        Intrinsics.checkNotNull(callableDescriptor);
                    }
                }
                callableDescriptor = OverridingUtil.DEFAULT.isOverridableByWithoutExternalConditions(callableDescriptor, callableDescriptor2, false);
                Intrinsics.checkNotNullExpressionValue(callableDescriptor, "OverridingUtil.DEFAULT.i…er, subDescriptor, false)");
                callableDescriptor = callableDescriptor.getResult();
                Intrinsics.checkNotNullExpressionValue(callableDescriptor, "OverridingUtil.DEFAULT.i…Descriptor, false).result");
                if (WhenMappings.$EnumSwitchMapping$0[callableDescriptor.ordinal()] != 1) {
                    callableDescriptor = ExternalOverridabilityCondition.Result.UNKNOWN;
                } else {
                    callableDescriptor = ExternalOverridabilityCondition.Result.OVERRIDABLE;
                }
                return callableDescriptor;
            }
        }
        return ExternalOverridabilityCondition.Result.UNKNOWN;
    }

    @NotNull
    public Contract getContract() {
        return Contract.SUCCESS_ONLY;
    }
}
