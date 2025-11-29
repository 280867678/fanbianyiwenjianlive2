package androidx.camera.core;

import androidx.camera.core.impl.ImageReaderProxy;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$NNk8NDCoxfY3Ku9v43wIWJ59jao implements Runnable {
    private final /* synthetic */ ImageReaderProxy f$0;

    public /* synthetic */ -$$Lambda$NNk8NDCoxfY3Ku9v43wIWJ59jao(ImageReaderProxy imageReaderProxy) {
        this.f$0 = imageReaderProxy;
    }

    public final void run() {
        this.f$0.close();
    }
}
