package androidx.camera.core;

import android.view.Surface;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$bKhot3B1n1f2PgvvZExesMq2yMg implements Runnable {
    private final /* synthetic */ Surface f$0;

    public /* synthetic */ -$$Lambda$bKhot3B1n1f2PgvvZExesMq2yMg(Surface surface) {
        this.f$0 = surface;
    }

    public final void run() {
        this.f$0.release();
    }
}
