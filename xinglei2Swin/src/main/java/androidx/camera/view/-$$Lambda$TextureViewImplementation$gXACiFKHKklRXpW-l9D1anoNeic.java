package androidx.camera.view;

import android.view.Surface;
import androidx.concurrent.futures.CallbackToFutureAdapter.Completer;
import androidx.concurrent.futures.CallbackToFutureAdapter.Resolver;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$TextureViewImplementation$gXACiFKHKklRXpW-l9D1anoNeic implements Resolver {
    private final /* synthetic */ TextureViewImplementation f$0;
    private final /* synthetic */ Surface f$1;

    public /* synthetic */ -$$Lambda$TextureViewImplementation$gXACiFKHKklRXpW-l9D1anoNeic(TextureViewImplementation textureViewImplementation, Surface surface) {
        this.f$0 = textureViewImplementation;
        this.f$1 = surface;
    }

    public final Object attachCompleter(Completer completer) {
        return this.f$0.lambda$tryToProvidePreviewSurface$2$TextureViewImplementation(this.f$1, completer);
    }
}
