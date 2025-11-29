package com.xiaomi.push.service;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.service.aj */
/* loaded from: classes3.dex */
public class ServiceConnectionC17131aj implements ServiceConnection {

    /* renamed from: a */
    final /* synthetic */ C17119a f54585a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ServiceConnectionC17131aj(C17119a aVar) {
        this.f54585a = aVar;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        List<Message> list;
        List list2;
        Messenger messenger;
        synchronized (this.f54585a) {
            this.f54585a.f54524j = new Messenger(iBinder);
            this.f54585a.f54523i = false;
            list = this.f54585a.f54522h;
            for (Message message : list) {
                try {
                    messenger = this.f54585a.f54524j;
                    messenger.send(message);
                } catch (RemoteException e) {
                    AbstractC16662c.m22020a(e);
                }
            }
            list2 = this.f54585a.f54522h;
            list2.clear();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.f54585a.f54524j = null;
        this.f54585a.f54523i = false;
    }
}
