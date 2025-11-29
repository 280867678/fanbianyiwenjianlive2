package androidx.camera.core;

import androidx.annotation.GuardedBy;

final class SingleCloseImageProxy extends ForwardingImageProxy {
    @GuardedBy("this")
    private boolean mClosed = null;

    SingleCloseImageProxy(ImageProxy imageProxy) {
        super(imageProxy);
    }

    public synchronized void close() {
        if (!this.mClosed) {
            this.mClosed = true;
            super.close();
        }
    }
}
