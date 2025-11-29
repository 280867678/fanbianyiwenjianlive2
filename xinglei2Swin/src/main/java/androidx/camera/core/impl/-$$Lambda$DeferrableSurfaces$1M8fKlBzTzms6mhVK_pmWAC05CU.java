package androidx.camera.core.impl;

import androidx.concurrent.futures.CallbackToFutureAdapter.Completer;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$DeferrableSurfaces$1M8fKlBzTzms6mhVK_pmWAC05CU implements Runnable {
    private final /* synthetic */ Executor f$0;
    private final /* synthetic */ ListenableFuture f$1;
    private final /* synthetic */ Completer f$2;
    private final /* synthetic */ long f$3;

    public /* synthetic */ -$$Lambda$DeferrableSurfaces$1M8fKlBzTzms6mhVK_pmWAC05CU(Executor executor, ListenableFuture listenableFuture, Completer completer, long j) {
        this.f$0 = executor;
        this.f$1 = listenableFuture;
        this.f$2 = completer;
        this.f$3 = j;
    }

    public final void run() {
        this.f$0.execute(new -$$Lambda$DeferrableSurfaces$Yekn-mWFALhEwuFd18dTMaz7qws(this.f$1, this.f$2, this.f$3));
    }
}
