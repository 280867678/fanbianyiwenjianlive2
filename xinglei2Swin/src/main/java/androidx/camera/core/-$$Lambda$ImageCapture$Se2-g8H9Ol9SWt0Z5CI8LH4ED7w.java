package androidx.camera.core;

import androidx.camera.core.impl.ImageReaderProxy;
import androidx.camera.core.impl.ImageReaderProxy.OnImageAvailableListener;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$ImageCapture$Se2-g8H9Ol9SWt0Z5CI8LH4ED7w implements OnImageAvailableListener {
    private final /* synthetic */ ImageCapture f$0;
    private final /* synthetic */ ImageCaptureRequest f$1;

    public /* synthetic */ -$$Lambda$ImageCapture$Se2-g8H9Ol9SWt0Z5CI8LH4ED7w(ImageCapture imageCapture, ImageCaptureRequest imageCaptureRequest) {
        this.f$0 = imageCapture;
        this.f$1 = imageCaptureRequest;
    }

    public final void onImageAvailable(ImageReaderProxy imageReaderProxy) {
        this.f$0.lambda$takePictureInternal$5$ImageCapture(this.f$1, imageReaderProxy);
    }
}
