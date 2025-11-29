package androidx.camera.core;

import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;

@AutoValue
abstract class ImmutableImageInfo implements ImageInfo {
    public abstract int getRotationDegrees();

    @Nullable
    public abstract Object getTag();

    public abstract long getTimestamp();

    ImmutableImageInfo() {
    }

    public static ImageInfo create(@Nullable Object obj, long j, int i) {
        return new AutoValue_ImmutableImageInfo(obj, j, i);
    }
}
