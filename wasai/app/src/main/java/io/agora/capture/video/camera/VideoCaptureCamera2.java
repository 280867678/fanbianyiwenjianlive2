package io.agora.capture.video.camera;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageReader;
import android.opengl.GLES20;
import android.text.TextUtils;
import android.util.Log;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import com.p416ut.device.AidConstants;
import com.zhihu.matisse.filter.Filter;
import io.agora.capture.framework.gles.core.GlUtil;
import io.agora.capture.video.camera.VideoCapture;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@TargetApi(21)
/* loaded from: classes2.dex */
public class VideoCaptureCamera2 extends VideoCapture {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String TAG = "VideoCaptureCamera2";
    private static CameraManager mCameraManager;
    private Range<Integer> mAeFpsRange;
    private byte[] mBuffer;
    private CameraDevice mCameraDevice;
    private ImageReader mImageReader;
    private int mImageUVSize;
    private int mImageYSize;
    private volatile boolean mPendingStartRequest;
    private CaptureRequest mPreviewRequest;
    private CaptureRequest.Builder mPreviewRequestBuilder;
    private CameraCaptureSession mPreviewSession;
    private Surface mSurface;
    private final Object mCameraStateLock = new Object();
    private VideoCapture.CameraState mCameraState = VideoCapture.CameraState.STOPPED;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class CameraStateListener extends CameraDevice.StateCallback {
        private CameraStateListener() {
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
            Log.i(VideoCaptureCamera2.TAG, "CameraDevice.StateCallback onOpened");
            VideoCaptureCamera2.this.mCameraDevice = cameraDevice;
            VideoCaptureCamera2.this.changeCameraStateAndNotify(VideoCapture.CameraState.CONFIGURING);
            VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
            videoCaptureCamera2.lastCameraFacing = videoCaptureCamera2.curCameraFacing;
            VideoCaptureCamera2 videoCaptureCamera22 = VideoCaptureCamera2.this;
            videoCaptureCamera22.cameraSteady = true;
            videoCaptureCamera22.firstFrame = true;
            videoCaptureCamera22.createPreviewObjectsAndStartPreviewOrFail();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            Log.e(VideoCaptureCamera2.TAG, "cameraDevice was closed unexpectedly");
            cameraDevice.close();
            VideoCaptureCamera2.this.mCameraDevice = null;
            VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
            videoCaptureCamera2.cameraSteady = false;
            videoCaptureCamera2.firstFrame = false;
            videoCaptureCamera2.handleCaptureError(6);
            VideoCaptureCamera2.this.changeCameraStateAndNotify(VideoCapture.CameraState.STOPPED);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i) {
            String str = VideoCaptureCamera2.TAG;
            Log.e(str, "Camera device error: " + i);
            cameraDevice.close();
            VideoCaptureCamera2.this.mCameraDevice = null;
            VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
            videoCaptureCamera2.cameraSteady = false;
            videoCaptureCamera2.firstFrame = false;
            videoCaptureCamera2.handleCaptureError(i);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            Log.i(VideoCaptureCamera2.TAG, "cameraDevice closed");
            if (VideoCaptureCamera2.this.mPreviewSession != null) {
                VideoCaptureCamera2.this.mPreviewSession = null;
            }
            VideoCaptureCamera2.this.changeCameraStateAndNotify(VideoCapture.CameraState.STOPPED);
            if (VideoCaptureCamera2.this.mPendingStartRequest) {
                VideoCaptureCamera2.this.mPendingStartRequest = false;
                VideoCaptureCamera2.this.startCaptureMaybeAsync(false);
            }
        }
    }

    @Override // io.agora.capture.video.camera.VideoCapture
    protected void handleCaptureError(int i) {
        if (this.stateListener != null) {
            String str = null;
            switch (i) {
                case 1:
                    i = 1;
                    str = "Camera2: the camera is already in use maybe because a higher-priority camera API client";
                    break;
                case 2:
                    i = 2;
                    str = "Camera2: you may try to open too more cameras than available";
                    break;
                case 3:
                    i = 3;
                    str = "Camera2: the camera may be disabled by policy";
                    break;
                case 4:
                    i = 4;
                    str = "Camera2: the camera encounters an fatal error and it needs to be reopened again.";
                    break;
                case 5:
                    i = 5;
                    str = "Camera2: camera service has encountered a fatal error, maybe a hardware issue or the device needs to be restarted";
                    break;
                case 6:
                    str = "Camera2: camera capture is disconnected";
                    break;
                default:
                    i = -1;
                    break;
            }
            this.stateListener.onCameraCaptureError(i, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class CameraPreviewSessionListener extends CameraCaptureSession.StateCallback {
        private final CaptureRequest mPreviewRequest;

        CameraPreviewSessionListener(CaptureRequest captureRequest) {
            this.mPreviewRequest = captureRequest;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            Log.d(VideoCaptureCamera2.TAG, "CameraPreviewSessionListener.onConfigured");
            VideoCaptureCamera2.this.mPreviewSession = cameraCaptureSession;
            try {
                if (VideoCaptureCamera2.this.mCameraState == VideoCapture.CameraState.CONFIGURING) {
                    VideoCaptureCamera2.this.mPreviewSession.setRepeatingRequest(this.mPreviewRequest, null, null);
                }
                VideoCaptureCamera2.this.changeCameraStateAndNotify(VideoCapture.CameraState.STARTED);
            } catch (CameraAccessException | IllegalArgumentException | IllegalStateException | SecurityException e) {
                Log.e(VideoCaptureCamera2.TAG, "setRepeatingRequest: ", e);
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
            Log.e(VideoCaptureCamera2.TAG, "CameraPreviewSessionListener.onConfigureFailed");
            VideoCaptureCamera2.this.changeCameraStateAndNotify(VideoCapture.CameraState.STOPPED);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onClosed(CameraCaptureSession cameraCaptureSession) {
            Log.d(VideoCaptureCamera2.TAG, "CameraPreviewSessionListener.onClosed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class CameraPreviewReaderListener implements ImageReader.OnImageAvailableListener {
        private CameraPreviewReaderListener() {
        }

        @Override // android.media.ImageReader.OnImageAvailableListener
        public void onImageAvailable(ImageReader imageReader) {
            if (VideoCaptureCamera2.this.mCameraState == VideoCapture.CameraState.STARTED) {
                try {
                    Image acquireLatestImage = imageReader.acquireLatestImage();
                    if (acquireLatestImage == null) {
                        if (acquireLatestImage != null) {
                            acquireLatestImage.close();
                        }
                    } else if (acquireLatestImage.getFormat() != 35 || acquireLatestImage.getPlanes().length != 3) {
                        String str = VideoCaptureCamera2.TAG;
                        Log.e(str, "Unexpected image format: " + acquireLatestImage.getFormat() + " or #planes: " + acquireLatestImage.getPlanes().length);
                        throw new IllegalStateException();
                    } else if (imageReader.getWidth() == acquireLatestImage.getWidth() && imageReader.getHeight() == acquireLatestImage.getHeight()) {
                        VideoCaptureCamera2.this.pYUVImage = VideoCaptureCamera2.this.YUV_420_888toNV21(acquireLatestImage);
                        VideoCaptureCamera2.this.onFrameAvailable();
                        if (acquireLatestImage != null) {
                            acquireLatestImage.close();
                        }
                    } else {
                        String str2 = VideoCaptureCamera2.TAG;
                        Log.e(str2, "ImageReader size (" + imageReader.getWidth() + "x" + imageReader.getHeight() + ") did not match Image size (" + acquireLatestImage.getWidth() + "x" + acquireLatestImage.getHeight() + ")");
                        throw new IllegalStateException();
                    }
                } catch (IllegalStateException e) {
                    Log.e(VideoCaptureCamera2.TAG, "acquireLatestImage():", e);
                }
            }
        }
    }

    private CameraCharacteristics getCameraCharacteristics(String str) {
        try {
            return mCameraManager.getCameraCharacteristics(str);
        } catch (CameraAccessException | AssertionError | IllegalArgumentException e) {
            Log.e(TAG, "getCameraCharacteristics: ", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createPreviewObjectsAndStartPreviewOrFail() {
        if (!createPreviewObjectsAndStartPreview()) {
            changeCameraStateAndNotify(VideoCapture.CameraState.STOPPED);
            Log.e(TAG, "Error starting or restarting preview");
        }
    }

    private boolean createPreviewObjectsAndStartPreview() {
        if (this.mCameraDevice == null) {
            return false;
        }
        this.mImageReader = ImageReader.newInstance(this.pCaptureFormat.getWidth(), this.pCaptureFormat.getHeight(), this.pCaptureFormat.getPixelFormat(), 2);
        this.mImageReader.setOnImageAvailableListener(new CameraPreviewReaderListener(), this.pChannelHandler);
        try {
            this.mPreviewRequestBuilder = this.mCameraDevice.createCaptureRequest(1);
            if (this.mPreviewRequestBuilder == null) {
                Log.e(TAG, "mPreviewRequestBuilder error");
                return false;
            }
            this.pPreviewSurfaceTexture = new SurfaceTexture(this.pPreviewTextureId);
            this.pPreviewSurfaceTexture.setDefaultBufferSize(this.mPreviewWidth, this.mPreviewHeight);
            this.mSurface = new Surface(this.pPreviewSurfaceTexture);
            this.mPreviewRequestBuilder.addTarget(this.mSurface);
            this.mPreviewRequestBuilder.addTarget(this.mImageReader.getSurface());
            configureCommonCaptureSettings(this.mPreviewRequestBuilder);
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(this.mSurface);
            arrayList.add(this.mImageReader.getSurface());
            this.mPreviewRequest = this.mPreviewRequestBuilder.build();
            try {
                if (this.mCameraState == VideoCapture.CameraState.CONFIGURING) {
                    this.mCameraDevice.createCaptureSession(arrayList, new CameraPreviewSessionListener(this.mPreviewRequest), null);
                }
                return true;
            } catch (CameraAccessException | IllegalArgumentException | SecurityException e) {
                Log.e(TAG, "createCaptureSession: ", e);
                return false;
            }
        } catch (CameraAccessException | IllegalArgumentException | SecurityException e2) {
            Log.e(TAG, "createCaptureRequest: ", e2);
            return false;
        }
    }

    private void configureCommonCaptureSettings(CaptureRequest.Builder builder) {
        builder.set(CaptureRequest.CONTROL_AF_MODE, 4);
        builder.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, this.mAeFpsRange);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeCameraStateAndNotify(VideoCapture.CameraState cameraState) {
        synchronized (this.mCameraStateLock) {
            this.mCameraState = cameraState;
            this.mCameraStateLock.notifyAll();
        }
    }

    private static Size findClosestSizeInArray(Size[] sizeArr, int i, int i2) {
        if (sizeArr == null) {
            return null;
        }
        Size size = null;
        int i3 = Filter.MAX;
        for (Size size2 : sizeArr) {
            int abs = (i > 0 ? Math.abs(size2.getWidth() - i) : 0) + (i2 > 0 ? Math.abs(size2.getHeight() - i2) : 0);
            if (abs < i3 && size2.getWidth() % 32 == 0) {
                size = size2;
                i3 = abs;
            }
        }
        if (i3 != Integer.MAX_VALUE) {
            return size;
        }
        Log.e(TAG, "Couldn't find resolution close to (" + i + "x" + i2 + ")");
        return null;
    }

    @Override // io.agora.capture.video.camera.VideoCapture
    protected int getNumberOfCameras() {
        try {
            return mCameraManager.getCameraIdList().length;
        } catch (CameraAccessException | AssertionError | SecurityException e) {
            Log.e(TAG, "getNumberOfCameras: getCameraIdList(): ", e);
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public VideoCaptureCamera2(Context context) {
        super(context);
        mCameraManager = (CameraManager) this.pContext.getSystemService("camera");
    }

    @Override // io.agora.capture.video.camera.VideoCapture
    public boolean allocate(int i, int i2, int i3, int i4) {
        String[] cameraIdList;
        Log.d(TAG, "allocate: requested width: " + i + " height: " + i2 + " fps: " + i3);
        this.curCameraFacing = i4;
        synchronized (this.mCameraStateLock) {
            boolean z = false;
            if (!(this.mCameraState == VideoCapture.CameraState.OPENING || this.mCameraState == VideoCapture.CameraState.CONFIGURING)) {
                try {
                    for (String str : mCameraManager.getCameraIdList()) {
                        if (!TextUtils.isEmpty(str)) {
                            Integer num = (Integer) getCameraCharacteristics(str).get(CameraCharacteristics.LENS_FACING);
                            if (this.curCameraFacing != 0 || num.intValue() != 0) {
                                if (this.curCameraFacing == 1 && num.intValue() == 1) {
                                    this.mCamera2Id = str;
                                    break;
                                }
                            } else {
                                this.mCamera2Id = str;
                                break;
                            }
                        }
                    }
                } catch (CameraAccessException e) {
                    e.printStackTrace();
                }
                CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mCamera2Id);
                Size findClosestSizeInArray = findClosestSizeInArray(((StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputSizes(35), i, i2);
                if (findClosestSizeInArray == null) {
                    Log.e(TAG, "No supported resolutions.");
                    return false;
                }
                Log.d(TAG, "allocate: matched (" + findClosestSizeInArray.getWidth() + " x " + findClosestSizeInArray.getHeight() + ")");
                this.mPreviewWidth = findClosestSizeInArray.getWidth();
                this.mPreviewHeight = findClosestSizeInArray.getHeight();
                List<Range> asList = Arrays.asList((Object[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES));
                if (asList.isEmpty()) {
                    Log.e(TAG, "No supported framerate ranges.");
                    return false;
                }
                ArrayList arrayList = new ArrayList(asList.size());
                int i5 = ((Integer) ((Range) asList.get(0)).getUpper()).intValue() > 1000 ? 1 : AidConstants.EVENT_REQUEST_STARTED;
                for (Range range : asList) {
                    arrayList.add(new VideoCapture.FrameRateRange(((Integer) range.getLower()).intValue() * i5, ((Integer) range.getUpper()).intValue() * i5));
                }
                VideoCapture.FrameRateRange closestFrameRateRange = getClosestFrameRateRange(arrayList, i3 * AidConstants.EVENT_REQUEST_STARTED);
                this.mAeFpsRange = new Range<>(Integer.valueOf(closestFrameRateRange.min / i5), Integer.valueOf(closestFrameRateRange.max / i5));
                Log.d(TAG, "allocate: fps set to [" + this.mAeFpsRange.getLower() + "-" + this.mAeFpsRange.getUpper() + "]");
                this.mPreviewWidth = findClosestSizeInArray.getWidth();
                this.mPreviewHeight = findClosestSizeInArray.getHeight();
                this.pCaptureFormat = new VideoCaptureFormat(findClosestSizeInArray.getWidth(), findClosestSizeInArray.getHeight(), closestFrameRateRange.max / i5, 35, 36197);
                this.pCameraNativeOrientation = ((Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
                if (((Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
                    z = true;
                }
                this.pInvertDeviceOrientationReadings = z;
                return true;
            }
            Log.e(TAG, "allocate() invoked while Camera is busy opening/configuring.");
            return false;
        }
    }

    @Override // io.agora.capture.video.camera.VideoCapture
    public void startCaptureMaybeAsync(boolean z) {
        String str = TAG;
        Log.d(str, "startCaptureMaybeAsync " + this.pPreviewTextureId);
        synchronized (this.mCameraStateLock) {
            if (this.mCameraState == VideoCapture.CameraState.STOPPING) {
                this.mPendingStartRequest = true;
            } else if (this.mCameraState == VideoCapture.CameraState.STOPPED) {
                this.mNeedsPreview = z;
                changeCameraStateAndNotify(VideoCapture.CameraState.OPENING);
                if (this.pPreviewTextureId == -1) {
                    this.pPreviewTextureId = GlUtil.createTextureObject(36197);
                }
                if (this.pPreviewTextureId != -1) {
                    startPreview();
                }
            }
        }
    }

    @Override // io.agora.capture.video.camera.VideoCapture
    protected void startPreview() {
        Log.d(TAG, "startPreview");
        try {
            mCameraManager.openCamera(this.mCamera2Id, new CameraStateListener(), this.pChannelHandler);
        } catch (CameraAccessException | IllegalArgumentException | SecurityException e) {
            Log.e(TAG, "allocate: manager.openCamera: ", e);
        }
    }

    @Override // io.agora.capture.video.camera.VideoCapture
    public void stopCaptureAndBlockUntilStopped() {
        Log.d(TAG, "stopCaptureAndBlockUntilStopped");
        synchronized (this.mCameraStateLock) {
            if (this.mCameraState == VideoCapture.CameraState.STOPPED || this.mCameraState == VideoCapture.CameraState.STOPPING) {
                Log.w(TAG, "Camera is already stopped.");
            } else if (!(this.mPreviewSession == null || this.mCameraDevice == null)) {
                this.mPreviewSession.close();
                this.mPreviewSession = null;
                this.mCameraDevice.close();
                changeCameraStateAndNotify(VideoCapture.CameraState.STOPPING);
            }
        }
    }

    @Override // io.agora.capture.video.camera.VideoCapture
    public void deallocate(boolean z) {
        String str = TAG;
        Log.d(str, "deallocate " + z);
        this.cameraSteady = false;
        stopCaptureAndBlockUntilStopped();
        if (this.pPreviewTextureId != -1) {
            GLES20.glDeleteTextures(1, new int[]{this.pPreviewTextureId}, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] YUV_420_888toNV21(Image image) {
        int i;
        int width = image.getWidth();
        int height = image.getHeight();
        int i2 = width * height;
        int i3 = i2 / 4;
        if (!(i2 == this.mImageYSize && i3 == this.mImageUVSize && this.mBuffer != null)) {
            this.mBuffer = new byte[(i3 * 2) + i2];
            this.mImageYSize = i2;
            this.mImageUVSize = i3;
        }
        ByteBuffer buffer = image.getPlanes()[0].getBuffer();
        ByteBuffer buffer2 = image.getPlanes()[1].getBuffer();
        ByteBuffer buffer3 = image.getPlanes()[2].getBuffer();
        int rowStride = image.getPlanes()[0].getRowStride();
        if (rowStride == width) {
            buffer.get(this.mBuffer, 0, i2);
            i = i2 + 0;
        } else {
            int i4 = width - rowStride;
            int i5 = 0;
            while (i5 < i2) {
                i4 += rowStride - width;
                buffer.position(i4);
                buffer.get(this.mBuffer, i5, width);
                i5 += width;
            }
            i = i5;
        }
        int rowStride2 = image.getPlanes()[2].getRowStride();
        int pixelStride = image.getPlanes()[2].getPixelStride();
        if (pixelStride == 2 && rowStride2 == width && buffer2.get(0) == buffer3.get(1)) {
            byte b = buffer3.get(1);
            buffer3.put(1, (byte) 0);
            if (buffer2.get(0) == 0) {
                buffer3.put(1, (byte) -1);
                if (buffer2.get(0) == 255) {
                    buffer3.put(1, b);
                    buffer3.get(this.mBuffer, i2, i3);
                    return this.mBuffer;
                }
            }
            buffer3.put(1, b);
        }
        for (int i6 = 0; i6 < height / 2; i6++) {
            for (int i7 = 0; i7 < width / 2; i7++) {
                int i8 = (i7 * pixelStride) + (i6 * rowStride2);
                int i9 = i + 1;
                this.mBuffer[i] = buffer3.get(i8);
                i = i9 + 1;
                this.mBuffer[i9] = buffer2.get(i8);
            }
        }
        return this.mBuffer;
    }
}
