package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class BinaryVersion {
    public static final Companion Companion = new Companion();
    private final int major;
    private final int minor;
    private final int[] numbers;
    private final int patch;
    @NotNull
    private final List<Integer> rest;

    public static final class Companion {
        private Companion() {
        }
    }

    public BinaryVersion(@NotNull int... iArr) {
        Intrinsics.checkNotNullParameter(iArr, "numbers");
        this.numbers = iArr;
        iArr = ArraysKt___ArraysKt.getOrNull(this.numbers, 0);
        int i = -1;
        this.major = iArr != null ? iArr.intValue() : -1;
        iArr = ArraysKt___ArraysKt.getOrNull(this.numbers, 1);
        this.minor = iArr != null ? iArr.intValue() : -1;
        iArr = ArraysKt___ArraysKt.getOrNull(this.numbers, 2);
        if (iArr != null) {
            i = iArr.intValue();
        }
        this.patch = i;
        iArr = this.numbers;
        this.rest = iArr.length > 3 ? CollectionsKt___CollectionsKt.toList(ArraysKt___ArraysJvmKt.asList(iArr).subList(3, this.numbers.length)) : CollectionsKt__CollectionsKt.emptyList();
    }

    public final int getMajor() {
        return this.major;
    }

    public final int getMinor() {
        return this.minor;
    }

    @NotNull
    public final int[] toArray() {
        return this.numbers;
    }

    protected final boolean isCompatibleTo(@NotNull BinaryVersion binaryVersion) {
        Intrinsics.checkNotNullParameter(binaryVersion, "ourVersion");
        int i = this.major;
        if (i == 0) {
            if (binaryVersion.major == 0 && this.minor == binaryVersion.minor) {
                return true;
            }
        } else if (i == binaryVersion.major && this.minor <= binaryVersion.minor) {
            return true;
        }
        return false;
    }

    public final boolean isAtLeast(@NotNull BinaryVersion binaryVersion) {
        Intrinsics.checkNotNullParameter(binaryVersion, "version");
        return isAtLeast(binaryVersion.major, binaryVersion.minor, binaryVersion.patch);
    }

    public final boolean isAtLeast(int i, int i2, int i3) {
        int i4 = this.major;
        boolean z = true;
        if (i4 > i) {
            return true;
        }
        if (i4 < i) {
            return false;
        }
        i = this.minor;
        if (i > i2) {
            return true;
        }
        if (i < i2) {
            return false;
        }
        if (this.patch < i3) {
            z = false;
        }
        return z;
    }

    @NotNull
    public String toString() {
        int[] toArray = toArray();
        Iterable arrayList = new ArrayList();
        for (int i : toArray) {
            if ((i != -1 ? 1 : null) == null) {
                break;
            }
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList.isEmpty() ? "unknown" : CollectionsKt___CollectionsKt.joinToString$default(arrayList, ".", null, null, 0, null, null, 62, null);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj != null && Intrinsics.areEqual(getClass(), obj.getClass())) {
            BinaryVersion binaryVersion = (BinaryVersion) obj;
            if (this.major == binaryVersion.major && this.minor == binaryVersion.minor && this.patch == binaryVersion.patch && Intrinsics.areEqual(this.rest, binaryVersion.rest) != null) {
                return true;
            }
        }
        return null;
    }

    public int hashCode() {
        int i = this.major;
        i += (i * 31) + this.minor;
        i += (i * 31) + this.patch;
        return i + ((i * 31) + this.rest.hashCode());
    }
}
