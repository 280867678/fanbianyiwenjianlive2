package androidx.camera.core.impl.utils.futures;

import androidx.concurrent.futures.CallbackToFutureAdapter.Completer;
import androidx.concurrent.futures.CallbackToFutureAdapter.Resolver;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$Futures$BFJU90gKHywJ5fHtASrMxI3JslQ implements Resolver {
    private final /* synthetic */ ListenableFuture f$0;

    public /* synthetic */ -$$Lambda$Futures$BFJU90gKHywJ5fHtASrMxI3JslQ(ListenableFuture listenableFuture) {
        this.f$0 = listenableFuture;
    }

    public final Object attachCompleter(Completer completer) {
        return Futures.lambda$nonCancellationPropagating$0(this.f$0, completer);
    }
}
