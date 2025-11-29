package androidx.camera.core;

import androidx.camera.core.ImageCapture.AnonymousClass4;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$ImageCapture$4$MTDpzzYIsR_R-GpGEj2QXeu1160 implements Runnable {
    private final /* synthetic */ AnonymousClass4 f$0;
    private final /* synthetic */ ImageCaptureRequest f$1;
    private final /* synthetic */ Throwable f$2;

    public /* synthetic */ -$$Lambda$ImageCapture$4$MTDpzzYIsR_R-GpGEj2QXeu1160(AnonymousClass4 anonymousClass4, ImageCaptureRequest imageCaptureRequest, Throwable th) {
        this.f$0 = anonymousClass4;
        this.f$1 = imageCaptureRequest;
        this.f$2 = th;
    }

    public final void run() {
        this.f$0.lambda$onFailure$0$ImageCapture$4(this.f$1, this.f$2);
    }
}
