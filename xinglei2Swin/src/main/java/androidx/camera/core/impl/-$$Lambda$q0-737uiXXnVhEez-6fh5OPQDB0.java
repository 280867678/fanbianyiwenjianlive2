package androidx.camera.core.impl;

import androidx.camera.core.impl.CameraStateRegistry.OnOpenAvailableListener;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$q0-737uiXXnVhEez-6fh5OPQDB0 implements Runnable {
    private final /* synthetic */ OnOpenAvailableListener f$0;

    public /* synthetic */ -$$Lambda$q0-737uiXXnVhEez-6fh5OPQDB0(OnOpenAvailableListener onOpenAvailableListener) {
        this.f$0 = onOpenAvailableListener;
    }

    public final void run() {
        this.f$0.onOpenAvailable();
    }
}
