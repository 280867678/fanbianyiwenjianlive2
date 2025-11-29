package androidx.camera.core;

import android.media.Image;
import android.media.ImageReader;
import android.view.Surface;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.ImageReaderProxy;
import androidx.camera.core.impl.ImageReaderProxy.OnImageAvailableListener;
import androidx.camera.core.impl.utils.MainThreadAsyncHandler;
import java.util.concurrent.Executor;

final class AndroidImageReaderProxy implements ImageReaderProxy {
    @GuardedBy("this")
    private final ImageReader mImageReader;

    AndroidImageReaderProxy(ImageReader imageReader) {
        this.mImageReader = imageReader;
    }

    @Nullable
    public synchronized ImageProxy acquireLatestImage() {
        Image acquireLatestImage;
        try {
            acquireLatestImage = this.mImageReader.acquireLatestImage();
        } catch (RuntimeException e) {
            if (isImageReaderContextNotInitializedException(e)) {
                acquireLatestImage = null;
            } else {
                throw e;
            }
        }
        if (acquireLatestImage == null) {
            return null;
        }
        return new AndroidImageProxy(acquireLatestImage);
    }

    @Nullable
    public synchronized ImageProxy acquireNextImage() {
        Image acquireNextImage;
        try {
            acquireNextImage = this.mImageReader.acquireNextImage();
        } catch (RuntimeException e) {
            if (isImageReaderContextNotInitializedException(e)) {
                acquireNextImage = null;
            } else {
                throw e;
            }
        }
        if (acquireNextImage == null) {
            return null;
        }
        return new AndroidImageProxy(acquireNextImage);
    }

    private boolean isImageReaderContextNotInitializedException(RuntimeException runtimeException) {
        return "ImageReaderContext is not initialized".equals(runtimeException.getMessage());
    }

    public synchronized void close() {
        this.mImageReader.close();
    }

    public synchronized int getHeight() {
        return this.mImageReader.getHeight();
    }

    public synchronized int getWidth() {
        return this.mImageReader.getWidth();
    }

    public synchronized int getImageFormat() {
        return this.mImageReader.getImageFormat();
    }

    public synchronized int getMaxImages() {
        return this.mImageReader.getMaxImages();
    }

    @NonNull
    public synchronized Surface getSurface() {
        return this.mImageReader.getSurface();
    }

    public synchronized void setOnImageAvailableListener(@NonNull final OnImageAvailableListener onImageAvailableListener, @NonNull final Executor executor) {
        this.mImageReader.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() {
            public void onImageAvailable(ImageReader imageReader) {
                executor.execute(new Runnable() {
                    public void run() {
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        onImageAvailableListener.onImageAvailable(AndroidImageReaderProxy.this);
                    }
                });
            }
        }, MainThreadAsyncHandler.getInstance());
    }
}
