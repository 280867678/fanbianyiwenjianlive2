package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import com.seven.movie.common.utils.IOUtils;
import java.util.LinkedList;
import java.util.List;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.QualifiedNameTable;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.QualifiedNameTable.QualifiedName.Kind;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.StringTable;
import org.jetbrains.annotations.NotNull;

public final class NameResolverImpl implements NameResolver {
    private final QualifiedNameTable qualifiedNames;
    private final StringTable strings;

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = new int[Kind.values().length];

        static {
            $EnumSwitchMapping$0[Kind.CLASS.ordinal()] = 1;
            $EnumSwitchMapping$0[Kind.PACKAGE.ordinal()] = 2;
            $EnumSwitchMapping$0[Kind.LOCAL.ordinal()] = 3;
        }
    }

    public NameResolverImpl(@NotNull StringTable stringTable, @NotNull QualifiedNameTable qualifiedNameTable) {
        Intrinsics.checkNotNullParameter(stringTable, "strings");
        Intrinsics.checkNotNullParameter(qualifiedNameTable, "qualifiedNames");
        this.strings = stringTable;
        this.qualifiedNames = qualifiedNameTable;
    }

    @NotNull
    public String getString(int i) {
        i = this.strings.getString(i);
        Intrinsics.checkNotNullExpressionValue(i, "strings.getString(index)");
        return i;
    }

    @NotNull
    public String getQualifiedClassName(int i) {
        i = traverseIds(i);
        List list = (List) i.component1();
        i = CollectionsKt___CollectionsKt.joinToString$default((List) i.component2(), ".", null, null, 0, null, null, 62, null);
        if (list.isEmpty()) {
            return i;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(CollectionsKt___CollectionsKt.joinToString$default(list, "/", null, null, 0, null, null, 62, null));
        stringBuilder.append(IOUtils.DIR_SEPARATOR_UNIX);
        stringBuilder.append(i);
        return stringBuilder.toString();
    }

    public boolean isLocalClassName(int i) {
        return ((Boolean) traverseIds(i).getThird()).booleanValue();
    }

    private final Triple<List<String>, List<String>, Boolean> traverseIds(int i) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        boolean z = false;
        while (i != -1) {
            i = this.qualifiedNames.getQualifiedName(i);
            StringTable stringTable = this.strings;
            Intrinsics.checkNotNullExpressionValue(i, "proto");
            String string = stringTable.getString(i.getShortName());
            Enum kind = i.getKind();
            Intrinsics.checkNotNull(kind);
            int i2 = WhenMappings.$EnumSwitchMapping$0[kind.ordinal()];
            if (i2 == 1) {
                linkedList2.addFirst(string);
            } else if (i2 == 2) {
                linkedList.addFirst(string);
            } else if (i2 == 3) {
                linkedList2.addFirst(string);
                z = true;
            }
            i = i.getParentQualifiedName();
        }
        return new Triple(linkedList, linkedList2, Boolean.valueOf(z));
    }
}
