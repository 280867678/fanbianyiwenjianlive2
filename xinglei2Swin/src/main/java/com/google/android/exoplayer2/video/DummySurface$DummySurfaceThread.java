package com.google.android.exoplayer2.video;

import android.os.Handler;
import android.os.Handler.Callback;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.EGLSurfaceTexture;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;

class DummySurface$DummySurfaceThread extends HandlerThread implements Callback {
    private static final int MSG_INIT = 1;
    private static final int MSG_RELEASE = 2;
    @MonotonicNonNull
    private EGLSurfaceTexture eglSurfaceTexture;
    @MonotonicNonNull
    private Handler handler;
    @Nullable
    private Error initError;
    @Nullable
    private RuntimeException initException;
    @Nullable
    private DummySurface surface;

    public DummySurface$DummySurfaceThread() {
        super("dummySurface");
    }

    public com.google.android.exoplayer2.video.DummySurface init(int r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r3.start();
        r0 = new android.os.Handler;
        r1 = r3.getLooper();
        r0.<init>(r1, r3);
        r3.handler = r0;
        r0 = new com.google.android.exoplayer2.util.EGLSurfaceTexture;
        r1 = r3.handler;
        r0.<init>(r1);
        r3.eglSurfaceTexture = r0;
        monitor-enter(r3);
        r0 = r3.handler;	 Catch:{ all -> 0x0052 }
        r1 = 1;	 Catch:{ all -> 0x0052 }
        r2 = 0;	 Catch:{ all -> 0x0052 }
        r4 = r0.obtainMessage(r1, r4, r2);	 Catch:{ all -> 0x0052 }
        r4.sendToTarget();	 Catch:{ all -> 0x0052 }
    L_0x0023:
        r4 = r3.surface;	 Catch:{ all -> 0x0052 }
        if (r4 != 0) goto L_0x0035;	 Catch:{ all -> 0x0052 }
    L_0x0027:
        r4 = r3.initException;	 Catch:{ all -> 0x0052 }
        if (r4 != 0) goto L_0x0035;	 Catch:{ all -> 0x0052 }
    L_0x002b:
        r4 = r3.initError;	 Catch:{ all -> 0x0052 }
        if (r4 != 0) goto L_0x0035;
    L_0x002f:
        r3.wait();	 Catch:{ InterruptedException -> 0x0033 }
        goto L_0x0023;
    L_0x0033:
        r2 = 1;
        goto L_0x0023;
    L_0x0035:
        monitor-exit(r3);	 Catch:{ all -> 0x0052 }
        if (r2 == 0) goto L_0x003f;
    L_0x0038:
        r4 = java.lang.Thread.currentThread();
        r4.interrupt();
    L_0x003f:
        r4 = r3.initException;
        if (r4 != 0) goto L_0x0051;
    L_0x0043:
        r4 = r3.initError;
        if (r4 != 0) goto L_0x0050;
    L_0x0047:
        r4 = r3.surface;
        r4 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r4);
        r4 = (com.google.android.exoplayer2.video.DummySurface) r4;
        return r4;
    L_0x0050:
        throw r4;
    L_0x0051:
        throw r4;
    L_0x0052:
        r4 = move-exception;
        monitor-exit(r3);	 Catch:{ all -> 0x0052 }
        goto L_0x0056;
    L_0x0055:
        throw r4;
    L_0x0056:
        goto L_0x0055;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.video.DummySurface$DummySurfaceThread.init(int):com.google.android.exoplayer2.video.DummySurface");
    }

    public void release() {
        Assertions.checkNotNull(this.handler);
        this.handler.sendEmptyMessage(2);
    }

    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            try {
                initInternal(message.arg1);
                synchronized (this) {
                    notify();
                }
            } catch (Message message2) {
                Log.e("DummySurface", "Failed to initialize dummy surface", message2);
                this.initException = message2;
                synchronized (this) {
                    notify();
                }
            } catch (Message message22) {
                try {
                    Log.e("DummySurface", "Failed to initialize dummy surface", message22);
                    this.initError = message22;
                    synchronized (this) {
                        notify();
                    }
                } catch (Throwable th) {
                    synchronized (this) {
                        notify();
                    }
                }
            }
            return true;
        } else if (i != 2) {
            return true;
        } else {
            try {
                releaseInternal();
            } catch (Throwable th2) {
                quit();
            }
            quit();
            return true;
        }
    }

    private void initInternal(int i) {
        Assertions.checkNotNull(this.eglSurfaceTexture);
        this.eglSurfaceTexture.init(i);
        this.surface = new DummySurface(this, this.eglSurfaceTexture.getSurfaceTexture(), i != 0 ? 1 : 0, null);
    }

    private void releaseInternal() {
        Assertions.checkNotNull(this.eglSurfaceTexture);
        this.eglSurfaceTexture.release();
    }
}
