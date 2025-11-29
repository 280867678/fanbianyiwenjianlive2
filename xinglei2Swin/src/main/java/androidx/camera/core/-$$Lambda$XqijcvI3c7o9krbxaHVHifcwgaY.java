package androidx.camera.core;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$XqijcvI3c7o9krbxaHVHifcwgaY implements Runnable {
    private final /* synthetic */ ImageAnalysisNonBlockingAnalyzer f$0;

    public /* synthetic */ -$$Lambda$XqijcvI3c7o9krbxaHVHifcwgaY(ImageAnalysisNonBlockingAnalyzer imageAnalysisNonBlockingAnalyzer) {
        this.f$0 = imageAnalysisNonBlockingAnalyzer;
    }

    public final void run() {
        this.f$0.analyzeCachedImage();
    }
}
