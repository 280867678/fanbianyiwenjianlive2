package androidx.camera.core;

import java.io.File;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$VideoCapture$VideoSavedListenerWrapper$vLMoiAzzt8RX4-cghVgVbALA4Mc implements Runnable {
    private final /* synthetic */ VideoSavedListenerWrapper f$0;
    private final /* synthetic */ File f$1;

    public /* synthetic */ -$$Lambda$VideoCapture$VideoSavedListenerWrapper$vLMoiAzzt8RX4-cghVgVbALA4Mc(VideoSavedListenerWrapper videoSavedListenerWrapper, File file) {
        this.f$0 = videoSavedListenerWrapper;
        this.f$1 = file;
    }

    public final void run() {
        this.f$0.lambda$onVideoSaved$0$VideoCapture$VideoSavedListenerWrapper(this.f$1);
    }
}
