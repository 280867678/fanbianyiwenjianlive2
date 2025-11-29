package com.zzz.ipfssdk.util.thread;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes11.dex */
public class MainHandler extends Handler {
    private static volatile MainHandler mInstance;

    private MainHandler() {
        super(Looper.getMainLooper());
    }

    public static MainHandler getInstance() {
        if (mInstance == null) {
            synchronized (MainHandler.class) {
                if (mInstance == null) {
                    mInstance = new MainHandler();
                }
            }
        }
        return mInstance;
    }
}
