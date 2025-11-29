package io.agora.capture.video.camera;

import android.content.Context;
import android.graphics.ImageFormat;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.opengl.GLES20;
import android.util.Log;
import com.p416ut.device.AidConstants;
import com.zhihu.matisse.filter.Filter;
import io.agora.capture.framework.gles.core.GlUtil;
import io.agora.capture.video.camera.VideoCapture;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes2.dex */
public class VideoCaptureCamera extends VideoCapture implements Camera.PreviewCallback {
    private static final int NUM_CAPTURE_BUFFERS = 3;
    private static final String TAG = "VideoCaptureCamera";
    private Camera mCamera;
    private int mExpectedFrameSize;
    private ReentrantLock mPreviewBufferLock = new ReentrantLock();
    private final Object mCameraStateLock = new Object();
    private CaptureErrorCallback mErrorCallback = new CaptureErrorCallback();
    private volatile VideoCapture.CameraState mCameraState = VideoCapture.CameraState.STOPPED;

    private Camera.CameraInfo getCameraInfo(int i) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        try {
            Camera.getCameraInfo(i, cameraInfo);
            return cameraInfo;
        } catch (RuntimeException e) {
            String str = TAG;
            Log.e(str, "getCameraInfo: Camera.getCameraInfo: " + e);
            return null;
        }
    }

    private static Camera.Parameters getCameraParameters(Camera camera) {
        try {
            return camera.getParameters();
        } catch (RuntimeException e) {
            String str = TAG;
            Log.e(str, "getCameraParameters: android.hardware.Camera.getParameters: " + e);
            if (camera == null) {
                return null;
            }
            camera.release();
            return null;
        }
    }

    /* loaded from: classes2.dex */
    private class CaptureErrorCallback implements Camera.ErrorCallback {
        private CaptureErrorCallback() {
        }

        @Override // android.hardware.Camera.ErrorCallback
        public void onError(int i, Camera camera) {
            String str = VideoCaptureCamera.TAG;
            Log.e(str, "Camera capture error: " + i);
            VideoCaptureCamera.this.handleCaptureError(i);
        }
    }

    @Override // io.agora.capture.video.camera.VideoCapture
    protected void handleCaptureError(int i) {
        if (this.stateListener != null) {
            int i2 = -1;
            String str = null;
            if (i != 100) {
                switch (i) {
                    case 1:
                        i2 = 0;
                        str = "Camera: unspecific camera error";
                        break;
                    case 2:
                        i2 = 1;
                        str = "Camera: Camera was disconnected due to use by higher priority user";
                        break;
                }
            } else {
                i2 = 5;
                str = "Camera: media server/service died, must release the Camera and create a new one";
            }
            this.stateListener.onCameraCaptureError(i2, str);
        }
    }

    @Override // io.agora.capture.video.camera.VideoCapture
    protected int getNumberOfCameras() {
        return Camera.getNumberOfCameras();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public VideoCaptureCamera(Context context) {
        super(context);
    }

    @Override // io.agora.capture.video.camera.VideoCapture
    public boolean allocate(int i, int i2, int i3, int i4) {
        String str = TAG;
        Log.d(str, "allocate: requested width: " + i + " height: " + i2 + " fps: " + i3);
        synchronized (this.mCameraStateLock) {
            if (this.mCameraState != VideoCapture.CameraState.STOPPED) {
                return false;
            }
            this.curCameraFacing = i4;
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            int numberOfCameras = getNumberOfCameras();
            int i5 = 0;
            while (true) {
                if (i5 >= numberOfCameras) {
                    break;
                }
                Camera.getCameraInfo(i5, cameraInfo);
                if (this.curCameraFacing == 0 && cameraInfo.facing == 1) {
                    this.mCameraId = i5;
                    break;
                }
                if (this.curCameraFacing == 1 && cameraInfo.facing == 0) {
                    this.mCameraId = i5;
                    break;
                }
                i5++;
            }
            try {
                this.mCamera = Camera.open(this.mCameraId);
                Camera.CameraInfo cameraInfo2 = getCameraInfo(this.mCameraId);
                if (cameraInfo2 == null) {
                    this.mCamera.release();
                    this.mCamera = null;
                    return false;
                }
                this.pCameraNativeOrientation = cameraInfo2.orientation;
                this.pInvertDeviceOrientationReadings = cameraInfo2.facing == 1;
                this.mCamera.setDisplayOrientation(90);
                Camera.Parameters cameraParameters = getCameraParameters(this.mCamera);
                if (cameraParameters == null) {
                    this.mCamera = null;
                    return false;
                }
                List<int[]> supportedPreviewFpsRange = cameraParameters.getSupportedPreviewFpsRange();
                if (supportedPreviewFpsRange == null || supportedPreviewFpsRange.size() == 0) {
                    Log.e(TAG, "allocate: no fps range found");
                    return false;
                }
                ArrayList arrayList = new ArrayList(supportedPreviewFpsRange.size());
                for (int[] iArr : supportedPreviewFpsRange) {
                    arrayList.add(new VideoCapture.FrameRateRange(iArr[0], iArr[1]));
                }
                VideoCapture.FrameRateRange closestFrameRateRange = getClosestFrameRateRange(arrayList, i3 * AidConstants.EVENT_REQUEST_STARTED);
                int[] iArr2 = {closestFrameRateRange.min, closestFrameRateRange.max};
                String str2 = TAG;
                Log.d(str2, "allocate: fps set to [" + iArr2[0] + "-" + iArr2[1] + "]");
                int i6 = i;
                int i7 = i2;
                int i8 = Filter.MAX;
                for (Camera.Size size : cameraParameters.getSupportedPreviewSizes()) {
                    int abs = Math.abs(size.width - i) + Math.abs(size.height - i2);
                    if (abs < i8 && size.width % 32 == 0) {
                        i6 = size.width;
                        i7 = size.height;
                        i8 = abs;
                    }
                }
                if (i8 == Integer.MAX_VALUE) {
                    String str3 = TAG;
                    Log.e(str3, "Couldn't find resolution close to (" + i + "x" + i2 + ")");
                    return false;
                }
                String str4 = TAG;
                Log.d(str4, "allocate: matched (" + i6 + " x " + i7 + ")");
                this.mPreviewWidth = i6;
                this.mPreviewHeight = i7;
                this.pCaptureFormat = new VideoCaptureFormat(i6, i7, iArr2[1] / AidConstants.EVENT_REQUEST_STARTED, 17, 36197);
                cameraParameters.setPreviewSize(i6, i7);
                cameraParameters.setPreviewFpsRange(iArr2[0], iArr2[1]);
                cameraParameters.setPreviewFormat(this.pCaptureFormat.getPixelFormat());
                try {
                    this.mCamera.setParameters(cameraParameters);
                    this.mCamera.setErrorCallback(this.mErrorCallback);
                    this.mExpectedFrameSize = ((this.pCaptureFormat.getWidth() * this.pCaptureFormat.getHeight()) * ImageFormat.getBitsPerPixel(this.pCaptureFormat.getPixelFormat())) / 8;
                    for (int i9 = 0; i9 < 3; i9++) {
                        this.mCamera.addCallbackBuffer(new byte[this.mExpectedFrameSize]);
                    }
                    synchronized (this.mCameraStateLock) {
                        this.mCameraState = VideoCapture.CameraState.OPENING;
                    }
                    return true;
                } catch (RuntimeException e) {
                    String str5 = TAG;
                    Log.e(str5, "setParameters: " + e);
                    return false;
                }
            } catch (RuntimeException e2) {
                String str6 = TAG;
                Log.e(str6, "allocate: Camera.open: " + e2);
                this.mErrorCallback.onError(0, null);
                return false;
            }
        }
    }

    @Override // io.agora.capture.video.camera.VideoCapture
    protected void startPreview() {
        Log.d(TAG, "start preview");
        this.pPreviewSurfaceTexture = new SurfaceTexture(this.pPreviewTextureId);
        Camera camera = this.mCamera;
        if (camera == null) {
            Log.e(TAG, "startCaptureAsync: mCamera is null");
            return;
        }
        try {
            camera.setPreviewCallbackWithBuffer(this);
            this.mCamera.setPreviewTexture(this.pPreviewSurfaceTexture);
            this.mCamera.startPreview();
            this.lastCameraFacing = this.curCameraFacing;
            this.cameraSteady = true;
            this.firstFrame = true;
        } catch (IOException | RuntimeException e) {
            e.printStackTrace();
            this.cameraSteady = false;
            this.firstFrame = false;
        }
        synchronized (this.mCameraStateLock) {
            this.mCameraState = VideoCapture.CameraState.STARTED;
        }
    }

    @Override // io.agora.capture.video.camera.VideoCapture
    public void startCaptureMaybeAsync(boolean z) {
        String str = TAG;
        Log.d(str, "startCaptureMaybeAsync " + this.pPreviewTextureId);
        synchronized (this.mCameraStateLock) {
            if (this.mCameraState == VideoCapture.CameraState.STOPPING) {
                Log.d(TAG, "startCaptureMaybeAsync pending start request");
            } else if (this.mCameraState == VideoCapture.CameraState.OPENING) {
                if (this.pPreviewTextureId == -1) {
                    this.pPreviewTextureId = GlUtil.createTextureObject(36197);
                }
                if (this.pPreviewTextureId != -1) {
                    startPreview();
                }
            } else {
                String str2 = TAG;
                Log.w(str2, "start camera capture in illegal state:" + this.mCameraState);
            }
        }
    }

    @Override // io.agora.capture.video.camera.VideoCapture
    public void stopCaptureAndBlockUntilStopped() {
        Log.d(TAG, "stopCaptureAndBlockUntilStopped");
        if (this.mCamera == null) {
            Log.e(TAG, "stopCaptureAndBlockUntilStopped: mCamera is null");
        } else if (this.mCameraState == VideoCapture.CameraState.STARTED) {
            try {
                this.mCamera.stopPreview();
            } catch (RuntimeException e) {
                String str = TAG;
                Log.e(str, "setPreviewTexture: " + e);
            }
            synchronized (this.mCameraStateLock) {
                this.mCameraState = VideoCapture.CameraState.STOPPING;
            }
        }
    }

    @Override // io.agora.capture.video.camera.VideoCapture
    public void deallocate(boolean z) {
        String str = TAG;
        Log.d(str, "deallocate " + z);
        if (this.mCamera != null) {
            this.cameraSteady = false;
            stopCaptureAndBlockUntilStopped();
            if (this.pPreviewTextureId != -1) {
                GLES20.glDeleteTextures(1, new int[]{this.pPreviewTextureId}, 0);
                this.pPreviewTextureId = -1;
            }
            this.pCaptureFormat = null;
            this.mCamera.release();
            this.mCamera = null;
            synchronized (this.mCameraStateLock) {
                this.mCameraState = VideoCapture.CameraState.STOPPED;
            }
        }
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        this.mPreviewBufferLock.lock();
        try {
            if (this.mCameraState == VideoCapture.CameraState.STARTED) {
                if (bArr.length != this.mExpectedFrameSize) {
                    Log.e(TAG, "the frame size is not as expected");
                    return;
                }
                this.pYUVImage = bArr;
                onFrameAvailable();
            }
        } finally {
            this.mPreviewBufferLock.unlock();
            camera.addCallbackBuffer(bArr);
        }
    }
}
