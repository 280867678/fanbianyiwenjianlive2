package androidx.camera.core;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$yfOD6i21YfFnMd1B6A6ekn93X8I implements Runnable {
    private final /* synthetic */ ImageCapture f$0;

    public /* synthetic */ -$$Lambda$yfOD6i21YfFnMd1B6A6ekn93X8I(ImageCapture imageCapture) {
        this.f$0 = imageCapture;
    }

    public final void run() {
        this.f$0.issueImageCaptureRequests();
    }
}
