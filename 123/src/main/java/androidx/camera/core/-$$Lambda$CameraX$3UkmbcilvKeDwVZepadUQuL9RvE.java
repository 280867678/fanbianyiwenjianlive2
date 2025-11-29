package androidx.camera.core;

import android.content.Context;
import androidx.concurrent.futures.CallbackToFutureAdapter.Completer;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$CameraX$3UkmbcilvKeDwVZepadUQuL9RvE implements Runnable {
    private final /* synthetic */ CameraX f$0;
    private final /* synthetic */ Context f$1;
    private final /* synthetic */ CameraXConfig f$2;
    private final /* synthetic */ Completer f$3;

    public /* synthetic */ -$$Lambda$CameraX$3UkmbcilvKeDwVZepadUQuL9RvE(CameraX cameraX, Context context, CameraXConfig cameraXConfig, Completer completer) {
        this.f$0 = cameraX;
        this.f$1 = context;
        this.f$2 = cameraXConfig;
        this.f$3 = completer;
    }

    public final void run() {
        this.f$0.lambda$initInternal$5$CameraX(this.f$1, this.f$2, this.f$3);
    }
}
