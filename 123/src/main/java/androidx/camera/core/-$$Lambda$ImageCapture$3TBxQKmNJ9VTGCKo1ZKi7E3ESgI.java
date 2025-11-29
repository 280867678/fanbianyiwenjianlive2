package androidx.camera.core;

import androidx.camera.core.ImageCapture.OnImageCapturedCallback;
import java.util.concurrent.Executor;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$ImageCapture$3TBxQKmNJ9VTGCKo1ZKi7E3ESgI implements Runnable {
    private final /* synthetic */ ImageCapture f$0;
    private final /* synthetic */ Executor f$1;
    private final /* synthetic */ OnImageCapturedCallback f$2;

    public /* synthetic */ -$$Lambda$ImageCapture$3TBxQKmNJ9VTGCKo1ZKi7E3ESgI(ImageCapture imageCapture, Executor executor, OnImageCapturedCallback onImageCapturedCallback) {
        this.f$0 = imageCapture;
        this.f$1 = executor;
        this.f$2 = onImageCapturedCallback;
    }

    public final void run() {
        this.f$0.lambda$takePicture$3$ImageCapture(this.f$1, this.f$2);
    }
}
