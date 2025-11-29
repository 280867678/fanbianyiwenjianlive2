package androidx.camera.core;

import androidx.camera.core.ImageCapture.CaptureCallbackChecker.CaptureResultChecker;
import androidx.concurrent.futures.CallbackToFutureAdapter.Completer;
import androidx.concurrent.futures.CallbackToFutureAdapter.Resolver;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$ImageCapture$CaptureCallbackChecker$RVxDy_zAdeqk9wi1C8KZybyVmF8 implements Resolver {
    private final /* synthetic */ CaptureCallbackChecker f$0;
    private final /* synthetic */ CaptureResultChecker f$1;
    private final /* synthetic */ long f$2;
    private final /* synthetic */ long f$3;
    private final /* synthetic */ Object f$4;

    public /* synthetic */ -$$Lambda$ImageCapture$CaptureCallbackChecker$RVxDy_zAdeqk9wi1C8KZybyVmF8(CaptureCallbackChecker captureCallbackChecker, CaptureResultChecker captureResultChecker, long j, long j2, Object obj) {
        this.f$0 = captureCallbackChecker;
        this.f$1 = captureResultChecker;
        this.f$2 = j;
        this.f$3 = j2;
        this.f$4 = obj;
    }

    public final Object attachCompleter(Completer completer) {
        return this.f$0.lambda$checkCaptureResult$0$ImageCapture$CaptureCallbackChecker(this.f$1, this.f$2, this.f$3, this.f$4, completer);
    }
}
