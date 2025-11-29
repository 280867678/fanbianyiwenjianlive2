package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.List;
import kotlin.Pair;
import kotlin._Assertions;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.JvmType;
import kotlin.reflect.jvm.internal.impl.load.kotlin.JvmType.Primitive;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition.Contract;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition.Result;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class JavaIncompatibilityRulesOverridabilityCondition implements ExternalOverridabilityCondition {
    public static final Companion Companion = new Companion();

    public static final class Companion {
        private Companion() {
        }

        public final boolean doesJavaOverrideHaveIncompatibleValueParameterKinds(@NotNull CallableDescriptor callableDescriptor, @NotNull CallableDescriptor callableDescriptor2) {
            Intrinsics.checkNotNullParameter(callableDescriptor, "superDescriptor");
            Intrinsics.checkNotNullParameter(callableDescriptor2, "subDescriptor");
            if (callableDescriptor2 instanceof JavaMethodDescriptor) {
                if (callableDescriptor instanceof FunctionDescriptor) {
                    JavaMethodDescriptor javaMethodDescriptor = (JavaMethodDescriptor) callableDescriptor2;
                    FunctionDescriptor functionDescriptor = (FunctionDescriptor) callableDescriptor;
                    Object obj = javaMethodDescriptor.getValueParameters().size() == functionDescriptor.getValueParameters().size() ? 1 : null;
                    if (_Assertions.ENABLED) {
                        if (obj == null) {
                            throw new AssertionError("External overridability condition with CONFLICTS_ONLY should not be run with different value parameters size");
                        }
                    }
                    CallableDescriptor original = javaMethodDescriptor.getOriginal();
                    Intrinsics.checkNotNullExpressionValue(original, "subDescriptor.original");
                    Iterable valueParameters = original.getValueParameters();
                    Intrinsics.checkNotNullExpressionValue(valueParameters, "subDescriptor.original.valueParameters");
                    CallableDescriptor original2 = functionDescriptor.getOriginal();
                    Intrinsics.checkNotNullExpressionValue(original2, "superDescriptor.original");
                    Iterable valueParameters2 = original2.getValueParameters();
                    Intrinsics.checkNotNullExpressionValue(valueParameters2, "superDescriptor.original.valueParameters");
                    for (Pair pair : CollectionsKt___CollectionsKt.zip(valueParameters, valueParameters2)) {
                        ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) pair.component1();
                        ValueParameterDescriptor valueParameterDescriptor2 = (ValueParameterDescriptor) pair.component2();
                        FunctionDescriptor functionDescriptor2 = (FunctionDescriptor) callableDescriptor2;
                        Intrinsics.checkNotNullExpressionValue(valueParameterDescriptor, "subParameter");
                        boolean z = mapValueParameterType(functionDescriptor2, valueParameterDescriptor) instanceof Primitive;
                        Intrinsics.checkNotNullExpressionValue(valueParameterDescriptor2, "superParameter");
                        if (z != (mapValueParameterType(functionDescriptor, valueParameterDescriptor2) instanceof Primitive)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        private final JvmType mapValueParameterType(FunctionDescriptor functionDescriptor, ValueParameterDescriptor valueParameterDescriptor) {
            String str = "valueParameterDescriptor.type";
            if (!MethodSignatureMappingKt.forceSingleValueParameterBoxing(functionDescriptor)) {
                if (isPrimitiveCompareTo(functionDescriptor) == null) {
                    functionDescriptor = valueParameterDescriptor.getType();
                    Intrinsics.checkNotNullExpressionValue(functionDescriptor, str);
                    return MethodSignatureMappingKt.mapToJvmType(functionDescriptor);
                }
            }
            functionDescriptor = valueParameterDescriptor.getType();
            Intrinsics.checkNotNullExpressionValue(functionDescriptor, str);
            return MethodSignatureMappingKt.mapToJvmType(TypeUtilsKt.makeNullable(functionDescriptor));
        }

        private final boolean isPrimitiveCompareTo(FunctionDescriptor functionDescriptor) {
            boolean z = true;
            if (functionDescriptor.getValueParameters().size() != 1) {
                return false;
            }
            DeclarationDescriptor containingDeclaration = functionDescriptor.getContainingDeclaration();
            if (!(containingDeclaration instanceof ClassDescriptor)) {
                containingDeclaration = null;
            }
            ClassDescriptor classDescriptor = (ClassDescriptor) containingDeclaration;
            if (classDescriptor != null) {
                List valueParameters = functionDescriptor.getValueParameters();
                Intrinsics.checkNotNullExpressionValue(valueParameters, "f.valueParameters");
                functionDescriptor = CollectionsKt___CollectionsKt.single(valueParameters);
                Intrinsics.checkNotNullExpressionValue(functionDescriptor, "f.valueParameters.single()");
                functionDescriptor = ((ValueParameterDescriptor) functionDescriptor).getType().getConstructor().getDeclarationDescriptor();
                if (!(functionDescriptor instanceof ClassDescriptor)) {
                    functionDescriptor = null;
                }
                ClassDescriptor classDescriptor2 = (ClassDescriptor) functionDescriptor;
                if (classDescriptor2 != null) {
                    if (!KotlinBuiltIns.isPrimitiveClass(classDescriptor) || Intrinsics.areEqual(DescriptorUtilsKt.getFqNameSafe(classDescriptor), DescriptorUtilsKt.getFqNameSafe(classDescriptor2)) == null) {
                        z = false;
                    }
                    return z;
                }
            }
            return false;
        }
    }

    @NotNull
    public Result isOverridable(@NotNull CallableDescriptor callableDescriptor, @NotNull CallableDescriptor callableDescriptor2, @Nullable ClassDescriptor classDescriptor) {
        Intrinsics.checkNotNullParameter(callableDescriptor, "superDescriptor");
        Intrinsics.checkNotNullParameter(callableDescriptor2, "subDescriptor");
        if (isIncompatibleInAccordanceWithBuiltInOverridabilityRules(callableDescriptor, callableDescriptor2, classDescriptor) != null) {
            return Result.INCOMPATIBLE;
        }
        if (Companion.doesJavaOverrideHaveIncompatibleValueParameterKinds(callableDescriptor, callableDescriptor2) != null) {
            return Result.INCOMPATIBLE;
        }
        return Result.UNKNOWN;
    }

    private final boolean isIncompatibleInAccordanceWithBuiltInOverridabilityRules(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2, ClassDescriptor classDescriptor) {
        if ((callableDescriptor instanceof CallableMemberDescriptor) && (callableDescriptor2 instanceof FunctionDescriptor)) {
            if (!KotlinBuiltIns.isBuiltIn(callableDescriptor2)) {
                Object obj;
                Object computeJvmDescriptor$default;
                BuiltinMethodsWithSpecialGenericSignature builtinMethodsWithSpecialGenericSignature = BuiltinMethodsWithSpecialGenericSignature.INSTANCE;
                FunctionDescriptor functionDescriptor = (FunctionDescriptor) callableDescriptor2;
                Name name = functionDescriptor.getName();
                String str = "subDescriptor.name";
                Intrinsics.checkNotNullExpressionValue(name, str);
                if (!builtinMethodsWithSpecialGenericSignature.getSameAsBuiltinMethodWithErasedValueParameters(name)) {
                    BuiltinMethodsWithDifferentJvmName builtinMethodsWithDifferentJvmName = BuiltinMethodsWithDifferentJvmName.INSTANCE;
                    name = functionDescriptor.getName();
                    Intrinsics.checkNotNullExpressionValue(name, str);
                    if (!builtinMethodsWithDifferentJvmName.getSameAsRenamedInJvmBuiltin(name)) {
                        return false;
                    }
                }
                CallableDescriptor overriddenSpecialBuiltin = SpecialBuiltinMembers.getOverriddenSpecialBuiltin((CallableMemberDescriptor) callableDescriptor);
                boolean isHiddenToOvercomeSignatureClash = functionDescriptor.isHiddenToOvercomeSignatureClash();
                boolean z = callableDescriptor instanceof FunctionDescriptor;
                FunctionDescriptor functionDescriptor2 = (FunctionDescriptor) (!z ? null : callableDescriptor);
                if (functionDescriptor2 != null) {
                    if (isHiddenToOvercomeSignatureClash == functionDescriptor2.isHiddenToOvercomeSignatureClash()) {
                        obj = null;
                        if (obj == null && (overriddenSpecialBuiltin == null || !functionDescriptor.isHiddenToOvercomeSignatureClash())) {
                            return true;
                        }
                        if (classDescriptor instanceof JavaClassDescriptor) {
                            if (functionDescriptor.getInitialSignatureDescriptor() != null) {
                                if (overriddenSpecialBuiltin != null) {
                                    if (SpecialBuiltinMembers.hasRealKotlinSuperClassWithOverrideOf(classDescriptor, overriddenSpecialBuiltin) != null) {
                                        if (!((overriddenSpecialBuiltin instanceof FunctionDescriptor) == null || !z || BuiltinMethodsWithSpecialGenericSignature.getOverriddenBuiltinFunctionWithErasedValueParametersInJava((FunctionDescriptor) overriddenSpecialBuiltin) == null)) {
                                            computeJvmDescriptor$default = MethodSignatureMappingKt.computeJvmDescriptor$default(functionDescriptor, false, false, 2, null);
                                            callableDescriptor = ((FunctionDescriptor) callableDescriptor).getOriginal();
                                            Intrinsics.checkNotNullExpressionValue(callableDescriptor, "superDescriptor.original");
                                            if (Intrinsics.areEqual(computeJvmDescriptor$default, MethodSignatureMappingKt.computeJvmDescriptor$default(callableDescriptor, false, false, 2, null)) == null) {
                                                return false;
                                            }
                                        }
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
                obj = 1;
                if (obj == null) {
                }
                if (classDescriptor instanceof JavaClassDescriptor) {
                    if (functionDescriptor.getInitialSignatureDescriptor() != null) {
                        if (overriddenSpecialBuiltin != null) {
                            if (SpecialBuiltinMembers.hasRealKotlinSuperClassWithOverrideOf(classDescriptor, overriddenSpecialBuiltin) != null) {
                                computeJvmDescriptor$default = MethodSignatureMappingKt.computeJvmDescriptor$default(functionDescriptor, false, false, 2, null);
                                callableDescriptor = ((FunctionDescriptor) callableDescriptor).getOriginal();
                                Intrinsics.checkNotNullExpressionValue(callableDescriptor, "superDescriptor.original");
                                if (Intrinsics.areEqual(computeJvmDescriptor$default, MethodSignatureMappingKt.computeJvmDescriptor$default(callableDescriptor, false, false, 2, null)) == null) {
                                    return true;
                                }
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @NotNull
    public Contract getContract() {
        return Contract.CONFLICTS_ONLY;
    }
}
