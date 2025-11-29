package androidx.camera.core;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.camera.core.impl.ImageReaderProxy;
import androidx.camera.core.impl.ImageReaderProxy.OnImageAvailableListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

final class ForwardingImageReaderListener implements OnImageAvailableListener {
    @GuardedBy("this")
    private final List<QueuedImageReaderProxy> mImageReaders;

    ForwardingImageReaderListener(List<QueuedImageReaderProxy> list) {
        this.mImageReaders = Collections.unmodifiableList(new ArrayList(list));
    }

    public synchronized void onImageAvailable(@NonNull ImageReaderProxy imageReaderProxy) {
        imageReaderProxy = imageReaderProxy.acquireNextImage();
        if (imageReaderProxy != null) {
            ReferenceCountedImageProxy referenceCountedImageProxy = new ReferenceCountedImageProxy(imageReaderProxy);
            for (QueuedImageReaderProxy queuedImageReaderProxy : this.mImageReaders) {
                synchronized (queuedImageReaderProxy) {
                    if (!queuedImageReaderProxy.isClosed()) {
                        queuedImageReaderProxy.enqueueImage(ImageProxyDownsampler.downsample(referenceCountedImageProxy.fork(), queuedImageReaderProxy.getWidth(), queuedImageReaderProxy.getHeight(), DownsamplingMethod.AVERAGING));
                    }
                }
            }
            referenceCountedImageProxy.close();
        }
    }
}
