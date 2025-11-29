package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Collection;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;

final class DeserializedPackageFragmentImpl$initialize$1 extends Lambda implements Function0<Collection<? extends Name>> {
    final /* synthetic */ DeserializedPackageFragmentImpl this$0;

    DeserializedPackageFragmentImpl$initialize$1(DeserializedPackageFragmentImpl deserializedPackageFragmentImpl) {
        this.this$0 = deserializedPackageFragmentImpl;
        super(0);
    }

    @NotNull
    public final Collection<Name> invoke() {
        Iterable allClassIds = this.this$0.getClassDataFinder().getAllClassIds();
        Iterable<ClassId> arrayList = new ArrayList();
        for (Object next : allClassIds) {
            ClassId classId = (ClassId) next;
            Object obj = (classId.isNestedClass() || ClassDeserializer.Companion.getBLACK_LIST().contains(classId)) ? null : 1;
            if (obj != null) {
                arrayList.add(next);
            }
        }
        Collection<Name> arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        for (ClassId shortClassName : arrayList) {
            arrayList2.add(shortClassName.getShortClassName());
        }
        return arrayList2;
    }
}
