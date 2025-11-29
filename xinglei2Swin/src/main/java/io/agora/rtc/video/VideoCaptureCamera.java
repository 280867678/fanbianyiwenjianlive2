package io.agora.rtc.video;

import android.app.ActivityManager;
import android.app.ActivityManager.RunningAppProcessInfo;
import android.content.Context;
import android.graphics.ImageFormat;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.hardware.Camera.Area;
import android.hardware.Camera.AutoFocusCallback;
import android.hardware.Camera.CameraInfo;
import android.hardware.Camera.ErrorCallback;
import android.hardware.Camera.Face;
import android.hardware.Camera.FaceDetectionListener;
import android.hardware.Camera.Parameters;
import android.hardware.Camera.PreviewCallback;
import android.hardware.Camera.Size;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceHolder.Callback;
import com.alipay.sdk.util.i;
import io.agora.rtc.internal.DeviceUtils;
import io.agora.rtc.internal.Logging;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlinx.coroutines.DebugKt;

public class VideoCaptureCamera extends VideoCapture implements PreviewCallback, Callback {
    private static final long CAMERA_OPEN_REQUEST_INTERVAL = 2000;
    private static final boolean DEBUG = false;
    private static final String TAG = "CAMERA1";
    private int[] distanceArray = null;
    private boolean faceDetectEnabled = false;
    private boolean isCaptureRunning = false;
    private boolean isCaptureStarted = false;
    private boolean isFaceDetectionStarted = false;
    private boolean isSurfaceReady = false;
    protected Camera mCamera;
    private HandlerThread mCameraRecoverHandlerThread = null;
    private int mCaptureFormat = 17;
    private int mCaptureFps = -1;
    private int mCaptureHeight = -1;
    private ReentrantLock mCaptureLock = new ReentrantLock();
    private int mCaptureWidth = -1;
    private SurfaceTexture mDummySurfaceTexture = null;
    private int mExpectedFrameSize = 0;
    private Handler mHandler = null;
    private boolean mIsAutoFaceFocusEnabled = false;
    private SurfaceHolder mLocalPreview = null;
    private final int mNumCaptureBuffers = 3;
    private Object mObjectLock = new Object();
    private boolean mOwnsBuffers = false;
    protected ReentrantLock mPreviewBufferLock = new ReentrantLock();
    private Object mRecoverThreadObjectLock = new Object();
    private RectF[] rectArray = null;

    static String getCaptureName() {
        return "camera1";
    }

    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }

    VideoCaptureCamera(Context context, int i, long j, int i2) {
        super(context, i, j, i2);
    }

    protected static CameraInfo getCameraInfo(int i) {
        CameraInfo cameraInfo = new CameraInfo();
        try {
            Camera.getCameraInfo(i, cameraInfo);
            return cameraInfo;
        } catch (int i2) {
            Logging.e(TAG, "getCameraInfo: Camera.getCameraInfo: ", i2);
            return 0;
        }
    }

    static int getNumberOfCameras() {
        int numberOfCameras = Camera.getNumberOfCameras();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("camera1 listCount:");
        stringBuilder.append(numberOfCameras);
        Logging.e(TAG, stringBuilder.toString());
        return numberOfCameras;
    }

    static String getName(int i) {
        CameraInfo cameraInfo = getCameraInfo(i);
        if (cameraInfo == null) {
            return 0;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("camera ");
        stringBuilder.append(i);
        stringBuilder.append(", facing ");
        stringBuilder.append(cameraInfo.facing == 1 ? "front" : "back");
        return stringBuilder.toString();
    }

    static int getSensorOrientation(int i) {
        i = getCameraInfo(i);
        if (i == 0) {
            return -1;
        }
        return i.orientation;
    }

    public int UnRegisterNativeHandle() {
        Logging.d(TAG, "UnRegisterNativeHandle called");
        synchronized (this.mRecoverThreadObjectLock) {
            this.mNativeVideoCaptureDeviceAndroid = 0;
        }
        return 0;
    }

    public int allocate() {
        try {
            this.mCamera = Camera.open(this.mId);
            CameraInfo cameraInfo = getCameraInfo(this.mId);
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
        } catch (Throwable e) {
            Logging.e(TAG, "allocate: Camera.open: ", e);
            return -1;
        }
    }

    public int setCaptureFormat(int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setCaptureFormat: ");
        stringBuilder.append(i);
        String stringBuilder2 = stringBuilder.toString();
        String str = TAG;
        Logging.d(str, stringBuilder2);
        this.mCaptureFormat = VideoCapture.translateToAndroidFormat(i);
        if (this.mCaptureFormat != 0) {
            return 0;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("setCaptureFormat failed, unkonwn format: ");
        stringBuilder.append(i);
        Logging.e(str, stringBuilder.toString());
        return -1;
    }

    private int tryStartCapture(int i, int i2, int i3) {
        Camera camera = this.mCamera;
        String str = TAG;
        if (camera == null) {
            i = new StringBuilder();
            i.append("Camera not initialized %d");
            i.append(this.mId);
            Logging.e(str, i.toString());
            return -1;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("tryStartCapture: ");
        stringBuilder.append(i);
        stringBuilder.append("*");
        stringBuilder.append(i2);
        stringBuilder.append(", frameRate: ");
        stringBuilder.append(i3);
        stringBuilder.append(", isCaptureRunning: ");
        stringBuilder.append(this.isCaptureRunning);
        stringBuilder.append(", isSurfaceReady: ");
        stringBuilder.append(this.isSurfaceReady);
        stringBuilder.append(", isCaptureStarted: ");
        stringBuilder.append(this.isCaptureStarted);
        Logging.i(str, stringBuilder.toString());
        if (!this.isCaptureRunning) {
            if (this.isCaptureStarted) {
                Parameters parameters = this.mCamera.getParameters();
                parameters.setPreviewSize(i, i2);
                parameters.setPreviewFormat(this.mCaptureFormat);
                if (this.mPQFirst < 1) {
                    Logging.i(str, "camera1::fps first");
                    List supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
                    if (supportedPreviewFpsRange.size() <= 0) {
                        parameters.setPreviewFrameRate(i3);
                    } else {
                        int i4 = 0;
                        while (i4 < supportedPreviewFpsRange.size()) {
                            if (((int[]) supportedPreviewFpsRange.get(i4))[0] >= i3 * 1000) {
                                parameters.setPreviewFpsRange(((int[]) supportedPreviewFpsRange.get(i4))[0], ((int[]) supportedPreviewFpsRange.get(i4))[1]);
                                break;
                            }
                            i4++;
                        }
                        if (i4 == supportedPreviewFpsRange.size()) {
                            i4--;
                            parameters.setPreviewFpsRange(((int[]) supportedPreviewFpsRange.get(i4))[0], ((int[]) supportedPreviewFpsRange.get(i4))[1]);
                        }
                    }
                } else {
                    Logging.i(str, "camera1::PQ first");
                    parameters.setPreviewFrameRate(i3);
                }
                if (this.mId == 0) {
                    parameters.setRecordingHint(true);
                }
                setAdvancedCameraParameters(parameters);
                setDeviceSpecificParameters(parameters);
                this.mCamera.setParameters(parameters);
                i = (((i * i2) * ImageFormat.getBitsPerPixel(this.mCaptureFormat)) / 8) + 4096;
                for (i2 = 0; i2 < 3; i2++) {
                    this.mCamera.addCallbackBuffer(new byte[i]);
                }
                this.mCamera.setPreviewCallbackWithBuffer(this);
                this.mOwnsBuffers = true;
                this.mCamera.setErrorCallback(new ErrorCallback() {
                    public void onError(int i, Camera camera) {
                        camera = new StringBuilder();
                        camera.append("onError: error code");
                        camera.append(i);
                        Logging.e(VideoCaptureCamera.TAG, camera.toString());
                        if (i == 2 || i == 100 || i == 1) {
                            i = VideoCaptureCamera.this;
                            if (i.mCamera != null) {
                                i.stopCapture();
                                VideoCaptureCamera.this.mCaptureLock.lock();
                                try {
                                    if (VideoCaptureCamera.this.mCamera != 0) {
                                        VideoCaptureCamera.this.mCamera.release();
                                        VideoCaptureCamera.this.mCamera = null;
                                    }
                                } catch (int i2) {
                                    camera = VideoCaptureCamera.TAG;
                                    StringBuilder stringBuilder = new StringBuilder();
                                    stringBuilder.append("Camera release failed, ");
                                    stringBuilder.append(i2);
                                    Logging.e(camera, stringBuilder.toString());
                                } catch (Throwable th) {
                                    VideoCaptureCamera.this.mCaptureLock.unlock();
                                }
                                VideoCaptureCamera.this.mCaptureLock.unlock();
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
                                    VideoCaptureCamera.this.mHandler.postDelayed(new Runnable() {
                                        /* JADX WARNING: inconsistent code. */
                                        /* Code decompiled incorrectly, please refer to instructions dump. */
                                        public void run() {
                                            /*
                                            r6 = this;
                                            r0 = io.agora.rtc.video.VideoCaptureCamera.AnonymousClass1.this;
                                            r0 = io.agora.rtc.video.VideoCaptureCamera.this;
                                            r0 = r0.mRecoverThreadObjectLock;
                                            monitor-enter(r0);
                                            r1 = "CAMERA1";
                                            r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0084 }
                                            r2.<init>();	 Catch:{ all -> 0x0084 }
                                            r3 = "native handle = ";
                                            r2.append(r3);	 Catch:{ all -> 0x0084 }
                                            r3 = io.agora.rtc.video.VideoCaptureCamera.AnonymousClass1.this;	 Catch:{ all -> 0x0084 }
                                            r3 = io.agora.rtc.video.VideoCaptureCamera.this;	 Catch:{ all -> 0x0084 }
                                            r3 = r3.mNativeVideoCaptureDeviceAndroid;	 Catch:{ all -> 0x0084 }
                                            r2.append(r3);	 Catch:{ all -> 0x0084 }
                                            r2 = r2.toString();	 Catch:{ all -> 0x0084 }
                                            io.agora.rtc.internal.Logging.i(r1, r2);	 Catch:{ all -> 0x0084 }
                                            r1 = io.agora.rtc.video.VideoCaptureCamera.AnonymousClass1.this;	 Catch:{ all -> 0x0084 }
                                            r1 = io.agora.rtc.video.VideoCaptureCamera.this;	 Catch:{ all -> 0x0084 }
                                            r1 = r1.isForeground();	 Catch:{ all -> 0x0084 }
                                            if (r1 == 0) goto L_0x006b;
                                        L_0x002f:
                                            r1 = io.agora.rtc.video.VideoCaptureCamera.AnonymousClass1.this;	 Catch:{ all -> 0x0084 }
                                            r1 = io.agora.rtc.video.VideoCaptureCamera.this;	 Catch:{ all -> 0x0084 }
                                            r1 = r1.mCamera;	 Catch:{ all -> 0x0084 }
                                            if (r1 != 0) goto L_0x006b;
                                        L_0x0037:
                                            r1 = io.agora.rtc.video.VideoCaptureCamera.AnonymousClass1.this;	 Catch:{ all -> 0x0084 }
                                            r1 = io.agora.rtc.video.VideoCaptureCamera.this;	 Catch:{ all -> 0x0084 }
                                            r1 = r1.mNativeVideoCaptureDeviceAndroid;	 Catch:{ all -> 0x0084 }
                                            r3 = 0;
                                            r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1));
                                            if (r5 == 0) goto L_0x006b;
                                        L_0x0043:
                                            r1 = io.agora.rtc.video.VideoCaptureCamera.AnonymousClass1.this;	 Catch:{ all -> 0x0084 }
                                            r1 = io.agora.rtc.video.VideoCaptureCamera.this;	 Catch:{ all -> 0x0084 }
                                            r1.allocate();	 Catch:{ all -> 0x0084 }
                                            r1 = io.agora.rtc.video.VideoCaptureCamera.AnonymousClass1.this;	 Catch:{ all -> 0x0084 }
                                            r1 = io.agora.rtc.video.VideoCaptureCamera.this;	 Catch:{ all -> 0x0084 }
                                            r2 = io.agora.rtc.video.VideoCaptureCamera.AnonymousClass1.this;	 Catch:{ all -> 0x0084 }
                                            r2 = io.agora.rtc.video.VideoCaptureCamera.this;	 Catch:{ all -> 0x0084 }
                                            r2 = r2.mCaptureWidth;	 Catch:{ all -> 0x0084 }
                                            r3 = io.agora.rtc.video.VideoCaptureCamera.AnonymousClass1.this;	 Catch:{ all -> 0x0084 }
                                            r3 = io.agora.rtc.video.VideoCaptureCamera.this;	 Catch:{ all -> 0x0084 }
                                            r3 = r3.mCaptureHeight;	 Catch:{ all -> 0x0084 }
                                            r4 = io.agora.rtc.video.VideoCaptureCamera.AnonymousClass1.this;	 Catch:{ all -> 0x0084 }
                                            r4 = io.agora.rtc.video.VideoCaptureCamera.this;	 Catch:{ all -> 0x0084 }
                                            r4 = r4.mCaptureFps;	 Catch:{ all -> 0x0084 }
                                            r1.startCapture(r2, r3, r4);	 Catch:{ all -> 0x0084 }
                                            monitor-exit(r0);	 Catch:{ all -> 0x0084 }
                                            return;
                                        L_0x006b:
                                            r1 = io.agora.rtc.video.VideoCaptureCamera.AnonymousClass1.this;	 Catch:{ all -> 0x0084 }
                                            r1 = io.agora.rtc.video.VideoCaptureCamera.this;	 Catch:{ all -> 0x0084 }
                                            r1 = r1.mHandler;	 Catch:{ all -> 0x0084 }
                                            if (r1 == 0) goto L_0x0082;
                                        L_0x0075:
                                            r1 = io.agora.rtc.video.VideoCaptureCamera.AnonymousClass1.this;	 Catch:{ all -> 0x0084 }
                                            r1 = io.agora.rtc.video.VideoCaptureCamera.this;	 Catch:{ all -> 0x0084 }
                                            r1 = r1.mHandler;	 Catch:{ all -> 0x0084 }
                                            r2 = 2000; // 0x7d0 float:2.803E-42 double:9.88E-321;
                                            r1.postDelayed(r6, r2);	 Catch:{ all -> 0x0084 }
                                        L_0x0082:
                                            monitor-exit(r0);	 Catch:{ all -> 0x0084 }
                                            return;
                                        L_0x0084:
                                            r1 = move-exception;
                                            monitor-exit(r0);	 Catch:{ all -> 0x0084 }
                                            throw r1;
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.VideoCaptureCamera.1.1.run():void");
                                        }
                                    }, 2000);
                                }
                            }
                        }
                    }
                });
                this.mCamera.startPreview();
                if (isAutoFaceFocusSupported() != 0) {
                    this.mCamera.setFaceDetectionListener(new FaceDetectionListener() {
                        private long mLastFocusedTs;

                        public void onFaceDetection(Face[] faceArr, Camera camera) {
                            if (VideoCaptureCamera.this.faceDetectEnabled) {
                                VideoCaptureCamera.this.notifyFaceDetection(faceArr);
                            }
                            if (!(faceArr == null || faceArr.length == 0 || camera == null)) {
                                if (VideoCaptureCamera.this.mIsAutoFaceFocusEnabled) {
                                    if (System.currentTimeMillis() - this.mLastFocusedTs < 3000) {
                                        if (faceArr[0].score > 20) {
                                            VideoCaptureCamera.this.notifyCameraFocusAreaChanged(faceArr[0].rect);
                                        }
                                        return;
                                    }
                                    int i = faceArr[0].score;
                                    String str = VideoCaptureCamera.TAG;
                                    if (i <= 50) {
                                        camera = new StringBuilder();
                                        camera.append("face score = ");
                                        camera.append(faceArr[0].score);
                                        Logging.i(str, camera.toString());
                                        return;
                                    }
                                    try {
                                        List arrayList = new ArrayList();
                                        arrayList.add(new Area(faceArr[0].rect, 1000));
                                        if (camera.getParameters().getMaxNumFocusAreas() > 0) {
                                            camera.getParameters().setFocusAreas(arrayList);
                                        }
                                        if (camera.getParameters().getMaxNumMeteringAreas() > 0) {
                                            camera.getParameters().setMeteringAreas(arrayList);
                                        }
                                        VideoCaptureCamera.this.notifyCameraFocusAreaChanged(faceArr[0].rect);
                                        camera.autoFocus(new AutoFocusCallback() {
                                            public void onAutoFocus(boolean z, Camera camera) {
                                                z = VideoCaptureCamera.TAG;
                                                Logging.d(z, "auto face focus called api1 every 3 seconds");
                                                if (camera != null) {
                                                    try {
                                                        camera.cancelAutoFocus();
                                                    } catch (Camera camera2) {
                                                        StringBuilder stringBuilder = new StringBuilder();
                                                        stringBuilder.append("Exception in cancelAutoFocus: ");
                                                        stringBuilder.append(Log.getStackTraceString(camera2));
                                                        Logging.w(z, stringBuilder.toString());
                                                    }
                                                }
                                            }
                                        });
                                        this.mLastFocusedTs = System.currentTimeMillis();
                                    } catch (Face[] faceArr2) {
                                        camera = new StringBuilder();
                                        camera.append("Exception in onFaceDetection callback: ");
                                        camera.append(Log.getStackTraceString(faceArr2));
                                        Logging.w(str, camera.toString());
                                    }
                                }
                            }
                        }
                    });
                    if (!(this.mIsAutoFaceFocusEnabled == 0 && this.faceDetectEnabled == 0)) {
                        Logging.i(str, "enable face detection");
                        this.mCamera.startFaceDetection();
                        this.isFaceDetectionStarted = true;
                    }
                } else if (getCameraParameters().getMaxNumDetectedFaces() > 0) {
                    this.mCamera.setFaceDetectionListener(new FaceDetectionListener() {
                        public void onFaceDetection(Face[] faceArr, Camera camera) {
                            if (VideoCaptureCamera.this.faceDetectEnabled != null) {
                                VideoCaptureCamera.this.notifyFaceDetection(faceArr);
                            }
                        }
                    });
                    if (this.faceDetectEnabled != 0) {
                        try {
                            this.mCamera.startFaceDetection();
                            this.isFaceDetectionStarted = true;
                        } catch (int i22) {
                            i3 = new StringBuilder();
                            i3.append("IllegalArgumentException in startFaceDetection: ");
                            i3.append(Log.getStackTraceString(i22));
                            Logging.w(str, i3.toString());
                        } catch (int i222) {
                            i3 = new StringBuilder();
                            i3.append("RuntimeException in startFaceDetection: ");
                            i3.append(Log.getStackTraceString(i222));
                            Logging.w(str, i3.toString());
                        }
                    }
                }
                this.mPreviewBufferLock.lock();
                this.mExpectedFrameSize = i;
                this.isCaptureRunning = true;
                this.mPreviewBufferLock.unlock();
                i = this.mCamera.getParameters();
                i222 = new StringBuilder();
                i222.append("Params: ");
                i222.append(i.flatten());
                Logging.i(str, i222.toString());
                return 0;
            }
        }
        Logging.w(str, "tryStartCapture return");
        return 0;
    }

    private void notifyCameraFocusAreaChanged(Rect rect) {
        boolean z = true;
        if (this.mId != 1) {
            z = false;
        }
        rect = CoordinatesTransform.normalizedFaceRect(rect, 0, z);
        float f = rect.left;
        float f2 = rect.top;
        float width = rect.width();
        float height = rect.height();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("auto face focus left =");
        stringBuilder.append(rect.left);
        stringBuilder.append(" top = ");
        stringBuilder.append(rect.top);
        stringBuilder.append(" right = ");
        stringBuilder.append(rect.right);
        stringBuilder.append(" bottom = ");
        stringBuilder.append(rect.bottom);
        Logging.d(TAG, stringBuilder.toString());
        NotifyCameraFocusAreaChanged(f, f2, width, height, this.mNativeVideoCaptureDeviceAndroid);
    }

    private void notifyFaceDetection(Face[] faceArr) {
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
            NotifyFaceDetection(this.mCaptureWidth, this.mCaptureHeight, this.rectArray, (long) length, this.mNativeVideoCaptureDeviceAndroid);
        }
    }

    public int setZoom(float f) {
        if (f < 0.0f) {
            return -1;
        }
        int i = (int) ((f * 100.0f) + 0.5f);
        List zoomRatios = getZoomRatios();
        if (zoomRatios == null) {
            return -1;
        }
        int i2 = 0;
        while (i2 < zoomRatios.size()) {
            if (i <= ((Integer) zoomRatios.get(i2)).intValue()) {
                break;
            }
            i2++;
        }
        i2 = 0;
        if (this.mCamera != null) {
            f = getCameraParameters();
            if (isZoomSupported(f)) {
                int maxZoom = f.getMaxZoom();
                String str = TAG;
                if (i2 > maxZoom) {
                    Logging.w(str, "zoom value is larger than maxZoom value");
                    return -1;
                }
                f.setZoom(i2);
                try {
                    this.mCamera.setParameters(f);
                } catch (float f2) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("setParameters failed, zoomLevel: ");
                    stringBuilder.append(i2);
                    stringBuilder.append(", ");
                    stringBuilder.append(f2);
                    Logging.w(str, stringBuilder.toString());
                }
            }
        }
        return 0;
    }

    public float getMaxZoom() {
        if (this.mCamera != null) {
            Parameters cameraParameters = getCameraParameters();
            int i = 0;
            if (isZoomSupported(cameraParameters)) {
                i = cameraParameters.getMaxZoom();
            }
            List zoomRatios = getZoomRatios();
            if (zoomRatios != null && zoomRatios.size() > i) {
                return ((float) ((Integer) zoomRatios.get(i)).intValue()) / 100.0f;
            }
        }
        return -1.0f;
    }

    public int setTorchMode(boolean z) {
        if (this.mCamera != null) {
            Parameters cameraParameters = getCameraParameters();
            if (cameraParameters != null) {
                List supportedFlashModes = cameraParameters.getSupportedFlashModes();
                if (supportedFlashModes != null) {
                    String str = "torch";
                    if (supportedFlashModes.contains(str)) {
                        if (z) {
                            cameraParameters.setFlashMode(str);
                        } else {
                            cameraParameters.setFlashMode(DebugKt.DEBUG_PROPERTY_VALUE_OFF);
                        }
                        this.mCamera.setParameters(cameraParameters);
                        return false;
                    }
                }
                return true;
            }
        }
        return true;
    }

    public int setFocus(float f, float f2, boolean z) {
        Logging.d(TAG, "setFocus called camera api1");
        if (!this.mCamera) {
            return -1;
        }
        if (f >= 0.0f && f <= 1.0f && f2 >= 0.0f) {
            if (f2 <= 1.0f) {
                z = calculateTapArea(f, f2, 1.0f);
                Rect calculateTapArea = calculateTapArea(f, f2, 1.5f);
                try {
                    this.mCamera.cancelAutoFocus();
                } catch (RuntimeException e) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Failed to cancle AutoFocus");
                    stringBuilder.append(e);
                    Logging.w(TAG, stringBuilder.toString());
                }
                Parameters cameraParameters = getCameraParameters();
                if (cameraParameters == null) {
                    return -1;
                }
                if (cameraParameters.getMaxNumFocusAreas() > 0) {
                    List arrayList = new ArrayList();
                    arrayList.add(new Area(z, 800));
                    cameraParameters.setFocusAreas(arrayList);
                } else {
                    Logging.i(TAG, "focus areas not supported");
                }
                if (cameraParameters.getMaxNumMeteringAreas() <= false) {
                    z = new ArrayList();
                    z.add(new Area(calculateTapArea, 800));
                    cameraParameters.setMeteringAreas(z);
                } else {
                    Logging.i(TAG, "metering areas not supported");
                }
                z = cameraParameters.getFocusMode();
                if (isSupported("macro", cameraParameters.getSupportedFocusModes())) {
                    cameraParameters.setFocusMode("macro");
                    synchronized (this.mObjectLock) {
                        this.mCamera.setParameters(cameraParameters);
                    }
                } else {
                    Logging.i("focus", "FOCUS_MODE_MACRO is not supported");
                }
                try {
                    this.mCamera.autoFocus(new AutoFocusCallback() {
                        public void onAutoFocus(boolean z, Camera camera) {
                            if (VideoCaptureCamera.this.mCamera) {
                                z = camera.getParameters();
                                z.setFocusMode(z);
                                synchronized (VideoCaptureCamera.this.mObjectLock) {
                                    camera.setParameters(z);
                                }
                            }
                        }
                    });
                    long j = this.mNativeVideoCaptureDeviceAndroid;
                    if (j != 0) {
                        NotifyCameraFocusAreaChanged(f, f2, 0.0f, 0.0f, j);
                    }
                    return 0;
                } catch (float f3) {
                    f2 = new StringBuilder();
                    f2.append("mCamera.autoFocus Exception: ");
                    f2.append(f3);
                    Logging.w(TAG, f2.toString());
                    return -1;
                }
            }
        }
        Logging.e(TAG, "set focus unreasonable inputs");
        return -1;
    }

    public int setExposure(float f, float f2, boolean z) {
        z = new StringBuilder();
        z.append("setExposure called camera api1 x = ");
        z.append(f);
        z.append(" y = ");
        z.append(f2);
        z = z.toString();
        String str = TAG;
        Logging.d(str, z);
        if (!this.mCamera) {
            return -1;
        }
        if (f >= 0.0f && f <= 1.0f && f2 >= 0.0f) {
            if (f2 <= 1.0f) {
                z = calculateTapArea(f, f2, true);
                if (this.mCamera != null) {
                    Parameters cameraParameters = getCameraParameters();
                    if (cameraParameters == null) {
                        return -1;
                    }
                    if (cameraParameters.getMaxNumMeteringAreas() > 0) {
                        List arrayList = new ArrayList();
                        arrayList.add(new Area(z, 800));
                        cameraParameters.setMeteringAreas(arrayList);
                    } else {
                        Logging.i(str, "metering areas not supported");
                    }
                    try {
                        this.mCamera.setParameters(cameraParameters);
                        this.mCamera.startPreview();
                    } catch (float f3) {
                        f2 = new StringBuilder();
                        f2.append("setExposure failed, ");
                        f2.append(f3);
                        Logging.e(str, f2.toString());
                        return -1;
                    }
                }
                long j = this.mNativeVideoCaptureDeviceAndroid;
                if (j != 0) {
                    NotifyCameraExposureAreaChanged(f3, f2, 0.0f, 0.0f, j);
                }
                return 0;
            }
        }
        Logging.e(str, "set exposure unreasonable inputs");
        return -1;
    }

    public int setAutoFaceFocus(boolean z) {
        StringBuilder stringBuilder;
        String str = TAG;
        this.mIsAutoFaceFocusEnabled = z;
        if (this.mIsAutoFaceFocusEnabled && !this.isFaceDetectionStarted && isAutoFaceFocusSupported()) {
            try {
                this.mCamera.startFaceDetection();
                this.isFaceDetectionStarted = true;
            } catch (boolean z2) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("IllegalArgumentException in startFaceDetection: ");
                stringBuilder.append(Log.getStackTraceString(z2));
                Logging.w(str, stringBuilder.toString());
            } catch (boolean z22) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("RuntimeException in startFaceDetection: ");
                stringBuilder.append(Log.getStackTraceString(z22));
                Logging.w(str, stringBuilder.toString());
            }
        } else if (!(this.mIsAutoFaceFocusEnabled || this.faceDetectEnabled || !this.isFaceDetectionStarted)) {
            this.mCamera.stopFaceDetection();
            this.isFaceDetectionStarted = false;
        }
        return 0;
    }

    public int setFaceDetection(boolean z) {
        StringBuilder stringBuilder;
        String str = TAG;
        this.faceDetectEnabled = z;
        if (this.faceDetectEnabled && !this.isFaceDetectionStarted) {
            try {
                this.mCamera.startFaceDetection();
                this.isFaceDetectionStarted = true;
            } catch (boolean z2) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("IllegalArgumentException in startFaceDetection: ");
                stringBuilder.append(Log.getStackTraceString(z2));
                Logging.w(str, stringBuilder.toString());
            } catch (boolean z22) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("RuntimeException in startFaceDetection: ");
                stringBuilder.append(Log.getStackTraceString(z22));
                Logging.w(str, stringBuilder.toString());
            }
        } else if (!(this.faceDetectEnabled || this.mIsAutoFaceFocusEnabled)) {
            this.mCamera.stopFaceDetection();
            this.isFaceDetectionStarted = false;
        }
        return 0;
    }

    public int startCapture(int r5, int r6, int r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r4 = this;
        r0 = r4.mCamera;
        r1 = -1;
        r2 = "CAMERA1";
        if (r0 != 0) goto L_0x000d;
    L_0x0007:
        r5 = "startCapture: camera is null!!";
        io.agora.rtc.internal.Logging.e(r2, r5);
        return r1;
    L_0x000d:
        r0 = io.agora.rtc.video.ViERenderer.GetLocalRenderer();
        r4.mLocalPreview = r0;
        r0 = r4.mLocalPreview;
        if (r0 == 0) goto L_0x0034;
    L_0x0017:
        r0 = r0.getSurface();
        if (r0 == 0) goto L_0x002e;
    L_0x001d:
        r0 = r4.mLocalPreview;
        r0 = r0.getSurface();
        r0 = r0.isValid();
        if (r0 == 0) goto L_0x002e;
    L_0x0029:
        r0 = r4.mLocalPreview;
        r4.surfaceCreated(r0);
    L_0x002e:
        r0 = r4.mLocalPreview;
        r0.addCallback(r4);
        goto L_0x004e;
    L_0x0034:
        r0 = r4.mCaptureLock;
        r0.lock();
        r0 = new android.graphics.SurfaceTexture;	 Catch:{ Exception -> 0x0086 }
        r3 = 42;	 Catch:{ Exception -> 0x0086 }
        r0.<init>(r3);	 Catch:{ Exception -> 0x0086 }
        r4.mDummySurfaceTexture = r0;	 Catch:{ Exception -> 0x0086 }
        r0 = r4.mCamera;	 Catch:{ Exception -> 0x0086 }
        r3 = r4.mDummySurfaceTexture;	 Catch:{ Exception -> 0x0086 }
        r0.setPreviewTexture(r3);	 Catch:{ Exception -> 0x0086 }
        r0 = r4.mCaptureLock;
        r0.unlock();
    L_0x004e:
        r0 = r4.mCaptureLock;
        r0.lock();
        r0 = 1;
        r4.isCaptureStarted = r0;
        r4.mCaptureWidth = r5;
        r4.mCaptureHeight = r6;
        r4.mCaptureFps = r7;
        r1 = r4.tryStartCapture(r5, r6, r7);	 Catch:{ all -> 0x0066 }
    L_0x0060:
        r5 = r4.mCaptureLock;
        r5.unlock();
        goto L_0x007c;
    L_0x0066:
        r5 = move-exception;
        r6 = new java.lang.StringBuilder;	 Catch:{ all -> 0x007d }
        r6.<init>();	 Catch:{ all -> 0x007d }
        r7 = "try start capture failed ";	 Catch:{ all -> 0x007d }
        r6.append(r7);	 Catch:{ all -> 0x007d }
        r6.append(r5);	 Catch:{ all -> 0x007d }
        r5 = r6.toString();	 Catch:{ all -> 0x007d }
        io.agora.rtc.internal.Logging.e(r2, r5);	 Catch:{ all -> 0x007d }
        goto L_0x0060;
    L_0x007c:
        return r1;
    L_0x007d:
        r5 = move-exception;
        r6 = r4.mCaptureLock;
        r6.unlock();
        throw r5;
    L_0x0084:
        r5 = move-exception;
        goto L_0x0094;
    L_0x0086:
        r5 = "failed to startPreview, invalid surfaceTexture!";	 Catch:{ all -> 0x0084 }
        io.agora.rtc.internal.Logging.e(r2, r5);	 Catch:{ all -> 0x0084 }
        r5 = 0;	 Catch:{ all -> 0x0084 }
        r4.mDummySurfaceTexture = r5;	 Catch:{ all -> 0x0084 }
        r5 = r4.mCaptureLock;
        r5.unlock();
        return r1;
    L_0x0094:
        r6 = r4.mCaptureLock;
        r6.unlock();
        goto L_0x009b;
    L_0x009a:
        throw r5;
    L_0x009b:
        goto L_0x009a;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.VideoCaptureCamera.startCapture(int, int, int):int");
    }

    public int stopCapture() {
        boolean z = this.isCaptureStarted;
        String str = TAG;
        if (z) {
            try {
                if (this.isFaceDetectionStarted) {
                    this.mCamera.stopFaceDetection();
                    this.mCamera.setFaceDetectionListener(null);
                    this.isFaceDetectionStarted = false;
                }
            } catch (Throwable e) {
                Logging.e(str, "Failed to stop face detection", e);
            }
            try {
                this.mCamera.cancelAutoFocus();
            } catch (Throwable e2) {
                Logging.e(str, "Failed to cancle AutoFocus", e2);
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
            } catch (Throwable e3) {
                Logging.e(str, "Failed to stop camera", e3);
                return -1;
            }
        }
        Logging.w(str, "already stop capture");
        return 0;
    }

    public boolean isTorchSupported() {
        if (this.mCamera != null) {
            Parameters cameraParameters = getCameraParameters();
            if (cameraParameters != null) {
                return isSupported("torch", cameraParameters.getSupportedFlashModes());
            }
        }
        return false;
    }

    public boolean isFocusSupported() {
        if (this.mCamera == null) {
            return false;
        }
        Parameters cameraParameters = getCameraParameters();
        if (cameraParameters == null || cameraParameters.getMaxNumFocusAreas() <= 0) {
            return false;
        }
        if (isSupported(DebugKt.DEBUG_PROPERTY_VALUE_AUTO, cameraParameters.getSupportedFocusModes())) {
            return true;
        }
        return false;
    }

    public boolean isExposureSupported() {
        if (this.mCamera == null) {
            return false;
        }
        Parameters cameraParameters = getCameraParameters();
        if (cameraParameters == null || cameraParameters.getMaxNumMeteringAreas() <= 0) {
            return false;
        }
        return true;
    }

    public boolean isZoomSupported() {
        if (this.mCamera != null) {
            Parameters cameraParameters = getCameraParameters();
            if (cameraParameters != null) {
                return cameraParameters.isZoomSupported();
            }
        }
        return false;
    }

    public boolean isAutoFaceFocusSupported() {
        if (this.mCamera != null) {
            Parameters cameraParameters = getCameraParameters();
            if (cameraParameters != null && cameraParameters.getMaxNumDetectedFaces() > 0 && cameraParameters.getMaxNumFocusAreas() > 0) {
                if (isSupported(DebugKt.DEBUG_PROPERTY_VALUE_AUTO, cameraParameters.getSupportedFocusModes())) {
                    return true;
                }
            }
        }
        return false;
    }

    public void deallocate() {
        if (this.mCamera != null) {
            synchronized (this.mRecoverThreadObjectLock) {
                this.mNativeVideoCaptureDeviceAndroid = 0;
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

    public void onPreviewFrame(byte[] bArr, Camera camera) {
        try {
            this.mPreviewBufferLock.lock();
            if (bArr != null) {
                if (this.isCaptureRunning) {
                    if (bArr.length == this.mExpectedFrameSize && this.mNativeVideoCaptureDeviceAndroid != 0) {
                        ProvideCameraFrame(bArr, this.mExpectedFrameSize, this.mNativeVideoCaptureDeviceAndroid);
                    } else if (this.mNativeVideoCaptureDeviceAndroid == 0) {
                        Logging.w(TAG, "warning mNativeVideoCaptureDeviceAndroid = 0, error");
                    }
                    if (camera != null && this.isCaptureRunning) {
                        camera.addCallbackBuffer(bArr);
                    }
                    this.mPreviewBufferLock.unlock();
                    return;
                }
            }
            if (camera != null && this.isCaptureRunning) {
                camera.addCallbackBuffer(bArr);
            }
            this.mPreviewBufferLock.unlock();
        } catch (Throwable th) {
            if (camera != null && this.isCaptureRunning) {
                camera.addCallbackBuffer(bArr);
            }
            this.mPreviewBufferLock.unlock();
        }
    }

    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        String str = TAG;
        this.mCaptureLock.lock();
        try {
            if (this.mCamera != null) {
                this.mCamera.stopPreview();
                this.mCamera.setPreviewDisplay(surfaceHolder);
            }
        } catch (SurfaceHolder surfaceHolder2) {
            Logging.e(str, "Failed to set preview surface!", surfaceHolder2);
        } catch (SurfaceHolder surfaceHolder22) {
            Logging.e(str, "Failed to stop preview!", surfaceHolder22);
        }
        this.mCaptureLock.unlock();
    }

    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.mCaptureLock.lock();
        try {
            if (this.mCamera != null) {
                this.mCamera.setPreviewDisplay(null);
            }
        } catch (SurfaceHolder surfaceHolder2) {
            Logging.e(TAG, "Failed to clear preview surface!", surfaceHolder2);
        }
        this.mCaptureLock.unlock();
    }

    private static boolean isSupported(String str, List<String> list) {
        if (list == null) {
            return false;
        }
        return list.indexOf(str) >= null;
    }

    private void setAdvancedCameraParameters(Parameters parameters) {
        List supportedFlashModes = parameters.getSupportedFlashModes();
        String str = DebugKt.DEBUG_PROPERTY_VALUE_OFF;
        boolean isSupported = isSupported(str, supportedFlashModes);
        String str2 = TAG;
        if (isSupported) {
            Logging.i(str2, "AgoraVideo set flash mode = FLASH_MODE_OFF");
            parameters.setFlashMode(str);
        }
        supportedFlashModes = parameters.getSupportedWhiteBalance();
        str = DebugKt.DEBUG_PROPERTY_VALUE_AUTO;
        if (isSupported(str, supportedFlashModes)) {
            Logging.i(str2, "AgoraVideo set white blance = WHITE_BALANCE_AUTO");
            parameters.setWhiteBalance(str);
        }
        String str3 = "continuous-video";
        if (isSupported(str3, parameters.getSupportedFocusModes())) {
            Logging.i(str2, "AgoraVideo set Focus mode = FOCUS_MODE_CONTINUOUS_VIDEO");
            parameters.setFocusMode(str3);
        }
        if (isSupported(str, parameters.getSupportedAntibanding())) {
            Logging.i(str2, "AgoraVideo set anti-banding = ANTIBANDING_AUTO");
            parameters.setAntibanding(str);
        }
        if (isSupported(str, parameters.getSupportedSceneModes())) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("AgoraVideo set sence mode = ");
            stringBuilder.append(str);
            Logging.i(str2, stringBuilder.toString());
            if (parameters.getSceneMode() != str) {
                parameters.setSceneMode(str);
            }
        }
    }

    private void setDeviceSpecificParameters(Parameters parameters) {
        String deviceId = DeviceUtils.getDeviceId();
        String cpuName = DeviceUtils.getCpuName();
        String cpuABI = DeviceUtils.getCpuABI();
        int numberOfCPUCores = DeviceUtils.getNumberOfCPUCores();
        int cPUMaxFreqKHz = DeviceUtils.getCPUMaxFreqKHz();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Current Device: ");
        stringBuilder.append(deviceId);
        String stringBuilder2 = stringBuilder.toString();
        String str = TAG;
        Logging.i(str, stringBuilder2);
        stringBuilder = new StringBuilder();
        stringBuilder.append("CPU name: ");
        stringBuilder.append(cpuName);
        stringBuilder.append(", with ");
        stringBuilder.append(numberOfCPUCores);
        stringBuilder.append(" cores, arch: ");
        stringBuilder.append(cpuABI);
        stringBuilder.append(", max Freq: ");
        stringBuilder.append(cPUMaxFreqKHz);
        Logging.i(str, stringBuilder.toString());
        cpuABI = "center-weighted";
        String str2 = "auto-exposure";
        String str3 = "skinToneEnhancement";
        if (deviceId.contains("xiaomi/mi note")) {
            Logging.i(str, "set MiNote config");
            parameters.set("scene-detect", DebugKt.DEBUG_PROPERTY_VALUE_ON);
            parameters.set("xiaomi-still-beautify-values", "i:3");
            parameters.set(str3, "enable");
            parameters.set(str2, cpuABI);
        }
        if (deviceId.contains("oppo/r7c/r7c")) {
            Logging.i(str, "set oppo r7c config");
            parameters.set(str3, 1);
            parameters.set("face-beautify", 100);
            parameters.set(str2, cpuABI);
        }
    }

    public Parameters getCameraParameters() {
        try {
            return this.mCamera.getParameters();
        } catch (Throwable e) {
            Logging.e(TAG, "getCameraParameters: Camera.getParameters: ", e);
            Camera camera = this.mCamera;
            if (camera != null) {
                camera.release();
                this.mCamera = null;
            }
            return null;
        }
    }

    public int createCapabilities() {
        String stringBuilder;
        Parameters cameraParameters = getCameraParameters();
        if (cameraParameters != null) {
            int i;
            int i2;
            StringBuilder stringBuilder2;
            String stringBuilder3;
            StringBuilder stringBuilder4;
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append("\"id\":");
            stringBuilder5.append(this.mId);
            String str = ",";
            stringBuilder5.append(str);
            String stringBuilder6 = stringBuilder5.toString();
            List supportedPreviewSizes = cameraParameters.getSupportedPreviewSizes();
            String str2 = "";
            String str3 = str2;
            for (i = 0; i < supportedPreviewSizes.size(); i++) {
                int i3 = ((Size) supportedPreviewSizes.get(i)).width;
                i2 = ((Size) supportedPreviewSizes.get(i)).height;
                if (i3 >= 240 && i2 >= 240) {
                    if (i3 >= 320 || i2 >= 320) {
                        stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("{\"w\":");
                        stringBuilder2.append(i3);
                        stringBuilder2.append(",\"h\":");
                        stringBuilder2.append(i2);
                        stringBuilder2.append(i.d);
                        stringBuilder3 = stringBuilder2.toString();
                        if (str3.isEmpty()) {
                            str3 = stringBuilder3;
                        } else {
                            stringBuilder4 = new StringBuilder();
                            stringBuilder4.append(str3);
                            stringBuilder4.append(str);
                            stringBuilder4.append(stringBuilder3);
                            str3 = stringBuilder4.toString();
                        }
                    }
                }
            }
            supportedPreviewSizes = cameraParameters.getSupportedPreviewFormats();
            if (VideoCapture.isEmulator()) {
                supportedPreviewSizes.remove(Integer.valueOf(842094169));
            }
            stringBuilder3 = str2;
            for (i = 0; i < supportedPreviewSizes.size(); i++) {
                i2 = VideoCapture.translateToEngineFormat(((Integer) supportedPreviewSizes.get(i)).intValue());
                if (i != supportedPreviewSizes.size() - 1) {
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(stringBuilder3);
                    stringBuilder2.append(i2);
                    stringBuilder2.append(str);
                    stringBuilder3 = stringBuilder2.toString();
                } else {
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(stringBuilder3);
                    stringBuilder2.append(i2);
                    stringBuilder3 = stringBuilder2.toString();
                }
            }
            List supportedPreviewFrameRates = cameraParameters.getSupportedPreviewFrameRates();
            for (int i4 = 0; i4 < supportedPreviewFrameRates.size(); i4++) {
                i = ((Integer) supportedPreviewFrameRates.get(i4)).intValue();
                if (i4 != supportedPreviewFrameRates.size() - 1) {
                    stringBuilder4 = new StringBuilder();
                    stringBuilder4.append(str2);
                    stringBuilder4.append(i);
                    stringBuilder4.append(str);
                    str2 = stringBuilder4.toString();
                } else {
                    stringBuilder4 = new StringBuilder();
                    stringBuilder4.append(str2);
                    stringBuilder4.append(i);
                    str2 = stringBuilder4.toString();
                }
            }
            StringBuilder stringBuilder7 = new StringBuilder();
            stringBuilder7.append("{");
            stringBuilder7.append(stringBuilder6);
            stringBuilder7.append("\"resolution\":");
            stringBuilder6 = "[";
            stringBuilder7.append(stringBuilder6);
            stringBuilder7.append(str3);
            str = "],";
            stringBuilder7.append(str);
            stringBuilder7.append("\"format\":");
            stringBuilder7.append(stringBuilder6);
            stringBuilder7.append(stringBuilder3);
            stringBuilder7.append(str);
            stringBuilder7.append("\"fps\":");
            stringBuilder7.append(stringBuilder6);
            stringBuilder7.append(str2);
            stringBuilder7.append("]}");
            stringBuilder = stringBuilder7.toString();
        } else {
            stringBuilder = null;
        }
        VideoCapture.cacheCapability(this.mId, this.mContext, stringBuilder, getCaptureName());
        return 0;
    }

    private List<Integer> getZoomRatios() {
        if (this.mCamera != null) {
            Parameters cameraParameters = getCameraParameters();
            if (isZoomSupported(cameraParameters)) {
                return cameraParameters.getZoomRatios();
            }
        }
        return null;
    }

    private boolean isZoomSupported(Parameters parameters) {
        if (parameters != null) {
            if (parameters.isZoomSupported() != null) {
                return true;
            }
            Logging.w(TAG, "camera zoom is not supported ");
        }
        return false;
    }

    private static Rect calculateTapArea(float f, float f2, float f3) {
        f = (int) ((f * 2000.0f) - 1000.0f);
        f2 = (int) ((f2 * 2000.0f) - 1000.0f);
        f3 = Float.valueOf(f3 * 300.0f).intValue() / 2;
        RectF rectF = new RectF((float) clamp(f - f3, -1000, 1000), (float) clamp(f2 - f3, -1000, 1000), (float) clamp(f + f3, -1000, 1000), (float) clamp(f2 + f3, -1000, 1000));
        return new Rect(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
    }

    private static int clamp(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i3, i));
    }

    private boolean isForeground() {
        Context context = this.mContext;
        if (context != null) {
            List runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
            String str = TAG;
            if (runningAppProcesses == null) {
                Logging.e(str, "List of RunningAppProcessInfo is null");
                return false;
            }
            for (int i = 0; i < runningAppProcesses.size(); i++) {
                RunningAppProcessInfo runningAppProcessInfo = (RunningAppProcessInfo) runningAppProcesses.get(i);
                if (runningAppProcessInfo == null) {
                    Logging.e(str, "ActivityManager.RunningAppProcessInfo is null");
                } else if (runningAppProcessInfo.processName.equals(this.mContext.getPackageName()) && runningAppProcessInfo.importance == 100) {
                    return true;
                }
            }
        }
        return false;
    }
}
