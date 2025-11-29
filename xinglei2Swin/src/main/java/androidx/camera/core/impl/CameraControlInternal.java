package androidx.camera.core.impl;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.CameraControl;
import androidx.camera.core.FocusMeteringAction;
import androidx.camera.core.FocusMeteringResult;
import androidx.camera.core.impl.utils.futures.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

public interface CameraControlInternal extends CameraControl {
    public static final CameraControlInternal DEFAULT_EMPTY_INSTANCE = new CameraControlInternal() {
        public void cancelAfAeTrigger(boolean z, boolean z2) {
        }

        public int getFlashMode() {
            return 2;
        }

        public void setCropRegion(@Nullable Rect rect) {
        }

        public void setFlashMode(int i) {
        }

        public void submitCaptureRequests(@NonNull List<CaptureConfig> list) {
        }

        public void triggerAePrecapture() {
        }

        public void triggerAf() {
        }

        @NonNull
        public ListenableFuture<Void> enableTorch(boolean z) {
            return Futures.immediateFuture(false);
        }

        @NonNull
        public ListenableFuture<FocusMeteringResult> startFocusAndMetering(@NonNull FocusMeteringAction focusMeteringAction) {
            return Futures.immediateFuture(FocusMeteringResult.emptyInstance());
        }

        @NonNull
        public ListenableFuture<Void> cancelFocusAndMetering() {
            return Futures.immediateFuture(null);
        }

        @NonNull
        public ListenableFuture<Void> setZoomRatio(float f) {
            return Futures.immediateFuture(0.0f);
        }

        @NonNull
        public ListenableFuture<Void> setLinearZoom(float f) {
            return Futures.immediateFuture(0.0f);
        }
    };

    public interface ControlUpdateCallback {
        void onCameraControlCaptureRequests(@NonNull List<CaptureConfig> list);

        void onCameraControlUpdateSessionConfig(@NonNull SessionConfig sessionConfig);
    }

    void cancelAfAeTrigger(boolean z, boolean z2);

    int getFlashMode();

    void setCropRegion(@Nullable Rect rect);

    void setFlashMode(int i);

    void submitCaptureRequests(@NonNull List<CaptureConfig> list);

    void triggerAePrecapture();

    void triggerAf();
}
