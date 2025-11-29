package androidx.camera.core;

import androidx.concurrent.futures.CallbackToFutureAdapter.Completer;
import androidx.concurrent.futures.CallbackToFutureAdapter.Resolver;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$CameraX$41c4Yl7XOftWrniEb_aDSAzTLpg implements Resolver {
    private final /* synthetic */ CameraX f$0;

    public /* synthetic */ -$$Lambda$CameraX$41c4Yl7XOftWrniEb_aDSAzTLpg(CameraX cameraX) {
        this.f$0 = cameraX;
    }

    public final Object attachCompleter(Completer completer) {
        return CameraX.lambda$shutdownLocked$3(this.f$0, completer);
    }
}
