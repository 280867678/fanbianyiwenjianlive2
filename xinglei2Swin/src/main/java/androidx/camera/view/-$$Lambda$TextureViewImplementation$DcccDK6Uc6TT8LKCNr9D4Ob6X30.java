package androidx.camera.view;

import android.view.Surface;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$TextureViewImplementation$DcccDK6Uc6TT8LKCNr9D4Ob6X30 implements Runnable {
    private final /* synthetic */ TextureViewImplementation f$0;
    private final /* synthetic */ Surface f$1;
    private final /* synthetic */ ListenableFuture f$2;

    public /* synthetic */ -$$Lambda$TextureViewImplementation$DcccDK6Uc6TT8LKCNr9D4Ob6X30(TextureViewImplementation textureViewImplementation, Surface surface, ListenableFuture listenableFuture) {
        this.f$0 = textureViewImplementation;
        this.f$1 = surface;
        this.f$2 = listenableFuture;
    }

    public final void run() {
        this.f$0.lambda$tryToProvidePreviewSurface$3$TextureViewImplementation(this.f$1, this.f$2);
    }
}
