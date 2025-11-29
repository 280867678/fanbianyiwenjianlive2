package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.ArrayList;
import java.util.List;
import kotlin.DeprecationLevel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Constructor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeAlias;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirement.Level;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirement.VersionKind;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class VersionRequirement {
    public static final Companion Companion = new Companion();
    @Nullable
    private final Integer errorCode;
    @NotNull
    private final VersionKind kind;
    @NotNull
    private final DeprecationLevel level;
    @Nullable
    private final String message;
    @NotNull
    private final Version version;

    public static final class Companion {

        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0 = new int[Level.values().length];

            static {
                $EnumSwitchMapping$0[Level.WARNING.ordinal()] = 1;
                $EnumSwitchMapping$0[Level.ERROR.ordinal()] = 2;
                $EnumSwitchMapping$0[Level.HIDDEN.ordinal()] = 3;
            }
        }

        private Companion() {
        }

        @NotNull
        public final List<VersionRequirement> create(@NotNull MessageLite messageLite, @NotNull NameResolver nameResolver, @NotNull VersionRequirementTable versionRequirementTable) {
            Intrinsics.checkNotNullParameter(messageLite, "proto");
            Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
            Intrinsics.checkNotNullParameter(versionRequirementTable, "table");
            if (messageLite instanceof ProtoBuf$Class) {
                messageLite = ((ProtoBuf$Class) messageLite).getVersionRequirementList();
            } else if (messageLite instanceof ProtoBuf$Constructor) {
                messageLite = ((ProtoBuf$Constructor) messageLite).getVersionRequirementList();
            } else if (messageLite instanceof ProtoBuf$Function) {
                messageLite = ((ProtoBuf$Function) messageLite).getVersionRequirementList();
            } else if (messageLite instanceof ProtoBuf$Property) {
                messageLite = ((ProtoBuf$Property) messageLite).getVersionRequirementList();
            } else if (messageLite instanceof ProtoBuf$TypeAlias) {
                messageLite = ((ProtoBuf$TypeAlias) messageLite).getVersionRequirementList();
            } else {
                versionRequirementTable = new StringBuilder();
                versionRequirementTable.append("Unexpected declaration: ");
                versionRequirementTable.append(messageLite.getClass());
                throw new IllegalStateException(versionRequirementTable.toString());
            }
            Intrinsics.checkNotNullExpressionValue(r5, "ids");
            Object arrayList = new ArrayList();
            for (Integer num : r5) {
                Companion companion = VersionRequirement.Companion;
                Intrinsics.checkNotNullExpressionValue(num, "id");
                VersionRequirement create = companion.create(num.intValue(), nameResolver, versionRequirementTable);
                if (create != null) {
                    arrayList.add(create);
                }
            }
            return arrayList;
        }

        @Nullable
        public final VersionRequirement create(int i, @NotNull NameResolver nameResolver, @NotNull VersionRequirementTable versionRequirementTable) {
            Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
            Intrinsics.checkNotNullParameter(versionRequirementTable, "table");
            i = versionRequirementTable.get(i);
            versionRequirementTable = null;
            if (i == 0) {
                return null;
            }
            DeprecationLevel deprecationLevel;
            Version decode = Version.Companion.decode(i.hasVersion() ? Integer.valueOf(i.getVersion()) : null, i.hasVersionFull() ? Integer.valueOf(i.getVersionFull()) : null);
            Enum level = i.getLevel();
            Intrinsics.checkNotNull(level);
            int i2 = WhenMappings.$EnumSwitchMapping$0[level.ordinal()];
            if (i2 == 1) {
                deprecationLevel = DeprecationLevel.WARNING;
            } else if (i2 == 2) {
                deprecationLevel = DeprecationLevel.ERROR;
            } else if (i2 == 3) {
                deprecationLevel = DeprecationLevel.HIDDEN;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            DeprecationLevel deprecationLevel2 = deprecationLevel;
            Integer valueOf = i.hasErrorCode() ? Integer.valueOf(i.getErrorCode()) : null;
            if (i.hasMessage()) {
                versionRequirementTable = nameResolver.getString(i.getMessage());
            }
            VersionRequirementTable versionRequirementTable2 = versionRequirementTable;
            VersionKind versionKind = i.getVersionKind();
            Intrinsics.checkNotNullExpressionValue(versionKind, "info.versionKind");
            return new VersionRequirement(decode, versionKind, deprecationLevel2, valueOf, versionRequirementTable2);
        }
    }

    public static final class Version {
        public static final Companion Companion = new Companion();
        @NotNull
        @JvmField
        public static final Version INFINITY = new Version(256, 256, 256);
        private final int major;
        private final int minor;
        private final int patch;

        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final Version decode(@Nullable Integer num, @Nullable Integer num2) {
                if (num2 != null) {
                    return new Version(num2.intValue() & 255, (num2.intValue() >> 8) & 255, (num2.intValue() >> 16) & 255);
                }
                if (num != null) {
                    return new Version(num.intValue() & 7, (num.intValue() >> 3) & 15, (num.intValue() >> 7) & 127);
                }
                return Version.INFINITY;
            }
        }

        public boolean equals(@Nullable Object obj) {
            if (this != obj) {
                if (obj instanceof Version) {
                    Version version = (Version) obj;
                    if (this.major == version.major && this.minor == version.minor && this.patch == version.patch) {
                    }
                }
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.major * 31) + this.minor) * 31) + this.patch;
        }

        public Version(int i, int i2, int i3) {
            this.major = i;
            this.minor = i2;
            this.patch = i3;
        }

        public /* synthetic */ Version(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i4 & 4) != 0) {
                i3 = 0;
            }
            this(i, i2, i3);
        }

        @NotNull
        public final String asString() {
            StringBuilder stringBuilder;
            int i;
            if (this.patch == 0) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(this.major);
                stringBuilder.append('.');
                i = this.minor;
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append(this.major);
                stringBuilder.append('.');
                stringBuilder.append(this.minor);
                stringBuilder.append('.');
                i = this.patch;
            }
            stringBuilder.append(i);
            return stringBuilder.toString();
        }

        @NotNull
        public String toString() {
            return asString();
        }
    }

    public VersionRequirement(@NotNull Version version, @NotNull VersionKind versionKind, @NotNull DeprecationLevel deprecationLevel, @Nullable Integer num, @Nullable String str) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(versionKind, "kind");
        Intrinsics.checkNotNullParameter(deprecationLevel, "level");
        this.version = version;
        this.kind = versionKind;
        this.level = deprecationLevel;
        this.errorCode = num;
        this.message = str;
    }

    @NotNull
    public final Version getVersion() {
        return this.version;
    }

    @NotNull
    public final VersionKind getKind() {
        return this.kind;
    }

    @NotNull
    public String toString() {
        String stringBuilder;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("since ");
        stringBuilder2.append(this.version);
        stringBuilder2.append(' ');
        stringBuilder2.append(this.level);
        String str = "";
        if (this.errorCode != null) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(" error ");
            stringBuilder3.append(this.errorCode);
            stringBuilder = stringBuilder3.toString();
        } else {
            stringBuilder = str;
        }
        stringBuilder2.append(stringBuilder);
        if (this.message != null) {
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append(": ");
            stringBuilder3.append(this.message);
            str = stringBuilder3.toString();
        }
        stringBuilder2.append(str);
        return stringBuilder2.toString();
    }
}
