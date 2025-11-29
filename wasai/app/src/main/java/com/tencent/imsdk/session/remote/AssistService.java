package com.tencent.imsdk.session.remote;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;

@Deprecated
/* loaded from: classes.dex */
public class AssistService extends Service {
    private static final String TAG = "AssistService";

    /* loaded from: classes.dex */
    public class LocalBinder extends Binder {
        public LocalBinder() {
        }

        public AssistService getService() {
            return AssistService.this;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        RLog.m5687i(TAG, "AssistService onBind");
        return new LocalBinder();
    }

    @Override // android.app.Service
    public void onDestroy() {
        RLog.m5687i(TAG, "AssistService onDestroy");
        super.onDestroy();
    }
}
