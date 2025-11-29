package androidx.camera.core;

import androidx.camera.core.impl.utils.futures.AsyncFunction;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$ImageCapture$FwmdWImX9Ye3d0zGMvHct0lO2Xk implements AsyncFunction {
    private final /* synthetic */ ImageCapture f$0;
    private final /* synthetic */ ImageCaptureRequest f$1;

    public /* synthetic */ -$$Lambda$ImageCapture$FwmdWImX9Ye3d0zGMvHct0lO2Xk(ImageCapture imageCapture, ImageCaptureRequest imageCaptureRequest) {
        this.f$0 = imageCapture;
        this.f$1 = imageCaptureRequest;
    }

    public final ListenableFuture apply(Object obj) {
        return this.f$0.lambda$takePictureInternal$6$ImageCapture(this.f$1, (Void) obj);
    }
}
