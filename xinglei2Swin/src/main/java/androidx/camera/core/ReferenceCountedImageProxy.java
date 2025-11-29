package androidx.camera.core;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;

final class ReferenceCountedImageProxy extends ForwardingImageProxy {
    @GuardedBy("this")
    private int mReferenceCount = 1;

    ReferenceCountedImageProxy(ImageProxy imageProxy) {
        super(imageProxy);
    }

    @Nullable
    synchronized ImageProxy fork() {
        if (this.mReferenceCount <= 0) {
            return null;
        }
        this.mReferenceCount++;
        return new SingleCloseImageProxy(this);
    }

    public synchronized void close() {
        if (this.mReferenceCount > 0) {
            this.mReferenceCount--;
            if (this.mReferenceCount <= 0) {
                super.close();
            }
        }
    }

    synchronized int getReferenceCount() {
        return this.mReferenceCount;
    }
}
