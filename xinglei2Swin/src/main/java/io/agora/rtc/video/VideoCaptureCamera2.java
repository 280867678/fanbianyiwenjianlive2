package io.agora.rtc.video;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.ImageFormat;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCaptureSession.CaptureCallback;
import android.hardware.camera2.CameraCaptureSession.StateCallback;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CameraManager.AvailabilityCallback;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureRequest.Builder;
import android.hardware.camera2.CaptureRequest.Key;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.Face;
import android.hardware.camera2.params.MeteringRectangle;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.Image.Plane;
import android.media.ImageReader;
import android.media.ImageReader.OnImageAvailableListener;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.util.Range;
import android.util.Size;
import com.alipay.sdk.util.i;
import io.agora.rtc.internal.Logging;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

@TargetApi(21)
public class VideoCaptureCamera2 extends VideoCapture {
    private static final boolean DEBUG = false;
    private static final int DEFAULT_MATCH_FPS = 15;
    private static final float DEFAULT_VALUE = -1.0f;
    private static final String TAG = "CAMERA2";
    private static final MeteringRectangle[] ZERO_WEIGHT_3A_REGION = new MeteringRectangle[]{new MeteringRectangle(0, 0, 0, 0, 0)};
    private static final float ZOOM_UNSUPPORTED_DEFAULT_VALUE = 1.0f;
    private static final double kNanoSecondsToFps = 1.0E-9d;
    private int[] distanceArray = null;
    private boolean faceDistaneEnabled = false;
    private MeteringRectangle[] mAFAERegions = ZERO_WEIGHT_3A_REGION;
    private CaptureCallback mAfCaptureCallback = new CaptureCallback() {
        private void process(CaptureResult captureResult) {
            Integer num = (Integer) captureResult.get(CaptureResult.CONTROL_AF_STATE);
            if (num != null) {
                if (4 == num.intValue() || 5 == num.intValue()) {
                    VideoCaptureCamera2.this.mPreviewBuilder.set(CaptureRequest.CONTROL_AF_TRIGGER, Integer.valueOf(2));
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
    public AvailabilityCallback mAvailabilityCallback = new AvailabilityCallback() {
        public synchronized void onCameraAvailable(String str) {
            super.onCameraAvailable(str);
            if (VideoCaptureCamera2.this.mCameraState == CameraState.EVICTED) {
                if (VideoCaptureCamera2.this.tryOpenCamera() != null) {
                    Logging.e(VideoCaptureCamera2.TAG, "start capture failed");
                } else if (VideoCaptureCamera2.this.mNativeVideoCaptureDeviceAndroid != 0) {
                    VideoCaptureCamera2.this.onCameraError(VideoCaptureCamera2.this.mNativeVideoCaptureDeviceAndroid, "no error");
                }
            }
        }

        public synchronized void onCameraUnavailable(String str) {
            super.onCameraUnavailable(str);
            String str2 = VideoCaptureCamera2.TAG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Camera ");
            stringBuilder.append(str);
            stringBuilder.append(" unavailable");
            Logging.e(str2, stringBuilder.toString());
        }
    };
    private CameraDevice mCameraDevice = null;
    private CameraState mCameraState = CameraState.STOPPED;
    private final Object mCameraStateLock = new Object();
    private HandlerThread mCameraStateThread = null;
    private final CaptureCallback mCaptureCallback = new CaptureCallback() {
        private long mLastFocusedTs;

        public void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
        }

        private void notifyCameraFocusAreaChanged(Rect rect, Rect rect2) {
            rect = CoordinatesTransform.sensorToNormalizedPreview(rect2, VideoCaptureCamera2.this.mCaptureWidth, VideoCaptureCamera2.this.mCaptureHeight, rect);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("face bound = ");
            stringBuilder.append(rect2.toString());
            rect2 = stringBuilder.toString();
            String str = VideoCaptureCamera2.TAG;
            Logging.d(str, rect2);
            rect2 = new StringBuilder();
            rect2.append("rect (-1000, 1000) = ");
            rect2.append(rect.toString());
            Logging.d(str, rect2.toString());
            boolean z = true;
            if (VideoCaptureCamera2.this.mId != 1) {
                z = false;
            }
            rect = CoordinatesTransform.normalizedFaceRect(rect, 0, z);
            rect2 = new StringBuilder();
            rect2.append("preview size width = ");
            rect2.append(VideoCaptureCamera2.this.mCaptureWidth);
            rect2.append(" height = ");
            rect2.append(VideoCaptureCamera2.this.mCaptureHeight);
            Logging.d(str, rect2.toString());
            rect2 = new StringBuilder();
            rect2.append("auto face focus left =");
            rect2.append(rect.left);
            rect2.append(" top = ");
            rect2.append(rect.top);
            rect2.append(" right = ");
            rect2.append(rect.right);
            rect2.append(" bottom = ");
            rect2.append(rect.bottom);
            rect2.append("isMirror =");
            rect2.append(z);
            Logging.d(str, rect2.toString());
            float f = rect.left;
            float f2 = rect.top;
            float width = rect.width();
            float height = rect.height();
            VideoCapture videoCapture = VideoCaptureCamera2.this;
            long j = videoCapture.mNativeVideoCaptureDeviceAndroid;
            if (j != null) {
                videoCapture.NotifyCameraFocusAreaChanged(f, f2, width, height, j);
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
                Logging.d(VideoCaptureCamera2.TAG, "before notify face");
                VideoCapture videoCapture = VideoCaptureCamera2.this;
                videoCapture.NotifyFaceDetection(videoCapture.mCaptureWidth, VideoCaptureCamera2.this.mCaptureHeight, VideoCaptureCamera2.this.rectArray, (long) length, VideoCaptureCamera2.this.mNativeVideoCaptureDeviceAndroid);
            }
        }

        private void process(CaptureResult captureResult) {
            String str = VideoCaptureCamera2.TAG;
            Face[] faceArr = (Face[]) captureResult.get(CaptureResult.STATISTICS_FACES);
            if (faceArr == null || faceArr.length <= 0) {
                VideoCaptureCamera2.this.mAFAERegions = VideoCaptureCamera2.ZERO_WEIGHT_3A_REGION;
            } else if (System.currentTimeMillis() - this.mLastFocusedTs < 3000) {
                if (faceArr[0].getScore() > 20) {
                    notifyCameraFocusAreaChanged((Rect) captureResult.get(CaptureResult.SCALER_CROP_REGION), faceArr[0].getBounds());
                }
            } else if (faceArr[0].getScore() > 50) {
                VideoCaptureCamera2.this.mAFAERegions = new MeteringRectangle[]{new MeteringRectangle(faceArr[0].getBounds(), 1000)};
                VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
                videoCaptureCamera2.addRegionsToCaptureRequestBuilder(videoCaptureCamera2.mPreviewBuilder);
                if (VideoCaptureCamera2.this.mCameraState == CameraState.STARTED) {
                    try {
                        Rect rect = (Rect) captureResult.get(CaptureResult.SCALER_CROP_REGION);
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("cropRegion = ");
                        stringBuilder.append(rect.toString());
                        Logging.d(str, stringBuilder.toString());
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("capture size wxh = ");
                        stringBuilder.append(VideoCaptureCamera2.this.mCaptureWidth);
                        stringBuilder.append(" x ");
                        stringBuilder.append(VideoCaptureCamera2.this.mCaptureHeight);
                        Logging.d(str, stringBuilder.toString());
                        notifyCameraFocusAreaChanged(rect, faceArr[0].getBounds());
                        VideoCaptureCamera2.this.mCaptureSession.capture(VideoCaptureCamera2.this.mPreviewBuilder.build(), VideoCaptureCamera2.this.mCaptureCallback, null);
                        VideoCaptureCamera2.this.createCaptureRequest();
                        this.mLastFocusedTs = System.currentTimeMillis();
                    } catch (CaptureResult captureResult2) {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("capture: ");
                        stringBuilder2.append(captureResult2);
                        Logging.e(str, stringBuilder2.toString());
                    }
                }
            }
        }

        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            if (!(VideoCaptureCamera2.this.mIsAutoFaceFocusEnabled == null || VideoCaptureCamera2.this.isAutoFaceFocusSupported() == null)) {
                process(totalCaptureResult);
            }
            if (VideoCaptureCamera2.this.faceDistaneEnabled != null) {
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
    private float mCurZoomRatio = 1065353216;
    private int mExpectedFrameSize = 0;
    private int mFaceDetectMode;
    private boolean mFaceDetectSupported;
    private ImageReader mImageReader = null;
    private boolean mIsAutoFaceFocusEnabled = false;
    private float mLastZoomRatio = -1.0f;
    private CameraManager mManager = null;
    private float mMaxZoom = -1.0f;
    private Builder mPreviewBuilder = null;
    private HandlerThread mPreviewThread = null;
    private Rect mSensorRect = null;
    private Handler mStateHandler = null;
    private RectF[] rectArray = null;

    private enum CameraState {
        OPENING,
        STARTED,
        EVICTED,
        STOPPED
    }

    private class CaptureSessionListener extends StateCallback {
        private CaptureSessionListener() {
        }

        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            VideoCaptureCamera2.this.mCaptureSession = cameraCaptureSession;
            if (VideoCaptureCamera2.this.createCaptureRequest() != null) {
                VideoCaptureCamera2.this.changeCameraStateAndNotify(CameraState.STOPPED);
                cameraCaptureSession = VideoCaptureCamera2.this;
                long j = cameraCaptureSession.mNativeVideoCaptureDeviceAndroid;
                if (j != 0) {
                    cameraCaptureSession.onCameraError(j, "Fail to setup capture session");
                    return;
                }
                return;
            }
            VideoCaptureCamera2.this.changeCameraStateAndNotify(CameraState.STARTED);
        }

        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
            Logging.e(VideoCaptureCamera2.TAG, "onConfigureFailed");
            if (VideoCaptureCamera2.this.mCameraState != CameraState.EVICTED) {
                VideoCaptureCamera2.this.changeCameraStateAndNotify(CameraState.STOPPED);
            }
            cameraCaptureSession = VideoCaptureCamera2.this;
            long j = cameraCaptureSession.mNativeVideoCaptureDeviceAndroid;
            if (j != 0) {
                cameraCaptureSession.onCameraError(j, "Camera session configuration error");
            }
        }
    }

    private class CrStateListener extends CameraDevice.StateCallback {
        private CrStateListener() {
        }

        public void onOpened(CameraDevice cameraDevice) {
            VideoCaptureCamera2.this.mCameraDevice = cameraDevice;
            if (VideoCaptureCamera2.this.doStartCapture() < null) {
                VideoCaptureCamera2.this.doStopCapture();
                if (VideoCaptureCamera2.this.mCameraState != CameraState.EVICTED) {
                    VideoCaptureCamera2.this.changeCameraStateAndNotify(CameraState.STOPPED);
                }
                Logging.e(VideoCaptureCamera2.TAG, "Camera startCapture failed!!");
                cameraDevice = VideoCaptureCamera2.this;
                long j = cameraDevice.mNativeVideoCaptureDeviceAndroid;
                if (j != 0) {
                    cameraDevice.onCameraError(j, "Error configuring camera");
                }
            }
        }

        public void onDisconnected(CameraDevice cameraDevice) {
            if (VideoCaptureCamera2.this.mCameraState != CameraState.STOPPED) {
                cameraDevice = VideoCaptureCamera2.TAG;
                Logging.w(cameraDevice, "camera client is evicted by other application");
                VideoCapture videoCapture = VideoCaptureCamera2.this;
                long j = videoCapture.mNativeVideoCaptureDeviceAndroid;
                if (j != 0) {
                    videoCapture.onCameraError(j, "Camera device evicted by other application");
                }
                Logging.i(cameraDevice, "Camera device enter state: EVICTED");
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
                cameraDevice = new StringBuilder();
                cameraDevice.append("CameraDevice Error :");
                cameraDevice.append(Integer.toString(i));
                Logging.e(VideoCaptureCamera2.TAG, cameraDevice.toString());
                cameraDevice = VideoCaptureCamera2.this;
                long j = cameraDevice.mNativeVideoCaptureDeviceAndroid;
                if (j != 0) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Camera device error");
                    stringBuilder.append(Integer.toString(i));
                    cameraDevice.onCameraError(j, stringBuilder.toString());
                }
            }
        }
    }

    private class ImageReaderListener implements OnImageAvailableListener {
        private ImageReaderListener() {
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onImageAvailable(android.media.ImageReader r7) {
            /*
            r6 = this;
            r0 = 0;
            r1 = io.agora.rtc.video.VideoCaptureCamera2.this;	 Catch:{ IllegalStateException -> 0x00f4 }
            r1 = r1.mCameraStateLock;	 Catch:{ IllegalStateException -> 0x00f4 }
            monitor-enter(r1);	 Catch:{ IllegalStateException -> 0x00f4 }
            r2 = io.agora.rtc.video.VideoCaptureCamera2.this;	 Catch:{ all -> 0x00ef }
            r2 = r2.mCameraState;	 Catch:{ all -> 0x00ef }
            r3 = io.agora.rtc.video.VideoCaptureCamera2.CameraState.STARTED;	 Catch:{ all -> 0x00ef }
            if (r2 != r3) goto L_0x00ed;
        L_0x0012:
            if (r7 != 0) goto L_0x0016;
        L_0x0014:
            goto L_0x00ed;
        L_0x0016:
            r0 = r7.acquireLatestImage();	 Catch:{ all -> 0x00ef }
            if (r0 != 0) goto L_0x0023;
        L_0x001c:
            monitor-exit(r1);	 Catch:{ all -> 0x00ef }
            if (r0 == 0) goto L_0x0022;
        L_0x001f:
            r0.close();
        L_0x0022:
            return;
        L_0x0023:
            r2 = r0.getFormat();	 Catch:{ all -> 0x00ef }
            r3 = 35;
            if (r2 != r3) goto L_0x00bf;
        L_0x002b:
            r2 = r0.getPlanes();	 Catch:{ all -> 0x00ef }
            r2 = r2.length;	 Catch:{ all -> 0x00ef }
            r3 = 3;
            if (r2 == r3) goto L_0x0035;
        L_0x0033:
            goto L_0x00bf;
        L_0x0035:
            r2 = r7.getWidth();	 Catch:{ all -> 0x00ef }
            r3 = r0.getWidth();	 Catch:{ all -> 0x00ef }
            if (r2 != r3) goto L_0x0080;
        L_0x003f:
            r2 = r7.getHeight();	 Catch:{ all -> 0x00ef }
            r3 = r0.getHeight();	 Catch:{ all -> 0x00ef }
            if (r2 != r3) goto L_0x0080;
        L_0x0049:
            r7 = io.agora.rtc.video.VideoCaptureCamera2.this;	 Catch:{ all -> 0x00ef }
            r7 = r7.mCaptureData;	 Catch:{ all -> 0x00ef }
            io.agora.rtc.video.VideoCaptureCamera2.readImageIntoBuffer(r0, r7);	 Catch:{ all -> 0x00ef }
            r7 = io.agora.rtc.video.VideoCaptureCamera2.this;	 Catch:{ all -> 0x00ef }
            r2 = r7.mNativeVideoCaptureDeviceAndroid;	 Catch:{ all -> 0x00ef }
            r4 = 0;
            r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1));
            if (r7 == 0) goto L_0x0072;
        L_0x005c:
            r7 = io.agora.rtc.video.VideoCaptureCamera2.this;	 Catch:{ all -> 0x00ef }
            r2 = io.agora.rtc.video.VideoCaptureCamera2.this;	 Catch:{ all -> 0x00ef }
            r2 = r2.mCaptureData;	 Catch:{ all -> 0x00ef }
            r3 = io.agora.rtc.video.VideoCaptureCamera2.this;	 Catch:{ all -> 0x00ef }
            r3 = r3.mExpectedFrameSize;	 Catch:{ all -> 0x00ef }
            r4 = io.agora.rtc.video.VideoCaptureCamera2.this;	 Catch:{ all -> 0x00ef }
            r4 = r4.mNativeVideoCaptureDeviceAndroid;	 Catch:{ all -> 0x00ef }
            r7.ProvideCameraFrame(r2, r3, r4);	 Catch:{ all -> 0x00ef }
            goto L_0x0079;
        L_0x0072:
            r7 = "CAMERA2";
            r2 = "warning mNativeVideoCaptureDeviceAndroid = 0, error";
            io.agora.rtc.internal.Logging.w(r7, r2);	 Catch:{ all -> 0x00ef }
        L_0x0079:
            monitor-exit(r1);	 Catch:{ all -> 0x00ef }
            if (r0 == 0) goto L_0x007f;
        L_0x007c:
            r0.close();
        L_0x007f:
            return;
        L_0x0080:
            r2 = new java.lang.IllegalStateException;	 Catch:{ all -> 0x00ef }
            r3 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00ef }
            r3.<init>();	 Catch:{ all -> 0x00ef }
            r4 = "ImageReader size ";
            r3.append(r4);	 Catch:{ all -> 0x00ef }
            r4 = r7.getWidth();	 Catch:{ all -> 0x00ef }
            r3.append(r4);	 Catch:{ all -> 0x00ef }
            r4 = "x";
            r3.append(r4);	 Catch:{ all -> 0x00ef }
            r7 = r7.getHeight();	 Catch:{ all -> 0x00ef }
            r3.append(r7);	 Catch:{ all -> 0x00ef }
            r7 = " did not match Image size: ";
            r3.append(r7);	 Catch:{ all -> 0x00ef }
            r7 = r0.getWidth();	 Catch:{ all -> 0x00ef }
            r3.append(r7);	 Catch:{ all -> 0x00ef }
            r7 = "x";
            r3.append(r7);	 Catch:{ all -> 0x00ef }
            r7 = r0.getHeight();	 Catch:{ all -> 0x00ef }
            r3.append(r7);	 Catch:{ all -> 0x00ef }
            r7 = r3.toString();	 Catch:{ all -> 0x00ef }
            r2.<init>(r7);	 Catch:{ all -> 0x00ef }
            throw r2;	 Catch:{ all -> 0x00ef }
        L_0x00bf:
            r7 = "CAMERA2";
            r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00ef }
            r2.<init>();	 Catch:{ all -> 0x00ef }
            r3 = "Unexpected image format: ";
            r2.append(r3);	 Catch:{ all -> 0x00ef }
            r3 = r0.getFormat();	 Catch:{ all -> 0x00ef }
            r2.append(r3);	 Catch:{ all -> 0x00ef }
            r3 = "or #planes:";
            r2.append(r3);	 Catch:{ all -> 0x00ef }
            r3 = r0.getPlanes();	 Catch:{ all -> 0x00ef }
            r3 = r3.length;	 Catch:{ all -> 0x00ef }
            r2.append(r3);	 Catch:{ all -> 0x00ef }
            r2 = r2.toString();	 Catch:{ all -> 0x00ef }
            io.agora.rtc.internal.Logging.e(r7, r2);	 Catch:{ all -> 0x00ef }
            monitor-exit(r1);	 Catch:{ all -> 0x00ef }
            if (r0 == 0) goto L_0x00ec;
        L_0x00e9:
            r0.close();
        L_0x00ec:
            return;
        L_0x00ed:
            monitor-exit(r1);	 Catch:{ all -> 0x00ef }
            return;
        L_0x00ef:
            r7 = move-exception;
            monitor-exit(r1);	 Catch:{ all -> 0x00ef }
            throw r7;	 Catch:{ IllegalStateException -> 0x00f4 }
        L_0x00f2:
            r7 = move-exception;
            goto L_0x0102;
        L_0x00f4:
            r7 = move-exception;
            r1 = "CAMERA2";
            r2 = "acquireLastest Image():";
            io.agora.rtc.internal.Logging.e(r1, r2, r7);	 Catch:{ all -> 0x00f2 }
            if (r0 == 0) goto L_0x0101;
        L_0x00fe:
            r0.close();
        L_0x0101:
            return;
        L_0x0102:
            if (r0 == 0) goto L_0x0107;
        L_0x0104:
            r0.close();
        L_0x0107:
            throw r7;
            */
            throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.VideoCaptureCamera2.ImageReaderListener.onImageAvailable(android.media.ImageReader):void");
        }
    }

    static String getCaptureName() {
        return "camera2";
    }

    private static CameraCharacteristics getCameraCharacteristics(Context context, int i) {
        String str = TAG;
        if (i == 0 || i == 1 || i == 2) {
            try {
                return ((CameraManager) context.getSystemService("camera")).getCameraCharacteristics(Integer.toString(i));
            } catch (Context context2) {
                i = new StringBuilder();
                i.append("getNumberOfCameras: getCameraIdList(): ");
                i.append(context2);
                Logging.i(str, i.toString());
                return null;
            } catch (Context context22) {
                i = new StringBuilder();
                i.append("getNumberOfCameras: got exception: ");
                i.append(context22);
                Logging.i(str, i.toString());
                return null;
            }
        }
        context22 = new StringBuilder();
        context22.append("getCameraCharacteristics error,  camera id: ");
        context22.append(i);
        Logging.i(str, context22.toString());
        return null;
    }

    static boolean isLegacyDevice(android.content.Context r1, int r2) {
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
        r0 = 1;
        r1 = getCameraCharacteristics(r1, r2);	 Catch:{ all -> 0x0019 }
        if (r1 == 0) goto L_0x0018;	 Catch:{ all -> 0x0019 }
    L_0x0007:
        r2 = android.hardware.camera2.CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL;	 Catch:{ all -> 0x0019 }
        r1 = r1.get(r2);	 Catch:{ all -> 0x0019 }
        r1 = (java.lang.Integer) r1;	 Catch:{ all -> 0x0019 }
        r1 = r1.intValue();	 Catch:{ all -> 0x0019 }
        r2 = 2;
        if (r1 != r2) goto L_0x0017;
    L_0x0016:
        goto L_0x0018;
    L_0x0017:
        r0 = 0;
    L_0x0018:
        return r0;
    L_0x0019:
        r1 = "CAMERA2";
        r2 = "this is a legacy camera device";
        io.agora.rtc.internal.Logging.w(r1, r2);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.VideoCaptureCamera2.isLegacyDevice(android.content.Context, int):boolean");
    }

    static int getNumberOfCameras(Context context) {
        String str = TAG;
        try {
            context = ((CameraManager) context.getSystemService("camera")).getCameraIdList().length;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("VideoCaptureCamera2 listCount:");
            stringBuilder.append(context);
            Logging.i(str, stringBuilder.toString());
            return context;
        } catch (Context context2) {
            Logging.e(str, "getNumberOfCameras: getCameraIdList(): ", context2);
            return null;
        }
    }

    static String getName(int i, Context context) {
        context = getCameraCharacteristics(context, i);
        if (context == null) {
            return 0;
        }
        context = ((Integer) context.get(CameraCharacteristics.LENS_FACING)).intValue();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("camera2 ");
        stringBuilder.append(i);
        stringBuilder.append(", facing ");
        stringBuilder.append(context == null ? "front" : "back");
        return stringBuilder.toString();
    }

    static int getSensorOrientation(int i, Context context) {
        i = getCameraCharacteristics(context, i);
        if (i == 0) {
            return -1;
        }
        return ((Integer) i.get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
    }

    VideoCaptureCamera2(Context context, int i, long j, int i2) {
        super(context, i, j, i2);
    }

    private void startNormalPreview() {
        this.mPreviewBuilder.set(CaptureRequest.CONTROL_AF_MODE, Integer.valueOf(3));
        this.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(1));
        try {
            this.mCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), this.mCaptureCallback, new Handler(this.mPreviewThread.getLooper()));
        } catch (CameraAccessException e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("setRepeatingRequest failed, error message : ");
            stringBuilder.append(e.getMessage());
            Logging.e(TAG, stringBuilder.toString());
        }
    }

    private void changeCameraStateAndNotify(CameraState cameraState) {
        synchronized (this.mCameraStateLock) {
            this.mCameraState = cameraState;
            this.mCameraStateLock.notifyAll();
        }
    }

    private int createCaptureRequest() {
        String str = "setRepeatingRequest: ";
        String str2 = TAG;
        try {
            this.mCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), this.mCaptureCallback, null);
            return 0;
        } catch (Throwable e) {
            Logging.e(str2, str, e);
            return -1;
        } catch (Throwable e2) {
            Logging.e(str2, str, e2);
            return -2;
        } catch (Throwable e22) {
            Logging.e(str2, str, e22);
            return -3;
        } catch (IllegalStateException e3) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("capture:");
            stringBuilder.append(e3);
            Logging.e(str2, stringBuilder.toString());
            return -4;
        }
    }

    private static void readImageIntoBuffer(Image image, byte[] bArr) {
        byte[] bArr2 = bArr;
        int width = image.getWidth();
        int height = image.getHeight();
        Plane[] planes = image.getPlanes();
        int i = 0;
        for (int i2 = 0; i2 < planes.length; i2++) {
            ByteBuffer buffer = planes[i2].getBuffer();
            if (buffer == null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("plane ");
                stringBuilder.append(i2);
                stringBuilder.append(" buffer is null ");
                Logging.e(TAG, stringBuilder.toString());
                return;
            }
            int i3;
            int i4;
            int rowStride = planes[i2].getRowStride();
            int pixelStride = planes[i2].getPixelStride();
            if (i2 == 0) {
                i3 = width;
            } else {
                i3 = width / 2;
            }
            if (i2 == 0) {
                i4 = height;
            } else {
                i4 = height / 2;
            }
            if (pixelStride == 1 && rowStride == i3) {
                i3 *= i4;
                buffer.get(bArr2, i, i3);
                i += i3;
            } else {
                byte[] bArr3 = new byte[rowStride];
                int i5 = i;
                i = 0;
                while (i < i4 - 1) {
                    buffer.get(bArr3, 0, rowStride);
                    int i6 = i5;
                    i5 = 0;
                    while (i5 < i3) {
                        int i7 = i6 + 1;
                        bArr2[i6] = bArr3[i5 * pixelStride];
                        i5++;
                        i6 = i7;
                    }
                    i++;
                    i5 = i6;
                }
                buffer.get(bArr3, 0, Math.min(rowStride, buffer.remaining()));
                i = 0;
                while (i < i3) {
                    int i8 = i5 + 1;
                    bArr2[i5] = bArr3[i * pixelStride];
                    i++;
                    i5 = i8;
                }
                i = i5;
            }
        }
    }

    private int tryOpenCamera() {
        String str = "allocate: manager.openCamera: ";
        String str2 = TAG;
        try {
            this.mManager.openCamera(Integer.toString(this.mId), new CrStateListener(), this.mStateHandler);
            return 0;
        } catch (Throwable e) {
            Logging.e(str2, str, e);
            return -1;
        } catch (Throwable e2) {
            Logging.e(str2, str, e2);
            return -2;
        } catch (Throwable e22) {
            Logging.e(str2, str, e22);
            return -3;
        } catch (Throwable e3) {
            Logging.e(str2, "unknown error", e3);
            return -4;
        }
    }

    private void addRegionsToCaptureRequestBuilder(Builder builder) {
        builder.set(CaptureRequest.CONTROL_AF_TRIGGER, Integer.valueOf(2));
        builder.set(CaptureRequest.CONTROL_AE_REGIONS, this.mAFAERegions);
        builder.set(CaptureRequest.CONTROL_AF_REGIONS, this.mAFAERegions);
        Key key = CaptureRequest.CONTROL_AF_MODE;
        Integer valueOf = Integer.valueOf(1);
        builder.set(key, valueOf);
        builder.set(CaptureRequest.CONTROL_AF_TRIGGER, Integer.valueOf(0));
        builder.set(CaptureRequest.CONTROL_AF_TRIGGER, valueOf);
    }

    private int doStartCapture() {
        String str = "createCaptureRequest: ";
        String str2 = "createCaptureSession :";
        String str3 = TAG;
        this.mExpectedFrameSize = ((this.mCaptureWidth * this.mCaptureHeight) * ImageFormat.getBitsPerPixel(this.mCaptureFormat)) / 8;
        this.mCaptureData = new byte[this.mExpectedFrameSize];
        this.mImageReader = ImageReader.newInstance(this.mCaptureWidth, this.mCaptureHeight, this.mCaptureFormat, 2);
        if (this.mPreviewThread == null) {
            r1.mPreviewThread = new HandlerThread("CameraPreview");
            r1.mPreviewThread.start();
        }
        r1.mImageReader.setOnImageAvailableListener(new ImageReaderListener(), new Handler(r1.mPreviewThread.getLooper()));
        try {
            r1.mPreviewBuilder = r1.mCameraDevice.createCaptureRequest(1);
            if (r1.mPreviewBuilder == null) {
                Logging.e(str3, "mPreviewBuilder error");
                return -4;
            }
            CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(r1.mContext, r1.mId);
            if (cameraCharacteristics != null) {
                Range[] rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
                if (rangeArr != null) {
                    String str4 = "set fps :";
                    String str5 = "sorted fps Ranges List:";
                    StringBuilder stringBuilder;
                    if (r1.mPQFirst < 1) {
                        Arrays.sort(rangeArr, new Comparator<Range<Integer>>() {
                            public int compare(Range<Integer> range, Range<Integer> range2) {
                                return ((Integer) range.getLower()).intValue() - ((Integer) range2.getLower()).intValue();
                            }
                        });
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(str5);
                        stringBuilder2.append(Arrays.toString(rangeArr));
                        Logging.i(str3, stringBuilder2.toString());
                        for (Range range : rangeArr) {
                            if (((Integer) range.getLower()).intValue() >= Math.max(r1.mCaptureFps, 15)) {
                                stringBuilder = new StringBuilder();
                                stringBuilder.append(str4);
                                stringBuilder.append(range.toString());
                                stringBuilder.append(" to camera2::fps first, request:");
                                stringBuilder.append(r1.mCaptureFps);
                                Logging.i(str3, stringBuilder.toString());
                                r1.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range);
                                break;
                            }
                        }
                    } else {
                        Arrays.sort(rangeArr, new Comparator<Range<Integer>>() {
                            public int compare(Range<Integer> range, Range<Integer> range2) {
                                return ((Integer) range.getUpper()).intValue() - ((Integer) range2.getUpper()).intValue();
                            }
                        });
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append(str5);
                        stringBuilder3.append(Arrays.toString(rangeArr));
                        Logging.i(str3, stringBuilder3.toString());
                        for (Range range2 : rangeArr) {
                            if (((Integer) range2.getUpper()).intValue() >= r1.mCaptureFps) {
                                stringBuilder = new StringBuilder();
                                stringBuilder.append(str4);
                                stringBuilder.append(range2.toString());
                                stringBuilder.append(" to camera2::PQ first, request:");
                                stringBuilder.append(r1.mCaptureFps);
                                Logging.i(str3, stringBuilder.toString());
                                r1.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range2);
                                break;
                            }
                        }
                    }
                }
            }
            r1.mPreviewBuilder.addTarget(r1.mImageReader.getSurface());
            r1.mPreviewBuilder.set(CaptureRequest.CONTROL_MODE, Integer.valueOf(1));
            r1.mPreviewBuilder.set(CaptureRequest.CONTROL_AF_MODE, Integer.valueOf(3));
            r1.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(1));
            setFaceDetect(r1.mPreviewBuilder, r1.mFaceDetectMode);
            List arrayList = new ArrayList(1);
            arrayList.add(r1.mImageReader.getSurface());
            try {
                r1.mCameraDevice.createCaptureSession(arrayList, new CaptureSessionListener(), null);
                return 0;
            } catch (Throwable e) {
                Logging.e(str3, str2, e);
                return -1;
            } catch (Throwable e2) {
                Logging.e(str3, str2, e2);
                return -2;
            } catch (Throwable e22) {
                Logging.e(str3, str2, e22);
                return -3;
            }
        } catch (Throwable e222) {
            Logging.e(str3, str, e222);
            return -1;
        } catch (Throwable e2222) {
            Logging.e(str3, str, e2222);
            return -2;
        } catch (Throwable e22222) {
            Logging.e(str3, "createCaptureRequest ", e22222);
            return -3;
        }
    }

    private int doStopCapture() {
        String str = "abortCaptures: ";
        String str2 = TAG;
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
            } catch (Throwable e) {
                Logging.e(str2, str, e);
                return -1;
            } catch (Throwable e2) {
                Logging.e(str2, str, e2);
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
        if (cameraDevice != null) {
            cameraDevice.close();
            this.mCameraDevice = null;
        }
        return 0;
    }

    public int UnRegisterNativeHandle() {
        this.mNativeVideoCaptureDeviceAndroid = 0;
        return 0;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int allocate() {
        /*
        r8 = this;
        r0 = r8.mCameraStateLock;
        monitor-enter(r0);
        r1 = r8.mCameraState;	 Catch:{ all -> 0x00e8 }
        r2 = io.agora.rtc.video.VideoCaptureCamera2.CameraState.OPENING;	 Catch:{ all -> 0x00e8 }
        r3 = -1;
        if (r1 != r2) goto L_0x0013;
    L_0x000a:
        r1 = "CAMERA2";
        r2 = "allocate() invoked while Camera is busy opening/configuring";
        io.agora.rtc.internal.Logging.e(r1, r2);	 Catch:{ all -> 0x00e8 }
        monitor-exit(r0);	 Catch:{ all -> 0x00e8 }
        return r3;
    L_0x0013:
        monitor-exit(r0);	 Catch:{ all -> 0x00e8 }
        r0 = r8.mContext;
        r1 = r8.mId;
        r0 = getCameraCharacteristics(r0, r1);
        if (r0 != 0) goto L_0x001f;
    L_0x001e:
        return r3;
    L_0x001f:
        r1 = r8.mId;
        r2 = r8.mContext;
        r3 = getCaptureName();
        r1 = io.agora.rtc.video.VideoCapture.fetchCapability(r1, r2, r3);
        if (r1 != 0) goto L_0x0034;
    L_0x002d:
        r1 = r8.mId;
        r2 = r8.mContext;
        createCapabilities(r1, r2);
    L_0x0034:
        r1 = r8.mNativeVideoCaptureDeviceAndroid;
        r3 = 0;
        r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1));
        if (r5 == 0) goto L_0x004a;
    L_0x003c:
        r1 = r8.isAutoFaceFocusEnabled(r1);
        r8.mIsAutoFaceFocusEnabled = r1;
        r1 = r8.mNativeVideoCaptureDeviceAndroid;
        r1 = r8.isFaceDetectionEnabled(r1);
        r8.faceDistaneEnabled = r1;
    L_0x004a:
        r1 = android.hardware.camera2.CameraCharacteristics.SENSOR_ORIENTATION;
        r1 = r0.get(r1);
        r1 = (java.lang.Integer) r1;
        r1 = r1.intValue();
        r8.mCameraNativeOrientation = r1;
        r1 = r8.mContext;
        r2 = "camera";
        r1 = r1.getSystemService(r2);
        r1 = (android.hardware.camera2.CameraManager) r1;
        r8.mManager = r1;
        r1 = android.hardware.camera2.CameraCharacteristics.STATISTICS_INFO_AVAILABLE_FACE_DETECT_MODES;
        r1 = r0.get(r1);
        r1 = (int[]) r1;
        r2 = android.hardware.camera2.CameraCharacteristics.STATISTICS_INFO_MAX_FACE_COUNT;
        r0 = r0.get(r2);
        r0 = (java.lang.Integer) r0;
        r0 = r0.intValue();
        r2 = r1.length;
        r3 = 0;
        r4 = 1;
        if (r2 <= r4) goto L_0x0095;
    L_0x007d:
        if (r0 <= 0) goto L_0x0095;
    L_0x007f:
        r8.mFaceDetectSupported = r4;
        r2 = r1.length;
        r5 = 0;
        r6 = 0;
    L_0x0084:
        if (r5 >= r2) goto L_0x008c;
    L_0x0086:
        r7 = r1[r5];
        r6 = r6 + r7;
        r5 = r5 + 1;
        goto L_0x0084;
    L_0x008c:
        r1 = 2;
        r6 = r6 % r1;
        if (r6 == 0) goto L_0x0093;
    L_0x0090:
        r8.mFaceDetectMode = r4;
        goto L_0x0095;
    L_0x0093:
        r8.mFaceDetectMode = r1;
    L_0x0095:
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "allocate() face detection: ";
        r1.append(r2);
        r2 = r8.mFaceDetectMode;
        r1.append(r2);
        r2 = " ";
        r1.append(r2);
        r1.append(r0);
        r0 = " ";
        r1.append(r0);
        r0 = r8.mFaceDetectSupported;
        r1.append(r0);
        r0 = r1.toString();
        r1 = "CAMERA2";
        io.agora.rtc.internal.Logging.i(r1, r0);
        r0 = r8.mCameraStateThread;
        if (r0 != 0) goto L_0x00de;
    L_0x00c3:
        r0 = new android.os.HandlerThread;
        r1 = "CameraCallbackThread";
        r0.<init>(r1);
        r8.mCameraStateThread = r0;
        r0 = r8.mCameraStateThread;
        r0.start();
        r0 = new android.os.Handler;
        r1 = r8.mCameraStateThread;
        r1 = r1.getLooper();
        r0.<init>(r1);
        r8.mStateHandler = r0;
    L_0x00de:
        r0 = r8.mManager;
        r1 = r8.mAvailabilityCallback;
        r2 = r8.mStateHandler;
        r0.registerAvailabilityCallback(r1, r2);
        return r3;
    L_0x00e8:
        r1 = move-exception;
        monitor-exit(r0);	 Catch:{ all -> 0x00e8 }
        goto L_0x00ec;
    L_0x00eb:
        throw r1;
    L_0x00ec:
        goto L_0x00eb;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.VideoCaptureCamera2.allocate():int");
    }

    public int setCaptureFormat(int i) {
        if (VideoCapture.translateToAndroidFormat(i) == this.mCaptureFormat) {
            return 0;
        }
        Logging.e(TAG, "For camera2 api, only YUV_420_888 format are supported");
        return -1;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int startCapture(int r3, int r4, int r5) {
        /*
        r2 = this;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "startCapture, w=";
        r0.append(r1);
        r0.append(r3);
        r1 = ", h=";
        r0.append(r1);
        r0.append(r4);
        r1 = ", fps=";
        r0.append(r1);
        r0.append(r5);
        r0 = r0.toString();
        r1 = "CAMERA2";
        io.agora.rtc.internal.Logging.d(r1, r0);
        r2.mCaptureWidth = r3;
        r2.mCaptureHeight = r4;
        r2.mCaptureFps = r5;
        r3 = r2.mCameraStateLock;
        monitor-enter(r3);
    L_0x002f:
        r4 = r2.mCameraState;	 Catch:{ all -> 0x006b }
        r5 = io.agora.rtc.video.VideoCaptureCamera2.CameraState.STARTED;	 Catch:{ all -> 0x006b }
        if (r4 == r5) goto L_0x0050;
    L_0x0035:
        r4 = r2.mCameraState;	 Catch:{ all -> 0x006b }
        r5 = io.agora.rtc.video.VideoCaptureCamera2.CameraState.EVICTED;	 Catch:{ all -> 0x006b }
        if (r4 == r5) goto L_0x0050;
    L_0x003b:
        r4 = r2.mCameraState;	 Catch:{ all -> 0x006b }
        r5 = io.agora.rtc.video.VideoCaptureCamera2.CameraState.STOPPED;	 Catch:{ all -> 0x006b }
        if (r4 == r5) goto L_0x0050;
    L_0x0041:
        r4 = r2.mCameraStateLock;	 Catch:{ InterruptedException -> 0x0047 }
        r4.wait();	 Catch:{ InterruptedException -> 0x0047 }
        goto L_0x002f;
    L_0x0047:
        r4 = move-exception;
        r5 = "CAMERA2";
        r0 = "CaptureStartedEvent: ";
        io.agora.rtc.internal.Logging.e(r5, r0, r4);	 Catch:{ all -> 0x006b }
        goto L_0x002f;
    L_0x0050:
        r4 = r2.mCameraState;	 Catch:{ all -> 0x006b }
        r5 = io.agora.rtc.video.VideoCaptureCamera2.CameraState.STARTED;	 Catch:{ all -> 0x006b }
        if (r4 != r5) goto L_0x0059;
    L_0x0056:
        r4 = 0;
        monitor-exit(r3);	 Catch:{ all -> 0x006b }
        return r4;
    L_0x0059:
        monitor-exit(r3);	 Catch:{ all -> 0x006b }
        r3 = io.agora.rtc.video.VideoCaptureCamera2.CameraState.OPENING;
        r2.changeCameraStateAndNotify(r3);
        r3 = r2.tryOpenCamera();
        if (r3 == 0) goto L_0x006a;
    L_0x0065:
        r4 = io.agora.rtc.video.VideoCaptureCamera2.CameraState.STOPPED;
        r2.changeCameraStateAndNotify(r4);
    L_0x006a:
        return r3;
    L_0x006b:
        r4 = move-exception;
        monitor-exit(r3);	 Catch:{ all -> 0x006b }
        goto L_0x006f;
    L_0x006e:
        throw r4;
    L_0x006f:
        goto L_0x006e;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.VideoCaptureCamera2.startCapture(int, int, int):int");
    }

    public int stopCapture() {
        synchronized (this.mCameraStateLock) {
            while (this.mCameraState != CameraState.STARTED && this.mCameraState != CameraState.EVICTED && this.mCameraState != CameraState.STOPPED) {
                try {
                    this.mCameraStateLock.wait();
                } catch (Throwable e) {
                    Logging.e(TAG, "CaptureStartedEvent: ", e);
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

    public boolean isTorchSupported() {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        boolean z = false;
        if (cameraCharacteristics == null) {
            Logging.w(TAG, "warning cameraCharacteristics is null");
            return false;
        }
        Boolean bool = (Boolean) cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
        if (bool != null) {
            z = bool.booleanValue();
        }
        return z;
    }

    public boolean isFocusSupported() {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics == null) {
            Logging.w(TAG, "warning cameraCharacteristics is null");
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

    public boolean isExposureSupported() {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        String str = TAG;
        if (cameraCharacteristics == null) {
            Logging.w(str, "warning cameraCharacteristics is null");
            return false;
        }
        int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
        if (iArr != null) {
            for (int i = 0; i < iArr.length; i++) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("isExposureSupported AE mode = ");
                stringBuilder.append(iArr[i]);
                Logging.d(str, stringBuilder.toString());
                if (1 == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isZoomSupported() {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics == null) {
            Logging.w(TAG, "warning cameraCharacteristics is null");
            return false;
        } else if (((Float) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM)).floatValue() > 1.0f) {
            return true;
        } else {
            return false;
        }
    }

    public boolean isAutoFaceFocusSupported() {
        if (!isFocusSupported()) {
            return false;
        }
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics == null) {
            Logging.w(TAG, "warning cameraCharacteristics is null");
            return false;
        } else if (((Integer) cameraCharacteristics.get(CameraCharacteristics.STATISTICS_INFO_MAX_FACE_COUNT)).intValue() > 0) {
            return true;
        } else {
            return false;
        }
    }

    public int setZoom(float f) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setCameraZoom api2 called zoomValue =");
        stringBuilder.append(f);
        Log.d("zoom", stringBuilder.toString());
        Builder builder = this.mPreviewBuilder;
        String str = TAG;
        if (builder == null) {
            Logging.d(str, "setZoom mPreviewBuilder is null");
            return -1;
        }
        if (this.mSensorRect == null) {
            CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
            if (cameraCharacteristics == null) {
                Logging.w(str, "warning cameraCharacteristics is null");
                return -1;
            }
            this.mSensorRect = (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
            this.mMaxZoom = ((Float) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM)).floatValue();
        }
        if (Math.abs(this.mMaxZoom - 1.0f) < 0.001f) {
            f = new StringBuilder();
            f.append("Camera ");
            f.append(this.mId);
            f.append(" does not support camera zoom");
            Logging.w(str, f.toString());
            return -1;
        }
        this.mCurZoomRatio = f;
        f = this.mCurZoomRatio;
        f = (f < 1.0f || f > this.mMaxZoom || f == this.mLastZoomRatio) ? 0.0f : Float.MIN_VALUE;
        if (f == null) {
            return -2;
        }
        this.mPreviewBuilder.set(CaptureRequest.SCALER_CROP_REGION, cropRegionForZoom(this.mCurZoomRatio));
        this.mLastZoomRatio = this.mCurZoomRatio;
        f = this.mPreviewThread;
        if (f != null) {
            Handler handler = new Handler(f.getLooper());
            f = this.mCaptureSession;
            if (f != null) {
                try {
                    f.setRepeatingRequest(this.mPreviewBuilder.build(), this.mCaptureCallback, handler);
                } catch (float f2) {
                    f2.printStackTrace();
                    return -3;
                } catch (float f22) {
                    f22.printStackTrace();
                    return -4;
                }
            }
        }
        return 0;
    }

    public float getMaxZoom() {
        if (this.mMaxZoom <= 0.0f) {
            CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
            if (cameraCharacteristics == null) {
                Logging.w(TAG, "warning cameraCharacteristics is null");
                return -1.0f;
            }
            this.mMaxZoom = ((Float) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM)).floatValue();
        }
        return this.mMaxZoom;
    }

    public int setTorchMode(boolean z) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setFlashMode isTorchOn ");
        stringBuilder.append(z);
        Log.d("flash", stringBuilder.toString());
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        String str = TAG;
        if (cameraCharacteristics == null) {
            Logging.w(str, "warning cameraCharacteristics is null");
            return -1;
        }
        boolean z2;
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
                    this.mPreviewBuilder.set(CaptureRequest.FLASH_MODE, Integer.valueOf(2));
                } else {
                    this.mPreviewBuilder.set(CaptureRequest.FLASH_MODE, Integer.valueOf(0));
                }
                z = this.mCaptureSession;
                if (z) {
                    try {
                        z.setRepeatingRequest(this.mPreviewBuilder.build(), null, handler);
                        return 0;
                    } catch (boolean z3) {
                        z3.printStackTrace();
                    } catch (boolean z32) {
                        z32.printStackTrace();
                    }
                }
            }
        } else {
            Logging.w(str, "flash is not supported");
        }
        return -1;
    }

    public int setFocus(float f, float f2, boolean z) {
        VideoCapture videoCapture = this;
        float f3 = f;
        float f4 = f2;
        String str = TAG;
        if (f3 >= 0.0f && f3 <= 1.0f && f4 >= 0.0f) {
            if (f4 <= 1.0f) {
                Builder builder = videoCapture.mPreviewBuilder;
                if (builder == null) {
                    Logging.d(str, "setFocus mPreviewBuilder is null");
                    return -1;
                }
                double d = (double) f3;
                double d2 = (double) f4;
                Rect rect = (Rect) builder.get(CaptureRequest.SCALER_CROP_REGION);
                if (rect == null) {
                    return -1;
                }
                double d3;
                double d4;
                int i;
                int i2;
                int width = rect.width();
                int height = rect.height();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("crop width = ");
                stringBuilder.append(width);
                stringBuilder.append(" crop height = ");
                stringBuilder.append(height);
                stringBuilder.append(" capture width = ");
                stringBuilder.append(videoCapture.mCaptureWidth);
                stringBuilder.append(" capture height = ");
                stringBuilder.append(videoCapture.mCaptureHeight);
                Log.d("test", stringBuilder.toString());
                int i3 = videoCapture.mCaptureHeight;
                int i4 = width * i3;
                int i5 = videoCapture.mCaptureWidth;
                double d5;
                if (i4 > height * i5) {
                    i5 = (i5 * height) / i3;
                    d3 = (double) (((float) (width - i5)) / 2.0f);
                    d4 = (double) i5;
                    Double.isNaN(d);
                    Double.isNaN(d4);
                    d *= d4;
                    Double.isNaN(d3);
                    i = (int) (d3 + d);
                    d5 = (double) height;
                    Double.isNaN(d2);
                    Double.isNaN(d5);
                    i2 = (int) (d2 * d5);
                } else {
                    i3 = (i3 * width) / i5;
                    d4 = (double) width;
                    Double.isNaN(d);
                    Double.isNaN(d4);
                    i = (int) (d * d4);
                    d4 = (double) (((float) (height - i3)) / 2.0f);
                    d5 = (double) i3;
                    Double.isNaN(d2);
                    Double.isNaN(d5);
                    d2 *= d5;
                    Double.isNaN(d4);
                    i2 = (int) (d4 + d2);
                }
                Rect rect2 = new Rect();
                d2 = (double) i;
                d3 = (double) width;
                Double.isNaN(d3);
                d3 *= 0.05d;
                Double.isNaN(d2);
                rect2.left = clamp((int) (d2 - d3), 0, width);
                Double.isNaN(d2);
                rect2.right = clamp((int) (d2 + d3), 0, width);
                double d6 = (double) i2;
                d2 = (double) height;
                Double.isNaN(d2);
                d4 = 0.05d * d2;
                Double.isNaN(d6);
                rect2.top = clamp((int) (d6 - d4), 0, height);
                Double.isNaN(d6);
                rect2.bottom = clamp((int) (d6 + d4), 0, height);
                videoCapture.mPreviewBuilder.set(CaptureRequest.CONTROL_AF_REGIONS, new MeteringRectangle[]{new MeteringRectangle(rect2, 1000)});
                videoCapture.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_REGIONS, new MeteringRectangle[]{new MeteringRectangle(rect2, 1000)});
                videoCapture.mPreviewBuilder.set(CaptureRequest.CONTROL_AF_MODE, Integer.valueOf(1));
                videoCapture.mPreviewBuilder.set(CaptureRequest.CONTROL_AF_TRIGGER, Integer.valueOf(1));
                videoCapture.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, Integer.valueOf(1));
                HandlerThread handlerThread = videoCapture.mPreviewThread;
                if (handlerThread != null) {
                    Handler handler = new Handler(handlerThread.getLooper());
                    CameraCaptureSession cameraCaptureSession = videoCapture.mCaptureSession;
                    if (cameraCaptureSession != null) {
                        try {
                            cameraCaptureSession.setRepeatingRequest(videoCapture.mPreviewBuilder.build(), videoCapture.mAfCaptureCallback, handler);
                        } catch (CameraAccessException e) {
                            e.printStackTrace();
                            return -1;
                        } catch (IllegalStateException e2) {
                            e2.printStackTrace();
                        }
                    }
                    long j = videoCapture.mNativeVideoCaptureDeviceAndroid;
                    if (j != 0) {
                        NotifyCameraFocusAreaChanged(f, f2, 0.0f, 0.0f, j);
                    }
                }
                return 0;
            }
        }
        Logging.e(str, "set focus unreasonable inputs");
        return -1;
    }

    public int setExposure(float f, float f2, boolean z) {
        VideoCapture videoCapture = this;
        float f3 = f;
        float f4 = f2;
        String str = TAG;
        Logging.d(str, "setExposure called camera api2");
        if (f3 >= 0.0f && f3 <= 1.0f && f4 >= 0.0f) {
            if (f4 <= 1.0f) {
                Builder builder = videoCapture.mPreviewBuilder;
                if (builder == null) {
                    Logging.d(str, "setExposure mPreviewBuilder is null");
                    return -1;
                }
                double d = (double) f3;
                double d2 = (double) f4;
                Rect rect = (Rect) builder.get(CaptureRequest.SCALER_CROP_REGION);
                if (rect == null) {
                    return -1;
                }
                double d3;
                int i;
                int width = rect.width();
                int height = rect.height();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("crop width = ");
                stringBuilder.append(width);
                stringBuilder.append(" crop height = ");
                stringBuilder.append(height);
                stringBuilder.append(" capture width = ");
                stringBuilder.append(videoCapture.mCaptureWidth);
                stringBuilder.append(" capture height = ");
                stringBuilder.append(videoCapture.mCaptureHeight);
                Logging.d(str, stringBuilder.toString());
                int i2 = videoCapture.mCaptureHeight;
                int i3 = width * i2;
                int i4 = videoCapture.mCaptureWidth;
                double d4;
                if (i3 > height * i4) {
                    i4 = (i4 * height) / i2;
                    d3 = (double) (((float) (width - i4)) / 2.0f);
                    d4 = (double) i4;
                    Double.isNaN(d);
                    Double.isNaN(d4);
                    d *= d4;
                    Double.isNaN(d3);
                    i2 = (int) (d3 + d);
                    d = (double) height;
                    Double.isNaN(d2);
                    Double.isNaN(d);
                    i = (int) (d2 * d);
                } else {
                    i2 = (i2 * width) / i4;
                    d4 = (double) width;
                    Double.isNaN(d);
                    Double.isNaN(d4);
                    i = (int) (d * d4);
                    d4 = (double) (((float) (height - i2)) / 2.0f);
                    d3 = (double) i2;
                    Double.isNaN(d2);
                    Double.isNaN(d3);
                    d2 *= d3;
                    Double.isNaN(d4);
                    int i5 = i;
                    i = (int) (d4 + d2);
                    i2 = i5;
                }
                Rect rect2 = new Rect();
                d2 = (double) i2;
                d3 = (double) width;
                Double.isNaN(d3);
                d3 *= 0.05d;
                Double.isNaN(d2);
                rect2.left = clamp((int) (d2 - d3), 0, width);
                Double.isNaN(d2);
                rect2.right = clamp((int) (d2 + d3), 0, width);
                d2 = (double) i;
                double d5 = (double) height;
                Double.isNaN(d5);
                d5 *= 0.05d;
                Double.isNaN(d2);
                rect2.top = clamp((int) (d2 - d5), 0, height);
                Double.isNaN(d2);
                rect2.bottom = clamp((int) (d2 + d5), 0, height);
                videoCapture.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_REGIONS, new MeteringRectangle[]{new MeteringRectangle(rect2, 1000)});
                videoCapture.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, Integer.valueOf(1));
                CameraCaptureSession cameraCaptureSession = videoCapture.mCaptureSession;
                if (cameraCaptureSession != null) {
                    try {
                        cameraCaptureSession.setRepeatingRequest(videoCapture.mPreviewBuilder.build(), null, null);
                    } catch (CameraAccessException e) {
                        e.printStackTrace();
                        return -1;
                    } catch (IllegalStateException e2) {
                        e2.printStackTrace();
                        return -1;
                    }
                }
                long j = videoCapture.mNativeVideoCaptureDeviceAndroid;
                if (j != 0) {
                    NotifyCameraExposureAreaChanged(f, f2, 0.0f, 0.0f, j);
                }
                return 0;
            }
        }
        Logging.e(str, "set exposure unreasonable inputs");
        return -1;
    }

    public int setAutoFaceFocus(boolean z) {
        Object obj = this.mIsAutoFaceFocusEnabled != z ? 1 : null;
        this.mIsAutoFaceFocusEnabled = z;
        z = this.mFaceDetectSupported;
        String str = TAG;
        if (!z || obj == null) {
            Logging.w(str, "face detect no change");
        } else {
            z = this.mPreviewThread;
            if (z && this.mPreviewBuilder != null) {
                Handler handler = new Handler(z.getLooper());
                if (this.mIsAutoFaceFocusEnabled) {
                    this.mPreviewBuilder.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, Integer.valueOf(this.mFaceDetectMode));
                } else if (this.faceDistaneEnabled) {
                    Logging.w(str, "face detect did not turn off due to faceDistance on");
                    return 0;
                } else {
                    this.mPreviewBuilder.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, Integer.valueOf(0));
                }
                z = this.mCaptureSession;
                if (z) {
                    try {
                        z.setRepeatingRequest(this.mPreviewBuilder.build(), this.mCaptureCallback, handler);
                        return 0;
                    } catch (boolean z2) {
                        z2.printStackTrace();
                    } catch (boolean z22) {
                        z22.printStackTrace();
                    }
                }
            }
        }
        return 0;
    }

    public int setFaceDetection(boolean z) {
        Object obj = this.faceDistaneEnabled != z ? 1 : null;
        this.faceDistaneEnabled = z;
        z = this.mFaceDetectSupported;
        String str = TAG;
        if (!z || obj == null) {
            Logging.w(str, "face detect no change");
        } else {
            z = this.mPreviewThread;
            if (z && this.mPreviewBuilder != null) {
                Handler handler = new Handler(z.getLooper());
                if (this.faceDistaneEnabled) {
                    this.mPreviewBuilder.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, Integer.valueOf(this.mFaceDetectMode));
                } else if (this.mIsAutoFaceFocusEnabled) {
                    Logging.w(str, "face detect did not turn off due to autoFocus on");
                    return 0;
                } else {
                    this.mPreviewBuilder.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, Integer.valueOf(0));
                }
                z = this.mCaptureSession;
                if (z) {
                    try {
                        z.setRepeatingRequest(this.mPreviewBuilder.build(), this.mCaptureCallback, handler);
                        return 0;
                    } catch (boolean z2) {
                        z2.printStackTrace();
                    } catch (boolean z22) {
                        z22.printStackTrace();
                    }
                }
            }
        }
        return 0;
    }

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

    private void setFaceDetect(Builder builder, int i) {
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
        String str = TAG;
        if (streamConfigurationMap == null) {
            Logging.e(str, "Failed to create capabilities");
            return -1;
        }
        StringBuilder stringBuilder;
        int i2;
        try {
            stringBuilder = new StringBuilder();
            stringBuilder.append("dump configuration map:");
            stringBuilder.append(streamConfigurationMap.toString());
            Logging.i(str, stringBuilder.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
        List arrayList = new ArrayList(Arrays.asList(streamConfigurationMap.getOutputSizes(35)));
        if ("SM-G9300".equals(Build.MODEL)) {
            List arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((Size) arrayList.get(i3)).getHeight() >= 720) {
                    arrayList2.add(arrayList.get(i3));
                }
            }
            arrayList = arrayList2;
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("\"id\":");
        stringBuilder2.append(i);
        String str2 = ",";
        stringBuilder2.append(str2);
        String stringBuilder3 = stringBuilder2.toString();
        String valueOf = String.valueOf(15);
        Range[] rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        if (rangeArr != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Range upper : rangeArr) {
                arrayList3.add(upper.getUpper());
            }
            StringBuilder stringBuilder4 = new StringBuilder();
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                StringBuilder stringBuilder5 = new StringBuilder();
                stringBuilder5.append(num);
                stringBuilder5.append(str2);
                stringBuilder4.append(stringBuilder5.toString());
            }
            if (arrayList3.size() > 0) {
                stringBuilder4.deleteCharAt(stringBuilder4.length() - 1);
            }
            valueOf = stringBuilder4.toString();
        }
        String str3 = "";
        String str4 = str3;
        for (i2 = 0; i2 < arrayList.size(); i2++) {
            int width = ((Size) arrayList.get(i2)).getWidth();
            int height = ((Size) arrayList.get(i2)).getHeight();
            if (width >= 240 && height >= 240) {
                if (width >= 320 || height >= 320) {
                    StringBuilder stringBuilder6 = new StringBuilder();
                    stringBuilder6.append("{\"w\":");
                    stringBuilder6.append(width);
                    stringBuilder6.append(",\"h\":");
                    stringBuilder6.append(height);
                    stringBuilder6.append(i.d);
                    String stringBuilder7 = stringBuilder6.toString();
                    if (str4.isEmpty()) {
                        str4 = stringBuilder7;
                    } else {
                        StringBuilder stringBuilder8 = new StringBuilder();
                        stringBuilder8.append(str4);
                        stringBuilder8.append(str2);
                        stringBuilder8.append(stringBuilder7);
                        str4 = stringBuilder8.toString();
                    }
                }
            }
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(str3);
        stringBuilder.append(VideoCapture.translateToEngineFormat(35));
        str3 = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        stringBuilder.append(stringBuilder3);
        stringBuilder.append("\"resolution\":");
        stringBuilder3 = "[";
        stringBuilder.append(stringBuilder3);
        stringBuilder.append(str4);
        str = "],";
        stringBuilder.append(str);
        stringBuilder.append("\"format\":");
        stringBuilder.append(stringBuilder3);
        stringBuilder.append(str3);
        stringBuilder.append(str);
        stringBuilder.append("\"fps\":");
        stringBuilder.append(stringBuilder3);
        stringBuilder.append(valueOf);
        stringBuilder.append("]}");
        VideoCapture.cacheCapability(i, context, stringBuilder.toString(), getCaptureName());
        return 0;
    }

    private Rect cropRegionForZoom(float f) {
        int width = this.mSensorRect.width() / 2;
        int height = this.mSensorRect.height() / 2;
        int width2 = (int) ((((float) this.mSensorRect.width()) * 0.5f) / f);
        f = (int) ((((float) this.mSensorRect.height()) * 0.5f) / f);
        return new Rect(width - width2, height - f, width + width2, height + f);
    }

    private static int clamp(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i3, i));
    }

    private boolean isMeteringAreaAFSupported() {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        boolean z = false;
        if (cameraCharacteristics == null) {
            Logging.w(TAG, "warning cameraCharacteristics is null");
            return false;
        }
        if (((Integer) cameraCharacteristics.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF)).intValue() >= 1) {
            z = true;
        }
        return z;
    }
}
