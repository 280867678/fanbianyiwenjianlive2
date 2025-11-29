package androidx.camera.core;

import android.media.MediaCodec;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$VideoCapture$vFHGdUhQ9YSrmNYVYvi35pHBmEc implements Runnable {
    private final /* synthetic */ boolean f$0;
    private final /* synthetic */ MediaCodec f$1;

    public /* synthetic */ -$$Lambda$VideoCapture$vFHGdUhQ9YSrmNYVYvi35pHBmEc(boolean z, MediaCodec mediaCodec) {
        this.f$0 = z;
        this.f$1 = mediaCodec;
    }

    public final void run() {
        VideoCapture.lambda$releaseCameraSurface$0(this.f$0, this.f$1);
    }
}
