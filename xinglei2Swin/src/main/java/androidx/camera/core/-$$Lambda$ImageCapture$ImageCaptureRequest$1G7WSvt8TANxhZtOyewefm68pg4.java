package androidx.camera.core;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$ImageCapture$ImageCaptureRequest$1G7WSvt8TANxhZtOyewefm68pg4 implements Runnable {
    private final /* synthetic */ ImageCaptureRequest f$0;
    private final /* synthetic */ int f$1;
    private final /* synthetic */ String f$2;
    private final /* synthetic */ Throwable f$3;

    public /* synthetic */ -$$Lambda$ImageCapture$ImageCaptureRequest$1G7WSvt8TANxhZtOyewefm68pg4(ImageCaptureRequest imageCaptureRequest, int i, String str, Throwable th) {
        this.f$0 = imageCaptureRequest;
        this.f$1 = i;
        this.f$2 = str;
        this.f$3 = th;
    }

    public final void run() {
        this.f$0.lambda$notifyCallbackError$1$ImageCapture$ImageCaptureRequest(this.f$1, this.f$2, this.f$3);
    }
}
