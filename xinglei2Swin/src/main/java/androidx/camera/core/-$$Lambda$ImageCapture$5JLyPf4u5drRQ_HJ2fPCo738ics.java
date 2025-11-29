package androidx.camera.core;

import androidx.camera.core.impl.CaptureConfig.Builder;
import androidx.camera.core.impl.CaptureStage;
import androidx.concurrent.futures.CallbackToFutureAdapter.Completer;
import androidx.concurrent.futures.CallbackToFutureAdapter.Resolver;
import java.util.List;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$ImageCapture$5JLyPf4u5drRQ_HJ2fPCo738ics implements Resolver {
    private final /* synthetic */ ImageCapture f$0;
    private final /* synthetic */ Builder f$1;
    private final /* synthetic */ List f$2;
    private final /* synthetic */ CaptureStage f$3;

    public /* synthetic */ -$$Lambda$ImageCapture$5JLyPf4u5drRQ_HJ2fPCo738ics(ImageCapture imageCapture, Builder builder, List list, CaptureStage captureStage) {
        this.f$0 = imageCapture;
        this.f$1 = builder;
        this.f$2 = list;
        this.f$3 = captureStage;
    }

    public final Object attachCompleter(Completer completer) {
        return this.f$0.lambda$issueTakePicture$10$ImageCapture(this.f$1, this.f$2, this.f$3, completer);
    }
}
