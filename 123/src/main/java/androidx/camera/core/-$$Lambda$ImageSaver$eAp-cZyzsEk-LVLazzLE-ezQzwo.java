package androidx.camera.core;

import androidx.camera.core.ImageSaver.SaveError;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$ImageSaver$eAp-cZyzsEk-LVLazzLE-ezQzwo implements Runnable {
    private final /* synthetic */ ImageSaver f$0;
    private final /* synthetic */ SaveError f$1;
    private final /* synthetic */ String f$2;
    private final /* synthetic */ Throwable f$3;

    public /* synthetic */ -$$Lambda$ImageSaver$eAp-cZyzsEk-LVLazzLE-ezQzwo(ImageSaver imageSaver, SaveError saveError, String str, Throwable th) {
        this.f$0 = imageSaver;
        this.f$1 = saveError;
        this.f$2 = str;
        this.f$3 = th;
    }

    public final void run() {
        this.f$0.lambda$postError$1$ImageSaver(this.f$1, this.f$2, this.f$3);
    }
}
