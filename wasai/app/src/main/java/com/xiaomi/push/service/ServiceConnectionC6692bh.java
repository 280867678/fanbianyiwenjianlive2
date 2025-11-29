package com.xiaomi.push.service;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.service.bh */
/* loaded from: classes2.dex */
public class ServiceConnectionC6692bh implements ServiceConnection {

    /* renamed from: a */
    final /* synthetic */ ServiceClient f25986a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ServiceConnectionC6692bh(ServiceClient serviceClient) {
        this.f25986a = serviceClient;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        List<Message> list;
        List list2;
        Messenger messenger;
        synchronized (this.f25986a) {
            this.f25986a.f25764b = new Messenger(iBinder);
            this.f25986a.f25765b = false;
            list = this.f25986a.f25762a;
            for (Message message : list) {
                try {
                    messenger = this.f25986a.f25764b;
                    messenger.send(message);
                } catch (RemoteException e) {
                    AbstractC6188c.m3170a(e);
                }
            }
            list2 = this.f25986a.f25762a;
            list2.clear();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.f25986a.f25764b = null;
        this.f25986a.f25765b = false;
    }
}
