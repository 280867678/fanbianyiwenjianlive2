package androidx.camera.core;

import androidx.concurrent.futures.CallbackToFutureAdapter.Completer;
import androidx.concurrent.futures.CallbackToFutureAdapter.Resolver;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$SurfaceRequest$izJhW7Kwab2vgiWRDUyBSJPuRwo implements Resolver {
    private final /* synthetic */ AtomicReference f$0;
    private final /* synthetic */ String f$1;

    public /* synthetic */ -$$Lambda$SurfaceRequest$izJhW7Kwab2vgiWRDUyBSJPuRwo(AtomicReference atomicReference, String str) {
        this.f$0 = atomicReference;
        this.f$1 = str;
    }

    public final Object attachCompleter(Completer completer) {
        return SurfaceRequest.lambda$new$2(this.f$0, this.f$1, completer);
    }
}
