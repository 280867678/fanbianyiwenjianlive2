package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.CameraInfo;
import java.util.HashMap;
import java.util.Map;

public final class ExtendableUseCaseConfigFactory implements UseCaseConfigFactory {
    private final Map<Class<?>, ConfigProvider<?>> mDefaultProviders = new HashMap();

    public <C extends Config> void installDefaultProvider(@NonNull Class<C> cls, @NonNull ConfigProvider<C> configProvider) {
        this.mDefaultProviders.put(cls, configProvider);
    }

    @Nullable
    public <C extends UseCaseConfig<?>> C getConfig(@NonNull Class<C> cls, @Nullable CameraInfo cameraInfo) {
        ConfigProvider configProvider = (ConfigProvider) this.mDefaultProviders.get(cls);
        return configProvider != null ? (UseCaseConfig) configProvider.getConfig(cameraInfo) : null;
    }
}
