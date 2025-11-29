package kotlin.reflect.jvm.internal.impl.descriptors;

import org.jetbrains.annotations.NotNull;

public interface SimpleFunctionDescriptor extends FunctionDescriptor {
    @NotNull
    FunctionDescriptor$CopyBuilder<? extends SimpleFunctionDescriptor> newCopyBuilder();
}
