package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirement;
import org.jetbrains.annotations.NotNull;

public final class DeserializedMemberDescriptor$DefaultImpls {
    @NotNull
    public static List<VersionRequirement> getVersionRequirements(@NotNull DeserializedMemberDescriptor deserializedMemberDescriptor) {
        return VersionRequirement.Companion.create(deserializedMemberDescriptor.getProto(), deserializedMemberDescriptor.getNameResolver(), deserializedMemberDescriptor.getVersionRequirementTable());
    }
}
