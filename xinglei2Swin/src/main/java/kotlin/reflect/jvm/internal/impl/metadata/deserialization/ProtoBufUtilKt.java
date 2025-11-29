package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.GeneratedExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ProtoBufUtilKt {
    @Nullable
    public static final <M extends ExtendableMessage<M>, T> T getExtensionOrNull(@NotNull ExtendableMessage<M> extendableMessage, @NotNull GeneratedExtension<M, T> generatedExtension) {
        Intrinsics.checkNotNullParameter(extendableMessage, "$this$getExtensionOrNull");
        Intrinsics.checkNotNullParameter(generatedExtension, "extension");
        return extendableMessage.hasExtension(generatedExtension) ? extendableMessage.getExtension(generatedExtension) : null;
    }

    @Nullable
    public static final <M extends ExtendableMessage<M>, T> T getExtensionOrNull(@NotNull ExtendableMessage<M> extendableMessage, @NotNull GeneratedExtension<M, List<T>> generatedExtension, int i) {
        Intrinsics.checkNotNullParameter(extendableMessage, "$this$getExtensionOrNull");
        Intrinsics.checkNotNullParameter(generatedExtension, "extension");
        return i < extendableMessage.getExtensionCount(generatedExtension) ? extendableMessage.getExtension(generatedExtension, i) : null;
    }
}
