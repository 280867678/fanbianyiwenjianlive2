package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.text.Typography;
import org.jetbrains.annotations.NotNull;

public final class StringValue extends ConstantValue<String> {
    public StringValue(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        super(str);
    }

    @NotNull
    public SimpleType getType(@NotNull ModuleDescriptor moduleDescriptor) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "module");
        moduleDescriptor = moduleDescriptor.getBuiltIns().getStringType();
        Intrinsics.checkNotNullExpressionValue(moduleDescriptor, "module.builtIns.stringType");
        return moduleDescriptor;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Typography.quote);
        stringBuilder.append((String) getValue());
        stringBuilder.append(Typography.quote);
        return stringBuilder.toString();
    }
}
