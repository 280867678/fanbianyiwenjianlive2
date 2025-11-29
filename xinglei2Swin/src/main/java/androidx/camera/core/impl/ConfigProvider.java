package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.CameraInfo;

public interface ConfigProvider<C extends Config> {
    @NonNull
    C getConfig(@Nullable CameraInfo cameraInfo);
}
