package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type$Argument;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import org.jetbrains.annotations.NotNull;

final class TypeDeserializer$simpleType$1 extends Lambda implements Function1<ProtoBuf$Type, List<? extends ProtoBuf$Type$Argument>> {
    final /* synthetic */ TypeDeserializer this$0;

    TypeDeserializer$simpleType$1(TypeDeserializer typeDeserializer) {
        this.this$0 = typeDeserializer;
        super(1);
    }

    @NotNull
    public final List<ProtoBuf$Type$Argument> invoke(@NotNull ProtoBuf$Type protoBuf$Type) {
        Intrinsics.checkNotNullParameter(protoBuf$Type, "$this$collectAllArguments");
        Collection argumentList = protoBuf$Type.getArgumentList();
        Intrinsics.checkNotNullExpressionValue(argumentList, "argumentList");
        protoBuf$Type = ProtoTypeTableUtilKt.outerType(protoBuf$Type, this.this$0.c.getTypeTable());
        Iterable invoke = protoBuf$Type != null ? invoke(protoBuf$Type) : null;
        if (invoke == null) {
            invoke = CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt___CollectionsKt.plus(argumentList, invoke);
    }
}
