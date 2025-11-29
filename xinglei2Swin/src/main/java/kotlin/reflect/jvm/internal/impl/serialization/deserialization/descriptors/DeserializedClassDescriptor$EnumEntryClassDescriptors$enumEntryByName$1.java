package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.EnumEntrySyntheticClassDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$EnumEntry;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class DeserializedClassDescriptor$EnumEntryClassDescriptors$enumEntryByName$1 extends Lambda implements Function1<Name, ClassDescriptor> {
    final /* synthetic */ DeserializedClassDescriptor$EnumEntryClassDescriptors this$0;

    DeserializedClassDescriptor$EnumEntryClassDescriptors$enumEntryByName$1(DeserializedClassDescriptor$EnumEntryClassDescriptors deserializedClassDescriptor$EnumEntryClassDescriptors) {
        this.this$0 = deserializedClassDescriptor$EnumEntryClassDescriptors;
        super(1);
    }

    @Nullable
    public final ClassDescriptor invoke(@NotNull Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        ProtoBuf$EnumEntry protoBuf$EnumEntry = (ProtoBuf$EnumEntry) this.this$0.enumEntryProtos.get(name);
        if (protoBuf$EnumEntry == null) {
            return null;
        }
        StorageManager storageManager = this.this$0.this$0.getC().getStorageManager();
        DeserializedClassDescriptor$EnumEntryClassDescriptors deserializedClassDescriptor$EnumEntryClassDescriptors = this.this$0;
        return EnumEntrySyntheticClassDescriptor.create(storageManager, deserializedClassDescriptor$EnumEntryClassDescriptors.this$0, name, deserializedClassDescriptor$EnumEntryClassDescriptors.enumMemberNames, new DeserializedAnnotations(this.this$0.this$0.getC().getStorageManager(), new DeserializedClassDescriptor$EnumEntryClassDescriptors$enumEntryByName$1$$special$$inlined$let$lambda$1(protoBuf$EnumEntry, this, name)), SourceElement.NO_SOURCE);
    }
}
