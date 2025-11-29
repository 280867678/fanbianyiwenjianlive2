package androidx.camera.core;

import android.view.Surface;
import androidx.camera.core.SurfaceRequest.Result;
import androidx.core.util.Consumer;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$SurfaceRequest$aC9bT1pfUxuJxiP2CHR2nby0fcw implements Runnable {
    private final /* synthetic */ Consumer f$0;
    private final /* synthetic */ Surface f$1;

    public /* synthetic */ -$$Lambda$SurfaceRequest$aC9bT1pfUxuJxiP2CHR2nby0fcw(Consumer consumer, Surface surface) {
        this.f$0 = consumer;
        this.f$1 = surface;
    }

    public final void run() {
        this.f$0.accept(Result.of(3, this.f$1));
    }
}
