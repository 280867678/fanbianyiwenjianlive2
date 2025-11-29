package androidx.camera.core;

import androidx.camera.core.ImageCapture.OnImageSavedCallback;
import androidx.camera.core.ImageCapture.OutputFileOptions;
import java.util.concurrent.Executor;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$ImageCapture$GKCJoIxQ7x6CHqe5VLbTJu0vu5E implements Runnable {
    private final /* synthetic */ ImageCapture f$0;
    private final /* synthetic */ OutputFileOptions f$1;
    private final /* synthetic */ Executor f$2;
    private final /* synthetic */ OnImageSavedCallback f$3;

    public /* synthetic */ -$$Lambda$ImageCapture$GKCJoIxQ7x6CHqe5VLbTJu0vu5E(ImageCapture imageCapture, OutputFileOptions outputFileOptions, Executor executor, OnImageSavedCallback onImageSavedCallback) {
        this.f$0 = imageCapture;
        this.f$1 = outputFileOptions;
        this.f$2 = executor;
        this.f$3 = onImageSavedCallback;
    }

    public final void run() {
        this.f$0.lambda$takePicture$4$ImageCapture(this.f$1, this.f$2, this.f$3);
    }
}
