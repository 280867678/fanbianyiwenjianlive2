package p114io.agora.rtc.video;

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
import android.util.Size;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import p114io.agora.rtc.internal.Logging;

@TargetApi(21)
/* renamed from: io.agora.rtc.video.VideoCaptureCamera2 */
public class VideoCaptureCamera2 extends VideoCapture {
    private static final boolean DEBUG = false;
    private static final int DEFAULT_MATCH_FPS = 15;
    private static final float DEFAULT_VALUE = -1.0f;
    private static final String TAG = "CAMERA2";
    private static final MeteringRectangle[] ZERO_WEIGHT_3A_REGION = {new MeteringRectangle(0, 0, 0, 0, 0)};
    private static final float ZOOM_UNSUPPORTED_DEFAULT_VALUE = 1.0f;
    private static final double kNanoSecondsToFps = 1.0E-9d;
    private int[] distanceArray = null;
    private boolean faceDistaneEnabled = false;
    private MeteringRectangle[] mAFAERegions = ZERO_WEIGHT_3A_REGION;
    private CameraCaptureSession.CaptureCallback mAfCaptureCallback = new CameraCaptureSession.CaptureCallback() {
        /* class p114io.agora.rtc.video.VideoCaptureCamera2.C49443 */

        private void process(CaptureResult captureResult) {
            Integer num = (Integer) captureResult.get(CaptureResult.CONTROL_AF_STATE);
            if (num != null) {
                if (4 == num.intValue() || 5 == num.intValue()) {
                    VideoCaptureCamera2.this.mPreviewBuilder.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
                    VideoCaptureCamera2.this.startNormalPreview();
                }
            }
        }

        public void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
            process(captureResult);
        }

        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            process(totalCaptureResult);
        }
    };
    public CameraManager.AvailabilityCallback mAvailabilityCallback = new CameraManager.AvailabilityCallback() {
        /* class p114io.agora.rtc.video.VideoCaptureCamera2.C49421 */

        public synchronized void onCameraAvailable(String str) {
            super.onCameraAvailable(str);
            if (VideoCaptureCamera2.this.mCameraState == CameraState.EVICTED) {
                if (VideoCaptureCamera2.this.tryOpenCamera() != 0) {
                    Logging.m3300e(VideoCaptureCamera2.TAG, "start capture failed");
                } else if (VideoCaptureCamera2.this.mNativeVideoCaptureDeviceAndroid != 0) {
                    VideoCaptureCamera2.this.onCameraError(VideoCaptureCamera2.this.mNativeVideoCaptureDeviceAndroid, "no error");
                }
            }
        }

        public synchronized void onCameraUnavailable(String str) {
            super.onCameraUnavailable(str);
            Logging.m3300e(VideoCaptureCamera2.TAG, "Camera " + str + " unavailable");
        }
    };
    private CameraDevice mCameraDevice = null;
    private CameraState mCameraState = CameraState.STOPPED;
    private final Object mCameraStateLock = new Object();
    private HandlerThread mCameraStateThread = null;
    private final CameraCaptureSession.CaptureCallback mCaptureCallback = new CameraCaptureSession.CaptureCallback() {
        /* class p114io.agora.rtc.video.VideoCaptureCamera2.C49432 */
        private long mLastFocusedTs;

        public void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
        }

        private void notifyCameraFocusAreaChanged(Rect rect, Rect rect2) {
            Rect sensorToNormalizedPreview = CoordinatesTransform.sensorToNormalizedPreview(rect2, VideoCaptureCamera2.this.mCaptureWidth, VideoCaptureCamera2.this.mCaptureHeight, rect);
            Logging.m3298d(VideoCaptureCamera2.TAG, "face bound = " + rect2.toString());
            Logging.m3298d(VideoCaptureCamera2.TAG, "rect (-1000, 1000) = " + sensorToNormalizedPreview.toString());
            boolean z = true;
            if (VideoCaptureCamera2.this.mId != 1) {
                z = false;
            }
            RectF normalizedFaceRect = CoordinatesTransform.normalizedFaceRect(sensorToNormalizedPreview, 0, z);
            Logging.m3298d(VideoCaptureCamera2.TAG, "preview size width = " + VideoCaptureCamera2.this.mCaptureWidth + " height = " + VideoCaptureCamera2.this.mCaptureHeight);
            Logging.m3298d(VideoCaptureCamera2.TAG, "auto face focus left =" + normalizedFaceRect.left + " top = " + normalizedFaceRect.top + " right = " + normalizedFaceRect.right + " bottom = " + normalizedFaceRect.bottom + "isMirror =" + z);
            float f = normalizedFaceRect.left;
            float f2 = normalizedFaceRect.top;
            float width = normalizedFaceRect.width();
            float height = normalizedFaceRect.height();
            VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
            long j = videoCaptureCamera2.mNativeVideoCaptureDeviceAndroid;
            if (j != 0) {
                videoCaptureCamera2.NotifyCameraFocusAreaChanged(f, f2, width, height, j);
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
                Logging.m3298d(VideoCaptureCamera2.TAG, "before notify face");
                VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
                videoCaptureCamera2.NotifyFaceDetection(videoCaptureCamera2.mCaptureWidth, VideoCaptureCamera2.this.mCaptureHeight, VideoCaptureCamera2.this.rectArray, (long) length, VideoCaptureCamera2.this.mNativeVideoCaptureDeviceAndroid);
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
                VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
                videoCaptureCamera2.mAFAERegions = new MeteringRectangle[]{new MeteringRectangle(faceArr[0].getBounds(), 1000)};
                VideoCaptureCamera2 videoCaptureCamera22 = VideoCaptureCamera2.this;
                videoCaptureCamera22.addRegionsToCaptureRequestBuilder(videoCaptureCamera22.mPreviewBuilder);
                if (VideoCaptureCamera2.this.mCameraState == CameraState.STARTED) {
                    try {
                        Rect rect = (Rect) captureResult.get(CaptureResult.SCALER_CROP_REGION);
                        Logging.m3298d(VideoCaptureCamera2.TAG, "cropRegion = " + rect.toString());
                        Logging.m3298d(VideoCaptureCamera2.TAG, "capture size wxh = " + VideoCaptureCamera2.this.mCaptureWidth + " x " + VideoCaptureCamera2.this.mCaptureHeight);
                        notifyCameraFocusAreaChanged(rect, faceArr[0].getBounds());
                        VideoCaptureCamera2.this.mCaptureSession.capture(VideoCaptureCamera2.this.mPreviewBuilder.build(), VideoCaptureCamera2.this.mCaptureCallback, null);
                        VideoCaptureCamera2.this.createCaptureRequest();
                        this.mLastFocusedTs = System.currentTimeMillis();
                    } catch (Exception e) {
                        Logging.m3300e(VideoCaptureCamera2.TAG, "capture: " + e);
                    }
                }
            }
        }

        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            if (VideoCaptureCamera2.this.mIsAutoFaceFocusEnabled && VideoCaptureCamera2.this.isAutoFaceFocusSupported()) {
                process(totalCaptureResult);
            }
            if (VideoCaptureCamera2.this.faceDistaneEnabled) {
                notifyFaceDetection((Rect) totalCaptureResult.get(CaptureResult.SCALER_CROP_REGION), (Face[]) totalCaptureResult.get(CaptureResult.STATISTICS_FACES));
            }
        }
    };
    private byte[] mCaptureData;
    private int mCaptureFormat = 35;
    private int mCaptureFps = -1;
    private int mCaptureHeight = -1;
    private CameraCaptureSession mCaptureSession = null;
    private int mCaptureWidth = -1;
    private float mCurZoomRatio = ZOOM_UNSUPPORTED_DEFAULT_VALUE;
    private int mExpectedFrameSize = 0;
    private int mFaceDetectMode;
    private boolean mFaceDetectSupported;
    private ImageReader mImageReader = null;
    private boolean mIsAutoFaceFocusEnabled = false;
    private float mLastZoomRatio = DEFAULT_VALUE;
    private CameraManager mManager = null;
    private float mMaxZoom = DEFAULT_VALUE;
    private CaptureRequest.Builder mPreviewBuilder = null;
    private HandlerThread mPreviewThread = null;
    private Rect mSensorRect = null;
    private Handler mStateHandler = null;
    private RectF[] rectArray = null;

    /* access modifiers changed from: private */
    /* renamed from: io.agora.rtc.video.VideoCaptureCamera2$CameraState */
    public enum CameraState {
        OPENING,
        STARTED,
        EVICTED,
        STOPPED
    }

    static String getCaptureName() {
        return "camera2";
    }

    private static CameraCharacteristics getCameraCharacteristics(Context context, int i) {
        if (i == 0 || i == 1 || i == 2) {
            try {
                return ((CameraManager) context.getSystemService("camera")).getCameraCharacteristics(Integer.toString(i));
            } catch (CameraAccessException e) {
                Logging.m3303i(TAG, "getNumberOfCameras: getCameraIdList(): " + e);
                return null;
            } catch (Exception e2) {
                Logging.m3303i(TAG, "getNumberOfCameras: got exception: " + e2);
                return null;
            }
        } else {
            Logging.m3303i(TAG, "getCameraCharacteristics error,  camera id: " + i);
            return null;
        }
    }

    static boolean isLegacyDevice(Context context, int i) {
        try {
            CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(context, i);
            if (cameraCharacteristics == null || ((Integer) cameraCharacteristics.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL)).intValue() == 2) {
                return true;
            }
            return false;
        } catch (Throwable unused) {
            Logging.m3305w(TAG, "this is a legacy camera device");
            return true;
        }
    }

    static int getNumberOfCameras(Context context) {
        try {
            int length = ((CameraManager) context.getSystemService("camera")).getCameraIdList().length;
            Logging.m3303i(TAG, "VideoCaptureCamera2 listCount:" + length);
            return length;
        } catch (Exception e) {
            Logging.m3301e(TAG, "getNumberOfCameras: getCameraIdList(): ", e);
            return 0;
        }
    }

    static String getName(int i, Context context) {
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

    static int getSensorOrientation(int i, Context context) {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(context, i);
        if (cameraCharacteristics == null) {
            return -1;
        }
        return ((Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
    }

    VideoCaptureCamera2(Context context, int i, long j, int i2) {
        super(context, i, j, i2);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void startNormalPreview() {
        this.mPreviewBuilder.set(CaptureRequest.CONTROL_AF_MODE, 3);
        this.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_MODE, 1);
        try {
            this.mCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), this.mCaptureCallback, new Handler(this.mPreviewThread.getLooper()));
        } catch (CameraAccessException e) {
            Logging.m3300e(TAG, "setRepeatingRequest failed, error message : " + e.getMessage());
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: io.agora.rtc.video.VideoCaptureCamera2$CrStateListener */
    public class CrStateListener extends CameraDevice.StateCallback {
        private CrStateListener() {
        }

        public void onOpened(CameraDevice cameraDevice) {
            VideoCaptureCamera2.this.mCameraDevice = cameraDevice;
            if (VideoCaptureCamera2.this.doStartCapture() < 0) {
                VideoCaptureCamera2.this.doStopCapture();
                if (VideoCaptureCamera2.this.mCameraState != CameraState.EVICTED) {
                    VideoCaptureCamera2.this.changeCameraStateAndNotify(CameraState.STOPPED);
                }
                Logging.m3300e(VideoCaptureCamera2.TAG, "Camera startCapture failed!!");
                VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
                long j = videoCaptureCamera2.mNativeVideoCaptureDeviceAndroid;
                if (j != 0) {
                    videoCaptureCamera2.onCameraError(j, "Error configuring camera");
                }
            }
        }

        public void onDisconnected(CameraDevice cameraDevice) {
            if (VideoCaptureCamera2.this.mCameraState != CameraState.STOPPED) {
                Logging.m3305w(VideoCaptureCamera2.TAG, "camera client is evicted by other application");
                VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
                long j = videoCaptureCamera2.mNativeVideoCaptureDeviceAndroid;
                if (j != 0) {
                    videoCaptureCamera2.onCameraError(j, "Camera device evicted by other application");
                }
                Logging.m3303i(VideoCaptureCamera2.TAG, "Camera device enter state: EVICTED");
                if (VideoCaptureCamera2.this.mCameraDevice != null) {
                    VideoCaptureCamera2.this.mCameraDevice.close();
                    VideoCaptureCamera2.this.mCameraDevice = null;
                }
                VideoCaptureCamera2.this.changeCameraStateAndNotify(CameraState.EVICTED);
            }
        }

        public void onError(CameraDevice cameraDevice, int i) {
            if (VideoCaptureCamera2.this.mCameraState != CameraState.EVICTED) {
                if (VideoCaptureCamera2.this.mCameraDevice != null) {
                    VideoCaptureCamera2.this.mCameraDevice.close();
                    VideoCaptureCamera2.this.mCameraDevice = null;
                }
                VideoCaptureCamera2.this.changeCameraStateAndNotify(CameraState.STOPPED);
                Logging.m3300e(VideoCaptureCamera2.TAG, "CameraDevice Error :" + Integer.toString(i));
                VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
                long j = videoCaptureCamera2.mNativeVideoCaptureDeviceAndroid;
                if (j != 0) {
                    videoCaptureCamera2.onCameraError(j, "Camera device error" + Integer.toString(i));
                }
            }
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: io.agora.rtc.video.VideoCaptureCamera2$CaptureSessionListener */
    public class CaptureSessionListener extends CameraCaptureSession.StateCallback {
        private CaptureSessionListener() {
        }

        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            VideoCaptureCamera2.this.mCaptureSession = cameraCaptureSession;
            if (VideoCaptureCamera2.this.createCaptureRequest() != 0) {
                VideoCaptureCamera2.this.changeCameraStateAndNotify(CameraState.STOPPED);
                VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
                long j = videoCaptureCamera2.mNativeVideoCaptureDeviceAndroid;
                if (j != 0) {
                    videoCaptureCamera2.onCameraError(j, "Fail to setup capture session");
                    return;
                }
                return;
            }
            VideoCaptureCamera2.this.changeCameraStateAndNotify(CameraState.STARTED);
        }

        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
            Logging.m3300e(VideoCaptureCamera2.TAG, "onConfigureFailed");
            if (VideoCaptureCamera2.this.mCameraState != CameraState.EVICTED) {
                VideoCaptureCamera2.this.changeCameraStateAndNotify(CameraState.STOPPED);
            }
            VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
            long j = videoCaptureCamera2.mNativeVideoCaptureDeviceAndroid;
            if (j != 0) {
                videoCaptureCamera2.onCameraError(j, "Camera session configuration error");
            }
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void changeCameraStateAndNotify(CameraState cameraState) {
        synchronized (this.mCameraStateLock) {
            this.mCameraState = cameraState;
            this.mCameraStateLock.notifyAll();
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: io.agora.rtc.video.VideoCaptureCamera2$ImageReaderListener */
    public class ImageReaderListener implements ImageReader.OnImageAvailableListener {
        private ImageReaderListener() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:12:0x001d, code lost:
            if (r0 == null) goto L_?;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x001f, code lost:
            r0.close();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x007a, code lost:
            if (r0 == null) goto L_?;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x007c, code lost:
            r0.close();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:33:0x00e7, code lost:
            if (r0 == null) goto L_?;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:34:0x00e9, code lost:
            r0.close();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:50:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:51:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:52:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:53:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:54:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:55:?, code lost:
            return;
         */
        public void onImageAvailable(ImageReader imageReader) {
            Image image = null;
            try {
                synchronized (VideoCaptureCamera2.this.mCameraStateLock) {
                    if (VideoCaptureCamera2.this.mCameraState == CameraState.STARTED) {
                        if (imageReader != null) {
                            Image acquireLatestImage = imageReader.acquireLatestImage();
                            if (acquireLatestImage != null) {
                                if (acquireLatestImage.getFormat() != 35 || acquireLatestImage.getPlanes().length != 3) {
                                    Logging.m3300e(VideoCaptureCamera2.TAG, "Unexpected image format: " + acquireLatestImage.getFormat() + "or #planes:" + acquireLatestImage.getPlanes().length);
                                } else if (imageReader.getWidth() == acquireLatestImage.getWidth() && imageReader.getHeight() == acquireLatestImage.getHeight()) {
                                    VideoCaptureCamera2.readImageIntoBuffer(acquireLatestImage, VideoCaptureCamera2.this.mCaptureData);
                                    if (VideoCaptureCamera2.this.mNativeVideoCaptureDeviceAndroid != 0) {
                                        VideoCaptureCamera2.this.ProvideCameraFrame(VideoCaptureCamera2.this.mCaptureData, VideoCaptureCamera2.this.mExpectedFrameSize, VideoCaptureCamera2.this.mNativeVideoCaptureDeviceAndroid);
                                    } else {
                                        Logging.m3305w(VideoCaptureCamera2.TAG, "warning mNativeVideoCaptureDeviceAndroid = 0, error");
                                    }
                                } else {
                                    throw new IllegalStateException("ImageReader size " + imageReader.getWidth() + "x" + imageReader.getHeight() + " did not match Image size: " + acquireLatestImage.getWidth() + "x" + acquireLatestImage.getHeight());
                                }
                            }
                        }
                    }
                }
            } catch (IllegalStateException e) {
                Logging.m3301e(VideoCaptureCamera2.TAG, "acquireLastest Image():", e);
                if (0 != 0) {
                    image.close();
                }
            } catch (Throwable th) {
                if (0 != 0) {
                    image.close();
                }
                throw th;
            }
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private int createCaptureRequest() {
        try {
            this.mCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), this.mCaptureCallback, null);
            return 0;
        } catch (CameraAccessException e) {
            Logging.m3301e(TAG, "setRepeatingRequest: ", e);
            return -1;
        } catch (IllegalArgumentException e2) {
            Logging.m3301e(TAG, "setRepeatingRequest: ", e2);
            return -2;
        } catch (SecurityException e3) {
            Logging.m3301e(TAG, "setRepeatingRequest: ", e3);
            return -3;
        } catch (IllegalStateException e4) {
            Logging.m3300e(TAG, "capture:" + e4);
            return -4;
        }
    }

    /* access modifiers changed from: private */
    public static void readImageIntoBuffer(Image image, byte[] bArr) {
        int i;
        int i2;
        int width = image.getWidth();
        int height = image.getHeight();
        Image.Plane[] planes = image.getPlanes();
        int i3 = 0;
        for (int i4 = 0; i4 < planes.length; i4++) {
            ByteBuffer buffer = planes[i4].getBuffer();
            if (buffer == null) {
                Logging.m3300e(TAG, "plane " + i4 + " buffer is null ");
                return;
            }
            int rowStride = planes[i4].getRowStride();
            int pixelStride = planes[i4].getPixelStride();
            if (i4 == 0) {
                i = width;
            } else {
                i = width / 2;
            }
            if (i4 == 0) {
                i2 = height;
            } else {
                i2 = height / 2;
            }
            if (pixelStride == 1 && rowStride == i) {
                int i5 = i * i2;
                buffer.get(bArr, i3, i5);
                i3 += i5;
            } else {
                byte[] bArr2 = new byte[rowStride];
                int i6 = i3;
                int i7 = 0;
                while (i7 < i2 - 1) {
                    buffer.get(bArr2, 0, rowStride);
                    int i8 = i6;
                    int i9 = 0;
                    while (i9 < i) {
                        bArr[i8] = bArr2[i9 * pixelStride];
                        i9++;
                        i8++;
                    }
                    i7++;
                    i6 = i8;
                }
                buffer.get(bArr2, 0, Math.min(rowStride, buffer.remaining()));
                int i10 = 0;
                while (i10 < i) {
                    bArr[i6] = bArr2[i10 * pixelStride];
                    i10++;
                    i6++;
                }
                i3 = i6;
            }
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private int tryOpenCamera() {
        try {
            this.mManager.openCamera(Integer.toString(this.mId), new CrStateListener(), this.mStateHandler);
            return 0;
        } catch (CameraAccessException e) {
            Logging.m3301e(TAG, "allocate: manager.openCamera: ", e);
            return -1;
        } catch (IllegalArgumentException e2) {
            Logging.m3301e(TAG, "allocate: manager.openCamera: ", e2);
            return -2;
        } catch (SecurityException e3) {
            Logging.m3301e(TAG, "allocate: manager.openCamera: ", e3);
            return -3;
        } catch (Exception e4) {
            Logging.m3301e(TAG, "unknown error", e4);
            return -4;
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void addRegionsToCaptureRequestBuilder(CaptureRequest.Builder builder) {
        builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
        builder.set(CaptureRequest.CONTROL_AE_REGIONS, this.mAFAERegions);
        builder.set(CaptureRequest.CONTROL_AF_REGIONS, this.mAFAERegions);
        builder.set(CaptureRequest.CONTROL_AF_MODE, 1);
        builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
        builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 1);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private int doStartCapture() {
        Range[] rangeArr;
        this.mExpectedFrameSize = ((this.mCaptureWidth * this.mCaptureHeight) * ImageFormat.getBitsPerPixel(this.mCaptureFormat)) / 8;
        this.mCaptureData = new byte[this.mExpectedFrameSize];
        this.mImageReader = ImageReader.newInstance(this.mCaptureWidth, this.mCaptureHeight, this.mCaptureFormat, 2);
        if (this.mPreviewThread == null) {
            this.mPreviewThread = new HandlerThread("CameraPreview");
            this.mPreviewThread.start();
        }
        this.mImageReader.setOnImageAvailableListener(new ImageReaderListener(), new Handler(this.mPreviewThread.getLooper()));
        try {
            this.mPreviewBuilder = this.mCameraDevice.createCaptureRequest(1);
            if (this.mPreviewBuilder == null) {
                Logging.m3300e(TAG, "mPreviewBuilder error");
                return -4;
            }
            CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
            if (cameraCharacteristics != null && (rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES)) != null) {
                if (this.mPQFirst >= 1) {
                    Arrays.sort(rangeArr, new Comparator<Range<Integer>>() {
                        /* class p114io.agora.rtc.video.VideoCaptureCamera2.C49465 */

                        public int compare(Range<Integer> range, Range<Integer> range2) {
                            return range.getUpper().intValue() - range2.getUpper().intValue();
                        }
                    });
                    Logging.m3303i(TAG, "sorted fps Ranges List:" + Arrays.toString(rangeArr));
                    int length = rangeArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        Range range = rangeArr[i];
                        if (((Integer) range.getUpper()).intValue() >= this.mCaptureFps) {
                            Logging.m3303i(TAG, "set fps :" + range.toString() + " to camera2::PQ first, request:" + this.mCaptureFps);
                            this.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range);
                            break;
                        }
                        i++;
                    }
                } else {
                    Arrays.sort(rangeArr, new Comparator<Range<Integer>>() {
                        /* class p114io.agora.rtc.video.VideoCaptureCamera2.C49454 */

                        public int compare(Range<Integer> range, Range<Integer> range2) {
                            return range.getLower().intValue() - range2.getLower().intValue();
                        }
                    });
                    Logging.m3303i(TAG, "sorted fps Ranges List:" + Arrays.toString(rangeArr));
                    int length2 = rangeArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length2) {
                            break;
                        }
                        Range range2 = rangeArr[i2];
                        if (((Integer) range2.getLower()).intValue() >= Math.max(this.mCaptureFps, 15)) {
                            Logging.m3303i(TAG, "set fps :" + range2.toString() + " to camera2::fps first, request:" + this.mCaptureFps);
                            this.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range2);
                            break;
                        }
                        i2++;
                    }
                }
            }
            this.mPreviewBuilder.addTarget(this.mImageReader.getSurface());
            this.mPreviewBuilder.set(CaptureRequest.CONTROL_MODE, 1);
            this.mPreviewBuilder.set(CaptureRequest.CONTROL_AF_MODE, 3);
            this.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_MODE, 1);
            setFaceDetect(this.mPreviewBuilder, this.mFaceDetectMode);
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(this.mImageReader.getSurface());
            try {
                this.mCameraDevice.createCaptureSession(arrayList, new CaptureSessionListener(), null);
                return 0;
            } catch (CameraAccessException e) {
                Logging.m3301e(TAG, "createCaptureSession :", e);
                return -1;
            } catch (IllegalArgumentException e2) {
                Logging.m3301e(TAG, "createCaptureSession :", e2);
                return -2;
            } catch (SecurityException e3) {
                Logging.m3301e(TAG, "createCaptureSession :", e3);
                return -3;
            }
        } catch (CameraAccessException e4) {
            Logging.m3301e(TAG, "createCaptureRequest: ", e4);
            return -1;
        } catch (IllegalArgumentException e5) {
            Logging.m3301e(TAG, "createCaptureRequest: ", e5);
            return -2;
        } catch (SecurityException e6) {
            Logging.m3301e(TAG, "createCaptureRequest ", e6);
            return -3;
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private int doStopCapture() {
        HandlerThread handlerThread = this.mPreviewThread;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.mPreviewThread = null;
        }
        CameraCaptureSession cameraCaptureSession = this.mCaptureSession;
        if (cameraCaptureSession != null) {
            try {
                cameraCaptureSession.abortCaptures();
                this.mCaptureSession = null;
            } catch (CameraAccessException e) {
                Logging.m3301e(TAG, "abortCaptures: ", e);
                return -1;
            } catch (IllegalStateException e2) {
                Logging.m3301e(TAG, "abortCaptures: ", e2);
                return -1;
            }
        }
        ImageReader imageReader = this.mImageReader;
        if (imageReader != null) {
            imageReader.setOnImageAvailableListener(null, null);
            this.mImageReader.close();
            this.mImageReader = null;
        }
        CameraDevice cameraDevice = this.mCameraDevice;
        if (cameraDevice == null) {
            return 0;
        }
        cameraDevice.close();
        this.mCameraDevice = null;
        return 0;
    }

    @Override // p114io.agora.rtc.video.VideoCapture
    public int UnRegisterNativeHandle() {
        this.mNativeVideoCaptureDeviceAndroid = 0;
        return 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001c, code lost:
        if (r0 != null) goto L_0x001f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001e, code lost:
        return -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002b, code lost:
        if (p114io.agora.rtc.video.VideoCapture.fetchCapability(r8.mId, r8.mContext, getCaptureName()) != null) goto L_0x0034;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002d, code lost:
        createCapabilities(r8.mId, r8.mContext);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0034, code lost:
        r1 = r8.mNativeVideoCaptureDeviceAndroid;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x003a, code lost:
        if (r1 == 0) goto L_0x004a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003c, code lost:
        r8.mIsAutoFaceFocusEnabled = isAutoFaceFocusEnabled(r1);
        r8.faceDistaneEnabled = isFaceDetectionEnabled(r8.mNativeVideoCaptureDeviceAndroid);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x004a, code lost:
        r8.mCameraNativeOrientation = ((java.lang.Integer) r0.get(android.hardware.camera2.CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
        r8.mManager = (android.hardware.camera2.CameraManager) r8.mContext.getSystemService("camera");
        r1 = (int[]) r0.get(android.hardware.camera2.CameraCharacteristics.STATISTICS_INFO_AVAILABLE_FACE_DETECT_MODES);
        r0 = ((java.lang.Integer) r0.get(android.hardware.camera2.CameraCharacteristics.STATISTICS_INFO_MAX_FACE_COUNT)).intValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x007b, code lost:
        if (r1.length <= 1) goto L_0x0095;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x007d, code lost:
        if (r0 <= 0) goto L_0x0095;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x007f, code lost:
        r8.mFaceDetectSupported = true;
        r2 = r1.length;
        r5 = 0;
        r6 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0084, code lost:
        if (r5 >= r2) goto L_0x008c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0086, code lost:
        r6 = r6 + r1[r5];
        r5 = r5 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x008e, code lost:
        if ((r6 % 2) == 0) goto L_0x0093;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0090, code lost:
        r8.mFaceDetectMode = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0093, code lost:
        r8.mFaceDetectMode = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0095, code lost:
        p114io.agora.rtc.internal.Logging.m3303i(p114io.agora.rtc.video.VideoCaptureCamera2.TAG, "allocate() face detection: " + r8.mFaceDetectMode + com.slzhibo.library.utils.ConstantUtils.PLACEHOLDER_STR_ONE + r0 + com.slzhibo.library.utils.ConstantUtils.PLACEHOLDER_STR_ONE + r8.mFaceDetectSupported);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00c1, code lost:
        if (r8.mCameraStateThread != null) goto L_0x00de;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00c3, code lost:
        r8.mCameraStateThread = new android.os.HandlerThread("CameraCallbackThread");
        r8.mCameraStateThread.start();
        r8.mStateHandler = new android.os.Handler(r8.mCameraStateThread.getLooper());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00de, code lost:
        r8.mManager.registerAvailabilityCallback(r8.mAvailabilityCallback, r8.mStateHandler);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00e7, code lost:
        return 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0014, code lost:
        r0 = getCameraCharacteristics(r8.mContext, r8.mId);
     */
    @Override // p114io.agora.rtc.video.VideoCapture
    public int allocate() {
        synchronized (this.mCameraStateLock) {
            if (this.mCameraState == CameraState.OPENING) {
                Logging.m3300e(TAG, "allocate() invoked while Camera is busy opening/configuring");
                return -1;
            }
        }
    }

    @Override // p114io.agora.rtc.video.VideoCapture
    public int setCaptureFormat(int i) {
        if (VideoCapture.translateToAndroidFormat(i) == this.mCaptureFormat) {
            return 0;
        }
        Logging.m3300e(TAG, "For camera2 api, only YUV_420_888 format are supported");
        return -1;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x005a, code lost:
        changeCameraStateAndNotify(p114io.agora.rtc.video.VideoCaptureCamera2.CameraState.OPENING);
        r3 = tryOpenCamera();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0063, code lost:
        if (r3 == 0) goto L_0x006a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0065, code lost:
        changeCameraStateAndNotify(p114io.agora.rtc.video.VideoCaptureCamera2.CameraState.STOPPED);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x006a, code lost:
        return r3;
     */
    @Override // p114io.agora.rtc.video.VideoCapture
    public int startCapture(int i, int i2, int i3) {
        Logging.m3298d(TAG, "startCapture, w=" + i + ", h=" + i2 + ", fps=" + i3);
        this.mCaptureWidth = i;
        this.mCaptureHeight = i2;
        this.mCaptureFps = i3;
        synchronized (this.mCameraStateLock) {
            while (this.mCameraState != CameraState.STARTED && this.mCameraState != CameraState.EVICTED && this.mCameraState != CameraState.STOPPED) {
                try {
                    this.mCameraStateLock.wait();
                } catch (InterruptedException e) {
                    Logging.m3301e(TAG, "CaptureStartedEvent: ", e);
                }
            }
            if (this.mCameraState == CameraState.STARTED) {
                return 0;
            }
        }
    }

    @Override // p114io.agora.rtc.video.VideoCapture
    public int stopCapture() {
        synchronized (this.mCameraStateLock) {
            while (this.mCameraState != CameraState.STARTED && this.mCameraState != CameraState.EVICTED && this.mCameraState != CameraState.STOPPED) {
                try {
                    this.mCameraStateLock.wait();
                } catch (InterruptedException e) {
                    Logging.m3301e(TAG, "CaptureStartedEvent: ", e);
                }
            }
            if (this.mCameraState == CameraState.EVICTED) {
                this.mCameraState = CameraState.STOPPED;
            }
            if (this.mCameraState == CameraState.STOPPED) {
                return 0;
            }
            doStopCapture();
            this.mCameraState = CameraState.STOPPED;
            this.mCameraStateLock.notifyAll();
            return 0;
        }
    }

    @Override // p114io.agora.rtc.video.VideoCapture
    public boolean isTorchSupported() {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics == null) {
            Logging.m3305w(TAG, "warning cameraCharacteristics is null");
            return false;
        }
        Boolean bool = (Boolean) cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // p114io.agora.rtc.video.VideoCapture
    public boolean isFocusSupported() {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics == null) {
            Logging.m3305w(TAG, "warning cameraCharacteristics is null");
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

    @Override // p114io.agora.rtc.video.VideoCapture
    public boolean isExposureSupported() {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics == null) {
            Logging.m3305w(TAG, "warning cameraCharacteristics is null");
            return false;
        }
        int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
        if (iArr != null) {
            for (int i = 0; i < iArr.length; i++) {
                Logging.m3298d(TAG, "isExposureSupported AE mode = " + iArr[i]);
                if (1 == i) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p114io.agora.rtc.video.VideoCapture
    public boolean isZoomSupported() {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics == null) {
            Logging.m3305w(TAG, "warning cameraCharacteristics is null");
            return false;
        } else if (((Float) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM)).floatValue() > ZOOM_UNSUPPORTED_DEFAULT_VALUE) {
            return true;
        } else {
            return false;
        }
    }

    @Override // p114io.agora.rtc.video.VideoCapture
    public boolean isAutoFaceFocusSupported() {
        if (!isFocusSupported()) {
            return false;
        }
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics == null) {
            Logging.m3305w(TAG, "warning cameraCharacteristics is null");
            return false;
        } else if (((Integer) cameraCharacteristics.get(CameraCharacteristics.STATISTICS_INFO_MAX_FACE_COUNT)).intValue() > 0) {
            return true;
        } else {
            return false;
        }
    }

    @Override // p114io.agora.rtc.video.VideoCapture
    public int setZoom(float f) {
        Log.d("zoom", "setCameraZoom api2 called zoomValue =" + f);
        if (this.mPreviewBuilder == null) {
            Logging.m3298d(TAG, "setZoom mPreviewBuilder is null");
            return -1;
        }
        if (this.mSensorRect == null) {
            CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
            if (cameraCharacteristics == null) {
                Logging.m3305w(TAG, "warning cameraCharacteristics is null");
                return -1;
            }
            this.mSensorRect = (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
            this.mMaxZoom = ((Float) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM)).floatValue();
        }
        if (Math.abs(this.mMaxZoom - ZOOM_UNSUPPORTED_DEFAULT_VALUE) < 0.001f) {
            Logging.m3305w(TAG, "Camera " + this.mId + " does not support camera zoom");
            return -1;
        }
        this.mCurZoomRatio = f;
        float f2 = this.mCurZoomRatio;
        if (!(f2 >= ZOOM_UNSUPPORTED_DEFAULT_VALUE && f2 <= this.mMaxZoom && f2 != this.mLastZoomRatio)) {
            return -2;
        }
        this.mPreviewBuilder.set(CaptureRequest.SCALER_CROP_REGION, cropRegionForZoom(this.mCurZoomRatio));
        this.mLastZoomRatio = this.mCurZoomRatio;
        HandlerThread handlerThread = this.mPreviewThread;
        if (handlerThread != null) {
            Handler handler = new Handler(handlerThread.getLooper());
            CameraCaptureSession cameraCaptureSession = this.mCaptureSession;
            if (cameraCaptureSession != null) {
                try {
                    cameraCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), this.mCaptureCallback, handler);
                } catch (CameraAccessException e) {
                    e.printStackTrace();
                    return -3;
                } catch (IllegalStateException e2) {
                    e2.printStackTrace();
                    return -4;
                }
            }
        }
        return 0;
    }

    @Override // p114io.agora.rtc.video.VideoCapture
    public float getMaxZoom() {
        if (this.mMaxZoom <= 0.0f) {
            CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
            if (cameraCharacteristics == null) {
                Logging.m3305w(TAG, "warning cameraCharacteristics is null");
                return DEFAULT_VALUE;
            }
            this.mMaxZoom = ((Float) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM)).floatValue();
        }
        return this.mMaxZoom;
    }

    @Override // p114io.agora.rtc.video.VideoCapture
    public int setTorchMode(boolean z) {
        boolean z2;
        Log.d("flash", "setFlashMode isTorchOn " + z);
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics == null) {
            Logging.m3305w(TAG, "warning cameraCharacteristics is null");
            return -1;
        }
        Boolean bool = (Boolean) cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
        if (bool == null) {
            z2 = false;
        } else {
            z2 = bool.booleanValue();
        }
        if (z2) {
            HandlerThread handlerThread = this.mPreviewThread;
            if (!(handlerThread == null || this.mPreviewBuilder == null)) {
                Handler handler = new Handler(handlerThread.getLooper());
                if (z) {
                    this.mPreviewBuilder.set(CaptureRequest.FLASH_MODE, 2);
                } else {
                    this.mPreviewBuilder.set(CaptureRequest.FLASH_MODE, 0);
                }
                CameraCaptureSession cameraCaptureSession = this.mCaptureSession;
                if (cameraCaptureSession != null) {
                    try {
                        cameraCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), null, handler);
                        return 0;
                    } catch (CameraAccessException e) {
                        e.printStackTrace();
                    } catch (IllegalStateException e2) {
                        e2.printStackTrace();
                    }
                }
            }
        } else {
            Logging.m3305w(TAG, "flash is not supported");
        }
        return -1;
    }

    @Override // p114io.agora.rtc.video.VideoCapture
    public int setFocus(float f, float f2, boolean z) {
        int i;
        int i2;
        if (f < 0.0f || f > ZOOM_UNSUPPORTED_DEFAULT_VALUE || f2 < 0.0f || f2 > ZOOM_UNSUPPORTED_DEFAULT_VALUE) {
            Logging.m3300e(TAG, "set focus unreasonable inputs");
            return -1;
        }
        CaptureRequest.Builder builder = this.mPreviewBuilder;
        if (builder == null) {
            Logging.m3298d(TAG, "setFocus mPreviewBuilder is null");
            return -1;
        }
        double d = (double) f;
        double d2 = (double) f2;
        Rect rect = (Rect) builder.get(CaptureRequest.SCALER_CROP_REGION);
        if (rect == null) {
            return -1;
        }
        int width = rect.width();
        int height = rect.height();
        Log.d("test", "crop width = " + width + " crop height = " + height + " capture width = " + this.mCaptureWidth + " capture height = " + this.mCaptureHeight);
        int i3 = this.mCaptureHeight;
        int i4 = width * i3;
        int i5 = this.mCaptureWidth;
        if (i4 > height * i5) {
            int i6 = (i5 * height) / i3;
            i2 = (int) (((double) (((float) (width - i6)) / 2.0f)) + (d * ((double) i6)));
            i = (int) (d2 * ((double) height));
        } else {
            int i7 = (i3 * width) / i5;
            i2 = (int) (d * ((double) width));
            i = (int) (((double) (((float) (height - i7)) / 2.0f)) + (d2 * ((double) i7)));
        }
        Rect rect2 = new Rect();
        double d3 = (double) i2;
        double d4 = ((double) width) * 0.05d;
        rect2.left = clamp((int) (d3 - d4), 0, width);
        rect2.right = clamp((int) (d3 + d4), 0, width);
        double d5 = (double) i;
        double d6 = 0.05d * ((double) height);
        rect2.top = clamp((int) (d5 - d6), 0, height);
        rect2.bottom = clamp((int) (d5 + d6), 0, height);
        this.mPreviewBuilder.set(CaptureRequest.CONTROL_AF_REGIONS, new MeteringRectangle[]{new MeteringRectangle(rect2, 1000)});
        this.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_REGIONS, new MeteringRectangle[]{new MeteringRectangle(rect2, 1000)});
        this.mPreviewBuilder.set(CaptureRequest.CONTROL_AF_MODE, 1);
        this.mPreviewBuilder.set(CaptureRequest.CONTROL_AF_TRIGGER, 1);
        this.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
        HandlerThread handlerThread = this.mPreviewThread;
        if (handlerThread != null) {
            Handler handler = new Handler(handlerThread.getLooper());
            CameraCaptureSession cameraCaptureSession = this.mCaptureSession;
            if (cameraCaptureSession != null) {
                try {
                    cameraCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), this.mAfCaptureCallback, handler);
                } catch (CameraAccessException e) {
                    e.printStackTrace();
                    return -1;
                } catch (IllegalStateException e2) {
                    e2.printStackTrace();
                    return -1;
                }
            }
            long j = this.mNativeVideoCaptureDeviceAndroid;
            if (j != 0) {
                NotifyCameraFocusAreaChanged(f, f2, 0.0f, 0.0f, j);
            }
        }
        return 0;
    }

    @Override // p114io.agora.rtc.video.VideoCapture
    public int setExposure(float f, float f2, boolean z) {
        int i;
        int i2;
        Logging.m3298d(TAG, "setExposure called camera api2");
        if (f < 0.0f || f > ZOOM_UNSUPPORTED_DEFAULT_VALUE || f2 < 0.0f || f2 > ZOOM_UNSUPPORTED_DEFAULT_VALUE) {
            Logging.m3300e(TAG, "set exposure unreasonable inputs");
            return -1;
        }
        CaptureRequest.Builder builder = this.mPreviewBuilder;
        if (builder == null) {
            Logging.m3298d(TAG, "setExposure mPreviewBuilder is null");
            return -1;
        }
        double d = (double) f;
        double d2 = (double) f2;
        Rect rect = (Rect) builder.get(CaptureRequest.SCALER_CROP_REGION);
        if (rect == null) {
            return -1;
        }
        int width = rect.width();
        int height = rect.height();
        Logging.m3298d(TAG, "crop width = " + width + " crop height = " + height + " capture width = " + this.mCaptureWidth + " capture height = " + this.mCaptureHeight);
        int i3 = this.mCaptureHeight;
        int i4 = width * i3;
        int i5 = this.mCaptureWidth;
        if (i4 > height * i5) {
            int i6 = (i5 * height) / i3;
            i2 = (int) (((double) (((float) (width - i6)) / 2.0f)) + (d * ((double) i6)));
            i = (int) (d2 * ((double) height));
        } else {
            int i7 = (i3 * width) / i5;
            int i8 = (int) (d * ((double) width));
            i = (int) (((double) (((float) (height - i7)) / 2.0f)) + (d2 * ((double) i7)));
            i2 = i8;
        }
        Rect rect2 = new Rect();
        double d3 = (double) i2;
        double d4 = ((double) width) * 0.05d;
        rect2.left = clamp((int) (d3 - d4), 0, width);
        rect2.right = clamp((int) (d3 + d4), 0, width);
        double d5 = (double) i;
        double d6 = ((double) height) * 0.05d;
        rect2.top = clamp((int) (d5 - d6), 0, height);
        rect2.bottom = clamp((int) (d5 + d6), 0, height);
        this.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_REGIONS, new MeteringRectangle[]{new MeteringRectangle(rect2, 1000)});
        this.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
        CameraCaptureSession cameraCaptureSession = this.mCaptureSession;
        if (cameraCaptureSession != null) {
            try {
                cameraCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), null, null);
            } catch (CameraAccessException e) {
                e.printStackTrace();
                return -1;
            } catch (IllegalStateException e2) {
                e2.printStackTrace();
                return -1;
            }
        }
        long j = this.mNativeVideoCaptureDeviceAndroid;
        if (j != 0) {
            NotifyCameraExposureAreaChanged(f, f2, 0.0f, 0.0f, j);
        }
        return 0;
    }

    @Override // p114io.agora.rtc.video.VideoCapture
    public int setAutoFaceFocus(boolean z) {
        boolean z2 = this.mIsAutoFaceFocusEnabled != z;
        this.mIsAutoFaceFocusEnabled = z;
        if (!this.mFaceDetectSupported || !z2) {
            Logging.m3305w(TAG, "face detect no change");
        } else {
            HandlerThread handlerThread = this.mPreviewThread;
            if (!(handlerThread == null || this.mPreviewBuilder == null)) {
                Handler handler = new Handler(handlerThread.getLooper());
                if (this.mIsAutoFaceFocusEnabled) {
                    this.mPreviewBuilder.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, Integer.valueOf(this.mFaceDetectMode));
                } else if (this.faceDistaneEnabled) {
                    Logging.m3305w(TAG, "face detect did not turn off due to faceDistance on");
                    return 0;
                } else {
                    this.mPreviewBuilder.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, 0);
                }
                CameraCaptureSession cameraCaptureSession = this.mCaptureSession;
                if (cameraCaptureSession != null) {
                    try {
                        cameraCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), this.mCaptureCallback, handler);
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

    @Override // p114io.agora.rtc.video.VideoCapture
    public int setFaceDetection(boolean z) {
        boolean z2 = this.faceDistaneEnabled != z;
        this.faceDistaneEnabled = z;
        if (!this.mFaceDetectSupported || !z2) {
            Logging.m3305w(TAG, "face detect no change");
        } else {
            HandlerThread handlerThread = this.mPreviewThread;
            if (!(handlerThread == null || this.mPreviewBuilder == null)) {
                Handler handler = new Handler(handlerThread.getLooper());
                if (this.faceDistaneEnabled) {
                    this.mPreviewBuilder.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, Integer.valueOf(this.mFaceDetectMode));
                } else if (this.mIsAutoFaceFocusEnabled) {
                    Logging.m3305w(TAG, "face detect did not turn off due to autoFocus on");
                    return 0;
                } else {
                    this.mPreviewBuilder.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, 0);
                }
                CameraCaptureSession cameraCaptureSession = this.mCaptureSession;
                if (cameraCaptureSession != null) {
                    try {
                        cameraCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), this.mCaptureCallback, handler);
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

    @Override // p114io.agora.rtc.video.VideoCapture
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
            Logging.m3300e(TAG, "Failed to create capabilities");
            return -1;
        }
        try {
            Logging.m3303i(TAG, "dump configuration map:" + streamConfigurationMap.toString());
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
        String valueOf = String.valueOf(15);
        Range[] rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        if (rangeArr != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Range range : rangeArr) {
                arrayList3.add(range.getUpper());
            }
            StringBuilder sb = new StringBuilder();
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                sb.append(((Integer) it.next()) + ",");
            }
            if (arrayList3.size() > 0) {
                sb.deleteCharAt(sb.length() - 1);
            }
            valueOf = sb.toString();
        }
        String str2 = "";
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            int width = ((Size) arrayList.get(i3)).getWidth();
            int height = ((Size) arrayList.get(i3)).getHeight();
            if (width >= 240 && height >= 240 && (width >= 320 || height >= 320)) {
                String str3 = "{\"w\":" + width + ",\"h\":" + height + "}";
                str2 = !str2.isEmpty() ? str2 + "," + str3 : str3;
            }
        }
        VideoCapture.cacheCapability(i, context, "{" + str + "\"resolution\":" + "[" + str2 + "]," + "\"format\":" + "[" + ("" + VideoCapture.translateToEngineFormat(35)) + "]," + "\"fps\":" + "[" + valueOf + "]}", getCaptureName());
        return 0;
    }

    private Rect cropRegionForZoom(float f) {
        int width = this.mSensorRect.width() / 2;
        int height = this.mSensorRect.height() / 2;
        int width2 = (int) ((((float) this.mSensorRect.width()) * 0.5f) / f);
        int height2 = (int) ((((float) this.mSensorRect.height()) * 0.5f) / f);
        return new Rect(width - width2, height - height2, width + width2, height + height2);
    }

    private static int clamp(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i3, i));
    }

    private boolean isMeteringAreaAFSupported() {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics == null) {
            Logging.m3305w(TAG, "warning cameraCharacteristics is null");
            return false;
        } else if (((Integer) cameraCharacteristics.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF)).intValue() >= 1) {
            return true;
        } else {
            return false;
        }
    }
}
