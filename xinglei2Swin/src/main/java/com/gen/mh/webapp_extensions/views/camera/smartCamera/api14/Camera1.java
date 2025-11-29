package com.gen.mh.webapp_extensions.views.camera.smartCamera.api14;

import android.annotation.SuppressLint;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.hardware.Camera.CameraInfo;
import android.hardware.Camera.Parameters;
import android.hardware.Camera.Size;
import android.view.SurfaceHolder;
import androidx.collection.SparseArrayCompat;
import com.gen.mh.webapp_extensions.views.camera.smartCamera.AspectRatio;
import com.gen.mh.webapp_extensions.views.camera.smartCamera.CameraViewImpl;
import com.gen.mh.webapp_extensions.views.camera.smartCamera.CameraViewImpl.Callback;
import com.gen.mh.webapp_extensions.views.camera.smartCamera.Constants;
import com.gen.mh.webapp_extensions.views.camera.smartCamera.PreviewImpl;
import com.gen.mh.webapp_extensions.views.camera.smartCamera.SizeMap;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.DebugKt;

public class Camera1 extends CameraViewImpl {
    private static final SparseArrayCompat<String> FLASH_MODES = new SparseArrayCompat();
    private final AtomicBoolean isPictureCaptureInProgress = new AtomicBoolean(false);
    private AspectRatio mAspectRatio;
    private boolean mAutoFocus;
    Camera mCamera;
    private int mCameraId;
    private final CameraInfo mCameraInfo = new CameraInfo();
    private Parameters mCameraParameters;
    private int mDisplayOrientation;
    private int mFacing;
    private int mFlash;
    private final SizeMap mPictureSizes = new SizeMap();
    private final SizeMap mPreviewSizes = new SizeMap();
    private boolean mShowingPreview;

    private boolean isLandscape(int i) {
        if (i != 90) {
            if (i != 270) {
                return false;
            }
        }
        return true;
    }

    static {
        FLASH_MODES.put(0, DebugKt.DEBUG_PROPERTY_VALUE_OFF);
        FLASH_MODES.put(1, DebugKt.DEBUG_PROPERTY_VALUE_ON);
        FLASH_MODES.put(2, "torch");
        FLASH_MODES.put(3, DebugKt.DEBUG_PROPERTY_VALUE_AUTO);
        FLASH_MODES.put(4, "red-eye");
    }

    public Camera1(Callback callback, PreviewImpl previewImpl) {
        super(callback, previewImpl);
        previewImpl.setCallback(new PreviewImpl.Callback() {
            public void onSurfaceChanged() {
                Camera1 camera1 = Camera1.this;
                if (camera1.mCamera != null) {
                    try {
                        camera1.setUpPreview();
                        Camera1.this.adjustCameraParameters();
                    } catch (RuntimeException e) {
                        e.printStackTrace();
                    }
                }
            }
        });
    }

    public boolean start() {
        chooseCamera();
        openCamera();
        if (this.mPreview.isReady()) {
            setUpPreview();
        }
        this.mShowingPreview = true;
        this.mCamera.startPreview();
        return true;
    }

    public void stop() {
        Camera camera = this.mCamera;
        if (camera != null) {
            camera.stopPreview();
        }
        this.mShowingPreview = false;
        releaseCamera();
    }

    @SuppressLint({"NewApi"})
    public void setUpPreview() throws RuntimeException {
        try {
            if (this.mPreview.getOutputClass() == SurfaceHolder.class) {
                this.mCamera.setPreviewDisplay(this.mPreview.getSurfaceHolder());
            } else {
                this.mCamera.setPreviewTexture((SurfaceTexture) this.mPreview.getSurfaceTexture());
            }
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public boolean isCameraOpened() {
        return this.mCamera != null;
    }

    public void setFacing(int i) {
        if (this.mFacing != i) {
            this.mFacing = i;
            if (isCameraOpened() != 0) {
                stop();
                start();
            }
        }
    }

    public int getFacing() {
        return this.mFacing;
    }

    public Set<AspectRatio> getSupportedAspectRatios() {
        SizeMap sizeMap = this.mPreviewSizes;
        for (AspectRatio aspectRatio : sizeMap.ratios()) {
            if (this.mPictureSizes.sizes(aspectRatio) == null) {
                sizeMap.remove(aspectRatio);
            }
        }
        return sizeMap.ratios();
    }

    public boolean setAspectRatio(AspectRatio aspectRatio) {
        if (this.mAspectRatio != null) {
            if (isCameraOpened()) {
                if (this.mAspectRatio.equals(aspectRatio)) {
                    return null;
                }
                if (this.mPreviewSizes.sizes(aspectRatio) != null) {
                    this.mAspectRatio = aspectRatio;
                    adjustCameraParameters();
                    return true;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(aspectRatio);
                stringBuilder.append(" is not supported");
                throw new UnsupportedOperationException(stringBuilder.toString());
            }
        }
        this.mAspectRatio = aspectRatio;
        return true;
    }

    public AspectRatio getAspectRatio() {
        return this.mAspectRatio;
    }

    public void setAutoFocus(boolean z) {
        if (this.mAutoFocus != z && setAutoFocusInternal(z)) {
            this.mCamera.setParameters(this.mCameraParameters);
        }
    }

    public boolean getAutoFocus() {
        if (!isCameraOpened()) {
            return this.mAutoFocus;
        }
        String focusMode = this.mCameraParameters.getFocusMode();
        boolean z = focusMode != null && focusMode.contains("continuous");
        return z;
    }

    public void setFlash(int i) {
        if (!(i == this.mFlash || setFlashInternal(i) == 0)) {
            this.mCamera.setParameters(this.mCameraParameters);
        }
    }

    public int getFlash() {
        return this.mFlash;
    }

    public void takePicture() {
        if (!isCameraOpened()) {
            throw new IllegalStateException("Camera is not ready. Call start() before takePicture().");
        } else if (getAutoFocus()) {
            this.mCamera.cancelAutoFocus();
            this.mCamera.autoFocus(new Camera1$2(this));
        } else {
            takePictureInternal();
        }
    }

    void takePictureInternal() {
        if (!this.isPictureCaptureInProgress.getAndSet(true)) {
            this.mCamera.takePicture(null, null, null, new Camera1$3(this));
        }
    }

    public void setDisplayOrientation(int i) {
        if (this.mDisplayOrientation != i) {
            this.mDisplayOrientation = i;
            if (isCameraOpened()) {
                this.mCameraParameters.setRotation(calcCameraRotation(i));
                this.mCamera.setParameters(this.mCameraParameters);
                this.mCamera.setDisplayOrientation(calcDisplayOrientation(i));
            }
        }
    }

    private void chooseCamera() {
        int numberOfCameras = Camera.getNumberOfCameras();
        for (int i = 0; i < numberOfCameras; i++) {
            Camera.getCameraInfo(i, this.mCameraInfo);
            if (this.mCameraInfo.facing == this.mFacing) {
                this.mCameraId = i;
                return;
            }
        }
        this.mCameraId = -1;
    }

    private void openCamera() {
        if (this.mCamera != null) {
            releaseCamera();
        }
        this.mCamera = Camera.open(this.mCameraId);
        this.mCameraParameters = this.mCamera.getParameters();
        this.mPreviewSizes.clear();
        for (Size size : this.mCameraParameters.getSupportedPreviewSizes()) {
            this.mPreviewSizes.add(new com.gen.mh.webapp_extensions.views.camera.smartCamera.Size(size.width, size.height));
        }
        this.mPictureSizes.clear();
        for (Size size2 : this.mCameraParameters.getSupportedPictureSizes()) {
            this.mPictureSizes.add(new com.gen.mh.webapp_extensions.views.camera.smartCamera.Size(size2.width, size2.height));
        }
        if (this.mAspectRatio == null) {
            this.mAspectRatio = Constants.DEFAULT_ASPECT_RATIO;
        }
        adjustCameraParameters();
        this.mCamera.setDisplayOrientation(calcDisplayOrientation(this.mDisplayOrientation));
        this.mCallback.onCameraOpened();
    }

    private AspectRatio chooseAspectRatio() {
        AspectRatio aspectRatio = null;
        for (AspectRatio aspectRatio2 : this.mPreviewSizes.ratios()) {
            if (aspectRatio2.equals(Constants.DEFAULT_ASPECT_RATIO)) {
                break;
            }
        }
        return aspectRatio2;
    }

    void adjustCameraParameters() {
        SortedSet sizes = this.mPreviewSizes.sizes(this.mAspectRatio);
        if (sizes == null) {
            this.mAspectRatio = chooseAspectRatio();
            sizes = this.mPreviewSizes.sizes(this.mAspectRatio);
        }
        com.gen.mh.webapp_extensions.views.camera.smartCamera.Size chooseOptimalSize = chooseOptimalSize(sizes);
        com.gen.mh.webapp_extensions.views.camera.smartCamera.Size size = (com.gen.mh.webapp_extensions.views.camera.smartCamera.Size) this.mPictureSizes.sizes(this.mAspectRatio).last();
        if (this.mShowingPreview) {
            this.mCamera.stopPreview();
        }
        this.mCameraParameters.setPreviewSize(chooseOptimalSize.getWidth(), chooseOptimalSize.getHeight());
        this.mCameraParameters.setPictureSize(size.getWidth(), size.getHeight());
        this.mCameraParameters.setRotation(calcCameraRotation(this.mDisplayOrientation));
        setAutoFocusInternal(this.mAutoFocus);
        setFlashInternal(this.mFlash);
        this.mCamera.setParameters(this.mCameraParameters);
        if (this.mShowingPreview) {
            this.mCamera.startPreview();
        }
    }

    private com.gen.mh.webapp_extensions.views.camera.smartCamera.Size chooseOptimalSize(SortedSet<com.gen.mh.webapp_extensions.views.camera.smartCamera.Size> sortedSet) {
        if (!this.mPreview.isReady()) {
            return (com.gen.mh.webapp_extensions.views.camera.smartCamera.Size) sortedSet.first();
        }
        int width = this.mPreview.getWidth();
        int height = this.mPreview.getHeight();
        if (isLandscape(this.mDisplayOrientation)) {
            int i = height;
            height = width;
            width = i;
        }
        com.gen.mh.webapp_extensions.views.camera.smartCamera.Size size = null;
        for (com.gen.mh.webapp_extensions.views.camera.smartCamera.Size size2 : sortedSet) {
            if (width <= size2.getWidth() && r1 <= size2.getHeight()) {
                break;
            }
        }
        return size2;
    }

    private void releaseCamera() {
        Camera camera = this.mCamera;
        if (camera != null) {
            camera.release();
            this.mCamera = null;
            this.mCallback.onCameraClosed();
        }
    }

    private int calcDisplayOrientation(int i) {
        CameraInfo cameraInfo = this.mCameraInfo;
        if (cameraInfo.facing == 1) {
            return (360 - ((cameraInfo.orientation + i) % 360)) % 360;
        }
        return ((cameraInfo.orientation - i) + 360) % 360;
    }

    private int calcCameraRotation(int i) {
        CameraInfo cameraInfo = this.mCameraInfo;
        if (cameraInfo.facing == 1) {
            return (cameraInfo.orientation + i) % 360;
        }
        return ((this.mCameraInfo.orientation + i) + (isLandscape(i) ? 180 : 0)) % 360;
    }

    private boolean setAutoFocusInternal(boolean z) {
        this.mAutoFocus = z;
        if (!isCameraOpened()) {
            return false;
        }
        List supportedFocusModes = this.mCameraParameters.getSupportedFocusModes();
        if (z) {
            z = "continuous-picture";
            if (supportedFocusModes.contains(z)) {
                this.mCameraParameters.setFocusMode(z);
                return true;
            }
        }
        z = "fixed";
        if (supportedFocusModes.contains(z)) {
            this.mCameraParameters.setFocusMode(z);
        } else {
            z = "infinity";
            if (supportedFocusModes.contains(z)) {
                this.mCameraParameters.setFocusMode(z);
            } else {
                this.mCameraParameters.setFocusMode((String) supportedFocusModes.get(0));
            }
        }
        return true;
    }

    private boolean setFlashInternal(int i) {
        if (isCameraOpened()) {
            List supportedFlashModes = this.mCameraParameters.getSupportedFlashModes();
            String str = (String) FLASH_MODES.get(i);
            if (supportedFlashModes == null || !supportedFlashModes.contains(str)) {
                String str2 = (String) FLASH_MODES.get(this.mFlash);
                if (supportedFlashModes != null) {
                    if (supportedFlashModes.contains(str2) != 0) {
                        return false;
                    }
                }
                this.mCameraParameters.setFlashMode(DebugKt.DEBUG_PROPERTY_VALUE_OFF);
                this.mFlash = 0;
                return true;
            }
            this.mCameraParameters.setFlashMode(str);
            this.mFlash = i;
            return true;
        }
        this.mFlash = i;
        return false;
    }
}
