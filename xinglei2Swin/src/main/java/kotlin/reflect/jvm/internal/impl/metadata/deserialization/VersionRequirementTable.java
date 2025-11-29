package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class VersionRequirementTable {
    public static final Companion Companion = new Companion();
    @NotNull
    private static final VersionRequirementTable EMPTY = new VersionRequirementTable(CollectionsKt__CollectionsKt.emptyList());
    private final List<VersionRequirement> infos;

    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final VersionRequirementTable getEMPTY() {
            return VersionRequirementTable.EMPTY;
        }

        @NotNull
        public final VersionRequirementTable create(@NotNull kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirementTable versionRequirementTable) {
            Intrinsics.checkNotNullParameter(versionRequirementTable, "table");
            if (versionRequirementTable.getRequirementCount() == 0) {
                return getEMPTY();
            }
            versionRequirementTable = versionRequirementTable.getRequirementList();
            Intrinsics.checkNotNullExpressionValue(versionRequirementTable, "table.requirementList");
            return new VersionRequirementTable(versionRequirementTable);
        }
    }

    private VersionRequirementTable(List<VersionRequirement> list) {
        this.infos = list;
    }

    @Nullable
    public final VersionRequirement get(int i) {
        return (VersionRequirement) CollectionsKt___CollectionsKt.getOrNull(this.infos, i);
    }
}
