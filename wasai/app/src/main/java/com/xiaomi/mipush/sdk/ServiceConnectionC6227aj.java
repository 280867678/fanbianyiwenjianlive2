package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.mipush.sdk.aj */
/* loaded from: classes2.dex */
public class ServiceConnectionC6227aj implements ServiceConnection {

    /* renamed from: a */
    final /* synthetic */ C6222af f23835a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ServiceConnectionC6227aj(C6222af afVar) {
        this.f23835a = afVar;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        List<Message> list;
        List list2;
        Messenger messenger;
        synchronized (this.f23835a) {
            this.f23835a.f23823e = new Messenger(iBinder);
            this.f23835a.f23826j = false;
            list = this.f23835a.f23825i;
            for (Message message : list) {
                try {
                    messenger = this.f23835a.f23823e;
                    messenger.send(message);
                } catch (RemoteException e) {
                    AbstractC6188c.m3170a(e);
                }
            }
            list2 = this.f23835a.f23825i;
            list2.clear();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.f23835a.f23823e = null;
        this.f23835a.f23826j = false;
    }
}
