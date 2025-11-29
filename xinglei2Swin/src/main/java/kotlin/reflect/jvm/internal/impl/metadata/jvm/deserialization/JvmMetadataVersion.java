package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.util.Arrays;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import org.jetbrains.annotations.NotNull;

public final class JvmMetadataVersion extends BinaryVersion {
    public static final Companion Companion = new Companion();
    @NotNull
    @JvmField
    public static final JvmMetadataVersion INSTANCE = new JvmMetadataVersion(1, 4, 0);
    @NotNull
    @JvmField
    public static final JvmMetadataVersion INVALID_VERSION = new JvmMetadataVersion(new int[0]);
    private final boolean isStrictSemantics;

    public static final class Companion {
        private Companion() {
        }
    }

    public JvmMetadataVersion(@NotNull int[] iArr, boolean z) {
        Intrinsics.checkNotNullParameter(iArr, "versionArray");
        super(Arrays.copyOf(iArr, iArr.length));
        this.isStrictSemantics = z;
    }

    public JvmMetadataVersion(@NotNull int... iArr) {
        Intrinsics.checkNotNullParameter(iArr, "numbers");
        this(iArr, false);
    }

    public boolean isCompatible() {
        if (getMajor() == 1 && getMinor() == 0) {
            return false;
        }
        boolean isCompatibleTo = this.isStrictSemantics ? isCompatibleTo(INSTANCE) : getMajor() == INSTANCE.getMajor() && getMinor() <= INSTANCE.getMinor() + 1;
        if (isCompatibleTo) {
            return true;
        }
        return false;
    }
}
