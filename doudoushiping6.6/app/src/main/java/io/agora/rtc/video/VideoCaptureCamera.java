package io.agora.rtc.video;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.ImageFormat;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.view.SurfaceHolder;
import com.alipay.sdk.util.C2794j;
import com.alipay.sdk.widget.C2812j;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.xiaomi.mipush.sdk.C16737c;
import io.agora.rtc.internal.DeviceUtils;
import io.agora.rtc.internal.Logging;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes.dex */
public class VideoCaptureCamera extends VideoCapture implements Camera.PreviewCallback, SurfaceHolder.Callback {
    private static final long CAMERA_OPEN_REQUEST_INTERVAL = 2000;
    private static final boolean DEBUG = false;
    private static final String TAG = "CAMERA1";
    protected Camera mCamera;
    protected ReentrantLock mPreviewBufferLock = new ReentrantLock();
    private ReentrantLock mCaptureLock = new ReentrantLock();
    private boolean isCaptureStarted = false;
    private boolean isCaptureRunning = false;
    private boolean isSurfaceReady = false;
    private boolean isFaceDetectionStarted = false;
    private SurfaceHolder mLocalPreview = null;
    private SurfaceTexture mDummySurfaceTexture = null;
    private boolean mOwnsBuffers = false;
    private final int mNumCaptureBuffers = 3;
    private int mExpectedFrameSize = 0;
    private int mCaptureWidth = -1;
    private int mCaptureHeight = -1;
    private int mCaptureFps = -1;
    private int mCaptureFormat = 17;
    private HandlerThread mCameraRecoverHandlerThread = null;
    private Handler mHandler = null;
    private Object mRecoverThreadObjectLock = new Object();
    private Object mObjectLock = new Object();
    private boolean mIsAutoFaceFocusEnabled = false;
    private RectF[] rectArray = null;
    private int[] distanceArray = null;
    private boolean faceDetectEnabled = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getCaptureName() {
        return "camera1";
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public VideoCaptureCamera(Context context, int i, long j, int i2) {
        super(context, i, j, i2);
    }

    protected static Camera.CameraInfo getCameraInfo(int i) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        try {
            Camera.getCameraInfo(i, cameraInfo);
            return cameraInfo;
        } catch (RuntimeException e) {
            Logging.m18102e(TAG, "getCameraInfo: Camera.getCameraInfo: ", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int getNumberOfCameras() {
        int numberOfCameras = Camera.getNumberOfCameras();
        Logging.m18103e(TAG, "camera1 listCount:" + numberOfCameras);
        return numberOfCameras;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getName(int i) {
        Camera.CameraInfo cameraInfo = getCameraInfo(i);
        if (cameraInfo == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("camera ");
        sb.append(i);
        sb.append(", facing ");
        sb.append(cameraInfo.facing == 1 ? "front" : C2812j.f5816j);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int getSensorOrientation(int i) {
        Camera.CameraInfo cameraInfo = getCameraInfo(i);
        if (cameraInfo == null) {
            return -1;
        }
        return cameraInfo.orientation;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int UnRegisterNativeHandle() {
        Logging.m18105d(TAG, "UnRegisterNativeHandle called");
        synchronized (this.mRecoverThreadObjectLock) {
            this.mNativeVideoCaptureDeviceAndroid = 0L;
        }
        return 0;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int allocate() {
        try {
            this.mCamera = Camera.open(this.mId);
            Camera.CameraInfo cameraInfo = getCameraInfo(this.mId);
            if (cameraInfo == null) {
                this.mCamera.release();
                this.mCamera = null;
                return -2;
            }
            if (VideoCapture.fetchCapability(this.mId, this.mContext, getCaptureName()) == null) {
                createCapabilities();
            }
            this.mCameraNativeOrientation = cameraInfo.orientation;
            if (this.mNativeVideoCaptureDeviceAndroid != 0) {
                this.mIsAutoFaceFocusEnabled = isAutoFaceFocusEnabled(this.mNativeVideoCaptureDeviceAndroid);
            }
            this.faceDetectEnabled = isFaceDetectionEnabled(this.mNativeVideoCaptureDeviceAndroid);
            return 0;
        } catch (RuntimeException e) {
            Logging.m18102e(TAG, "allocate: Camera.open: ", e);
            return -1;
        }
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int setCaptureFormat(int i) {
        Logging.m18105d(TAG, "setCaptureFormat: " + i);
        this.mCaptureFormat = translateToAndroidFormat(i);
        if (this.mCaptureFormat != 0) {
            return 0;
        }
        Logging.m18103e(TAG, "setCaptureFormat failed, unkonwn format: " + i);
        return -1;
    }

    private int tryStartCapture(int i, int i2, int i3) {
        if (this.mCamera == null) {
            Logging.m18103e(TAG, "Camera not initialized %d" + this.mId);
            return -1;
        }
        Logging.m18100i(TAG, "tryStartCapture: " + i + "*" + i2 + ", frameRate: " + i3 + ", isCaptureRunning: " + this.isCaptureRunning + ", isSurfaceReady: " + this.isSurfaceReady + ", isCaptureStarted: " + this.isCaptureStarted);
        if (this.isCaptureRunning || !this.isCaptureStarted) {
            Logging.m18098w(TAG, "tryStartCapture return");
            return 0;
        }
        Camera.Parameters parameters = this.mCamera.getParameters();
        parameters.setPreviewSize(i, i2);
        parameters.setPreviewFormat(this.mCaptureFormat);
        if (this.mPQFirst < 1) {
            Logging.m18100i(TAG, "camera1::fps first");
            List<int[]> supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
            if (supportedPreviewFpsRange.size() <= 0) {
                parameters.setPreviewFrameRate(i3);
            } else {
                int i4 = 0;
                while (true) {
                    if (i4 >= supportedPreviewFpsRange.size()) {
                        break;
                    } else if (supportedPreviewFpsRange.get(i4)[0] >= i3 * 1000) {
                        parameters.setPreviewFpsRange(supportedPreviewFpsRange.get(i4)[0], supportedPreviewFpsRange.get(i4)[1]);
                        break;
                    } else {
                        i4++;
                    }
                }
                if (i4 == supportedPreviewFpsRange.size()) {
                    int i5 = i4 - 1;
                    parameters.setPreviewFpsRange(supportedPreviewFpsRange.get(i5)[0], supportedPreviewFpsRange.get(i5)[1]);
                }
            }
        } else {
            Logging.m18100i(TAG, "camera1::PQ first");
            parameters.setPreviewFrameRate(i3);
        }
        if (this.mId == 0) {
            parameters.setRecordingHint(true);
        }
        setAdvancedCameraParameters(parameters);
        setDeviceSpecificParameters(parameters);
        this.mCamera.setParameters(parameters);
        int bitsPerPixel = (((i * i2) * ImageFormat.getBitsPerPixel(this.mCaptureFormat)) / 8) + 4096;
        for (int i6 = 0; i6 < 3; i6++) {
            this.mCamera.addCallbackBuffer(new byte[bitsPerPixel]);
        }
        this.mCamera.setPreviewCallbackWithBuffer(this);
        this.mOwnsBuffers = true;
        this.mCamera.setErrorCallback(new Camera.ErrorCallback() { // from class: io.agora.rtc.video.VideoCaptureCamera.1
            @Override // android.hardware.Camera.ErrorCallback
            public void onError(int i7, Camera camera) {
                Logging.m18103e(VideoCaptureCamera.TAG, "onError: error code" + i7);
                if (i7 == 2 || i7 == 100 || i7 == 1) {
                    if (VideoCaptureCamera.this.mCamera != null) {
                        VideoCaptureCamera.this.stopCapture();
                        VideoCaptureCamera.this.mCaptureLock.lock();
                        try {
                            try {
                                if (VideoCaptureCamera.this.mCamera != null) {
                                    VideoCaptureCamera.this.mCamera.release();
                                    VideoCaptureCamera.this.mCamera = null;
                                }
                            } catch (Exception e) {
                                Logging.m18103e(VideoCaptureCamera.TAG, "Camera release failed, " + e);
                            }
                        } finally {
                            VideoCaptureCamera.this.mCaptureLock.unlock();
                        }
                    }
                    synchronized (VideoCaptureCamera.this.mRecoverThreadObjectLock) {
                        if (VideoCaptureCamera.this.mCameraRecoverHandlerThread == null) {
                            VideoCaptureCamera.this.mCameraRecoverHandlerThread = new HandlerThread("camera-recover-thread");
                            VideoCaptureCamera.this.mCameraRecoverHandlerThread.start();
                            if (VideoCaptureCamera.this.mCameraRecoverHandlerThread != null) {
                                VideoCaptureCamera.this.mHandler = new Handler(VideoCaptureCamera.this.mCameraRecoverHandlerThread.getLooper());
                            }
                        }
                        if (VideoCaptureCamera.this.mHandler != null) {
                            VideoCaptureCamera.this.mHandler.postDelayed(new Runnable() { // from class: io.agora.rtc.video.VideoCaptureCamera.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    synchronized (VideoCaptureCamera.this.mRecoverThreadObjectLock) {
                                        Logging.m18100i(VideoCaptureCamera.TAG, "native handle = " + VideoCaptureCamera.this.mNativeVideoCaptureDeviceAndroid);
                                        if (!VideoCaptureCamera.this.isForeground() || VideoCaptureCamera.this.mCamera != null || VideoCaptureCamera.this.mNativeVideoCaptureDeviceAndroid == 0) {
                                            if (VideoCaptureCamera.this.mHandler != null) {
                                                VideoCaptureCamera.this.mHandler.postDelayed(this, 2000L);
                                            }
                                            return;
                                        }
                                        VideoCaptureCamera.this.allocate();
                                        VideoCaptureCamera.this.startCapture(VideoCaptureCamera.this.mCaptureWidth, VideoCaptureCamera.this.mCaptureHeight, VideoCaptureCamera.this.mCaptureFps);
                                    }
                                }
                            }, 2000L);
                        }
                    }
                }
            }
        });
        this.mCamera.startPreview();
        if (isAutoFaceFocusSupported()) {
            this.mCamera.setFaceDetectionListener(new Camera.FaceDetectionListener() { // from class: io.agora.rtc.video.VideoCaptureCamera.2
                private long mLastFocusedTs;

                @Override // android.hardware.Camera.FaceDetectionListener
                public void onFaceDetection(Camera.Face[] faceArr, Camera camera) {
                    if (VideoCaptureCamera.this.faceDetectEnabled) {
                        VideoCaptureCamera.this.notifyFaceDetection(faceArr);
                    }
                    if (faceArr != null && faceArr.length != 0 && camera != null && VideoCaptureCamera.this.mIsAutoFaceFocusEnabled) {
                        if (System.currentTimeMillis() - this.mLastFocusedTs < 3000) {
                            if (faceArr[0].score > 20) {
                                VideoCaptureCamera.this.notifyCameraFocusAreaChanged(faceArr[0].rect);
                            }
                        } else if (faceArr[0].score <= 50) {
                            Logging.m18100i(VideoCaptureCamera.TAG, "face score = " + faceArr[0].score);
                        } else {
                            try {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(new Camera.Area(faceArr[0].rect, 1000));
                                if (camera.getParameters().getMaxNumFocusAreas() > 0) {
                                    camera.getParameters().setFocusAreas(arrayList);
                                }
                                if (camera.getParameters().getMaxNumMeteringAreas() > 0) {
                                    camera.getParameters().setMeteringAreas(arrayList);
                                }
                                VideoCaptureCamera.this.notifyCameraFocusAreaChanged(faceArr[0].rect);
                                camera.autoFocus(new Camera.AutoFocusCallback() { // from class: io.agora.rtc.video.VideoCaptureCamera.2.1
                                    @Override // android.hardware.Camera.AutoFocusCallback
                                    public void onAutoFocus(boolean z, Camera camera2) {
                                        Logging.m18105d(VideoCaptureCamera.TAG, "auto face focus called api1 every 3 seconds");
                                        if (camera2 != null) {
                                            try {
                                                camera2.cancelAutoFocus();
                                            } catch (RuntimeException e) {
                                                Logging.m18098w(VideoCaptureCamera.TAG, "Exception in cancelAutoFocus: " + Log.getStackTraceString(e));
                                            }
                                        }
                                    }
                                });
                                this.mLastFocusedTs = System.currentTimeMillis();
                            } catch (RuntimeException e) {
                                Logging.m18098w(VideoCaptureCamera.TAG, "Exception in onFaceDetection callback: " + Log.getStackTraceString(e));
                            }
                        }
                    }
                }
            });
            if (this.mIsAutoFaceFocusEnabled || this.faceDetectEnabled) {
                Logging.m18100i(TAG, "enable face detection");
                this.mCamera.startFaceDetection();
                this.isFaceDetectionStarted = true;
            }
        } else if (getCameraParameters().getMaxNumDetectedFaces() > 0) {
            this.mCamera.setFaceDetectionListener(new Camera.FaceDetectionListener() { // from class: io.agora.rtc.video.VideoCaptureCamera.3
                @Override // android.hardware.Camera.FaceDetectionListener
                public void onFaceDetection(Camera.Face[] faceArr, Camera camera) {
                    if (VideoCaptureCamera.this.faceDetectEnabled) {
                        VideoCaptureCamera.this.notifyFaceDetection(faceArr);
                    }
                }
            });
            if (this.faceDetectEnabled) {
                try {
                    this.mCamera.startFaceDetection();
                    this.isFaceDetectionStarted = true;
                } catch (IllegalArgumentException e) {
                    Logging.m18098w(TAG, "IllegalArgumentException in startFaceDetection: " + Log.getStackTraceString(e));
                } catch (RuntimeException e2) {
                    Logging.m18098w(TAG, "RuntimeException in startFaceDetection: " + Log.getStackTraceString(e2));
                }
            }
        }
        this.mPreviewBufferLock.lock();
        this.mExpectedFrameSize = bitsPerPixel;
        this.isCaptureRunning = true;
        this.mPreviewBufferLock.unlock();
        Camera.Parameters parameters2 = this.mCamera.getParameters();
        Logging.m18100i(TAG, "Params: " + parameters2.flatten());
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyCameraFocusAreaChanged(Rect rect) {
        boolean z = true;
        if (this.mId != 1) {
            z = false;
        }
        RectF normalizedFaceRect = CoordinatesTransform.normalizedFaceRect(rect, 0, z);
        float f = normalizedFaceRect.left;
        float f2 = normalizedFaceRect.top;
        float width = normalizedFaceRect.width();
        float height = normalizedFaceRect.height();
        Logging.m18105d(TAG, "auto face focus left =" + normalizedFaceRect.left + " top = " + normalizedFaceRect.top + " right = " + normalizedFaceRect.right + " bottom = " + normalizedFaceRect.bottom);
        NotifyCameraFocusAreaChanged(f, f2, width, height, this.mNativeVideoCaptureDeviceAndroid);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyFaceDetection(Camera.Face[] faceArr) {
        this.rectArray = null;
        boolean z = true;
        if (this.mId != 1) {
            z = false;
        }
        if (faceArr != null && faceArr.length > 0) {
            int length = faceArr.length;
            this.rectArray = new RectF[length];
            this.distanceArray = new int[length];
            for (int i = 0; i < length; i++) {
                this.rectArray[i] = CoordinatesTransform.normalizedFaceRect(faceArr[i].rect, 0, z);
                this.distanceArray[i] = 5;
            }
            NotifyFaceDetection(this.mCaptureWidth, this.mCaptureHeight, this.rectArray, length, this.mNativeVideoCaptureDeviceAndroid);
        }
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int setZoom(float f) {
        if (f < 0.0f) {
            return -1;
        }
        int i = (int) ((f * 100.0f) + 0.5f);
        List<Integer> zoomRatios = getZoomRatios();
        if (zoomRatios == null) {
            return -1;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= zoomRatios.size()) {
                i2 = 0;
                break;
            } else if (i <= zoomRatios.get(i2).intValue()) {
                break;
            } else {
                i2++;
            }
        }
        if (this.mCamera != null) {
            Camera.Parameters cameraParameters = getCameraParameters();
            if (isZoomSupported(cameraParameters)) {
                if (i2 > cameraParameters.getMaxZoom()) {
                    Logging.m18098w(TAG, "zoom value is larger than maxZoom value");
                    return -1;
                }
                cameraParameters.setZoom(i2);
                try {
                    this.mCamera.setParameters(cameraParameters);
                } catch (Exception e) {
                    Logging.m18098w(TAG, "setParameters failed, zoomLevel: " + i2 + ", " + e);
                }
            }
        }
        return 0;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public float getMaxZoom() {
        if (this.mCamera == null) {
            return -1.0f;
        }
        Camera.Parameters cameraParameters = getCameraParameters();
        int i = 0;
        if (isZoomSupported(cameraParameters)) {
            i = cameraParameters.getMaxZoom();
        }
        List<Integer> zoomRatios = getZoomRatios();
        if (zoomRatios == null || zoomRatios.size() <= i) {
            return -1.0f;
        }
        return zoomRatios.get(i).intValue() / 100.0f;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int setTorchMode(boolean z) {
        Camera.Parameters cameraParameters;
        if (this.mCamera == null || (cameraParameters = getCameraParameters()) == null) {
            return -2;
        }
        List<String> supportedFlashModes = cameraParameters.getSupportedFlashModes();
        if (supportedFlashModes == null || !supportedFlashModes.contains("torch")) {
            return -1;
        }
        if (z) {
            cameraParameters.setFlashMode("torch");
        } else {
            cameraParameters.setFlashMode("off");
        }
        this.mCamera.setParameters(cameraParameters);
        return 0;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int setFocus(float f, float f2, boolean z) {
        Logging.m18105d(TAG, "setFocus called camera api1");
        if (this.mCamera == null) {
            return -1;
        }
        if (f < 0.0f || f > 1.0f || f2 < 0.0f || f2 > 1.0f) {
            Logging.m18103e(TAG, "set focus unreasonable inputs");
            return -1;
        }
        Rect calculateTapArea = calculateTapArea(f, f2, 1.0f);
        Rect calculateTapArea2 = calculateTapArea(f, f2, 1.5f);
        try {
            this.mCamera.cancelAutoFocus();
        } catch (RuntimeException e) {
            Logging.m18098w(TAG, "Failed to cancle AutoFocus" + e);
        }
        Camera.Parameters cameraParameters = getCameraParameters();
        if (cameraParameters == null) {
            return -1;
        }
        if (cameraParameters.getMaxNumFocusAreas() > 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Camera.Area(calculateTapArea, 800));
            cameraParameters.setFocusAreas(arrayList);
        } else {
            Logging.m18100i(TAG, "focus areas not supported");
        }
        if (cameraParameters.getMaxNumMeteringAreas() > 0) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new Camera.Area(calculateTapArea2, 800));
            cameraParameters.setMeteringAreas(arrayList2);
        } else {
            Logging.m18100i(TAG, "metering areas not supported");
        }
        final String focusMode = cameraParameters.getFocusMode();
        if (isSupported("macro", cameraParameters.getSupportedFocusModes())) {
            cameraParameters.setFocusMode("macro");
            synchronized (this.mObjectLock) {
                this.mCamera.setParameters(cameraParameters);
            }
        } else {
            Logging.m18100i("focus", "FOCUS_MODE_MACRO is not supported");
        }
        try {
            this.mCamera.autoFocus(new Camera.AutoFocusCallback() { // from class: io.agora.rtc.video.VideoCaptureCamera.4
                @Override // android.hardware.Camera.AutoFocusCallback
                public void onAutoFocus(boolean z2, Camera camera) {
                    if (VideoCaptureCamera.this.mCamera != null) {
                        Camera.Parameters parameters = camera.getParameters();
                        parameters.setFocusMode(focusMode);
                        synchronized (VideoCaptureCamera.this.mObjectLock) {
                            camera.setParameters(parameters);
                        }
                    }
                }
            });
            if (this.mNativeVideoCaptureDeviceAndroid == 0) {
                return 0;
            }
            NotifyCameraFocusAreaChanged(f, f2, 0.0f, 0.0f, this.mNativeVideoCaptureDeviceAndroid);
            return 0;
        } catch (Exception e2) {
            Logging.m18098w(TAG, "mCamera.autoFocus Exception: " + e2);
            return -1;
        }
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int setExposure(float f, float f2, boolean z) {
        Logging.m18105d(TAG, "setExposure called camera api1 x = " + f + " y = " + f2);
        if (this.mCamera == null) {
            return -1;
        }
        if (f < 0.0f || f > 1.0f || f2 < 0.0f || f2 > 1.0f) {
            Logging.m18103e(TAG, "set exposure unreasonable inputs");
            return -1;
        }
        Rect calculateTapArea = calculateTapArea(f, f2, 1.5f);
        if (this.mCamera != null) {
            Camera.Parameters cameraParameters = getCameraParameters();
            if (cameraParameters == null) {
                return -1;
            }
            if (cameraParameters.getMaxNumMeteringAreas() > 0) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new Camera.Area(calculateTapArea, 800));
                cameraParameters.setMeteringAreas(arrayList);
            } else {
                Logging.m18100i(TAG, "metering areas not supported");
            }
            try {
                this.mCamera.setParameters(cameraParameters);
                this.mCamera.startPreview();
            } catch (Exception e) {
                Logging.m18103e(TAG, "setExposure failed, " + e);
                return -1;
            }
        }
        if (this.mNativeVideoCaptureDeviceAndroid == 0) {
            return 0;
        }
        NotifyCameraExposureAreaChanged(f, f2, 0.0f, 0.0f, this.mNativeVideoCaptureDeviceAndroid);
        return 0;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int setAutoFaceFocus(boolean z) {
        this.mIsAutoFaceFocusEnabled = z;
        if (this.mIsAutoFaceFocusEnabled && !this.isFaceDetectionStarted && isAutoFaceFocusSupported()) {
            try {
                this.mCamera.startFaceDetection();
                this.isFaceDetectionStarted = true;
            } catch (IllegalArgumentException e) {
                Logging.m18098w(TAG, "IllegalArgumentException in startFaceDetection: " + Log.getStackTraceString(e));
            } catch (RuntimeException e2) {
                Logging.m18098w(TAG, "RuntimeException in startFaceDetection: " + Log.getStackTraceString(e2));
            }
        } else if (!this.mIsAutoFaceFocusEnabled && !this.faceDetectEnabled && this.isFaceDetectionStarted) {
            this.mCamera.stopFaceDetection();
            this.isFaceDetectionStarted = false;
        }
        return 0;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int setFaceDetection(boolean z) {
        this.faceDetectEnabled = z;
        if (this.faceDetectEnabled && !this.isFaceDetectionStarted) {
            try {
                this.mCamera.startFaceDetection();
                this.isFaceDetectionStarted = true;
            } catch (IllegalArgumentException e) {
                Logging.m18098w(TAG, "IllegalArgumentException in startFaceDetection: " + Log.getStackTraceString(e));
            } catch (RuntimeException e2) {
                Logging.m18098w(TAG, "RuntimeException in startFaceDetection: " + Log.getStackTraceString(e2));
            }
        } else if (!this.faceDetectEnabled && !this.mIsAutoFaceFocusEnabled) {
            this.mCamera.stopFaceDetection();
            this.isFaceDetectionStarted = false;
        }
        return 0;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int startCapture(int i, int i2, int i3) {
        int i4 = -1;
        if (this.mCamera == null) {
            Logging.m18103e(TAG, "startCapture: camera is null!!");
            return -1;
        }
        this.mLocalPreview = ViERenderer.GetLocalRenderer();
        SurfaceHolder surfaceHolder = this.mLocalPreview;
        if (surfaceHolder != null) {
            if (surfaceHolder.getSurface() != null && this.mLocalPreview.getSurface().isValid()) {
                surfaceCreated(this.mLocalPreview);
            }
            this.mLocalPreview.addCallback(this);
        } else {
            this.mCaptureLock.lock();
            try {
                this.mDummySurfaceTexture = new SurfaceTexture(42);
                this.mCamera.setPreviewTexture(this.mDummySurfaceTexture);
                this.mCaptureLock.unlock();
            } catch (Exception unused) {
                Logging.m18103e(TAG, "failed to startPreview, invalid surfaceTexture!");
                this.mDummySurfaceTexture = null;
                return -1;
            } finally {
            }
        }
        this.mCaptureLock.lock();
        this.isCaptureStarted = true;
        this.mCaptureWidth = i;
        this.mCaptureHeight = i2;
        this.mCaptureFps = i3;
        try {
            i4 = tryStartCapture(i, i2, i3);
        } catch (Throwable th) {
            try {
                Logging.m18103e(TAG, "try start capture failed " + th);
            } finally {
            }
        }
        return i4;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int stopCapture() {
        if (!this.isCaptureStarted) {
            Logging.m18098w(TAG, "already stop capture");
            return 0;
        }
        try {
            if (this.isFaceDetectionStarted) {
                this.mCamera.stopFaceDetection();
                this.mCamera.setFaceDetectionListener(null);
                this.isFaceDetectionStarted = false;
            }
        } catch (RuntimeException e) {
            Logging.m18102e(TAG, "Failed to stop face detection", e);
        }
        try {
            this.mCamera.cancelAutoFocus();
        } catch (RuntimeException e2) {
            Logging.m18102e(TAG, "Failed to cancle AutoFocus", e2);
        }
        try {
            this.mPreviewBufferLock.lock();
            this.isCaptureRunning = false;
            this.mCamera.stopPreview();
            this.mCamera.setErrorCallback(null);
            this.mCamera.setPreviewCallbackWithBuffer(null);
            this.mPreviewBufferLock.unlock();
            this.isCaptureStarted = false;
            return 0;
        } catch (RuntimeException e3) {
            Logging.m18102e(TAG, "Failed to stop camera", e3);
            return -1;
        }
    }

    @Override // io.agora.rtc.video.VideoCapture
    public boolean isTorchSupported() {
        Camera.Parameters cameraParameters;
        if (this.mCamera == null || (cameraParameters = getCameraParameters()) == null) {
            return false;
        }
        return isSupported("torch", cameraParameters.getSupportedFlashModes());
    }

    @Override // io.agora.rtc.video.VideoCapture
    public boolean isFocusSupported() {
        Camera.Parameters cameraParameters;
        return this.mCamera != null && (cameraParameters = getCameraParameters()) != null && cameraParameters.getMaxNumFocusAreas() > 0 && isSupported("auto", cameraParameters.getSupportedFocusModes());
    }

    @Override // io.agora.rtc.video.VideoCapture
    public boolean isExposureSupported() {
        Camera.Parameters cameraParameters;
        return (this.mCamera == null || (cameraParameters = getCameraParameters()) == null || cameraParameters.getMaxNumMeteringAreas() <= 0) ? false : true;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public boolean isZoomSupported() {
        Camera.Parameters cameraParameters;
        if (this.mCamera == null || (cameraParameters = getCameraParameters()) == null) {
            return false;
        }
        return cameraParameters.isZoomSupported();
    }

    @Override // io.agora.rtc.video.VideoCapture
    public boolean isAutoFaceFocusSupported() {
        Camera.Parameters cameraParameters;
        return this.mCamera != null && (cameraParameters = getCameraParameters()) != null && cameraParameters.getMaxNumDetectedFaces() > 0 && cameraParameters.getMaxNumFocusAreas() > 0 && isSupported("auto", cameraParameters.getSupportedFocusModes());
    }

    @Override // io.agora.rtc.video.VideoCapture
    public void deallocate() {
        if (this.mCamera != null) {
            synchronized (this.mRecoverThreadObjectLock) {
                this.mNativeVideoCaptureDeviceAndroid = 0L;
                stopCapture();
                this.mCaptureLock.lock();
                if (this.mCamera != null) {
                    this.mCamera.release();
                    this.mCamera = null;
                }
                this.mCaptureLock.unlock();
                if (this.mHandler != null) {
                    this.mHandler.removeCallbacksAndMessages(null);
                }
                if (this.mCameraRecoverHandlerThread != null) {
                    this.mCameraRecoverHandlerThread.quit();
                    this.mCameraRecoverHandlerThread = null;
                    this.mHandler = null;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0041, code lost:
        if (r5.isCaptureRunning == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0043, code lost:
        r7.addCallbackBuffer(r6);
     */
    @Override // android.hardware.Camera.PreviewCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onPreviewFrame(byte[] r6, android.hardware.Camera r7) {
        /*
            r5 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r5.mPreviewBufferLock     // Catch: java.lang.Throwable -> L4c
            r0.lock()     // Catch: java.lang.Throwable -> L4c
            if (r6 == 0) goto L3d
            boolean r0 = r5.isCaptureRunning     // Catch: java.lang.Throwable -> L4c
            if (r0 != 0) goto Lc
            goto L3d
        Lc:
            int r0 = r6.length     // Catch: java.lang.Throwable -> L4c
            int r1 = r5.mExpectedFrameSize     // Catch: java.lang.Throwable -> L4c
            r2 = 0
            if (r0 != r1) goto L21
            long r0 = r5.mNativeVideoCaptureDeviceAndroid     // Catch: java.lang.Throwable -> L4c
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L21
            int r0 = r5.mExpectedFrameSize     // Catch: java.lang.Throwable -> L4c
            long r1 = r5.mNativeVideoCaptureDeviceAndroid     // Catch: java.lang.Throwable -> L4c
            r5.ProvideCameraFrame(r6, r0, r1)     // Catch: java.lang.Throwable -> L4c
            goto L2e
        L21:
            long r0 = r5.mNativeVideoCaptureDeviceAndroid     // Catch: java.lang.Throwable -> L4c
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L2e
            java.lang.String r0 = "CAMERA1"
            java.lang.String r1 = "warning mNativeVideoCaptureDeviceAndroid = 0, error"
            io.agora.rtc.internal.Logging.m18098w(r0, r1)     // Catch: java.lang.Throwable -> L4c
        L2e:
            if (r7 == 0) goto L37
            boolean r0 = r5.isCaptureRunning
            if (r0 == 0) goto L37
            r7.addCallbackBuffer(r6)
        L37:
            java.util.concurrent.locks.ReentrantLock r6 = r5.mPreviewBufferLock
            r6.unlock()
            return
        L3d:
            if (r7 == 0) goto L46
            boolean r0 = r5.isCaptureRunning
            if (r0 == 0) goto L46
            r7.addCallbackBuffer(r6)
        L46:
            java.util.concurrent.locks.ReentrantLock r6 = r5.mPreviewBufferLock
            r6.unlock()
            return
        L4c:
            r0 = move-exception
            if (r7 == 0) goto L56
            boolean r1 = r5.isCaptureRunning
            if (r1 == 0) goto L56
            r7.addCallbackBuffer(r6)
        L56:
            java.util.concurrent.locks.ReentrantLock r6 = r5.mPreviewBufferLock
            r6.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.VideoCaptureCamera.onPreviewFrame(byte[], android.hardware.Camera):void");
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.mCaptureLock.lock();
        try {
            if (this.mCamera != null) {
                this.mCamera.stopPreview();
                this.mCamera.setPreviewDisplay(surfaceHolder);
            }
        } catch (IOException e) {
            Logging.m18102e(TAG, "Failed to set preview surface!", e);
        } catch (RuntimeException e2) {
            Logging.m18102e(TAG, "Failed to stop preview!", e2);
        }
        this.mCaptureLock.unlock();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.mCaptureLock.lock();
        try {
            if (this.mCamera != null) {
                this.mCamera.setPreviewDisplay(null);
            }
        } catch (IOException e) {
            Logging.m18102e(TAG, "Failed to clear preview surface!", e);
        }
        this.mCaptureLock.unlock();
    }

    private static boolean isSupported(String str, List<String> list) {
        return list != null && list.indexOf(str) >= 0;
    }

    private void setAdvancedCameraParameters(Camera.Parameters parameters) {
        if (isSupported("off", parameters.getSupportedFlashModes())) {
            Logging.m18100i(TAG, "AgoraVideo set flash mode = FLASH_MODE_OFF");
            parameters.setFlashMode("off");
        }
        if (isSupported("auto", parameters.getSupportedWhiteBalance())) {
            Logging.m18100i(TAG, "AgoraVideo set white blance = WHITE_BALANCE_AUTO");
            parameters.setWhiteBalance("auto");
        }
        if (isSupported("continuous-video", parameters.getSupportedFocusModes())) {
            Logging.m18100i(TAG, "AgoraVideo set Focus mode = FOCUS_MODE_CONTINUOUS_VIDEO");
            parameters.setFocusMode("continuous-video");
        }
        if (isSupported("auto", parameters.getSupportedAntibanding())) {
            Logging.m18100i(TAG, "AgoraVideo set anti-banding = ANTIBANDING_AUTO");
            parameters.setAntibanding("auto");
        }
        if (isSupported("auto", parameters.getSupportedSceneModes())) {
            Logging.m18100i(TAG, "AgoraVideo set sence mode = auto");
            if (parameters.getSceneMode() != "auto") {
                parameters.setSceneMode("auto");
            }
        }
    }

    private void setDeviceSpecificParameters(Camera.Parameters parameters) {
        String deviceId = DeviceUtils.getDeviceId();
        String cpuName = DeviceUtils.getCpuName();
        String cpuABI = DeviceUtils.getCpuABI();
        int numberOfCPUCores = DeviceUtils.getNumberOfCPUCores();
        int cPUMaxFreqKHz = DeviceUtils.getCPUMaxFreqKHz();
        Logging.m18100i(TAG, "Current Device: " + deviceId);
        Logging.m18100i(TAG, "CPU name: " + cpuName + ", with " + numberOfCPUCores + " cores, arch: " + cpuABI + ", max Freq: " + cPUMaxFreqKHz);
        if (deviceId.contains("xiaomi/mi note")) {
            Logging.m18100i(TAG, "set MiNote config");
            parameters.set("scene-detect", "on");
            parameters.set("xiaomi-still-beautify-values", "i:3");
            parameters.set("skinToneEnhancement", "enable");
            parameters.set("auto-exposure", "center-weighted");
        }
        if (deviceId.contains("oppo/r7c/r7c")) {
            Logging.m18100i(TAG, "set oppo r7c config");
            parameters.set("skinToneEnhancement", 1);
            parameters.set("face-beautify", 100);
            parameters.set("auto-exposure", "center-weighted");
        }
    }

    public Camera.Parameters getCameraParameters() {
        try {
            return this.mCamera.getParameters();
        } catch (RuntimeException e) {
            Logging.m18102e(TAG, "getCameraParameters: Camera.getParameters: ", e);
            Camera camera = this.mCamera;
            if (camera != null) {
                camera.release();
                this.mCamera = null;
            }
            return null;
        }
    }

    public int createCapabilities() {
        String str;
        Camera.Parameters cameraParameters = getCameraParameters();
        if (cameraParameters != null) {
            String str2 = "\"id\":" + this.mId + C16737c.f52602r;
            List<Camera.Size> supportedPreviewSizes = cameraParameters.getSupportedPreviewSizes();
            String str3 = "";
            String str4 = str3;
            for (int i = 0; i < supportedPreviewSizes.size(); i++) {
                int i2 = supportedPreviewSizes.get(i).width;
                int i3 = supportedPreviewSizes.get(i).height;
                if (i2 >= 240 && i3 >= 240 && (i2 >= 320 || i3 >= 320)) {
                    String str5 = "{\"w\":" + i2 + ",\"h\":" + i3 + C2794j.f5766d;
                    str4 = !str4.isEmpty() ? str4 + C16737c.f52602r + str5 : str5;
                }
            }
            List<Integer> supportedPreviewFormats = cameraParameters.getSupportedPreviewFormats();
            if (VideoCapture.isEmulator()) {
                supportedPreviewFormats.remove((Object) 842094169);
            }
            String str6 = str3;
            for (int i4 = 0; i4 < supportedPreviewFormats.size(); i4++) {
                int translateToEngineFormat = translateToEngineFormat(supportedPreviewFormats.get(i4).intValue());
                str6 = i4 != supportedPreviewFormats.size() - 1 ? str6 + translateToEngineFormat + C16737c.f52602r : str6 + translateToEngineFormat;
            }
            List<Integer> supportedPreviewFrameRates = cameraParameters.getSupportedPreviewFrameRates();
            for (int i5 = 0; i5 < supportedPreviewFrameRates.size(); i5++) {
                int intValue = supportedPreviewFrameRates.get(i5).intValue();
                str3 = i5 != supportedPreviewFrameRates.size() - 1 ? str3 + intValue + C16737c.f52602r : str3 + intValue;
            }
            str = "{" + str2 + "\"resolution\":[" + str4 + "],\"format\":[" + str6 + "],\"fps\":[" + str3 + "]}";
        } else {
            str = null;
        }
        cacheCapability(this.mId, this.mContext, str, getCaptureName());
        return 0;
    }

    private List<Integer> getZoomRatios() {
        if (this.mCamera == null) {
            return null;
        }
        Camera.Parameters cameraParameters = getCameraParameters();
        if (isZoomSupported(cameraParameters)) {
            return cameraParameters.getZoomRatios();
        }
        return null;
    }

    private boolean isZoomSupported(Camera.Parameters parameters) {
        if (parameters != null) {
            if (parameters.isZoomSupported()) {
                return true;
            }
            Logging.m18098w(TAG, "camera zoom is not supported ");
        }
        return false;
    }

    private static Rect calculateTapArea(float f, float f2, float f3) {
        int i = (int) ((f * 2000.0f) - 1000.0f);
        int i2 = (int) ((f2 * 2000.0f) - 1000.0f);
        int intValue = Float.valueOf(f3 * 300.0f).intValue() / 2;
        RectF rectF = new RectF(clamp(i - intValue, -1000, 1000), clamp(i2 - intValue, -1000, 1000), clamp(i + intValue, -1000, 1000), clamp(i2 + intValue, -1000, 1000));
        return new Rect(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
    }

    private static int clamp(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i3, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isForeground() {
        if (this.mContext != null) {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) this.mContext.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningAppProcesses();
            if (runningAppProcesses == null) {
                Logging.m18103e(TAG, "List of RunningAppProcessInfo is null");
                return false;
            }
            for (int i = 0; i < runningAppProcesses.size(); i++) {
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = runningAppProcesses.get(i);
                if (runningAppProcessInfo == null) {
                    Logging.m18103e(TAG, "ActivityManager.RunningAppProcessInfo is null");
                } else if (runningAppProcessInfo.processName.equals(this.mContext.getPackageName()) && runningAppProcessInfo.importance == 100) {
                    return true;
                }
            }
        }
        return false;
    }
}
