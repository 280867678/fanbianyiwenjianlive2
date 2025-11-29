package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirement;
import org.jetbrains.annotations.NotNull;

public final class DeserializedCallableMemberDescriptor$DefaultImpls {
    @NotNull
    public static List<VersionRequirement> getVersionRequirements(@NotNull DeserializedCallableMemberDescriptor deserializedCallableMemberDescriptor) {
        return DeserializedMemberDescriptor$DefaultImpls.getVersionRequirements(deserializedCallableMemberDescriptor);
    }
}
