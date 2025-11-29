package androidx.camera.core;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
final class ReferenceCountedImageProxy extends ForwardingImageProxy {
    @GuardedBy("this")
    private int mReferenceCount = 1;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ReferenceCountedImageProxy(ImageProxy imageProxy) {
        super(imageProxy);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public synchronized ImageProxy fork() {
        if (this.mReferenceCount <= 0) {
            return null;
        }
        this.mReferenceCount++;
        return new SingleCloseImageProxy(this);
    }

    @Override // androidx.camera.core.ForwardingImageProxy, androidx.camera.core.ImageProxy, java.lang.AutoCloseable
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
