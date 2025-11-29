package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.ExtendableBuilder;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.CaptureConfig.OptionUnpacker;
import androidx.camera.core.impl.Config.Option;
import androidx.camera.core.internal.TargetConfig;
import androidx.camera.core.internal.UseCaseEventConfig;

public interface UseCaseConfig<T extends UseCase> extends TargetConfig<T>, Config, UseCaseEventConfig, ImageInputConfig {
    public static final Option<CameraSelector> OPTION_CAMERA_SELECTOR = Option.create("camerax.core.useCase.cameraSelector", CameraSelector.class);
    public static final Option<OptionUnpacker> OPTION_CAPTURE_CONFIG_UNPACKER = Option.create("camerax.core.useCase.captureConfigUnpacker", OptionUnpacker.class);
    public static final Option<CaptureConfig> OPTION_DEFAULT_CAPTURE_CONFIG = Option.create("camerax.core.useCase.defaultCaptureConfig", CaptureConfig.class);
    public static final Option<SessionConfig> OPTION_DEFAULT_SESSION_CONFIG = Option.create("camerax.core.useCase.defaultSessionConfig", SessionConfig.class);
    public static final Option<SessionConfig.OptionUnpacker> OPTION_SESSION_CONFIG_UNPACKER = Option.create("camerax.core.useCase.sessionConfigUnpacker", SessionConfig.OptionUnpacker.class);
    public static final Option<Integer> OPTION_SURFACE_OCCUPANCY_PRIORITY = Option.create("camerax.core.useCase.surfaceOccupancyPriority", Integer.TYPE);

    public interface Builder<T extends UseCase, C extends UseCaseConfig<T>, B> extends androidx.camera.core.internal.TargetConfig.Builder<T, B>, ExtendableBuilder<T>, androidx.camera.core.internal.UseCaseEventConfig.Builder<B> {
        @NonNull
        C getUseCaseConfig();

        @NonNull
        B setCameraSelector(@NonNull CameraSelector cameraSelector);

        @NonNull
        B setCaptureOptionUnpacker(@NonNull OptionUnpacker optionUnpacker);

        @NonNull
        B setDefaultCaptureConfig(@NonNull CaptureConfig captureConfig);

        @NonNull
        B setDefaultSessionConfig(@NonNull SessionConfig sessionConfig);

        @NonNull
        B setSessionOptionUnpacker(@NonNull SessionConfig.OptionUnpacker optionUnpacker);

        @NonNull
        B setSurfaceOccupancyPriority(int i);
    }

    @NonNull
    CameraSelector getCameraSelector();

    @Nullable
    CameraSelector getCameraSelector(@Nullable CameraSelector cameraSelector);

    @NonNull
    OptionUnpacker getCaptureOptionUnpacker();

    @Nullable
    OptionUnpacker getCaptureOptionUnpacker(@Nullable OptionUnpacker optionUnpacker);

    @NonNull
    CaptureConfig getDefaultCaptureConfig();

    @Nullable
    CaptureConfig getDefaultCaptureConfig(@Nullable CaptureConfig captureConfig);

    @NonNull
    SessionConfig getDefaultSessionConfig();

    @Nullable
    SessionConfig getDefaultSessionConfig(@Nullable SessionConfig sessionConfig);

    @NonNull
    SessionConfig.OptionUnpacker getSessionOptionUnpacker();

    @Nullable
    SessionConfig.OptionUnpacker getSessionOptionUnpacker(@Nullable SessionConfig.OptionUnpacker optionUnpacker);

    int getSurfaceOccupancyPriority();

    int getSurfaceOccupancyPriority(int i);
}
