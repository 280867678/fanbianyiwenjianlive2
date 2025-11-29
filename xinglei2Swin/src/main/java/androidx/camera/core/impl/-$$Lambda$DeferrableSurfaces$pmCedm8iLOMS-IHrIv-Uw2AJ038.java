package androidx.camera.core.impl;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$DeferrableSurfaces$pmCedm8iLOMS-IHrIv-Uw2AJ038 implements Runnable {
    private final /* synthetic */ ListenableFuture f$0;

    public /* synthetic */ -$$Lambda$DeferrableSurfaces$pmCedm8iLOMS-IHrIv-Uw2AJ038(ListenableFuture listenableFuture) {
        this.f$0 = listenableFuture;
    }

    public final void run() {
        this.f$0.cancel(true);
    }
}
