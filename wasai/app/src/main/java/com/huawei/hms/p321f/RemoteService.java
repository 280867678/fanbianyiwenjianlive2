package com.huawei.hms.p321f;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.huawei.hms.support.p344d.HMSLog;

/* renamed from: com.huawei.hms.f.h */
/* loaded from: classes.dex */
public class RemoteService {

    /* renamed from: a */
    private ServiceConnection f15639a;

    /* renamed from: b */
    private Messenger f15640b = null;

    /* renamed from: a */
    public boolean m8995a(Context context, final Bundle bundle, Intent intent) {
        final Context applicationContext = context.getApplicationContext();
        this.f15639a = new ServiceConnection() { // from class: com.huawei.hms.f.h.1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                HMSLog.m7977b("RemoteService", "remote service onConnected");
                RemoteService.this.f15640b = new Messenger(iBinder);
                Message obtain = Message.obtain();
                obtain.setData(bundle);
                try {
                    RemoteService.this.f15640b.send(obtain);
                } catch (RemoteException unused) {
                    HMSLog.m7977b("RemoteService", "remote service message send failed");
                }
                HMSLog.m7977b("RemoteService", "remote service unbindservice");
                applicationContext.unbindService(RemoteService.this.f15639a);
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                HMSLog.m7977b("RemoteService", "remote service onDisconnected");
                RemoteService.this.f15640b = null;
            }
        };
        HMSLog.m7977b("RemoteService", "remote service bind service start");
        return applicationContext.bindService(intent, this.f15639a, 1);
    }
}
