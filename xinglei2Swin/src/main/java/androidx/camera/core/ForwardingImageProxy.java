package androidx.camera.core;

import android.graphics.Rect;
import android.media.Image;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.ImageProxy.PlaneProxy;
import java.util.HashSet;
import java.util.Set;

abstract class ForwardingImageProxy implements ImageProxy {
    @GuardedBy("this")
    protected final ImageProxy mImage;
    @GuardedBy("this")
    private final Set<OnImageCloseListener> mOnImageCloseListeners = new HashSet();

    interface OnImageCloseListener {
        void onImageClose(ImageProxy imageProxy);
    }

    protected ForwardingImageProxy(ImageProxy imageProxy) {
        this.mImage = imageProxy;
    }

    public void close() {
        this.mImage.close();
        notifyOnImageCloseListeners();
    }

    @NonNull
    public synchronized Rect getCropRect() {
        return this.mImage.getCropRect();
    }

    public synchronized void setCropRect(@Nullable Rect rect) {
        this.mImage.setCropRect(rect);
    }

    public synchronized int getFormat() {
        return this.mImage.getFormat();
    }

    public synchronized int getHeight() {
        return this.mImage.getHeight();
    }

    public synchronized int getWidth() {
        return this.mImage.getWidth();
    }

    @NonNull
    public synchronized PlaneProxy[] getPlanes() {
        return this.mImage.getPlanes();
    }

    @NonNull
    public synchronized ImageInfo getImageInfo() {
        return this.mImage.getImageInfo();
    }

    @ExperimentalGetImage
    public synchronized Image getImage() {
        return this.mImage.getImage();
    }

    synchronized void addOnImageCloseListener(OnImageCloseListener onImageCloseListener) {
        this.mOnImageCloseListeners.add(onImageCloseListener);
    }

    protected void notifyOnImageCloseListeners() {
        synchronized (this) {
            Set<OnImageCloseListener> hashSet = new HashSet(this.mOnImageCloseListeners);
        }
        for (OnImageCloseListener onImageClose : hashSet) {
            onImageClose.onImageClose(this);
        }
    }
}
