package androidx.camera.core;

import androidx.concurrent.futures.CallbackToFutureAdapter.Completer;
import androidx.concurrent.futures.CallbackToFutureAdapter.Resolver;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$Preview$-2Y6pxk1WRlWdi3uDuYQ1iY_5tY implements Resolver {
    private final /* synthetic */ Preview f$0;

    public /* synthetic */ -$$Lambda$Preview$-2Y6pxk1WRlWdi3uDuYQ1iY_5tY(Preview preview) {
        this.f$0 = preview;
    }

    public final Object attachCompleter(Completer completer) {
        return this.f$0.lambda$setUpSurfaceProviderWrap$0$Preview(completer);
    }
}
