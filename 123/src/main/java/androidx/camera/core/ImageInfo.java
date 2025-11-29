package androidx.camera.core;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;

public interface ImageInfo {
    int getRotationDegrees();

    @Nullable
    @RestrictTo({Scope.LIBRARY_GROUP})
    Object getTag();

    long getTimestamp();
}
