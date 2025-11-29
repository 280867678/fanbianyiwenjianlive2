package androidx.camera.core;

import androidx.camera.core.impl.CameraCaptureResult;
import androidx.camera.core.impl.utils.futures.AsyncFunction;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$ImageCapture$titIgcLzCEMQ_nAX52EZpzdp7WA implements AsyncFunction {
    private final /* synthetic */ ImageCapture f$0;
    private final /* synthetic */ TakePictureState f$1;

    public /* synthetic */ -$$Lambda$ImageCapture$titIgcLzCEMQ_nAX52EZpzdp7WA(ImageCapture imageCapture, TakePictureState takePictureState) {
        this.f$0 = imageCapture;
        this.f$1 = takePictureState;
    }

    public final ListenableFuture apply(Object obj) {
        return this.f$0.lambda$preTakePicture$7$ImageCapture(this.f$1, (CameraCaptureResult) obj);
    }
}
