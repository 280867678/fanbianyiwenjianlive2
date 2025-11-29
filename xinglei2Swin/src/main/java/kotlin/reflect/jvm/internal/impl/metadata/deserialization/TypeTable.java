package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import org.jetbrains.annotations.NotNull;

public final class TypeTable {
    @NotNull
    private final List<ProtoBuf$Type> types;

    public TypeTable(@NotNull kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeTable typeTable) {
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        List typeList = typeTable.getTypeList();
        if (typeTable.hasFirstNullable()) {
            int firstNullable = typeTable.getFirstNullable();
            typeTable = typeTable.getTypeList();
            Intrinsics.checkNotNullExpressionValue(typeTable, "typeTable.typeList");
            Collection arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(typeTable, 10));
            int i = 0;
            for (Object next : typeTable) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Object next2 = (ProtoBuf$Type) next2;
                if (i >= firstNullable) {
                    next2 = next2.toBuilder().setNullable(true).build();
                }
                arrayList.add(next2);
                i = i2;
            }
            typeList = arrayList;
        }
        Intrinsics.checkNotNullExpressionValue(typeList, "run {\n        val origin… else originalTypes\n    }");
        this.types = typeList;
    }

    @NotNull
    public final ProtoBuf$Type get(int i) {
        return (ProtoBuf$Type) this.types.get(i);
    }
}
