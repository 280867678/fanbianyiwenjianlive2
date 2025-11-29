package com.tencent.imsdk.common;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.tencent.imsdk.BaseConstants;
import com.tencent.imsdk.log.QLog;
import com.tencent.imsdk.utils.IMErrInfo;

/* loaded from: classes.dex */
public class IMContext {
    private final String TAG;
    private IContextFetcher contextFetcher;
    private Handler mainHandler;

    /* loaded from: classes.dex */
    private static class Holder {
        public static IMContext instance = new IMContext();

        private Holder() {
        }
    }

    private IMContext() {
        this.TAG = IMContext.class.getSimpleName();
        this.mainHandler = new Handler(Looper.getMainLooper());
    }

    public static IMContext getInstance() {
        return Holder.instance;
    }

    public Context getApplicationContext() {
        return this.contextFetcher.getContext();
    }

    public void init(IContextFetcher iContextFetcher) {
        this.contextFetcher = iContextFetcher;
    }

    public IContextFetcher getContextFetcher() {
        return this.contextFetcher;
    }

    public IMErrInfo readyCheck() {
        IMErrInfo iMErrInfo = new IMErrInfo(0, "");
        IContextFetcher iContextFetcher = this.contextFetcher;
        if (iContextFetcher == null || !iContextFetcher.isInited()) {
            iMErrInfo.setCode(BaseConstants.ERR_SDK_NOT_INITIALIZED);
            iMErrInfo.setMsg("sdk not initialized");
            QLog.m5693e(this.TAG, "readyCheck, sdk not initialized");
        }
        if (!this.contextFetcher.isOnline()) {
            iMErrInfo.setCode(BaseConstants.ERR_SDK_NOT_LOGGED_IN);
            iMErrInfo.setMsg("user not logged in");
            QLog.m5693e(this.TAG, "readyCheck, user not logged in");
        }
        BaseConstants.convertErrorCode(iMErrInfo);
        return iMErrInfo;
    }

    public void runOnMainThread(Runnable runnable) {
        this.mainHandler.post(runnable);
    }
}
