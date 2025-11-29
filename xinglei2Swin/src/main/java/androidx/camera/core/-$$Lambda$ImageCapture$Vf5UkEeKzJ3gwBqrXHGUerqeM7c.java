package androidx.camera.core;

import androidx.camera.core.impl.ImageReaderProxy;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$ImageCapture$Vf5UkEeKzJ3gwBqrXHGUerqeM7c implements Runnable {
    private final /* synthetic */ ImageReaderProxy f$0;

    public /* synthetic */ -$$Lambda$ImageCapture$Vf5UkEeKzJ3gwBqrXHGUerqeM7c(ImageReaderProxy imageReaderProxy) {
        this.f$0 = imageReaderProxy;
    }

    public final void run() {
        this.f$0.close();
    }
}
