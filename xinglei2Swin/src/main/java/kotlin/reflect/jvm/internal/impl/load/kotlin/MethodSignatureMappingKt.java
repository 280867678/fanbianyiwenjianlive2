package kotlin.reflect.jvm.internal.impl.load.kotlin;

import androidx.exifinterface.media.ExifInterface;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers;
import kotlin.reflect.jvm.internal.impl.load.kotlin.JvmType.Object;
import kotlin.reflect.jvm.internal.impl.load.kotlin.JvmType.Primitive;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MethodSignatureMappingKt {
    @NotNull
    public static final String computeJvmDescriptor(@NotNull FunctionDescriptor functionDescriptor, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(functionDescriptor, "$this$computeJvmDescriptor");
        StringBuilder stringBuilder = new StringBuilder();
        if (z2) {
            if (functionDescriptor instanceof ConstructorDescriptor) {
                z2 = "<init>";
            } else {
                z2 = functionDescriptor.getName().asString();
                Intrinsics.checkNotNullExpressionValue(z2, "name.asString()");
            }
            stringBuilder.append(z2);
        }
        stringBuilder.append("(");
        z2 = functionDescriptor.getExtensionReceiverParameter();
        if (z2) {
            Intrinsics.checkNotNullExpressionValue(z2, "it");
            z2 = z2.getType();
            Intrinsics.checkNotNullExpressionValue(z2, "it.type");
            appendErasedType(stringBuilder, z2);
        }
        for (ValueParameterDescriptor valueParameterDescriptor : functionDescriptor.getValueParameters()) {
            Intrinsics.checkNotNullExpressionValue(valueParameterDescriptor, "parameter");
            KotlinType type = valueParameterDescriptor.getType();
            Intrinsics.checkNotNullExpressionValue(type, "parameter.type");
            appendErasedType(stringBuilder, type);
        }
        stringBuilder.append(")");
        if (z) {
            if (TypeSignatureMappingKt.hasVoidReturnType(functionDescriptor)) {
                stringBuilder.append(ExifInterface.GPS_MEASUREMENT_INTERRUPTED);
            } else {
                functionDescriptor = functionDescriptor.getReturnType();
                Intrinsics.checkNotNull(functionDescriptor);
                Intrinsics.checkNotNullExpressionValue(functionDescriptor, "returnType!!");
                appendErasedType(stringBuilder, functionDescriptor);
            }
        }
        functionDescriptor = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(functionDescriptor, "StringBuilder().apply(builderAction).toString()");
        return functionDescriptor;
    }

    public static /* synthetic */ String computeJvmDescriptor$default(FunctionDescriptor functionDescriptor, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != null) {
            z = true;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        return computeJvmDescriptor(functionDescriptor, z, z2);
    }

    public static final boolean forceSingleValueParameterBoxing(@NotNull CallableDescriptor callableDescriptor) {
        Intrinsics.checkNotNullParameter(callableDescriptor, "f");
        boolean z = false;
        if (!(callableDescriptor instanceof FunctionDescriptor)) {
            return false;
        }
        FunctionDescriptor functionDescriptor = (FunctionDescriptor) callableDescriptor;
        if (functionDescriptor.getValueParameters().size() == 1 && SpecialBuiltinMembers.isFromJavaOrBuiltins((CallableMemberDescriptor) callableDescriptor) == null) {
            if ((Intrinsics.areEqual(functionDescriptor.getName().asString(), (Object) "remove") ^ 1) == null) {
                callableDescriptor = functionDescriptor.getOriginal();
                Intrinsics.checkNotNullExpressionValue(callableDescriptor, "f.original");
                List valueParameters = callableDescriptor.getValueParameters();
                Intrinsics.checkNotNullExpressionValue(valueParameters, "f.original.valueParameters");
                callableDescriptor = CollectionsKt___CollectionsKt.single(valueParameters);
                Intrinsics.checkNotNullExpressionValue(callableDescriptor, "f.original.valueParameters.single()");
                callableDescriptor = ((ValueParameterDescriptor) callableDescriptor).getType();
                Intrinsics.checkNotNullExpressionValue(callableDescriptor, "f.original.valueParameters.single().type");
                callableDescriptor = mapToJvmType(callableDescriptor);
                JvmPrimitiveType jvmPrimitiveType = null;
                if (!(callableDescriptor instanceof Primitive)) {
                    callableDescriptor = null;
                }
                Primitive primitive = (Primitive) callableDescriptor;
                if (primitive != null) {
                    jvmPrimitiveType = primitive.getJvmPrimitiveType();
                }
                if (jvmPrimitiveType != JvmPrimitiveType.INT) {
                    return false;
                }
                callableDescriptor = BuiltinMethodsWithSpecialGenericSignature.getOverriddenBuiltinFunctionWithErasedValueParametersInJava(functionDescriptor);
                if (callableDescriptor != null) {
                    CallableDescriptor original = callableDescriptor.getOriginal();
                    Intrinsics.checkNotNullExpressionValue(original, "overridden.original");
                    List valueParameters2 = original.getValueParameters();
                    Intrinsics.checkNotNullExpressionValue(valueParameters2, "overridden.original.valueParameters");
                    Object single = CollectionsKt___CollectionsKt.single(valueParameters2);
                    Intrinsics.checkNotNullExpressionValue(single, "overridden.original.valueParameters.single()");
                    KotlinType type = ((ValueParameterDescriptor) single).getType();
                    Intrinsics.checkNotNullExpressionValue(type, "overridden.original.valueParameters.single().type");
                    JvmType mapToJvmType = mapToJvmType(type);
                    callableDescriptor = callableDescriptor.getContainingDeclaration();
                    Intrinsics.checkNotNullExpressionValue(callableDescriptor, "overridden.containingDeclaration");
                    if (!(Intrinsics.areEqual(DescriptorUtilsKt.getFqNameUnsafe(callableDescriptor), KotlinBuiltIns.FQ_NAMES.mutableCollection.toUnsafe()) == null || (mapToJvmType instanceof Object) == null || Intrinsics.areEqual(((Object) mapToJvmType).getInternalName(), (Object) "java/lang/Object") == null)) {
                        z = true;
                    }
                }
            }
        }
        return z;
    }

    @NotNull
    public static final String getInternalName(@NotNull ClassDescriptor classDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "$this$internalName");
        JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.INSTANCE;
        FqNameUnsafe toUnsafe = DescriptorUtilsKt.getFqNameSafe(classDescriptor).toUnsafe();
        Intrinsics.checkNotNullExpressionValue(toUnsafe, "fqNameSafe.toUnsafe()");
        ClassId mapKotlinToJava = javaToKotlinClassMap.mapKotlinToJava(toUnsafe);
        if (mapKotlinToJava == null) {
            return TypeSignatureMappingKt.computeInternalName$default(classDescriptor, null, 2, null);
        }
        classDescriptor = JvmClassName.byClassId(mapKotlinToJava);
        Intrinsics.checkNotNullExpressionValue(classDescriptor, "JvmClassName.byClassId(it)");
        classDescriptor = classDescriptor.getInternalName();
        Intrinsics.checkNotNullExpressionValue(classDescriptor, "JvmClassName.byClassId(it).internalName");
        return classDescriptor;
    }

    private static final void appendErasedType(StringBuilder stringBuilder, KotlinType kotlinType) {
        stringBuilder.append(mapToJvmType(kotlinType));
    }

    @NotNull
    public static final JvmType mapToJvmType(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "$this$mapToJvmType");
        return (JvmType) TypeSignatureMappingKt.mapType$default(kotlinType, JvmTypeFactoryImpl.INSTANCE, TypeMappingMode.DEFAULT, TypeMappingConfigurationImpl.INSTANCE, null, null, 32, null);
    }

    @Nullable
    public static final String computeJvmSignature(@NotNull CallableDescriptor callableDescriptor) {
        Intrinsics.checkNotNullParameter(callableDescriptor, "$this$computeJvmSignature");
        SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.INSTANCE;
        if (DescriptorUtils.isLocal(callableDescriptor)) {
            return null;
        }
        DeclarationDescriptor containingDeclaration = callableDescriptor.getContainingDeclaration();
        if (!(containingDeclaration instanceof ClassDescriptor)) {
            containingDeclaration = null;
        }
        ClassDescriptor classDescriptor = (ClassDescriptor) containingDeclaration;
        if (classDescriptor != null) {
            Name name = classDescriptor.getName();
            Intrinsics.checkNotNullExpressionValue(name, "classDescriptor.name");
            if (name.isSpecial()) {
                return null;
            }
            callableDescriptor = callableDescriptor.getOriginal();
            if (!(callableDescriptor instanceof SimpleFunctionDescriptor)) {
                callableDescriptor = null;
            }
            SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) callableDescriptor;
            if (simpleFunctionDescriptor != null) {
                return signatureBuildingComponents.signature(classDescriptor, computeJvmDescriptor$default(simpleFunctionDescriptor, false, false, 3, null));
            }
        }
        return null;
    }
}
