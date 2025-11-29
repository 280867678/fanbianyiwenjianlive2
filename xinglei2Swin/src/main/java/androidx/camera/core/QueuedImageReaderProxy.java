package androidx.camera.core;

import android.view.Surface;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.ImageReaderProxy;
import androidx.camera.core.impl.ImageReaderProxy.OnImageAvailableListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

final class QueuedImageReaderProxy implements ImageReaderProxy, OnImageCloseListener {
    @GuardedBy("this")
    private final Set<ImageProxy> mAcquiredImages = new HashSet();
    @GuardedBy("this")
    private boolean mClosed;
    @GuardedBy("this")
    private int mCurrentPosition;
    private final int mFormat;
    private final int mHeight;
    @GuardedBy("this")
    private final List<ImageProxy> mImages;
    private final int mMaxImages;
    @GuardedBy("this")
    @Nullable
    private Executor mOnImageAvailableExecutor;
    @GuardedBy("this")
    @Nullable
    private OnImageAvailableListener mOnImageAvailableListener;
    @GuardedBy("this")
    private final Set<OnReaderCloseListener> mOnReaderCloseListeners = new HashSet();
    @GuardedBy("this")
    private final Surface mSurface;
    private final int mWidth;

    interface OnReaderCloseListener {
        void onReaderClose(ImageReaderProxy imageReaderProxy);
    }

    QueuedImageReaderProxy(int i, int i2, int i3, int i4, Surface surface) {
        this.mWidth = i;
        this.mHeight = i2;
        this.mFormat = i3;
        this.mMaxImages = i4;
        this.mSurface = surface;
        this.mImages = new ArrayList(i4);
        this.mCurrentPosition = 0;
        this.mClosed = false;
    }

    @Nullable
    public synchronized ImageProxy acquireLatestImage() {
        throwExceptionIfClosed();
        if (this.mImages.isEmpty()) {
            return null;
        }
        if (this.mCurrentPosition < this.mImages.size()) {
            int i;
            List<ImageProxy> arrayList = new ArrayList();
            for (i = 0; i < this.mImages.size() - 1; i++) {
                if (!this.mAcquiredImages.contains(this.mImages.get(i))) {
                    arrayList.add((ImageProxy) this.mImages.get(i));
                }
            }
            for (ImageProxy close : arrayList) {
                close.close();
            }
            this.mCurrentPosition = this.mImages.size() - 1;
            List list = this.mImages;
            i = this.mCurrentPosition;
            this.mCurrentPosition = i + 1;
            ImageProxy imageProxy = (ImageProxy) list.get(i);
            this.mAcquiredImages.add(imageProxy);
            return imageProxy;
        }
        throw new IllegalStateException("Max images have already been acquired without close.");
    }

    @Nullable
    public synchronized ImageProxy acquireNextImage() {
        throwExceptionIfClosed();
        if (this.mImages.isEmpty()) {
            return null;
        }
        if (this.mCurrentPosition < this.mImages.size()) {
            List list = this.mImages;
            int i = this.mCurrentPosition;
            this.mCurrentPosition = i + 1;
            ImageProxy imageProxy = (ImageProxy) list.get(i);
            this.mAcquiredImages.add(imageProxy);
            return imageProxy;
        }
        throw new IllegalStateException("Max images have already been acquired without close.");
    }

    synchronized void enqueueImage(ForwardingImageProxy forwardingImageProxy) {
        throwExceptionIfClosed();
        if (this.mImages.size() < this.mMaxImages) {
            this.mImages.add(forwardingImageProxy);
            forwardingImageProxy.addOnImageCloseListener(this);
            if (!(this.mOnImageAvailableListener == null || this.mOnImageAvailableExecutor == null)) {
                forwardingImageProxy = this.mOnImageAvailableListener;
                this.mOnImageAvailableExecutor.execute(new Runnable() {
                    public void run() {
                        if (!QueuedImageReaderProxy.this.isClosed()) {
                            forwardingImageProxy.onImageAvailable(QueuedImageReaderProxy.this);
                        }
                    }
                });
            }
        } else {
            forwardingImageProxy.close();
        }
    }

    public synchronized void close() {
        if (!this.mClosed) {
            this.mOnImageAvailableExecutor = null;
            this.mOnImageAvailableListener = null;
            for (ImageProxy close : new ArrayList(this.mImages)) {
                close.close();
            }
            this.mImages.clear();
            this.mClosed = true;
            notifyOnReaderCloseListeners();
        }
    }

    public int getHeight() {
        throwExceptionIfClosed();
        return this.mHeight;
    }

    public int getWidth() {
        throwExceptionIfClosed();
        return this.mWidth;
    }

    public int getImageFormat() {
        throwExceptionIfClosed();
        return this.mFormat;
    }

    public int getMaxImages() {
        throwExceptionIfClosed();
        return this.mMaxImages;
    }

    @NonNull
    public synchronized Surface getSurface() {
        throwExceptionIfClosed();
        return this.mSurface;
    }

    public synchronized void setOnImageAvailableListener(@NonNull OnImageAvailableListener onImageAvailableListener, @NonNull Executor executor) {
        throwExceptionIfClosed();
        this.mOnImageAvailableListener = onImageAvailableListener;
        this.mOnImageAvailableExecutor = executor;
    }

    public synchronized void onImageClose(ImageProxy imageProxy) {
        int indexOf = this.mImages.indexOf(imageProxy);
        if (indexOf >= 0) {
            this.mImages.remove(indexOf);
            if (indexOf <= this.mCurrentPosition) {
                this.mCurrentPosition--;
            }
        }
        this.mAcquiredImages.remove(imageProxy);
    }

    synchronized int getCurrentImages() {
        throwExceptionIfClosed();
        return this.mImages.size();
    }

    synchronized boolean isClosed() {
        return this.mClosed;
    }

    synchronized void addOnReaderCloseListener(OnReaderCloseListener onReaderCloseListener) {
        this.mOnReaderCloseListeners.add(onReaderCloseListener);
    }

    private synchronized void throwExceptionIfClosed() {
        if (this.mClosed) {
            throw new IllegalStateException("This reader is already closed.");
        }
    }

    private synchronized void notifyOnReaderCloseListeners() {
        for (OnReaderCloseListener onReaderClose : this.mOnReaderCloseListeners) {
            onReaderClose.onReaderClose(this);
        }
    }
}
