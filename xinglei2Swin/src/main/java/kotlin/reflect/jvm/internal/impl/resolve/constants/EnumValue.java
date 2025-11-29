package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;

public final class EnumValue extends ConstantValue<Pair<? extends ClassId, ? extends Name>> {
    @NotNull
    private final ClassId enumClassId;
    @NotNull
    private final Name enumEntryName;

    public EnumValue(@NotNull ClassId classId, @NotNull Name name) {
        Intrinsics.checkNotNullParameter(classId, "enumClassId");
        Intrinsics.checkNotNullParameter(name, "enumEntryName");
        super(TuplesKt.to(classId, name));
        this.enumClassId = classId;
        this.enumEntryName = name;
    }

    @NotNull
    public final Name getEnumEntryName() {
        return this.enumEntryName;
    }

    @NotNull
    public KotlinType getType(@NotNull ModuleDescriptor moduleDescriptor) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "module");
        moduleDescriptor = FindClassInModuleKt.findClassAcrossModuleDependencies(moduleDescriptor, this.enumClassId);
        if (moduleDescriptor != null) {
            if (!DescriptorUtils.isEnumClass(moduleDescriptor)) {
                moduleDescriptor = null;
            }
            if (moduleDescriptor != null) {
                moduleDescriptor = moduleDescriptor.getDefaultType();
                if (moduleDescriptor != null) {
                    return moduleDescriptor;
                }
            }
        }
        moduleDescriptor = new StringBuilder();
        moduleDescriptor.append("Containing class for error-class based enum entry ");
        moduleDescriptor.append(this.enumClassId);
        moduleDescriptor.append('.');
        moduleDescriptor.append(this.enumEntryName);
        moduleDescriptor = ErrorUtils.createErrorType(moduleDescriptor.toString());
        Intrinsics.checkNotNullExpressionValue(moduleDescriptor, "ErrorUtils.createErrorTy…mClassId.$enumEntryName\")");
        return moduleDescriptor;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.enumClassId.getShortClassName());
        stringBuilder.append('.');
        stringBuilder.append(this.enumEntryName);
        return stringBuilder.toString();
    }
}
