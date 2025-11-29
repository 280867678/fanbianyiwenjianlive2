package androidx.camera.core;

import androidx.concurrent.futures.CallbackToFutureAdapter.Completer;
import androidx.concurrent.futures.CallbackToFutureAdapter.Resolver;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$CameraX$kZGZ3U2NTHv0y-Uj9y-NdcLq1kc implements Resolver {
    private final /* synthetic */ CameraX f$0;

    public /* synthetic */ -$$Lambda$CameraX$kZGZ3U2NTHv0y-Uj9y-NdcLq1kc(CameraX cameraX) {
        this.f$0 = cameraX;
    }

    public final Object attachCompleter(Completer completer) {
        return this.f$0.lambda$shutdownInternal$8$CameraX(completer);
    }
}
