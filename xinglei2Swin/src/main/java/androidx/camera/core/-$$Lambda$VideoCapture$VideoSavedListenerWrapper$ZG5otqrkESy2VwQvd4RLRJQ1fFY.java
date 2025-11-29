package androidx.camera.core;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$VideoCapture$VideoSavedListenerWrapper$ZG5otqrkESy2VwQvd4RLRJQ1fFY implements Runnable {
    private final /* synthetic */ VideoSavedListenerWrapper f$0;
    private final /* synthetic */ int f$1;
    private final /* synthetic */ String f$2;
    private final /* synthetic */ Throwable f$3;

    public /* synthetic */ -$$Lambda$VideoCapture$VideoSavedListenerWrapper$ZG5otqrkESy2VwQvd4RLRJQ1fFY(VideoSavedListenerWrapper videoSavedListenerWrapper, int i, String str, Throwable th) {
        this.f$0 = videoSavedListenerWrapper;
        this.f$1 = i;
        this.f$2 = str;
        this.f$3 = th;
    }

    public final void run() {
        this.f$0.lambda$onError$1$VideoCapture$VideoSavedListenerWrapper(this.f$1, this.f$2, this.f$3);
    }
}
