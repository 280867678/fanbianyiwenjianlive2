package androidx.camera.core.impl;

import androidx.concurrent.futures.CallbackToFutureAdapter.Completer;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$DeferrableSurfaces$Yekn-mWFALhEwuFd18dTMaz7qws implements Runnable {
    private final /* synthetic */ ListenableFuture f$0;
    private final /* synthetic */ Completer f$1;
    private final /* synthetic */ long f$2;

    public /* synthetic */ -$$Lambda$DeferrableSurfaces$Yekn-mWFALhEwuFd18dTMaz7qws(ListenableFuture listenableFuture, Completer completer, long j) {
        this.f$0 = listenableFuture;
        this.f$1 = completer;
        this.f$2 = j;
    }

    public final void run() {
        DeferrableSurfaces.lambda$surfaceListWithTimeout$0(this.f$0, this.f$1, this.f$2);
    }
}
