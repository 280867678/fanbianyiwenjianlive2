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
import android.support.v7.widget.ActivityChooserModel;
import android.util.Log;
import android.view.SurfaceHolder;
import io.agora.rtc.internal.DeviceUtils;
import io.agora.rtc.internal.Logging;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes2.dex */
public class VideoCaptureCamera extends VideoCapture implements Camera.PreviewCallback, SurfaceHolder.Callback {
    public static final long CAMERA_OPEN_REQUEST_INTERVAL = 2000;
    public static final boolean DEBUG = false;
    public static final String TAG = "CAMERA1";
    public Camera mCamera;
    public ReentrantLock mPreviewBufferLock = new ReentrantLock();
    public ReentrantLock mCaptureLock = new ReentrantLock();
    public boolean isCaptureStarted = false;
    public boolean isCaptureRunning = false;
    public boolean isSurfaceReady = false;
    public boolean isFaceDetectionStarted = false;
    public SurfaceHolder mLocalPreview = null;
    public SurfaceTexture mDummySurfaceTexture = null;
    public boolean mOwnsBuffers = false;
    public final int mNumCaptureBuffers = 3;
    public int mExpectedFrameSize = 0;
    public int mCaptureWidth = -1;
    public int mCaptureHeight = -1;
    public int mCaptureFps = -1;
    public int mCaptureFormat = 17;
    public HandlerThread mCameraRecoverHandlerThread = null;
    public Handler mHandler = null;
    public Object mRecoverThreadObjectLock = new Object();
    public Object mObjectLock = new Object();
    public boolean mIsAutoFaceFocusEnabled = false;
    public RectF[] rectArray = null;
    public int[] distanceArray = null;
    public boolean faceDetectEnabled = false;

    public VideoCaptureCamera(Context context, int i2, long j, int i3) {
        super(context, i2, j, i3);
    }

    public static Rect calculateTapArea(float f2, float f3, float f4) {
        int i2 = (int) ((f2 * 2000.0f) - 1000.0f);
        int i3 = (int) ((f3 * 2000.0f) - 1000.0f);
        int intValue = Float.valueOf(f4 * 300.0f).intValue() / 2;
        RectF rectF = new RectF(clamp(i2 - intValue, -1000, 1000), clamp(i3 - intValue, -1000, 1000), clamp(i2 + intValue, -1000, 1000), clamp(i3 + intValue, -1000, 1000));
        return new Rect(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
    }

    public static int clamp(int i2, int i3, int i4) {
        return Math.max(i3, Math.min(i4, i2));
    }

    public static Camera.CameraInfo getCameraInfo(int i2) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        try {
            Camera.getCameraInfo(i2, cameraInfo);
            return cameraInfo;
        } catch (RuntimeException e2) {
            Logging.e(TAG, "getCameraInfo: Camera.getCameraInfo: ", e2);
            return null;
        }
    }

    public static String getCaptureName() {
        return "camera1";
    }

    public static String getName(int i2) {
        Camera.CameraInfo cameraInfo = getCameraInfo(i2);
        if (cameraInfo == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("camera ");
        sb.append(i2);
        sb.append(", facing ");
        sb.append(cameraInfo.facing == 1 ? "front" : "back");
        return sb.toString();
    }

    public static int getNumberOfCameras() {
        int numberOfCameras = Camera.getNumberOfCameras();
        Logging.e(TAG, "camera1 listCount:" + numberOfCameras);
        return numberOfCameras;
    }

    public static int getSensorOrientation(int i2) {
        Camera.CameraInfo cameraInfo = getCameraInfo(i2);
        if (cameraInfo == null) {
            return -1;
        }
        return cameraInfo.orientation;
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

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isForeground() {
        Context context = this.mContext;
        if (context != null) {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService(ActivityChooserModel.ATTRIBUTE_ACTIVITY)).getRunningAppProcesses();
            if (runningAppProcesses == null) {
                Logging.e(TAG, "List of RunningAppProcessInfo is null");
                return false;
            }
            for (int i2 = 0; i2 < runningAppProcesses.size(); i2++) {
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = runningAppProcesses.get(i2);
                if (runningAppProcessInfo == null) {
                    Logging.e(TAG, "ActivityManager.RunningAppProcessInfo is null");
                } else if (runningAppProcessInfo.processName.equals(this.mContext.getPackageName()) && runningAppProcessInfo.importance == 100) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isSupported(String str, List<String> list) {
        return list != null && list.indexOf(str) >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyCameraFocusAreaChanged(Rect rect) {
        boolean z = true;
        if (this.mId != 1) {
            z = false;
        }
        RectF normalizedFaceRect = CoordinatesTransform.normalizedFaceRect(rect, 0, z);
        float f2 = normalizedFaceRect.left;
        float f3 = normalizedFaceRect.top;
        float width = normalizedFaceRect.width();
        float height = normalizedFaceRect.height();
        Logging.d(TAG, "auto face focus left =" + normalizedFaceRect.left + " top = " + normalizedFaceRect.top + " right = " + normalizedFaceRect.right + " bottom = " + normalizedFaceRect.bottom);
        NotifyCameraFocusAreaChanged(f2, f3, width, height, this.mNativeVideoCaptureDeviceAndroid);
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
            for (int i2 = 0; i2 < length; i2++) {
                this.rectArray[i2] = CoordinatesTransform.normalizedFaceRect(faceArr[i2].rect, 0, z);
                this.distanceArray[i2] = 5;
            }
            NotifyFaceDetection(this.mCaptureWidth, this.mCaptureHeight, this.rectArray, length, this.mNativeVideoCaptureDeviceAndroid);
        }
    }

    private void setAdvancedCameraParameters(Camera.Parameters parameters) {
        if (isSupported("off", parameters.getSupportedFlashModes())) {
            Logging.i(TAG, "AgoraVideo set flash mode = FLASH_MODE_OFF");
            parameters.setFlashMode("off");
        }
        if (isSupported("auto", parameters.getSupportedWhiteBalance())) {
            Logging.i(TAG, "AgoraVideo set white blance = WHITE_BALANCE_AUTO");
            parameters.setWhiteBalance("auto");
        }
        if (isSupported("continuous-video", parameters.getSupportedFocusModes())) {
            Logging.i(TAG, "AgoraVideo set Focus mode = FOCUS_MODE_CONTINUOUS_VIDEO");
            parameters.setFocusMode("continuous-video");
        }
        if (isSupported("auto", parameters.getSupportedAntibanding())) {
            Logging.i(TAG, "AgoraVideo set anti-banding = ANTIBANDING_AUTO");
            parameters.setAntibanding("auto");
        }
        if (isSupported("auto", parameters.getSupportedSceneModes())) {
            Logging.i(TAG, "AgoraVideo set sence mode = auto");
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
        Logging.i(TAG, "Current Device: " + deviceId);
        Logging.i(TAG, "CPU name: " + cpuName + ", with " + numberOfCPUCores + " cores, arch: " + cpuABI + ", max Freq: " + cPUMaxFreqKHz);
        if (deviceId.contains("xiaomi/mi note")) {
            Logging.i(TAG, "set MiNote config");
            parameters.set("scene-detect", "on");
            parameters.set("xiaomi-still-beautify-values", "i:3");
            parameters.set("skinToneEnhancement", "enable");
            parameters.set("auto-exposure", "center-weighted");
        }
        if (deviceId.contains("oppo/r7c/r7c")) {
            Logging.i(TAG, "set oppo r7c config");
            parameters.set("skinToneEnhancement", 1);
            parameters.set("face-beautify", 100);
            parameters.set("auto-exposure", "center-weighted");
        }
    }

    private int tryStartCapture(int i2, int i3, int i4) {
        if (this.mCamera == null) {
            Logging.e(TAG, "Camera not initialized %d" + this.mId);
            return -1;
        }
        Logging.i(TAG, "tryStartCapture: " + i2 + "*" + i3 + ", frameRate: " + i4 + ", isCaptureRunning: " + this.isCaptureRunning + ", isSurfaceReady: " + this.isSurfaceReady + ", isCaptureStarted: " + this.isCaptureStarted);
        if (this.isCaptureRunning || !this.isCaptureStarted) {
            Logging.w(TAG, "tryStartCapture return");
            return 0;
        }
        Camera.Parameters parameters = this.mCamera.getParameters();
        parameters.setPreviewSize(i2, i3);
        parameters.setPreviewFormat(this.mCaptureFormat);
        if (this.mPQFirst < 1) {
            Logging.i(TAG, "camera1::fps first");
            List<int[]> supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
            if (supportedPreviewFpsRange.size() <= 0) {
                parameters.setPreviewFrameRate(i4);
            } else {
                int i5 = 0;
                while (true) {
                    if (i5 >= supportedPreviewFpsRange.size()) {
                        break;
                    } else if (supportedPreviewFpsRange.get(i5)[0] >= i4 * 1000) {
                        parameters.setPreviewFpsRange(supportedPreviewFpsRange.get(i5)[0], supportedPreviewFpsRange.get(i5)[1]);
                        break;
                    } else {
                        i5++;
                    }
                }
                if (i5 == supportedPreviewFpsRange.size()) {
                    int i6 = i5 - 1;
                    parameters.setPreviewFpsRange(supportedPreviewFpsRange.get(i6)[0], supportedPreviewFpsRange.get(i6)[1]);
                }
            }
        } else {
            Logging.i(TAG, "camera1::PQ first");
            parameters.setPreviewFrameRate(i4);
        }
        if (this.mId == 0) {
            parameters.setRecordingHint(true);
        }
        setAdvancedCameraParameters(parameters);
        setDeviceSpecificParameters(parameters);
        this.mCamera.setParameters(parameters);
        int bitsPerPixel = (((i2 * i3) * ImageFormat.getBitsPerPixel(this.mCaptureFormat)) / 8) + 4096;
        for (int i7 = 0; i7 < 3; i7++) {
            this.mCamera.addCallbackBuffer(new byte[bitsPerPixel]);
        }
        this.mCamera.setPreviewCallbackWithBuffer(this);
        this.mOwnsBuffers = true;
        this.mCamera.setErrorCallback(new Camera.ErrorCallback() { // from class: io.agora.rtc.video.VideoCaptureCamera.1
            @Override // android.hardware.Camera.ErrorCallback
            public void onError(int i8, Camera camera) {
                Logging.e(VideoCaptureCamera.TAG, "onError: error code" + i8);
                if (i8 == 2 || i8 == 100 || i8 == 1) {
                    VideoCaptureCamera videoCaptureCamera = VideoCaptureCamera.this;
                    if (videoCaptureCamera.mCamera != null) {
                        videoCaptureCamera.stopCapture();
                        VideoCaptureCamera.this.mCaptureLock.lock();
                        try {
                            try {
                                if (VideoCaptureCamera.this.mCamera != null) {
                                    VideoCaptureCamera.this.mCamera.release();
                                    VideoCaptureCamera.this.mCamera = null;
                                }
                            } catch (Exception e2) {
                                Logging.e(VideoCaptureCamera.TAG, "Camera release failed, " + e2);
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
                                        Logging.i(VideoCaptureCamera.TAG, "native handle = " + VideoCaptureCamera.this.mNativeVideoCaptureDeviceAndroid);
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
                public long mLastFocusedTs;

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
                            Logging.i(VideoCaptureCamera.TAG, "face score = " + faceArr[0].score);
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
                                        Logging.d(VideoCaptureCamera.TAG, "auto face focus called api1 every 3 seconds");
                                        if (camera2 != null) {
                                            try {
                                                camera2.cancelAutoFocus();
                                            } catch (RuntimeException e2) {
                                                Logging.w(VideoCaptureCamera.TAG, "Exception in cancelAutoFocus: " + Log.getStackTraceString(e2));
                                            }
                                        }
                                    }
                                });
                                this.mLastFocusedTs = System.currentTimeMillis();
                            } catch (RuntimeException e2) {
                                Logging.w(VideoCaptureCamera.TAG, "Exception in onFaceDetection callback: " + Log.getStackTraceString(e2));
                            }
                        }
                    }
                }
            });
            if (this.mIsAutoFaceFocusEnabled || this.faceDetectEnabled) {
                Logging.i(TAG, "enable face detection");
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
                } catch (IllegalArgumentException e2) {
                    Logging.w(TAG, "IllegalArgumentException in startFaceDetection: " + Log.getStackTraceString(e2));
                } catch (RuntimeException e3) {
                    Logging.w(TAG, "RuntimeException in startFaceDetection: " + Log.getStackTraceString(e3));
                }
            }
        }
        this.mPreviewBufferLock.lock();
        this.mExpectedFrameSize = bitsPerPixel;
        this.isCaptureRunning = true;
        this.mPreviewBufferLock.unlock();
        Camera.Parameters parameters2 = this.mCamera.getParameters();
        Logging.i(TAG, "Params: " + parameters2.flatten());
        return 0;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int UnRegisterNativeHandle() {
        Logging.d(TAG, "UnRegisterNativeHandle called");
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
            long j = this.mNativeVideoCaptureDeviceAndroid;
            if (j != 0) {
                this.mIsAutoFaceFocusEnabled = isAutoFaceFocusEnabled(j);
            }
            this.faceDetectEnabled = isFaceDetectionEnabled(this.mNativeVideoCaptureDeviceAndroid);
            return 0;
        } catch (RuntimeException e2) {
            Logging.e(TAG, "allocate: Camera.open: ", e2);
            return -1;
        }
    }

    public int createCapabilities() {
        String str;
        Camera.Parameters cameraParameters = getCameraParameters();
        if (cameraParameters != null) {
            String str2 = "\"id\":" + this.mId + ",";
            List<Camera.Size> supportedPreviewSizes = cameraParameters.getSupportedPreviewSizes();
            String str3 = "";
            String str4 = str3;
            for (int i2 = 0; i2 < supportedPreviewSizes.size(); i2++) {
                int i3 = supportedPreviewSizes.get(i2).width;
                int i4 = supportedPreviewSizes.get(i2).height;
                if (i3 >= 240 && i4 >= 240 && (i3 >= 320 || i4 >= 320)) {
                    String str5 = "{\"w\":" + i3 + ",\"h\":" + i4 + "}";
                    str4 = !str4.isEmpty() ? str4 + "," + str5 : str5;
                }
            }
            List<Integer> supportedPreviewFormats = cameraParameters.getSupportedPreviewFormats();
            if (VideoCapture.isEmulator()) {
                supportedPreviewFormats.remove((Object) 842094169);
            }
            String str6 = str3;
            for (int i5 = 0; i5 < supportedPreviewFormats.size(); i5++) {
                int translateToEngineFormat = VideoCapture.translateToEngineFormat(supportedPreviewFormats.get(i5).intValue());
                str6 = i5 != supportedPreviewFormats.size() - 1 ? str6 + translateToEngineFormat + "," : str6 + translateToEngineFormat;
            }
            List<Integer> supportedPreviewFrameRates = cameraParameters.getSupportedPreviewFrameRates();
            for (int i6 = 0; i6 < supportedPreviewFrameRates.size(); i6++) {
                int intValue = supportedPreviewFrameRates.get(i6).intValue();
                str3 = i6 != supportedPreviewFrameRates.size() - 1 ? str3 + intValue + "," : str3 + intValue;
            }
            str = "{" + str2 + "\"resolution\":[" + str4 + "],\"format\":[" + str6 + "],\"fps\":[" + str3 + "]}";
        } else {
            str = null;
        }
        VideoCapture.cacheCapability(this.mId, this.mContext, str, getCaptureName());
        return 0;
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

    public Camera.Parameters getCameraParameters() {
        try {
            return this.mCamera.getParameters();
        } catch (RuntimeException e2) {
            Logging.e(TAG, "getCameraParameters: Camera.getParameters: ", e2);
            Camera camera = this.mCamera;
            if (camera != null) {
                camera.release();
                this.mCamera = null;
            }
            return null;
        }
    }

    @Override // io.agora.rtc.video.VideoCapture
    public float getMaxZoom() {
        if (this.mCamera == null) {
            return -1.0f;
        }
        Camera.Parameters cameraParameters = getCameraParameters();
        int i2 = 0;
        if (isZoomSupported(cameraParameters)) {
            i2 = cameraParameters.getMaxZoom();
        }
        List<Integer> zoomRatios = getZoomRatios();
        if (zoomRatios == null || zoomRatios.size() <= i2) {
            return -1.0f;
        }
        return zoomRatios.get(i2).intValue() / 100.0f;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public boolean isAutoFaceFocusSupported() {
        Camera.Parameters cameraParameters;
        return this.mCamera != null && (cameraParameters = getCameraParameters()) != null && cameraParameters.getMaxNumDetectedFaces() > 0 && cameraParameters.getMaxNumFocusAreas() > 0 && isSupported("auto", cameraParameters.getSupportedFocusModes());
    }

    @Override // io.agora.rtc.video.VideoCapture
    public boolean isExposureSupported() {
        Camera.Parameters cameraParameters;
        return (this.mCamera == null || (cameraParameters = getCameraParameters()) == null || cameraParameters.getMaxNumMeteringAreas() <= 0) ? false : true;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public boolean isFocusSupported() {
        Camera.Parameters cameraParameters;
        return this.mCamera != null && (cameraParameters = getCameraParameters()) != null && cameraParameters.getMaxNumFocusAreas() > 0 && isSupported("auto", cameraParameters.getSupportedFocusModes());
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
    public boolean isZoomSupported() {
        Camera.Parameters cameraParameters;
        if (this.mCamera == null || (cameraParameters = getCameraParameters()) == null) {
            return false;
        }
        return cameraParameters.isZoomSupported();
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0041, code lost:
        if (r5.isCaptureRunning == false) goto L_0x0046;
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
            java.util.concurrent.locks.ReentrantLock r0 = r5.mPreviewBufferLock     // Catch: all -> 0x004c
            r0.lock()     // Catch: all -> 0x004c
            if (r6 == 0) goto L_0x003d
            boolean r0 = r5.isCaptureRunning     // Catch: all -> 0x004c
            if (r0 != 0) goto L_0x000c
            goto L_0x003d
        L_0x000c:
            int r0 = r6.length     // Catch: all -> 0x004c
            int r1 = r5.mExpectedFrameSize     // Catch: all -> 0x004c
            r2 = 0
            if (r0 != r1) goto L_0x0021
            long r0 = r5.mNativeVideoCaptureDeviceAndroid     // Catch: all -> 0x004c
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L_0x0021
            int r0 = r5.mExpectedFrameSize     // Catch: all -> 0x004c
            long r1 = r5.mNativeVideoCaptureDeviceAndroid     // Catch: all -> 0x004c
            r5.ProvideCameraFrame(r6, r0, r1)     // Catch: all -> 0x004c
            goto L_0x002e
        L_0x0021:
            long r0 = r5.mNativeVideoCaptureDeviceAndroid     // Catch: all -> 0x004c
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L_0x002e
            java.lang.String r0 = "CAMERA1"
            java.lang.String r1 = "warning mNativeVideoCaptureDeviceAndroid = 0, error"
            io.agora.rtc.internal.Logging.w(r0, r1)     // Catch: all -> 0x004c
        L_0x002e:
            if (r7 == 0) goto L_0x0037
            boolean r0 = r5.isCaptureRunning
            if (r0 == 0) goto L_0x0037
            r7.addCallbackBuffer(r6)
        L_0x0037:
            java.util.concurrent.locks.ReentrantLock r6 = r5.mPreviewBufferLock
            r6.unlock()
            return
        L_0x003d:
            if (r7 == 0) goto L_0x0046
            boolean r0 = r5.isCaptureRunning
            if (r0 == 0) goto L_0x0046
            r7.addCallbackBuffer(r6)
        L_0x0046:
            java.util.concurrent.locks.ReentrantLock r6 = r5.mPreviewBufferLock
            r6.unlock()
            return
        L_0x004c:
            r0 = move-exception
            if (r7 == 0) goto L_0x0056
            boolean r1 = r5.isCaptureRunning
            if (r1 == 0) goto L_0x0056
            r7.addCallbackBuffer(r6)
        L_0x0056:
            java.util.concurrent.locks.ReentrantLock r6 = r5.mPreviewBufferLock
            r6.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.VideoCaptureCamera.onPreviewFrame(byte[], android.hardware.Camera):void");
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int setAutoFaceFocus(boolean z) {
        this.mIsAutoFaceFocusEnabled = z;
        if (this.mIsAutoFaceFocusEnabled && !this.isFaceDetectionStarted && isAutoFaceFocusSupported()) {
            try {
                this.mCamera.startFaceDetection();
                this.isFaceDetectionStarted = true;
            } catch (IllegalArgumentException e2) {
                Logging.w(TAG, "IllegalArgumentException in startFaceDetection: " + Log.getStackTraceString(e2));
            } catch (RuntimeException e3) {
                Logging.w(TAG, "RuntimeException in startFaceDetection: " + Log.getStackTraceString(e3));
            }
        } else if (!this.mIsAutoFaceFocusEnabled && !this.faceDetectEnabled && this.isFaceDetectionStarted) {
            this.mCamera.stopFaceDetection();
            this.isFaceDetectionStarted = false;
        }
        return 0;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int setCaptureFormat(int i2) {
        Logging.d(TAG, "setCaptureFormat: " + i2);
        this.mCaptureFormat = VideoCapture.translateToAndroidFormat(i2);
        if (this.mCaptureFormat != 0) {
            return 0;
        }
        Logging.e(TAG, "setCaptureFormat failed, unkonwn format: " + i2);
        return -1;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int setExposure(float f2, float f3, boolean z) {
        Logging.d(TAG, "setExposure called camera api1 x = " + f2 + " y = " + f3);
        if (this.mCamera == null) {
            return -1;
        }
        if (f2 < 0.0f || f2 > 1.0f || f3 < 0.0f || f3 > 1.0f) {
            Logging.e(TAG, "set exposure unreasonable inputs");
            return -1;
        }
        Rect calculateTapArea = calculateTapArea(f2, f3, 1.5f);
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
                Logging.i(TAG, "metering areas not supported");
            }
            try {
                this.mCamera.setParameters(cameraParameters);
                this.mCamera.startPreview();
            } catch (Exception e2) {
                Logging.e(TAG, "setExposure failed, " + e2);
                return -1;
            }
        }
        long j = this.mNativeVideoCaptureDeviceAndroid;
        if (j == 0) {
            return 0;
        }
        NotifyCameraExposureAreaChanged(f2, f3, 0.0f, 0.0f, j);
        return 0;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int setFaceDetection(boolean z) {
        this.faceDetectEnabled = z;
        if (this.faceDetectEnabled && !this.isFaceDetectionStarted) {
            try {
                this.mCamera.startFaceDetection();
                this.isFaceDetectionStarted = true;
            } catch (IllegalArgumentException e2) {
                Logging.w(TAG, "IllegalArgumentException in startFaceDetection: " + Log.getStackTraceString(e2));
            } catch (RuntimeException e3) {
                Logging.w(TAG, "RuntimeException in startFaceDetection: " + Log.getStackTraceString(e3));
            }
        } else if (!this.faceDetectEnabled && !this.mIsAutoFaceFocusEnabled) {
            this.mCamera.stopFaceDetection();
            this.isFaceDetectionStarted = false;
        }
        return 0;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int setFocus(float f2, float f3, boolean z) {
        Logging.d(TAG, "setFocus called camera api1");
        if (this.mCamera == null) {
            return -1;
        }
        if (f2 < 0.0f || f2 > 1.0f || f3 < 0.0f || f3 > 1.0f) {
            Logging.e(TAG, "set focus unreasonable inputs");
            return -1;
        }
        Rect calculateTapArea = calculateTapArea(f2, f3, 1.0f);
        Rect calculateTapArea2 = calculateTapArea(f2, f3, 1.5f);
        try {
            this.mCamera.cancelAutoFocus();
        } catch (RuntimeException e2) {
            Logging.w(TAG, "Failed to cancle AutoFocus" + e2);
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
            Logging.i(TAG, "focus areas not supported");
        }
        if (cameraParameters.getMaxNumMeteringAreas() > 0) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new Camera.Area(calculateTapArea2, 800));
            cameraParameters.setMeteringAreas(arrayList2);
        } else {
            Logging.i(TAG, "metering areas not supported");
        }
        final String focusMode = cameraParameters.getFocusMode();
        if (isSupported("macro", cameraParameters.getSupportedFocusModes())) {
            cameraParameters.setFocusMode("macro");
            synchronized (this.mObjectLock) {
                this.mCamera.setParameters(cameraParameters);
            }
        } else {
            Logging.i("focus", "FOCUS_MODE_MACRO is not supported");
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
            long j = this.mNativeVideoCaptureDeviceAndroid;
            if (j == 0) {
                return 0;
            }
            NotifyCameraFocusAreaChanged(f2, f3, 0.0f, 0.0f, j);
            return 0;
        } catch (Exception e3) {
            Logging.w(TAG, "mCamera.autoFocus Exception: " + e3);
            return -1;
        }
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
    public int setZoom(float f2) {
        if (f2 < 0.0f) {
            return -1;
        }
        int i2 = (int) ((f2 * 100.0f) + 0.5f);
        List<Integer> zoomRatios = getZoomRatios();
        if (zoomRatios == null) {
            return -1;
        }
        int i3 = 0;
        while (true) {
            if (i3 >= zoomRatios.size()) {
                i3 = 0;
                break;
            } else if (i2 <= zoomRatios.get(i3).intValue()) {
                break;
            } else {
                i3++;
            }
        }
        if (this.mCamera != null) {
            Camera.Parameters cameraParameters = getCameraParameters();
            if (isZoomSupported(cameraParameters)) {
                if (i3 > cameraParameters.getMaxZoom()) {
                    Logging.w(TAG, "zoom value is larger than maxZoom value");
                    return -1;
                }
                cameraParameters.setZoom(i3);
                try {
                    this.mCamera.setParameters(cameraParameters);
                } catch (Exception e2) {
                    Logging.w(TAG, "setParameters failed, zoomLevel: " + i3 + ", " + e2);
                }
            }
        }
        return 0;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int startCapture(int i2, int i3, int i4) {
        int i5 = -1;
        if (this.mCamera == null) {
            Logging.e(TAG, "startCapture: camera is null!!");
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
                Logging.e(TAG, "failed to startPreview, invalid surfaceTexture!");
                this.mDummySurfaceTexture = null;
                return -1;
            } finally {
            }
        }
        this.mCaptureLock.lock();
        this.isCaptureStarted = true;
        this.mCaptureWidth = i2;
        this.mCaptureHeight = i3;
        this.mCaptureFps = i4;
        try {
            i5 = tryStartCapture(i2, i3, i4);
        } finally {
            try {
                return i5;
            } finally {
            }
        }
        return i5;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int stopCapture() {
        if (!this.isCaptureStarted) {
            Logging.w(TAG, "already stop capture");
            return 0;
        }
        try {
            if (this.isFaceDetectionStarted) {
                this.mCamera.stopFaceDetection();
                this.mCamera.setFaceDetectionListener(null);
                this.isFaceDetectionStarted = false;
            }
        } catch (RuntimeException e2) {
            Logging.e(TAG, "Failed to stop face detection", e2);
        }
        try {
            this.mCamera.cancelAutoFocus();
        } catch (RuntimeException e3) {
            Logging.e(TAG, "Failed to cancle AutoFocus", e3);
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
        } catch (RuntimeException e4) {
            Logging.e(TAG, "Failed to stop camera", e4);
            return -1;
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.mCaptureLock.lock();
        try {
            if (this.mCamera != null) {
                this.mCamera.stopPreview();
                this.mCamera.setPreviewDisplay(surfaceHolder);
            }
        } catch (IOException e2) {
            Logging.e(TAG, "Failed to set preview surface!", e2);
        } catch (RuntimeException e3) {
            Logging.e(TAG, "Failed to stop preview!", e3);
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
        } catch (IOException e2) {
            Logging.e(TAG, "Failed to clear preview surface!", e2);
        }
        this.mCaptureLock.unlock();
    }

    private boolean isZoomSupported(Camera.Parameters parameters) {
        if (parameters != null) {
            if (parameters.isZoomSupported()) {
                return true;
            }
            Logging.w(TAG, "camera zoom is not supported ");
        }
        return false;
    }
}
