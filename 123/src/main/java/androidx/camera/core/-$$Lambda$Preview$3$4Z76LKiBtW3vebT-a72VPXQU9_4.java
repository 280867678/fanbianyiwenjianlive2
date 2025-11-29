package androidx.camera.core;

import androidx.camera.core.Preview.SurfaceProvider;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$Preview$3$4Z76LKiBtW3vebT-a72VPXQU9_4 implements Runnable {
    private final /* synthetic */ SurfaceProvider f$0;
    private final /* synthetic */ SurfaceRequest f$1;

    public /* synthetic */ -$$Lambda$Preview$3$4Z76LKiBtW3vebT-a72VPXQU9_4(SurfaceProvider surfaceProvider, SurfaceRequest surfaceRequest) {
        this.f$0 = surfaceProvider;
        this.f$1 = surfaceRequest;
    }

    public final void run() {
        this.f$0.onSurfaceRequested(this.f$1);
    }
}
