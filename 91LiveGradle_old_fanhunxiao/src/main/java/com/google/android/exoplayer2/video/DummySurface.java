package com.google.android.exoplayer2.video;

import android.annotation.TargetApi;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;

@TargetApi(17)
public final class DummySurface extends Surface {
    private final DummySurfaceThread thread;
    private boolean threadReleased;

    private static class DummySurfaceThread extends HandlerThread implements Handler.Callback {
        public void release() {
            throw null;
        }
    }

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
