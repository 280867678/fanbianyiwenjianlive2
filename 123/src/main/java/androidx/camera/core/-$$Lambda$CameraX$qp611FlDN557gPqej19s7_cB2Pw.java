package androidx.camera.core;

import androidx.camera.core.impl.utils.futures.Futures;
import androidx.concurrent.futures.CallbackToFutureAdapter.Completer;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$CameraX$qp611FlDN557gPqej19s7_cB2Pw implements Runnable {
    private final /* synthetic */ CameraX f$0;
    private final /* synthetic */ Completer f$1;

    public /* synthetic */ -$$Lambda$CameraX$qp611FlDN557gPqej19s7_cB2Pw(CameraX cameraX, Completer completer) {
        this.f$0 = cameraX;
        this.f$1 = completer;
    }

    public final void run() {
        Futures.propagate(this.f$0.shutdownInternal(), this.f$1);
    }
}
