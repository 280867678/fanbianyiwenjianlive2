package androidx.camera.core;

import android.content.Context;
import androidx.concurrent.futures.CallbackToFutureAdapter.Completer;
import androidx.concurrent.futures.CallbackToFutureAdapter.Resolver;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$CameraX$FR7eKDFrmm030DhYj6aYstpPnQI implements Resolver {
    private final /* synthetic */ CameraX f$0;
    private final /* synthetic */ Context f$1;
    private final /* synthetic */ CameraXConfig f$2;

    public /* synthetic */ -$$Lambda$CameraX$FR7eKDFrmm030DhYj6aYstpPnQI(CameraX cameraX, Context context, CameraXConfig cameraXConfig) {
        this.f$0 = cameraX;
        this.f$1 = context;
        this.f$2 = cameraXConfig;
    }

    public final Object attachCompleter(Completer completer) {
        return CameraX.lambda$initializeLocked$1(this.f$0, this.f$1, this.f$2, completer);
    }
}
