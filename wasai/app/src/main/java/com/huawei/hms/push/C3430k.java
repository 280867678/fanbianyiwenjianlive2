package com.huawei.hms.push;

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

/* compiled from: RemoteService.java */
/* renamed from: com.huawei.hms.push.k */
/* loaded from: classes.dex */
public class C3430k {

    /* renamed from: a */
    private ServiceConnection f16173a;

    /* renamed from: b */
    private Messenger f16174b = null;

    /* renamed from: a */
    public boolean m8166a(Context context, final Bundle bundle, Intent intent) {
        final Context applicationContext = context.getApplicationContext();
        this.f16173a = new ServiceConnection() { // from class: com.huawei.hms.push.k.1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                HMSLog.m7977b("RemoteService", "remote service onConnected");
                C3430k.this.f16174b = new Messenger(iBinder);
                Message obtain = Message.obtain();
                obtain.setData(bundle);
                try {
                    C3430k.this.f16174b.send(obtain);
                } catch (RemoteException unused) {
                    HMSLog.m7977b("RemoteService", "remote service message send failed");
                }
                HMSLog.m7977b("RemoteService", "remote service unbindservice");
                applicationContext.unbindService(C3430k.this.f16173a);
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                HMSLog.m7977b("RemoteService", "remote service onDisconnected");
                C3430k.this.f16174b = null;
            }
        };
        HMSLog.m7977b("RemoteService", "remote service bind service start");
        return applicationContext.bindService(intent, this.f16173a, 1);
    }
}
