package androidx.camera.core;

import android.content.Context;
import androidx.camera.core.impl.utils.futures.AsyncFunction;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$CameraX$nXEorhu9nbvBlP4_ggP_D3Foh8Y implements AsyncFunction {
    private final /* synthetic */ CameraX f$0;
    private final /* synthetic */ Context f$1;
    private final /* synthetic */ CameraXConfig f$2;

    public /* synthetic */ -$$Lambda$CameraX$nXEorhu9nbvBlP4_ggP_D3Foh8Y(CameraX cameraX, Context context, CameraXConfig cameraXConfig) {
        this.f$0 = cameraX;
        this.f$1 = context;
        this.f$2 = cameraXConfig;
    }

    public final ListenableFuture apply(Object obj) {
        return this.f$0.initInternal(this.f$1, this.f$2);
    }
}
