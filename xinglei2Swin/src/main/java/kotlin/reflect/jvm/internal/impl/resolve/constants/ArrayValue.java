package kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.List;
import kotlin._Assertions;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;

public final class ArrayValue extends ConstantValue<List<? extends ConstantValue<?>>> {
    private final Function1<ModuleDescriptor, KotlinType> computeType;

    public ArrayValue(@NotNull List<? extends ConstantValue<?>> list, @NotNull Function1<? super ModuleDescriptor, ? extends KotlinType> function1) {
        Intrinsics.checkNotNullParameter(list, "value");
        Intrinsics.checkNotNullParameter(function1, "computeType");
        super(list);
        this.computeType = function1;
    }

    @NotNull
    public KotlinType getType(@NotNull ModuleDescriptor moduleDescriptor) {
        Object obj;
        Intrinsics.checkNotNullParameter(moduleDescriptor, "module");
        KotlinType kotlinType = (KotlinType) this.computeType.invoke(moduleDescriptor);
        if (!KotlinBuiltIns.isArray(kotlinType)) {
            if (!KotlinBuiltIns.isPrimitiveArray(kotlinType)) {
                obj = null;
                if (_Assertions.ENABLED) {
                    if (obj != null) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Type should be an array, but was ");
                        stringBuilder.append(kotlinType);
                        stringBuilder.append(": ");
                        stringBuilder.append((List) getValue());
                        throw new AssertionError(stringBuilder.toString());
                    }
                }
                return kotlinType;
            }
        }
        obj = 1;
        if (_Assertions.ENABLED) {
            if (obj != null) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Type should be an array, but was ");
                stringBuilder2.append(kotlinType);
                stringBuilder2.append(": ");
                stringBuilder2.append((List) getValue());
                throw new AssertionError(stringBuilder2.toString());
            }
        }
        return kotlinType;
    }
}
