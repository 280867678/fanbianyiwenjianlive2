package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;

final class DeserializedClassDescriptor$EnumEntryClassDescriptors$enumMemberNames$1 extends Lambda implements Function0<Set<? extends Name>> {
    final /* synthetic */ DeserializedClassDescriptor$EnumEntryClassDescriptors this$0;

    DeserializedClassDescriptor$EnumEntryClassDescriptors$enumMemberNames$1(DeserializedClassDescriptor$EnumEntryClassDescriptors deserializedClassDescriptor$EnumEntryClassDescriptors) {
        this.this$0 = deserializedClassDescriptor$EnumEntryClassDescriptors;
        super(0);
    }

    @NotNull
    public final Set<Name> invoke() {
        return this.this$0.computeEnumMemberNames();
    }
}
