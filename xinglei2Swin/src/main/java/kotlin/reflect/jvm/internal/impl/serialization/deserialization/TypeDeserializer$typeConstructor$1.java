package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;

final class TypeDeserializer$typeConstructor$1 extends Lambda implements Function1<Integer, ClassDescriptor> {
    final /* synthetic */ ProtoBuf$Type $proto;
    final /* synthetic */ TypeDeserializer this$0;

    TypeDeserializer$typeConstructor$1(TypeDeserializer typeDeserializer, ProtoBuf$Type protoBuf$Type) {
        this.this$0 = typeDeserializer;
        this.$proto = protoBuf$Type;
        super(1);
    }

    @NotNull
    public final ClassDescriptor invoke(int i) {
        i = NameResolverUtilKt.getClassId(this.this$0.c.getNameResolver(), i);
        List toMutableList = SequencesKt.toMutableList(SequencesKt.map(SequencesKt.generateSequence(this.$proto, new TypeDeserializer$typeConstructor$1$typeParametersCount$1(this)), TypeDeserializer$typeConstructor$1$typeParametersCount$2.INSTANCE));
        int count = SequencesKt.count(SequencesKt.generateSequence(i, TypeDeserializer$typeConstructor$1$classNestingLevel$1.INSTANCE));
        while (toMutableList.size() < count) {
            toMutableList.add(Integer.valueOf(0));
        }
        return this.this$0.c.getComponents().getNotFoundClasses().getClass(i, toMutableList);
    }
}
