package androidx.camera.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.Config.Option;
import androidx.camera.core.impl.Config.OptionMatcher;
import androidx.camera.core.impl.MutableConfig;
import androidx.camera.core.impl.MutableOptionsBundle;
import androidx.camera.core.impl.OptionsBundle;
import androidx.camera.core.internal.TargetConfig;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import org.apache.commons.cli.HelpFormatter;

public final class CameraXConfig implements TargetConfig<CameraX>, Config {
    static final Option<Executor> OPTION_CAMERA_EXECUTOR = Option.create("camerax.core.appConfig.cameraExecutor", Executor.class);
    static final Option<androidx.camera.core.impl.CameraFactory.Provider> OPTION_CAMERA_FACTORY_PROVIDER = Option.create("camerax.core.appConfig.cameraFactoryProvider", androidx.camera.core.impl.CameraFactory.Provider.class);
    static final Option<androidx.camera.core.impl.CameraDeviceSurfaceManager.Provider> OPTION_DEVICE_SURFACE_MANAGER_PROVIDER = Option.create("camerax.core.appConfig.deviceSurfaceManagerProvider", androidx.camera.core.impl.CameraDeviceSurfaceManager.Provider.class);
    static final Option<androidx.camera.core.impl.UseCaseConfigFactory.Provider> OPTION_USECASE_CONFIG_FACTORY_PROVIDER = Option.create("camerax.core.appConfig.useCaseConfigFactoryProvider", androidx.camera.core.impl.UseCaseConfigFactory.Provider.class);
    private final OptionsBundle mConfig;

    public static final class Builder implements androidx.camera.core.internal.TargetConfig.Builder<CameraX, Builder> {
        private final MutableOptionsBundle mMutableConfig;

        @RestrictTo({Scope.LIBRARY_GROUP})
        public Builder() {
            this(MutableOptionsBundle.create());
        }

        private Builder(MutableOptionsBundle mutableOptionsBundle) {
            Class cls = CameraX.class;
            this.mMutableConfig = mutableOptionsBundle;
            Class cls2 = (Class) mutableOptionsBundle.retrieveOption(TargetConfig.OPTION_TARGET_CLASS, null);
            if (cls2 != null) {
                if (!cls2.equals(cls)) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Invalid target class configuration for ");
                    stringBuilder.append(this);
                    stringBuilder.append(": ");
                    stringBuilder.append(cls2);
                    throw new IllegalArgumentException(stringBuilder.toString());
                }
            }
            setTargetClass(cls);
        }

        @NonNull
        public static Builder fromConfig(@NonNull CameraXConfig cameraXConfig) {
            return new Builder(MutableOptionsBundle.from(cameraXConfig));
        }

        @NonNull
        @RestrictTo({Scope.LIBRARY_GROUP})
        public Builder setCameraFactoryProvider(@NonNull androidx.camera.core.impl.CameraFactory.Provider provider) {
            getMutableConfig().insertOption(CameraXConfig.OPTION_CAMERA_FACTORY_PROVIDER, provider);
            return this;
        }

        @NonNull
        @RestrictTo({Scope.LIBRARY_GROUP})
        public Builder setDeviceSurfaceManagerProvider(@NonNull androidx.camera.core.impl.CameraDeviceSurfaceManager.Provider provider) {
            getMutableConfig().insertOption(CameraXConfig.OPTION_DEVICE_SURFACE_MANAGER_PROVIDER, provider);
            return this;
        }

        @NonNull
        @RestrictTo({Scope.LIBRARY_GROUP})
        public Builder setUseCaseConfigFactoryProvider(@NonNull androidx.camera.core.impl.UseCaseConfigFactory.Provider provider) {
            getMutableConfig().insertOption(CameraXConfig.OPTION_USECASE_CONFIG_FACTORY_PROVIDER, provider);
            return this;
        }

        @NonNull
        public Builder setCameraExecutor(@NonNull Executor executor) {
            getMutableConfig().insertOption(CameraXConfig.OPTION_CAMERA_EXECUTOR, executor);
            return this;
        }

        @NonNull
        private MutableConfig getMutableConfig() {
            return this.mMutableConfig;
        }

        @NonNull
        public CameraXConfig build() {
            return new CameraXConfig(OptionsBundle.from(this.mMutableConfig));
        }

        @NonNull
        @RestrictTo({Scope.LIBRARY_GROUP})
        public Builder setTargetClass(@NonNull Class<CameraX> cls) {
            getMutableConfig().insertOption(TargetConfig.OPTION_TARGET_CLASS, cls);
            if (getMutableConfig().retrieveOption(TargetConfig.OPTION_TARGET_NAME, null) == null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(cls.getCanonicalName());
                stringBuilder.append(HelpFormatter.DEFAULT_OPT_PREFIX);
                stringBuilder.append(UUID.randomUUID());
                setTargetName(stringBuilder.toString());
            }
            return this;
        }

        @NonNull
        @RestrictTo({Scope.LIBRARY_GROUP})
        public Builder setTargetName(@NonNull String str) {
            getMutableConfig().insertOption(TargetConfig.OPTION_TARGET_NAME, str);
            return this;
        }
    }

    public interface Provider {
        @NonNull
        CameraXConfig getCameraXConfig();
    }

    CameraXConfig(OptionsBundle optionsBundle) {
        this.mConfig = optionsBundle;
    }

    @Nullable
    @RestrictTo({Scope.LIBRARY_GROUP})
    public androidx.camera.core.impl.CameraFactory.Provider getCameraFactoryProvider(@Nullable androidx.camera.core.impl.CameraFactory.Provider provider) {
        return (androidx.camera.core.impl.CameraFactory.Provider) this.mConfig.retrieveOption(OPTION_CAMERA_FACTORY_PROVIDER, provider);
    }

    @Nullable
    @RestrictTo({Scope.LIBRARY_GROUP})
    public androidx.camera.core.impl.CameraDeviceSurfaceManager.Provider getDeviceSurfaceManagerProvider(@Nullable androidx.camera.core.impl.CameraDeviceSurfaceManager.Provider provider) {
        return (androidx.camera.core.impl.CameraDeviceSurfaceManager.Provider) this.mConfig.retrieveOption(OPTION_DEVICE_SURFACE_MANAGER_PROVIDER, provider);
    }

    @Nullable
    @RestrictTo({Scope.LIBRARY_GROUP})
    public androidx.camera.core.impl.UseCaseConfigFactory.Provider getUseCaseConfigFactoryProvider(@Nullable androidx.camera.core.impl.UseCaseConfigFactory.Provider provider) {
        return (androidx.camera.core.impl.UseCaseConfigFactory.Provider) this.mConfig.retrieveOption(OPTION_USECASE_CONFIG_FACTORY_PROVIDER, provider);
    }

    @Nullable
    @RestrictTo({Scope.LIBRARY_GROUP})
    public Executor getCameraExecutor(@Nullable Executor executor) {
        return (Executor) this.mConfig.retrieveOption(OPTION_CAMERA_EXECUTOR, executor);
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    public boolean containsOption(@NonNull Option<?> option) {
        return this.mConfig.containsOption(option);
    }

    @Nullable
    @RestrictTo({Scope.LIBRARY_GROUP})
    public <ValueT> ValueT retrieveOption(@NonNull Option<ValueT> option) {
        return this.mConfig.retrieveOption(option);
    }

    @Nullable
    @RestrictTo({Scope.LIBRARY_GROUP})
    public <ValueT> ValueT retrieveOption(@NonNull Option<ValueT> option, @Nullable ValueT valueT) {
        return this.mConfig.retrieveOption(option, valueT);
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    public void findOptions(@NonNull String str, @NonNull OptionMatcher optionMatcher) {
        this.mConfig.findOptions(str, optionMatcher);
    }

    @NonNull
    @RestrictTo({Scope.LIBRARY_GROUP})
    public Set<Option<?>> listOptions() {
        return this.mConfig.listOptions();
    }

    @Nullable
    @RestrictTo({Scope.LIBRARY_GROUP})
    public Class<CameraX> getTargetClass(@Nullable Class<CameraX> cls) {
        return (Class) retrieveOption(TargetConfig.OPTION_TARGET_CLASS, cls);
    }

    @NonNull
    @RestrictTo({Scope.LIBRARY_GROUP})
    public Class<CameraX> getTargetClass() {
        return (Class) retrieveOption(TargetConfig.OPTION_TARGET_CLASS);
    }

    @Nullable
    @RestrictTo({Scope.LIBRARY_GROUP})
    public String getTargetName(@Nullable String str) {
        return (String) retrieveOption(TargetConfig.OPTION_TARGET_NAME, str);
    }

    @NonNull
    @RestrictTo({Scope.LIBRARY_GROUP})
    public String getTargetName() {
        return (String) retrieveOption(TargetConfig.OPTION_TARGET_NAME);
    }
}
