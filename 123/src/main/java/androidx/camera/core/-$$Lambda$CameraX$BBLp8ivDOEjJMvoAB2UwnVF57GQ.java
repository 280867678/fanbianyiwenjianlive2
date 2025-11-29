package androidx.camera.core;

import androidx.concurrent.futures.CallbackToFutureAdapter.Completer;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$CameraX$BBLp8ivDOEjJMvoAB2UwnVF57GQ implements Runnable {
    private final /* synthetic */ CameraX f$0;
    private final /* synthetic */ Completer f$1;

    public /* synthetic */ -$$Lambda$CameraX$BBLp8ivDOEjJMvoAB2UwnVF57GQ(CameraX cameraX, Completer completer) {
        this.f$0 = cameraX;
        this.f$1 = completer;
    }

    public final void run() {
        this.f$0.lambda$shutdownInternal$7$CameraX(this.f$1);
    }
}
