package com.cicada.player.utils;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;

@NativeUsed
/* loaded from: classes3.dex */
public class VsyncTimer {
    public static final String TAG = "VsyncTimer";
    public static int WHAT_DESTROY = 10003;
    public static int WHAT_INIT = 10000;
    public static int WHAT_PAUSE = 10002;
    public static int WHAT_START = 10001;
    public final Object lockObj = new Object();
    public Choreographer.FrameCallback mFrameCallback = new Choreographer.FrameCallback() { // from class: com.cicada.player.utils.VsyncTimer.1
        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            VsyncTimer vsyncTimer = VsyncTimer.this;
            vsyncTimer.onVsync(vsyncTimer.mNativePtr, j);
            Choreographer.getInstance().postFrameCallback(this);
        }
    };
    public long mNativePtr;
    public Handler mTimerHandler;
    public HandlerThread mTimerThread;

    public VsyncTimer(long j) {
        this.mNativePtr = j;
        HandlerThread handlerThread = new HandlerThread(TAG);
        this.mTimerThread = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(this.mTimerThread.getLooper()) { // from class: com.cicada.player.utils.VsyncTimer.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == VsyncTimer.WHAT_INIT) {
                    VsyncTimer vsyncTimer = VsyncTimer.this;
                    vsyncTimer.onInit(vsyncTimer.mNativePtr);
                } else if (message.what == VsyncTimer.WHAT_START) {
                    Choreographer.getInstance().postFrameCallback(VsyncTimer.this.mFrameCallback);
                } else if (message.what == VsyncTimer.WHAT_PAUSE) {
                    Choreographer.getInstance().removeFrameCallback(VsyncTimer.this.mFrameCallback);
                } else if (message.what == VsyncTimer.WHAT_DESTROY) {
                    Choreographer.getInstance().removeFrameCallback(VsyncTimer.this.mFrameCallback);
                    VsyncTimer vsyncTimer2 = VsyncTimer.this;
                    vsyncTimer2.onDestroy(vsyncTimer2.mNativePtr);
                    VsyncTimer.this.mTimerThread.quit();
                    VsyncTimer.this.mNativePtr = 0L;
                    synchronized (VsyncTimer.this.lockObj) {
                        VsyncTimer.this.lockObj.notifyAll();
                    }
                }
            }
        };
        this.mTimerHandler = handler;
        handler.sendEmptyMessage(WHAT_INIT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native void onDestroy(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public native int onInit(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public native int onVsync(long j, long j2);

    public void destroy() {
        synchronized (this.lockObj) {
            this.mTimerHandler.sendEmptyMessage(WHAT_DESTROY);
            try {
                this.lockObj.wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void pause() {
        this.mTimerHandler.sendEmptyMessage(WHAT_PAUSE);
    }

    public void start() {
        this.mTimerHandler.sendEmptyMessage(WHAT_START);
    }
}
