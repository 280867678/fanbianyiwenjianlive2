package androidx.camera.core;

import android.view.Surface;
import androidx.camera.core.SurfaceRequest.Result;
import androidx.core.util.Consumer;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$SurfaceRequest$1B-FEIX2iizhnKAclUlsKNJ3zuM implements Runnable {
    private final /* synthetic */ Consumer f$0;
    private final /* synthetic */ Surface f$1;

    public /* synthetic */ -$$Lambda$SurfaceRequest$1B-FEIX2iizhnKAclUlsKNJ3zuM(Consumer consumer, Surface surface) {
        this.f$0 = consumer;
        this.f$1 = surface;
    }

    public final void run() {
        this.f$0.accept(Result.of(4, this.f$1));
    }
}
