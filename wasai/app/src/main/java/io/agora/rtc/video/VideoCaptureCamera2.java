package io.agora.rtc.video;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.ImageFormat;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.Face;
import android.hardware.camera2.params.MeteringRectangle;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import android.view.Surface;
import com.amap.api.maps.utils.SpatialRelationUtil;
import com.p416ut.device.AidConstants;
import io.agora.rtc.internal.Logging;
import io.agora.rtc.p468gl.EglBase;
import io.agora.rtc.p468gl.RendererCommon;
import io.agora.rtc.p468gl.SurfaceTextureHelper;
import io.agora.rtc.p468gl.VideoFrame;
import io.agora.rtc.video.VideoCapture;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;

@TargetApi(21)
/* loaded from: classes2.dex */
public class VideoCaptureCamera2 extends VideoCapture implements SurfaceTextureHelper.OnTextureFrameAvailableListener {
    private static final int DEFAULT_MATCH_FPS = 15;
    private static final float DEFAULT_VALUE = -1.0f;
    private static final String TAG = "CAMERA2";
    private static final boolean VERBOSE = false;
    private static final MeteringRectangle[] ZERO_WEIGHT_3A_REGION = {new MeteringRectangle(0, 0, 0, 0, 0)};
    private static final float ZOOM_UNSUPPORTED_DEFAULT_VALUE = 1.0f;
    private static final double kNanoSecondsToFps = 1.0E-9d;
    private static boolean usingLibyuv = false;
    private byte[] mCaptureData;
    private int mFaceDetectMode;
    private boolean mFaceDetectSupported;
    private final boolean mIsCameraFacingFront;
    private Surface mTextureOutputSurface;
    private CameraDevice mCameraDevice = null;
    private CaptureRequest.Builder mPreviewBuilder = null;
    private CameraCaptureSession mCaptureSession = null;
    private CameraState mCameraState = CameraState.STOPPED;
    private CameraManager mManager = null;
    private Handler mStateHandler = null;
    private HandlerThread mCameraStateThread = null;
    private HandlerThread mPreviewThread = null;
    private final Object mCameraStateLock = new Object();
    private int mCaptureWidth = -1;
    private int mCaptureHeight = -1;
    private int mCaptureFps = -1;
    private int mCaptureFormat = 35;
    private boolean mIsAutoFaceFocusEnabled = false;
    private RectF[] rectArray = null;
    private int[] distanceArray = null;
    private boolean faceDistaneEnabled = false;
    private MeteringRectangle[] mAFAERegions = ZERO_WEIGHT_3A_REGION;
    private float mLastZoomRatio = -1.0f;
    private float mCurZoomRatio = 1.0f;
    private float mMaxZoom = -1.0f;
    private Rect mSensorRect = null;
    private int mAntiBandingMode = 3;
    private int mNoiseReductionMode = 1;
    private int mEdgeEnhanceMode = 0;
    private int mVideoStabilityMode = 0;
    private final Object mCaptureSessionLock = new Object();
    private ImageReader mImageReader = null;
    private final Object mImageReaderLock = new Object();
    public CameraManager.AvailabilityCallback mAvailabilityCallback = new CameraManager.AvailabilityCallback() { // from class: io.agora.rtc.video.VideoCaptureCamera2.1
        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public synchronized void onCameraAvailable(String str) {
            super.onCameraAvailable(str);
            if (VideoCaptureCamera2.this.mCameraState == CameraState.EVICTED) {
                if (VideoCaptureCamera2.this.tryOpenCamera() != 0) {
                    Logging.m115e(VideoCaptureCamera2.TAG, "start capture failed");
                } else if (VideoCaptureCamera2.this.mNativeVideoCaptureDeviceAndroid != 0) {
                    VideoCaptureCamera2.this.onCameraError(VideoCaptureCamera2.this.mNativeVideoCaptureDeviceAndroid, "no error");
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public synchronized void onCameraUnavailable(String str) {
            super.onCameraUnavailable(str);
            Logging.m115e(VideoCaptureCamera2.TAG, "Camera " + str + " unavailable");
        }
    };
    private final CameraCaptureSession.CaptureCallback mCaptureCallback = new CameraCaptureSession.CaptureCallback() { // from class: io.agora.rtc.video.VideoCaptureCamera2.2
        private long mLastFocusedTs;

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
        }

        private void notifyCameraFocusAreaChanged(Rect rect, Rect rect2) {
            Rect sensorToNormalizedPreview = CoordinatesTransform.sensorToNormalizedPreview(rect2, VideoCaptureCamera2.this.mCaptureWidth, VideoCaptureCamera2.this.mCaptureHeight, rect);
            Logging.m117d(VideoCaptureCamera2.TAG, "face bound = " + rect2.toString());
            Logging.m117d(VideoCaptureCamera2.TAG, "rect (-1000, 1000) = " + sensorToNormalizedPreview.toString());
            boolean z = true;
            if (VideoCaptureCamera2.this.mId != 1) {
                z = false;
            }
            RectF normalizedFaceRect = CoordinatesTransform.normalizedFaceRect(sensorToNormalizedPreview, 0, z);
            Logging.m117d(VideoCaptureCamera2.TAG, "preview size width = " + VideoCaptureCamera2.this.mCaptureWidth + " height = " + VideoCaptureCamera2.this.mCaptureHeight);
            Logging.m117d(VideoCaptureCamera2.TAG, "auto face focus left =" + normalizedFaceRect.left + " top = " + normalizedFaceRect.top + " right = " + normalizedFaceRect.right + " bottom = " + normalizedFaceRect.bottom + "isMirror =" + z);
            float f = normalizedFaceRect.left;
            float f2 = normalizedFaceRect.top;
            float width = normalizedFaceRect.width();
            float height = normalizedFaceRect.height();
            if (VideoCaptureCamera2.this.mNativeVideoCaptureDeviceAndroid != 0) {
                VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
                videoCaptureCamera2.NotifyCameraFocusAreaChanged(f, f2, width, height, videoCaptureCamera2.mNativeVideoCaptureDeviceAndroid);
            }
        }

        private void notifyFaceDetection(Rect rect, Face[] faceArr) {
            VideoCaptureCamera2.this.rectArray = null;
            boolean z = true;
            if (VideoCaptureCamera2.this.mId != 1) {
                z = false;
            }
            if (faceArr != null && faceArr.length > 0) {
                int length = faceArr.length;
                VideoCaptureCamera2.this.rectArray = new RectF[length];
                VideoCaptureCamera2.this.distanceArray = new int[length];
                for (int i = 0; i < length; i++) {
                    VideoCaptureCamera2.this.rectArray[i] = CoordinatesTransform.normalizedFaceRect(CoordinatesTransform.sensorToNormalizedPreview(faceArr[i].getBounds(), VideoCaptureCamera2.this.mCaptureWidth, VideoCaptureCamera2.this.mCaptureHeight, rect), 0, z);
                    VideoCaptureCamera2.this.distanceArray[i] = 5;
                }
                Logging.m117d(VideoCaptureCamera2.TAG, "before notify face");
                VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
                videoCaptureCamera2.NotifyFaceDetection(videoCaptureCamera2.mCaptureWidth, VideoCaptureCamera2.this.mCaptureHeight, VideoCaptureCamera2.this.rectArray, length, VideoCaptureCamera2.this.mNativeVideoCaptureDeviceAndroid);
            }
        }

        private void process(CaptureResult captureResult) {
            Face[] faceArr = (Face[]) captureResult.get(CaptureResult.STATISTICS_FACES);
            if (faceArr == null || faceArr.length <= 0) {
                VideoCaptureCamera2.this.mAFAERegions = VideoCaptureCamera2.ZERO_WEIGHT_3A_REGION;
            } else if (System.currentTimeMillis() - this.mLastFocusedTs < 3000) {
                if (faceArr[0].getScore() > 20) {
                    notifyCameraFocusAreaChanged((Rect) captureResult.get(CaptureResult.SCALER_CROP_REGION), faceArr[0].getBounds());
                }
            } else if (faceArr[0].getScore() > 50) {
                VideoCaptureCamera2.this.mAFAERegions = new MeteringRectangle[]{new MeteringRectangle(faceArr[0].getBounds(), AidConstants.EVENT_REQUEST_STARTED)};
                if (VideoCaptureCamera2.this.mPreviewBuilder != null) {
                    VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
                    videoCaptureCamera2.addRegionsToCaptureRequestBuilder(videoCaptureCamera2.mPreviewBuilder);
                    if (VideoCaptureCamera2.this.mCameraState == CameraState.STARTED) {
                        try {
                            Rect rect = (Rect) captureResult.get(CaptureResult.SCALER_CROP_REGION);
                            Logging.m117d(VideoCaptureCamera2.TAG, "cropRegion = " + rect.toString());
                            Logging.m117d(VideoCaptureCamera2.TAG, "capture size wxh = " + VideoCaptureCamera2.this.mCaptureWidth + " x " + VideoCaptureCamera2.this.mCaptureHeight);
                            notifyCameraFocusAreaChanged(rect, faceArr[0].getBounds());
                            if (VideoCaptureCamera2.this.mCaptureSession != null) {
                                synchronized (VideoCaptureCamera2.this.mCaptureSessionLock) {
                                    if (VideoCaptureCamera2.this.mCaptureSession != null) {
                                        VideoCaptureCamera2.this.mCaptureSession.capture(VideoCaptureCamera2.this.mPreviewBuilder.build(), VideoCaptureCamera2.this.mCaptureCallback, null);
                                    }
                                }
                            }
                            VideoCaptureCamera2.this.createCaptureRequest();
                            this.mLastFocusedTs = System.currentTimeMillis();
                        } catch (Exception e) {
                            Logging.m115e(VideoCaptureCamera2.TAG, "capture: " + e);
                        }
                    }
                }
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            if (VideoCaptureCamera2.this.mIsAutoFaceFocusEnabled && VideoCaptureCamera2.this.isAutoFaceFocusSupported()) {
                process(totalCaptureResult);
            }
            if (VideoCaptureCamera2.this.faceDistaneEnabled) {
                notifyFaceDetection((Rect) totalCaptureResult.get(CaptureResult.SCALER_CROP_REGION), (Face[]) totalCaptureResult.get(CaptureResult.STATISTICS_FACES));
            }
        }
    };
    private CameraCaptureSession.CaptureCallback mAfCaptureCallback = new CameraCaptureSession.CaptureCallback() { // from class: io.agora.rtc.video.VideoCaptureCamera2.3
        private void process(CaptureResult captureResult) {
            Integer num = (Integer) captureResult.get(CaptureResult.CONTROL_AF_STATE);
            if (num != null && VideoCaptureCamera2.this.mPreviewBuilder != null) {
                if (4 == num.intValue() || 5 == num.intValue()) {
                    VideoCaptureCamera2.this.mPreviewBuilder.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
                    VideoCaptureCamera2.this.startNormalPreview();
                }
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
            process(captureResult);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            process(totalCaptureResult);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public enum CameraState {
        OPENING,
        STARTED,
        EVICTED,
        STOPPED
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getCaptureName() {
        return "camera2";
    }

    private int toCamera2ABMode(int i) {
        if (i < 0 || i > 3) {
            return 3;
        }
        return i;
    }

    private int toCamera2EdgeEnhanceMode(int i) {
        if (i < 0 || i > 3) {
            return 0;
        }
        return i;
    }

    private int toCamera2NoiseMode(int i) {
        if (i < 0 || i > 4) {
            return 0;
        }
        return i;
    }

    private int toCamera2VideoStabilityMode(int i) {
        if (i < 0 || i > 1) {
            return 0;
        }
        return i;
    }

    static boolean isCameraFacingFront(Context context, int i) {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(context, i);
        if (cameraCharacteristics == null) {
            return true;
        }
        Integer num = 0;
        return num.equals(cameraCharacteristics.get(CameraCharacteristics.LENS_FACING));
    }

    private static CameraCharacteristics getCameraCharacteristics(Context context, int i) {
        if (i == 0 || i == 1 || i == 2) {
            try {
                return ((CameraManager) context.getSystemService("camera")).getCameraCharacteristics(Integer.toString(i));
            } catch (CameraAccessException e) {
                Logging.m112i(TAG, "getNumberOfCameras: getCameraIdList(): " + e);
                return null;
            } catch (Exception e2) {
                Logging.m112i(TAG, "getNumberOfCameras: got exception: " + e2);
                return null;
            }
        } else {
            Logging.m112i(TAG, "getCameraCharacteristics error,  camera id: " + i);
            return null;
        }
    }

    public static int getFrontCameraIndex(Context context) {
        String[] cameraIdList;
        CameraManager cameraManager = (CameraManager) context.getSystemService("camera");
        try {
            for (String str : cameraManager.getCameraIdList()) {
                Integer num = (Integer) cameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.LENS_FACING);
                if (num != null && num.intValue() == 0) {
                    Logging.m117d(TAG, "getFrontCameraIndex str= " + str + ", int = " + Integer.parseInt(str));
                    return Integer.parseInt(str);
                }
            }
        } catch (Exception e) {
            Logging.m114e(TAG, "getFrontCameraIndex: ", e);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isLegacyDevice(Context context, int i) {
        try {
            CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(context, i);
            if (cameraCharacteristics != null) {
                return ((Integer) cameraCharacteristics.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL)).intValue() == 2;
            }
            return true;
        } catch (Throwable unused) {
            Logging.m110w(TAG, "this is a legacy camera device");
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int getNumberOfCameras(Context context) {
        try {
            int length = ((CameraManager) context.getSystemService("camera")).getCameraIdList().length;
            Logging.m112i(TAG, "VideoCaptureCamera2 listCount:" + length);
            return length;
        } catch (Exception e) {
            Logging.m114e(TAG, "getNumberOfCameras: getCameraIdList(): ", e);
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getName(int i, Context context) {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(context, i);
        if (cameraCharacteristics == null) {
            return null;
        }
        int intValue = ((Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING)).intValue();
        StringBuilder sb = new StringBuilder();
        sb.append("camera2 ");
        sb.append(i);
        sb.append(", facing ");
        sb.append(intValue == 0 ? "front" : "back");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int getSensorOrientation(int i, Context context) {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(context, i);
        if (cameraCharacteristics == null) {
            return -1;
        }
        return ((Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public VideoCaptureCamera2(Context context, int i, int i2, EglBase.Context context2, long j) {
        super(context, i, i2, context2, j);
        this.mIsCameraFacingFront = isCameraFacingFront(context, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startNormalPreview() {
        if (this.mPreviewBuilder != null && this.mPreviewThread != null && this.mCaptureSession != null) {
            try {
                synchronized (this.mCaptureSessionLock) {
                    if (!(this.mPreviewBuilder == null || this.mPreviewThread == null || this.mCaptureSession == null)) {
                        this.mPreviewBuilder.set(CaptureRequest.CONTROL_AF_MODE, 3);
                        this.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_MODE, 1);
                        this.mCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), this.mCaptureCallback, new Handler(this.mPreviewThread.getLooper()));
                    }
                }
            } catch (CameraAccessException e) {
                Logging.m115e(TAG, "setRepeatingRequest failed, error message : " + e.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class CrStateListener extends CameraDevice.StateCallback {
        private CrStateListener() {
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
            VideoCaptureCamera2.this.mCameraDevice = cameraDevice;
            if (VideoCaptureCamera2.this.doStartCapture() < 0) {
                VideoCaptureCamera2.this.doStopCapture();
                if (VideoCaptureCamera2.this.mCameraState != CameraState.EVICTED) {
                    VideoCaptureCamera2.this.changeCameraStateAndNotify(CameraState.STOPPED);
                }
                Logging.m115e(VideoCaptureCamera2.TAG, "Camera startCapture failed!!");
                if (VideoCaptureCamera2.this.mNativeVideoCaptureDeviceAndroid != 0) {
                    VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
                    videoCaptureCamera2.onCameraError(videoCaptureCamera2.mNativeVideoCaptureDeviceAndroid, "Error configuring camera");
                }
            }
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            if (VideoCaptureCamera2.this.mCameraState != CameraState.STOPPED) {
                Logging.m110w(VideoCaptureCamera2.TAG, "camera client is evicted by other application");
                if (VideoCaptureCamera2.this.mNativeVideoCaptureDeviceAndroid != 0) {
                    VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
                    videoCaptureCamera2.onCameraError(videoCaptureCamera2.mNativeVideoCaptureDeviceAndroid, "Camera device evicted by other application");
                }
                Logging.m112i(VideoCaptureCamera2.TAG, "Camera device enter state: EVICTED");
                if (VideoCaptureCamera2.this.mCameraDevice != null) {
                    VideoCaptureCamera2.this.mCameraDevice.close();
                    VideoCaptureCamera2.this.mCameraDevice = null;
                }
                VideoCaptureCamera2.this.changeCameraStateAndNotify(CameraState.EVICTED);
            }
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i) {
            if (VideoCaptureCamera2.this.mCameraState != CameraState.EVICTED) {
                if (VideoCaptureCamera2.this.mCameraDevice != null) {
                    VideoCaptureCamera2.this.mCameraDevice.close();
                    VideoCaptureCamera2.this.mCameraDevice = null;
                }
                VideoCaptureCamera2.this.changeCameraStateAndNotify(CameraState.STOPPED);
                Logging.m115e(VideoCaptureCamera2.TAG, "CameraDevice Error :" + Integer.toString(i));
                if (VideoCaptureCamera2.this.mNativeVideoCaptureDeviceAndroid != 0) {
                    VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
                    long j = videoCaptureCamera2.mNativeVideoCaptureDeviceAndroid;
                    videoCaptureCamera2.onCameraError(j, "Camera device error" + Integer.toString(i));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class CaptureSessionListener extends CameraCaptureSession.StateCallback {
        private CaptureSessionListener() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            VideoCaptureCamera2.this.mCaptureSession = cameraCaptureSession;
            if (VideoCaptureCamera2.this.createCaptureRequest() != 0) {
                VideoCaptureCamera2.this.changeCameraStateAndNotify(CameraState.STOPPED);
                if (VideoCaptureCamera2.this.mNativeVideoCaptureDeviceAndroid != 0) {
                    VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
                    videoCaptureCamera2.onCameraError(videoCaptureCamera2.mNativeVideoCaptureDeviceAndroid, "Fail to setup capture session");
                    return;
                }
                return;
            }
            VideoCaptureCamera2.this.changeCameraStateAndNotify(CameraState.STARTED);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
            Logging.m115e(VideoCaptureCamera2.TAG, "onConfigureFailed");
            if (VideoCaptureCamera2.this.mCameraState != CameraState.EVICTED) {
                VideoCaptureCamera2.this.changeCameraStateAndNotify(CameraState.STOPPED);
            }
            if (VideoCaptureCamera2.this.mNativeVideoCaptureDeviceAndroid != 0) {
                VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
                videoCaptureCamera2.onCameraError(videoCaptureCamera2.mNativeVideoCaptureDeviceAndroid, "Camera session configuration error");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeCameraStateAndNotify(CameraState cameraState) {
        synchronized (this.mCameraStateLock) {
            this.mCameraState = cameraState;
            this.mCameraStateLock.notifyAll();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class ImageReaderListener implements ImageReader.OnImageAvailableListener {
        private ImageReaderListener() {
        }

        @Override // android.media.ImageReader.OnImageAvailableListener
        public void onImageAvailable(ImageReader imageReader) {
            synchronized (VideoCaptureCamera2.this.mCameraStateLock) {
                Image image = null;
                try {
                    if (VideoCaptureCamera2.this.mCameraState == CameraState.STARTED && imageReader != null) {
                        if (!(VideoCaptureCamera2.this.mCaptureData == null || VideoCaptureCamera2.this.mCaptureData.length == 0 || VideoCaptureCamera2.this.mImageReader == null)) {
                            synchronized (VideoCaptureCamera2.this.mImageReaderLock) {
                                if (VideoCaptureCamera2.this.mImageReader != null) {
                                    image = imageReader.acquireLatestImage();
                                    if (image == null) {
                                        if (image != null) {
                                            image.close();
                                        }
                                        return;
                                    }
                                    if (image.getFormat() == 35 && image.getPlanes().length == 3) {
                                        if (imageReader.getWidth() == image.getWidth() && imageReader.getHeight() == image.getHeight()) {
                                            VideoCaptureCamera2.readImageIntoBuffer(image, VideoCaptureCamera2.this.mCaptureData);
                                            if (VideoCaptureCamera2.this.mNativeVideoCaptureDeviceAndroid != 0) {
                                                VideoCaptureCamera2.this.onRawBufferAvailable(VideoCaptureCamera2.this.mCaptureData, VideoCaptureCamera2.this.mExpectedRawBufferSize);
                                            } else {
                                                Logging.m110w(VideoCaptureCamera2.TAG, "warning mNativeVideoCaptureDeviceAndroid = 0, error");
                                            }
                                        } else {
                                            throw new IllegalStateException("ImageReader size " + imageReader.getWidth() + "x" + imageReader.getHeight() + " did not match Image size: " + image.getWidth() + "x" + image.getHeight());
                                        }
                                    }
                                    Logging.m115e(VideoCaptureCamera2.TAG, "Unexpected image format: " + image.getFormat() + "or #planes:" + image.getPlanes().length);
                                    if (image != null) {
                                        image.close();
                                    }
                                    return;
                                }
                                if (image != null) {
                                    image.close();
                                }
                            }
                        }
                    }
                } catch (IllegalStateException e) {
                    Logging.m114e(VideoCaptureCamera2.TAG, "acquireLastest Image():", e);
                    if (0 != 0) {
                        image.close();
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int createCaptureRequest() {
        if (this.mPreviewBuilder == null) {
            return -1;
        }
        try {
            if (this.mCaptureSession == null) {
                return 0;
            }
            synchronized (this.mCaptureSessionLock) {
                if (this.mCaptureSession != null) {
                    this.mCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), this.mCaptureCallback, null);
                }
            }
            return 0;
        } catch (CameraAccessException e) {
            Logging.m114e(TAG, "setRepeatingRequest: ", e);
            return -1;
        } catch (IllegalArgumentException e2) {
            Logging.m114e(TAG, "setRepeatingRequest: ", e2);
            return -2;
        } catch (IllegalStateException e3) {
            Logging.m115e(TAG, "capture:" + e3);
            return -4;
        } catch (SecurityException e4) {
            Logging.m114e(TAG, "setRepeatingRequest: ", e4);
            return -3;
        }
    }

    private static void setUsingLibyuv(boolean z) {
        usingLibyuv = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void readImageIntoBuffer(Image image, byte[] bArr) {
        int width = image.getWidth();
        int height = image.getHeight();
        Image.Plane[] planes = image.getPlanes();
        if (usingLibyuv) {
            Image.Plane plane = planes[0];
            Image.Plane plane2 = planes[1];
            if (ConvertFrameToI420(width, height, plane.getBuffer(), plane.getRowStride(), plane2.getBuffer(), planes[2].getBuffer(), plane2.getRowStride(), plane2.getPixelStride(), bArr) != 0) {
                Logging.m110w(TAG, "readImageIntoBuffer: native convert I420 failed, using java method instead");
            } else {
                return;
            }
        }
        int i = 0;
        int i2 = 0;
        while (i < planes.length) {
            ByteBuffer buffer = planes[i].getBuffer();
            if (buffer == null) {
                Logging.m115e(TAG, "plane " + i + " buffer is null ");
                return;
            }
            int rowStride = planes[i].getRowStride();
            int pixelStride = planes[i].getPixelStride();
            int i3 = i == 0 ? width : width / 2;
            int i4 = i == 0 ? height : height / 2;
            if (pixelStride == 1 && rowStride == i3) {
                int i5 = i3 * i4;
                buffer.get(bArr, i2, i5);
                i2 += i5;
            } else {
                byte[] bArr2 = new byte[rowStride];
                int i6 = i2;
                int i7 = 0;
                while (i7 < i4 - 1) {
                    buffer.get(bArr2, 0, rowStride);
                    int i8 = i6;
                    for (int i9 = 0; i9 < i3; i9++) {
                        i8++;
                        bArr[i8] = bArr2[i9 * pixelStride];
                    }
                    i7++;
                    i6 = i8;
                }
                buffer.get(bArr2, 0, Math.min(rowStride, buffer.remaining()));
                for (int i10 = 0; i10 < i3; i10++) {
                    i6++;
                    bArr[i6] = bArr2[i10 * pixelStride];
                }
                i2 = i6;
            }
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int tryOpenCamera() {
        try {
            this.mManager.openCamera(Integer.toString(this.mId), new CrStateListener(), this.mStateHandler);
            return 0;
        } catch (CameraAccessException e) {
            Logging.m114e(TAG, "allocate: manager.openCamera: ", e);
            return -1;
        } catch (IllegalArgumentException e2) {
            Logging.m114e(TAG, "allocate: manager.openCamera: ", e2);
            return -2;
        } catch (SecurityException e3) {
            Logging.m114e(TAG, "allocate: manager.openCamera: ", e3);
            return -3;
        } catch (Exception e4) {
            Logging.m114e(TAG, "unknown error", e4);
            return -4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRegionsToCaptureRequestBuilder(CaptureRequest.Builder builder) {
        builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
        builder.set(CaptureRequest.CONTROL_AE_REGIONS, this.mAFAERegions);
        builder.set(CaptureRequest.CONTROL_AF_REGIONS, this.mAFAERegions);
        builder.set(CaptureRequest.CONTROL_AF_MODE, 1);
        builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
        builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int doStartCapture() {
        Range[] rangeArr;
        if (this.mPreviewThread == null) {
            this.mPreviewThread = new HandlerThread("CameraPreview");
            this.mPreviewThread.start();
        }
        try {
            this.mPreviewBuilder = this.mCameraDevice.createCaptureRequest(1);
            if (this.mPreviewBuilder == null) {
                Logging.m115e(TAG, "mPreviewBuilder error");
                return -4;
            }
            CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
            if (cameraCharacteristics != null && (rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES)) != null) {
                if (this.mPQFirst >= 1) {
                    Arrays.sort(rangeArr, new Comparator<Range<Integer>>() { // from class: io.agora.rtc.video.VideoCaptureCamera2.5
                        public int compare(Range<Integer> range, Range<Integer> range2) {
                            return range.getUpper().intValue() - range2.getUpper().intValue();
                        }
                    });
                    Logging.m112i(TAG, "sorted fps Ranges List:" + Arrays.toString(rangeArr));
                    int length = rangeArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        Range range = rangeArr[i];
                        if (((Integer) range.getUpper()).intValue() >= this.mCaptureFps) {
                            Logging.m112i(TAG, "set fps :" + range.toString() + " to camera2::PQ first, request:" + this.mCaptureFps);
                            this.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range);
                            break;
                        }
                        i++;
                    }
                } else {
                    Arrays.sort(rangeArr, new Comparator<Range<Integer>>() { // from class: io.agora.rtc.video.VideoCaptureCamera2.4
                        public int compare(Range<Integer> range2, Range<Integer> range3) {
                            return range2.getLower().intValue() - range3.getLower().intValue();
                        }
                    });
                    Logging.m112i(TAG, "sorted fps Ranges List:" + Arrays.toString(rangeArr));
                    int length2 = rangeArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length2) {
                            break;
                        }
                        Range range2 = rangeArr[i2];
                        if (((Integer) range2.getLower()).intValue() >= Math.max(this.mCaptureFps, 15)) {
                            Logging.m112i(TAG, "set fps :" + range2.toString() + " to camera2::fps first, request:" + this.mCaptureFps);
                            this.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range2);
                            break;
                        }
                        i2++;
                    }
                }
            }
            this.mPreviewBuilder.set(CaptureRequest.CONTROL_MODE, 1);
            this.mPreviewBuilder.set(CaptureRequest.CONTROL_AF_MODE, 3);
            this.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_MODE, 1);
            setFaceDetect(this.mPreviewBuilder, this.mFaceDetectMode);
            ArrayList arrayList = new ArrayList();
            if (this.mCaptureOutputDataType == 1 || this.mCaptureOutputDataType == 2) {
                this.mSurfaceTextureHelper = SurfaceTextureHelper.create("Camera2Tex-" + this.mId, this.mShareContext, 8);
                if (this.mSurfaceTextureHelper == null) {
                    Logging.m115e(TAG, "Failed to create SurfaceTextureHelper, force fallback to raw data type");
                    this.mCaptureOutputDataType = 0;
                } else {
                    this.mSurfaceTextureHelper.getSurfaceTexture().setDefaultBufferSize(this.mCaptureWidth, this.mCaptureHeight);
                    this.mSurfaceTextureHelper.startListening(this);
                    this.mEglContext = this.mSurfaceTextureHelper.getEglContext();
                    this.mTextureOutputSurface = new Surface(this.mSurfaceTextureHelper.getSurfaceTexture());
                    this.mPreviewBuilder.addTarget(this.mTextureOutputSurface);
                    arrayList.add(this.mTextureOutputSurface);
                    if (this.mCaptureOutputDataType == 2 && this.mTextureAndRawBufferSynchronizer == null) {
                        this.mTextureAndRawBufferSynchronizer = new VideoCapture.TextureAndRawBufferSynchronizer();
                    }
                }
            }
            if (this.mCaptureOutputDataType == 0 || this.mCaptureOutputDataType == 2) {
                this.mExpectedRawBufferSize = ((this.mCaptureWidth * this.mCaptureHeight) * ImageFormat.getBitsPerPixel(this.mCaptureFormat)) / 8;
                this.mCaptureData = new byte[this.mExpectedRawBufferSize];
                synchronized (this.mImageReaderLock) {
                    this.mImageReader = ImageReader.newInstance(this.mCaptureWidth, this.mCaptureHeight, this.mCaptureFormat, 2);
                    this.mImageReader.setOnImageAvailableListener(new ImageReaderListener(), new Handler(this.mPreviewThread.getLooper()));
                }
                Surface surface = this.mImageReader.getSurface();
                this.mPreviewBuilder.addTarget(surface);
                arrayList.add(surface);
            }
            try {
                this.mCameraDevice.createCaptureSession(arrayList, new CaptureSessionListener(), null);
                return 0;
            } catch (CameraAccessException e) {
                Logging.m114e(TAG, "createCaptureSession :", e);
                return -1;
            } catch (IllegalArgumentException e2) {
                Logging.m114e(TAG, "createCaptureSession :", e2);
                return -2;
            } catch (SecurityException e3) {
                Logging.m114e(TAG, "createCaptureSession :", e3);
                return -3;
            }
        } catch (CameraAccessException e4) {
            Logging.m114e(TAG, "createCaptureRequest: ", e4);
            return -1;
        } catch (IllegalArgumentException e5) {
            Logging.m114e(TAG, "createCaptureRequest: ", e5);
            return -2;
        } catch (SecurityException e6) {
            Logging.m114e(TAG, "createCaptureRequest ", e6);
            return -3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int doStopCapture() {
        int i;
        Logging.m112i(TAG, "doStopCapture");
        synchronized (this.mCaptureSessionLock) {
            if (this.mPreviewThread != null) {
                this.mPreviewThread.quitSafely();
                this.mPreviewThread = null;
            }
            i = -1;
            try {
                try {
                    try {
                        if (this.mCaptureSession != null) {
                            this.mCaptureSession.abortCaptures();
                            this.mCaptureSession = null;
                        }
                        i = 0;
                    } catch (IllegalStateException e) {
                        Logging.m114e(TAG, "abortCaptures: ", e);
                    }
                } catch (Exception e2) {
                    Logging.m114e(TAG, "abortCaptures: ", e2);
                }
            } catch (CameraAccessException e3) {
                Logging.m114e(TAG, "abortCaptures: ", e3);
            } catch (IllegalArgumentException e4) {
                Logging.m114e(TAG, "abortCaptures: ", e4);
            }
        }
        if (this.mImageReader != null) {
            synchronized (this.mImageReaderLock) {
                if (this.mImageReader != null) {
                    this.mImageReader.setOnImageAvailableListener(null, null);
                    this.mImageReader.close();
                    this.mImageReader = null;
                }
            }
        }
        AgoraVideoDebugger.reset();
        this.mDroppedTextureBufferCount = 0;
        if (this.mTextureAndRawBufferSynchronizer != null) {
            this.mTextureAndRawBufferSynchronizer.reset();
        }
        if (this.mSurfaceTextureHelper != null) {
            this.mSurfaceTextureHelper.stopListening();
            this.mSurfaceTextureHelper.dispose();
            this.mSurfaceTextureHelper = null;
            this.mEglContext = null;
        }
        Surface surface = this.mTextureOutputSurface;
        if (surface != null) {
            surface.release();
            this.mTextureOutputSurface = null;
        }
        CameraDevice cameraDevice = this.mCameraDevice;
        if (cameraDevice != null) {
            cameraDevice.close();
            this.mCameraDevice = null;
        }
        return i;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int UnRegisterNativeHandle() {
        this.mNativeVideoCaptureDeviceAndroid = 0L;
        return 0;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int allocate() {
        synchronized (this.mCameraStateLock) {
            if (this.mCameraState == CameraState.OPENING) {
                Logging.m115e(TAG, "allocate() invoked while Camera is busy opening/configuring");
                return -1;
            }
            CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
            if (cameraCharacteristics == null) {
                return -1;
            }
            if (VideoCapture.fetchCapability(this.mId, this.mContext, getCaptureName()) == null) {
                createCapabilities(this.mId, this.mContext);
            }
            if (this.mNativeVideoCaptureDeviceAndroid != 0) {
                this.mIsAutoFaceFocusEnabled = isAutoFaceFocusEnabled(this.mNativeVideoCaptureDeviceAndroid);
                this.faceDistaneEnabled = isFaceDetectionEnabled(this.mNativeVideoCaptureDeviceAndroid);
            }
            this.mCameraNativeOrientation = ((Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
            this.mManager = (CameraManager) this.mContext.getSystemService("camera");
            int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.STATISTICS_INFO_AVAILABLE_FACE_DETECT_MODES);
            int intValue = ((Integer) cameraCharacteristics.get(CameraCharacteristics.STATISTICS_INFO_MAX_FACE_COUNT)).intValue();
            if (iArr.length > 1 && intValue > 0) {
                this.mFaceDetectSupported = true;
                int i = 0;
                for (int i2 : iArr) {
                    i += i2;
                }
                if (i % 2 != 0) {
                    this.mFaceDetectMode = 1;
                } else {
                    this.mFaceDetectMode = 2;
                }
            }
            Logging.m112i(TAG, "allocate() face detection: " + this.mFaceDetectMode + " " + intValue + " " + this.mFaceDetectSupported);
            if (this.mCameraStateThread == null) {
                this.mCameraStateThread = new HandlerThread("CameraCallbackThread");
                this.mCameraStateThread.start();
                this.mStateHandler = new Handler(this.mCameraStateThread.getLooper());
            }
            this.mManager.registerAvailabilityCallback(this.mAvailabilityCallback, this.mStateHandler);
            return 0;
        }
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int setCaptureFormat(int i, int i2, boolean z) {
        Logging.m112i(TAG, "setCaptureFormat: " + i + " type: " + i2 + " force texture oes: " + z);
        VideoCapture.FORCE_TEXTURE_OES = z;
        this.mCaptureOutputDataType = translateToCaptureOutputDataType(i2);
        if (translateToAndroidFormat(i) == this.mCaptureFormat) {
            return 0;
        }
        Logging.m115e(TAG, "For camera2 api, only YUV_420_888 format are supported");
        return -1;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int startCapture(int i, int i2, int i3) {
        Logging.m112i(TAG, "startCapture, w=" + i + ", h=" + i2 + ", fps=" + i3);
        this.mCaptureWidth = i;
        this.mCaptureHeight = i2;
        this.mCaptureFps = i3;
        synchronized (this.mCameraStateLock) {
            while (this.mCameraState != CameraState.STARTED && this.mCameraState != CameraState.EVICTED && this.mCameraState != CameraState.STOPPED) {
                try {
                    this.mCameraStateLock.wait();
                } catch (InterruptedException e) {
                    Logging.m114e(TAG, "CaptureStartedEvent: ", e);
                }
            }
            if (this.mCameraState == CameraState.STARTED) {
                return 0;
            }
            changeCameraStateAndNotify(CameraState.OPENING);
            int tryOpenCamera = tryOpenCamera();
            if (tryOpenCamera != 0) {
                changeCameraStateAndNotify(CameraState.STOPPED);
            }
            return tryOpenCamera;
        }
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int stopCapture() {
        synchronized (this.mCameraStateLock) {
            while (this.mCameraState != CameraState.STARTED && this.mCameraState != CameraState.EVICTED && this.mCameraState != CameraState.STOPPED) {
                try {
                    this.mCameraStateLock.wait();
                } catch (InterruptedException e) {
                    Logging.m114e(TAG, "CaptureStartedEvent: ", e);
                }
            }
            if (this.mCameraState == CameraState.EVICTED) {
                this.mCameraState = CameraState.STOPPED;
            }
            if (this.mCameraState == CameraState.STOPPED) {
                return 0;
            }
            doStopCapture();
            changeCameraStateAndNotify(CameraState.STOPPED);
            return 0;
        }
    }

    @Override // io.agora.rtc.video.VideoCapture
    public boolean isTorchSupported() {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics == null) {
            Logging.m110w(TAG, "warning cameraCharacteristics is null");
            return false;
        }
        Boolean bool = (Boolean) cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // io.agora.rtc.video.VideoCapture
    public boolean isFocusSupported() {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics == null) {
            Logging.m110w(TAG, "warning cameraCharacteristics is null");
            return false;
        }
        int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
        if (iArr != null) {
            for (int i = 0; i < iArr.length; i++) {
                if (1 == i) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public boolean isExposureSupported() {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics == null) {
            Logging.m110w(TAG, "warning cameraCharacteristics is null");
            return false;
        }
        int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
        if (iArr != null) {
            for (int i = 0; i < iArr.length; i++) {
                Logging.m117d(TAG, "isExposureSupported AE mode = " + iArr[i]);
                if (1 == i) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public boolean isZoomSupported() {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics != null) {
            return ((Float) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM)).floatValue() > 1.0f;
        }
        Logging.m110w(TAG, "warning cameraCharacteristics is null");
        return false;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public boolean isAutoFaceFocusSupported() {
        if (!isFocusSupported()) {
            return false;
        }
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics != null) {
            return ((Integer) cameraCharacteristics.get(CameraCharacteristics.STATISTICS_INFO_MAX_FACE_COUNT)).intValue() > 0;
        }
        Logging.m110w(TAG, "warning cameraCharacteristics is null");
        return false;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int setZoom(float f) {
        Log.d("zoom", "setCameraZoom api2 called zoomValue =" + f);
        if (this.mPreviewBuilder == null) {
            Logging.m117d(TAG, "setZoom mPreviewBuilder is null");
            return -1;
        }
        if (this.mSensorRect == null) {
            CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
            if (cameraCharacteristics == null) {
                Logging.m110w(TAG, "warning cameraCharacteristics is null");
                return -1;
            }
            this.mSensorRect = (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
            this.mMaxZoom = ((Float) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM)).floatValue();
        }
        if (Math.abs(this.mMaxZoom - 1.0f) < 0.001f) {
            Logging.m110w(TAG, "Camera " + this.mId + " does not support camera zoom");
            return -1;
        }
        this.mCurZoomRatio = f;
        float f2 = this.mCurZoomRatio;
        if (!(f2 >= 1.0f && f2 <= this.mMaxZoom && f2 != this.mLastZoomRatio)) {
            return -2;
        }
        Rect cropRegionForZoom = cropRegionForZoom(this.mCurZoomRatio);
        if (!(this.mPreviewThread == null || this.mPreviewBuilder == null || this.mCaptureSession == null)) {
            synchronized (this.mCaptureSessionLock) {
                if (!(this.mPreviewThread == null || this.mPreviewBuilder == null || this.mCaptureSession == null)) {
                    this.mPreviewBuilder.set(CaptureRequest.SCALER_CROP_REGION, cropRegionForZoom);
                    this.mLastZoomRatio = this.mCurZoomRatio;
                    try {
                        try {
                            this.mCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), this.mCaptureCallback, new Handler(this.mPreviewThread.getLooper()));
                        } catch (IllegalStateException e) {
                            e.printStackTrace();
                            return -4;
                        }
                    } catch (CameraAccessException e2) {
                        e2.printStackTrace();
                        return -3;
                    }
                }
            }
        }
        return 0;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public float getMaxZoom() {
        if (this.mMaxZoom <= 0.0f) {
            CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
            if (cameraCharacteristics == null) {
                Logging.m110w(TAG, "warning cameraCharacteristics is null");
                return -1.0f;
            }
            this.mMaxZoom = ((Float) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM)).floatValue();
        }
        return this.mMaxZoom;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int setTorchMode(boolean z) {
        Log.d("flash", "setFlashMode isTorchOn " + z);
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics == null) {
            Logging.m110w(TAG, "warning cameraCharacteristics is null");
            return -1;
        } else if (this.mPreviewBuilder == null) {
            return -1;
        } else {
            Boolean bool = (Boolean) cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
            if (!(bool == null ? false : bool.booleanValue())) {
                Logging.m110w(TAG, "flash is not supported");
            } else if (!(this.mPreviewThread == null || this.mPreviewBuilder == null || this.mCaptureSession == null)) {
                synchronized (this.mCaptureSessionLock) {
                    if (!(this.mPreviewThread == null || this.mPreviewBuilder == null || this.mCaptureSession == null)) {
                        Handler handler = new Handler(this.mPreviewThread.getLooper());
                        if (z) {
                            this.mPreviewBuilder.set(CaptureRequest.FLASH_MODE, 2);
                        } else {
                            this.mPreviewBuilder.set(CaptureRequest.FLASH_MODE, 0);
                        }
                        try {
                            this.mCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), null, handler);
                            return 0;
                        } catch (CameraAccessException e) {
                            e.printStackTrace();
                        } catch (IllegalStateException e2) {
                            e2.printStackTrace();
                        }
                    }
                }
            }
            return -1;
        }
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int setFocus(float f, float f2, boolean z) {
        Rect rect;
        int i;
        int i2;
        int i3;
        int i4;
        if (f < 0.0f || f > 1.0f || f2 < 0.0f || f2 > 1.0f) {
            Logging.m115e(TAG, "set focus unreasonable inputs");
            return -1;
        }
        CaptureRequest.Builder builder = this.mPreviewBuilder;
        if (builder == null) {
            Logging.m117d(TAG, "setFocus mPreviewBuilder is null");
            return -1;
        }
        double d = f;
        double d2 = f2;
        if (builder == null || (rect = (Rect) builder.get(CaptureRequest.SCALER_CROP_REGION)) == null) {
            return -1;
        }
        int width = rect.width();
        int height = rect.height();
        Log.d("test", "crop width = " + width + " crop height = " + height + " capture width = " + this.mCaptureWidth + " capture height = " + this.mCaptureHeight);
        int i5 = this.mCaptureHeight;
        int i6 = width * i5;
        int i7 = this.mCaptureWidth;
        if (i6 > height * i7) {
            i2 = (int) (((width - i4) / 2.0f) + (d * ((i7 * height) / i5)));
            i = (int) (d2 * height);
        } else {
            i2 = (int) (d * width);
            i = (int) (((height - i3) / 2.0f) + (d2 * ((i5 * width) / i7)));
        }
        Rect rect2 = new Rect();
        double d3 = i2;
        double d4 = width * 0.05d;
        rect2.left = clamp((int) (d3 - d4), 0, width);
        rect2.right = clamp((int) (d3 + d4), 0, width);
        double d5 = i;
        double d6 = 0.05d * height;
        rect2.top = clamp((int) (d5 - d6), 0, height);
        rect2.bottom = clamp((int) (d5 + d6), 0, height);
        this.mPreviewBuilder.set(CaptureRequest.CONTROL_AF_REGIONS, new MeteringRectangle[]{new MeteringRectangle(rect2, AidConstants.EVENT_REQUEST_STARTED)});
        this.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_REGIONS, new MeteringRectangle[]{new MeteringRectangle(rect2, AidConstants.EVENT_REQUEST_STARTED)});
        this.mPreviewBuilder.set(CaptureRequest.CONTROL_AF_MODE, 1);
        this.mPreviewBuilder.set(CaptureRequest.CONTROL_AF_TRIGGER, 1);
        this.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
        if (this.mPreviewThread == null || this.mCaptureSession == null) {
            return 0;
        }
        synchronized (this.mCaptureSessionLock) {
            if (!(this.mPreviewThread == null || this.mCaptureSession == null)) {
                try {
                    this.mCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), this.mAfCaptureCallback, new Handler(this.mPreviewThread.getLooper()));
                } catch (CameraAccessException e) {
                    e.printStackTrace();
                    return -1;
                } catch (IllegalStateException e2) {
                    e2.printStackTrace();
                    return -1;
                }
            }
        }
        if (this.mNativeVideoCaptureDeviceAndroid == 0) {
            return 0;
        }
        NotifyCameraFocusAreaChanged(f, f2, 0.0f, 0.0f, this.mNativeVideoCaptureDeviceAndroid);
        return 0;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int setExposure(float f, float f2, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        Logging.m117d(TAG, "setExposure called camera api2");
        if (f < 0.0f || f > 1.0f || f2 < 0.0f || f2 > 1.0f) {
            Logging.m115e(TAG, "set exposure unreasonable inputs");
            return -1;
        }
        CaptureRequest.Builder builder = this.mPreviewBuilder;
        if (builder == null) {
            Logging.m117d(TAG, "setExposure mPreviewBuilder is null");
            return -1;
        }
        double d = f;
        double d2 = f2;
        Rect rect = (Rect) builder.get(CaptureRequest.SCALER_CROP_REGION);
        if (rect == null) {
            return -1;
        }
        int width = rect.width();
        int height = rect.height();
        Logging.m117d(TAG, "crop width = " + width + " crop height = " + height + " capture width = " + this.mCaptureWidth + " capture height = " + this.mCaptureHeight);
        int i5 = this.mCaptureHeight;
        int i6 = width * i5;
        int i7 = this.mCaptureWidth;
        if (i6 > height * i7) {
            i2 = (int) (((width - i4) / 2.0f) + (d * ((i7 * height) / i5)));
            i = (int) (d2 * height);
        } else {
            i2 = (int) (d * width);
            i = (int) (((height - i3) / 2.0f) + (d2 * ((i5 * width) / i7)));
        }
        Rect rect2 = new Rect();
        double d3 = i2;
        double d4 = width * 0.05d;
        rect2.left = clamp((int) (d3 - d4), 0, width);
        rect2.right = clamp((int) (d3 + d4), 0, width);
        double d5 = i;
        double d6 = 0.05d * height;
        rect2.top = clamp((int) (d5 - d6), 0, height);
        rect2.bottom = clamp((int) (d5 + d6), 0, height);
        this.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_REGIONS, new MeteringRectangle[]{new MeteringRectangle(rect2, AidConstants.EVENT_REQUEST_STARTED)});
        this.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
        if (this.mCaptureSession != null) {
            synchronized (this.mCaptureSessionLock) {
                if (this.mCaptureSession != null) {
                    try {
                        try {
                            this.mCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), null, null);
                        } catch (IllegalStateException e) {
                            e.printStackTrace();
                            return -1;
                        }
                    } catch (CameraAccessException e2) {
                        e2.printStackTrace();
                        return -1;
                    }
                }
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
        Object obj;
        boolean z2 = this.mIsAutoFaceFocusEnabled != z;
        this.mIsAutoFaceFocusEnabled = z;
        if (!this.mFaceDetectSupported || !z2) {
            Logging.m110w(TAG, "face detect no change");
        } else if (!(this.mPreviewThread == null || this.mPreviewBuilder == null || (obj = this.mCaptureSessionLock) == null)) {
            synchronized (obj) {
                if (!(this.mPreviewThread == null || this.mPreviewBuilder == null || this.mCaptureSession == null)) {
                    Handler handler = new Handler(this.mPreviewThread.getLooper());
                    if (this.mIsAutoFaceFocusEnabled) {
                        this.mPreviewBuilder.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, Integer.valueOf(this.mFaceDetectMode));
                    } else if (this.faceDistaneEnabled) {
                        Logging.m110w(TAG, "face detect did not turn off due to faceDistance on");
                        return 0;
                    } else {
                        this.mPreviewBuilder.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, 0);
                    }
                    try {
                        this.mCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), this.mCaptureCallback, handler);
                        return 0;
                    } catch (CameraAccessException e) {
                        e.printStackTrace();
                    } catch (IllegalStateException e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }
        return 0;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int setFaceDetection(boolean z) {
        boolean z2 = this.faceDistaneEnabled != z;
        this.faceDistaneEnabled = z;
        if (!this.mFaceDetectSupported || !z2) {
            Logging.m110w(TAG, "face detect no change");
        } else if (!(this.mPreviewThread == null || this.mPreviewBuilder == null || this.mCaptureSession == null)) {
            synchronized (this.mCaptureSessionLock) {
                if (!(this.mPreviewThread == null || this.mPreviewBuilder == null || this.mCaptureSession == null)) {
                    Handler handler = new Handler(this.mPreviewThread.getLooper());
                    if (this.faceDistaneEnabled) {
                        this.mPreviewBuilder.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, Integer.valueOf(this.mFaceDetectMode));
                    } else if (this.mIsAutoFaceFocusEnabled) {
                        Logging.m110w(TAG, "face detect did not turn off due to autoFocus on");
                        return 0;
                    } else {
                        this.mPreviewBuilder.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, 0);
                    }
                    try {
                        this.mCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), this.mCaptureCallback, handler);
                        return 0;
                    } catch (CameraAccessException e) {
                        e.printStackTrace();
                    } catch (IllegalStateException e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }
        return 0;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public void deallocate() {
        CameraManager cameraManager = this.mManager;
        if (cameraManager != null) {
            cameraManager.unregisterAvailabilityCallback(this.mAvailabilityCallback);
            HandlerThread handlerThread = this.mCameraStateThread;
            if (handlerThread != null) {
                handlerThread.quitSafely();
                this.mCameraStateThread = null;
                this.mStateHandler = null;
            }
        }
    }

    private void setFaceDetect(CaptureRequest.Builder builder, int i) {
        if (!this.mFaceDetectSupported) {
            return;
        }
        if (this.mIsAutoFaceFocusEnabled || this.faceDistaneEnabled) {
            builder.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, Integer.valueOf(i));
        }
    }

    public static int createCapabilities(int i, Context context) {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(context, i);
        if (cameraCharacteristics == null) {
            return -1;
        }
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null) {
            Logging.m115e(TAG, "Failed to create capabilities");
            return -1;
        }
        try {
            Logging.m112i(TAG, "dump configuration map:" + streamConfigurationMap.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(streamConfigurationMap.getOutputSizes(35)));
        if ("SM-G9300".equals(Build.MODEL)) {
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((Size) arrayList.get(i2)).getHeight() >= 720) {
                    arrayList2.add(arrayList.get(i2));
                }
            }
            arrayList = arrayList2;
        }
        String str = "\"id\":" + i + ",";
        String str2 = "";
        String valueOf = String.valueOf(15);
        Range[] rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        if (rangeArr != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Range range : rangeArr) {
                arrayList3.add(range.getUpper());
            }
            StringBuilder sb = new StringBuilder();
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                sb.append(((Integer) it2.next()) + ",");
            }
            if (arrayList3.size() > 0) {
                sb.deleteCharAt(sb.length() - 1);
            }
            valueOf = sb.toString();
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            int width = ((Size) arrayList.get(i3)).getWidth();
            int height = ((Size) arrayList.get(i3)).getHeight();
            if (width >= 240 && height >= 240 && (width >= 320 || height >= 320)) {
                String str3 = "{\"w\":" + width + ",\"h\":" + height + "}";
                str2 = !str2.isEmpty() ? str2 + "," + str3 : str3;
            }
        }
        cacheCapability(i, context, "{" + str + "\"resolution\":[" + str2 + "],\"format\":[" + ("" + translateToEngineFormat(35)) + "],\"fps\":[" + valueOf + "]}", getCaptureName());
        return 0;
    }

    private Rect cropRegionForZoom(float f) {
        int width = this.mSensorRect.width() / 2;
        int height = this.mSensorRect.height() / 2;
        int width2 = (int) ((this.mSensorRect.width() * 0.5f) / f);
        int height2 = (int) ((this.mSensorRect.height() * 0.5f) / f);
        return new Rect(width - width2, height - height2, width + width2, height + height2);
    }

    private static int clamp(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i3, i));
    }

    private boolean isMeteringAreaAFSupported() {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics != null) {
            return ((Integer) cameraCharacteristics.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF)).intValue() >= 1;
        }
        Logging.m110w(TAG, "warning cameraCharacteristics is null");
        return false;
    }

    @Override // io.agora.rtc.p468gl.SurfaceTextureHelper.OnTextureFrameAvailableListener
    public void onTextureFrameAvailable(int i, float[] fArr, long j) {
        int frameOrientation = getFrameOrientation();
        if (this.mIsCameraFacingFront) {
            fArr = RendererCommon.multiplyMatrices(fArr, RendererCommon.horizontalFlipMatrix());
        }
        VideoFrame.TextureBuffer createTextureBuffer = this.mSurfaceTextureHelper.createTextureBuffer(this.mCaptureWidth, this.mCaptureHeight, RendererCommon.convertMatrixToAndroidGraphicsMatrix(RendererCommon.rotateTextureMatrix(fArr, 360 - frameOrientation)));
        onTextureBufferAvailable(createTextureBuffer, frameOrientation, j);
        createTextureBuffer.release();
    }

    private int getFrameOrientation() {
        int checkOrientation = checkOrientation();
        if (!this.mIsCameraFacingFront) {
            checkOrientation = 360 - checkOrientation;
        }
        return (getSensorOrientation(this.mId, this.mContext) + checkOrientation) % SpatialRelationUtil.A_CIRCLE_DEGREE;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int setAntiBandingMode(int i) {
        this.mAntiBandingMode = toCamera2ABMode(i);
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics == null) {
            return -1;
        }
        int i2 = this.mAntiBandingMode;
        int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_ANTIBANDING_MODES);
        if (iArr.length > 0) {
            for (int i3 : iArr) {
                if (i3 == i2) {
                    if (!(this.mPreviewThread == null || this.mPreviewBuilder == null || this.mCaptureSession == null)) {
                        synchronized (this.mCaptureSessionLock) {
                            if (!(this.mPreviewThread == null || this.mPreviewBuilder == null || this.mCaptureSession == null)) {
                                Handler handler = new Handler(this.mPreviewThread.getLooper());
                                this.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_ANTIBANDING_MODE, Integer.valueOf(i2));
                                try {
                                    try {
                                        this.mCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), this.mCaptureCallback, handler);
                                        return 0;
                                    } catch (CameraAccessException e) {
                                        e.printStackTrace();
                                    }
                                } catch (IllegalStateException e2) {
                                    e2.printStackTrace();
                                }
                            }
                        }
                    }
                    Logging.m112i(TAG, "AgoraVideo set anti-banding = " + i2);
                    return 0;
                }
            }
        }
        Logging.m112i(TAG, "not supported anti-banding = " + i2);
        return -1;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int setExposureCompensation(int i) {
        setExposureCompensation_l(i);
        return 0;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int setNoiseReductionMode(int i) {
        this.mNoiseReductionMode = toCamera2NoiseMode(i);
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics == null) {
            return -1;
        }
        if (!(!isSupported(this.mNoiseReductionMode, (int[]) cameraCharacteristics.get(CameraCharacteristics.NOISE_REDUCTION_AVAILABLE_NOISE_REDUCTION_MODES)) || this.mPreviewThread == null || this.mPreviewBuilder == null || this.mCaptureSession == null)) {
            synchronized (this.mCaptureSessionLock) {
                if (!(this.mPreviewThread == null || this.mPreviewBuilder == null || this.mCaptureSession == null)) {
                    Handler handler = new Handler(this.mPreviewThread.getLooper());
                    this.mPreviewBuilder.set(CaptureRequest.NOISE_REDUCTION_MODE, Integer.valueOf(this.mNoiseReductionMode));
                    try {
                        Logging.m112i(TAG, "setNoiseReductionMode = " + i);
                        this.mCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), this.mCaptureCallback, handler);
                        return 0;
                    } catch (CameraAccessException e) {
                        e.printStackTrace();
                    } catch (IllegalStateException e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }
        Logging.m115e(TAG, "not supported NoiseReductionMode = " + i);
        return -1;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int setEdgeEnhanceMode(int i) {
        this.mEdgeEnhanceMode = toCamera2EdgeEnhanceMode(i);
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics == null) {
            return -1;
        }
        if (!(!isSupported(this.mEdgeEnhanceMode, (int[]) cameraCharacteristics.get(CameraCharacteristics.EDGE_AVAILABLE_EDGE_MODES)) || this.mPreviewThread == null || this.mPreviewBuilder == null || this.mCaptureSession == null)) {
            synchronized (this.mCaptureSessionLock) {
                if (!(this.mPreviewThread == null || this.mPreviewBuilder == null || this.mCaptureSession == null)) {
                    Handler handler = new Handler(this.mPreviewThread.getLooper());
                    this.mPreviewBuilder.set(CaptureRequest.EDGE_MODE, Integer.valueOf(this.mEdgeEnhanceMode));
                    try {
                        Logging.m112i(TAG, "setEdgeEnhanceMode = " + i);
                        this.mCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), this.mCaptureCallback, handler);
                        return 0;
                    } catch (CameraAccessException e) {
                        e.printStackTrace();
                    } catch (IllegalStateException e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }
        Logging.m115e(TAG, "not supported EdgeEnhance Mode = " + i);
        return -1;
    }

    @Override // io.agora.rtc.video.VideoCapture
    public int setVideoStabilityMode(int i) {
        this.mVideoStabilityMode = toCamera2VideoStabilityMode(i);
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics == null) {
            return -1;
        }
        if (!(!isSupported(this.mVideoStabilityMode, (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES)) || this.mPreviewThread == null || this.mPreviewBuilder == null || this.mCaptureSession == null)) {
            synchronized (this.mCaptureSessionLock) {
                if (!(this.mPreviewThread == null || this.mPreviewBuilder == null || this.mCaptureSession == null)) {
                    Handler handler = new Handler(this.mPreviewThread.getLooper());
                    this.mPreviewBuilder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, Integer.valueOf(this.mVideoStabilityMode));
                    try {
                        Logging.m112i(TAG, "setVideoStabilityMode = " + i);
                        this.mCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), this.mCaptureCallback, handler);
                        return 0;
                    } catch (CameraAccessException e) {
                        e.printStackTrace();
                    } catch (IllegalStateException e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }
        Logging.m115e(TAG, "not supported VideoStability Mode = " + i);
        return -1;
    }

    private void setExposureCompensation_l(int i) {
        Logging.m112i(TAG, "setExposureCompensation:" + i);
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics != null) {
            Rational rational = (Rational) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_STEP);
            Range range = (Range) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
            int intValue = ((Integer) range.getUpper()).intValue();
            int intValue2 = ((Integer) range.getLower()).intValue();
            Logging.m112i(TAG, "compensation step=" + rational + ", min=" + intValue2 + ", max=" + intValue);
            if (i > intValue) {
                i = intValue;
            }
            if (i < intValue2) {
                i = intValue2;
            }
            if (this.mPreviewThread != null && this.mPreviewBuilder != null && this.mCaptureSession != null) {
                synchronized (this.mCameraStateLock) {
                    if (!(this.mPreviewThread == null || this.mPreviewBuilder == null || this.mCaptureSession == null)) {
                        Handler handler = new Handler(this.mPreviewThread.getLooper());
                        int intValue3 = ((Integer) this.mPreviewBuilder.get(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION)).intValue();
                        Logging.m112i(TAG, "bf cur index=" + intValue3);
                        this.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(i));
                        try {
                            this.mCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), this.mCaptureCallback, handler);
                            int intValue4 = ((Integer) this.mPreviewBuilder.get(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION)).intValue();
                            Logging.m112i(TAG, "af cur index=" + intValue4 + ", ev=" + ((intValue4 * rational.getNumerator()) / rational.getDenominator()));
                        } catch (CameraAccessException e) {
                            e.printStackTrace();
                        } catch (IllegalStateException e2) {
                            e2.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    private static boolean isSupported(int i, int[] iArr) {
        if (iArr == null) {
            return false;
        }
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }
}
