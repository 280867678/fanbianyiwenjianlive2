package io.agora.capture.video.camera;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGLContext;
import android.util.Log;
import io.agora.capture.framework.modules.producers.VideoProducer;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class VideoCapture extends VideoProducer {
    public static final int ERROR_CAMERA_DEVICE = 4;
    public static final int ERROR_CAMERA_DISABLED = 3;
    public static final int ERROR_CAMERA_DISCONNECTED = 6;
    public static final int ERROR_CAMERA_SERVICE = 5;
    public static final int ERROR_CANNOT_OPEN_MORE = 2;
    public static final int ERROR_IN_USE = 1;
    public static final int ERROR_UNKNOWN = 0;
    private static final String TAG = "VideoCapture";
    boolean cameraSteady;
    int curCameraFacing;
    boolean firstFrame;
    int lastCameraFacing;
    String mCamera2Id;
    int mCameraId;
    boolean mNeedsPreview;
    int mPreviewHeight;
    int mPreviewWidth;
    int pCameraNativeOrientation;
    VideoCaptureFormat pCaptureFormat;
    Context pContext;
    EGLContext pEGLContext;
    boolean pInvertDeviceOrientationReadings;
    SurfaceTexture pPreviewSurfaceTexture;
    int pPreviewTextureId = -1;
    byte[] pYUVImage;
    VideoCaptureStateListener stateListener;

    /* loaded from: classes2.dex */
    public interface VideoCaptureStateListener {
        void onCameraCaptureError(int i, String str);

        void onFirstCapturedFrame(int i, int i2);
    }

    public abstract boolean allocate(int i, int i2, int i3, int i4);

    public abstract void deallocate(boolean z);

    protected abstract int getNumberOfCameras();

    protected abstract void handleCaptureError(int i);

    public abstract void startCaptureMaybeAsync(boolean z);

    protected abstract void startPreview();

    public abstract void stopCaptureAndBlockUntilStopped();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class FrameRateRange {
        int max;
        int min;

        /* JADX INFO: Access modifiers changed from: package-private */
        public FrameRateRange(int i, int i2) {
            this.min = i;
            this.max = i2;
        }
    }

    /* loaded from: classes2.dex */
    public enum CameraState {
        OPENING,
        CONFIGURING,
        STARTED,
        STOPPING,
        STOPPED;

        @Override // java.lang.Enum
        public String toString() {
            switch (this) {
                case OPENING:
                    return "opening";
                case CONFIGURING:
                    return "configure";
                case STARTED:
                    return "started";
                case STOPPING:
                    return "stopping";
                case STOPPED:
                    return "stopped";
                default:
                    return "";
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public VideoCapture(Context context) {
        this.pContext = context;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void deallocate() {
        deallocate(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static FrameRateRange getClosestFrameRateRange(List<FrameRateRange> list, final int i) {
        return (FrameRateRange) Collections.min(list, new Comparator<FrameRateRange>() { // from class: io.agora.capture.video.camera.VideoCapture.1
            private static final int MAX_FPS_DIFF_THRESHOLD = 5000;
            private static final int MAX_FPS_HIGH_DIFF_WEIGHT = 3;
            private static final int MAX_FPS_LOW_DIFF_WEIGHT = 1;
            private static final int MIN_FPS_HIGH_VALUE_WEIGHT = 4;
            private static final int MIN_FPS_LOW_VALUE_WEIGHT = 1;
            private static final int MIN_FPS_THRESHOLD = 8000;

            private int progressivePenalty(int i2, int i3, int i4, int i5) {
                if (i2 < i3) {
                    return i2 * i4;
                }
                return ((i2 - i3) * i5) + (i4 * i3);
            }

            int diff(FrameRateRange frameRateRange) {
                return progressivePenalty(frameRateRange.min, MIN_FPS_THRESHOLD, 1, 4) + progressivePenalty(Math.abs(i - frameRateRange.max), 5000, 1, 3);
            }

            public int compare(FrameRateRange frameRateRange, FrameRateRange frameRateRange2) {
                return diff(frameRateRange) - diff(frameRateRange2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setSharedContext(EGLContext eGLContext) {
        this.pEGLContext = eGLContext;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onFrameAvailable() {
        VideoCaptureFrame videoCaptureFrame = new VideoCaptureFrame(this.pCaptureFormat.copy(), this.pPreviewSurfaceTexture, this.pPreviewTextureId, this.pYUVImage, null, System.currentTimeMillis(), this.pCameraNativeOrientation, (this.cameraSteady ? this.curCameraFacing : this.lastCameraFacing) == 0);
        pushVideoFrame(videoCaptureFrame);
        if (this.firstFrame) {
            VideoCaptureStateListener videoCaptureStateListener = this.stateListener;
            if (videoCaptureStateListener != null) {
                videoCaptureStateListener.onFirstCapturedFrame(videoCaptureFrame.format.getWidth(), videoCaptureFrame.format.getHeight());
            }
            Log.i(TAG, "first capture frame detected");
            this.firstFrame = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setCaptureStateListener(VideoCaptureStateListener videoCaptureStateListener) {
        this.stateListener = videoCaptureStateListener;
    }
}
