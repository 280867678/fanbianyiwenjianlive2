package com.google.android.exoplayer2.video;

import android.annotation.TargetApi;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;

@TargetApi(17)
/* loaded from: classes3.dex */
public final class DummySurface extends Surface {
    private final DummySurfaceThread thread;
    private boolean threadReleased;

    /* loaded from: classes3.dex */
    private static class DummySurfaceThread extends HandlerThread implements Handler.Callback {
        public void release() {
            throw null;
        }
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.thread) {
            if (!this.threadReleased) {
                this.thread.release();
                throw null;
            }
        }
    }
}
