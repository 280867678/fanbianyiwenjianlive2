package androidx.camera.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import android.util.Rational;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import androidx.camera.core.Camera;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.CameraX;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCapture.Builder;
import androidx.camera.core.ImageCapture.Metadata;
import androidx.camera.core.ImageCapture.OnImageCapturedCallback;
import androidx.camera.core.ImageCapture.OnImageSavedCallback;
import androidx.camera.core.ImageCapture.OutputFileOptions;
import androidx.camera.core.Preview;
import androidx.camera.core.UseCase;
import androidx.camera.core.VideoCapture;
import androidx.camera.core.VideoCapture.OnVideoSavedCallback;
import androidx.camera.core.ZoomState;
import androidx.camera.core.impl.LensFacingConverter;
import androidx.camera.core.impl.VideoCaptureConfig;
import androidx.camera.core.impl.utils.CameraOrientationUtil;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.FutureCallback;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.camera.view.CameraView.CaptureMode;
import androidx.core.util.Preconditions;
import androidx.lifecycle.Lifecycle.Event;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

final class CameraXModule {
    private static final Rational ASPECT_RATIO_16_9 = new Rational(16, 9);
    private static final Rational ASPECT_RATIO_3_4 = new Rational(3, 4);
    private static final Rational ASPECT_RATIO_4_3 = new Rational(4, 3);
    private static final Rational ASPECT_RATIO_9_16 = new Rational(9, 16);
    public static final String TAG = "CameraXModule";
    private static final float UNITY_ZOOM_SCALE = 1.0f;
    private static final float ZOOM_NOT_SUPPORTED = 1.0f;
    @Nullable
    Camera mCamera;
    @Nullable
    Integer mCameraLensFacing = Integer.valueOf(1);
    @Nullable
    ProcessCameraProvider mCameraProvider;
    private final CameraView mCameraView;
    private CaptureMode mCaptureMode = CaptureMode.IMAGE;
    @Nullable
    LifecycleOwner mCurrentLifecycle;
    private final LifecycleObserver mCurrentLifecycleObserver = new LifecycleObserver() {
        @OnLifecycleEvent(Event.ON_DESTROY)
        public void onDestroy(LifecycleOwner lifecycleOwner) {
            CameraXModule cameraXModule = CameraXModule.this;
            if (lifecycleOwner == cameraXModule.mCurrentLifecycle) {
                cameraXModule.clearCurrentLifecycle();
                CameraXModule.this.mPreview.setSurfaceProvider(null);
            }
        }
    };
    private int mFlash = 2;
    @Nullable
    private ImageCapture mImageCapture;
    private final Builder mImageCaptureBuilder;
    private long mMaxVideoDuration = -1;
    private long mMaxVideoSize = -1;
    @Nullable
    private LifecycleOwner mNewLifecycle;
    @Nullable
    Preview mPreview;
    private final Preview.Builder mPreviewBuilder;
    @Nullable
    private VideoCapture mVideoCapture;
    private final VideoCaptureConfig.Builder mVideoCaptureConfigBuilder;
    final AtomicBoolean mVideoIsRecording = new AtomicBoolean(false);

    public boolean isPaused() {
        return false;
    }

    CameraXModule(CameraView cameraView) {
        this.mCameraView = cameraView;
        Futures.addCallback(ProcessCameraProvider.getInstance(cameraView.getContext()), new FutureCallback<ProcessCameraProvider>() {
            @SuppressLint({"MissingPermission"})
            public void onSuccess(@Nullable ProcessCameraProvider processCameraProvider) {
                Preconditions.checkNotNull(processCameraProvider);
                CameraXModule cameraXModule = CameraXModule.this;
                cameraXModule.mCameraProvider = processCameraProvider;
                processCameraProvider = cameraXModule.mCurrentLifecycle;
                if (processCameraProvider != null) {
                    cameraXModule.bindToLifecycle(processCameraProvider);
                }
            }

            public void onFailure(Throwable th) {
                throw new RuntimeException("CameraX failed to initialize.", th);
            }
        }, CameraXExecutors.mainThreadExecutor());
        this.mPreviewBuilder = new Preview.Builder().setTargetName("Preview");
        this.mImageCaptureBuilder = new Builder().setTargetName("ImageCapture");
        this.mVideoCaptureConfigBuilder = new VideoCaptureConfig.Builder().setTargetName("VideoCapture");
    }

    @RequiresPermission("android.permission.CAMERA")
    void bindToLifecycle(LifecycleOwner lifecycleOwner) {
        this.mNewLifecycle = lifecycleOwner;
        if (getMeasuredWidth() > null && getMeasuredHeight() > null) {
            bindToLifecycleAfterViewMeasured();
        }
    }

    @RequiresPermission("android.permission.CAMERA")
    void bindToLifecycleAfterViewMeasured() {
        if (this.mNewLifecycle != null) {
            clearCurrentLifecycle();
            this.mCurrentLifecycle = this.mNewLifecycle;
            this.mNewLifecycle = null;
            if (this.mCurrentLifecycle.getLifecycle().getCurrentState() == State.DESTROYED) {
                this.mCurrentLifecycle = null;
                throw new IllegalArgumentException("Cannot bind to lifecycle in a destroyed state.");
            } else if (this.mCameraProvider != null) {
                Set availableCameraLensFacing = getAvailableCameraLensFacing();
                boolean isEmpty = availableCameraLensFacing.isEmpty();
                String str = TAG;
                if (isEmpty) {
                    Log.w(str, "Unable to bindToLifeCycle since no cameras available");
                    this.mCameraLensFacing = null;
                }
                Integer num = this.mCameraLensFacing;
                if (!(num == null || availableCameraLensFacing.contains(num))) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Camera does not exist with direction ");
                    stringBuilder.append(this.mCameraLensFacing);
                    Log.w(str, stringBuilder.toString());
                    this.mCameraLensFacing = (Integer) availableCameraLensFacing.iterator().next();
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Defaulting to primary camera with direction ");
                    stringBuilder2.append(this.mCameraLensFacing);
                    Log.w(str, stringBuilder2.toString());
                }
                if (this.mCameraLensFacing != null) {
                    Object obj;
                    Rational rational;
                    CameraSelector build;
                    if (getDisplayRotationDegrees() != 0) {
                        if (getDisplayRotationDegrees() != 180) {
                            obj = null;
                            if (getCaptureMode() != CaptureMode.IMAGE) {
                                this.mImageCaptureBuilder.setTargetAspectRatio(0);
                                rational = obj == null ? ASPECT_RATIO_3_4 : ASPECT_RATIO_4_3;
                            } else {
                                this.mImageCaptureBuilder.setTargetAspectRatio(1);
                                rational = obj == null ? ASPECT_RATIO_9_16 : ASPECT_RATIO_16_9;
                            }
                            this.mImageCaptureBuilder.setTargetRotation(getDisplaySurfaceRotation());
                            this.mImageCapture = this.mImageCaptureBuilder.build();
                            this.mVideoCaptureConfigBuilder.setTargetRotation(getDisplaySurfaceRotation());
                            this.mVideoCapture = this.mVideoCaptureConfigBuilder.build();
                            this.mPreviewBuilder.setTargetResolution(new Size(getMeasuredWidth(), (int) (((float) getMeasuredWidth()) / rational.floatValue())));
                            this.mPreview = this.mPreviewBuilder.build();
                            this.mPreview.setSurfaceProvider(this.mCameraView.getPreviewView().createSurfaceProvider(null));
                            build = new CameraSelector.Builder().requireLensFacing(this.mCameraLensFacing.intValue()).build();
                            if (getCaptureMode() == CaptureMode.IMAGE) {
                                this.mCamera = this.mCameraProvider.bindToLifecycle(this.mCurrentLifecycle, build, this.mImageCapture, this.mPreview);
                            } else if (getCaptureMode() != CaptureMode.VIDEO) {
                                this.mCamera = this.mCameraProvider.bindToLifecycle(this.mCurrentLifecycle, build, this.mVideoCapture, this.mPreview);
                            } else {
                                this.mCamera = this.mCameraProvider.bindToLifecycle(this.mCurrentLifecycle, build, this.mImageCapture, this.mVideoCapture, this.mPreview);
                            }
                            setZoomRatio(1.0f);
                            this.mCurrentLifecycle.getLifecycle().addObserver(this.mCurrentLifecycleObserver);
                            setFlash(getFlash());
                        }
                    }
                    obj = 1;
                    if (getCaptureMode() != CaptureMode.IMAGE) {
                        this.mImageCaptureBuilder.setTargetAspectRatio(1);
                        if (obj == null) {
                        }
                    } else {
                        this.mImageCaptureBuilder.setTargetAspectRatio(0);
                        if (obj == null) {
                        }
                    }
                    this.mImageCaptureBuilder.setTargetRotation(getDisplaySurfaceRotation());
                    this.mImageCapture = this.mImageCaptureBuilder.build();
                    this.mVideoCaptureConfigBuilder.setTargetRotation(getDisplaySurfaceRotation());
                    this.mVideoCapture = this.mVideoCaptureConfigBuilder.build();
                    this.mPreviewBuilder.setTargetResolution(new Size(getMeasuredWidth(), (int) (((float) getMeasuredWidth()) / rational.floatValue())));
                    this.mPreview = this.mPreviewBuilder.build();
                    this.mPreview.setSurfaceProvider(this.mCameraView.getPreviewView().createSurfaceProvider(null));
                    build = new CameraSelector.Builder().requireLensFacing(this.mCameraLensFacing.intValue()).build();
                    if (getCaptureMode() == CaptureMode.IMAGE) {
                        this.mCamera = this.mCameraProvider.bindToLifecycle(this.mCurrentLifecycle, build, this.mImageCapture, this.mPreview);
                    } else if (getCaptureMode() != CaptureMode.VIDEO) {
                        this.mCamera = this.mCameraProvider.bindToLifecycle(this.mCurrentLifecycle, build, this.mImageCapture, this.mVideoCapture, this.mPreview);
                    } else {
                        this.mCamera = this.mCameraProvider.bindToLifecycle(this.mCurrentLifecycle, build, this.mVideoCapture, this.mPreview);
                    }
                    setZoomRatio(1.0f);
                    this.mCurrentLifecycle.getLifecycle().addObserver(this.mCurrentLifecycleObserver);
                    setFlash(getFlash());
                }
            }
        }
    }

    public void open() {
        throw new UnsupportedOperationException("Explicit open/close of camera not yet supported. Use bindtoLifecycle() instead.");
    }

    public void close() {
        throw new UnsupportedOperationException("Explicit open/close of camera not yet supported. Use bindtoLifecycle() instead.");
    }

    public void takePicture(Executor executor, OnImageCapturedCallback onImageCapturedCallback) {
        if (this.mImageCapture != null) {
            if (getCaptureMode() == CaptureMode.VIDEO) {
                throw new IllegalStateException("Can not take picture under VIDEO capture mode.");
            } else if (onImageCapturedCallback != null) {
                this.mImageCapture.takePicture(executor, onImageCapturedCallback);
            } else {
                throw new IllegalArgumentException("OnImageCapturedCallback should not be empty");
            }
        }
    }

    public void takePicture(File file, Executor executor, OnImageSavedCallback onImageSavedCallback) {
        if (this.mImageCapture != null) {
            if (getCaptureMode() == CaptureMode.VIDEO) {
                throw new IllegalStateException("Can not take picture under VIDEO capture mode.");
            } else if (onImageSavedCallback != null) {
                Metadata metadata = new Metadata();
                Integer num = this.mCameraLensFacing;
                boolean z = num != null && num.intValue() == 0;
                metadata.setReversedHorizontal(z);
                this.mImageCapture.takePicture(new OutputFileOptions.Builder(file).setMetadata(metadata).build(), executor, onImageSavedCallback);
            } else {
                throw new IllegalArgumentException("OnImageSavedCallback should not be empty");
            }
        }
    }

    public void startRecording(File file, Executor executor, final OnVideoSavedCallback onVideoSavedCallback) {
        if (this.mVideoCapture != null) {
            if (getCaptureMode() == CaptureMode.IMAGE) {
                throw new IllegalStateException("Can not record video under IMAGE capture mode.");
            } else if (onVideoSavedCallback != null) {
                this.mVideoIsRecording.set(true);
                this.mVideoCapture.startRecording(file, executor, new OnVideoSavedCallback() {
                    public void onVideoSaved(@NonNull File file) {
                        CameraXModule.this.mVideoIsRecording.set(false);
                        onVideoSavedCallback.onVideoSaved(file);
                    }

                    public void onError(int i, @NonNull String str, @Nullable Throwable th) {
                        CameraXModule.this.mVideoIsRecording.set(false);
                        Log.e(CameraXModule.TAG, str, th);
                        onVideoSavedCallback.onError(i, str, th);
                    }
                });
            } else {
                throw new IllegalArgumentException("OnVideoSavedCallback should not be empty");
            }
        }
    }

    public void stopRecording() {
        VideoCapture videoCapture = this.mVideoCapture;
        if (videoCapture != null) {
            videoCapture.stopRecording();
        }
    }

    public boolean isRecording() {
        return this.mVideoIsRecording.get();
    }

    @SuppressLint({"MissingPermission"})
    public void setCameraLensFacing(@Nullable Integer num) {
        if (!Objects.equals(this.mCameraLensFacing, num)) {
            this.mCameraLensFacing = num;
            num = this.mCurrentLifecycle;
            if (num != null) {
                bindToLifecycle(num);
            }
        }
    }

    @RequiresPermission("android.permission.CAMERA")
    public boolean hasCameraWithLensFacing(int i) {
        try {
            return CameraX.getCameraWithLensFacing(i) != 0;
        } catch (int i2) {
            throw new IllegalStateException("Unable to query lens facing.", i2);
        }
    }

    @Nullable
    public Integer getLensFacing() {
        return this.mCameraLensFacing;
    }

    public void toggleCamera() {
        Set availableCameraLensFacing = getAvailableCameraLensFacing();
        if (!availableCameraLensFacing.isEmpty()) {
            Integer num = this.mCameraLensFacing;
            if (num == null) {
                setCameraLensFacing((Integer) availableCameraLensFacing.iterator().next());
            } else if (num.intValue() == 1 && availableCameraLensFacing.contains(Integer.valueOf(0))) {
                setCameraLensFacing(Integer.valueOf(0));
            } else {
                if (this.mCameraLensFacing.intValue() == 0 && availableCameraLensFacing.contains(Integer.valueOf(1))) {
                    setCameraLensFacing(Integer.valueOf(1));
                }
            }
        }
    }

    public float getZoomRatio() {
        Camera camera = this.mCamera;
        return camera != null ? ((ZoomState) camera.getCameraInfo().getZoomState().getValue()).getZoomRatio() : 1.0f;
    }

    public void setZoomRatio(float f) {
        Camera camera = this.mCamera;
        if (camera != null) {
            Futures.addCallback(camera.getCameraControl().setZoomRatio(f), new FutureCallback<Void>() {
                public void onSuccess(@Nullable Void voidR) {
                }

                public void onFailure(Throwable th) {
                    throw new RuntimeException(th);
                }
            }, CameraXExecutors.directExecutor());
        } else {
            Log.e(TAG, "Failed to set zoom ratio");
        }
    }

    public float getMinZoomRatio() {
        Camera camera = this.mCamera;
        return camera != null ? ((ZoomState) camera.getCameraInfo().getZoomState().getValue()).getMinZoomRatio() : 1.0f;
    }

    public float getMaxZoomRatio() {
        Camera camera = this.mCamera;
        return camera != null ? ((ZoomState) camera.getCameraInfo().getZoomState().getValue()).getMaxZoomRatio() : 1.0f;
    }

    public boolean isZoomSupported() {
        return getMaxZoomRatio() != 1.0f;
    }

    @SuppressLint({"MissingPermission"})
    private void rebindToLifecycle() {
        LifecycleOwner lifecycleOwner = this.mCurrentLifecycle;
        if (lifecycleOwner != null) {
            bindToLifecycle(lifecycleOwner);
        }
    }

    int getRelativeCameraOrientation(boolean z) {
        Camera camera = this.mCamera;
        if (camera == null) {
            return 0;
        }
        int sensorRotationDegrees = camera.getCameraInfo().getSensorRotationDegrees(getDisplaySurfaceRotation());
        return z ? (360 - sensorRotationDegrees) % 360 : sensorRotationDegrees;
    }

    public void invalidateView() {
        updateViewInfo();
    }

    void clearCurrentLifecycle() {
        if (!(this.mCurrentLifecycle == null || this.mCameraProvider == null)) {
            List arrayList = new ArrayList();
            UseCase useCase = this.mImageCapture;
            if (useCase != null && this.mCameraProvider.isBound(useCase)) {
                arrayList.add(this.mImageCapture);
            }
            useCase = this.mVideoCapture;
            if (useCase != null && this.mCameraProvider.isBound(useCase)) {
                arrayList.add(this.mVideoCapture);
            }
            useCase = this.mPreview;
            if (useCase != null && this.mCameraProvider.isBound(useCase)) {
                arrayList.add(this.mPreview);
            }
            if (!arrayList.isEmpty()) {
                this.mCameraProvider.unbind((UseCase[]) arrayList.toArray(new UseCase[0]));
            }
        }
        this.mCamera = null;
        this.mCurrentLifecycle = null;
    }

    private void updateViewInfo() {
        ImageCapture imageCapture = this.mImageCapture;
        if (imageCapture != null) {
            imageCapture.setCropAspectRatio(new Rational(getWidth(), getHeight()));
            this.mImageCapture.setTargetRotation(getDisplaySurfaceRotation());
        }
        VideoCapture videoCapture = this.mVideoCapture;
        if (videoCapture != null) {
            videoCapture.setTargetRotation(getDisplaySurfaceRotation());
        }
    }

    @RequiresPermission("android.permission.CAMERA")
    private Set<Integer> getAvailableCameraLensFacing() {
        Set<Integer> linkedHashSet = new LinkedHashSet(Arrays.asList(LensFacingConverter.values()));
        if (this.mCurrentLifecycle != null) {
            if (!hasCameraWithLensFacing(1)) {
                linkedHashSet.remove(Integer.valueOf(1));
            }
            if (!hasCameraWithLensFacing(0)) {
                linkedHashSet.remove(Integer.valueOf(0));
            }
        }
        return linkedHashSet;
    }

    public int getFlash() {
        return this.mFlash;
    }

    public void setFlash(int i) {
        this.mFlash = i;
        ImageCapture imageCapture = this.mImageCapture;
        if (imageCapture != null) {
            imageCapture.setFlashMode(i);
        }
    }

    public void enableTorch(boolean z) {
        Camera camera = this.mCamera;
        if (camera != null) {
            Futures.addCallback(camera.getCameraControl().enableTorch(z), new FutureCallback<Void>() {
                public void onSuccess(@Nullable Void voidR) {
                }

                public void onFailure(Throwable th) {
                    throw new RuntimeException(th);
                }
            }, CameraXExecutors.directExecutor());
        }
    }

    public boolean isTorchOn() {
        Camera camera = this.mCamera;
        boolean z = false;
        if (camera == null) {
            return false;
        }
        if (((Integer) camera.getCameraInfo().getTorchState().getValue()).intValue() == 1) {
            z = true;
        }
        return z;
    }

    public Context getContext() {
        return this.mCameraView.getContext();
    }

    public int getWidth() {
        return this.mCameraView.getWidth();
    }

    public int getHeight() {
        return this.mCameraView.getHeight();
    }

    public int getDisplayRotationDegrees() {
        return CameraOrientationUtil.surfaceRotationToDegrees(getDisplaySurfaceRotation());
    }

    protected int getDisplaySurfaceRotation() {
        return this.mCameraView.getDisplaySurfaceRotation();
    }

    private int getMeasuredWidth() {
        return this.mCameraView.getMeasuredWidth();
    }

    private int getMeasuredHeight() {
        return this.mCameraView.getMeasuredHeight();
    }

    @Nullable
    public Camera getCamera() {
        return this.mCamera;
    }

    @NonNull
    public CaptureMode getCaptureMode() {
        return this.mCaptureMode;
    }

    public void setCaptureMode(@NonNull CaptureMode captureMode) {
        this.mCaptureMode = captureMode;
        rebindToLifecycle();
    }

    public long getMaxVideoDuration() {
        return this.mMaxVideoDuration;
    }

    public void setMaxVideoDuration(long j) {
        this.mMaxVideoDuration = j;
    }

    public long getMaxVideoSize() {
        return this.mMaxVideoSize;
    }

    public void setMaxVideoSize(long j) {
        this.mMaxVideoSize = j;
    }
}
