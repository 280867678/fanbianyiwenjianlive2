package androidx.camera.core.impl;

import androidx.concurrent.futures.CallbackToFutureAdapter.Completer;
import androidx.concurrent.futures.CallbackToFutureAdapter.Resolver;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$DeferrableSurface$4AwivYkWbX9ifTwpoNEQg994K4I implements Resolver {
    private final /* synthetic */ DeferrableSurface f$0;

    public /* synthetic */ -$$Lambda$DeferrableSurface$4AwivYkWbX9ifTwpoNEQg994K4I(DeferrableSurface deferrableSurface) {
        this.f$0 = deferrableSurface;
    }

    public final Object attachCompleter(Completer completer) {
        return this.f$0.lambda$new$0$DeferrableSurface(completer);
    }
}
