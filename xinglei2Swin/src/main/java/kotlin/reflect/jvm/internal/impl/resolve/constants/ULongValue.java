package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;

public final class ULongValue extends UnsignedValueConstant<Long> {
    public ULongValue(long j) {
        super(Long.valueOf(j));
    }

    @NotNull
    public KotlinType getType(@NotNull ModuleDescriptor moduleDescriptor) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "module");
        ClassId classId = KotlinBuiltIns.FQ_NAMES.uLong;
        Intrinsics.checkNotNullExpressionValue(classId, "KotlinBuiltIns.FQ_NAMES.uLong");
        moduleDescriptor = FindClassInModuleKt.findClassAcrossModuleDependencies(moduleDescriptor, classId);
        if (moduleDescriptor != null) {
            moduleDescriptor = moduleDescriptor.getDefaultType();
            if (moduleDescriptor != null) {
                return moduleDescriptor;
            }
        }
        moduleDescriptor = ErrorUtils.createErrorType("Unsigned type ULong not found");
        Intrinsics.checkNotNullExpressionValue(moduleDescriptor, "ErrorUtils.createErrorTy…ed type ULong not found\")");
        return moduleDescriptor;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(((Number) getValue()).longValue());
        stringBuilder.append(".toULong()");
        return stringBuilder.toString();
    }
}
