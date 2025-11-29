package com.vivo.push.sdk.service;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.vivo.push.p424g.C4598s;
import com.vivo.push.p424g.ContextDelegate;
import com.vivo.push.sdk.CommandWorker;

/* loaded from: classes2.dex */
public class CommandService extends Service {
    @Override // android.app.Service
    public void onCreate() {
        C4598s.m5123c("CommandService", getClass().getSimpleName() + " -- oncreate " + getPackageName());
        super.onCreate();
        CommandWorker.m5043a().m5059a(ContextDelegate.m5205a(getApplicationContext()));
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        C4598s.m5123c("CommandService", getClass().getSimpleName() + " -- onStartCommand " + getPackageName());
        if (intent == null) {
            stopSelf();
            return 2;
        } else if (!mo5036a(intent.getAction())) {
            C4598s.m5133a("CommandService", getPackageName() + " receive invalid action " + intent.getAction());
            stopSelf();
            return 2;
        } else {
            try {
                CommandWorker.m5043a().m5040a(getClass().getName());
                CommandWorker.m5043a().m5041a(intent);
            } catch (Exception e) {
                C4598s.m5132a("CommandService", "onStartCommand -- error", e);
            }
            stopSelf();
            return 2;
        }
    }

    /* renamed from: a */
    protected boolean mo5036a(String str) {
        return "com.vivo.pushservice.action.RECEIVE".equals(str);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        C4598s.m5123c("CommandService", "onBind initSuc: ");
        return null;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        return super.onUnbind(intent);
    }
}
