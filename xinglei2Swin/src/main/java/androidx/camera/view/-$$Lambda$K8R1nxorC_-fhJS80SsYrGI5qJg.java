package androidx.camera.view;

import androidx.camera.core.SurfaceRequest.Result;
import androidx.concurrent.futures.CallbackToFutureAdapter.Completer;
import androidx.core.util.Consumer;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$K8R1nxorC_-fhJS80SsYrGI5qJg implements Consumer {
    private final /* synthetic */ Completer f$0;

    public /* synthetic */ -$$Lambda$K8R1nxorC_-fhJS80SsYrGI5qJg(Completer completer) {
        this.f$0 = completer;
    }

    public final void accept(Object obj) {
        this.f$0.set((Result) obj);
    }
}
