package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.CameraCaptureMetaData.AeState;
import androidx.camera.core.impl.CameraCaptureMetaData.AfMode;
import androidx.camera.core.impl.CameraCaptureMetaData.AfState;
import androidx.camera.core.impl.CameraCaptureMetaData.AwbState;
import androidx.camera.core.impl.CameraCaptureMetaData.FlashState;

public interface CameraCaptureResult {

    public static final class EmptyCameraCaptureResult implements CameraCaptureResult {
        @Nullable
        public Object getTag() {
            return null;
        }

        public long getTimestamp() {
            return -1;
        }

        @NonNull
        public static CameraCaptureResult create() {
            return new EmptyCameraCaptureResult();
        }

        @NonNull
        public AfMode getAfMode() {
            return AfMode.UNKNOWN;
        }

        @NonNull
        public AfState getAfState() {
            return AfState.UNKNOWN;
        }

        @NonNull
        public AeState getAeState() {
            return AeState.UNKNOWN;
        }

        @NonNull
        public AwbState getAwbState() {
            return AwbState.UNKNOWN;
        }

        @NonNull
        public FlashState getFlashState() {
            return FlashState.UNKNOWN;
        }
    }

    @NonNull
    AeState getAeState();

    @NonNull
    AfMode getAfMode();

    @NonNull
    AfState getAfState();

    @NonNull
    AwbState getAwbState();

    @NonNull
    FlashState getFlashState();

    @Nullable
    Object getTag();

    long getTimestamp();
}
