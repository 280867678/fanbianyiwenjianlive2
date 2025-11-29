package androidx.camera.core;

import androidx.annotation.NonNull;
import androidx.camera.core.impl.ImageReaderProxy;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.FutureCallback;
import androidx.camera.core.impl.utils.futures.Futures;

final class ImageAnalysisBlockingAnalyzer extends ImageAnalysisAbstractAnalyzer {
    ImageAnalysisBlockingAnalyzer() {
    }

    public void onImageAvailable(@NonNull ImageReaderProxy imageReaderProxy) {
        imageReaderProxy = imageReaderProxy.acquireNextImage();
        if (imageReaderProxy != null) {
            Futures.addCallback(analyzeImage(imageReaderProxy), new FutureCallback<Void>() {
                public void onSuccess(Void voidR) {
                }

                public void onFailure(Throwable th) {
                    imageReaderProxy.close();
                }
            }, CameraXExecutors.directExecutor());
        }
    }
}
