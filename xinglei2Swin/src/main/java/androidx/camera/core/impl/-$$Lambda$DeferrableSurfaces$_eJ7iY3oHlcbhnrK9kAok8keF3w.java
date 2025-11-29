package androidx.camera.core.impl;

import androidx.concurrent.futures.CallbackToFutureAdapter.Completer;
import androidx.concurrent.futures.CallbackToFutureAdapter.Resolver;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$DeferrableSurfaces$_eJ7iY3oHlcbhnrK9kAok8keF3w implements Resolver {
    private final /* synthetic */ List f$0;
    private final /* synthetic */ ScheduledExecutorService f$1;
    private final /* synthetic */ Executor f$2;
    private final /* synthetic */ long f$3;
    private final /* synthetic */ boolean f$4;

    public /* synthetic */ -$$Lambda$DeferrableSurfaces$_eJ7iY3oHlcbhnrK9kAok8keF3w(List list, ScheduledExecutorService scheduledExecutorService, Executor executor, long j, boolean z) {
        this.f$0 = list;
        this.f$1 = scheduledExecutorService;
        this.f$2 = executor;
        this.f$3 = j;
        this.f$4 = z;
    }

    public final Object attachCompleter(Completer completer) {
        return DeferrableSurfaces.lambda$surfaceListWithTimeout$3(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, completer);
    }
}
