package androidx.camera.core;

import android.view.Surface;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.ForwardingImageProxy;
import androidx.camera.core.impl.ImageReaderProxy;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
final class QueuedImageReaderProxy implements ImageReaderProxy, ForwardingImageProxy.OnImageCloseListener {
    private final int mFormat;
    private final int mHeight;
    @GuardedBy("this")
    private final List<ImageProxy> mImages;
    private final int mMaxImages;
    @Nullable
    @GuardedBy("this")
    private Executor mOnImageAvailableExecutor;
    @Nullable
    @GuardedBy("this")
    private ImageReaderProxy.OnImageAvailableListener mOnImageAvailableListener;
    @GuardedBy("this")
    private final Surface mSurface;
    private final int mWidth;
    @GuardedBy("this")
    private final Set<ImageProxy> mAcquiredImages = new HashSet();
    @GuardedBy("this")
    private final Set<OnReaderCloseListener> mOnReaderCloseListeners = new HashSet();
    @GuardedBy("this")
    private int mCurrentPosition = 0;
    @GuardedBy("this")
    private boolean mClosed = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface OnReaderCloseListener {
        void onReaderClose(ImageReaderProxy imageReaderProxy);
    }

    QueuedImageReaderProxy(int i, int i2, int i3, int i4, Surface surface) {
        this.mWidth = i;
        this.mHeight = i2;
        this.mFormat = i3;
        this.mMaxImages = i4;
        this.mSurface = surface;
        this.mImages = new ArrayList(i4);
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    @Nullable
    public synchronized ImageProxy acquireLatestImage() {
        throwExceptionIfClosed();
        if (this.mImages.isEmpty()) {
            return null;
        }
        if (this.mCurrentPosition < this.mImages.size()) {
            ArrayList<ImageProxy> arrayList = new ArrayList();
            for (int i = 0; i < this.mImages.size() - 1; i++) {
                if (!this.mAcquiredImages.contains(this.mImages.get(i))) {
                    arrayList.add(this.mImages.get(i));
                }
            }
            for (ImageProxy imageProxy : arrayList) {
                imageProxy.close();
            }
            this.mCurrentPosition = this.mImages.size() - 1;
            List<ImageProxy> list = this.mImages;
            int i2 = this.mCurrentPosition;
            this.mCurrentPosition = i2 + 1;
            ImageProxy imageProxy2 = list.get(i2);
            this.mAcquiredImages.add(imageProxy2);
            return imageProxy2;
        }
        throw new IllegalStateException("Max images have already been acquired without close.");
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    @Nullable
    public synchronized ImageProxy acquireNextImage() {
        throwExceptionIfClosed();
        if (this.mImages.isEmpty()) {
            return null;
        }
        if (this.mCurrentPosition < this.mImages.size()) {
            List<ImageProxy> list = this.mImages;
            int i = this.mCurrentPosition;
            this.mCurrentPosition = i + 1;
            ImageProxy imageProxy = list.get(i);
            this.mAcquiredImages.add(imageProxy);
            return imageProxy;
        }
        throw new IllegalStateException("Max images have already been acquired without close.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void enqueueImage(ForwardingImageProxy forwardingImageProxy) {
        throwExceptionIfClosed();
        if (this.mImages.size() < this.mMaxImages) {
            this.mImages.add(forwardingImageProxy);
            forwardingImageProxy.addOnImageCloseListener(this);
            if (!(this.mOnImageAvailableListener == null || this.mOnImageAvailableExecutor == null)) {
                final ImageReaderProxy.OnImageAvailableListener onImageAvailableListener = this.mOnImageAvailableListener;
                this.mOnImageAvailableExecutor.execute(new Runnable() { // from class: androidx.camera.core.QueuedImageReaderProxy.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!QueuedImageReaderProxy.this.isClosed()) {
                            onImageAvailableListener.onImageAvailable(QueuedImageReaderProxy.this);
                        }
                    }
                });
            }
        } else {
            forwardingImageProxy.close();
        }
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public synchronized void close() {
        if (!this.mClosed) {
            this.mOnImageAvailableExecutor = null;
            this.mOnImageAvailableListener = null;
            for (ImageProxy imageProxy : new ArrayList(this.mImages)) {
                imageProxy.close();
            }
            this.mImages.clear();
            this.mClosed = true;
            notifyOnReaderCloseListeners();
        }
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public int getHeight() {
        throwExceptionIfClosed();
        return this.mHeight;
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public int getWidth() {
        throwExceptionIfClosed();
        return this.mWidth;
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public int getImageFormat() {
        throwExceptionIfClosed();
        return this.mFormat;
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public int getMaxImages() {
        throwExceptionIfClosed();
        return this.mMaxImages;
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    @NonNull
    public synchronized Surface getSurface() {
        throwExceptionIfClosed();
        return this.mSurface;
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public synchronized void setOnImageAvailableListener(@NonNull ImageReaderProxy.OnImageAvailableListener onImageAvailableListener, @NonNull Executor executor) {
        throwExceptionIfClosed();
        this.mOnImageAvailableListener = onImageAvailableListener;
        this.mOnImageAvailableExecutor = executor;
    }

    @Override // androidx.camera.core.ForwardingImageProxy.OnImageCloseListener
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

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean isClosed() {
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
        for (OnReaderCloseListener onReaderCloseListener : this.mOnReaderCloseListeners) {
            onReaderCloseListener.onReaderClose(this);
        }
    }
}
