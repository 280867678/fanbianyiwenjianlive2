package androidx.camera.core;

import androidx.camera.core.ImageAnalysis.Analyzer;
import androidx.concurrent.futures.CallbackToFutureAdapter.Completer;
import androidx.concurrent.futures.CallbackToFutureAdapter.Resolver;
import java.util.concurrent.Executor;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$ImageAnalysisAbstractAnalyzer$mR2LN44DwXC209Sm8-KLIHvFCIo implements Resolver {
    private final /* synthetic */ ImageAnalysisAbstractAnalyzer f$0;
    private final /* synthetic */ Executor f$1;
    private final /* synthetic */ ImageProxy f$2;
    private final /* synthetic */ Analyzer f$3;

    public /* synthetic */ -$$Lambda$ImageAnalysisAbstractAnalyzer$mR2LN44DwXC209Sm8-KLIHvFCIo(ImageAnalysisAbstractAnalyzer imageAnalysisAbstractAnalyzer, Executor executor, ImageProxy imageProxy, Analyzer analyzer) {
        this.f$0 = imageAnalysisAbstractAnalyzer;
        this.f$1 = executor;
        this.f$2 = imageProxy;
        this.f$3 = analyzer;
    }

    public final Object attachCompleter(Completer completer) {
        return this.f$0.lambda$analyzeImage$1$ImageAnalysisAbstractAnalyzer(this.f$1, this.f$2, this.f$3, completer);
    }
}
