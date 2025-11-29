package com.slzhibo.library.utils;

import android.os.Build.VERSION;
import android.os.Handler;
import android.os.Handler.Callback;
import android.os.HandlerThread;

public class HandlerUtils {
    private Handler ioHandler;
    private HandlerThread ioHandlerThread;

    private static class SingletonHolder {
        private static final HandlerUtils INSTANCE = new HandlerUtils();

        private SingletonHolder() {
        }
    }

    private HandlerUtils() {
    }

    public static HandlerUtils getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public Handler startIOThread(String str, Callback callback) {
        HandlerThread handlerThread = this.ioHandlerThread;
        if (handlerThread != null) {
            if (handlerThread.isAlive()) {
                return null;
            }
        }
        this.ioHandlerThread = new HandlerThread(str);
        this.ioHandlerThread.start();
        this.ioHandler = new Handler(this.ioHandlerThread.getLooper(), callback);
        return this.ioHandler;
    }

    public void stopIOThread() {
        Handler handler = this.ioHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.ioHandler = null;
        }
        HandlerThread handlerThread = this.ioHandlerThread;
        if (handlerThread != null) {
            try {
                if (VERSION.SDK_INT >= 18) {
                    handlerThread.quitSafely();
                } else {
                    handlerThread.quit();
                }
            } catch (Exception e) {
                e.printStackTrace();
            } catch (Throwable th) {
                this.ioHandlerThread = null;
            }
            this.ioHandlerThread = null;
        }
    }
}
