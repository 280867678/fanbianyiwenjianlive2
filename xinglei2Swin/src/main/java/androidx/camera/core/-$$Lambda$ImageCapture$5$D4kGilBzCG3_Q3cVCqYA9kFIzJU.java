package androidx.camera.core;

import androidx.camera.core.ImageCapture.AnonymousClass5;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$ImageCapture$5$D4kGilBzCG3_Q3cVCqYA9kFIzJU implements Runnable {
    private final /* synthetic */ AnonymousClass5 f$0;
    private final /* synthetic */ ImageProxy f$1;

    public /* synthetic */ -$$Lambda$ImageCapture$5$D4kGilBzCG3_Q3cVCqYA9kFIzJU(AnonymousClass5 anonymousClass5, ImageProxy imageProxy) {
        this.f$0 = anonymousClass5;
        this.f$1 = imageProxy;
    }

    public final void run() {
        this.f$0.lambda$onImageClose$0$ImageCapture$5(this.f$1);
    }
}
