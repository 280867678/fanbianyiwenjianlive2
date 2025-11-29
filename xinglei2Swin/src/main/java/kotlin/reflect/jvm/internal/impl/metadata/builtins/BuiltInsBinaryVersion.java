package kotlin.reflect.jvm.internal.impl.metadata.builtins;

import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import org.jetbrains.annotations.NotNull;

public final class BuiltInsBinaryVersion extends BinaryVersion {
    public static final Companion Companion = new Companion();
    @NotNull
    @JvmField
    public static final BuiltInsBinaryVersion INSTANCE = new BuiltInsBinaryVersion(1, 0, 7);
    @NotNull
    @JvmField
    public static final BuiltInsBinaryVersion INVALID_VERSION = new BuiltInsBinaryVersion(new int[0]);

    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final BuiltInsBinaryVersion readFrom(@NotNull InputStream inputStream) {
            Intrinsics.checkNotNullParameter(inputStream, "stream");
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            inputStream = new IntRange(1, dataInputStream.readInt());
            Collection arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(inputStream, 10));
            inputStream = inputStream.iterator();
            while (inputStream.hasNext()) {
                ((IntIterator) inputStream).nextInt();
                arrayList.add(Integer.valueOf(dataInputStream.readInt()));
            }
            inputStream = CollectionsKt___CollectionsKt.toIntArray(arrayList);
            return new BuiltInsBinaryVersion(Arrays.copyOf(inputStream, inputStream.length));
        }
    }

    public BuiltInsBinaryVersion(@NotNull int... iArr) {
        Intrinsics.checkNotNullParameter(iArr, "numbers");
        super(Arrays.copyOf(iArr, iArr.length));
    }

    public boolean isCompatible() {
        return isCompatibleTo(INSTANCE);
    }
}
