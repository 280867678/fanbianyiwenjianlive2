package androidx.camera.core;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$ImageCapture$ynb-pYfrtrQASytXNtToI3IXMF4 implements Runnable {
    private final /* synthetic */ ImageCapture f$0;
    private final /* synthetic */ TakePictureState f$1;

    public /* synthetic */ -$$Lambda$ImageCapture$ynb-pYfrtrQASytXNtToI3IXMF4(ImageCapture imageCapture, TakePictureState takePictureState) {
        this.f$0 = imageCapture;
        this.f$1 = takePictureState;
    }

    public final void run() {
        this.f$0.lambda$postTakePicture$9$ImageCapture(this.f$1);
    }
}
