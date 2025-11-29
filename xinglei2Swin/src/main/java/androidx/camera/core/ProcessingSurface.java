package androidx.camera.core;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.CameraCaptureCallback;
import androidx.camera.core.impl.CaptureProcessor;
import androidx.camera.core.impl.CaptureStage;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.ImageReaderProxy;
import androidx.camera.core.impl.ImageReaderProxy.OnImageAvailableListener;
import androidx.camera.core.impl.SingleImageProxyBundle;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.FutureCallback;
import androidx.camera.core.impl.utils.futures.Futures;
import com.google.common.util.concurrent.ListenableFuture;

final class ProcessingSurface extends DeferrableSurface {
    private static final int MAX_IMAGES = 2;
    private static final String TAG = "ProcessingSurfaceTextur";
    private final CameraCaptureCallback mCameraCaptureCallback;
    @GuardedBy("mLock")
    @NonNull
    final CaptureProcessor mCaptureProcessor;
    final CaptureStage mCaptureStage;
    private final Handler mImageReaderHandler;
    @GuardedBy("mLock")
    final MetadataImageReader mInputImageReader;
    @GuardedBy("mLock")
    final Surface mInputSurface;
    final Object mLock = new Object();
    private final DeferrableSurface mOutputDeferrableSurface;
    @GuardedBy("mLock")
    boolean mReleased = false;
    @NonNull
    private final Size mResolution;
    private final OnImageAvailableListener mTransformedListener = new OnImageAvailableListener() {
        public void onImageAvailable(@NonNull ImageReaderProxy imageReaderProxy) {
            synchronized (ProcessingSurface.this.mLock) {
                ProcessingSurface.this.imageIncoming(imageReaderProxy);
            }
        }
    };

    ProcessingSurface(int i, int i2, int i3, @Nullable Handler handler, @NonNull CaptureStage captureStage, @NonNull CaptureProcessor captureProcessor, @NonNull DeferrableSurface deferrableSurface) {
        this.mResolution = new Size(i, i2);
        if (handler != null) {
            this.mImageReaderHandler = handler;
        } else {
            handler = Looper.myLooper();
            if (handler != null) {
                this.mImageReaderHandler = new Handler(handler);
            } else {
                throw new IllegalStateException("Creating a ProcessingSurface requires a non-null Handler, or be created  on a thread with a Looper.");
            }
        }
        handler = CameraXExecutors.newHandlerExecutor(this.mImageReaderHandler);
        this.mInputImageReader = new MetadataImageReader(i, i2, i3, 2);
        this.mInputImageReader.setOnImageAvailableListener(this.mTransformedListener, handler);
        this.mInputSurface = this.mInputImageReader.getSurface();
        this.mCameraCaptureCallback = this.mInputImageReader.getCameraCaptureCallback();
        this.mCaptureProcessor = captureProcessor;
        this.mCaptureProcessor.onResolutionUpdate(this.mResolution);
        this.mCaptureStage = captureStage;
        this.mOutputDeferrableSurface = deferrableSurface;
        Futures.addCallback(deferrableSurface.getSurface(), new FutureCallback<Surface>() {
            public void onSuccess(@Nullable Surface surface) {
                synchronized (ProcessingSurface.this.mLock) {
                    ProcessingSurface.this.mCaptureProcessor.onOutputSurface(surface, 1);
                }
            }

            public void onFailure(Throwable th) {
                Log.e(ProcessingSurface.TAG, "Failed to extract Listenable<Surface>.", th);
            }
        }, CameraXExecutors.directExecutor());
        getTerminationFuture().addListener(new -$$Lambda$ProcessingSurface$fleJ7Fv2BvhRan9diypF10B_VWk(), CameraXExecutors.directExecutor());
    }

    @NonNull
    public ListenableFuture<Surface> provideSurface() {
        return Futures.immediateFuture(this.mInputSurface);
    }

    @Nullable
    CameraCaptureCallback getCameraCaptureCallback() {
        CameraCaptureCallback cameraCaptureCallback;
        synchronized (this.mLock) {
            if (this.mReleased) {
                throw new IllegalStateException("ProcessingSurface already released!");
            }
            cameraCaptureCallback = this.mCameraCaptureCallback;
        }
        return cameraCaptureCallback;
    }

    private void release() {
        synchronized (this.mLock) {
            if (this.mReleased) {
                return;
            }
            this.mInputImageReader.close();
            this.mInputSurface.release();
            this.mOutputDeferrableSurface.close();
            this.mReleased = true;
        }
    }

    @GuardedBy("mLock")
    void imageIncoming(ImageReaderProxy imageReaderProxy) {
        String str = TAG;
        if (!this.mReleased) {
            ImageProxy imageProxy = null;
            try {
                imageProxy = imageReaderProxy.acquireNextImage();
            } catch (ImageReaderProxy imageReaderProxy2) {
                Log.e(str, "Failed to acquire next image.", imageReaderProxy2);
            }
            if (imageProxy != null) {
                imageReaderProxy2 = imageProxy.getImageInfo();
                if (imageReaderProxy2 == null) {
                    imageProxy.close();
                    return;
                }
                imageReaderProxy2 = imageReaderProxy2.getTag();
                if (imageReaderProxy2 == null) {
                    imageProxy.close();
                } else if (imageReaderProxy2 instanceof Integer) {
                    Integer num = (Integer) imageReaderProxy2;
                    if (this.mCaptureStage.getId() != num.intValue()) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("ImageProxyBundle does not contain this id: ");
                        stringBuilder.append(num);
                        Log.w(str, stringBuilder.toString());
                        imageProxy.close();
                    } else {
                        imageReaderProxy2 = new SingleImageProxyBundle(imageProxy);
                        this.mCaptureProcessor.process(imageReaderProxy2);
                        imageReaderProxy2.close();
                    }
                } else {
                    imageProxy.close();
                }
            }
        }
    }
}
