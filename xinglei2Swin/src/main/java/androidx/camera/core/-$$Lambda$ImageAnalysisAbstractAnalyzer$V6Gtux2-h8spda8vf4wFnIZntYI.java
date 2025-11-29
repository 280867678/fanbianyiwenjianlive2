package androidx.camera.core;

import androidx.camera.core.ImageAnalysis.Analyzer;
import androidx.concurrent.futures.CallbackToFutureAdapter.Completer;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$ImageAnalysisAbstractAnalyzer$V6Gtux2-h8spda8vf4wFnIZntYI implements Runnable {
    private final /* synthetic */ ImageAnalysisAbstractAnalyzer f$0;
    private final /* synthetic */ ImageProxy f$1;
    private final /* synthetic */ Analyzer f$2;
    private final /* synthetic */ Completer f$3;

    public /* synthetic */ -$$Lambda$ImageAnalysisAbstractAnalyzer$V6Gtux2-h8spda8vf4wFnIZntYI(ImageAnalysisAbstractAnalyzer imageAnalysisAbstractAnalyzer, ImageProxy imageProxy, Analyzer analyzer, Completer completer) {
        this.f$0 = imageAnalysisAbstractAnalyzer;
        this.f$1 = imageProxy;
        this.f$2 = analyzer;
        this.f$3 = completer;
    }

    public final void run() {
        this.f$0.lambda$analyzeImage$0$ImageAnalysisAbstractAnalyzer(this.f$1, this.f$2, this.f$3);
    }
}
