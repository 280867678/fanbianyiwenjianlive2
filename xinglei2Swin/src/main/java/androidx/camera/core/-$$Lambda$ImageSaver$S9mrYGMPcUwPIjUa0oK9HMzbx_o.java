package androidx.camera.core;

import android.net.Uri;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$ImageSaver$S9mrYGMPcUwPIjUa0oK9HMzbx_o implements Runnable {
    private final /* synthetic */ ImageSaver f$0;
    private final /* synthetic */ Uri f$1;

    public /* synthetic */ -$$Lambda$ImageSaver$S9mrYGMPcUwPIjUa0oK9HMzbx_o(ImageSaver imageSaver, Uri uri) {
        this.f$0 = imageSaver;
        this.f$1 = uri;
    }

    public final void run() {
        this.f$0.lambda$postSuccess$0$ImageSaver(this.f$1);
    }
}
